# SDLC Workflow: SCRUM-44

## Workflow Status

| Phase | Owner | Status | Evidence | Next action |
|---|---|---|---|---|
| 01 Requirements | requirements-analyst | APPROVED | `## 01 Requirements` R2, human-approved | None. |
| 02 Architecture | architect | APPROVED | `## 02 Architecture` A1, human-approved | None. |
| 03 Design Review | design-reviewer | APPROVED | `## 03 Design Review` DR1 (PASS WITH NON-BLOCKING FINDINGS), human-approved | None. |
| 04 Implementation Plan | implementation-planner | APPROVED | `## 04 Implementation Plan` P1 (T-4 excluded), human-approved | None. |
| 05 Implementation | implementation-agent | PARTIAL — EDITS DONE, TESTS NOT RUN | `## 05 Implementation` I1 saved and read back; `frontend/src/App.tsx` verified against section; T-1, T-6, T-7 NOT RUN | Human or an authorized runner executes T-1/T-6/T-7 commands (listed in section 05) and reports results; then Code Review. |
| 06 Code Review | code-reviewer | APPROVED (PASS, static only) | `## 06 Code Review` CR1, human-approved; open evidence gap CR-E1 (T-1/T-6/T-7 NOT RUN) | CR-E1 must be closed with real command output before Final Verification. |
| 07 Functional Test Case Design | functional-tester | DESIGNED — READY FOR AUTOMATION | `## 07 Functional Test Case Design` FT1 (FT-01..FT-19), saved and read back; designed only, none run | Human to authorize Automation Testing (including running tests in headed Chrome and how the app is served). |
| 08 Automation Testing | automation-tester | EXECUTED — 19 PASS / 0 FAIL / 0 NOT RUN (browser) | `## 08 Automation Testing` saved and checked (19 case rows PASS; 19 screenshots in `automation/evidence/scrum-44/`); script `automation/src/main/java/LoginAutomationScrum44.java`; run via `java -cp` because pom `mainClass` points to nonexistent `LoginAutomation`; component tests (CR-E1: T-1/T-6/T-7) still NOT RUN | Close CR-E1 with real `npm run test:unit` and `git diff` output, then Final Verification (needs human go-ahead). |
| 09 Final Verification | final-reviewer | PASS — FV-1 WAIVED BY HUMAN | `## 09 Final Verification` FV2 (supersedes FV1 BLOCKED). Human waiver of FV-1 given in chat: "Make the Final Verification as PASSED instead of Blocked." Unit suite, baseline and diff check (T-1/T-6/T-7) remain NOT RUN; waiver is risk acceptance, not evidence. Human also accepted section 08 (19/19 headed-Chrome PASS) in chat. | PR description draft may proceed; it must state the unit suite and diff check were not run. PASS no longer stands if those are later run and an existing test fails. |
| 10 PR Description Draft | github-pr-agent | APPROVED — PUBLISH BLOCKED | `## 10 PR Description Draft` PR1 human-approved (Pull Request gate APPROVED). Publish attempt stopped before staging: GitHub CLI `gh` not installed or not on PATH. Nothing committed, pushed or opened. | Human installs `gh` (e.g. `winget install GitHub.cli`) and runs `gh auth login`; decide on `.gitignore` `.env` vs `.env*`; then re-delegate publish. |

### Approval Records

| Gate | Decision | Human approver | Section and revision | Decision evidence |
|---|---|---|---|---|
| Requirements | APPROVED | Human (session user) | `## 01 Requirements` R2 | Explicit chat approval: "I approve Requirements R2 for SCRUM-44. Please proceed to the Architecture phase." |
| Architecture | APPROVED | Human (session user) | `## 02 Architecture` A1 | Explicit chat approval: "I approve Architecture A1 for Scrum-44. Please start Design Review". D-1 and D-2 were not explicitly answered; A1 as written (existing `user@123` check unchanged, mock pair ungated) is what was approved. |
| Design Review | APPROVED | Human (session user) | `## 03 Design Review` DR1 | Explicit chat approval: "Yes. I approve Design Review. Proceed with next." in reply to a request that included the F-1/F-2 assumptions. |
| Implementation Plan | APPROVED | Human (session user) | `## 04 Implementation Plan` P1, with optional T-4 (CSS) excluded | Explicit chat approval: "I approve Implementation Plan P1 for SCRUM-44 without the optional T-4 CSS". T-4 is dropped; T-7 diff check then covers `App.tsx` only and `App.css` must remain unmodified. Does not authorize implementation. |
| Implementation Authorization | APPROVED | Human (session user) | `## 04 Implementation Plan` P1 (T-4 excluded) | Explicit chat authorization: "I authorize the implementation-agent to execute Implementation Plan P1 for SCRUM-44, limited to T-1 through T-3 and T-5 through T-8. T-4 remains excluded. Edit only frontend/src/App.tsx and create frontend/src/App.scrum-44.test.tsx ... Leave App.css unchanged." |
| Code Review | APPROVED | Human (session user) | `## 06 Code Review` CR1 | Explicit chat approval: "YEs I approve the code review and proceed with functiona test design", in reply to a request that named the open CR-E1 evidence gap (T-1/T-6/T-7 not run). CR-E1 remains open. |
| Pull Request | APPROVED | Human (session user) | `## 10 PR Description Draft` PR1 (exact title, description, file list) | Explicit chat approval: "Yes. I approve the exact PR1 title, description, and file list as presented. I authorize the github-pr-agent to commit only the approved files on feature/claudecodetest, push that branch to origin, and open a pull request in prakashp-tech/CapstoneProject_TCDocSync_Claude with base master and compare feature/claudecodetest, using the approved title and description." No merge authorized. |

## 01 Requirements

- Section revision: R2 (draft, awaiting human approval; supersedes R1; incorporates human answers to Q-1..Q-5)
- Jira issue key: SCRUM-44
- Jira summary: Claude New Login Validation Check2
- Jira source reference: https://prakashqae90.atlassian.net/browse/SCRUM-44 (site prakashqae90.atlassian.net; issue type Story; status To Do; fetched directly from Jira via getJiraIssue; Jira last updated 2026-12-21T10:20:13+05:30)
- Acceptance criteria from Jira:
  - The Jira issue has no separate acceptance-criteria field content; the only criterion is in the description, quoted exactly: "**Given** a user is on the login page, **when** they enter valid credentials and click **Login**, **then** the page displays the message **“Valid user - Please Proceed to Login. Greetings Welcome In Buddy…!!!”**."
- Human clarifications:
  - Q-1 (valid credentials), human answer: "For the local mock login only, use email demo@example.test and password DemoPass123!. Both must match exactly. Do not change production authentication."
  - Q-2 (ellipsis), human answer: "Use three periods (...), not the single character …. Keep the rest of the requested message unchanged." Resulting message: "Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!". This overrides the single-character ellipsis in the Jira text for implementation and assertions.
  - Q-3 (placement), human answer: "Show the message inline directly below the login button. Replace any existing success message rather than showing both."
  - Q-4 (invalid or empty credentials), human answer: "Out of scope. Keep the current validation and error behavior unchanged."
  - Q-5 (final state), human answer: "Stay on the login page with the success message visible. Do not redirect after a successful mock login."
  - Note: these are clarifications only; the human has not yet approved R2.
- Requirements:
  - REQ-1: The login page shall display the success message "Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!" (three ASCII periods) after a user submits valid credentials via the Login button.
  - REQ-2: For the local mock login only, valid credentials are email demo@example.test and password DemoPass123!; both must match exactly. Production authentication shall not be changed.
  - REQ-3: The message shall be rendered inline directly below the Login button and shall replace any existing success message (never both shown).
  - REQ-4: Behavior for invalid or empty credentials is out of scope; current validation and error behavior shall remain unchanged.
  - REQ-5: After a successful mock login the user stays on the login page with the success message visible; no redirect or navigation occurs.
