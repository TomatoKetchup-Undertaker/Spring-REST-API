#!/bin/sh
set -eu
cd "$(dirname "$0")"
mvn --batch-mode test package
exec java -jar target/junit-test-suites-mockito-student-attendance-portal-1.0.0.jar
