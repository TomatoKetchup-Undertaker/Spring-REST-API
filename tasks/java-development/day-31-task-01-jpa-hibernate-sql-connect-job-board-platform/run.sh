#!/bin/sh
set -eu
cd "$(dirname "$0")"
mvn --batch-mode test package
exec java -jar target/jpa-hibernate-sql-connect-job-board-platform-1.0.0.jar
