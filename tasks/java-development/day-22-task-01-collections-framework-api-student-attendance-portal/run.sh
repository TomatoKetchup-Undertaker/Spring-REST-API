#!/bin/sh
set -eu
cd "$(dirname "$0")"
mvn --batch-mode test package
exec java -jar target/collections-framework-api-student-attendance-portal-1.0.0.jar
