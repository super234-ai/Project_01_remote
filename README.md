# 个人支出追踪器

一个基于 Java Spring Boot + MyBatis + MySQL 的个人支出追踪器网页应用。

## 项目结构

```
expense-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/expense/tracker/
│   │   │   ├── entity/Expense.java        # 实体类
│   │   │   ├── mapper/ExpenseMapper.java  # MyBatis 映射接口
│   │   │   ├── controller/ExpenseController.java  # 控制器
│   │   │   └── ExpenseTrackerApplication.java  # 主启动类
│   │   └── resources/
│   │       ├── application.yml           # 配置文件
│   │       ├── schema.sql                # 数据库初始化脚本
│   │       └── mappers/                  # MyBatis 映射文件目录
│   └── test/
├── static/
│   └── index.html                        # 前端页面
├── pom.xml                               # Maven 依赖配置
└── README.md                             # 项目说明
```

## 技术栈

- **后端**：Java Spring Boot、MyBatis、MySQL
- **前端**：HTML、Bootstrap、Chart.js

## 数据库配置

- 数据库名：`expense_tracker`
- 用户名：`root`
- 密码：`123456`
- 表结构：自动创建 `expenses` 表

## 后端 API

- `GET /api/expenses`：返回所有支出记录，按日期降序
- `POST /api/expenses`：添加新支出记录
- `DELETE /api/expenses/{id}`：删除指定 ID 的支出记录
- `GET /api/expenses/category-totals`：获取当月各类别支出总额

## 运行环境

- JDK 11+
- Maven 3.6+
- MySQL 5.7+

## 运行步骤

### 1. 启动 MySQL 服务

确保本地 MySQL 服务已启动，并且可以使用指定的用户名和密码连接。

### 2. 构建项目

```bash
# 在项目根目录执行
mvn clean package
```

### 3. 启动应用

```bash
# 在项目根目录执行
mvn spring-boot:run
```

或者使用编译后的 JAR 文件：

```bash
# 在 target 目录执行
java -jar expense-tracker-1.0.0.jar
```

### 4. 访问应用

打开浏览器，访问：`http://localhost:8080/index.html`

## 启动和停止命令

### 启动命令

```bash
# 使用 Maven 启动
mvn spring-boot:run

# 使用 JAR 文件启动
java -jar target/expense-tracker-1.0.0.jar
```

### 停止命令

- **在终端中**：按下 `Ctrl + C` 停止运行中的应用
- **使用任务管理器**：找到 Java 进程并结束任务

### 处理端口占用问题

如果端口 8080 被占用，可以使用以下命令查找并终止占用端口的进程：

#### Windows 系统

```powershell
# 查找占用 8080 端口的进程
netstat -ano | findstr :8080

# 终止指定 PID 的进程（将 <PID> 替换为实际进程 ID）
taskkill /PID <PID> /F
```

#### Linux/Mac 系统

```bash
# 查找占用 8080 端口的进程
lsof -i :8080

# 终止指定 PID 的进程（将 <PID> 替换为实际进程 ID）
kill -9 <PID>
```

## 功能说明

1. **添加支出**：填写金额、类别、日期和备注，点击"添加支出"按钮
2. **查看支出记录**：在支出列表表格中查看所有支出记录
3. **删除支出**：点击每条记录后的"删除"按钮
4. **查看统计图表**：页面下方的柱状图显示当月各类别支出总额

## 注意事项

- 首次启动时，应用会自动创建数据库和表结构
- 确保 MySQL 服务正在运行，并且可以使用指定的用户名和密码连接
- 前端页面通过 fetch API 调用后端接口，确保浏览器支持 fetch API