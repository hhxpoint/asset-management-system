# 固定资产管理系统

> JavaWeb + Servlet/JSP + MySQL 的固定资产管理系统：资产分类、资产入库/领用/归还/报废、用户与权限、操作记录、数据统计。适合作为 JavaWeb 课程设计/毕业设计参考。

![Java](https://img.shields.io/badge/Java-8-ED8B00?logo=openjdk&logoColor=white)
![Servlet](https://img.shields.io/badge/Servlet-4.0-6DB33F)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-2F6B5F)

---

## 功能

- 登录 / 退出 / 修改密码
- 用户管理：新增、编辑、删除、角色（管理员/普通用户）
- 资产分类：树形分类增删改查
- 资产管理：编号、名称、分类、规格、购入日期/价格、折旧、存放地点、责任人、供应商、保修期、状态
- 资产流转：领用、归还、报废/记录
- 操作记录查询
- 首页统计看板
- MD5 密码加密（仅课程演示；生产请改用 BCrypt）

---

## 技术栈

| 层次 | 技术 |
|---|---|
| 后端 | Java 8、Servlet 4.0、JSP 2.3、JSTL |
| 数据库 | MySQL 8、JDBC |
| 服务器 | Tomcat 9 |
| 构建 | Maven（war 包） |
| 前端 | JSP + 原生 CSS/JS |

---

## 快速开始

### 1. 环境

- JDK 8+
- Maven 3.6+
- MySQL 8
- Tomcat 9（Servlet 4.0）

### 2. 初始化数据库

```bash
mysql -u root -p < sql/init.sql
```

默认数据库：`asset_management`，演示账号：

| 用户名 | 密码 | 角色 |
|---|---|---|
| `admin` | `admin123` | 管理员 |
| `user1` | `admin123` | 普通用户 |
| `user2` | `admin123` | 普通用户 |

### 3. 配置数据库

编辑 `src/main/resources/db.properties`：

```properties
jdbc.url=jdbc:mysql://localhost:3306/asset_management?...
jdbc.username=root
jdbc.password=CHANGE_ME
```

> 仓库不包含真实密码；请改为本地 MySQL 密码后再启动。

### 4. 构建与部署

```bash
mvn clean package
# 产物 target/asset-management-system.war
```

将 war 复制到 Tomcat `webapps/`，启动 Tomcat，访问：

```text
http://localhost:8080/asset-management-system/login.jsp
```

或使用 IDE（IntelliJ IDEA）配置 Tomcat 运行。

### 5. 测试

```bash
mvn test
```

已提供 `MD5UtilTest`：

- `admin123` 的 MD5 值
- 密码一致性校验

---

## 目录结构

```text
asset-management-system/
├── pom.xml
├── sql/init.sql
├── src/main/java/com/asset/
│   ├── dao/          # JDBC DAO
│   ├── model/        # 实体
│   ├── servlet/      # 控制器
│   ├── filter/       # 编码过滤
│   ├── listener/     # 启动监听
│   └── util/         # DBUtil / MD5Util
├── src/main/resources/
│   ├── db.properties
│   └── ...
├── src/main/webapp/
│   ├── login.jsp
│   ├── css/ js/
│   └── WEB-INF/jsp/  # 资产/分类/用户/记录页面
└── src/test/java/com/asset/
```

---

## 数据库表

| 表 | 说明 |
|---|---|
| `user` | 用户 |
| `asset_category` | 资产分类 |
| `asset` | 资产主表 |
| `asset_record` | 领用/归还/报废记录 |

字段、索引与外键见 `sql/init.sql`。

---

## 安全说明

- 演示账号密码为 `admin123`，生产必须修改。
- 数据库密码不要提交；`db.properties` 已改为 `CHANGE_ME`。
- 生产环境请使用 BCrypt/Argon2、CSRF 防护、输入校验、HTTPS 与权限隔离。

---

<!-- project-chart:start -->

## Project Composition

<a href="assets/project-composition.svg"><img src="assets/project-composition.svg" alt="File type composition of hhxpoint/asset-management-system" width="100%"></a>

<sub>49 files by type · snapshot 2026-12-02</sub>
<!-- project-chart:end -->

## License

MIT License，详见 [LICENSE](LICENSE)。

