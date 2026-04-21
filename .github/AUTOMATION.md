# GitHub Automation

This directory holds repository automation for App Template.

## Current automation

- PR auto-labeling based on changed paths
- PR title prefix and scope guard
- Terraform formatting checks
- Documentation for the `main` branch protection rule

## Important note about `main`

Blocking direct merges to `main` **requires a GitHub branch protection rule**. That enforcement cannot be fully guaranteed from repository files alone, so this repo documents the expected rule set instead of shipping a workflow that would make every normal merge push fail after the fact.

Recommended branch protection for `main`:

- Require a pull request before merging
- Require status checks to pass before merging
- Require conversation resolution before merging
- Optionally require at least 1 approval

GitHub documents this in [Managing a branch protection rule](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches/managing-a-branch-protection-rule).
