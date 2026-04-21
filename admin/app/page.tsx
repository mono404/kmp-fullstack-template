import {Button} from "@/components/ui/button";
import {Card, CardContent, CardDescription, CardHeader, CardTitle,} from "@/components/ui/card";

const metrics = [
  { label: "Active users", value: "12.4k", delta: "+8.2%" },
  { label: "7-day retention", value: "41%", delta: "+2.1%" },
  { label: "Pending reports", value: "18", delta: "-5 today" },
];

export default function Page() {
  return (
    <main className="min-h-screen px-6 py-10 sm:px-10">
      <section className="mx-auto flex max-w-7xl flex-col gap-8">
        <div className="flex flex-col gap-4 md:flex-row md:items-end md:justify-between">
          <div className="space-y-3">
            <p className="text-sm font-medium uppercase tracking-[0.24em] text-teal-700">
              App Template Admin
            </p>
            <div className="space-y-2">
              <h1 className="text-4xl font-semibold tracking-tight text-slate-950 sm:text-5xl">
                Monitor the product without leaving the monorepo.
              </h1>
              <p className="max-w-2xl text-base leading-7 text-slate-600 sm:text-lg">
                This dashboard is the internal control room for metrics, review queues,
                feature flags, and operator actions.
              </p>
            </div>
          </div>

          <div className="flex gap-3">
            <Button>Open moderation queue</Button>
            <Button variant="ghost">Review latest incidents</Button>
          </div>
        </div>

        <div className="grid gap-4 md:grid-cols-3">
          {metrics.map((metric) => (
            <Card key={metric.label}>
              <CardHeader>
                <CardDescription>{metric.label}</CardDescription>
                <CardTitle className="text-3xl">{metric.value}</CardTitle>
              </CardHeader>
              <CardContent>
                <p className="text-sm font-medium text-teal-700">{metric.delta}</p>
              </CardContent>
            </Card>
          ))}
        </div>

        <div className="grid gap-4 xl:grid-cols-[1.4fr_1fr]">
          <Card>
            <CardHeader>
              <CardTitle>Today&apos;s operational pulse</CardTitle>
              <CardDescription>
                A high-signal summary area for queue pressure, payments, and critical
                incidents.
              </CardDescription>
            </CardHeader>
            <CardContent className="space-y-4">
              <div className="rounded-2xl bg-slate-950 px-5 py-4 text-white">
                <p className="text-xs uppercase tracking-[0.2em] text-white/60">
                  Incident status
                </p>
                <p className="mt-2 text-xl font-semibold">All services nominal</p>
                <p className="mt-2 max-w-2xl text-sm leading-6 text-white/70">
                  Keep this panel connected to backend aggregates, Sentry alerts, and
                  queue backlog APIs as the module grows.
                </p>
              </div>
              <div className="grid gap-3 md:grid-cols-2">
                <div className="rounded-2xl border border-slate-200 bg-slate-50 p-4">
                  <p className="text-sm font-semibold text-slate-900">Newest signups</p>
                  <p className="mt-2 text-sm leading-6 text-slate-600">
                    284 users joined in the last 24 hours. Seoul, Tokyo, and Los Angeles
                    are the strongest acquisition regions.
                  </p>
                </div>
                <div className="rounded-2xl border border-slate-200 bg-slate-50 p-4">
                  <p className="text-sm font-semibold text-slate-900">Support load</p>
                  <p className="mt-2 text-sm leading-6 text-slate-600">
                    6 urgent tickets remain. Average first response time is under 12
                    minutes today.
                  </p>
                </div>
              </div>
            </CardContent>
          </Card>

          <Card>
            <CardHeader>
              <CardTitle>Operator actions</CardTitle>
              <CardDescription>
                Quick links for the flows that should stay fast and boring.
              </CardDescription>
            </CardHeader>
            <CardContent className="space-y-3">
              {[
                "Review flagged content",
                "Sync CRM cohort tags",
                "Audit new partner applications",
                "Export daily finance snapshot",
              ].map((item) => (
                <div
                  key={item}
                  className="rounded-2xl border border-slate-200 bg-slate-50 px-4 py-3 text-sm font-medium text-slate-800"
                >
                  {item}
                </div>
              ))}
            </CardContent>
          </Card>
        </div>
      </section>
    </main>
  );
}
