#!/bin/sh
set -eu
cd "$(dirname "$0")"
mvn --batch-mode test package
exec java -jar target/junit-test-suites-mockito-personal-finance-tracker-1.0.0.jar
