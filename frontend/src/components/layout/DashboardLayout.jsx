import { Outlet } from "react-router-dom";
import Sidebar from "./Sidebar";
import TickerStrip from "./TickerStrip";

export default function DashboardLayout() {
  return (
    <div className="flex h-screen bg-base">
      <Sidebar />
      <div className="flex min-w-0 flex-1 flex-col">
        <TickerStrip />
        <main className="flex-1 overflow-y-auto px-8 py-7">
          <Outlet />
        </main>
      </div>
    </div>
  );
}
