# git-governance-actions

A small Java project used to trial pull request governance that runs entirely in GitHub Actions.
The workflows, rules and scripts live in the shared repository
[NagarjunaKuchi/.github](https://github.com/NagarjunaKuchi/.github). This repository only calls them.

| File here | Purpose |
|---|---|
| `.github/workflows/governance.yml` | Calls the shared checks |
| `.github/workflows/early-review.yml` | Dismisses an approval given before Gate 1 passed |
| `.github/CODEOWNERS` | A change to these files needs a second person's approval |

The old `scripts/` and `governance/` folders are no longer used and will be removed separately.

## Ruleset for `main` (Settings, Rules, Rulesets)
- Require a pull request: 1 approval, squash only, dismiss stale approvals, approval of the latest push,
  resolved conversations, **code owner review**
- Require status checks: `governance / gate-1`, `governance / build`, `governance / unit-tests`,
  `governance / lint`, `governance / dependency-scan`, `governance / secret-scan`

Add your reviewer as a collaborator with write access.

Comment `/recheck` on a pull request to run its checks again.
