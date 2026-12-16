---
paths:
  - "frontend/package.json"
  - "frontend/src/**"
  - "frontend/vitest.config.ts"
  - "automation/pom.xml"
  - "automation/src/**"
---

# Automation scope

- Component tests: `npm run test:unit --prefix frontend` (or `npm run test:unit` from `frontend/`).
- Browser automation is Maven-based under `automation/pom.xml`; inspect its real dependencies and runner options before executing.
- Component and browser tests are separate. Browser automation uses headed Google Chrome only.
- Record actual commands, working directory, versions, outcomes, output, and evidence paths. Never infer a result.
- Don't install dependencies or change test configuration unless separately authorized.
