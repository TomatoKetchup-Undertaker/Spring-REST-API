#!/bin/sh
set -eu
cd "$(dirname "$0")"
mvn --batch-mode test package
exec java -jar target/spring-boot-web-rest-api-hospital-appointment-booking-1.0.0.jar
