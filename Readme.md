Using dotenv in a Spring Boot Project

1. What dotenv does

A .env file is a convenient way to keep local environment variables
outside your Java source code.

For example:

DB_URL=jdbc:postgresql://localhost:5432/transaction_database
DB_USERNAME=postgres
DB_PASSWORD=your_password

Spring Boot already supports environment variables as an external
configuration source. A dotenv library is therefore mainly useful when
you want Spring Boot to load variables from a local .env file during
development. Spring Boot's official documentation describes environment
variables, application.properties, YAML, and other external
configuration sources. Spring Boot --- Externalized
Configuration

This guide uses Spring-Dotenv, which exposes .env values as a
Spring PropertySource. It supports Spring Boot 3 and 4 with Java 17+.
Spring-Dotenv

2. Add the dependency

For Maven, add the Spring-Dotenv dependency to pom.xml.

Use the current version from the project's Maven Central information
rather than copying an old version from a tutorial.

Example:

<dependency>
    <groupId>me.paulschwarz</groupId>
    <artifactId>spring-dotenv</artifactId>
    <version>REPLACE_WITH_CURRENT_VERSION</version>
</dependency>

Check the project's official repository for the current
dependency/version:

https://github.com/paulschwarz/spring-dotenv

The library integrates dotenv-java with Spring and exposes .env
variables through Spring's configuration environment.

3. Create the .env file

Put .env at the root of your project:

my-project/
├── .env
├── .gitignore
├── pom.xml
└── src/
└── main/
├── java/
└── resources/
└── application.properties

Example .env:

DB_URL=jdbc:postgresql://localhost:5432/transaction_database
DB_USERNAME=postgres
DB_PASSWORD=your_password

Do not put quotes around values unless the value actually requires
them.

4. Never commit .env

Add .env to .gitignore:

.env

A good practice is to commit a .env.example file containing only the
variable names and non-secret example values:

DB_URL=jdbc:postgresql://localhost:5432/transaction_database
DB_USERNAME=postgres
DB_PASSWORD=

The real .env remains local.

Spring-Dotenv explicitly describes .env as a development convenience
and recommends not committing it to source control.

5. Connect the variables to Spring Boot

The cleanest approach is to reference the environment variables from
application.properties.

spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

Spring Boot supports the ${...} placeholder syntax in configuration
files. A default can also be supplied after ::

spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/transaction_database}

Spring Boot resolves these placeholders through its Environment.

6. Complete PostgreSQL example

For the transaction project, your files can look like this.

.env

DB_URL=jdbc:postgresql://localhost:5432/transaction_database
DB_USERNAME=postgres
DB_PASSWORD=your_password

application.properties

spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.datasource.driver-class-name=org.postgresql.Driver

You can then inject JdbcTemplate normally:

@Repository
public class TransactionRepository {

    private final JdbcTemplate jdbcTemplate;

    public TransactionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
}

Spring Boot will configure the DataSource from the datasource
properties, and JdbcTemplate can then use that datasource.

7. Reading a custom variable in Java

Suppose .env contains:

APP_NAME=Transaction API

You can expose it through application.properties:

app.name=${APP_NAME}

Then use @Value:

@Component
public class AppInfo {

    @Value("${app.name}")
    private String appName;
}

Spring Boot officially supports injecting configuration values with
@Value, accessing them through Environment, or binding structured
configuration with @ConfigurationProperties.

For larger configurations, prefer @ConfigurationProperties because it
gives you a structured configuration object.

8. Important distinction: .env vs Spring Boot configuration

Do not confuse these two things.

.env

DB_URL=jdbc:postgresql://localhost:5432/transaction_database
DB_USERNAME=postgres
DB_PASSWORD=secret

This defines environment variables for local development when using a
dotenv integration.

application.properties

spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

This tells Spring Boot which configuration properties should receive
those values.

The flow is:

.env
↓
Spring-Dotenv
↓
Spring Environment
↓
application.properties placeholders
↓
spring.datasource.*
↓
DataSource
↓
JdbcTemplate
↓
PostgreSQL

9. Production

For production, you normally do not need a .env file.

Set the environment variables directly in the operating system,
container, CI/CD system, or hosting platform:

DB_URL=...
DB_USERNAME=...
DB_PASSWORD=...

Spring Boot natively supports environment variables, so the application
can use the same:

spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

This keeps the application code unchanged between development and
production.

10. Common mistakes

Mistake 1 --- Putting .env inside src/main/java

Wrong:

src/main/java/.env

Prefer:

.env

at the project root.

Mistake 2 --- Committing .env

Never commit real passwords or database secrets.

Use:

.env

and commit .env.example instead.

Mistake 3 --- Expecting Spring Boot to automatically load every .env file

Spring Boot natively understands environment variables and its own
configuration files. A plain .env file is not the same thing as an
operating-system environment-variable source.

If you want .env support, use a dotenv integration such as
Spring-Dotenv, or use another explicit configuration mechanism supported
by your deployment environment.

Mistake 4 --- Hard-coding the password

Avoid:

spring.datasource.password=myPassword123

Prefer:

spring.datasource.password=${DB_PASSWORD}

11. Recommended setup for the exam project

For the transaction_database project, use:

transaction-project/
├── .env
├── .env.example
├── .gitignore
├── pom.xml
└── src/
└── main/
├── java/
│   └── ...
└── resources/
└── application.properties

.env:

DB_URL=jdbc:postgresql://localhost:5432/transaction_database
DB_USERNAME=postgres
DB_PASSWORD=your_password

.gitignore:

.env

application.properties:

spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=org.postgresql.Driver

Then your architecture remains:

.env
↓
Spring configuration
↓
DataSource
↓
JdbcTemplate
↓
Repository
↓
Service
↓
Controller

Sources

Spring Boot --- Externalized Configuration
https://docs.spring.io/spring-boot/reference/features/external-config.html

Spring Boot --- SQL Databases / DataSource configuration
https://docs.spring.io/spring-boot/reference/data/sql.html

Spring-Dotenv --- official GitHub repository and usage
documentation
https://github.com/paulschwarz/spring-dotenv

Spring Framework --- JDBC / JdbcTemplate
https://docs.spring.io/spring-framework/reference/data