# Security review

- No credentials or API tokens are committed. JWT signing/verification reads `JWT_SECRET` from the environment.
- User-facing inputs are validated, and invalid values return an error instead of being silently accepted.
- Data access uses repository methods or in-memory collections; no user-provided SQL is executed.
- The web task config uses role checks and stateless bearer-token validation. CORS is limited to a configurable local origin.
- Logs record operation failures without logging request secrets or bearer tokens.

Scope: source-level review for the **E-commerce Product Catalogue** exercise; this is not a third-party penetration test.
