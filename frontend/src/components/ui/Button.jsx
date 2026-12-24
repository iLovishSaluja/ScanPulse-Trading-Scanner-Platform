import clsx from "clsx";

const VARIANTS = {
  primary:
    "bg-amber text-base hover:bg-amber/90 shadow-glow disabled:opacity-40 disabled:cursor-not-allowed",
  secondary:
    "bg-panel2 text-ink border border-line hover:border-amber/40 hover:bg-panel2/70",
  ghost: "text-mute hover:text-ink hover:bg-panel2",
  danger: "bg-down/10 text-down border border-down/30 hover:bg-down/20",
};

const SIZES = {
  sm: "text-xs px-3 py-1.5 rounded-md",
  md: "text-sm px-4 py-2.5 rounded-lg",
  lg: "text-base px-6 py-3 rounded-lg",
};

export default function Button({
  variant = "primary",
  size = "md",
  className,
  loading,
  children,
  disabled,
  ...props
}) {
  return (
    <button
      className={clsx(
        "font-display font-semibold inline-flex items-center justify-center gap-2 transition-all duration-150",
        VARIANTS[variant],
        SIZES[size],
        className
      )}
      disabled={disabled || loading}
      {...props}
    >
      {loading && (
        <span className="h-3.5 w-3.5 rounded-full border-2 border-current border-t-transparent animate-spin" />
      )}
      {children}
    </button>
  );
}