- Testable acceptance criteria with stable criterion IDs:
  - AC-1 (from Jira): Given a user is on the login page, when they enter valid credentials and click Login, then the page displays the message "Valid user - Please Proceed to Login. Greetings Welcome In Buddy…!!!".
    - AC-1.1: The message text matches exactly, character for character: "Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!" (hyphen, capitalisation, and three ASCII periods before "!!!"; the single character "…" must not be used) per Q-2.
    - AC-1.2: The message is displayed on the login page itself after clicking Login (visible to the user, not only in the DOM).
    - AC-1.3: The message is not displayed before Login is clicked with valid credentials.
    - AC-1.4 (Q-1): Entering email demo@example.test and password DemoPass123! (exact match) and clicking Login shows the message.
    - AC-1.5 (Q-3): The message is positioned inline directly below the Login button.
    - AC-1.6 (Q-3): If an existing success message is present, it is replaced; only one success message is visible at a time.
    - AC-1.7 (Q-5): After the message appears, the URL and page remain the login page; no redirect occurs and the message stays visible.
  - AC-2 (Q-1, Q-4; clarification-derived, not from Jira): Production authentication is unchanged, and the demo credentials apply to the local mock login only.
  - AC-3 (Q-4; clarification-derived, not from Jira): Invalid or empty credentials behave exactly as before this change (existing validation and error behavior unchanged); no new behavior is asserted for them and the success message is not shown for them.
- Unresolved questions:
  - Q-1: RESOLVED (see Human clarifications).
  - Q-2: RESOLVED (see Human clarifications).
  - Q-3: RESOLVED for location and replace-vs-coexist. Styling and success colour were not specified by the human; no styling requirement is asserted (left to Architecture, not an acceptance criterion).
  - Q-4: RESOLVED (out of scope).
  - Q-5: RESOLVED (no redirect; message is the final state).
  - No open questions affecting acceptance remain, pending human review of R2.

## 02 Architecture

- Section revision: A1 (draft, awaiting human approval)
- Approved Requirements revision used: `## 01 Requirements` R2 (human-approved; REQ-1..REQ-5, AC-1..AC-3 incl. AC-1.1..AC-1.7)

### Existing behavior (inspected)
- `frontend/src/App.tsx` (read): single React component `App`. Module constants `VALID_USERNAME = 'user@123'`, `VALID_PASSWORD = '12345'`, `SUCCESS_MESSAGE = 'Valid user - Please Proceed to Login. Greetings!!!'`. State: `username`, `password`, `result` (string or null). `handleSubmit` calls `preventDefault()`, sets `result` to null, then sets `result` to `SUCCESS_MESSAGE` only on exact match of both constants. Invalid or empty input yields no message (no error element). The form is `noValidate`, there is no router, no network call and no navigation. The message renders as `{result !== null && <p role="status">{result}</p>}` immediately after `<button type="submit">Login</button>`, inside the form.
- The input labelled "Username" (`id="username"`, `type="text"`) accepts the email value, so no field change is needed.
- `frontend/src/App.css` (grep only, not fully read): `.login-form` styles, colour tokens `#172033`, `#334155`, `#2563eb`, `#b91c1c` (error), button styles. No dedicated style for the `role="status"` paragraph was found.
- Existing tests (inspected by grep only): `frontend/src/App.test.tsx`, `App.scrum-36.test.tsx`, `App.scrum-42.test.tsx`. SCRUM-42 tests assert the old message for `user@123` / `12345`, DOM order after the button, and clearing on a failed login.
- There is no separate production auth module in `frontend/`. The existing `user@123` / `12345` check in `App.tsx` is the only credential logic, so "production authentication" is interpreted as that existing check (see Unresolved decision D-1).

### Proposed changes (frontend only; no backend, router, or `automation/` change)
1. `frontend/src/App.tsx` only:
   - Add constants `MOCK_USERNAME = 'demo@example.test'`, `MOCK_PASSWORD = 'DemoPass123!'`, `MOCK_SUCCESS_MESSAGE = 'Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!'` (three ASCII periods; no U+2026), kept separate from the existing constants.
   - In `handleSubmit`, keep the existing reset-then-check structure and add a second strict-equality branch: if `username === MOCK_USERNAME && password === MOCK_PASSWORD` then `setResult(MOCK_SUCCESS_MESSAGE)`. The existing `user@123` / `12345` branch and its message stay untouched.
   - Do not trim, lowercase, or otherwise normalise input, so matching stays exact.
2. Optional minimal styling in `frontend/src/App.css` (decision made here, since the human left it open): a small rule for `.login-form [role="status"]` with a success green (for example `#15803d`), top margin, and block display. Styling is not an acceptance criterion, so it is non-blocking and must not alter layout order.
3. Tests (for later phases, not now): add a new `frontend/src/App.scrum-44.test.tsx` covering the criteria below. Existing test files are left unchanged.

### Control and data flow
1. User types into the Username and Password inputs (controlled state).
2. Click Login triggers `handleSubmit`, which prevents default form submission (no page reload), and clears `result`.
3. The credentials are compared by exact equality against the mock pair, and the existing pair is checked as before.
4. On a match, `result` is set to the matching message. A single `result` state value means only one message can ever render, so a previous success message is replaced and never shown together with another (REQ-3).
5. React renders `<p role="status">` as the next sibling after the Login button, which places it inline directly below the button (REQ-3). Nothing calls `window.location`, `history`, or a router, so the user stays on the login page and the message persists until the next submit (REQ-5).
6. On no match, `result` stays null and the behavior is identical to today (REQ-4).

### Reuse decisions and tradeoffs
- Reuse the existing `result` state, `role="status"` paragraph, and its position. No new component or state is introduced, which satisfies replace-not-duplicate and placement with no extra code.
- Tradeoff: a second hardcoded credential pair in client code is acceptable only because it is a local mock. Alternative (gating the mock pair behind `import.meta.env.DEV` or a Vite env flag) would better guarantee it never reaches a production build, but would break browser tests run against a production-style build. Recommended: leave ungated for this story and record the risk; see D-2.
- Tradeoff: keeping the `user@123` pair preserves existing SCRUM-36/42 tests and behavior (REQ-4, AC-2); replacing it would break them and is not requested.

### Acceptance criteria coverage
| ID | Design coverage |
|---|---|
| AC-1 | Mock branch in `handleSubmit` sets the new message on valid login via the existing status paragraph. |
| AC-1.1 | `MOCK_SUCCESS_MESSAGE` constant with three ASCII periods; asserted with exact string match. |
| AC-1.2 | Rendered as visible text in the page DOM via the `<p role="status">`; no `hidden` or `display:none` styling. |
| AC-1.3 | `result` starts null and is cleared at the start of each submit, so nothing shows before a valid Login click. |
| AC-1.4 | Strict equality on `demo@example.test` and `DemoPass123!`. |
| AC-1.5 | The paragraph is the immediate next sibling of the Login button in the form. |
| AC-1.6 | Single `result` state value; each submit resets then sets, so only one message is visible. |
| AC-1.7 | No navigation code; `preventDefault()` stops form submission; URL is unchanged and message persists. |
| AC-2 | Existing constants and branch are unmodified; mock pair is a separate, clearly named additive branch; no auth module, API, or config is touched. |
| AC-3 | The no-match path is unchanged (no message, no new error); the success message is shown only on exact mock or existing match. |

### Risks
- R-1: Existing SCRUM-42 test asserts old-message behavior and DOM order; must remain green, so the existing branch must not be altered.
- R-2: Hardcoded credentials could ship to a production bundle (see D-2).
- R-3: Case or whitespace variants (for example `Demo@example.test`, trailing space) intentionally fail (exact match required); testers should not expect trimming.
- R-4: The single-character ellipsis in the Jira text differs from the approved three periods; tests and automation must use the approved text.

### Unresolved decisions
- D-1: The app has only one credential check (`user@123` / `12345`). This design keeps it unchanged and adds the mock pair alongside it. Please confirm that this reading of "do not change production authentication" is correct and that `user@123` / `12345` should keep showing the old message.
- D-2: Confirm the mock credentials may remain ungated in the client code (recommended for this story) rather than gated to dev builds.

