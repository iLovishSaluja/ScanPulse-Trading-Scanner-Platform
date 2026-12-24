import { useEffect, useRef } from "react";
import { useNavigate, useSearchParams } from "react-router-dom";
import { useAuth } from "../context/AuthContext";
import Spinner from "../components/ui/Spinner";
import Alert from "../components/ui/Alert";

// After a Google login, the backend should redirect the browser here with
// the tokens as query params (see the SecurityConfig snippet in the README).
export default function OAuthCallbackPage() {
  const [params] = useSearchParams();
  const { login } = useAuth();
  const navigate = useNavigate();
  const handled = useRef(false);

  useEffect(() => {
    if (handled.current) return;
    handled.current = true;

    const accessToken = params.get("token") || params.get("accessToken");
    const refreshToken = params.get("refreshToken");
    const username = params.get("username");
    const email = params.get("email");
    const errorMessage = params.get("message");

    if (accessToken) {
      login({ accessToken, refreshToken, username, email });
      navigate("/app/scanner", { replace: true });
    } else if (!errorMessage) {
      navigate("/login", { replace: true });
    }
  }, [params, login, navigate]);

  const errorMessage = params.get("message");

  if (errorMessage) {
    return (
      <div className="flex min-h-screen flex-col items-center justify-center gap-4 bg-base px-6 text-center">
        <Alert tone="error">{decodeURIComponent(errorMessage)}</Alert>
        <a href="/login" className="text-sm text-amber hover:underline">
          Back to login
        </a>
      </div>
    );
  }

  return (
    <div className="flex min-h-screen items-center justify-center bg-base">
      <Spinner label="Signing you in" />
    </div>
  );
}
