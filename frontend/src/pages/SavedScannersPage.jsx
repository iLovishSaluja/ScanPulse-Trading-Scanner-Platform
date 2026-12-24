import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { Plus, Radio } from "lucide-react";
import Button from "../components/ui/Button";
import Spinner from "../components/ui/Spinner";
import Alert from "../components/ui/Alert";
import EmptyState from "../components/ui/EmptyState";
import ScannerCard from "../components/ScannerCard";
import ResultsTable from "../components/ResultsTable";
import {
  getMyScanners,
  deleteScanner,
  runScanner,
  exportScannerExcel,
} from "../api/scanner";

export default function SavedScannersPage() {
  const [scanners, setScanners] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [runningId, setRunningId] = useState(null);
  const [activeResults, setActiveResults] = useState(null);

  const load = () => {
    setLoading(true);
    getMyScanners()
      .then(setScanners)
      .catch((err) => setError(err.friendlyMessage || "Could not load scanners."))
      .finally(() => setLoading(false));
  };

  useEffect(load, []);

  const handleRun = async (scanner) => {
    setError("");
    setRunningId(scanner.id);
    setActiveResults(null);
    try {
      const data = await runScanner(scanner.id);
      setActiveResults({ scanner, data });
    } catch (err) {
      setError(err.friendlyMessage || "Could not run scanner.");
    } finally {
      setRunningId(null);
    }
  };

  const handleDelete = async (scanner) => {
    if (!window.confirm(`Delete "${scanner.scannerName}"? This can't be undone.`)) return;
    try {
      await deleteScanner(scanner.id);
      setScanners((prev) => prev.filter((s) => s.id !== scanner.id));
      if (activeResults?.scanner.id === scanner.id) setActiveResults(null);
    } catch (err) {
      setError(err.friendlyMessage || "Could not delete scanner.");
    }
  };

  const handleExport = (scanner) => exportScannerExcel(scanner.id, scanner.scannerName);

  if (loading) return <Spinner label="Loading your scanners" />;

  return (
    <div className="mx-auto max-w-6xl space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="font-display text-2xl font-bold text-ink">Saved Scanners</h1>
          <p className="mt-1 text-sm text-mute">Run, edit, or export any of your saved strategies.</p>
        </div>
        <Link to="/app/scanner">
          <Button size="sm">
            <Plus className="h-4 w-4" /> New scanner
          </Button>
        </Link>
      </div>

      <Alert tone="error">{error}</Alert>

      {scanners.length === 0 ? (
        <EmptyState
          icon={Radio}
          title="No saved scanners yet"
          description="Build your first multi-condition screener and save it here for one-click reruns."
          action={
            <Link to="/app/scanner">
              <Button size="sm" className="mt-2">
                <Plus className="h-4 w-4" /> Build a scanner
              </Button>
            </Link>
          }
        />
      ) : (
        <div className="grid grid-cols-1 gap-4 md:grid-cols-2 lg:grid-cols-3">
          {scanners.map((scanner) => (
            <ScannerCard
              key={scanner.id}
              scanner={scanner}
              onRun={handleRun}
              onDelete={handleDelete}
              onExport={handleExport}
              running={runningId === scanner.id}
            />
          ))}
        </div>
      )}

      {activeResults && (
        <div className="space-y-3 border-t border-line pt-6">
          <h2 className="font-display text-sm font-semibold uppercase tracking-wide text-mute">
            {activeResults.scanner.scannerName} — {activeResults.data.length} match
            {activeResults.data.length === 1 ? "" : "es"}
          </h2>
          <ResultsTable results={activeResults.data} />
        </div>
      )}
    </div>
  );
}
