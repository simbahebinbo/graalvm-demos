# Spring Boot Native

## 环境要求

- JDK 25
- 构建原生镜像需要 GraalVM 25（含 `native-image`）

## JVM 构建与测试

```
mvn clean test
mvn clean package
java -jar target/springboot-demo-1.0.0-SNAPSHOT-exec.jar
```

## 构建原生镜像

```
mvn clean -Pnative package
./target/springboot-demo
```

## 构建 Docker 镜像

```
mvn clean -DskipTests spring-boot:build-image
docker run --rm -p 8080:8080 springboot-demo:1.0.0-SNAPSHOT
```
