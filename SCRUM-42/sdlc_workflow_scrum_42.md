# SDLC Workflow: SCRUM-42

## Workflow Status

| Phase | Owner | Status | Evidence | Next action |
|---|---|---|---|---|
| 01 Requirements | requirements-analyst | APPROVED | Section 01, revision R3 (OQ-5 to OQ-8 accepted as open) | Complete. |
| 02 Architecture | architect | APPROVED | Section 02, revision A1 (based on Requirements R3) | Complete. |
| 03 Design Review | design-reviewer | APPROVED (PASS WITH CONDITIONS) | Section 03, revision D1 | Complete. |
| 04 Implementation Plan | implementation-planner | APPROVED | Section 04, revision P1 (H-1 to H-4 defaults accepted) | Complete. |
| 05 Implementation | implementation-agent | IMPLEMENTED — T1/T6 NOT RUN (known gap accepted by human, option 3) | Section 05, revision I1 | Complete as written. Unit tests unrun; no result claimed. Code Review must record this gap. |
| 06 Code Review | code-reviewer | APPROVED (PASS WITH CONDITIONS) | Section 06, revision CR1 | Complete. Conditions C-1 to C-4 carry forward. |
| 07 Functional Test Case Design | functional-tester | READY FOR AUTOMATION (draft F1; cases not executed) | Section 07, revision F1 | Human to review F1 and explicitly authorize Phase 08 (compile and run LoginAutomationScrum42.java in headed Chrome). |
| 08 Automation Testing | automation-tester | EXECUTED — 18 of 19 cases PASS, TC-05 PARTIAL (draft AT2; headed Chrome run exit 0) | Section 08, revision AT2; run log SCRUM-42/evidence/scrum42_automation_run.log (attempt 3, exit 0); earlier blocked log kept as history | Human to decide: extend script for TC-05 URL/page-text checks or accept TC-05 as partial; authorize unit/build/lint runs (C-1, C-2) or accept the gap; then Final Verification. |
| 09 Final Verification | final-reviewer | PASS BY HUMAN OVERRIDE (reviewer verdict FV1 remains BLOCKED; section 09 unchanged) | Section 09, revision FV1; override recorded in Approval Records | Human accepted known gaps: unit/build/lint never run (C-1, C-2), TC-05 partial, A-OQ5 to A-OQ8 unconfirmed, SCRUM-41 script fails by design. Proceed to PR description draft. |
| 10 PR Description Draft | github-pr-agent | APPROVED BY HUMAN (draft accepted) | Section 10, revision PR1 | Complete. No commit, push, branch or PR done (folder is not a git repository). Publishing is left to the human unless explicitly authorized. |

### Approval Records

