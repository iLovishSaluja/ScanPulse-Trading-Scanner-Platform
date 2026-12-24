import { Link } from "react-router-dom";
import { ArrowRight, Radio, SlidersHorizontal, FileSpreadsheet, ShieldCheck } from "lucide-react";
import TickerStrip from "../components/layout/TickerStrip";
import Button from "../components/ui/Button";

const FEATURES = [
  {
    icon: SlidersHorizontal,
    title: "Multi-condition screens",
    desc: "Chain EMA, RSI, MACD, Supertrend, Bollinger & more with ALL/ANY logic — no code required.",
  },
  {
    icon: Radio,
    title: "Live broker data",
    desc: "Scans run against real Angel One market data across the CASH universe or any NIFTY/BSE index.",
  },
  {
    icon: FileSpreadsheet,
    title: "One-click Excel export",
    desc: "Turn any scan run into a shareable spreadsheet with matched symbols, prices, and volumes.",
  },
  {
    icon: ShieldCheck,
    title: "Your screens, saved",
    desc: "Save, edit, and re-run your strategies anytime — secured with JWT and Google Sign-In.",
  },
];

export default function LandingPage() {
  return (
    <div className="min-h-screen bg-base">
      <TickerStrip />

      <header className="flex items-center justify-between px-8 py-5">
        <span className="font-display text-lg font-semibold tracking-tight text-ink">
          Scan<span className="text-amber">Pulse</span>
        </span>
        <div className="flex items-center gap-3">
          <Link to="/login" className="text-sm font-medium text-mute hover:text-ink">
            Log in
          </Link>
          <Link
            to="/register"
            className="rounded-lg bg-amber px-4 py-2 font-display text-sm font-semibold text-base shadow-glow transition-opacity hover:opacity-90"
          >
            Get started
          </Link>
        </div>
      </header>

      <section className="mx-auto max-w-3xl px-8 pb-8 pt-16 text-center">
        <span className="inline-flex items-center gap-1.5 rounded-full border border-amber/30 bg-amber-soft px-3 py-1 text-xs font-mono text-amber">
          NSE · BSE · 7,000+ instruments
        </span>
        <h1 className="mt-6 font-display text-4xl font-bold leading-tight tracking-tight text-ink md:text-6xl">
          Screen the market
          <br />
          on <span className="text-amber text-glow">your</span> terms
        </h1>
        <p className="mx-auto mt-5 max-w-xl text-base text-mute md:text-lg">
          Build custom technical scanners across NIFTY, BSE and the full CASH universe.
          Save your strategies, re-run them on demand, and export results in one click.
        </p>
        <div className="mt-8 flex items-center justify-center gap-3">
          <Link to="/register">
            <Button size="lg">
              Start scanning free <ArrowRight className="h-4 w-4" />
            </Button>
          </Link>
          <Link to="/login">
            <Button size="lg" variant="secondary">
              I have an account
            </Button>
          </Link>
        </div>
      </section>

      <section className="mx-auto grid max-w-5xl grid-cols-1 gap-4 px-8 py-16 md:grid-cols-2 lg:grid-cols-4">
        {FEATURES.map(({ icon: Icon, title, desc }) => (
          <div
            key={title}
            className="rounded-xl border border-line bg-panel p-5 transition-colors hover:border-amber/30"
          >
            <div className="mb-3 flex h-9 w-9 items-center justify-center rounded-lg bg-amber-soft">
              <Icon className="h-4.5 w-4.5 text-amber" />
            </div>
            <h3 className="font-display text-sm font-semibold text-ink">{title}</h3>
            <p className="mt-1.5 text-sm text-mute">{desc}</p>
          </div>
        ))}
      </section>

      <footer className="border-t border-line px-8 py-6 text-center text-xs text-mute">
        Built on Java · Spring Boot · MongoDB — for educational & portfolio purposes.
      </footer>
    </div>
  );
}
