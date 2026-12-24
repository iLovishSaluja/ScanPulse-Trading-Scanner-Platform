import { NavLink } from "react-router-dom";
import clsx from "clsx";
import { LayoutGrid, ListChecks, Radio, LogOut } from "lucide-react";
import { useAuth } from "../../context/AuthContext";

const LINKS = [
  { to: "/app/scanner", label: "Scanner Builder", icon: Radio },
  { to: "/app/saved-scanners", label: "Saved Scanners", icon: ListChecks },
];

export default function Sidebar() {
  const { user, logout } = useAuth();

  return (
    <aside className="flex h-full w-60 shrink-0 flex-col border-r border-line bg-panel">
      <div className="flex items-center gap-2 border-b border-line px-5 py-5">
        <div className="flex h-8 w-8 items-center justify-center rounded-md bg-amber-soft">
          <LayoutGrid className="h-4 w-4 text-amber" />
        </div>
        <span className="font-display text-lg font-semibold tracking-tight text-ink">
          Scan<span className="text-amber">Pulse</span>
        </span>
      </div>

      <nav className="flex-1 space-y-1 px-3 py-4">
        {LINKS.map(({ to, label, icon: Icon }) => (
          <NavLink
            key={to}
            to={to}
            className={({ isActive }) =>
              clsx(
                "flex items-center gap-3 rounded-lg px-3 py-2.5 text-sm font-medium transition-colors",
                isActive
                  ? "bg-amber-soft text-amber"
                  : "text-mute hover:bg-panel2 hover:text-ink"
              )
            }
          >
            <Icon className="h-4 w-4" />
            {label}
          </NavLink>
        ))}
      </nav>

      <div className="border-t border-line p-4">
        <div className="mb-3 flex items-center gap-2.5 rounded-lg bg-panel2 px-3 py-2.5">
          <div className="flex h-8 w-8 items-center justify-center rounded-full bg-amber text-sm font-display font-bold text-base">
            {(user?.username || "U").charAt(0).toUpperCase()}
          </div>
          <div className="min-w-0">
            <p className="truncate text-sm font-medium text-ink">{user?.username}</p>
            <p className="truncate text-xs text-mute">{user?.email}</p>
          </div>
        </div>
        <button
          onClick={logout}
          className="flex w-full items-center gap-2.5 rounded-lg px-3 py-2 text-sm text-mute transition-colors hover:bg-down/10 hover:text-down"
        >
          <LogOut className="h-4 w-4" />
          Log out
        </button>
      </div>
    </aside>
  );
}
