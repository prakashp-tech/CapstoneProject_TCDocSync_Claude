---
name: story-workflow
description: Initialize or continue one workflow document per Jira story, starting with Requirements and preserving specialist handoffs, evidence, and approvals.
---

# Story workflow

## Initialize or continue
1. Use the Jira key, Atlassian site, and repository-relative workflow path `<KEY>/sdlc_workflow_<key_lowercase_underscored>.md`. Pass the same path to every specialist.
2. If the file does not exist, create its parent folder and initialize it once from `assets/workflow-template.md`. Replace `<JIRA-KEY>` in the title. Read it back and verify the first phase heading is `## 01 Requirements`.
3. If it exists, read Workflow Status, approval records, and relevant sections. Continue from the recorded state. Never recreate the file or reset completed work.

## Requirements handoff
1. Delegate directly to the `requirements-analyst` subagent with the Jira key, site, exact workflow path, and `## 01 Requirements`. There is no Intake phase.
2. A Jira lookup failure blocks the handoff; an unavailable edit tool does not invalidate a successful lookup or complete draft.
3. If the analyst saved the section, verify by reading the file. If it returns `DRAFT — NOT SAVED`, save the Markdown unchanged into its section only (Edit), read back, and verify.
4. A chat draft is not a saved section. If you cannot save or verify, report the blocker and stop.
5. Present the saved section for human review. Leave approval pending until the human explicitly approves. Do not delegate Architecture before that.

## Subsequent handoffs
1. Follow the orchestrator's phase ownership and approval gates. Invoke one specialist at a time with the exact heading and required inputs.
2. Verify each saved section before changing Workflow Status. Return missing specialist work to its owner.
3. Keep approval records under orchestrator ownership. Plan approval and authorization to begin implementation are separate decisions.
4. Reopen affected approvals and downstream evidence after material rework. Reference source files, scripts, and raw evidence at existing paths; do not copy them into the story folder.
