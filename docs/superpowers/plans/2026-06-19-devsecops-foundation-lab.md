# DevSecOps Foundation Lab Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build the first runnable DevSecOps lab with Node.js/Express and Java/Spring Boot services, local Docker Compose, GitHub Actions security checks, and guided lab documentation.

**Architecture:** The repository root contains two independent API services under `apps/`, shared orchestration at the root, CI under `.github/workflows`, and learning material under `docs/labs`. Each service owns its source, tests, dependencies, and Dockerfile so the same DevSecOps controls can be compared across stacks.

**Tech Stack:** Node.js, Express, Jest, Supertest, Java 17, Spring Boot 3, Maven, Docker Compose, GitHub Actions, Gitleaks, Semgrep, Trivy, npm audit, OWASP Dependency-Check.

---

## File Structure

- Create `apps/node-express-api/` for the Node API, its Jest tests, and Docker image.
- Create `apps/spring-boot-api/` for the Spring Boot API, Maven build, tests, and Docker image.
- Create `.github/workflows/ci.yml` for build, test, and DevSecOps scanning jobs.
- Create `docker-compose.yml` for running both APIs locally.
- Create `README.md` for setup, commands, and lab order.
- Create `docs/labs/*.md` for five hybrid guided/challenge lessons.
- Modify `docs/superpowers/specs/2026-06-19-devsecops-lab-design.md` only if implementation details require a clarifying note.

## Tasks

### Task 1: Node Express API

**Files:**
- Create: `apps/node-express-api/package.json`
- Create: `apps/node-express-api/src/app.js`
- Create: `apps/node-express-api/src/server.js`
- Create: `apps/node-express-api/src/config.js`
- Create: `apps/node-express-api/test/app.test.js`
- Create: `apps/node-express-api/Dockerfile`
- Create: `apps/node-express-api/.dockerignore`

- [ ] Create a small Express API exposing `GET /health`, `GET /profile/:id`, and `POST /login`.
- [ ] Add Jest/Supertest tests for health, profile, login success, and login failure.
- [ ] Add a fake lab-only secret value in config with clear comments for secret scanning exercises.
- [ ] Add Dockerfile using a non-root user.
- [ ] Run `npm.cmd install` and `npm.cmd test` inside `apps/node-express-api`.

### Task 2: Spring Boot API

**Files:**
- Create: `apps/spring-boot-api/pom.xml`
- Create: `apps/spring-boot-api/src/main/java/lab/devsecops/DemoApplication.java`
- Create: `apps/spring-boot-api/src/main/java/lab/devsecops/api/HealthController.java`
- Create: `apps/spring-boot-api/src/main/java/lab/devsecops/api/ProfileController.java`
- Create: `apps/spring-boot-api/src/main/java/lab/devsecops/api/AuthController.java`
- Create: `apps/spring-boot-api/src/main/java/lab/devsecops/config/LabSecurityProperties.java`
- Create: `apps/spring-boot-api/src/test/java/lab/devsecops/api/ApiControllerTest.java`
- Create: `apps/spring-boot-api/Dockerfile`
- Create: `apps/spring-boot-api/.dockerignore`
- Create: `apps/spring-boot-api/mvnw.cmd`

- [ ] Create a Spring Boot 3 API exposing `GET /health`, `GET /profile/{id}`, and `POST /login`.
- [ ] Add MockMvc tests for health, profile, login success, and login failure.
- [ ] Add lab-only fake secret configuration with comments for scanning exercises.
- [ ] Add Dockerfile using the Maven build output and a non-root runtime user.
- [ ] Add a Windows Maven wrapper shim (`mvnw.cmd`) that delegates to installed Maven for this Windows lab environment.
- [ ] Run `mvnw.cmd test` inside `apps/spring-boot-api`.

### Task 3: Local Orchestration And CI

**Files:**
- Create: `docker-compose.yml`
- Create: `.github/workflows/ci.yml`
- Create: `.gitleaks.toml`
- Create: `.semgrep.yml`

- [ ] Add Docker Compose services for Node on port `3000` and Spring on port `8080`.
- [ ] Add CI jobs for Node build/test, Java build/test, Gitleaks, npm audit, OWASP Dependency-Check, Semgrep, and Trivy.
- [ ] Configure scan jobs to be learning-friendly where appropriate, while still showing how to tighten quality gates.
- [ ] Add local Semgrep rules that intentionally flag documented lab patterns.

### Task 4: Learning Documentation

**Files:**
- Create: `README.md`
- Create: `docs/labs/01-secret-scanning.md`
- Create: `docs/labs/02-dependency-scanning.md`
- Create: `docs/labs/03-sast.md`
- Create: `docs/labs/04-container-scanning.md`
- Create: `docs/labs/05-pipeline-quality-gates.md`

- [ ] Document prerequisites, local run commands, test commands, and lab order.
- [ ] Each lab guide includes goal, tool, guided exercise, expected result, challenge, fix explanation, and reflection.
- [ ] Keep all secrets fake and local-only.

### Task 5: Verification And Commit

**Files:**
- Use all files created above.

- [ ] Run `npm.cmd test` in `apps/node-express-api`.
- [ ] Run `mvnw.cmd test` in `apps/spring-boot-api`.
- [ ] Run `docker compose config` at repo root.
- [ ] Run `git status --short` and review diff.
- [ ] Commit the implementation with message `Implement DevSecOps foundation lab`.
