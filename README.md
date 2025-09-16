# Terraloom CMS API
This is a CMS API for my miniature e-commerce project Terraloom. The CMS API serves as the backend of the CMS webapp and handles :
- API Service for Category management
- API Service for Product management
- API Service for CMS User management
- API Service for Account management
- API Service for Order Report and Export Report

## Specification

The CMS API written in Java. With specification :
- Java (ver 21)
- SpringBoot framework + Tomcat webserver (ver 3)
- JPA + Hibernate for object relational mapping and database access

## Prepare the database

You need to have PostgreSQL. You can find the ddl for every table in this repository located in /src/main/resources/ddl.sql.
If you want to use other database, you can change **TERRALOOM_CMS_API_DB_DRIVER** in ENV with the driver of your database.

## Prepare the ENV Variable

In your machine , you need to manually add the environtment variable , you can use below command 
- If you are on windows

```
setx TERRALOOM_CMS_API_PORT ""
setx TERRALOOM_CMS_API_CONTEXT_PATH "/api"
setx TERRALOOM_CMS_API_DB_HOST ""
setx TERRALOOM_CMS_API_DB_USERNAME ""
setx TERRALOOM_CMS_API_DB_PASSWORD ""
setx TERRALOOM_CMS_API_DB_DRIVER "org.postgresql.Driver"
setx TERRALOOM_CMS_API_JWT_SECRET ""

```
- If you are on linux / unix

```
export TERRALOOM_CMS_API_PORT=
export TERRALOOM_CMS_API_CONTEXT_PATH="/api"
export TERRALOOM_CMS_API_DB_HOST=""
export TERRALOOM_CMS_API_DB_USERNAME ""
export TERRALOOM_CMS_API_DB_PASSWORD ""
export TERRALOOM_CMS_API_DB_DRIVER "org.postgresql.Driver"
export TERRALOOM_CMS_API_JWT_SECRET ""
```
- **TERRALOOM_CMS_API_PORT** is for configuring the running port, make sure the port is free.
- **TERRALOOM_CMS_API_DB_HOST** is for DB host.
- **TERRALOOM_CMS_API_DB_USERNAME** is for DB username.
- **TERRALOOM_CMS_API_DB_PASSWORD** is for DB password.
- **TERRALOOM_CMS_API_JWT_SECRET** is for your JWT secret.

- Below is the example : 
```
setx TERRALOOM_CMS_API_PORT "8080"
setx TERRALOOM_CMS_API_CONTEXT_PATH "/api"
setx TERRALOOM_CMS_API_DB_HOST "jdbc:postgresql://localhost:5432/newterraloom"
setx TERRALOOM_CMS_API_DB_USERNAME "postgres"
setx TERRALOOM_CMS_API_DB_PASSWORD "root"
setx TERRALOOM_CMS_API_DB_DRIVER "org.postgresql.Driver"
setx TERRALOOM_CMS_API_JWT_SECRET "averysecuresecret"
```

## Run in local

To run the application in your local :
- Make sure the database and env are done setup.
- Make sure you had JVM / JDK in your machine.
- Pull this repository
```
git pull {thisrepositoryurl}
```
- And run
```
./mvnw spring-boot:run
```
- Or you can build and run
```
# Linux
./mvnw clean package -DskipTests
nohup java -jar target/terraloomcmsapi-0.0.1-SNAPSHOT.jar > app.log 2>&1 &

# Windows (CMD)
./mvnw clean package -DskipTests
start java -jar target\terraloomcmsapi-0.0.1-SNAPSHOT.jar

# Windows (Powershell)
./mvnw clean package -DskipTests
Start-Process -FilePath "java" -ArgumentList "-jar target/terraloomcmsapi-0.0.1-SNAPSHOT.jar" -NoNewWindow -RedirectStandardOutput "app.log" -RedirectStandardError "err.log"
```
