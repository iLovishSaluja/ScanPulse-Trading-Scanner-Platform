import { useEffect, useState, useCallback } from "react";
import { useSearchParams, useNavigate } from "react-router-dom";
import { Plus, Play, Save, Download, Loader2 } from "lucide-react";
import Input from "../components/ui/Input";
import Select from "../components/ui/Select";
import Button from "../components/ui/Button";
import Alert from "../components/ui/Alert";
import ConditionRow from "../components/ConditionRow";
import ResultsTable from "../components/ResultsTable";
import Spinner from "../components/ui/Spinner";
import { UNIVERSES, CONDITION_MATCH_TYPES } from "../constants/scannerOptions";
import {
  createScanner,
  updateScanner,
  getScannerById,
  runScanner,
  exportScannerExcel,
} from "../api/scanner";

const emptyCondition = () => ({
  timeframe: "ONE_DAY",
  leftIndicator: "RSI",
  leftPeriod: 14,
  operator: ">",
  rightType: "VALUE",
  rightValue: 60,
  rightIndicator: "",
  rightPeriod: null,
  atrPeriod: null,
  multiplier: null,
});

export default function ScannerBuilderPage() {
  const [params] = useSearchParams();
  const editId = params.get("id");
  const navigate = useNavigate();

  const [scannerName, setScannerName] = useState("");
  const [universe, setUniverse] = useState("NIFTY_50");
  const [conditionMatchType, setConditionMatchType] = useState("ALL");
  const [conditions, setConditions] = useState([emptyCondition()]);

  const [scannerId, setScannerId] = useState(editId);
  const [loadingScanner, setLoadingScanner] = useState(!!editId);
  const [results, setResults] = useState(null);
  const [saving, setSaving] = useState(false);
  const [running, setRunning] = useState(false);
  const [exporting, setExporting] = useState(false);
  const [error, setError] = useState("");
  const [success, setSuccess] = useState("");

  useEffect(() => {
    if (!editId) return;
    setLoadingScanner(true);
    getScannerById(editId)
      .then((data) => {
        setScannerName(data.scannerName);
        setUniverse(data.universe);
        setConditionMatchType(data.conditionMatchType);
        setConditions(data.conditions?.length ? data.conditions : [emptyCondition()]);
        setScannerId(data.id);
      })
      .catch((err) => setError(err.friendlyMessage || "Could not load scanner."))
      .finally(() => setLoadingScanner(false));
  }, [editId]);

  const updateCondition = (index, next) => {
    setConditions((prev) => prev.map((c, i) => (i === index ? next : c)));
  };

  const removeCondition = (index) => {
    setConditions((prev) => prev.filter((_, i) => i !== index));
  };

  const addCondition = () => setConditions((prev) => [...prev, emptyCondition()]);

  const buildPayload = () => ({
    scannerName,
    universe,
    conditionMatchType,
    conditions,
  });

  const persist = useCallback(async () => {
    const payload = buildPayload();
    if (scannerId) {
      return updateScanner(scannerId, payload);
    }
    const created = await createScanner(payload);
    setScannerId(created.id);
    navigate(`/app/scanner?id=${created.id}`, { replace: true });
    return created;
  }, [scannerId, scannerName, universe, conditionMatchType, conditions, navigate]);

  const handleSave = async () => {
    setError("");
    setSuccess("");
    setSaving(true);
    try {
      await persist();
      setSuccess("Scanner saved.");
    } catch (err) {
      setError(err.friendlyMessage || "Could not save scanner.");
    } finally {
      setSaving(false);
    }
  };

  const handleSaveAndRun = async () => {
    setError("");
    setSuccess("");
    setSaving(true);
    setRunning(true);
    try {
      const saved = await persist();
      const id = saved?.id || scannerId;
      const data = await runScanner(id);
      setResults(data);
    } catch (err) {
      setError(err.friendlyMessage || "Could not run scanner.");
    } finally {
      setSaving(false);
      setRunning(false);
    }
  };

  const handleExport = async () => {
    if (!scannerId) return;
    setExporting(true);
    try {
      await exportScannerExcel(scannerId, scannerName);
    } catch (err) {
      setError(err.friendlyMessage || "Export failed.");
    } finally {
      setExporting(false);
    }
  };

  if (loadingScanner) return <Spinner label="Loading scanner" />;

  return (
    <div className="mx-auto max-w-5xl space-y-6">
      <div>
        <h1 className="font-display text-2xl font-bold text-ink">
          {scannerId ? "Edit Scanner" : "Build a Scanner"}
        </h1>
        <p className="mt-1 text-sm text-mute">
          Chain conditions across price and indicators, choose a universe, and run it live.
        </p>
      </div>

      <div className="grid grid-cols-1 gap-4 rounded-xl border border-line bg-panel p-5 md:grid-cols-3">
        <Input
          label="Scanner name"
          value={scannerName}
          onChange={(e) => setScannerName(e.target.value)}
          placeholder="e.g. RSI Oversold Bounce"
        />
        <Select label="Universe" value={universe} onChange={(e) => setUniverse(e.target.value)}>
          {UNIVERSES.map((u) => (
            <option key={u.value} value={u.value}>
              {u.label}
            </option>
          ))}
        </Select>
        <Select
          label="Match type"
          value={conditionMatchType}
          onChange={(e) => setConditionMatchType(e.target.value)}
        >
          {CONDITION_MATCH_TYPES.map((m) => (
            <option key={m.value} value={m.value}>
              {m.label}
            </option>
          ))}
        </Select>
      </div>

      <div className="space-y-3">
        <div className="flex items-center justify-between">
          <h2 className="font-display text-sm font-semibold uppercase tracking-wide text-mute">
            Conditions
          </h2>
          <Button size="sm" variant="secondary" onClick={addCondition}>
            <Plus className="h-3.5 w-3.5" /> Add condition
          </Button>
        </div>
        {conditions.map((condition, index) => (
          <ConditionRow
            key={index}
            condition={condition}
            onChange={(next) => updateCondition(index, next)}
            onRemove={() => removeCondition(index)}
            canRemove={conditions.length > 1}
          />
        ))}
      </div>

      <Alert tone="error">{error}</Alert>
      <Alert tone="success">{success}</Alert>

      <div className="flex flex-wrap items-center gap-3">
        <Button onClick={handleSaveAndRun} loading={saving || running} disabled={!scannerName}>
          <Play className="h-4 w-4" /> Save &amp; Run Scan
        </Button>
        <Button variant="secondary" onClick={handleSave} loading={saving} disabled={!scannerName}>
          <Save className="h-4 w-4" /> Save only
        </Button>
        {scannerId && (
          <Button variant="secondary" onClick={handleExport} loading={exporting}>
            <Download className="h-4 w-4" /> Export Excel
          </Button>
        )}
      </div>

      {running && !results && (
        <div className="flex items-center gap-2 text-sm text-mute">
          <Loader2 className="h-4 w-4 animate-spin" /> Fetching live data and evaluating conditions…
        </div>
      )}

      {results && (
        <div className="space-y-3">
          <h2 className="font-display text-sm font-semibold uppercase tracking-wide text-mute">
            Results — {results.length} match{results.length === 1 ? "" : "es"}
          </h2>
          <ResultsTable results={results} />
        </div>
      )}
    </div>
  );
}