| Gate | Decision | Human approver | Section and revision | Decision evidence |
|---|---|---|---|---|
| Requirements | APPROVED (with OQ-5 to OQ-8 accepted as open) | prakash_p (user) | Section 01, revision R3 | Human message: "Mark them as open and proceed to next phase treating it as my approval." |
| Architecture | APPROVED (A1 as written, including its stated OQ-5 to OQ-8 assumptions; no separate confirmation of them given) | prakash_p (user) | Section 02, revision A1 | Human message: "I approve the architecture A1. Move to Design Review." |
| Design Review | APPROVED (verdict PASS WITH CONDITIONS; conditions R-1 to R-8 carried to the plan, no separate confirmation of OQ-5 to OQ-8 given) | prakash_p (user) | Section 03, revision D1 | Human message: "I approve design review proceed with implementation plan" |
| Implementation Plan | APPROVED (defaults accepted for H-1 to H-4: old pair retired; new LoginAutomationScrum42.java, SCRUM-41 script untouched; pre-existing Email-based tests isolated, not fixed; OQ-5 to OQ-7 proceed as assumptions) | prakash_p (user) | Section 04, revision P1 | Human message: "1. I approve Plan P1 and accept default. 2. I approve the implementation plan also" |
| Implementation Authorization | AUTHORIZED | prakash_p (user) | Section 04, revision P1 (tasks T1 to T7) | Human message: "I authorize implementation of Plan P1." |
| Code Review | APPROVED (verdict PASS WITH CONDITIONS, no blocker; conditions C-1 to C-4 carried forward, unit/build/lint runs still outstanding) | prakash_p (user) | Section 06, revision CR1 | Human message: "I approve the code review CR1" |
| Functional Test Case Design | APPROVED (F1 as written; READY FOR AUTOMATION; recorded after the fact) | prakash_p (user) | Section 07, revision F1 | Human message: "yes proceed." in reply to the orchestrator's question whether to record F1 and AT2 as approved. Phase 08 execution had been authorized earlier. |
| Automation Testing | APPROVED (AT2 as written: 18 of 19 PASS, TC-05 partial; headed Chrome run exit 0; C-1/C-2 not run) | prakash_p (user) | Section 08, revision AT2 | Same message as above. |
| PR Description Draft | APPROVED (accepted as written; states the FV1 override and accepted gaps) | prakash_p (user) | Section 10, revision PR1 | Human message: "I approve and accepted" |
| PR Publish Authorization | AUTHORIZED (commit to feature/claudecodetest, push, open PR into master) | prakash_p (user) | Section 10, revision PR1 (head `feature/claudecodetest`, base `master`, repo https://github.com/prakashp-tech/CapstoneProject_TCDocSync_Claude) | Human message: "Master is already created. I give you access to create a pull request for the branch from feature/claudecodetest to master branch. Edit appropriate files to make it done. Add Tools if necessary for creating pull request" |
| Final Verification override | OVERRIDDEN BY HUMAN (reviewer verdict FV1 = BLOCKED, not changed; accepted gaps: unit/build/lint never run, so CR1 condition C-1/C-2 waived; TC-05 partial; A-OQ5 to A-OQ8 unconfirmed; SCRUM-41 script fails by design) | prakash_p (user) | Section 09, revision FV1 | Human message: "I override final reviewer comments. Mark it as Pass and proceed with PR Process" |

## 01 Requirements

- Section revision: R3 (draft, awaiting human approval; supersedes R2)
- Jira issue key: SCRUM-42
- Jira summary: New Login Validation Check1
- Jira source reference: https://prakashqae90.atlassian.net/browse/SCRUM-42 (issue id 10137, type Story, status To Do, fetched from Jira on 2026-12-16; description last updated 2026-12-16T11:46:21+0530)
- Acceptance criteria from Jira (exact text from the issue description; the issue has no separate acceptance-criteria field):
  > **Given** a user is on the login page, **when** they enter valid credentials and click **Login**, **then** the page displays the message **"Valid user - Please Proceed to Login. Greetings!!!"**.
- Human clarifications (human answers to R1 questions Q1–Q5, quoted verbatim; not part of the Jira criteria):
  - Q1 (what counts as valid credentials): "Test Credentials: user@123 Password: 12345" (username `user@123`, password `12345`)
  - Q2 (message text exactly `Valid user - Please Proceed to Login. Greetings!!!` without quotes?): "Yes"
  - Q3 (does the message replace or change any existing success behavior, such as a redirect?): "Yes"
  - Q4 (invalid-credential behavior out of scope?): "Yes"
  - Q5 (where the message appears; persist or disappear): "it should persist"
  - Human answers to R2 questions OQ-1 to OQ-4 (quoted verbatim):
    - OQ-1 (which existing success behavior does the message replace; for example is a redirect removed or an existing message replaced): "an existing message replaced"
    - OQ-2 (where on the page does the message appear): "Bottom"
    - OQ-3 (does persist also mean it survives a page reload or navigation, or only until the user's next action): "until next action"
    - OQ-4 (does the app already accept user@123 / 12345, or must they be added; should other credentials count as valid): "no other credentails allowed"
- Requirements:
  - REQ-1: On the login page, a user who enters the valid test credentials (username `user@123`, password `12345`) and clicks Login sees the success message `Valid user - Please Proceed to Login. Greetings!!!` on the page.
  - REQ-2 (from Q2): The displayed text is exactly `Valid user - Please Proceed to Login. Greetings!!!`, without surrounding quotes.
  - REQ-3 (from Q5, OQ-3): Once displayed, the message persists (does not disappear on its own) until the user's next action.
  - REQ-4 (from Q3, OQ-1, partly open): The new message replaces an existing message on the login page, so the replaced message is no longer shown after a successful login. Which existing message (and its text), and whether any redirect exists, is not stated (see OQ-5).
  - REQ-5 (from OQ-2, partly open): The message appears at the bottom of the page. Whether "bottom" means below the login form or the bottom of the viewport is not stated (see OQ-6).
  - REQ-6 (from OQ-4): `user@123` / `12345` is the only valid credential pair; no other credentials are accepted as valid, so the success message is not shown for any other credentials.
  - Out of scope (from Q4): How invalid credentials are handled or displayed. No criterion is written for it beyond REQ-6.
- Testable acceptance criteria with stable criterion IDs:
  - AC-1 (from REQ-1, REQ-2): Given a user is on the login page, when they enter valid credentials (username `user@123`, password `12345`) and click Login, then the page displays the message `Valid user - Please Proceed to Login. Greetings!!!` (text matched exactly, including capitalization, hyphen and the three exclamation marks, without quotes).
  - AC-2 (from REQ-3): Given the message from AC-1 is displayed, when the user has taken no further action, then the message stays visible (it does not disappear on its own). When the user takes their next action, the message is no longer required to persist. Persistence across page reload or navigation is not required (the human said "until next action"). What counts as a "next action" is not defined (see OQ-7).
  - AC-3 (from REQ-4, partly testable): Given a successful login with `user@123` / `12345`, when the page shows the result, then the new message `Valid user - Please Proceed to Login. Greetings!!!` is displayed and the existing message it replaces is not displayed. The identity and text of the replaced message are unknown (OQ-5), so the "not displayed" check cannot be written until OQ-5 is answered.
  - AC-4 (from REQ-5, partly testable): Given the message from AC-1 is displayed, then it is positioned at the bottom of the page. The exact definition of "bottom" is open (OQ-6).
  - AC-5 (from REQ-6): Given a user is on the login page, when they enter any credentials other than username `user@123` with password `12345` and click Login, then the message `Valid user - Please Proceed to Login. Greetings!!!` is not displayed. No other invalid-credential behavior is specified.
- Unresolved questions (the human must answer any that affect acceptance):
  - OQ-5 (follows OQ-1): Which existing message is replaced, and what is its text? Does the app currently redirect after a successful login, and should any such redirect stay, or be removed? (The answer said only "an existing message replaced".)
  - OQ-6 (follows OQ-2): Does "Bottom" mean below the login form within the page content, or fixed to the bottom of the viewport?
  - OQ-7 (follows OQ-3): What counts as the "next action" that ends persistence: editing a field, clicking Login again, or any interaction? What should the page show after that action?
  - OQ-8 (follows OQ-4): Does the app already accept `user@123` / `12345`, or must they be added? The answer says only that no other credentials are allowed. The architect may determine the current behavior from the codebase, but the human must confirm if the existing credential rules must change.

## 02 Architecture

- Section revision: A1 (draft, awaiting human approval)
- Approved Requirements revision used: R3 (human-approved with OQ-5 to OQ-8 accepted as open)
- Files inspected (all read successfully): `frontend/src/App.tsx`, `frontend/src/App.css`, `frontend/src/App.test.tsx`, `frontend/src/App.scrum-36.test.tsx`. Files listed but not read: `frontend/src/main.tsx`, `frontend/src/index.css`. `automation/` was not inspected (not needed for architecture).

### Existing behavior (observed in code)
- `frontend/src/App.tsx` is a single `App` component with `username`, `password` and `result` (`string | null`) state. There is no router, no network call and no redirect.
- `handleSubmit` calls `preventDefault()`, sets `result` to `null`, then compares `username === 'capstone_test_user'` and `password === 'DemoOnly-7x!42'` (exact, hard-coded). On match it sets `result` to `Valid user - Please Proceed to Login`. For any other input nothing is shown (no invalid-credential message in the current code).
- The result renders as `<p role="status">` inside the `<form>`, after the Login button, i.e. below the form fields within the card, which is centered in `.login-page` (CSS grid, `place-items: center`).
- `result` is cleared only at the next submit. Editing fields does not clear it. It does not auto-disappear.
- Existing tests: `App.scrum-36.test.tsx` and `App.test.tsx` assert the old text `Valid user - Please Proceed to Login` with the old credentials. Several other assertions in them (Email label, `Email is required.`, `Invalid email or password.`, `Valid user - Please Proceed`) do not match current `App.tsx`, so those suites are already inconsistent with the code. Their current pass/fail state was not run.

### Resolution of open questions from the codebase
- OQ-5 (partly resolved): The existing message replaced is `Valid user - Please Proceed to Login` (the success `<p role="status">` in `App.tsx`). No redirect exists, so none needs removing or keeping. Remaining ask for the human: confirm that the old text is the message intended by "an existing message replaced".
- OQ-8 (resolved from code, needs human confirmation): The app does NOT accept `user@123` / `12345`; it accepts only `capstone_test_user` / `DemoOnly-7x!42`. Per REQ-6 (no other credentials valid) the proposed change REPLACES the existing credential pair rather than adding a second one. This removes the old pair as valid. Human must confirm this.
- OQ-6 (assumption, flag for confirmation): "Bottom" is interpreted as below the login form within the page content (the existing message position, after the Login button, inside the card), not fixed to the viewport. If the human wants a viewport-fixed bar, a CSS-only change to the message element is needed (`position: fixed; bottom: 0`) and AC-4 must be restated.
- OQ-7 (assumption, flag for confirmation): "Next action" is interpreted as the next Login submit (existing behavior: `result` is cleared at submit start). Message therefore stays through field edits and clears/changes only on the next Login click. If editing a field should also clear it, add `setResult(null)` in the two `onChange` handlers.

### Proposed changes (minimal; no new components or dependencies)
1. `frontend/src/App.tsx`, `handleSubmit`: change the credential comparison to `username === 'user@123' && password === '12345'` and the success string to `Valid user - Please Proceed to Login. Greetings!!!`. Keep `setResult(null)` at the start so that any other credentials show no message (AC-5).
2. Keep the `<p role="status">` rendering and its position after the Login button (bottom of the form card). Optionally define the two values as module-level constants in `App.tsx`; no new file is needed.
3. `frontend/src/App.css`: no change under the OQ-6 assumption.
4. Tests (for later phases): update existing assertions in `App.test.tsx` and `App.scrum-36.test.tsx` to the new credentials and text, and add cases for AC-2 to AC-5. Pre-existing mismatches in those files (Email-based tests) are out of scope unless the human directs otherwise; the planner should decide whether to fix or isolate them.

### Control flow
User types username and password (React state) -> clicks Login -> `handleSubmit` prevents default submit, clears `result` -> exact match against `user@123` / `12345` -> if match, set `result` to the new message -> `<p role="status">` renders below the Login button -> remains until the next submit (no timer, no navigation, no storage). Non-match: `result` stays `null`, nothing is shown.

### Reuse decisions and tradeoffs
- Reuse the existing `result` state, `role="status"` element and submit handler; this satisfies "replace an existing message" with the smallest diff and no redirect handling.
- Credentials stay hard-coded client-side, as today (demo app, no backend). Tradeoff: not secure, but consistent with the existing design and out of scope.
- Replacing (not adding) the old credential pair breaks any existing test or automation script that uses `capstone_test_user`; later phases must check `automation/` for such references (not inspected here).

### Acceptance criteria coverage
- AC-1: Change 1 (credentials, exact message text); status element renders it.
- AC-2: Existing behavior retained: no timer, `result` cleared only at next submit (subject to OQ-7 assumption).
- AC-3: Change 1 replaces the old message string, so the old `Valid user - Please Proceed to Login` text is no longer produced; there is no redirect. Fully testable now that OQ-5 is answered from code (pending human confirmation).
- AC-4: Existing position below the form fields, at the bottom of the form card (subject to OQ-6 assumption).
- AC-5: Strict equality on the single credential pair; all others leave `result` null.
- REQ-1 to REQ-6 map to AC-1 to AC-5 as defined in Requirements R3.

### Unresolved decisions for human confirmation
- OQ-5: confirm the replaced message is the old success text.
- OQ-6: confirm "bottom" = below the form within the page.
- OQ-7: confirm "next action" = next Login click (alternatively any field edit).
- OQ-8: confirm the old pair `capstone_test_user` / `DemoOnly-7x!42` stops being valid.

## 03 Design Review

- Section revision: D1 (draft, awaiting human approval)
- Reviewer: design-reviewer
- Inputs assessed: Section 01 Requirements R3 (approved, OQ-5 to OQ-8 accepted as open); Section 02 Architecture A1 (approved as written; its OQ-5 to OQ-8 assumptions were not separately confirmed by the human).
- Additional evidence checked (read-only search of the repo for `capstone_test_user`, `DemoOnly` and `Please Proceed`): `frontend/src/App.tsx` lines 15-18, `frontend/src/App.test.tsx` lines 51/66-71/83, `frontend/src/App.scrum-36.test.tsx` lines 13-18/29, `automation/src/main/java/LoginAutomationScrum41.java` lines 17-19. No tests were run.
- Verdict: PASS WITH CONDITIONS. No architecture defects found; no return to the Architect is needed. The design is minimal and consistent with R3. The conditions are the risks and decisions below, which the planner must carry and the human should confirm.

### Per-criterion coverage
| Criterion | Covered by A1 | Assessment |
|---|---|---|
| AC-1 | Change 1 (credentials `user@123` / `12345`, exact message text, existing `<p role="status">`) | Covered. Text must match character for character, including the hyphen and three exclamation marks. |
| AC-2 | No timer; `result` cleared only at next submit | Covered under the OQ-7 assumption (next action = next Login click). Field edits do not clear it. |
| AC-3 | Old string replaced in the same element; no redirect exists | Covered. A1 resolved OQ-5 from code (old text `Valid user - Please Proceed to Login`). R3 still lists AC-3 as "partly testable", so the test case must be written against the old text, pending human confirmation. |
| AC-4 | Existing position after the Login button, inside the form card | Covered only under the OQ-6 assumption (below the form, not viewport-fixed). It is not literally the "bottom of the page", because the card is centered by CSS grid. Weakest criterion. |
| AC-5 | Strict equality on the single pair; `result` reset to `null` first | Covered. The old pair also stops working (see R-1). |

REQ-1 to REQ-6 trace to AC-1 to AC-5 without gaps. The out-of-scope item (invalid-credential messaging) is respected: no new message is added.

### Findings
| ID | Severity | Finding | Proposed correction |
|---|---|---|---|
| R-1 | High | Replacing the credential pair removes `capstone_test_user` / `DemoOnly-7x!42` as valid. The human's "no other credentials allowed" supports this, but nobody explicitly confirmed the old pair is retired (OQ-8). | Human confirms in this gate. The plan must list every dependent artifact (R-2, R-3). |
| R-2 | High | `automation/src/main/java/LoginAutomationScrum41.java` hard-codes the old username, password and old success text (lines 17-19). It will fail after the change. A1 did not inspect `automation/`. | Plan a task to update the script, or a new SCRUM-42 script, to the new pair and text. Decide whether SCRUM-41 evidence stays as a historical record. Do not edit it before Implementation authorization. |
| R-3 | Medium | The unit tests `App.test.tsx` and `App.scrum-36.test.tsx` use the old pair and old text. They are also already out of sync with `App.tsx` (Email label, `Email is required.`, `Invalid email or password.`, text `Valid user - Please Proceed`). Their current state is unknown because nothing was run. | Planner should first record a baseline test run, then update the success-path assertions, and either fix or explicitly isolate the pre-existing failures. Do not report a pre-existing failure as caused by SCRUM-42, and do not report an unrun suite as passed. |
| R-4 | Medium | OQ-6 assumption (below the form inside the card). If the human meant bottom of the viewport or page, AC-4 and the CSS change. | Human confirms. If viewport-fixed, A1 needs a CSS change and AC-4 restated (return to Architect). |
| R-5 | Low | OQ-7 assumption (next action = next Login click). If any field edit should clear the message, two `onChange` handlers need `setResult(null)`. AC-2 then reads differently. | Human confirms. Cheap to change either way. |
| R-6 | Low | OQ-5 old-message identity inferred from code, not confirmed by the human. | Human confirms. Low risk because only one success message exists. |
| R-7 | Low | Credentials stay hard-coded in client code (test credentials in the bundle). Acceptable for this demo app and unchanged in nature. | No change. Note in the PR description. |
| R-8 | Info | After a failed attempt following a success, `result` resets to `null`, so the message disappears. This matches "until next action". The Section 01 header still says "draft" although it is approved. | None for design. Orchestrator may tidy the header. |

### Test and edge-case notes for later phases
- Cover: exact text (AC-1), still visible after a wait with no action (AC-2), old text absent (AC-3), element position after the form fields (AC-4), wrong username, wrong password, empty fields, the old pair, and case or whitespace variants of the new pair (AC-5; comparison is exact and case-sensitive).
- Verify success then failed login clears the message, and success then success shows it again.
- Browser tests must run in headed Google Chrome.

### Architecture defects requiring Architect rework
None.

### Unresolved decisions for the human
1. Confirm the old pair `capstone_test_user` / `DemoOnly-7x!42` is retired (OQ-8, R-1).
2. Confirm the replaced message is `Valid user - Please Proceed to Login` (OQ-5).
3. Confirm "bottom" = below the form inside the card (OQ-6).
4. Confirm "next action" = next Login click (OQ-7).
5. Decide how to handle `LoginAutomationScrum41.java` and pre-existing out-of-sync unit tests (R-2, R-3), or leave it to the planner.

Design Review PASS is not human approval; approval is recorded only by the orchestrator.

## 04 Implementation Plan

- Section revision: P1 (draft, awaiting human plan approval)
- Inputs: Requirements R3, Architecture A1, Design Review D1 (all human-approved). OQ-5 to OQ-8 are carried as stated, unconfirmed assumptions (see Assumptions).
- Scope check (read-only grep for `capstone_test_user|DemoOnly|Please Proceed`, excluding SCRUM-42): `frontend/src/App.tsx` (3), `frontend/src/App.test.tsx` (5), `frontend/src/App.scrum-36.test.tsx` (4), `automation/src/main/java/LoginAutomationScrum41.java` (3). `automation/` holds only that one script plus `pom.xml`. No tests were run in this phase.
- This plan does not authorize implementation. Implementation Authorization is a separate human gate.

### Human decisions needed before implementation (flags)
| ID | Decision | Default if the human states none | Affects |
|---|---|---|---|
| H-1 | Confirm the old pair `capstone_test_user` / `DemoOnly-7x!42` is retired (OQ-8, R-1). | Retired. | T2, T3, T5 |
| H-2 | SCRUM-41 history: add a new `LoginAutomationScrum42.java` (keeps SCRUM-41 script and evidence as a historical record) or edit `LoginAutomationScrum41.java` in place. | Add new SCRUM-42 script; leave the SCRUM-41 file untouched. Note: the SCRUM-41 script will then fail if run against the new app. | T5 |
| H-3 | Pre-existing out-of-sync unit tests (Email-based): fix them, or isolate them (for example `describe.skip` / `it.skip` with a comment naming the pre-existing cause). | Isolate, not fix, so the diff stays minimal; the skip list is reported openly, never as passed. | T4 |
| H-4 | Confirm OQ-5 (replaced message is the old success text), OQ-6 (bottom = below the form inside the card), OQ-7 (next action = next Login click). | Proceed on the stated assumptions. If OQ-6 changes to viewport-fixed, return to Architect (CSS change, AC-4 restated). If OQ-7 changes to field edit, add `setResult(null)` to the two `onChange` handlers (small change to T2 and a new test in T4). | T2, T4, AC-2, AC-4 |

### Assumptions carried (not human-confirmed)
- A-OQ5: replaced message is `Valid user - Please Proceed to Login`.
- A-OQ6: "bottom" = after the Login button, inside the form card (not viewport-fixed).
- A-OQ7: "next action" = next Login submit.
- A-OQ8: the old pair stops being valid; `user@123` / `12345` is the only valid pair.
These must be restated in the Code Review, test design, and PR description.

### Tasks (dependency order)
| Task | Description | Depends on | Expected changes | Criteria |
|---|---|---|---|---|
| T0 | Human decisions H-1 to H-4 recorded by the orchestrator, and Implementation Authorization granted. | Plan approval | None (gate). | All |
| T1 | Baseline unit-test run before any edit: `npm run test:unit --prefix frontend`. Record per-file and per-test pass/fail, the exact command, date, and output location. Classify each failure as pre-existing. If the run cannot execute (for example missing dependencies), report the blocker; do not mark anything passed. | T0 | No source change. Result recorded in Section 05 evidence. | Baseline for R-3 |
| T2 | Edit `frontend/src/App.tsx` `handleSubmit`: compare `username === 'user@123' && password === '12345'` (strict, case-sensitive, no trimming); success text exactly `Valid user - Please Proceed to Login. Greetings!!!`. Keep `setResult(null)` first, the `<p role="status">` and its position after the Login button, no timer, no redirect. Optionally use two module-level constants for the credentials and one for the message. | T1 | `frontend/src/App.tsx` only. `App.css` unchanged (A-OQ6). | AC-1, AC-2, AC-3, AC-4, AC-5 |
| T3 | Search the repo again for `capstone_test_user`, `DemoOnly-7x!42` and `Valid user - Please Proceed to Login` (without the Greetings suffix) to confirm no live reference to the retired pair or old text remains outside deliberately retained history. | T2 | None expected; report-only. | AC-3, AC-5 (R-1) |
| T4 | Update unit tests. (a) In `App.test.tsx` and `App.scrum-36.test.tsx`, change success-path assertions to `user@123` / `12345` and the new exact text. (b) Handle the pre-existing Email-based failures per H-3 (default isolate with a documented reason). (c) Add SCRUM-42 cases, in an existing file or a new `frontend/src/App.scrum-42.test.tsx`: exact new text (AC-1); message still present after a wait with no action, using fake timers (AC-2); old text `Valid user - Please Proceed to Login` absent, using an exact-match query, since the new text contains it as a prefix (AC-3); message element is after the Login button within the form (AC-4, DOM order only; real layout is checked in the browser); wrong username, wrong password, both wrong, empty fields, old pair, case variants and whitespace variants of the new pair each show no message (AC-5); success then failed login clears the message; success then success shows it again. | T2 | `frontend/src/App.test.tsx`, `frontend/src/App.scrum-36.test.tsx`, optionally new `frontend/src/App.scrum-42.test.tsx`. | AC-1 to AC-5 |
| T5 | Automation script per H-2. Default: create `automation/src/main/java/LoginAutomationScrum42.java` modeled on the SCRUM-41 script (headed Google Chrome only), using `user@123` / `12345`, asserting the exact new text, that it is below the Login button (AC-4), that it persists after a wait (AC-2), that the old text is absent, and that invalid pairs show no message. Evidence at the existing evidence path convention. If the human chooses an in-place edit, update the three hard-coded values (credentials and success text, around lines 17-19) in `LoginAutomationScrum41.java` instead. The script is written in Implementation only if authorized there; running it belongs to Phase 08. | T2 | New `automation/src/main/java/LoginAutomationScrum42.java` (or the in-place edit). `pom.xml` untouched unless a build need is shown. | AC-1 to AC-5 (browser level) |
| T6 | Post-change unit run: same command as T1. Report counts and compare to the baseline. Separate (i) the new and updated SCRUM-42 tests, (ii) tests still failing that were already failing in T1, (iii) isolated tests. Any new failure is a SCRUM-42 regression and must be fixed before handoff. Run `npm run build --prefix frontend` (or the lint/type check script that already exists) only if such a script exists. | T2, T4 | None. Evidence recorded in Section 05. | AC-1 to AC-5 |
| T7 | Implementation handoff in Section 05: list the changed files, the baseline versus post-change results, the pre-existing failures and how they were handled, the assumptions, the unrun items (browser script until Phase 08), and the SCRUM-41 decision. | T3, T5, T6 | Section 05 only. | Traceability |

### Verification plan and criterion mapping
| Criterion | Unit level (T4, run in T6) | Browser level (T5, run in Phase 08, headed Google Chrome) | Notes |
|---|---|---|---|
| AC-1 | Enter new pair, click Login, role `status` text equals the exact string. | Same in the real page. | Character-exact: hyphen, three exclamation marks, no quotes. |
| AC-2 | Fake-timer advance, message still present; field edits do not clear it. | Wait a few seconds with no action; message still visible. | Under A-OQ7. Reload or navigation is not required. |
| AC-3 | Exact-match query for the old text finds nothing. | Page text does not contain a standalone old message; only the new one. | Under A-OQ5. No redirect exists. |
| AC-4 | DOM order: message after the Login button inside the form. | Message is below the Login button and inside the card. | Weakest criterion; relies on A-OQ6. The viewport "bottom" is not tested. |
| AC-5 | Invalid combinations and the old pair show no message. | Several invalid pairs, plus the old pair, show no message. | Exact, case-sensitive comparison. |

### Risks and handling
- R-1: handled by T2, T3, H-1.
- R-2: handled by T5 and H-2. The SCRUM-41 script is not edited before authorization.
- R-3: handled by T1, T4, T6, H-3. No pre-existing failure is attributed to SCRUM-42, and no unrun suite is reported as passed.
- R-4, R-5, R-6: assumptions A-OQ5 to A-OQ7, H-4; cheap to change.
- R-7: note in the PR description that test credentials are hard-coded client-side.
- Possible query pitfall: `getByText` with a substring matcher would match the new text when searching for the old text. T4 must use exact string matching.

### Explicit exclusions
- No change to `frontend/src/App.css`, `main.tsx`, `index.css`, `package.json` or dependencies.
- No invalid-credential message, no redirect, no persistence across reload or navigation, no timer, no backend, no secure credential handling.
- No new components or new files in `frontend/src` other than an optional SCRUM-42 test file.
- No fixing of the app's pre-existing Email-based test expectations beyond the H-3 decision.
- No edits to Workflow Status or Approval Records by the implementer; no commit, push, PR, or merge.
- No tests run and no application code edited in this planning phase.

## 05 Implementation

- Section revision: I1 (draft, awaiting Code Review)
- Plan implemented: P1 (approved), Implementation Authorization recorded. Tasks T1 to T7.
- Implementer: implementation-agent. Date: 2026-12-16.

### Task status
| Task | Status | Notes |
|---|---|---|
| T1 Baseline unit run | NOT RUN (BLOCKER) | The implementation agent had no shell or command-execution tool, so `npm run test:unit --prefix frontend` could not be executed. No baseline exists and none is claimed. Because the baseline could not be captured, edits proceeded without one. Pre-existing failure status below comes from static reading only. |
| T2 App.tsx edit | DONE | Module constants `VALID_USERNAME = 'user@123'`, `VALID_PASSWORD = '12345'`, `SUCCESS_MESSAGE = 'Valid user - Please Proceed to Login. Greetings!!!'`; strict `===` comparison; `setResult(null)` first; `<p role="status">` and position unchanged; no timer, no redirect. |
| T3 Repo re-search | DONE | Grep over `frontend/src` and `automation/src`: the old pair and old text remain only in (a) `LoginAutomationScrum41.java` lines 17-19, retained deliberately as history per H-2; (b) `LoginAutomationScrum42.java` and `App.scrum-42.test.tsx`, as negative checks (old pair must show no message; old text must be absent). No live reference in `App.tsx`. |
| T4 Unit tests | DONE (not run) | See changed files. |
| T5 Automation script | DONE (not run) | New `LoginAutomationScrum42.java`. |
| T6 Post-change unit run | NOT RUN (BLOCKER) | Same blocker as T1. No build/type check was run either. |
| T7 Handoff | DONE | This section. |

### Changed files (absolute paths)
- Edited: `c:\Users\PrakashP\OneDrive - EPAM\Documents\Capstone Project Details\capstone_Claudecode\Capstone_Claude_Code\Capstone_Claude\frontend\src\App.tsx`
- Edited: `...\frontend\src\App.test.tsx`: success-path test now uses `user@123` / `12345` and the new text. The other four tests (required errors, malformed-email `it.each`, mismatch/replace, wrong email) changed to `it.skip` / `it.skip.each` with a comment naming the pre-existing cause.
- Edited: `...\frontend\src\App.scrum-36.test.tsx`: success test updated to the new pair and text; the "replaces prior success with exact mismatch" test changed to `it.skip` with a comment.
- New: `...\frontend\src\App.scrum-42.test.tsx`: AC-1 exact text; AC-2 fake timers (60 s advance) plus field edit, message still present; AC-3 exact-match old text absent; AC-4 DOM order inside the form after the Login button; AC-5 `it.each` of wrong username, wrong password, both wrong, empty, old pair, uppercase username, leading and trailing space variants; success then failure clears; success then success shows again.
- New: `...\automation\src\main\java\LoginAutomationScrum42.java` (headed Chrome, `--start-maximized`, no headless): checks AC-1, AC-4 (geometry below the Login button, inside the form), AC-3, AC-2 (5 s wait), AC-5 (seven invalid pairs including the old pair). App URL via `-Dscrum42.app.url`, default `http://127.0.0.1:5173/`.
- Untouched: `LoginAutomationScrum41.java` (H-2), `App.css`, `main.tsx`, `index.css`, `package.json`, `pom.xml`.

### Baseline versus post-change results
- Baseline: NOT AVAILABLE (T1 blocker).
- Post-change: NOT RUN (T6 blocker). No pass is claimed for any test.

### Pre-existing failures and handling (H-3: isolate, not fix)
Static reading of the pre-edit tests against the pre-edit `App.tsx` suggests these were already failing (they use an `Email` label, `Email is required.`, `Invalid email or password.`, or `Valid user - Please Proceed`, none of which `App.tsx` produced). Not confirmed by a run. All were set to skip with a comment, so they will be reported as skipped, never as passed:
- `App.test.tsx`: "shows required errors for both empty fields"; "shows a field-associated format error for malformed email" (8 cases); "shows exact mismatch and replaces prior success on the same page"; "shows exact mismatch for a wrong well-formed email".
- `App.scrum-36.test.tsx`: "replaces prior success with exact mismatch and keeps the page URL unchanged".

### Assumptions carried (not human-confirmed)
A-OQ5 (replaced message is the old success text), A-OQ6 (bottom = below the Login button inside the card), A-OQ7 (next action = next Login submit), A-OQ8 (old pair retired). Test credentials are hard-coded client-side (R-7); mention in the PR.

### Unrun items and risks
- Unit tests (all files): not run. Reviewer or tester must run `npm run test:unit --prefix frontend` from the repo root. The new AC-2 test uses `vi.useFakeTimers({ shouldAdvanceTime: true })` with `userEvent.setup({ advanceTimers })`; it is unverified and may need adjustment if it fails.
- `npm run build` / type check: not run. `App.scrum-42.test.tsx` uses a non-null assertion and `ReturnType<typeof userEvent.setup>`; unverified for lint rules.
- Browser script `LoginAutomationScrum42.java`: written, not compiled, not run (Phase 08). `LoginAutomationScrum41.java` will fail against the new app by design (H-2).
- Evidence paths: none generated yet.
- No commit, push, PR, or install performed. Workflow Status and Approval Records not edited.

## 06 Code Review

- Section revision: CR1 (draft, awaiting human approval)
- Reviewer: code-reviewer
- Inputs assessed: Requirements R3, Architecture A1, Design Review D1, Implementation Plan P1, Implementation I1 (all as recorded in the workflow). Review method: reading the actual files only. No tests, build, lint or type check were run by this reviewer.
- Files read: `frontend/src/App.tsx`, `frontend/src/App.test.tsx`, `frontend/src/App.scrum-36.test.tsx`, `frontend/src/App.scrum-42.test.tsx` (new), `automation/src/main/java/LoginAutomationScrum42.java` (new), plus a grep of `automation/` and a grep of `frontend/package.json` scripts and dependencies.
- Verdict: PASS WITH CONDITIONS. No blocker. Rework owner: none for code. The conditions below must be met before Final Verification (not before Phase 07 test design).

### Recorded gap (not a pass)
- T1 baseline and T6 post-change unit runs were NOT RUN (the implementation agent had no shell; the human accepted proceeding). Consequence: no unit test, build (`tsc -b`), or lint (`oxlint`) result exists for this change, and the pre-existing failure classification of the skipped tests rests on static reading only. The baseline can no longer be captured, because the code is already edited. This review claims no test as passed.
- Decision: recorded condition, not a blocker for this gate. Reasons: the human explicitly accepted the gap; the code is small and was verified by reading; the risk moves to a run that is cheap and still required later. It becomes blocking at Final Verification: that phase must not PASS without an actual `npm run test:unit --prefix frontend` result (and ideally `npm run build --prefix frontend` and `npm run lint --prefix frontend`) with the command, date, and output recorded.

### Conditions
- C-1: Run `npm run test:unit --prefix frontend` and record counts, per-file results and skipped tests. Any failure in `App.scrum-42.test.tsx`, or in the updated success tests of `App.test.tsx` and `App.scrum-36.test.tsx`, is a SCRUM-42 defect, owner implementation-agent. The test-design/automation-tester phase or the human may run it.
- C-2: Run `npm run build --prefix frontend` (`tsc -b && vite build`) and `npm run lint --prefix frontend` (`oxlint`), and record results.
- C-3: Compile and run `LoginAutomationScrum42.java` in headed Chrome in Phase 08 (written, never compiled).
- C-4: Restate assumptions A-OQ5 to A-OQ8 in test design and the PR description. Note that test credentials are hard-coded client-side (R-7).

### Per-criterion coverage (by reading)
| Criterion | Code | Unit test | Browser script | Assessment |
|---|---|---|---|---|
| AC-1 | `App.tsx` lines 4-6, 18-22: `user@123` / `12345`, message `Valid user - Please Proceed to Login. Greetings!!!` (character-for-character matches R3) | `App.scrum-42.test.tsx` AC-1 (exact `textContent`, one status element); updated success tests in the other two files | AC-1 check, exact `getText` | Covered |
| AC-2 | No timer, no storage; `result` cleared only in `handleSubmit`; field edits do not clear it | AC-2 test: fake timers, 60 s advance, then a field edit, message still present | 5 s sleep, message still present | Covered (A-OQ7) |
| AC-3 | Old string no longer produced anywhere in `App.tsx`; no redirect | `queryByText(OLD_TEXT, { exact: true })` is null and the new text is found. The exact-match query is correct, because default `getByText` matching is a full-string match and not a substring match | Compares each status text to the old text for inequality | Covered (A-OQ5) |
| AC-4 | `<p role="status">` after the Login `<button>` inside `<form>`; `App.css` not changed by this implementation | DOM order via `compareDocumentPosition` and `form.contains` | Geometry below the button, inside the form | Covered under A-OQ6 only (below the form, not viewport-fixed). Weakest criterion, as D1 noted |
| AC-5 | Strict `===`, no trim, no case folding; `setResult(null)` first | `it.each` of 9 cases: wrong user, wrong password, both wrong, empty, old pair, uppercase, leading space, trailing space on user, trailing space on password. Plus success then failure clears, and success then success shows again | 7 invalid pairs, including the old pair | Covered |

### Plan exclusions check
- No invalid-credential message, redirect, timer, storage or new dependency in `App.tsx`. Confirmed by reading.
- `App.css`, `pom.xml`, `package.json`: nothing observed contradicts "untouched". There is no git repository, so an unchanged state cannot be proven by diff. `package.json` still defines `test:unit`, `build` and `lint` scripts, with vitest 4.1.12, jsdom and testing-library/user-event, matching what the tests import.
- `LoginAutomationScrum41.java`: still holds the old pair and old text (lines 17-19), as H-2 decided. It will fail against the new app by design.
- The only new files are `App.scrum-42.test.tsx` and `LoginAutomationScrum42.java`, both allowed by P1. No `main.tsx`, `index.css` or other source change was seen.
- Retired pair and old text appear only as negative checks in the SCRUM-42 test and script, and as history in the SCRUM-41 script.

### Findings
| ID | Severity | Finding | Location | Blocker | Rework owner |
|---|---|---|---|---|---|
| CR-1 | Medium (condition) | Nothing was executed: no baseline, no post-change unit run, no build, no lint, no script compile. | Sections 05 T1, T6 | No (recorded condition C-1 to C-3) | implementation-agent or the next executing phase |
| CR-2 | Low | Reading shows the AC-2 test is likely sound: `vi.useFakeTimers({ shouldAdvanceTime: true })` together with `userEvent.setup({ advanceTimers: vi.advanceTimersByTime })` is the documented pairing, and `afterEach` restores real timers. The risk is that Vitest 4.x behavior could differ. Unverified until run. | `frontend/src/App.scrum-42.test.tsx` lines 33-44 | No | implementation-agent if the run fails |
| CR-3 | Low | Possible lint rule hits: the non-null assertion `form!` (line 62). `tsc` should accept `ReturnType<typeof userEvent.setup>`, `Node.DOCUMENT_POSITION_FOLLOWING`, and the underscore-prefixed unused `_label` parameter. Unverified. | `App.scrum-42.test.tsx` lines 14, 62, 76 | No | implementation-agent if lint fails |
| CR-4 | Low | Stale test title: "shows exact success for trimmed case-insensitive email and exact password" now uses `user@123` / `12345` with no trimming or case folding. It misdescribes the behavior (the real behavior is exact and case-sensitive). Cosmetic. | `frontend/src/App.test.tsx` line 64 | No | implementation-agent |
| CR-5 | Low | `App.test.tsx` and `App.scrum-36.test.tsx` success tests duplicate AC-1 in the new file. Harmless. The describe title in `App.scrum-36.test.tsx` still says SCRUM-37. This is pre-existing. | both files | No | none |
| CR-6 | Low | Skipped tests: 1 + 8 + 1 + 1 = 11 cases in `App.test.tsx` and 1 in `App.scrum-36.test.tsx`. All use `it.skip` with a comment stating the pre-existing, Email-UI cause (H-3). The "pre-existing" label is inferred by reading, with no baseline run. They must be reported as skipped, never as passed. | both files | No | none |
| CR-7 | Low | Browser script: not compiled. By reading, imports and use are consistent and headed Chrome only (`--start-maximized`, no `--headless`, no headless-new flag); no use of anything forbidden. A reviewer could not check that `selenium-support` (`WebDriverWait`) is on the classpath through `pom.xml`, which was not read; `selenium-java` normally includes it. The `Thread.sleep(5000)` is acceptable for AC-2. AC-5 checks immediately after click without a wait. React handles the discrete submit event synchronously, so this is likely fine, but it is unverified. | `LoginAutomationScrum42.java` lines 9-10, 83, 99-103 | No | automation-tester in Phase 08 |
| CR-8 | Info | The app URL defaults to `http://127.0.0.1:5173/`, so the Vite dev server must be running in Phase 08. | `LoginAutomationScrum42.java` line 15 | No | none |
| CR-9 | Info | AC-4 is a DOM-order and layout-geometry proxy only. The viewport "bottom" reading is not tested (A-OQ6). | tests and script | No | none |

### Blockers
None. Rework owner: none. The unrun state is carried as C-1 to C-3.

### Assumptions to restate downstream
A-OQ5 (replaced message is the old success text), A-OQ6 (bottom = below the Login button inside the card), A-OQ7 (next action = next Login submit), A-OQ8 (old pair retired). These were never separately confirmed by the human.

Review status: PASS WITH CONDITIONS (reviewer PASS; this is not human approval, and approval is recorded only by the orchestrator).

## 07 Functional Test Case Design

- Section revision: F1 (draft)
- Designer: functional-tester. Date: 2026-12-16.
- Gates checked: Section 06 CR1 is PASS WITH CONDITIONS, no blocker, human approval recorded in Approval Records. Inputs: Requirements R3, Architecture A1, Design Review D1, Plan P1, Implementation I1, Code Review CR1.
- Design only. Nothing was run, compiled or observed in this phase. Nothing here is evidence that any test passed.

### Execution environment (for Phase 08)
- App URL: `http://127.0.0.1:5173/` (Vite dev server must be running; start with `npm run dev --prefix frontend` or equivalent).
- Browser: headed Google Chrome only. No headless mode.
- Valid pair: username `user@123`, password `12345`. Success text (exact, no quotes): `Valid user - Please Proceed to Login. Greetings!!!`
- Old (retired) pair: `capstone_test_user` / `DemoOnly-7x!42`. Old text: `Valid user - Please Proceed to Login` (no Greetings suffix).
- Success message element: the `<p role="status">` rendered after the Login button inside the form card.

### Assumptions (unconfirmed by the human; restated per C-4)
- A-OQ5: the replaced message is the old success text `Valid user - Please Proceed to Login`.
- A-OQ6: "bottom" means below the Login button inside the form card, not fixed to the viewport. The viewport bottom is not tested.
- A-OQ7: "next action" means the next Login click. Field edits do not clear the message.
- A-OQ8: the old pair is retired; `user@123` / `12345` is the only valid pair.
- Also: test credentials are hard-coded client-side (R-7); note in the PR.
- Out of scope: invalid-credential messaging (no message is specified), persistence across reload or navigation, viewport-fixed placement.

### Carried Code Review conditions
- C-1: `npm run test:unit --prefix frontend` has not been run. No unit result exists.
- C-2: `npm run build --prefix frontend` and `npm run lint --prefix frontend` have not been run.
- C-3: `LoginAutomationScrum42.java` was written but never compiled or run. It must be compiled and run in headed Chrome in Phase 08.
- C-4: assumptions restated above.
- These cases do not close C-1 to C-3. Final Verification must not PASS without actual run results.

### Common preconditions (all cases)
- P-a: dev server is serving the app at the URL above.
- P-b: a fresh page load of the login page in headed Chrome; Username and Password fields are empty; no status message is shown.

### Test cases
Step convention: "Enter" means type into the field; "Click Login" means click the Login button once. Each case starts from P-a and P-b unless stated.

| ID | Criterion | Preconditions | Data | Steps | Expected result |
|---|---|---|---|---|---|
| TC-01 | AC-1 | P-a, P-b | user `user@123`, pass `12345` | 1. Enter username. 2. Enter password. 3. Click Login. | A status message is displayed with text exactly `Valid user - Please Proceed to Login. Greetings!!!`. |
| TC-02 | AC-1 | P-a, P-b | as TC-01 | Repeat TC-01 steps, then read the text of the status element. | Text equals the string character for character (capital V, L, P, G; hyphen with spaces; period after Login; three exclamation marks; no surrounding quotes; no extra text). Exactly one status element is present. |
| TC-03 | AC-2 | P-a, P-b | as TC-01 | 1. Perform TC-01. 2. Take no action for 5 seconds (the script uses 5 s; a longer wait is acceptable). 3. Check the message. | Message is still visible with the same exact text. It did not disappear on its own. |
| TC-04 | AC-2 (A-OQ7) | P-a, P-b | as TC-01, extra text `x` | 1. Perform TC-01. 2. Click into the Username field and append `x`, then remove it (field edits only; do not click Login). 3. Check the message. | Message is still visible with the exact text. Field edits do not clear it. |
| TC-05 | AC-3 (A-OQ5) | P-a, P-b | as TC-01 | 1. Perform TC-01. 2. Read all status text and the page text. 3. Check the page URL. | The only success message is the new text. No element has text exactly equal to `Valid user - Please Proceed to Login`. The URL is unchanged (no redirect). Note: a substring search for the old text matches the new text, so use a full-string comparison. |
| TC-06 | AC-4 (A-OQ6) | P-a, P-b | as TC-01 | 1. Perform TC-01. 2. Compare the vertical position of the message with the Login button. 3. Check the message is inside the form and card. | The message is below the Login button and inside the same form and card. Viewport-fixed placement is not checked. |
| TC-07 | AC-5 | P-a, P-b | user `wrong@123`, pass `12345` | Enter, Click Login. | The success text is not displayed. |
| TC-08 | AC-5 | P-a, P-b | user `user@123`, pass `wrong` | Enter, Click Login. | The success text is not displayed. |
| TC-09 | AC-5 | P-a, P-b | user `wrong@123`, pass `wrong` | Enter, Click Login. | The success text is not displayed. |
| TC-10 | AC-5 | P-a, P-b | both fields empty | Click Login without entering anything. | The success text is not displayed. |
| TC-11 | AC-5 (A-OQ8) | P-a, P-b | old pair `capstone_test_user` / `DemoOnly-7x!42` | Enter, Click Login. | Neither the new text nor the old text is displayed. |
| TC-12 | AC-5 | P-a, P-b | user `USER@123`, pass `12345` | Enter, Click Login. | The success text is not displayed (comparison is case-sensitive). |
| TC-13 | AC-5 | P-a, P-b | user ` user@123` (leading space), pass `12345` | Enter, Click Login. | The success text is not displayed (no trimming). |
| TC-14 | AC-5 | P-a, P-b | user `user@123 ` (trailing space), pass `12345` | Enter, Click Login. | The success text is not displayed. |
| TC-15 | AC-5 | P-a, P-b | user `user@123`, pass `12345 ` (trailing space) | Enter, Click Login. | The success text is not displayed. |
| TC-16 | AC-5 | P-a, P-b | user empty, pass `12345` | Enter password only, Click Login. | The success text is not displayed. |
| TC-17 | AC-5 | P-a, P-b | user `user@123`, pass empty | Enter username only, Click Login. | The success text is not displayed. |
| TC-18 | AC-2, AC-5 (A-OQ7) | P-a, P-b | valid pair, then user `user@123`, pass `bad` | 1. Perform TC-01 and confirm the message. 2. Change the password to `bad`. 3. Click Login. | After the second Login click the success text is no longer displayed. Message ended at the next Login click. |
| TC-19 | AC-1, AC-2 (A-OQ7) | P-a, P-b | valid pair twice | 1. Perform TC-01 and confirm the message. 2. Click Login again with the same values. | The success text is displayed after the second click, exactly once, with the exact text. |

### Criterion coverage
| Criterion | Cases |
|---|---|
| AC-1 | TC-01, TC-02, TC-19 |
| AC-2 | TC-03, TC-04, TC-18, TC-19 |
| AC-3 | TC-05 (also TC-11 for the old text absent) |
| AC-4 | TC-06 |
| AC-5 | TC-07 to TC-18 |

### Reference to existing artifacts (read from the workflow only; nothing run)
- `automation/src/main/java/LoginAutomationScrum42.java` (per I1 and CR1): headed Chrome, AC-1 exact text, AC-4 geometry below the Login button inside the form, AC-3 status text differs from old text, AC-2 5 s wait, AC-5 seven invalid pairs including the old pair. Likely maps to TC-01, 02, 03, 05, 06, 07 to 11. Not compiled, not run (C-3).
- Not covered by the script as described: TC-04 (field edit persistence), TC-18 (success then failure), TC-19 (success then success), and possibly some of TC-12 to TC-17. The automation-tester must confirm the mapping after reading the script and either extend the script or report these as not automated. Do not report an unrun case as passed.
- Unit file `frontend/src/App.scrum-42.test.tsx` covers similar cases at component level, not run (C-1).

### Readiness
All cases have an ID, criterion, preconditions, data, steps and expected result. Expected text is exact. The assumptions A-OQ5 to A-OQ8 are stated and do not block test execution, though a human change to any of them would require rework of TC-04, TC-05, TC-06, TC-11 or TC-18. AC-4 is verified under A-OQ6 only.

READY FOR AUTOMATION

## 08 Automation Testing

- Section revision: AT2 (draft; supersedes AT1). Tester: automation-tester. Date: 2026-12-16.
- Gate: Section 07 F1 is READY FOR AUTOMATION. Human authorizations: "Yes i authorize to start the automation tester to run in headed chrome. Record he evidence as a log file." and "yes i authorize npm install packages. Yes run with chrome headed mode to see actual execution of automation. you can skip unti test".
- Overall result (browser, headed Chrome): the final run (attempt 3) completed with exit code 0; all script assertions passed. Per-case results below. Attempt 2 failed because of a script defect (fixed, see below); attempt 1 failed on a runner misconfiguration. Unit tests, build and lint were not run.
- History: AT1 was NOT RUN (BLOCKED) because `frontend/node_modules` was missing (log `SCRUM-42/evidence/scrum42_automation_run_blocked.log`, kept). The blocker is resolved by the authorized install below.

### Prerequisite steps (AT2)
- `npm install --prefix frontend` (cwd repo root): exit 0, "added 119 packages, audited 120 packages, 0 vulnerabilities" (one deprecation warning for whatwg-encoding). `frontend/package-lock.json` unchanged (MD5 73e9803272d6fb7c3e03c204f369c2bc before and after); package.json not touched.
- Dev server: `npm run dev --prefix frontend -- --host 127.0.0.1 --port 5173` (background, Vite v8.3.8). Verified `http://127.0.0.1:5173/` returned HTTP 200 before the run. Stopped afterwards (PID 7444 listener, which I started); afterwards the URL returned 000.
- Unit tests, `npm run build`, `npm run lint`: not run (not authorized; human said skip unit tests).

### Execution (AT2)
- Attempt 1: `mvn -q exec:java -Dexec.mainClass=LoginAutomationScrum42 -Dscrum42.app.url=http://127.0.0.1:5173/` (cwd `automation/`). FAILED, no browser launched: the `<mainClass>LoginAutomation</mainClass>` in `pom.xml` takes precedence over the `-D` property (the AT1 note that the property overrides the pom was wrong). pom not changed (not authorized).
- Attempt 2: `java -cp "target/classes;<dependency jars from mvn dependency:build-classpath>" -Dscrum42.app.url=http://127.0.0.1:5173/ LoginAutomationScrum42` (cwd `automation/`). Chrome launched; AC-1, AC-4, AC-3, AC-2, TC-04 passed, then a TimeoutException at the TC-19 wait (exit 1). Root cause (diagnosed with a throwaway debug program in the scratchpad, not in the repo): the script's `login()` used `WebElement.clear()`, which does not reset the React controlled-input state, so the second login typed onto the old value (password became `1234512345`). This is a script defect, not an application defect. No application code was changed.
- Script fix (only change in AT2): in `LoginAutomationScrum42.login()` replaced `clear()` with Ctrl+A then Backspace on both fields. Recompiled (`mvn -q -DskipTests compile`, exit 0).
- Attempt 3 (final): same `java -cp` command as attempt 2, cwd `automation/` (absolute: `...\Capstone_Claude\automation`). Exit code 0, 2026-12-16 13:51:34 to 13:51:45 IST.
- Headed evidence: `ChromeOptions` uses only `--start-maximized`, no headless option; the run printed `launch option: --start-maximized; no headless option`. The browser window was launched by the script on the desktop; no screenshots (the script does not capture them).
- Versions: Google Chrome 159.0.8154.58; ChromeDriver 159.0.8154.107 (from the session capabilities); Selenium 4.52.0 (warning: no exact CDP 159 match, closest 156; harmless here); Java openjdk 27 (release 17 target); Maven 3.10.0; Vite 8.3.8.
- Log file: `SCRUM-42/evidence/scrum42_automation_run.log` (all three attempts, appended, with commands and exit codes). Console output of attempt 3: `AC-1 PASS`, `AC-4 PASS`, `AC-3 PASS`, `AC-2 PASS`, `TC-04 PASS`, `TC-19 PASS`, `TC-18 PASS`, `AC-5 PASS`, then BROWSER line, EXIT=0.

### Script creation/changes (separate from execution)
- Script: `automation/src/main/java/LoginAutomationScrum42.java`, class `LoginAutomationScrum42` (headed Chrome, `--start-maximized`, no headless).
- Compile: `mvn -q -DskipTests compile`, cwd `automation/`, exit 0, no errors (AT1 and again after the AT2 fix). Compile is not test evidence.
- Runner note: `pom.xml` exec plugin `mainClass` is the stale `LoginAutomation`; no change made. `-Dexec.mainClass` does NOT override it, so the AT1 command is invalid. Working run command: the `java -cp` command in Execution (AT2).
- Changes made to the script (to cover unmapped cases): added (a) TC-04 field edit (type `x`, backspace) then assert message persists; (b) TC-19 second valid login, wait for exactly one exact message; (c) TC-18 valid then wrong password `bad`, assert message cleared; (d) four extra AC-5 pairs: trailing-space username, trailing-space password, empty user + valid password, valid user + empty password. Existing logic untouched. Edits are now compiled and run.
- AT2 fix: `login()` helper uses Ctrl+A + Backspace instead of `clear()` (see Execution). This also means the AC-5 pairs in attempt 3 were entered cleanly.
- Environment: see Execution (Chrome 159.0.8154.58, ChromeDriver 159.0.8154.107).

### Case mapping and results
| Case | Covered by script | Result |
|---|---|---|
| TC-01, TC-02 | AC-1 check (exact text, one status element) | PASS (attempt 3) |
| TC-03 | AC-2 5 s wait | PASS (attempt 3) |
| TC-04 | added TC-04 step | PASS (attempt 3) |
| TC-05 | AC-3 check (status text differs from old text); URL-unchanged and full-page-text checks are NOT in the script | PARTIAL: the old-text full-string check PASSED; URL-unchanged (no redirect) and whole-page-text checks NOT AUTOMATED, so TC-05 is not fully verified |
| TC-06 | AC-4 geometry check | PASS (attempt 3) |
| TC-07 to TC-09 | invalid pairs 1 to 3 | PASS (attempt 3; asserted inside one AC-5 loop that printed a single aggregate line, so no per-pair log line) |
| TC-10 | empty pair | PASS (attempt 3; asserted inside one AC-5 loop that printed a single aggregate line, so no per-pair log line) |
| TC-11 | old pair (asserts no status element at all) | PASS (attempt 3; asserted inside one AC-5 loop that printed a single aggregate line, so no per-pair log line) |
| TC-12, TC-13 | uppercase, leading-space pairs | PASS (attempt 3; asserted inside one AC-5 loop that printed a single aggregate line, so no per-pair log line) |
| TC-14, TC-15 | added pairs | PASS (attempt 3; asserted inside one AC-5 loop that printed a single aggregate line, so no per-pair log line) |
| TC-16, TC-17 | added pairs | PASS (attempt 3; asserted inside one AC-5 loop that printed a single aggregate line, so no per-pair log line) |
| TC-18 | added step | PASS (attempt 3; own step, own log line) |
| TC-19 | added step | PASS (attempt 3; own step, own log line) |

Notes: results are from attempt 3 only (attempts 1 and 2 are not counted as case results; in attempt 2 cases up to TC-04 had passed but the run did not complete). TC-12 and TC-13 are covered by the pairs `USER@123` and ` user@123`; TC-11 asserts no status element at all. The Section 07 AC-5 assertions are as designed; no application defect was observed.

### Carried conditions
- C-1 (unit tests) and C-2 (build, lint) remain OPEN: not authorized and not run here. C-3: compiled and run in headed Chrome (attempt 3, exit 0), so C-3 is satisfied as to execution; closing it is for the orchestrator and Final Verification. C-4 assumptions A-OQ5 to A-OQ8 are unchanged and unconfirmed.

## 09 Final Verification

- Section revision: FV1. Reviewer: final-reviewer. Date: 2026-12-16.
- Method: read the whole workflow, the raw log `SCRUM-42/evidence/scrum42_automation_run.log`, and the changed files `frontend/src/App.tsx`, `App.test.tsx`, `App.scrum-36.test.tsx`, `App.scrum-42.test.tsx`, `automation/src/main/java/LoginAutomationScrum42.java`. Nothing was run by this reviewer.
- **Verdict: BLOCKED** (not PASS). Reason: no unit-test, build or lint result exists, and Code Review CR1 stated that Final Verification must not PASS without an actual `npm run test:unit --prefix frontend` result. Running them needs human authorization (the human said "skip unit test"), so this is a human decision gate, not a code defect. No code defect was found by reading.

### Traceability: criterion -> case -> executed test -> evidence
Code check (read by this reviewer): `App.tsx` lines 4-6 define `user@123`, `12345` and the exact message; lines 16-23 reset `result` then use strict `===`; line 54 renders `<p role="status">` after the Login button inside the form; no timer, redirect or storage.

| Criterion (REQ) | Cases | Executed test (headed Chrome, attempt 3, exit 0) | Evidence in log | Unit level |
|---|---|---|---|---|
| AC-1 (REQ-1, REQ-2) | TC-01, TC-02 | `AC-1 PASS` (exact text, one status element) | log line 42 | `App.scrum-42.test.tsx` AC-1 and updated success tests: NOT RUN |
| AC-2 (REQ-3) | TC-03, TC-04, TC-18, TC-19 | `AC-2 PASS` (5 s), `TC-04 PASS`, `TC-19 PASS`, `TC-18 PASS` | lines 45-48 | AC-2 fake-timer test: NOT RUN |
| AC-3 (REQ-4) | TC-05 (and TC-11) | `AC-3 PASS` compares status text only to the old text. URL-unchanged and whole-page-text checks are not in the script | line 44 | exact-match test: NOT RUN |
| AC-4 (REQ-5) | TC-06 | `AC-4 PASS` (below Login button, inside form; geometry) | line 43 | DOM-order test: NOT RUN |
| AC-5 (REQ-6) | TC-07 to TC-17 | `AC-5 PASS`: one aggregate line for 11 pairs (script lines 115-132 cover TC-07 to TC-17 data) | line 49 | `it.each` of 9: NOT RUN |

REQ-1 to REQ-6 trace to AC-1 to AC-5 consistently in Sections 01 to 07. All 19 cases TC-01..TC-19 have a design row; script code covers all except the TC-05 URL and page-text parts.

### Per-case result as recorded (browser only)
- TC-01, 02, 03, 04, 06, 18, 19: PASS, each with its own log line (TC-01/02 share the AC-1 line; TC-03 the AC-2 line; TC-06 the AC-4 line).
- TC-07 to TC-17: PASS only through one aggregate `AC-5 PASS` line. There is no per-pair log line. Script assertions are real (`check(statuses.isEmpty())` per pair), so the aggregate is credible, but evidence granularity is low.
- TC-05: PARTIAL. 18 of 19 cases PASS; TC-05 is not fully verified (no redirect check, no whole-page check). No screenshots exist (script has none); the headed claim rests on the logged launch option `--start-maximized; no headless option` and the script source (no headless argument).
- Log is genuine raw output: three attempts, two failures kept as history (attempt 2 failed from a script defect, fixed and rerun). Attempt 1 log header says `exec:java`, consistent with Section 08. Environment recorded (Chrome 159.0.8154.58, ChromeDriver 159.0.8154.107, Selenium 4.52.0).

### Verification of the known facts
- (a) Confirmed. Unit tests, build, lint: never run. C-1 and C-2 remain OPEN. Tests exist (read), but no result. Skipped tests: 11 in `App.test.tsx` (it.skip plus 8 `it.skip.each`) and 1 in `App.scrum-36.test.tsx`, labeled pre-existing by static reading only (no baseline). The AC-2 fake-timer test and the `form!` non-null assertion are unverified.
- (b) Confirmed. 18 of 19 PASS, TC-05 PARTIAL. Human decision on extend-or-accept still outstanding.
- (c) Confirmed. A-OQ5 to A-OQ8 were never explicitly confirmed; Approval Records say approvals were given with them as stated assumptions. This is acceptable if the human consciously accepts it, but it must be restated in the PR (C-4). AC-3, AC-4, AC-2 and AC-5 pass only under these assumptions; AC-4 is geometry only (not viewport bottom).
- (d) Confirmed. Section 01 header still says "draft, awaiting human approval"; Sections 02 to 06 and 07/08 headers also say draft; Workflow Status row 07 still says "draft F1... Human to review F1 and explicitly authorize Phase 08" and row 08 says "draft AT2". Row 07 is stale. Note: there is no recorded human approval of F1 (Section 07) or AT2 (Section 08) in Approval Records, only the human's authorization message to run automation. This is a consistency gap for the orchestrator to resolve; it does not change correctness.
- (e) Confirmed by reading: `LoginAutomationScrum41.java` is untouched and will fail against the new app (decision H-2 accepted). Must be stated in the PR.

### Approvals check
Requirements R3, Architecture A1, Design Review D1, Plan P1, Implementation Authorization, Code Review CR1: recorded with approver, revision and quoted message. Plan approval and implementation authorization are separate. Code Review approval recorded with conditions C-1 to C-4 carried. Automation authorization is quoted in Section 08 but has no Approval Records row. No approval is inferred by this reviewer.

### Other findings
- F-1 (Low): `App.test.tsx` line 64 title is stale ("trimmed case-insensitive email"); describes wrong behavior. Cosmetic.
- F-2 (Low): `pom.xml` `mainClass` is the stale `LoginAutomation`; the run used a `java -cp` command. Document the exact run command for reproducibility; not changed.
- F-3 (Info): `package-lock.json` unchanged by `npm install` (MD5 recorded). No commit, push or PR is recorded.
- F-4 (Info): `describe` title in `App.scrum-36.test.tsx` still says SCRUM-37 (pre-existing).

### What is required to reach PASS
1. Human decides on unit/build/lint and authorizes them (or explicitly overrides CR1, which only the human can do, and then the verdict could be PASS WITH A DOCUMENTED GAP at the human's risk; this reviewer will not PASS on its own). Then run and record command, date and output for `npm run test:unit --prefix frontend` (C-1) and `npm run build --prefix frontend` plus `npm run lint --prefix frontend` (C-2). Any failure in `App.scrum-42.test.tsx` or the updated success tests is a SCRUM-42 defect for implementation-agent.
2. Human decides on TC-05: either extend the script (assert `driver.getCurrentUrl()` unchanged and that no element or page text equals the old text as a standalone message) and rerun headed, or accept TC-05 as partial in a recorded decision.
3. Orchestrator reconciles Workflow Status wording (row 07 stale, draft labels) and Section headers, and records or clarifies approval of F1/AT2 and the automation authorization.
4. Human confirms or knowingly accepts A-OQ5 to A-OQ8, and the PR draft restates them, notes hard-coded client-side credentials, and states that the SCRUM-41 script fails by design.
5. Re-run Final Verification after these (FV2).

Final verdict: BLOCKED

## 10 PR Description Draft

- Section revision: PR1 (draft for human review). Author: github-pr-agent. Date: 2026-12-16.
- Gate: Section 09 reviewer verdict FV1 is BLOCKED and was not changed. The human overrode it (Approval Records, "Final Verification override"). This draft states the override and the accepted gaps openly.
- Git state: the working directory is not a git repository (no `.git`), so no branch, status, log or diff could be read. No commit, push, branch creation or PR was done by this agent. Changed-file lists below come from the workflow document (Sections 05, 06, 08), not from a diff.
- Branches (human-specified, nothing created): repo https://github.com/prakashp-tech/CapstoneProject_TCDocSync_Claude, base `main`, head `feature/claudecodetest`. No evidence identifies a tested git revision; testing was done on the local working tree, so no claim is made that any commit or HEAD was tested.

### Proposed title
SCRUM-42: Show "Valid user - Please Proceed to Login. Greetings!!!" for the new valid credentials

### Linked Jira
SCRUM-42 (New Login Validation Check1): https://prakashqae90.atlassian.net/browse/SCRUM-42

### Summary
The login page now accepts only `user@123` / `12345` as valid. On a successful login it shows `Valid user - Please Proceed to Login. Greetings!!!` in the existing `<p role="status">` element, below the Login button inside the form card. The old message `Valid user - Please Proceed to Login` is replaced, and the old credential pair `capstone_test_user` / `DemoOnly-7x!42` is retired. Other credentials show no message. No redirect, timer, storage or new dependency was added.

Final Verification note: the final-reviewer verdict was BLOCKED. The human explicitly overrode it and marked the phase as passed. Unit tests, build and lint were never run (see Testing not performed).

### Changes
- `frontend/src/App.tsx`: constants `VALID_USERNAME = 'user@123'`, `VALID_PASSWORD = '12345'`, `SUCCESS_MESSAGE`; strict `===` comparison (case-sensitive, no trimming); `setResult(null)` first; status element and position unchanged.
- `frontend/src/App.test.tsx`: success test updated to the new pair and text; 4 pre-existing Email-based tests (11 cases including the 8-case `it.skip.each`) set to skip with a comment. Test title on line 64 is stale ("trimmed case-insensitive email"; cosmetic).
- `frontend/src/App.scrum-36.test.tsx`: success test updated; 1 Email-based test set to skip.
- `frontend/src/App.scrum-42.test.tsx` (new): unit tests for AC-1 to AC-5 (not run).
- `automation/src/main/java/LoginAutomationScrum42.java` (new): headed Chrome Selenium script (`--start-maximized`, no headless). During testing, `login()` was changed to use Ctrl+A + Backspace instead of `clear()`, because `clear()` does not reset React controlled state (script defect, not an app defect).
- `SCRUM-42/` workflow document and `SCRUM-42/evidence/` logs.
- Untouched: `LoginAutomationScrum41.java`, `App.css`, `main.tsx`, `index.css`, `package.json`, `package-lock.json` (MD5 unchanged after `npm install`), `pom.xml`. "Untouched" is from the workflow record; there is no git diff to prove it.

### Acceptance criteria mapping
Jira criterion: given a user on the login page, when they enter valid credentials and click Login, then the page displays "Valid user - Please Proceed to Login. Greetings!!!".

| Criterion | Code | Browser evidence (headed Chrome, attempt 3) | Unit test |
|---|---|---|---|
| AC-1 exact message on valid login | `App.tsx` | AC-1 PASS (TC-01, TC-02) | written, NOT RUN |
| AC-2 message persists until next action | no timer, cleared only at submit | AC-2 PASS (5 s), TC-04, TC-18, TC-19 PASS | written, NOT RUN |
| AC-3 old message replaced | old string no longer produced, no redirect | AC-3 PASS for status text only; TC-05 PARTIAL | written, NOT RUN |
| AC-4 message at the bottom | after Login button inside the card | AC-4 PASS (geometry below button, inside form) | DOM order test, NOT RUN |
| AC-5 only the one pair is valid | strict equality | AC-5 PASS (one aggregate line, 11 pairs incl. old pair; TC-07 to TC-17) | `it.each` of 9, NOT RUN |

AC-2 to AC-5 hold only under the unconfirmed assumptions below.

### Testing performed
- Headed Google Chrome run of `LoginAutomationScrum42` against the Vite dev server (`http://127.0.0.1:5173/`): attempt 3, exit code 0, 2026-12-16 13:51:34 to 13:51:45 IST. 18 of 19 designed cases PASS; TC-05 PARTIAL.
- Environment: Chrome 159.0.8154.58, ChromeDriver 159.0.8154.107, Selenium 4.52.0, Java openjdk 27 (release 17 target), Maven 3.10.0, Vite 8.3.8. The Selenium CDP version warning (closest 156) was harmless.
- Run command (the pom `mainClass` is stale, so `mvn exec:java` was not used): from `automation/`, `java -cp "target/classes;<dependency jars from mvn dependency:build-classpath>" -Dscrum42.app.url=http://127.0.0.1:5173/ LoginAutomationScrum42`.
- Compile: `mvn -q -DskipTests compile`, exit 0.
- `npm install --prefix frontend` (human-authorized): exit 0, 119 packages added.
- Evidence log: `SCRUM-42/evidence/scrum42_automation_run.log` (all 3 attempts; attempts 1 and 2 failed from runner and script problems and are kept as history). The earlier blocked log `SCRUM-42/evidence/scrum42_automation_run_blocked.log` is kept. No screenshots exist; the headed claim rests on the logged launch option and the script source.
- Evidence granularity: TC-07 to TC-17 are asserted in one loop with a single aggregate log line, with no per-pair line.

### Testing NOT performed (accepted gaps)
- Unit tests (`npm run test:unit --prefix frontend`): never run, before or after the change. No baseline and no result. The human said to skip them.
- `npm run build` (`tsc -b && vite build`) and `npm run lint` (`oxlint`): never run. Type and lint problems in `App.scrum-42.test.tsx` (for example the `form!` non-null assertion) and the AC-2 fake-timer test under Vitest 4.x are unverified.
- TC-05 is only partial: the script checks only that status text differs from the old text. The URL-unchanged (no redirect) and whole-page-text checks are not automated.
- 12 skipped tests (11 in `App.test.tsx`, 1 in `App.scrum-36.test.tsx`) are labeled pre-existing from reading only. No baseline run confirms it. They are skipped, not passing.
- Viewport-fixed "bottom" placement is not tested.

### Assumptions (never confirmed by the human)
- A-OQ5: the replaced message is the old success text `Valid user - Please Proceed to Login`.
- A-OQ6: "bottom" means after the Login button inside the form card, not fixed to the viewport.
- A-OQ7: "next action" means the next Login click; field edits do not clear the message.
- A-OQ8: the old pair is retired and `user@123` / `12345` is the only valid pair.

### Risks and limitations
- Retired credentials: `capstone_test_user` / `DemoOnly-7x!42` no longer works. Anything else depending on it will break.
- `LoginAutomationScrum41.java` still holds the old pair and text and fails by design against the new app (decision H-2). It is kept as history and was not run.
- Credentials are hard-coded in client code and shipped in the bundle (test credentials, no backend). Unchanged in nature from before and not secure.
- `pom.xml` `mainClass` is stale (`LoginAutomation`) and `-Dexec.mainClass` does not override it; use the `java -cp` command above. The pom was not changed.
- No invalid-credential message is shown (out of scope per the human).
- Workflow document housekeeping: several section headers still say "draft", and there is no Approval Records row for F1, AT2 or the automation authorization (FV1 finding). F1 (Section 07) approval and the TC-05 extend-or-accept decision were never recorded as separate decisions.
- Minor cosmetic items: stale test title (`App.test.tsx` line 64); describe title in `App.scrum-36.test.tsx` says SCRUM-37 (pre-existing).

### Reviewer checklist
- [ ] Confirm the human override of FV1 (BLOCKED) is acceptable for merge, and that the gaps above are accepted.
- [ ] Run `npm run test:unit --prefix frontend`, `npm run build --prefix frontend` and `npm run lint --prefix frontend` and record the results (CR1 C-1, C-2). Treat any failure in `App.scrum-42.test.tsx` or the updated success tests as a SCRUM-42 defect.
- [ ] Confirm or correct A-OQ5 to A-OQ8, especially A-OQ6 (bottom) and A-OQ8 (old pair retired).
- [ ] Verify `App.tsx` strict comparison, exact message text and `role="status"` position.
- [ ] Check that the 12 skipped tests are truly pre-existing failures, and decide whether to fix them in a follow-up.
- [ ] Decide on TC-05: extend the script (URL and page text) or accept it as partial.
- [ ] Decide what to do with `LoginAutomationScrum41.java` (remove, update or keep as history) and the stale pom `mainClass`.
- [ ] Review the evidence log and confirm the headed run against `SCRUM-42/evidence/scrum42_automation_run.log`.

### Changelog entry
- SCRUM-42: Login now accepts only `user@123` / `12345` and shows "Valid user - Please Proceed to Login. Greetings!!!" on success (replaces the previous message and retires the old credential pair).

🤖 Generated with [Claude Code](https://claude.com/claude-code)
