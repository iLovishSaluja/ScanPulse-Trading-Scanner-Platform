import clsx from "clsx";

export default function Badge({ tone = "neutral", children, className }) {
  const tones = {
    neutral: "bg-panel2 text-mute border-line",
    amber: "bg-amber-soft text-amber border-amber/30",
    up: "bg-up/10 text-up border-up/30",
    down: "bg-down/10 text-down border-down/30",
    cyan: "bg-cyan/10 text-cyan border-cyan/30",
  };
  return (
    <span
      className={clsx(
        "inline-flex items-center rounded-full border px-2.5 py-0.5 text-xs font-medium font-mono",
        tones[tone],
        className
      )}
    >
      {children}
    </span>
  );
}
