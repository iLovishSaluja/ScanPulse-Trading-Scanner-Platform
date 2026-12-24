import { Link } from "react-router-dom";
import { Play, Pencil, Trash2, Download, Layers } from "lucide-react";
import Badge from "./ui/Badge";
import { universeLabel, formatDateTime } from "../utils/format";

export default function ScannerCard({ scanner, onRun, onDelete, onExport, running }) {
  return (
    <div className="flex flex-col gap-4 rounded-xl border border-line bg-panel p-5 transition-colors hover:border-amber/30">
      <div className="flex items-start justify-between gap-3">
        <div>
          <h3 className="font-display text-base font-semibold text-ink">{scanner.scannerName}</h3>
          <p className="mt-1 text-xs text-mute">Updated {formatDateTime(scanner.updatedAt || scanner.createdAt)}</p>
        </div>
        <Badge tone="amber">{scanner.conditionMatchType}</Badge>
      </div>

      <div className="flex flex-wrap gap-2">
        <Badge tone="cyan">{universeLabel(scanner.universe)}</Badge>
        <Badge tone="neutral">
          <Layers className="mr-1 inline h-3 w-3" />
          {scanner.conditions?.length || 0} condition{scanner.conditions?.length === 1 ? "" : "s"}
        </Badge>
      </div>

      <div className="mt-auto flex flex-wrap items-center gap-2 border-t border-line pt-4">
        <button
          onClick={() => onRun(scanner)}
          disabled={running}
          className="flex items-center gap-1.5 rounded-lg bg-amber-soft px-3 py-1.5 text-xs font-semibold text-amber transition-colors hover:bg-amber/20 disabled:opacity-50"
        >
          <Play className="h-3.5 w-3.5" /> {running ? "Running…" : "Run"}
        </button>
        <Link
          to={`/app/scanner?id=${scanner.id}`}
          className="flex items-center gap-1.5 rounded-lg bg-panel2 px-3 py-1.5 text-xs font-semibold text-ink transition-colors hover:bg-panel2/70"
        >
          <Pencil className="h-3.5 w-3.5" /> Edit
        </Link>
        <button
          onClick={() => onExport(scanner)}
          className="flex items-center gap-1.5 rounded-lg bg-panel2 px-3 py-1.5 text-xs font-semibold text-ink transition-colors hover:bg-panel2/70"
        >
          <Download className="h-3.5 w-3.5" /> Excel
        </button>
        <button
          onClick={() => onDelete(scanner)}
          className="ml-auto flex items-center gap-1.5 rounded-lg px-3 py-1.5 text-xs font-semibold text-down transition-colors hover:bg-down/10"
        >
          <Trash2 className="h-3.5 w-3.5" />
        </button>
      </div>
    </div>
  );
}
