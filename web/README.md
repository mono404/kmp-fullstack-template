# web

Public-facing web surface for App Template.

This module is for marketing, acquisition, app landing pages, Google exposure, and answer-engine-friendly content. It should stay focused on product storytelling and search visibility rather than admin workflows.

## Responsibilities

- Marketing pages and campaign landing pages
- SEO and AEO-friendly content architecture
- App store handoff pages and web-to-app funnels
- Public product explanation and trust signals
- Vercel-based deployment for previews and production releases

## Tech Stack

| Area | Choice |
| --- | --- |
| Framework | Next.js App Router |
| UI | React + Tailwind CSS |
| Hosting | Vercel |
| Runtime | Node.js `20.9+` |
| Search strategy | Structured metadata + semantic content layout |

## Local Commands

```bash
npm install
npm run dev
npm run lint
npm run build
```

## Vercel Deployment

- Deploy this module as its own Vercel project with the Root Directory set to `web`.
- `vercel.json` lives inside this module so framework and basic build commands stay local to the app.
- Keep this project separate from `admin` so preview URLs, domains, and deployment permissions can evolve independently.

## Notes

- This module is labeled separately from admin and mobile frontend work in GitHub Actions.
- The scaffold is tuned for product narrative, app handoff, and SEO/AEO evolution.
