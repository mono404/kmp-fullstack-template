# admin

Internal operations dashboard for App Template.

This module is the web console for operators, support flows, and product metrics. It is intentionally separate from the mobile KMP stack so internal tooling can evolve without affecting the shipping app.

## Responsibilities

- Admin-only dashboards and metric views
- Operational tools for moderation and support
- Backoffice workflows that talk to `:backend`
- Internal UI primitives built on shadcn/ui patterns
- Vercel-based deployment for previews and production releases

## Tech Stack

| Area | Choice |
| --- | --- |
| Framework | Next.js App Router |
| UI | React + Tailwind CSS |
| Component system | shadcn/ui-style local components |
| Hosting | Vercel |
| Runtime | Node.js `20.9+` |
| Styling | CSS variables + utility-first layout |

## Local Commands

```bash
npm install
npm run dev
npm run lint
npm run build
```

## Vercel Deployment

- Deploy this module as its own Vercel project with the Root Directory set to `admin`.
- `vercel.json` lives inside this module so framework and basic build commands stay local to the app.
- In a monorepo setup, import the same repository again for `web` rather than combining both surfaces into one Vercel project.

## Notes

- This module is labeled separately from mobile frontend work in GitHub Actions.
- The current scaffold is intentionally thin and ready for auth, analytics, and real admin actions to be layered in.
