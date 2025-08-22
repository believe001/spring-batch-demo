# 运行
1. 初始化数据库，复制[init.sql](src%2Fmain%2Fresources%2Fsql%2Finit.sql) 到mysql中执行，创建batchdemo数据库
2. 下载maven依赖
3. 修改配置 [application.yml](src%2Fmain%2Fresources%2Fapplication.yml)
   - 数据库连接信息
   - 数据库用户名和密码
4. 点击SpringBatchDemoApplication 入口类执行
5. GET http://localhost:8665/testJob 访问测试，会读取[bloginfo.csv](src%2Fmain%2Fresources%2Fstatic%2Fbloginfo.csv)写入数据库表中，
同时框架会将一些执行过程的状态信息表写入数据库中。可以在数据库中进行查看
# 注意
1. spring batch涉及到向数据库中添加状态信息表，有一些sql语法和数据库版本兼容问题。
下面是兼容关系（AI给的），该项目中spring batch版本是3.0.10，mysql版本是5.5。

| Spring Batch 版本   | 支持的 MySQL 服务器版本        |
   |:------------------|:-----------------------|
   | **5.x (如 5.1.x)** | **5.7, 8.0, 8.3, 8.4** |
   | **4.3.x**         | 5.6, 5.7, 8.0          |
   | **3.0.x**         | 5.5, 5.6, 5.7          |

# 原理
![img.png](src/main/resources/img/img.png)

# 参考
[Spring Boot + Spring Batch 实现批处理任务，保姆级教程！（场景实战）
](https://www.cnblogs.com/javastack/p/17653257.html)