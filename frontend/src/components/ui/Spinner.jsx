export default function Spinner({ label = "Loading" }) {
  return (
    <div className="flex flex-col items-center justify-center gap-3 py-16 text-mute">
      <span className="h-8 w-8 rounded-full border-2 border-amber/30 border-t-amber animate-spin" />
      <span className="text-sm font-mono">{label}…</span>
    </div>
  );
}
