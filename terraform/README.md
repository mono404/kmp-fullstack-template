# terraform

Infrastructure baseline for App Template.

This directory is where infrastructure decisions become code and documentation. It is intentionally starting small: provider/version constraints, environment notes, and CI hooks live here first so deployment work can grow with a clear paper trail.

## Responsibilities

- Infrastructure-as-code documentation
- Terraform provider and version baseline
- Environment layout for future staging and production stacks
- CI/CD hooks that validate Terraform formatting in GitHub Actions

## Structure

```text
terraform/
├── environments/
├── modules/
├── providers.tf
├── variables.tf
└── versions.tf
```

## Commands

```bash
terraform -chdir=terraform fmt -check -recursive
terraform -chdir=terraform init
```

## Notes

- The current scaffold is documentation-first and ready to expand into real modules.
- GitHub Actions runs a format check so infra changes stay reviewable from the start.