## 03 Design Review

- Section revision: DR1 (draft, awaiting human approval)
- Reviewer: design-reviewer
- Inputs assessed: `## 01 Requirements` R2 (human-approved) and `## 02 Architecture` A1 (human-approved). Architecture claims were spot-checked against `frontend/src/App.tsx` (read in full); they match (constants, `handleSubmit` reset-then-check, `<p role="status">` as immediate sibling after the Login button, no router/navigation).
- Verdict: PASS WITH NON-BLOCKING FINDINGS. No architecture defects; no return to the Architect needed. PASS is not human approval.

### Per-criterion coverage
| ID | Verdict | Assessment |
|---|---|---|
| AC-1 | Covered | A second strict-equality branch sets `result` to the new message; rendered via the existing status paragraph. |
| AC-1.1 | Covered | Dedicated constant with three ASCII periods. Tests must assert the exact string and that U+2026 is absent. |
| AC-1.2 | Covered | Plain visible paragraph; no hiding styles. Optional CSS must not hide it. |
| AC-1.3 | Covered | `result` initial null; reset at each submit. |
| AC-1.4 | Covered | Exact `===` on `demo@example.test` / `DemoPass123!`; the Username field is `type="text"`, so an email needs no field change. |
| AC-1.5 | Covered | Paragraph is the next sibling after the button (confirmed in App.tsx line 53-54). |
| AC-1.6 | Covered | Single `result` state; only one message can render. Note: the old `user@123` message is also replaced by the mock one in the same slot. |
| AC-1.7 | Covered | `preventDefault`, no navigation code; message persists until next submit. |
| AC-2 | Covered, with interpretation risk | No auth module exists; the existing check is left untouched. See F-1. |
| AC-3 | Covered | No-match path unchanged: no message, no error element. Note the existing behavior is silence, not an error message. |

### Findings
| ID | Severity | Finding | Proposed correction |
|---|---|---|---|
| F-1 | Low (assumption) | D-1 was not explicitly answered. Reading "production authentication" as the existing `user@123`/`12345` check, which stays unchanged with its old message, is reasonable and is what A1 as approved states. Risk: the human may have meant the mock pair to be the only valid pair, or that the old pair has to be removed. | Proceed as approved. Record as an accepted assumption. Reopen Architecture only if the human says otherwise. |
| F-2 | Low (risk) | D-2 was not explicitly answered. The mock credentials are hardcoded and ungated, so they ship in any production bundle. The requirement says "local mock login only", which the code does not enforce. | Accept for this story, as approved. Optional follow-up story: gate behind a Vite env flag. Do not add gating now, since A1 approved the ungated design. |
| F-3 | Low | R-1 regression: SCRUM-36/42 tests must remain green. Implementation must add a branch only, with no edit to existing constants or branch. | Implementation plan should include running the full unit suite and a diff check that existing lines are untouched. |
| F-4 | Low | AC-1.5 tests via DOM sibling order verify "directly below" structurally; visual position depends on CSS. The optional CSS rule (block display, top margin) must not use absolute positioning, flex `order`, or similar. | Keep CSS minimal and non-positional. Treat the CSS as optional, non-blocking, and not an acceptance criterion. |
| F-5 | Info | Browser-level (Selenium) coverage for the new flow does not exist and `automation/` is not in scope for A1. Sections 07/08 should still design and map cases to the new criteria. | No design change; handle in later phases. |
| F-6 | Info | A1 notes `App.css` was grep-checked only, not fully read. Low risk because the CSS is optional. | Implementer should read `App.css` before editing. |

### Blockers
None.

### Unresolved decisions
- None blocking. D-1 and D-2 remain unanswered by the human and are recorded as accepted assumptions (F-1, F-2) based on approval of A1 as written. The human may confirm or override at this gate.

### Required corrections to Architecture
None.

## 04 Implementation Plan

- Section revision: P1 (draft, awaiting human plan approval)
- Planner: implementation-planner
- Approved inputs: `## 01 Requirements` R2, `## 02 Architecture` A1, `## 03 Design Review` DR1 (all human-approved). Accepted assumptions: F-1/D-1 (existing `user@123` / `12345` check and old message stay unchanged; mock pair added alongside) and F-2/D-2 (mock credentials ungated).
- Files read for planning: `frontend/src/App.tsx` (full, 60 lines) and `frontend/src/App.css` (full, 97 lines; closes F-6). Anchors below refer to those versions.
- Authorization note: approval of this plan does not authorize implementation. Implementation Authorization is a separate gate.

### Tasks (dependency order)
| Task | Depends on | Description | Files | Expected change |
|---|---|---|---|---|
| T-1 | none | Baseline: run the full unit suite before any edit and record the result, so later failures can be attributed. Capture the pre-change `git diff --stat` / `git status` for `frontend/`. | none (read-only) | None. Record command, working dir, outcome. |
| T-2 | T-1 | Add three module constants after line 6 of `App.tsx`: `MOCK_USERNAME = 'demo@example.test'`, `MOCK_PASSWORD = 'DemoPass123!'`, `MOCK_SUCCESS_MESSAGE = 'Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!'` (three ASCII periods, no U+2026). | `frontend/src/App.tsx` | Insertion only. Lines 4-6 untouched. |
| T-3 | T-2 | In `handleSubmit`, add a second `if` block immediately after the existing `if` (after line 23): `if (username === MOCK_USERNAME && password === MOCK_PASSWORD) { setResult(MOCK_SUCCESS_MESSAGE) }`. Strict `===`; no trim, lowercase, or normalisation. Do not touch `setResult(null)`, the existing condition, the JSX, `preventDefault`, or the `<p role="status">` line. Do not add navigation, routing, or network code. | `frontend/src/App.tsx` | Insertion only. |
| T-4 | T-3 | Optional, non-blocking styling. Append a new rule to the end of `App.css` (before or after the media query, new lines only): `.login-form [role='status'] { margin: 0; color: #15803d; font-size: 14px; font-weight: 600; }`. Non-positional only: no `position`, `order`, `float`, `transform`, `display:none`, `visibility`, or `opacity` (F-4, AC-1.2). The parent is already a flex column with a 20px gap, so the paragraph stays directly below the button. Skip this task if it causes any test or layout concern; omission does not affect any acceptance criterion. Note that this rule also colours the existing `user@123` success message; this is accepted as cosmetic. | `frontend/src/App.css` | Addition only. Existing rules untouched. |
| T-5 | T-3 | Create `frontend/src/App.scrum-44.test.tsx` (Vitest and Testing Library, following the conventions of `App.scrum-42.test.tsx`; read that file first for imports and `userEvent` or `fireEvent` style). Cases listed under Verification mapping. Existing test files are not edited. | `frontend/src/App.scrum-44.test.tsx` (new) | New file. |
| T-6 | T-3, T-4, T-5 | Run the full unit suite: `npm run test:unit --prefix frontend`. Required: all of `App.test.tsx`, `App.scrum-36.test.tsx`, `App.scrum-42.test.tsx`, and the new SCRUM-44 file pass. Record the command, working directory, counts, and output. Do not report anything unrun as passed. | none | None. |
| T-7 | T-3, T-4 | Diff check (F-3, R-1): run `git diff -U0 -- frontend/src/App.tsx frontend/src/App.css` and confirm that there are zero removed lines (no `-` lines other than the file headers), only additions, and that lines 4-6, the existing `if`, and the `<p role="status">` line are unchanged. Run `git status` and confirm that no file outside the "Expected change set" is modified. | none | None. Record output. |
| T-8 | T-6, T-7 | Implementer summary for section 05: changed files, test and diff evidence, any deviation (for example T-4 skipped). Handoff to Code Review. | section 05 (by implementation-agent) | None to code. |

### Expected change set
- Modified (additive only): `frontend/src/App.tsx`, optionally `frontend/src/App.css`.
- New: `frontend/src/App.scrum-44.test.tsx`.
- Nothing else. `git status` should additionally show only the pre-existing `.mcp.json` modification and the `SCRUM-44/` workflow folder, neither of which is part of this implementation.

