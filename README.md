java openjdk-21# ms-payments

This project uses Quarkus, the Supersonic Subatomic Java Framework.

If you want to learn more about Quarkus, please visit its website: <https://quarkus.io/>.

## Running the application in dev mode

You can run your application in dev mode that enables live coding using:

```shell script
./mvnw quarkus:dev
```

> **_NOTE:_**  Quarkus now ships with a Dev UI, which is available in dev mode only at <http://localhost:8080/q/dev/>.

## Packaging and running the application

The application can be packaged using:

```shell script
./mvnw package
```

It produces the `quarkus-run.jar` file in the `target/quarkus-app/` directory.
Be aware that it's not an _über-jar_ as the dependencies are copied into the `target/quarkus-app/lib/` directory.

The application is now runnable using `java -jar target/quarkus-app/quarkus-run.jar`.

If you want to build an _über-jar_, execute the following command:

```shell script
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

The application, packaged as an _über-jar_, is now runnable using `java -jar target/*-runner.jar`.

## Creating a native executable

You can create a native executable using:

```shell script
./mvnw package -Dnative
```

Or, if you don't have GraalVM installed, you can run the native executable build in a container using:

```shell script
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

You can then execute your native executable with: `./target/ms-payments-1.0-SNAPSHOT-runner`

If you want to learn more about building native executables, please consult <https://quarkus.io/guides/maven-tooling>.

## Creating Docker Images

This project provides 4 different Docker options for containerizing the application, each optimized for different use cases:

### 1. JVM Mode (Standard)

For running the application in JVM mode with optimized layering:

```shell script
# Package the application
./mvnw package

# Build the Docker image
docker build -f src/main/docker/Dockerfile.jvm -t quarkus/ms-payments-jvm .

# Run the container
docker run -i --rm -p 8080:8080 quarkus/ms-payments-jvm
```

### 2. Legacy JAR Mode

For running the application as a traditional fat JAR:

```shell script
# Package the application as legacy JAR
./mvnw package -Dquarkus.package.jar.type=legacy-jar

# Build the Docker image
docker build -f src/main/docker/Dockerfile.legacy-jar -t quarkus/ms-payments-legacy-jar .

# Run the container
docker run -i --rm -p 8080:8080 quarkus/ms-payments-legacy-jar
```

### 3. Native Mode

For running the application as a native executable (fastest startup, lowest memory usage):

```shell script
# Create native executable
./mvnw package -Dnative

# Build the Docker image
docker build -f src/main/docker/Dockerfile.native -t quarkus/ms-payments-native .

# Run the container
docker run -i --rm -p 8080:8080 quarkus/ms-payments-native
```

### 4. Native Micro Mode

For running the application as a native executable with the smallest possible container image:

```shell script
# Create native executable
./mvnw package -Dnative

# Build the Docker image
docker build -f src/main/docker/Dockerfile.native-micro -t quarkus/ms-payments-native-micro .

# Run the container
docker run -i --rm -p 8080:8080 quarkus/ms-payments-native-micro
```

### Docker Options Comparison

| Option | Base Image | Size | Startup Time | Memory Usage | Use Case |
|--------|------------|------|--------------|--------------|----------|
| JVM | OpenJDK 21 | Large | Medium | High | Development, debugging |
| Legacy JAR | OpenJDK 21 | Large | Medium | High | Traditional deployment |
| Native | UBI Minimal | Medium | Very Fast | Low | Production, microservices |
| Native Micro | Quarkus Micro | Small | Very Fast | Very Low | Production, resource-constrained environments |

### Debug Mode

To enable debug mode for JVM-based containers, add the following environment variables:

```shell script
docker run -i --rm -p 8080:8080 -p 5005:5005 -e JAVA_DEBUG=true -e JAVA_DEBUG_PORT=*:5005 quarkus/ms-payments-jvm
```

## Provided Code

### REST

Easily start your REST Web Services

[Related guide section...](https://quarkus.io/guides/getting-started-reactive#reactive-jax-rs-resources)