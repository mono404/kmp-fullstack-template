provider "aws" {
  region = var.aws_region

  default_tags {
    tags = {
      project    = "kmp-fullstack-template"
      managed_by = "terraform"
      repository = "mono404/kmp-fullstack-template"
    }
  }
}
