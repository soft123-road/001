# 中国国家博物馆管理系统 - 后端

## 项目简介

这是一个基于Spring Boot的博物馆管理系统后端，提供用户认证、文物管理、展览管理等功能。

## 技术栈

- **Spring Boot 3.2.0** - 主框架
- **JDK 17** - Java版本
- **MyBatis Plus 3.5.4.1** - 持久层框架
- **MySQL 8.0** - 数据库
- **JWT** - 认证方案
- **Maven** - 项目管理

## 项目结构

```
src/main/java/com/museum/
├── MuseumApplication.java      # 应用启动类
├── common/                     # 公共类
│   └── Result.java            # 统一返回结果
├── config/                     # 配置类
│   └── CorsConfig.java        # 跨域配置
├── controller/                 # 控制器层
│   └── AuthController.java    # 认证控制器
├── dto/                       # 数据传输对象
│   ├── LoginRequest.java      # 登录请求
│   └── RegisterRequest.java   # 注册请求
├── entity/                    # 实体类
│   └── User.java             # 用户实体
├── mapper/                    # 数据访问层
│   └── UserMapper.java       # 用户Mapper
├── service/                   # 服务层
│   ├── UserService.java      # 用户服务接口
│   └── impl/
│       └── UserServiceImpl.java # 用户服务实现
└── util/                      # 工具类
    └── JwtUtil.java          # JWT工具类
```

## 数据库配置

1. 创建数据库：
```sql
CREATE DATABASE museum_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 执行SQL脚本：运行项目根目录下的 `1.sql` 文件创建表结构和初始数据

3. 修改配置文件：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/museum_db
    username: your_username
    password: your_password
```

## 运行项目

### 环境要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 启动步骤

1. 克隆项目到本地
2. 确保MySQL服务已启动
3. 导入数据库脚本
4. 修改 `application.yml` 中的数据库配置
5. 在项目根目录运行：
```bash
mvn clean install
mvn spring-boot:run
```

### 访问地址
- 后端服务：http://localhost:8080
- API文档：http://localhost:8080/swagger-ui.html（如需要）

## API接口

### 认证相关

#### 用户登录
```
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "123456"
}
```

#### 用户注册
```
POST /api/auth/register
Content-Type: application/json

{
  "username": "newuser",
  "password": "123456",
  "name": "用户姓名",
  "email": "user@example.com"
}
```

#### 用户登出
```
POST /api/auth/logout
Authorization: Bearer <token>
```

### 响应格式

所有API返回统一格式：
```json
{
  "success": true,
  "message": "操作成功",
  "data": {
    "user": {
      "id": 1,
      "username": "admin",
      "name": "管理员",
      "email": "admin@museum.cn",
      "avatar": "头像URL"
    },
    "token": "JWT_TOKEN"
  }
}
```

## 开发说明

### 第一阶段功能
- ✅ 用户注册/登录
- ✅ JWT认证
- ✅ 跨域配置
- ✅ 统一返回格式

### 待开发功能
- 文物管理CRUD
- 展览管理CRUD
- 用户收藏功能
- 展览预约功能
- 搜索功能
- 文件上传

## 注意事项

1. 当前密码未加密，生产环境需要使用BCrypt等加密方式
2. JWT密钥需要定期更换
3. 建议使用Redis缓存用户session
4. 需要添加输入参数校验和异常处理
5. 建议添加API限流和安全防护

## 联系方式

如有问题请联系项目维护者。 