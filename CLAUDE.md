# Capstone: Jira-driven SDLC workflow (Claude Code edition)

React login app (`frontend/`) + Selenium Java browser tests (`automation/`), built story-by-story through a gated, multi-agent SDLC workflow. This is the Claude Code port of the earlier GitHub Copilot version (those files remain in `.github/` for reference only).

## Layout
- `frontend/` — React/Vite/Vitest app. Unit tests: `npm run test:unit --prefix frontend`.
- `automation/` — Maven + Selenium (headed Chrome). Scripts in `automation/src/main/java/`.
- `<JIRA-KEY>/sdlc_workflow_<key>.md` — one workflow doc per story (e.g. `SCRUM-41/`).
- `.claude/agents/` — the orchestrator agent plus 10 specialist subagents. `.claude/skills/` — story-workflow, headed-chrome-evidence. `.claude/rules/` — path-scoped rules. `.mcp.json` — Atlassian (Jira) MCP server.

## How to run a story
1. Open the repo in VS Code with the Claude Code extension (or run `claude` in the terminal). Approve the `atlassian` MCP server on first use and authenticate (`/mcp`).
2. The `sdlc-orchestrator` agent is the session default (`.claude/settings.json`; or run `claude --agent sdlc-orchestrator`). Tell it: "SCRUM-42 prakashqae90.atlassian.net".
3. The orchestrator delegates one phase at a time and stops at every human approval gate. Reply with an explicit approval to proceed.

## Non-negotiables
- Human approval gates are never inferred; only the orchestrator edits Workflow Status/Approval Records.
- Browser automation is headed Google Chrome only; never report an unrun test as passed.
- No commit/push/merge unless the human explicitly asks. The `github-pr-agent` may push the feature branch and open a PR (via `gh`) only after the human approves the section 10 draft; nothing is ever merged automatically. Repo host is GitHub: work on a feature branch, never on `main`.