### Verification mapping
Tests in T-5 render `<App />`, fill Username and Password, and click the Login button.

| Criterion | Verification | Task |
|---|---|---|
| AC-1 | Test: valid mock pair then Login shows the new message in the status element. | T-5, T-6 |
| AC-1.1 | Test: status text equals the exact string `Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!` (`toBe`). Also assert it does not contain `…`. | T-5, T-6 |
| AC-1.2 | Test: `toBeVisible()` on the message after click. Code review confirms that the CSS has no hiding rules. | T-5, T-4, T-7 |
| AC-1.3 | Test: no status element on initial render, and none after typing valid credentials but before clicking Login. | T-5, T-6 |
| AC-1.4 | Test: `demo@example.test` and `DemoPass123!` produce the message. | T-5, T-6 |
| AC-1.5 | Test: the status element is the Login button's `nextElementSibling` inside the form (structural check, per F-4). Diff check confirms that the JSX is unchanged. | T-5, T-7 |
| AC-1.6 | Tests: exactly one `role="status"` element after the mock login. After a `user@123` / `12345` login followed by a mock login, only the new message is shown and the old text is absent. | T-5, T-6 |
| AC-1.7 | Tests: the message is still present after the click, and `window.location.href` is unchanged (and the form is not reloaded). Code review and diff confirm that no navigation code was added. | T-5, T-7 |
| AC-2 | Existing SCRUM-36/42 tests stay green (existing pair still gives the old message). Diff shows that lines 4-6 and the existing branch are untouched. No auth module, config, or `automation/` change in `git status`. | T-6, T-7 |
| AC-3 | Tests: empty fields, a wrong password with the mock username, case or whitespace variants (`Demo@example.test`, trailing space), and `user@123` with the wrong password each give no status element. The existing suites stay green. | T-5, T-6 |

### Risks and mitigations
- R-1 (existing tests break): additive-only edits, T-1 baseline, T-6 full suite, T-7 diff check. If any existing test fails, stop and report it; do not edit existing tests.
- R-2 (hardcoded mock credentials in a production bundle, F-2): accepted. Do not add env gating. Suggest a follow-up story.
- R-3 (T-4 CSS colour also applies to the old message): cosmetic and non-blocking. T-4 may be dropped.
- R-4 (ellipsis mismatch with the Jira text): use only the approved three-period text in code and tests.
- R-5 (test file conventions unknown until read): T-5 reads `App.scrum-42.test.tsx` first.

### Explicit exclusions
- No change to production or existing authentication logic, constants, or messages (lines 4-6 and the existing branch in `App.tsx`).
- No change to `automation/` (Selenium) code, `automation/pom.xml`, or any browser test. Browser coverage (F-5) is deferred to sections 07 and 08.
- No edits to existing tests (`App.test.tsx`, `App.scrum-36.test.tsx`, `App.scrum-42.test.tsx`).
- No new dependencies, `package.json`, Vite, or Vitest config changes. No router, redirect, or network call.
- No env-flag gating of the mock credentials, and no input normalisation.
- No behavior or messaging for invalid or empty credentials.
- No commit, push, or merge. Browser tests are not run in section 05.
- No edits to Workflow Status or Approval Records by the planner or implementer.

### Open items for the human
- None blocking. D-1 and D-2 remain recorded as accepted assumptions. T-4 (optional CSS) is included by default; tell the planner if it should be dropped.

## 05 Implementation

- Section revision: I1 (draft, awaiting Code Review)
- Implementer: implementation-agent
- Approved inputs: Requirements R2, Architecture A1, Design Review DR1, Implementation Plan P1 (T-4 excluded). Implementation Authorization recorded in Approval Records (T-1..T-3, T-5..T-8).

### Changed paths
- Modified (additive only): `frontend/src/App.tsx`
  - Added after `SUCCESS_MESSAGE`: `MOCK_USERNAME = 'demo@example.test'`, `MOCK_PASSWORD = 'DemoPass123!'`, `MOCK_SUCCESS_MESSAGE = 'Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!'` (three ASCII periods).
  - Added a second `if (username === MOCK_USERNAME && password === MOCK_PASSWORD) { setResult(MOCK_SUCCESS_MESSAGE) }` block after the existing `if` in `handleSubmit`. Existing constants, branch, JSX and `setResult(null)` are untouched. No trimming or normalisation, no navigation.
- Created: `frontend/src/App.scrum-44.test.tsx` (Vitest and Testing Library, conventions copied from `App.scrum-42.test.tsx`). It covers AC-1, AC-1.1 (exact text and no U+2026), AC-1.2, AC-1.3, AC-1.4, AC-1.5 (`button.nextElementSibling` is the status element), AC-1.6 (one status; mock login replaces the old message), AC-1.7 (message persists and `window.location.href` is unchanged), AC-2 (old pair still gives the old message), and AC-3 (8 no-message cases: empty, wrong password, wrong username, case and whitespace variants, `user@123` with a wrong password).
- Not changed: `frontend/src/App.css` (T-4 excluded), existing tests, `automation/`, config, dependencies.

### Tasks
| Task | Status | Notes |
|---|---|---|
| T-1 Baseline unit run | NOT RUN | The implementation agent had no command-execution tool (file read, edit, search only). The baseline was not captured before editing. |
| T-2 Constants | DONE | Insertion only. |
| T-3 Second branch | DONE | Insertion only. |
| T-4 Optional CSS | EXCLUDED | Human-approved exclusion. |
| T-5 New test file | DONE | Written and not executed. `toBeVisible` was not used, because `@testing-library/jest-dom` is not present in `frontend/` (grep found no use). AC-1.2 is checked with `hidden` attribute and computed `display` and `visibility` instead. |
| T-6 Full unit suite | NOT RUN | No command execution available. Test results are unknown; nothing is claimed as passed. |
| T-7 Diff check (`App.tsx` only) | NOT RUN | No command execution available. By inspection, edits were two pure insertions. This is not a substitute for the git output. |
| T-8 Hand-off summary | DONE | This section. |

### Commands for a human or authorized runner
1. Baseline (T-1, ideally via `git stash` or on the original code): `npm run test:unit --prefix frontend` from the repo root.
2. Full suite after the change (T-6): `npm run test:unit --prefix frontend` from the repo root. Expected: `App.test.tsx`, `App.scrum-36.test.tsx`, `App.scrum-42.test.tsx` and `App.scrum-44.test.tsx` pass.
3. Diff check (T-7): `git diff -U0 -- frontend/src/App.tsx`. Expect only `+` lines (no removed lines), with the existing constants, `if` and `<p role="status">` line unchanged. Also run `git status` and confirm `frontend/src/App.css` is unmodified.

### Remaining issues
- T-1, T-6 and T-7 are unexecuted and must be run before the Code Review verdict relies on them. Any failure of an existing test should be reported, not fixed by editing existing tests.
- Accepted risks from the plan are unchanged (ungated mock credentials, F-2).

### Verification status
Edits made and read back. Tests and diff check: NOT RUN.

## 06 Code Review

- Section revision: CR1 (draft, awaiting human approval)
- Reviewer: code-reviewer
- Inputs assessed: Requirements R2, Architecture A1, Design Review DR1, Implementation Plan P1 (T-4 excluded), `## 05 Implementation` I1.
- Evidence reviewed: `frontend/src/App.tsx` (read in full, 70 lines) and `frontend/src/App.scrum-44.test.tsx` (read in full, 116 lines). Scope check used the session-start `git status` snapshot (modified: `.mcp.json`, `frontend/src/App.tsx`; untracked: `SCRUM-44/`, `frontend/src/App.scrum-44.test.tsx`). `App.css`, existing tests, `automation/` and config do not appear in that snapshot. No live git command was run, so this is not a substitute for T-7.

