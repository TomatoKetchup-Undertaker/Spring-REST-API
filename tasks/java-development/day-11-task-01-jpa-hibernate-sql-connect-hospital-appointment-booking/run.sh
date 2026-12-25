#!/bin/sh
set -eu
cd "$(dirname "$0")"
mvn --batch-mode test package
exec java -jar target/jpa-hibernate-sql-connect-hospital-appointment-booking-1.0.0.jar
