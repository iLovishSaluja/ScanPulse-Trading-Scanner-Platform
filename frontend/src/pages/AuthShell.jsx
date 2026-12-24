import { Link } from "react-router-dom";
import TickerStrip from "../components/layout/TickerStrip";

export default function AuthShell({ title, subtitle, children }) {
  return (
    <div className="flex min-h-screen flex-col bg-base">
      <TickerStrip />
      <div className="flex flex-1 items-center justify-center px-6 py-10">
        <div className="w-full max-w-md">
          <Link
            to="/"
            className="mb-8 flex items-center justify-center gap-2 font-display text-xl font-semibold text-ink"
          >
            Scan<span className="text-amber">Pulse</span>
          </Link>
          <div className="rounded-2xl border border-line bg-panel p-7 shadow-xl shadow-black/20">
            <h1 className="font-display text-xl font-semibold text-ink">{title}</h1>
            {subtitle && <p className="mt-1 text-sm text-mute">{subtitle}</p>}
            <div className="mt-6">{children}</div>
          </div>
        </div>
      </div>
    </div>
  );
}
