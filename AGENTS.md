# AGENTS.md

## Cursor Cloud specific instructions

### Project layout
- This is a single **Spring Boot 4.0.6 / Java 21** REST app (Spring Security + Spring Data JPA + H2).
- The Maven project is nested two levels deep: `spring-security-main/spring-security-main/` (this is where `pom.xml` lives). Run all Maven commands from there.
- Maven is installed system-wide (`mvn`, 3.8.7). The bundled `mvnw` wrapper is NOT usable — there is no `.mvn/wrapper/maven-wrapper.properties` — so use the system `mvn`, not `./mvnw`.

### Build / test / run (from `spring-security-main/spring-security-main/`)
- Compile: `mvn -B compile`
- Test: `mvn -B test` (one `@SpringBootTest` context-load test; uses an in-memory H2 DB, no external services needed).
- Run: `mvn -B spring-boot:run` — starts Tomcat on port `8080`.
- There is no separate lint step configured.

### Gotchas
- The repo **commits build artifacts** under `target/classes/`. Any compile/test/run will modify those tracked `.class` files. Do not stage them — restore with `git checkout -- spring-security-main/spring-security-main/target/classes` before committing, and keep PRs to source files only.
- H2 runs in-memory (`jdbc:h2:mem:...`); data is wiped on every restart, so re-register users after a restart.

### API quick reference (no UI — REST only)
- `POST /auth/register` body `{"login","password","role"}` where role is `ADMIN` or `USER` — public.
- `POST /auth/login` body `{"login","password"}` — public; returns 200 on valid credentials, 403 otherwise.
- All other routes require authentication; the app is configured stateless.
