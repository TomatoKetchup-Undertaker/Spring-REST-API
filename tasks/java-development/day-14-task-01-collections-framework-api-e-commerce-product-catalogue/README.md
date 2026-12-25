        # Collections Framework API: E-commerce Product Catalogue

        Java 21 project for **E-commerce Product Catalogue**. The implementation uses small, testable classes and validates inputs at the boundary. Spring applications use the Spring Boot 4.2.0 Maven parent and the official MVC, JPA, or Security starters where the task requires them.

        ## Prerequisites

        - JDK 21 or newer
        - Apache Maven 3.6.3 or newer

        ## Run and test

        ```sh
        mvn test
mvn package
java -jar target/collections-framework-api-e-commerce-product-catalogue-1.0.0.jar
        ```

        `mvn test` runs the automated checks. `./run.sh` is available for tasks that include the production one-command launcher.

        ## Design notes

        The project keeps the business rules in plain Java classes so they are easy to test. Collections use explicit ordering and input checks. Spring endpoints use request validation and narrow route permissions. Data stays local; no external account or database credentials are included.

## Error handling and logs

Invalid input is rejected with a clear exception or HTTP response. `TaskLogger` catches and logs unexpected runtime failures for batch operations.

## Configuration

`src/main/resources/task.properties` holds the task context and target scale. `TASK_TARGET_RECORDS` can override the benchmark target without editing source.

## Continuous integration

GitHub Actions uses Temurin Java 21 and runs `mvn --batch-mode test` on pushes and pull requests.

## Performance benchmark

`ScaleBenchmark` processes a deterministic collection workload and reports rows and elapsed seconds. Run `java -cp target/classes com.localforge.ten.ScaleBenchmark 50000` after `mvn test`.

## One-command run

Run `./run.sh` to execute tests, package the application, and start it. The security task requires `JWT_SECRET` to be set first.

## Security review

See [SECURITY_REVIEW.md](SECURITY_REVIEW.md) for the input, secrets, and access-control review.

## Trade-offs and limits

See [TRADEOFFS.md](TRADEOFFS.md) for choices, known limits, and next steps.

## Measured performance

Processed `10,000` records in `0.071` seconds on this machine.
