# environments

Use this directory for environment-specific Terraform entrypoints such as `dev`, `staging`, and `prod`.

Recommended pattern:

- `environments/dev`
- `environments/staging`
- `environments/prod`

Each environment can compose reusable modules from `../modules`.
