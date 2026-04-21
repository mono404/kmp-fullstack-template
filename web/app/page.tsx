const pillars = [
  {
    title: "Mobile-first product core",
    body: "Compose Multiplatform UI and shared contracts keep Android and iOS aligned without repeating logic.",
  },
  {
    title: "Search and answer readiness",
    body: "Semantic content and structured messaging make the product easier to discover across web, Google, and AEO surfaces.",
  },
  {
    title: "Operational clarity",
    body: "Admin tooling, backend APIs, and infrastructure are versioned in the same monorepo so delivery stays traceable.",
  },
];

export default function Page() {
  return (
    <main className="min-h-screen px-6 py-10 sm:px-10">
      <section className="mx-auto flex max-w-6xl flex-col gap-12">
        <div className="space-y-6 rounded-[2rem] border border-amber-200/80 bg-white/90 px-6 py-8 shadow-[0_18px_60px_-24px_rgba(180,83,9,0.35)] sm:px-10 sm:py-12">
          <div className="flex flex-wrap items-center gap-3 text-xs font-medium uppercase tracking-[0.24em] text-amber-700">
            <span>App Template</span>
            <span className="h-1 w-1 rounded-full bg-amber-500" />
            <span>Mobile app + web surface</span>
          </div>
          <div className="max-w-4xl space-y-4">
            <h1 className="text-4xl font-semibold tracking-tight text-stone-950 sm:text-6xl">
              Build once, explain clearly, and meet users wherever they arrive.
            </h1>
            <p className="max-w-3xl text-base leading-8 text-stone-600 sm:text-lg">
              App Template combines a shared Kotlin product core, a Spring backend,
              and focused web surfaces for growth, trust, and discovery.
            </p>
          </div>
          <div className="flex flex-wrap gap-3 text-sm">
            <a
              className="rounded-full bg-stone-950 px-5 py-3 font-semibold text-white transition hover:bg-stone-800"
              href="#product"
            >
              Explore the product
            </a>
            <a
              className="rounded-full border border-stone-300 px-5 py-3 font-semibold text-stone-800 transition hover:bg-stone-50"
              href="#architecture"
            >
              See the stack
            </a>
          </div>
        </div>

        <section
          id="product"
          className="grid gap-4 md:grid-cols-3"
          aria-label="Product pillars"
        >
          {pillars.map((pillar) => (
            <article
              key={pillar.title}
              className="rounded-[1.75rem] border border-stone-200 bg-white/80 p-6 shadow-[0_10px_40px_-24px_rgba(24,24,27,0.35)]"
            >
              <h2 className="text-xl font-semibold text-stone-950">{pillar.title}</h2>
              <p className="mt-3 text-sm leading-7 text-stone-600">{pillar.body}</p>
            </article>
          ))}
        </section>

        <section
          id="architecture"
          className="grid gap-6 rounded-[2rem] bg-stone-950 px-6 py-8 text-white sm:px-10"
        >
          <div className="space-y-3">
            <p className="text-xs font-medium uppercase tracking-[0.22em] text-amber-300">
              Stack snapshot
            </p>
            <h2 className="text-3xl font-semibold tracking-tight">
              One contract layer, multiple product surfaces.
            </h2>
          </div>

          <div className="grid gap-4 md:grid-cols-2">
            <div className="rounded-[1.5rem] border border-white/10 bg-white/5 p-5">
              <p className="text-sm font-semibold text-white">App core</p>
              <p className="mt-2 text-sm leading-7 text-white/70">
                Kotlin Multiplatform, shared DTOs, Compose UI, and reactive state let
                mobile product work move quickly without splitting context.
              </p>
            </div>
            <div className="rounded-[1.5rem] border border-white/10 bg-white/5 p-5">
              <p className="text-sm font-semibold text-white">Backend and growth</p>
              <p className="mt-2 text-sm leading-7 text-white/70">
                Spring Boot, PostgreSQL, Exposed, admin tooling, and marketing pages
                live together so delivery, analytics, and storytelling stay connected.
              </p>
            </div>
          </div>
        </section>
      </section>
    </main>
  );
}
