# Capstone — Jira-driven SDLC workflow with Claude Code

Login-page React app plus a gated multi-agent SDLC workflow (requirements → architecture → design review → plan → implementation → code review → functional tests → Selenium automation → final verification → PR draft), now driven by **Claude Code** and hosted on **GitHub**.

See [CLAUDE.md](CLAUDE.md) for layout and usage.

## Quick start (VS Code)
1. Install the **Claude Code** VS Code extension; open this folder.
2. Frontend: `cd frontend && npm install && npm run dev` (tests: `npm run test:unit`).
3. In Claude Code, run `/mcp` to authenticate the Atlassian server, then tell the default `sdlc-orchestrator` agent: `<JIRA-KEY> <site>.atlassian.net`.

## Publish to GitHub
```
git remote set-url origin https://github.com/<your-user>/<your-repo>.git   # or: git remote add origin ...
git push -u origin main
```
Work on a feature branch per story and open a pull request into `main` (the `github-pr-agent` drafts the description).