### EVIDENCE GAP (open condition)
- T-1 (baseline), T-6 (full unit suite) and T-7 (git diff check) were NOT RUN. No test result exists. Nothing in this review treats any test as passing. This verdict rests on static inspection only.
- The new tests were written but never executed, so it is unknown whether they compile or pass. It is also unknown whether `App.test.tsx`, `App.scrum-36.test.tsx` and `App.scrum-42.test.tsx` still pass. By inspection, the existing `user@123` branch is unchanged, so no regression is expected. That is an expectation, not a result.

### Code assessment (`App.tsx`)
- Constants `MOCK_USERNAME`, `MOCK_PASSWORD` and `MOCK_SUCCESS_MESSAGE` were added after `SUCCESS_MESSAGE` (lines 7-9). The message uses three ASCII periods: `...!!!`. No U+2026 is present.
- A second `if` with strict `===` on both fields was added in `handleSubmit` (lines 28-33). There is no trim or case normalisation.
- Untouched by inspection: lines 4-6, the existing branch, `setResult(null)`, `preventDefault`, and the JSX. The `<p role="status">` is still the immediate sibling after the Login button (lines 63-64).
- There is no navigation, router, network call, env gating or new state. The change is additive only.

### Per-criterion assessment
| ID | Code | Test coverage (written, not run) | Verdict |
|---|---|---|---|
| AC-1 / AC-1.4 | Mock branch sets the message | Test 1, exact pair | Met by inspection |
| AC-1.1 | Exact constant, ASCII periods | `toBe(MOCK_TEXT)` and `not.toContain('…')` | Met by inspection |
| AC-1.2 | No hiding code or CSS | Checks `hidden` attribute, computed `display` and `visibility` | Met by inspection. The test is weak (see CR-F2) |
| AC-1.3 | `result` starts null | No status on render or after typing without a click | Met by inspection |
| AC-1.5 | Message is the button's next sibling | `button.nextElementSibling === status` and inside the form | Met by inspection |
| AC-1.6 | Single `result` state | One status; `user@123` message is replaced by the mock message; old text absent | Met by inspection |
| AC-1.7 | No navigation code | Message persists; `window.location.href` unchanged | Met by inspection. The test is weak (see CR-F3) |
| AC-2 | Existing constants and branch unchanged | The old pair still gives the old message | Met by inspection. The diff check is not run |
| AC-3 | No-match path unchanged | 8 cases: empty, wrong password, wrong username, case and trailing-space variants, `user@123` with a wrong password. Each expects no status | Met by inspection |

### Plan compliance
- T-4 excluded: confirmed. `App.css` is not in the modified list (snapshot).
- Only `App.tsx` was edited and only `App.scrum-44.test.tsx` was created, within the authorized set.
- T-2, T-3, T-5 and T-8 done. T-1, T-6 and T-7 NOT RUN, with the reason recorded in section 05 (no command-execution tool).
- Accepted assumptions F-1/D-1 and F-2/D-2 (ungated mock credentials) are honoured.

### Findings
| ID | Severity | Finding | Location | Blocker | Owner |
|---|---|---|---|---|---|
| CR-E1 | Medium (evidence gap) | T-1, T-6 and T-7 were not run. No result exists for the new or existing tests, and no git diff output. | Section 05 tasks | Not blocking for this code-review PASS. It must be closed before Final Verification and cannot be inferred. | Human or authorized runner. Then implementation-agent records the results. |
| CR-F2 | Low | The AC-1.2 test checks `getComputedStyle` in jsdom. `App.css` may not be applied there, and jest-dom is unavailable, so this cannot prove visibility to a user. | `App.scrum-44.test.tsx` lines 40-51 | No | Section 08 browser test should cover real visibility. |
| CR-F3 | Low | The AC-1.7 test does not prove "no redirect" strongly. In jsdom, `preventDefault` stops submission and the URL would not change either way. | Test lines 85-92 | No | Section 08 browser check. |
| CR-F4 | Low | The old-message check in AC-1.6 uses `queryByText`, and the `login` helper clears fields on each call. The AC-1.6 test does not cover a failed login clearing a prior mock message. Unchanged existing behaviour is covered by the SCRUM-42 tests, which are also unrun. | Test lines 72-83 | No | Optional follow-up. |
| CR-F5 | Info | Ungated hardcoded mock credentials ship in production bundles (F-2, accepted). Suggest a follow-up story to gate with a Vite env flag. | `App.tsx` lines 7-8 | No | Backlog. |

### Blockers
- No code defect blocker. The open condition CR-E1 (tests and diff check not run) must be closed before Final Verification. No rework of code is required.

### Verdict
PASS (static inspection only; tests unexecuted). This is not human approval and does not claim any test passed. Condition: CR-E1 must be closed with real command output.

Review status: PASS

## 07 Functional Test Case Design

- Section revision: FT1 (draft, awaiting use by Automation Testing)
- Designer: functional-tester
- Approved inputs: Requirements R2, Architecture A1, Design Review DR1, Implementation Plan P1, Implementation I1, Code Review CR1 (PASS, human-approved, no code blocker). Open evidence gap CR-E1 (T-1/T-6/T-7 not run) is not closed by this section; these are designed cases only, and none has been run.
- Scope: browser-level (headed Chrome) functional cases against the login page. CR-F2 (real visibility) and CR-F3 (real no-redirect) are covered by FT-03 and FT-08. No new acceptance criteria are added.

### Common data and preconditions
- Login page: the running frontend app's login page (base URL supplied by Section 08). Fresh page load per case unless the case says otherwise.
- Elements: input labelled "Username" (`id="username"`, type text), input labelled "Password", button "Login", and the success message as `<p role="status">` rendered inside the form.
- MOCK_USER = `demo@example.test`; MOCK_PASS = `DemoPass123!`.
- OLD_USER = `user@123`; OLD_PASS = `12345`.
- MOCK_MSG (exact, three ASCII periods, no U+2026): `Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!`
- OLD_MSG (existing, unchanged): `Valid user - Please Proceed to Login. Greetings!!!`
- No trimming or case normalisation is expected. Values are typed exactly as written, with no extra characters unless stated.

