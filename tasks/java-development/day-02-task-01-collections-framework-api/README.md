        # Collections Framework API

        Java 21 project for **sample business domain**. The implementation uses small, testable classes and validates inputs at the boundary. Spring applications use the Spring Boot 4.2.0 Maven parent and the official MVC, JPA, or Security starters where the task requires them.

        ## Prerequisites

        - JDK 21 or newer
        - Apache Maven 3.6.3 or newer

        ## Run and test

        ```sh
        mvn test
mvn package
java -jar target/collections-framework-api-1.0.0.jar
        ```

        `mvn test` runs the automated checks. `./run.sh` is available for tasks that include the production one-command launcher.

        ## Design notes

        The project keeps the business rules in plain Java classes so they are easy to test. Collections use explicit ordering and input checks. Spring endpoints use request validation and narrow route permissions. Data stays local; no external account or database credentials are included.
