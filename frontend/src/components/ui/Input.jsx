import clsx from "clsx";

export default function Input({ label, error, className, ...props }) {
  return (
    <label className="block">
      {label && (
        <span className="mb-1.5 block text-xs font-medium uppercase tracking-wide text-mute">
          {label}
        </span>
      )}
      <input
        className={clsx(
          "w-full rounded-lg border bg-panel2 px-3.5 py-2.5 text-sm text-ink placeholder:text-mute/60",
          "outline-none transition-colors focus:border-amber/60 focus:ring-1 focus:ring-amber/30",
          error ? "border-down/60" : "border-line",
          className
        )}
        {...props}
      />
      {error && <span className="mt-1 block text-xs text-down">{error}</span>}
    </label>
  );
}
