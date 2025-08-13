# 消息生产者服务Docker镜像构建文件
# 用于构建消息生产者服务的Docker容器镜像

# 使用OpenJDK 8 Alpine Linux作为基础镜像
# Alpine Linux是一个轻量级的Linux发行版，适合容器化部署
FROM openjdk:8-jdk-alpine as builder

# 镜像标签信息
# 用于标识镜像的作者和联系方式
LABEL author="jiangjiang"

# 将构建好的JAR文件复制到容器中
# 使用通配符匹配JAR文件名，支持不同版本
ADD ./integrated-praise-provider/target/integrated-praise-provider-*.jar /app.jar

# 创建JAR文件的访问时间戳
# 确保JAR文件在容器中有正确的访问时间
RUN sh -c 'touch /app.jar'

# 暴露服务端口
# 8015是消息生产者服务的默认端口
EXPOSE 8015

# 容器启动命令
# 使用Java命令启动Spring Boot应用程序
ENTRYPOINT ["java", "-jar","/app.jar"]