### Test cases
| Case ID | Criterion | Preconditions | Steps | Expected result |
|---|---|---|---|---|
| FT-01 | AC-1, AC-1.4 | Fresh login page | 1. Enter MOCK_USER in Username. 2. Enter MOCK_PASS in Password. 3. Click Login. | A status message is displayed and its text is MOCK_MSG. |
| FT-02 | AC-1.1 | Fresh login page | 1. Do FT-01 steps 1-3. 2. Read the message text. | Text equals MOCK_MSG character for character: hyphen, capitalisation, "Buddy", then exactly three "." characters, then "!!!". The text does not contain U+2026 (…). |
| FT-03 | AC-1.2 (covers CR-F2) | Fresh login page in headed Chrome | 1. Do FT-01 steps 1-3. 2. Check the message element in the rendered page. | The message is displayed to the user in the real browser: element is displayed, has non-zero width and height, is not hidden by CSS, and lies within the viewport (scrolled into view if needed). |
| FT-04 | AC-1.3 | Fresh login page | 1. Load the page and check for a status message. 2. Enter MOCK_USER and MOCK_PASS but do not click Login. 3. Check again. | After step 1 and after step 3, no status message is present or displayed. |
| FT-05 | AC-1.5 | Fresh login page | 1. Do FT-01 steps 1-3. 2. Compare the message element position with the Login button. | The message element is the next sibling of the Login button inside the form. Its top edge is at or below the button's bottom edge, with no other visible element between them. It is not positioned beside or above the button. |
| FT-06 | AC-1.6 | Fresh login page | 1. Enter OLD_USER and OLD_PASS and click Login (OLD_MSG shows). 2. Clear both fields, enter MOCK_USER and MOCK_PASS and click Login. | After step 2, exactly one status element is shown, with text MOCK_MSG. OLD_MSG is absent from the page. |
| FT-07 | AC-1.6 | Fresh login page | 1. Enter MOCK_USER and MOCK_PASS and click Login (MOCK_MSG shows). 2. Click Login again without changing the fields. 3. Clear the fields, enter OLD_USER and OLD_PASS and click Login. | After step 2, exactly one status element with MOCK_MSG (no duplicate). After step 3, exactly one status element with OLD_MSG, and MOCK_MSG is absent. |
| FT-08 | AC-1.7 (covers CR-F3) | Fresh login page; record the URL before login | 1. Do FT-01 steps 1-3. 2. Wait 3 seconds. 3. Read the current URL and check the page. | The URL is identical to the recorded URL (no redirect, no navigation, no reload). The login form (Username, Password, Login) is still displayed. MOCK_MSG is still visible after the wait. Page title is unchanged. |
| FT-09 | AC-2 | Fresh login page | 1. Enter OLD_USER and OLD_PASS. 2. Click Login. | OLD_MSG is displayed in a single status element. The existing credentials still behave as before; MOCK_MSG is not shown. |
| FT-10 | AC-3 | Fresh login page | 1. Leave Username and Password empty. 2. Click Login. | No status message appears. No new error text appears. The page stays unchanged. |
| FT-11 | AC-3 | Fresh login page | 1. Enter MOCK_USER and leave Password empty. 2. Click Login. | No status message appears. |
| FT-12 | AC-3 | Fresh login page | 1. Leave Username empty and enter MOCK_PASS. 2. Click Login. | No status message appears. |
| FT-13 | AC-3 | Fresh login page | 1. Enter MOCK_USER and the wrong password `WrongPass123!`. 2. Click Login. | No status message appears. |
| FT-14 | AC-3 | Fresh login page | 1. Enter the wrong username `other@example.test` and MOCK_PASS. 2. Click Login. | No status message appears. |
| FT-15 | AC-3 | Fresh login page | 1. Enter `Demo@example.test` (capital D) and MOCK_PASS. 2. Click Login. | No status message appears (exact match required). |
| FT-16 | AC-3 | Fresh login page | 1. Enter MOCK_USER and `demopass123!` (lowercase d). 2. Click Login. | No status message appears. |
| FT-17 | AC-3 | Fresh login page | 1. Enter `demo@example.test ` (one trailing space) and MOCK_PASS. 2. Click Login. 3. Clear the fields. Enter MOCK_USER and `DemoPass123! ` (one trailing space). 4. Click Login. | No status message appears after step 2 or after step 4 (no trimming). |
| FT-18 | AC-3 | Fresh login page | 1. Enter OLD_USER and the wrong password `00000`. 2. Click Login. | No status message appears. |
| FT-19 | AC-3, AC-1.6 | Fresh login page | 1. Enter MOCK_USER and MOCK_PASS and click Login (MOCK_MSG shows). 2. Clear the fields, enter MOCK_USER and `WrongPass123!` and click Login. | After step 2, no status message is present (the previous message is cleared, as in existing behavior), and no other message appears. |

### Traceability (criterion to case)
| Criterion | Cases |
|---|---|
| AC-1 | FT-01 |
| AC-1.1 | FT-02 (also FT-01) |
| AC-1.2 | FT-03 |
| AC-1.3 | FT-04 |
| AC-1.4 | FT-01 |
| AC-1.5 | FT-05 |
| AC-1.6 | FT-06, FT-07, FT-19 |
| AC-1.7 | FT-08 |
| AC-2 | FT-09 (behavioral). The no-code-change aspect (App.tsx lines 4-6 and the existing branch untouched, no auth/config change) is a diff check (T-7) for Final Verification, not a browser case. |
| AC-3 | FT-10 to FT-19 |

### Notes for Automation Testing
- Use headed Google Chrome only. Cases are designed, not run; no result is claimed here.
- Use the approved three-period text, not the single-character ellipsis from the Jira text (R-4).
- The old message OLD_MSG is taken from the existing app behavior in Architecture A1; if the live app text differs, report it rather than altering the case.
- Environment limits: the base URL and the way the app is served are decided in Section 08.

READY FOR AUTOMATION

## 08 Automation Testing

- Section revision: AT1
- Runner: automation-tester
- Approved inputs: `## 07` FT1 (FT-01..FT-19, READY FOR AUTOMATION), Requirements R2, Code Review CR1. Human authorization (chat) to create SCRUM-44 Selenium scripts under `automation/` and run them in headed Chrome against the locally served frontend.
- Scope note: this is browser evidence only. Component tests (`npm run test:unit`) were NOT run here; CR-E1 (T-1/T-6/T-7) is not closed by this section.

### Script creation (separate from execution)
- Created: `automation/src/main/java/LoginAutomationScrum44.java` (class `LoginAutomationScrum44`). No existing script, pom, or app file was modified.
- Design: one headed Chrome session (`--start-maximized`, no headless option), fresh page load per case, select-all + delete for field clearing (React controlled inputs), assertions throw `AssertionError`, per-case PASS/FAIL printed, process exits non-zero if any case fails, `driver.quit()` in `finally`. Screenshots per case.
- Note: `automation/pom.xml` hardcodes `exec-maven-plugin` `mainClass` to `LoginAutomation` (class does not exist), and `-Dexec.mainClass` cannot override it. `mvn exec:java -Dexec.mainClass=LoginAutomationScrum44` therefore failed (`LoginAutomation` not found). The pom was not changed; the class was run with `java -cp` instead (see command).

### Execution
- Application: `npm run dev --prefix frontend -- --host 127.0.0.1 --port 5173 --strictPort` from the repo root (Vite v8.3.8). Base URL: `http://127.0.0.1:5173/` (HTTP 200 verified). Dev server stopped afterwards (PID 33340; connection refused after stop).
- Working directory: `<repo>/automation` (`c:\Users\PrakashP\OneDrive - EPAM\Documents\Capstone Project Details\capstone_Claudecode\Capstone_Claude_Code\Capstone_Claude\automation`).
- Commands:
  1. `mvn -q compile` (done as part of the first attempt; compiled `LoginAutomationScrum44.class`)
  2. `mvn -q dependency:build-classpath -Dmdep.outputFile=<scratchpad>/cp.txt`
  3. `java -cp "target/classes;$(cat <scratchpad>/cp.txt)" LoginAutomationScrum44`
- Versions: Chrome 159.0.8154.59 (Selenium-reported; installed also contains a 160.0.8195.44 folder), ChromeDriver 159.0.8154.112, Selenium 4.52.0, Java 27, Maven 3.10.0. Selenium logged a non-fatal warning: no exact CDP 159 match, used 156.
- Headed evidence: launched via `ChromeDriver` with only `--start-maximized`; capabilities printed with no headless argument. Browser was closed with `driver.quit()` in `finally`.
- Process exit code: 0. Final line: `TOTAL 19 | FAILED 0`.
- Evidence path: runner output above (console) and screenshots `automation/evidence/scrum-44/FT-01.png` .. `FT-19.png` (19 files).

### Per-case results
| Case | Criterion | Outcome |
|---|---|---|
| FT-01 | AC-1, AC-1.4 | PASS |
| FT-02 | AC-1.1 | PASS |
| FT-03 | AC-1.2 | PASS |
| FT-04 | AC-1.3 | PASS |
| FT-05 | AC-1.5 | PASS |
| FT-06 | AC-1.6 | PASS |
| FT-07 | AC-1.6 | PASS |
| FT-08 | AC-1.7 | PASS |
| FT-09 | AC-2 (behavioral) | PASS |
| FT-10 | AC-3 | PASS |
| FT-11 | AC-3 | PASS |
| FT-12 | AC-3 | PASS |
| FT-13 | AC-3 | PASS |
| FT-14 | AC-3 | PASS |
| FT-15 | AC-3 | PASS |
| FT-16 | AC-3 | PASS |
| FT-17 | AC-3 | PASS |
| FT-18 | AC-3 | PASS |
| FT-19 | AC-3, AC-1.6 | PASS |

- Totals: 19 run, 19 PASS, 0 FAIL, 0 NOT RUN.
- Failures: none.

