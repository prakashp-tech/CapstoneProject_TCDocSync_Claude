---
paths:
  - "*/sdlc_workflow_*.md"
---

# SDLC workflow document rules

- One workflow document per Jira story at `<issue-key>/sdlc_workflow_<filename-key>.md` (key lowercased, `-` → `_`).
- Keep `## Workflow Status`, `### Approval Records`, and sections 01–10 in that order. No separate Intake section, status document, or per-phase report.
- Start with `## 01 Requirements`: the Requirements Analyst reads Jira directly and records source, Jira criteria, human clarifications (kept separate), and testable criteria.
- The orchestrator owns Workflow Status and approval records. Specialists edit only their assigned section plus code/test artifacts their role permits.
- Update in place. If an edit can't be saved, report the blocker; never recreate the file or mark the phase complete. Read back before advancing.
- Record each approval with approver, section/revision, and decision evidence. Plan approval and implementation authorization are separate.
- Each PASS names the reviewer/test runner, section/case/revision assessed, and evidence path. PASS is not human approval.
- Keep source, scripts, and raw evidence at existing paths; reference them rather than copying.
- After material rework, reopen affected approvals and downstream evidence. Never reuse another story's approvals.
