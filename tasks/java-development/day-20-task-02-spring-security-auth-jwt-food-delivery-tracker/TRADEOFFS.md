# Trade-offs and next steps

- The project uses a small deterministic model so tests run without production data or external accounts.
- The JPA task uses H2 for a repeatable local database; a production deployment should select and configure its database explicitly.
- The JWT resource server validates bearer tokens but does not implement identity provisioning or a production token issuer.
- The benchmark is machine-specific and uses synthetic records. Compare runs on the same hardware and add representative, privacy-reviewed data before production decisions.
- Next steps: add migrations, observability, deployment automation, and integration tests against the intended runtime services.
