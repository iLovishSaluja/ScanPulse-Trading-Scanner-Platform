import { useMemo, useState } from "react";
import clsx from "clsx";
import {
  ArrowUpRight,
  ArrowDownRight,
  ArrowUp,
  ArrowDown,
  ArrowUpDown,
  ChevronLeft,
  ChevronRight,
  SearchX,
} from "lucide-react";
import { formatPrice, formatNumber, formatPercent } from "../utils/format";
import EmptyState from "./ui/EmptyState";

const PAGE_SIZE_OPTIONS = [10, 20, 50, 100];

// Column headers the user can click to sort by. Add more here later
// (e.g. "currentPrice") the same way if you want price sortable too.
const SORTABLE_COLUMNS = {
  percentChange: "Chg %",
  volume: "Volume",
};

function SortableHeader({ field, label, sort, onSort, align = "right" }) {
  const isActive = sort.field === field;
  const Icon = !isActive ? ArrowUpDown : sort.direction === "asc" ? ArrowUp : ArrowDown;
  return (
    <th className={clsx("px-4 py-3 font-medium", align === "right" && "text-right")}>
      <button
        type="button"
        onClick={() => onSort(field)}
        className={clsx(
          "inline-flex items-center gap-1 transition-colors hover:text-ink",
          isActive ? "text-amber" : "text-mute"
        )}
      >
        {label}
        <Icon className="h-3 w-3" />
      </button>
    </th>
  );
}

export default function ResultsTable({ results }) {
  const [sort, setSort] = useState({ field: null, direction: "asc" });
  const [page, setPage] = useState(1);
  const [pageSize, setPageSize] = useState(10);

  const handleSort = (field) => {
    setPage(1);
    setSort((prev) => {
      if (prev.field !== field) return { field, direction: "asc" };
      return { field, direction: prev.direction === "asc" ? "desc" : "asc" };
    });
  };

  const sorted = useMemo(() => {
    if (!results) return [];
    if (!sort.field) return results;
    const dir = sort.direction === "asc" ? 1 : -1;
    return [...results].sort((a, b) => {
      const av = a[sort.field] ?? -Infinity;
      const bv = b[sort.field] ?? -Infinity;
      return av < bv ? -1 * dir : av > bv ? 1 * dir : 0;
    });
  }, [results, sort]);

  const totalPages = Math.max(1, Math.ceil(sorted.length / pageSize));
  const currentPage = Math.min(page, totalPages);
  const paged = useMemo(() => {
    const start = (currentPage - 1) * pageSize;
    return sorted.slice(start, start + pageSize);
  }, [sorted, currentPage, pageSize]);

  if (!results || results.length === 0) {
    return (
      <EmptyState
        icon={SearchX}
        title="No matches"
        description="No stocks in this universe currently satisfy every condition. Try loosening a threshold or switching timeframe."
      />
    );
  }

  const rangeStart = (currentPage - 1) * pageSize + 1;
  const rangeEnd = Math.min(currentPage * pageSize, sorted.length);

  return (
    <div className="space-y-3">
      <div className="overflow-hidden rounded-xl border border-line">
        <div className="max-h-[520px] overflow-y-auto">
          <table className="w-full text-left text-sm">
            <thead className="sticky top-0 bg-panel2 text-xs uppercase tracking-wide text-mute">
              <tr>
                <th className="px-4 py-3 font-medium">Symbol</th>
                <th className="px-4 py-3 font-medium">Name</th>
                <th className="px-4 py-3 font-medium text-right">LTP</th>
                <SortableHeader
                  field="percentChange"
                  label={SORTABLE_COLUMNS.percentChange}
                  sort={sort}
                  onSort={handleSort}
                />
                <SortableHeader
                  field="volume"
                  label={SORTABLE_COLUMNS.volume}
                  sort={sort}
                  onSort={handleSort}
                />
              </tr>
            </thead>
            <tbody className="divide-y divide-line font-mono">
              {paged.map((row, idx) => {
                const isUp = (row.percentChange ?? 0) >= 0;
                return (
                  <tr key={`${row.symbol}-${idx}`} className="transition-colors hover:bg-panel2/50">
                    <td className="px-4 py-3 font-display font-semibold text-ink">
                      {row.symbol}
                    </td>
                    <td className="px-4 py-3 font-body text-mute">{row.stockName || "—"}</td>
                    <td className="px-4 py-3 text-right text-ink">{formatPrice(row.currentPrice)}</td>
                    <td
                      className={clsx(
                        "px-4 py-3 text-right font-semibold",
                        isUp ? "text-up" : "text-down"
                      )}
                    >
                      <span className="inline-flex items-center gap-1">
                        {isUp ? (
                          <ArrowUpRight className="h-3.5 w-3.5" />
                        ) : (
                          <ArrowDownRight className="h-3.5 w-3.5" />
                        )}
                        {formatPercent(row.percentChange)}
                      </span>
                    </td>
                    <td className="px-4 py-3 text-right text-mute">{formatNumber(row.volume)}</td>
                  </tr>
                );
              })}
            </tbody>
          </table>
        </div>
      </div>

      <div className="flex flex-wrap items-center justify-between gap-3 text-xs text-mute">
        <div className="flex items-center gap-2">
          <span>Rows per page</span>
          <select
            value={pageSize}
            onChange={(e) => {
              setPageSize(Number(e.target.value));
              setPage(1);
            }}
            className="rounded-md border border-line bg-panel2 px-2 py-1 text-ink outline-none focus:border-amber/60"
          >
            {PAGE_SIZE_OPTIONS.map((size) => (
              <option key={size} value={size}>
                {size}
              </option>
            ))}
          </select>
          <span className="ml-2 font-mono">
            {rangeStart}–{rangeEnd} of {sorted.length}
          </span>
        </div>

        <div className="flex items-center gap-1">
          <button
            type="button"
            onClick={() => setPage((p) => Math.max(1, p - 1))}
            disabled={currentPage === 1}
            className="flex items-center gap-1 rounded-md border border-line px-2.5 py-1.5 text-ink transition-colors hover:border-amber/40 disabled:cursor-not-allowed disabled:opacity-30"
          >
            <ChevronLeft className="h-3.5 w-3.5" /> Prev
          </button>
          <span className="px-2 font-mono text-ink">
            {currentPage} / {totalPages}
          </span>
          <button
            type="button"
            onClick={() => setPage((p) => Math.min(totalPages, p + 1))}
            disabled={currentPage === totalPages}
            className="flex items-center gap-1 rounded-md border border-line px-2.5 py-1.5 text-ink transition-colors hover:border-amber/40 disabled:cursor-not-allowed disabled:opacity-30"
          >
            Next <ChevronRight className="h-3.5 w-3.5" />
          </button>
        </div>
      </div>
    </div>
  );
}
