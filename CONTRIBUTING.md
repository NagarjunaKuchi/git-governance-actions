# Contributing

## Branching model
`main` is protected. Every change goes through a short-lived branch and a pull request, merged by squash.
Branch names are `type/GH-<issue>-short-description`, cut from `main`. Types and time limits are in
[docs/BRANCHING.md](docs/BRANCHING.md).

## Steps
1. Open or pick an issue.
2. Create the branch from the latest `main`.
3. Write commit messages and the pull request title as `type(GH-<issue>): summary`. No `wip` or bare `fix` messages.
4. Fill in every section of the pull request template and link the issue with `Closes #<issue>`.
5. Wait for the automatic checks to pass, then for review.
6. Answer every review comment and resolve the conversation.

## Size
One concern per pull request, at most 10 files and 400 changed lines.

Split larger work into several pull requests, each of which builds and passes on its own. All but the last link the
issue with `Refs #<issue>`; the last one uses `Closes #<issue>`.

## Review
Someone other than the author approves, within one working day. A reminder is posted after that.

## AI assistance
Say in the pull request whether AI was used. The author must be able to explain every line.
