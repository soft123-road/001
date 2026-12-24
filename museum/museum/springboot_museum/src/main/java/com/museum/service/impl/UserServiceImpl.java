package com.museum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.museum.common.Result;
import com.museum.dto.LoginRequest;
import com.museum.dto.RegisterRequest;
import com.museum.dto.UpdateUserRequest;
import com.museum.dto.ChangePasswordRequest;
import com.museum.dto.ResetPasswordRequest;
import com.museum.entity.User;
import com.museum.mapper.UserMapper;
import com.museum.service.UserService;
import com.museum.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    
    private final UserMapper userMapper;
    
    @Override
    public Result<User> login(LoginRequest request) {
        try {
            // 查找用户
            User user = findByUsername(request.getUsername());
            if (user == null) {
                return Result.error("用户名或密码错误");
            }
            
            // 验证密码（这里简化处理，实际项目中应该使用加密）
            if (!request.getPassword().equals(user.getPassword())) {
                return Result.error("用户名或密码错误");
            }
            
            // 检查用户状态
            if ("disabled".equals(user.getStatus())) {
                return Result.error("账户已被禁用，请联系管理员");
            }
            
            // 生成JWT token
            String token = JwtUtil.createToken(user.getId().toString(), user.getUsername());
            
            // 清除密码信息
            user.setPassword(null);
            
            log.info("用户登录成功: {}", user.getUsername());
            return Result.success("登录成功", user);
            
        } catch (Exception e) {
            log.error("登录失败", e);
            return Result.error("登录失败，请重试");
        }
    }
    
    @Override
    public Result<User> register(RegisterRequest request) {
        try {
            // 检查用户名是否已存在
            if (findByUsername(request.getUsername()) != null) {
                return Result.error("用户名已存在");
            }
            
            // 检查邮箱是否已存在
            QueryWrapper<User> emailQuery = new QueryWrapper<>();
            emailQuery.eq("email", request.getEmail());
            if (userMapper.selectOne(emailQuery) != null) {
                return Result.error("邮箱已被注册");
            }
            
            // 创建新用户
            User user = new User();
            user.setUsername(request.getUsername());
            user.setPassword(request.getPassword()); // 实际项目中应该加密
            user.setName(request.getName());
            user.setEmail(request.getEmail());
            // 设置默认头像
            user.setAvatar("https://tse3.mm.bing.net/th/id/OIP.X4GUZXZNfKzzmfMGh_8dlwAAAA?rs=1&pid=ImgDetMain&o=7&rm=3");
            // 设置默认状态为活跃
            user.setStatus("active");
            user.setCreatedAt(LocalDateTime.now());
            user.setUpdatedAt(LocalDateTime.now());
            
            // 保存用户
            userMapper.insert(user);
            
            // 清除密码信息
            user.setPassword(null);
            
            log.info("用户注册成功: {}", user.getUsername());
            return Result.success("注册成功", user);
            
        } catch (Exception e) {
            log.error("注册失败", e);
            return Result.error("注册失败，请重试");
        }
    }
    
    @Override
    public User findByUsername(String username) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        return userMapper.selectOne(queryWrapper);
    }
    
    @Override
    public Result<User> updateProfile(Long userId, UpdateUserRequest request) {
        try {
            // 查找用户
            User user = userMapper.selectById(userId);
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            // 检查邮箱是否被其他用户使用
            if (request.getEmail() != null && !request.getEmail().equals(user.getEmail())) {
                QueryWrapper<User> emailQuery = new QueryWrapper<>();
                emailQuery.eq("email", request.getEmail());
                emailQuery.ne("id", userId);
                if (userMapper.selectOne(emailQuery) != null) {
                    return Result.error("邮箱已被其他用户使用");
                }
            }
            
            // 更新用户信息
            if (request.getName() != null) {
                user.setName(request.getName());
            }
            if (request.getEmail() != null) {
                user.setEmail(request.getEmail());
            }
            if (request.getAvatar() != null) {
                user.setAvatar(request.getAvatar());
            }
            user.setUpdatedAt(LocalDateTime.now());
            
            // 保存更新
            userMapper.updateById(user);
            
            // 清除密码信息
            user.setPassword(null);
            
            log.info("用户信息更新成功: {}", user.getUsername());
            return Result.success("用户信息更新成功", user);
            
        } catch (Exception e) {
            log.error("更新用户信息失败", e);
            return Result.error("更新失败，请重试");
        }
    }
    
    @Override
    public Result<String> changePassword(Long userId, ChangePasswordRequest request) {
        try {
            // 基本校验
            if (request.getCurrentPassword() == null || request.getCurrentPassword().trim().isEmpty()) {
                return Result.error("请输入当前密码");
            }
            
            if (request.getNewPassword() == null || request.getNewPassword().trim().isEmpty()) {
                return Result.error("请输入新密码");
            }
            
            if (!request.getNewPassword().equals(request.getConfirmPassword())) {
                return Result.error("两次输入的新密码不一致");
            }
            
            if (request.getNewPassword().length() < 6) {
                return Result.error("新密码长度不能少于6位");
            }
            
            // 查找用户
            User user = userMapper.selectById(userId);
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            // 验证当前密码（这里简化处理，实际项目中应该使用加密）
            if (!request.getCurrentPassword().equals(user.getPassword())) {
                return Result.error("当前密码错误");
            }
            
            // 更新密码
            user.setPassword(request.getNewPassword()); // 实际项目中应该加密
            user.setUpdatedAt(LocalDateTime.now());
            userMapper.updateById(user);
            
            log.info("用户密码修改成功: {}", user.getUsername());
            return Result.success("密码修改成功", null);
            
        } catch (Exception e) {
            log.error("修改密码失败", e);
            return Result.error("修改密码失败，请重试");
        }
    }
    
    @Override
    public Result<String> deleteAccount(Long userId) {
        try {
            // 查找用户
            User user = userMapper.selectById(userId);
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            // 删除用户（这里直接删除，实际项目中可能需要软删除或清理相关数据）
            userMapper.deleteById(userId);
            
            log.info("用户账号已注销: {}", user.getUsername());
            return Result.success("账号已注销", null);
            
        } catch (Exception e) {
            log.error("注销账号失败", e);
            return Result.error("注销账号失败，请重试");
        }
    }
    
    @Override
    public Result<String> resetPassword(ResetPasswordRequest request) {
        try {
            // 查找用户
            User user = findByUsername(request.getUsername());
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            // 重置密码为123456
            user.setPassword("123456");
            user.setUpdatedAt(LocalDateTime.now());
            userMapper.updateById(user);
            
            log.info("用户密码重置成功: {}", user.getUsername());
            return Result.success("密码已重置为：123456", null);
            
        } catch (Exception e) {
            log.error("重置密码失败", e);
            return Result.error("重置密码失败，请重试");
        }
    }
    
} 