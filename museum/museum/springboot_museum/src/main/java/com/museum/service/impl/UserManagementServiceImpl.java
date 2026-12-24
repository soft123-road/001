package com.museum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.museum.common.Result;
import com.museum.entity.User;
import com.museum.entity.UserCollectionFavorite;
import com.museum.entity.UserExhibitionFavorite;
import com.museum.entity.ExhibitionReservation;
import com.museum.mapper.UserMapper;
import com.museum.mapper.UserCollectionFavoriteMapper;
import com.museum.mapper.UserExhibitionFavoriteMapper;
import com.museum.mapper.ExhibitionReservationMapper;
import com.museum.service.UserManagementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserManagementServiceImpl implements UserManagementService {
    
    private final UserMapper userMapper;
    private final UserCollectionFavoriteMapper userCollectionFavoriteMapper;
    private final UserExhibitionFavoriteMapper userExhibitionFavoriteMapper;
    private final ExhibitionReservationMapper exhibitionReservationMapper;
    
    @Override
    public Result<IPage<User>> getUserList(Integer page, Integer size, String search, 
                                          String status, String startDate, String endDate) {
        try {
            Page<User> pageParam = new Page<>(page, size);
            QueryWrapper<User> queryWrapper = new QueryWrapper<>();
            
            // 搜索条件
            if (StringUtils.hasText(search)) {
                queryWrapper.and(wrapper -> 
                    wrapper.like("username", search)
                           .or()
                           .like("email", search)
                           .or()
                           .like("name", search)
                );
            }
            
            // 状态筛选
            if (StringUtils.hasText(status)) {
                queryWrapper.eq("status", status);
            }
            
            // 日期范围筛选
            if (StringUtils.hasText(startDate)) {
                queryWrapper.ge("created_at", startDate + " 00:00:00");
            }
            if (StringUtils.hasText(endDate)) {
                queryWrapper.le("created_at", endDate + " 23:59:59");
            }
            
            // 排序：按创建时间倒序
            queryWrapper.orderByDesc("created_at");
            
            // 不返回密码字段
            queryWrapper.select("id", "username", "name", "email", "avatar", "status", "created_at", "updated_at");
            
            IPage<User> userPage = userMapper.selectPage(pageParam, queryWrapper);
            
            // 为每个用户添加统计信息
            for (User user : userPage.getRecords()) {
                // 统计收藏文物数量
                QueryWrapper<UserCollectionFavorite> collectionWrapper = new QueryWrapper<>();
                collectionWrapper.eq("user_id", user.getId());
                Long favoriteCollectionsCount = userCollectionFavoriteMapper.selectCount(collectionWrapper);
                user.setFavoriteCollections(favoriteCollectionsCount.intValue());
                
                // 统计收藏展览数量
                QueryWrapper<UserExhibitionFavorite> exhibitionWrapper = new QueryWrapper<>();
                exhibitionWrapper.eq("user_id", user.getId());
                Long favoriteExhibitionsCount = userExhibitionFavoriteMapper.selectCount(exhibitionWrapper);
                user.setFavoriteExhibitions(favoriteExhibitionsCount.intValue());
                
                // 统计预约次数
                QueryWrapper<ExhibitionReservation> reservationWrapper = new QueryWrapper<>();
                reservationWrapper.eq("user_id", user.getId());
                Long reservationCount = exhibitionReservationMapper.selectCount(reservationWrapper);
                user.setReservationCount(reservationCount.intValue());
            }
            
            return Result.success("获取成功", userPage);
            
        } catch (Exception e) {
            log.error("获取用户列表失败", e);
            return Result.error("获取用户列表失败");
        }
    }
    
    @Override
    public Result<Map<String, Object>> getUserStats() {
        try {
            Map<String, Object> stats = new HashMap<>();
            
            // 总用户数
            Long totalUsers = userMapper.selectCount(null);
            stats.put("totalUsers", totalUsers);
            
            // 活跃用户数
            QueryWrapper<User> activeWrapper = new QueryWrapper<>();
            activeWrapper.eq("status", "active").or().isNull("status");
            Long activeUsers = userMapper.selectCount(activeWrapper);
            stats.put("activeUsers", activeUsers);
            
            // 今日新增用户数
            QueryWrapper<User> todayWrapper = new QueryWrapper<>();
            String today = LocalDate.now().toString();
            todayWrapper.ge("created_at", today + " 00:00:00")
                       .le("created_at", today + " 23:59:59");
            Long newUsersToday = userMapper.selectCount(todayWrapper);
            stats.put("newUsersToday", newUsersToday);
            
            // 已禁用用户数
            QueryWrapper<User> disabledWrapper = new QueryWrapper<>();
            disabledWrapper.eq("status", "disabled");
            Long disabledUsers = userMapper.selectCount(disabledWrapper);
            stats.put("disabledUsers", disabledUsers);
            
            return Result.success("获取统计信息成功", stats);
            
        } catch (Exception e) {
            log.error("获取用户统计信息失败", e);
            return Result.error("获取统计信息失败");
        }
    }
    
    @Override
    public Result<User> getUserDetail(Long userId) {
        try {
            User user = userMapper.selectById(userId);
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            // 不返回密码
            user.setPassword(null);
            
            // 统计用户收藏的文物数量
            QueryWrapper<UserCollectionFavorite> collectionWrapper = new QueryWrapper<>();
            collectionWrapper.eq("user_id", userId);
            Long favoriteCollectionsCount = userCollectionFavoriteMapper.selectCount(collectionWrapper);
            user.setFavoriteCollections(favoriteCollectionsCount.intValue());
            
            // 统计用户收藏的展览数量
            QueryWrapper<UserExhibitionFavorite> exhibitionWrapper = new QueryWrapper<>();
            exhibitionWrapper.eq("user_id", userId);
            Long favoriteExhibitionsCount = userExhibitionFavoriteMapper.selectCount(exhibitionWrapper);
            user.setFavoriteExhibitions(favoriteExhibitionsCount.intValue());
            
            // 统计用户预约次数
            QueryWrapper<ExhibitionReservation> reservationWrapper = new QueryWrapper<>();
            reservationWrapper.eq("user_id", userId);
            Long reservationCount = exhibitionReservationMapper.selectCount(reservationWrapper);
            user.setReservationCount(reservationCount.intValue());
            
            return Result.success("获取用户详情成功", user);
            
        } catch (Exception e) {
            log.error("获取用户详情失败", e);
            return Result.error("获取用户详情失败");
        }
    }
    
    @Override
    public Result<String> toggleUserStatus(Long userId) {
        try {
            User user = userMapper.selectById(userId);
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            // 检查是否为admin用户
            if ("admin".equals(user.getUsername())) {
                return Result.error("不能操作管理员账户");
            }
            
            // 切换状态
            String currentStatus = user.getStatus();
            String newStatus;
            String message;
            
            if ("disabled".equals(currentStatus)) {
                newStatus = "active";
                message = "用户已启用";
            } else {
                newStatus = "disabled";
                message = "用户已禁用";
            }
            
            user.setStatus(newStatus);
            user.setUpdatedAt(LocalDateTime.now());
            
            int result = userMapper.updateById(user);
            if (result > 0) {
                return Result.success(message, null);
            } else {
                return Result.error("操作失败");
            }
            
        } catch (Exception e) {
            log.error("切换用户状态失败", e);
            return Result.error("操作失败");
        }
    }
    
    @Override
    public Result<String> adminResetPassword(Long userId) {
        try {
            User user = userMapper.selectById(userId);
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            // 检查是否为admin用户
            if ("admin".equals(user.getUsername())) {
                return Result.error("不能重置管理员密码");
            }
            
            // 重置密码为123456
            user.setPassword("123456");
            user.setUpdatedAt(LocalDateTime.now());
            
            int result = userMapper.updateById(user);
            if (result > 0) {
                return Result.success("密码重置成功", null);
            } else {
                return Result.error("重置密码失败");
            }
            
        } catch (Exception e) {
            log.error("重置用户密码失败", e);
            return Result.error("重置密码失败");
        }
    }
    
    @Override
    public Result<String> deleteUser(Long userId) {
        try {
            User user = userMapper.selectById(userId);
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            // 检查是否为admin用户
            if ("admin".equals(user.getUsername())) {
                return Result.error("不能删除管理员账户");
            }
            
            int result = userMapper.deleteById(userId);
            if (result > 0) {
                return Result.success("用户删除成功", null);
            } else {
                return Result.error("删除用户失败");
            }
            
        } catch (Exception e) {
            log.error("删除用户失败", e);
            return Result.error("删除用户失败");
        }
    }
} 