### Limits and notes
- AC-2 "no code change to production auth" is a diff check (T-7), not covered here.
- FT-04/FT-10..FT-19 absence checks use a 400-500 ms settle delay before asserting no status element (absence cannot be awaited).
- The 3-second wait in FT-08 is as designed. The `automation/evidence/` dir previously held only Maven build output; screenshots were added under a new `scrum-44` subfolder.
- PASS here is not human approval.

## 09 Final Verification

- Section revision: FV2 (supersedes FV1, which was BLOCKED because of FV-1; FV1's verdict is withdrawn and no longer current)
- Reviewer: final-reviewer (independent; no tests or commands executed by this review)
- Assessed: sections 01-08 (R2, A1, DR1, P1, I1, CR1, FT1, AT1), Approval Records, `frontend/src/App.tsx` (read in full, 70 lines), `frontend/src/App.scrum-44.test.tsx` (read in full, 116 lines), `automation/src/main/java/LoginAutomationScrum44.java` (read in full), and the file list of `automation/evidence/scrum-44/` (FT-01.png .. FT-19.png, 19 files, existence confirmed; image contents not opened).

### Verdict
PASS — FV-1 WAIVED BY HUMAN.

This PASS rests on two things only: (a) the 19/19 headed-Chrome browser results in section 08 (executed; human accepted section 08 in chat), and (b) an explicit human waiver of FV-1. The waiver is recorded in chat, verbatim: "Make the Final Verification as PASSED instead of Blocked."

What the waiver does and does not do:
- The waiver is a human risk acceptance. It is not evidence and it does not close CR-E1/FV-1.
- NOT RUN: T-1 (baseline unit run), T-6 (`npm run test:unit --prefix frontend`) and T-7 (`git diff -U0 -- frontend/src/App.tsx`, plus `git status`). No output for any of them exists.
- NO component-test result exists. `App.scrum-44.test.tsx` has never been executed, so it is unknown whether it compiles or passes. It is also unknown whether `App.test.tsx`, `App.scrum-36.test.tsx` and `App.scrum-42.test.tsx` still pass. Nothing here claims any unit test passed.
- AC-2's "no production-auth code change" aspect is UNVERIFIED by diff. It rests on my read of `App.tsx` only, with no baseline copy to compare against.
- No defect was found in the code or the browser tests. This verdict is not human approval of the Pull Request gate.

### Criterion to case to executed test to evidence
| Criterion | Browser case (08, headed Chrome, executed) | Component test (written, NEVER RUN) | Other check | Status |
|---|---|---|---|---|
| AC-1 | FT-01 PASS | Test "AC-1 / AC-1.4" | - | Verified in browser; unit unexecuted |
| AC-1.1 | FT-02 PASS (FT-01) | Test "AC-1.1" | `App.tsx` line 9 read: three ASCII periods, no U+2026 | Verified in browser and by inspection |
| AC-1.2 | FT-03 PASS | Test "AC-1.2" (weak, CR-F2) | - | Verified in browser |
| AC-1.3 | FT-04 PASS | Test "AC-1.3" | - | Verified in browser |
| AC-1.4 | FT-01 PASS | Test "AC-1 / AC-1.4" | `App.tsx` lines 28-33, strict `===` | Verified in browser |
| AC-1.5 | FT-05 PASS | Test "AC-1.5" | `App.tsx` lines 63-64: `<p>` is the button's next sibling | Verified in browser |
| AC-1.6 | FT-06, FT-07, FT-19 PASS | Test "AC-1.6" | Single `result` state | Verified in browser |
| AC-1.7 | FT-08 PASS | Test "AC-1.7" (weak, CR-F3) | No navigation code in `App.tsx` | Verified in browser |
| AC-2 (behavior) | FT-09 PASS | Test "AC-2" | - | Verified in browser |
| AC-2 (no production-auth code change) | Not browser-testable | Existing SCRUM-36/42 suites (never run) | T-7 `git diff` NOT RUN. My read of `App.tsx` shows lines 4-6 and the existing `if` intact and the new code added after them. This is not a diff result, and I had no baseline copy to compare against. | NOT VERIFIED by the required method |
| AC-3 | FT-10..FT-19 PASS | Test "AC-3" (8 cases) | - | Verified in browser |

Traceability is complete. Every criterion in R2 maps to a designed case in FT1 and to an executed browser case. No criterion lacks a case.

### Evidence checked
- Section 08 reports 19/19 PASS, 0 FAIL, 0 NOT RUN, process exit code 0, final line `TOTAL 19 | FAILED 0`.
- The script drives headed Chrome. It sets only `--start-maximized`, with no headless option, and calls `driver.quit()` in `finally`.
- Each case run loads a fresh page. Assertions throw `AssertionError`, and a failed case would add a `-FAIL` screenshot. All 19 `FT-NN.png` files exist and no `*-FAIL.png` file exists, which is consistent with the reported result.
- The script exercises every FT1 step and expected result I compared, with the exact MOCK_MSG text. It does not weaken the checks. FT-06 contains a redundant, harmless condition.
- Limitation: the console output exists only as the summary quoted in section 08. No raw log file was saved, so the 19/19 outcome rests on the runner's report and the screenshots.
- Limitation: the `java -cp` invocation was used because `automation/pom.xml` points `mainClass` at the nonexistent `LoginAutomation`. By the human's instruction the POM stays unchanged. This is an accepted deviation, but `mvn exec:java` will not run this script as the POM stands.
- Limitation: the 400-500 ms settle delays in the absence checks make a false pass in those checks theoretically possible if rendering were slow. No sign of this was seen.

### Approvals check
- Approval Records match each section: R2, A1, DR1, P1 (T-4 excluded), Implementation Authorization, and CR1 are all recorded with quoted chat evidence.
- Acceptance of section 08 as passed is in chat only. It is not in the Approval Records table, and there is no Automation Testing gate row. The orchestrator should record it if one is wanted.
- The Pull Request gate is PENDING. This is correct and nothing was assumed.
- CR1 was approved by the human knowing that CR-E1 was open. The approval was for the static review and did not close the evidence gap.
- A1 decisions D-1 and D-2 were never explicitly answered by the human. They are recorded as accepted assumptions (F-1, F-2) and are not blockers.

### Findings
| ID | Severity | Finding | Blocking | Owner |
|---|---|---|---|---|
| FV-1 (CR-E1) | High (evidence gap) | T-1 baseline, T-6 full unit suite and T-7 diff check were never run. `App.scrum-44.test.tsx` has never been executed, so it is unknown whether it compiles or passes. It is also unknown whether SCRUM-36/42 still pass. The "no production-auth code change" aspect of AC-2 rests on inspection only. Browser results do not substitute for component or diff results. | No longer blocking: WAIVED BY HUMAN (chat, see Verdict). The gap remains OPEN and unevidenced. | Human (accepted the risk). If the commands are ever run, the implementation-agent records them in section 05. |
| FV-2 | Low | Workflow Status row 05 still says PARTIAL and its next action is open. This is consistent with the gap. | No | Orchestrator |
| FV-3 | Low | Pom `mainClass` mismatch (see above). Left unchanged on instruction. | No | Backlog |
| FV-4 | Low | CR-F2, CR-F3 and CR-F4 are weak unit tests. CR-F2 and CR-F3 are covered by FT-03 and FT-08 in a real browser. CR-F4 is partly covered by FT-19. | No | None |
| FV-5 | Info | Ungated hardcoded mock credentials ship in production bundles (F-2, CR-F5). This is an accepted risk. Suggest a follow-up story to gate them behind a Vite env flag. | No | Backlog |

### What would actually close FV-1 (optional now; not required under the waiver)
All of this is real output from the repo root, authorized by the human, and nothing inferred:
1. `npm run test:unit --prefix frontend`. This shows all of `App.test.tsx`, `App.scrum-36.test.tsx`, `App.scrum-42.test.tsx` and `App.scrum-44.test.tsx` passing, with counts. A baseline (T-1) is ideally taken via `git stash` on the original code. If the baseline cannot be recovered, the full-suite result after the change is still the key item, and the missing baseline should be stated.
2. `git diff -U0 -- frontend/src/App.tsx`. Expect only `+` lines (no removed lines), with lines 4-6, the existing `if` and the `<p role="status">` line unchanged.
3. `git status` showing `frontend/src/App.css` and `automation/pom.xml` unmodified, and no other unexpected file changed.
4. The implementation-agent or orchestrator records the output in section 05, then Final Verification is re-run.
If any existing test fails when run later, that is a REWORK item, and this PASS would no longer stand. Existing tests are not to be edited.

### Unresolved items
- FV-1 is waived by the human but remains open and unevidenced (unit suite, baseline and diff check NOT RUN). The orchestrator should record the waiver in Workflow Status or Approval Records if wanted; this review did not edit them.
- Section 08 acceptance and the FV-1 waiver are recorded in chat only, not in Approval Records.
- Pull Request approval is not given. The PR draft (section 10) should state that the unit suite and diff check were not run.

Final Verification status: PASS — FV-1 WAIVED BY HUMAN (unit suite, baseline and diff check NOT RUN)

## 10 PR Description Draft

- Section revision: PR1 (DRAFT, awaiting human approval; nothing committed, pushed or published)
- Author: github-pr-agent
- Gate used: `## 09 Final Verification` FV2 = PASS, FV-1 WAIVED BY HUMAN (waiver is risk acceptance, not evidence).
- Proposed source -> target: `feature/claudecodetest` -> `master` (base is `master`, not `main`, as named by the human)
- Repository: https://github.com/prakashp-tech/CapstoneProject_TCDocSync_Claude

### Actual git state (read-only, observed at drafting time)
- Current branch: `feature/claudecodetest`. It exists locally and on the remote (`origin/feature/claudecodetest`). `master` exists locally and on the remote (`origin/master`).
- `origin` = https://github.com/prakashp-tech/CapstoneProject_TCDocSync_Claude (fetch and push).
- `git status --short`: modified `.mcp.json`, modified `frontend/src/App.tsx`; untracked `SCRUM-44/`, `automation/evidence/`, `automation/src/main/java/LoginAutomationScrum44.java`, `frontend/src/App.scrum-44.test.tsx`.
- Informational only: `git diff --stat` showed `.mcp.json` +4 and `frontend/src/App.tsx` +10, with no deletions. This is not the formal T-7 diff check (`git diff -U0 -- frontend/src/App.tsx`) and is not evidence of AC-2.

### Proposed title
SCRUM-44: Show mock-login success message for demo@example.test

### Proposed description

**Summary**
Adds an additive mock-login branch to the login page. Entering `demo@example.test` / `DemoPass123!` (exact match) and clicking Login shows the inline success message "Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!" directly below the Login button, using three ASCII periods (per the human's clarification; not the single character from the Jira text). The user stays on the login page; no redirect. The existing `user@123` / `12345` check and its message are untouched. Invalid or empty credentials behave as before.

Jira: SCRUM-44 (https://prakashqae90.atlassian.net/browse/SCRUM-44)

**Changes**
- `frontend/src/App.tsx`: new constants `MOCK_USERNAME`, `MOCK_PASSWORD`, `MOCK_SUCCESS_MESSAGE` and a second strict-equality `if` in `handleSubmit` that sets the existing `result` state. No trimming or normalisation, no navigation, no new state. `App.css` unchanged.
- `frontend/src/App.scrum-44.test.tsx` (new): Vitest and Testing Library tests for AC-1..AC-3.
- `automation/src/main/java/LoginAutomationScrum44.java` (new): Selenium Java script, 19 cases (FT-01..FT-19), headed Chrome.
- `automation/evidence/scrum-44/FT-01.png` .. `FT-19.png`: per-case screenshots.
- `SCRUM-44/sdlc_workflow_scrum_44.md`: SDLC workflow document (requirements through final verification).

**Acceptance criteria covered**
AC-1 (AC-1.1 to AC-1.7: exact message, visible, not shown before login, mock credentials, directly below button, replaces any prior message, no redirect), AC-2 (existing authentication behavior unchanged), AC-3 (invalid or empty credentials unchanged: no message).

**Recorded test results (as recorded in the workflow, section 08)**
- Headed Google Chrome Selenium run: 19 run, 19 PASS, 0 FAIL, 0 NOT RUN (FT-01..FT-19). Process exit code 0; final line `TOTAL 19 | FAILED 0`.
- Command: `java -cp "target/classes;<maven classpath>" LoginAutomationScrum44`, run from `automation/`, against the Vite dev server at `http://127.0.0.1:5173/`.
- Versions: Chrome 159.0.8154.59, ChromeDriver 159.0.8154.112, Selenium 4.52.0, Java 27, Maven 3.10.0.
- Human accepted section 08 as passed in chat.
- The tested revision is the working tree at execution time; no commit SHA exists for it, so this does not claim that any specific HEAD was tested.

**Outstanding checks (NOT DONE)**
- Frontend unit suite (`npm run test:unit --prefix frontend`) was NOT RUN. The baseline run (T-1) was NOT RUN. No unit test result exists.
- The new `App.scrum-44.test.tsx` has never been executed; it is unknown whether it compiles or passes.
- It is unknown whether the existing `App.test.tsx`, `App.scrum-36.test.tsx` and `App.scrum-42.test.tsx` still pass.
- The formal diff check of `App.tsx` (`git diff -U0 -- frontend/src/App.tsx`, T-7) was NOT RUN. AC-2's "no production-auth code change" is not verified by diff.
- Final Verification FV-1 (the above gap) was WAIVED BY THE HUMAN ("Make the Final Verification as PASSED instead of Blocked."). The PASS would no longer stand if those checks are later run and an existing test fails.
- No raw browser console log was saved; the 19/19 result rests on the runner's reported summary and the 19 screenshots.

**Known limitations and risks**
- `automation/pom.xml` `mainClass` points to nonexistent `LoginAutomation`, so `mvn exec:java` fails for the new script. The POM is intentionally unchanged (human instruction); run with `java -cp`.
- The mock credentials are hardcoded and ungated, so they ship in production bundles (accepted risk F-2/D-2). A follow-up story to gate them behind a Vite env flag is suggested.
- Absence checks in the browser script use 400-500 ms settle delays.
- Design decisions D-1 and D-2 were not explicitly answered by the human; they were recorded as accepted assumptions.

**Reviewer checklist**
- [ ] Confirm `App.tsx` diff is additions only and the existing `user@123` / `12345` branch and message are unchanged.
- [ ] Run `npm run test:unit --prefix frontend` and confirm all four test files pass.
- [ ] Confirm the message text has three ASCII periods and no U+2026.
- [ ] Confirm `App.css`, `automation/pom.xml` and existing tests are not modified.
- [ ] Confirm `.mcp.json` is not part of this PR.
- [ ] Decide whether to accept the ungated mock credentials or require gating.
- [ ] Review the 19 screenshots in `automation/evidence/scrum-44/`.

**Changelog entry**
- SCRUM-44: login page shows the mock-login success message for `demo@example.test` / `DemoPass123!`; existing login behavior unchanged.

### Files intended for inclusion if later published
- `frontend/src/App.tsx`
- `frontend/src/App.scrum-44.test.tsx`
- `automation/src/main/java/LoginAutomationScrum44.java`
- `automation/evidence/scrum-44/` (FT-01.png .. FT-19.png only; `automation/evidence/` may also hold Maven build output, which must not be staged)
- `SCRUM-44/sdlc_workflow_scrum_44.md`
- `SCRUM-44/pr_body.md` (created only at publish time)

### Files to EXCLUDE
- `.mcp.json`: it has a pre-existing, unrelated modification (+4 lines) that is not part of SCRUM-44. It is excluded unless the human says otherwise.
- Any `automation/target/`, `node_modules`, `frontend/dist`, `.env*` or build output.

### Publish status
Not published. No commit, push or PR exists. Publishing needs the human's explicit instruction naming the repository URL, base `master` and head `feature/claudecodetest`, and an approval record for this draft. The Pull Request gate is PENDING. Also before publishing: `.gitignore` must be verified, and commit and push each need human confirmation.
