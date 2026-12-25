# Hello World Native

需要 JDK 25，构建原生镜像需要 GraalVM 25（含 `native-image`）。

## Maven 构建

```
mvn clean package
java -jar target/hello-native-1.0.0-SNAPSHOT.jar
mvn clean package -Pnative
./target/hello-native
```

## 直接编译

```
cd src
javac HelloWorld.java
native-image HelloWorld
./helloworld
```
