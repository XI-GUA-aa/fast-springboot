# fast-springboot

Spring Boot backend project for the 多角色权限通用系统.

## Requirements

- JDK 21
- MySQL
- IntelliJ IDEA or Maven

## Database setup

Create a MySQL database named fast. The application reads the database URL, username, and password from environment variables.

The .env.example file is a template. Spring Boot does not load .env files automatically, so copy its values into IntelliJ IDEA:

1. Open Run > Edit Configurations.
2. Select the SpringbootApplication run configuration.
3. Add DB_URL, DB_USERNAME, DB_PASSWORD, and TOKEN_SECRET under Environment variables.
4. Save and run the application.

Do not commit a real .env file or database password.

## Run from PowerShell

~~~powershell
$env:DB_URL = 'jdbc:mysql://localhost:3306/fast?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8'
$env:DB_USERNAME = 'root'
$env:DB_PASSWORD = 'your-local-mysql-password'
$env:TOKEN_SECRET = 'replace-with-a-random-secret-of-at-least-32-characters'
.\mvnw.cmd spring-boot:run
~~~

The application uses port 8080 by default. Create the fast database before starting it.
