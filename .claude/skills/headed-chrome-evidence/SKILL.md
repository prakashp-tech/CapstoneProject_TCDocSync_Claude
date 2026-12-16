---
name: headed-chrome-evidence
description: Runs browser automation with headed Google Chrome and records reproducible, case-level evidence without assuming headless behavior.
---

# Headed Chrome evidence

1. Inspect the real Maven, Selenium, browser, and ChromeDriver configuration before running.
2. Use Google Chrome in headed mode. Never substitute Firefox or use headless mode.
3. Use only the approved case IDs and the current implementation.
4. Execute with an explicit working directory and record the actual command.
5. Capture browser version, driver compatibility, launch evidence, runner output, and output/evidence paths.
6. Report each case as PASS, FAIL, NOT RUN, or BLOCKED. If execution cannot start, record NOT RUN and the blocker.
