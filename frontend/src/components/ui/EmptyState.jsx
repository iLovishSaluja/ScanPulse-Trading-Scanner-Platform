export default function EmptyState({ icon: Icon, title, description, action }) {
  return (
    <div className="flex flex-col items-center justify-center gap-3 rounded-xl border border-dashed border-line bg-panel/50 px-6 py-16 text-center">
      {Icon && <Icon className="h-9 w-9 text-mute" strokeWidth={1.5} />}
      <h3 className="font-display text-lg font-semibold text-ink">{title}</h3>
      {description && <p className="max-w-sm text-sm text-mute">{description}</p>}
      {action}
    </div>
  );
}
