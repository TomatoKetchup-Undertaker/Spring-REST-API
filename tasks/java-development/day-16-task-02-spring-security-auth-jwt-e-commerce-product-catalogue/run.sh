#!/bin/sh
set -eu
cd "$(dirname "$0")"
mvn --batch-mode test package
if [ -z "${JWT_SECRET:-}" ]; then echo 'Set JWT_SECRET to a base64-encoded key with at least 32 random bytes.' >&2; exit 2; fi
exec java -jar target/spring-security-auth-jwt-e-commerce-product-catalogue-1.0.0.jar
