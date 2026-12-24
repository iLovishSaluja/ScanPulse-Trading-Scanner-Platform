import clsx from "clsx";
import { AlertTriangle, CheckCircle2, Info } from "lucide-react";

const ICONS = { error: AlertTriangle, success: CheckCircle2, info: Info };
const STYLES = {
  error: "border-down/30 bg-down/10 text-down",
  success: "border-up/30 bg-up/10 text-up",
  info: "border-cyan/30 bg-cyan/10 text-cyan",
};

export default function Alert({ tone = "error", children, className }) {
  if (!children) return null;
  const Icon = ICONS[tone];
  return (
    <div
      className={clsx(
        "flex items-start gap-2.5 rounded-lg border px-3.5 py-2.5 text-sm",
        STYLES[tone],
        className
      )}
    >
      <Icon className="mt-0.5 h-4 w-4 shrink-0" />
      <span>{children}</span>
    </div>
  );
}
