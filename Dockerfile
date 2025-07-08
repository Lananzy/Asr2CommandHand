FROM openjdk:17-jdk-slim

LABEL maintainer="张越"

# 设置工作目录
WORKDIR /app

# 创建配置目录（与挂载路径一致）
RUN mkdir -p /config
# 创建日志目录（确保目录存在，避免日志写入失败）
RUN mkdir -p /app/logs && chmod 777 /app/logs

# 暴露应用端口
EXPOSE 9091

# 复制应用 JAR 文件（直接使用通配符）
COPY target/*.jar /app/app.jar



# 优化 JVM 启动参数，并添加日志重定向（追加到/out.log）
ENTRYPOINT ["sh", "-c", "java -XX:+UseContainerSupport -Xmx512m -XX:MaxMetaspaceSize=256m -jar app.jar --spring.config.location=file:/config/application.yml >> /app/logs/out.log 2>&1"]

