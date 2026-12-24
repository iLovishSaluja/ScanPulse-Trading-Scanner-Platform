import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { UserPlus } from "lucide-react";
import Input from "../components/ui/Input";
import Button from "../components/ui/Button";
import Alert from "../components/ui/Alert";
import { registerUser } from "../api/auth";
import { useAuth } from "../context/AuthContext";
import AuthShell from "./AuthShell";
import GoogleButton from "../components/ui/GoogleButton";

export default function RegisterPage() {
  const [form, setForm] = useState({ username: "", email: "", password: "" });
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);
  const { login } = useAuth();
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    setLoading(true);
    try {
      const data = await registerUser(form);
      // AuthResponseDto from /auth/register already contains a usable token.
      if (data.accessToken) {
        login(data);
        navigate("/app/scanner");
      } else {
        navigate("/login");
      }
    } catch (err) {
      setError(err.friendlyMessage || "Registration failed.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <AuthShell
      title="Create your account"
      subtitle="Start building custom stock scanners in minutes."
    >
      <GoogleButton label="Sign up with Google" />

      <div className="my-5 flex items-center gap-3 text-xs text-mute">
        <span className="h-px flex-1 bg-line" />
        or sign up with email
        <span className="h-px flex-1 bg-line" />
      </div>

      <form onSubmit={handleSubmit} className="space-y-4">
        <Input
          label="Username"
          value={form.username}
          onChange={(e) => setForm({ ...form, username: e.target.value })}
          placeholder="At least 5 characters"
          required
          minLength={5}
        />
        <Input
          label="Email"
          type="email"
          value={form.email}
          onChange={(e) => setForm({ ...form, email: e.target.value })}
          placeholder="you@example.com"
          required
        />
        <Input
          label="Password"
          type="password"
          value={form.password}
          onChange={(e) => setForm({ ...form, password: e.target.value })}
          placeholder="8+ chars, upper, lower, number & symbol"
          required
          minLength={8}
        />
        <Alert tone="error">{error}</Alert>
        <Button type="submit" className="w-full" loading={loading}>
          <UserPlus className="h-4 w-4" /> Create account
        </Button>
      </form>

      <p className="mt-6 text-center text-sm text-mute">
        Already have an account?{" "}
        <Link to="/login" className="font-medium text-amber hover:underline">
          Log in
        </Link>
      </p>
    </AuthShell>
  );
}
