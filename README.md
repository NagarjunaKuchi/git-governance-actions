# git-governance-actions

Pull request governance that runs entirely in GitHub Actions, with no server or database.

| Step | What happens |
|---|---|
| CI | build, unit tests, lint, dependency scan, secret scan |
| Gate 1 (`gate-1`) | Fixed rules in `scripts/governance/gate.py`, using `governance/policy.json` |
| AI review | A model on the runner comments. It never changes a result |
| Gate 2 | A human approval, enforced by the branch ruleset |
| After merge | CI and the secret scan run again on `main` |

## Ruleset for `main` (Settings, Rules, Rulesets)

- Require a pull request: 1 approval; dismiss stale approvals; require approval of the most recent push;
  require conversation resolution; allowed merge methods: **squash only**
- Require status checks: `gate-1`, `build`, `unit-tests`, `lint`, `dependency-scan`, `secret-scan`
- Block force pushes and deletions

Add your reviewer as a collaborator with write access, and list them in `governance/policy.json`.

## Limits

- A pull request can edit the workflow file that judges it. Reviewers must check every change under `.github/`.
- A pull request from a fork gets a read-only token, so the report appears only in the job summary.
- The model review is slow on a CPU runner and reads only the first part of a large change.
