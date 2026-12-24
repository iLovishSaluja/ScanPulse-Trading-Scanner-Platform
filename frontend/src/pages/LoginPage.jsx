import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { LogIn } from "lucide-react";
import Input from "../components/ui/Input";
import Button from "../components/ui/Button";
import Alert from "../components/ui/Alert";
import { loginUser } from "../api/auth";
import { useAuth } from "../context/AuthContext";
import AuthShell from "./AuthShell";
import GoogleButton from "../components/ui/GoogleButton";

export default function LoginPage() {
  const [form, setForm] = useState({ emailOrUsername: "", password: "" });
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);
  const { login } = useAuth();
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    setLoading(true);
    try {
      const data = await loginUser(form);
      login(data);
      navigate("/app/scanner");
    } catch (err) {
      setError(err.friendlyMessage || "Login failed. Check your credentials.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <AuthShell
      title="Welcome back"
      subtitle="Log in to run and manage your scanners."
    >
      <GoogleButton label="Continue with Google" />

      <div className="my-5 flex items-center gap-3 text-xs text-mute">
        <span className="h-px flex-1 bg-line" />
        or continue with email
        <span className="h-px flex-1 bg-line" />
      </div>

      <form onSubmit={handleSubmit} className="space-y-4">
        <Input
          label="Email or username"
          value={form.emailOrUsername}
          onChange={(e) => setForm({ ...form, emailOrUsername: e.target.value })}
          placeholder="you@example.com"
          required
        />
        <Input
          label="Password"
          type="password"
          value={form.password}
          onChange={(e) => setForm({ ...form, password: e.target.value })}
          placeholder="••••••••"
          required
        />
        <Alert tone="error">{error}</Alert>
        <Button type="submit" className="w-full" loading={loading}>
          <LogIn className="h-4 w-4" /> Log in
        </Button>
      </form>

      <p className="mt-6 text-center text-sm text-mute">
        New to ScanPulse?{" "}
        <Link to="/register" className="font-medium text-amber hover:underline">
          Create an account
        </Link>
      </p>
    </AuthShell>
  );
}
