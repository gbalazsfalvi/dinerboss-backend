# Diner Boss — backend

Spring Boot backend of **Diner Boss**, my BSc thesis in Computer Science at the University of Miskolc (2021): an operations platform for fast-food businesses, smaller restaurants and hospitality SMEs, including companies that run several locations.

Thesis title (Hungarian original): *Webalkalmazások Optimalizálása, Étteremlánc Menedzsment Szoftver* — Web Application Optimisation and Restaurant Chain Management Software. The Angular client is in [dinerboss-frontend](https://github.com/gbalazsfalvi/dinerboss-frontend); a summary is on [balazsfalvi.hu](https://balazsfalvi.hu/work/restaurant-platform/).

## What it does

- Companies, stores and employees, with separate operator (superadmin), owner and employee access.
- Ingredients and equipment, storages and stock movements.
- Cash-register checkout, transactions and daily reports.
- Registration and login secured with Spring Security.

## Structure and stack

A Maven multi-module build in [`dinnerboss/`](dinnerboss):

- `springboot` — REST API, security and configuration
- `service-api` / `service-api-impl` — business services
- `repository` — MyBatis data access and Flyway migrations

Java 11 · Spring Boot · Spring Security · MyBatis · MySQL · Flyway · OpenAPI Generator · MapStruct · Maven

## Run locally

Requirements: JDK 11 or newer, Maven and a MySQL database.

```sh
export DB_URL="jdbc:mysql://localhost:3306/dinerboss"
export DB_USERNAME=dinerboss
export DB_PASSWORD=change-me
mvn -f dinnerboss/pom.xml -DskipTests package
java -jar dinnerboss/springboot/target/dinnerboss-springboot-1.0-SNAPSHOT.jar
```

## About this public copy

- The commit history from November 2020 to March 2021 is kept with its original dates.
- Before publication, database credentials, IDE settings and build output were removed from every commit, and the author identity was unified. The configuration now reads the database settings from environment variables.
