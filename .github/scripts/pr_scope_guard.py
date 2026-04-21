from __future__ import annotations

import argparse
import re
import sys
from pathlib import Path

PREFIX_PATTERN = re.compile(r"^\[(FE|BE|ADMIN|WEB|SHARED|INFRA|DOCS|CHORE)\]")
PRIMARY_SCOPES = {"FE", "BE", "ADMIN", "WEB"}


def classify(path: str) -> set[str]:
    scopes: set[str] = set()

    if path.startswith(("app-kmp/", "androidApp/", "iosApp/")):
        scopes.add("FE")
    if path.startswith("backend/"):
        scopes.add("BE")
    if path.startswith("admin/"):
        scopes.add("ADMIN")
    if path.startswith("web/"):
        scopes.add("WEB")
    if path.startswith("shared/"):
        scopes.add("SHARED")
    if path.startswith("terraform/") or path.startswith(".github/"):
        scopes.add("INFRA")
    if path in {"README.md", "HELP.md"} or path.endswith("/README.md"):
        scopes.add("DOCS")
    if path.startswith("gradle/") or path in {
        "build.gradle.kts",
        "settings.gradle.kts",
        "gradle.properties",
        ".gitignore",
    }:
        scopes.add("CHORE")

    return scopes


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--title", required=True)
    parser.add_argument("--files", required=True)
    args = parser.parse_args()

    changed_files = [
        line.strip()
        for line in Path(args.files).read_text().splitlines()
        if line.strip()
    ]

    changed_scopes: set[str] = set()
    for path in changed_files:
        changed_scopes.update(classify(path))

    if not changed_scopes:
        changed_scopes.add("CHORE")

    primary = changed_scopes & PRIMARY_SCOPES
    if len(primary) > 1:
        print(
            "PR scope guard failed: multiple product scopes were changed in one PR:",
            ", ".join(sorted(primary)),
        )
        print("Split FE, BE, ADMIN, and WEB work into separate pull requests.")
        return 1

    match = PREFIX_PATTERN.match(args.title.strip())
    if not match:
        print(
            "PR scope guard failed: title must start with "
            "[FE], [BE], [ADMIN], [WEB], [SHARED], [INFRA], [DOCS], or [CHORE]."
        )
        return 1

    title_prefix = match.group(1)
    allowed_prefixes = set(primary)

    if "SHARED" in changed_scopes:
        allowed_prefixes.add("SHARED")
    if "INFRA" in changed_scopes and not primary and "SHARED" not in changed_scopes:
        allowed_prefixes.add("INFRA")
    if "DOCS" in changed_scopes and not primary and "SHARED" not in changed_scopes and "INFRA" not in changed_scopes:
        allowed_prefixes.add("DOCS")
    if "CHORE" in changed_scopes and not primary and changed_scopes <= {"CHORE", "DOCS", "INFRA"}:
        allowed_prefixes.add("CHORE")

    if not allowed_prefixes:
        allowed_prefixes = changed_scopes

    if title_prefix not in allowed_prefixes:
        print(
            f"PR scope guard failed: title prefix [{title_prefix}] does not match changed scopes."
        )
        print("Detected scopes:", ", ".join(sorted(changed_scopes)))
        print("Allowed title prefixes:", ", ".join(f"[{scope}]" for scope in sorted(allowed_prefixes)))
        return 1

    print("PR scope guard passed.")
    print("Changed scopes:", ", ".join(sorted(changed_scopes)))
    print("Title prefix:", f"[{title_prefix}]")
    return 0


if __name__ == "__main__":
    sys.exit(main())
