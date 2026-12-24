import { useMemo } from "react";
import clsx from "clsx";

const DEMO = [
  { symbol: "NIFTY 50", changePercent: 0.42 },
  { symbol: "BANKNIFTY", changePercent: -0.18 },
  { symbol: "RELIANCE", changePercent: 1.05 },
  { symbol: "TCS", changePercent: -0.32 },
  { symbol: "HDFCBANK", changePercent: 0.67 },
  { symbol: "INFY", changePercent: 0.21 },
  { symbol: "ICICIBANK", changePercent: -0.09 },
  { symbol: "SBIN", changePercent: 1.42 },
];

export default function TickerStrip({ items }) {
  const data = items && items.length > 0 ? items : DEMO;
  const looped = useMemo(() => [...data, ...data], [data]);

  return (
    <div className="overflow-hidden border-b border-line bg-panel">
      <div className="flex w-max animate-ticker gap-8 py-2 text-xs font-mono">
        {looped.map((item, idx) => {
          const isUp = (item.changePercent ?? 0) >= 0;
          return (
            <span key={idx} className="flex shrink-0 items-center gap-2 px-2">
              <span className="text-mute">{item.symbol}</span>
              <span className={clsx("font-semibold", isUp ? "text-up" : "text-down")}>
                {isUp ? "▲" : "▼"} {Math.abs(item.changePercent ?? 0).toFixed(2)}%
              </span>
            </span>
          );
        })}
      </div>
    </div>
  );
}
