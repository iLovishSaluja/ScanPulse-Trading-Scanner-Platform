# ScanPulse — Frontend for Trading Scanner Platform

A React + Vite + Tailwind frontend for your Spring Boot backend: build multi-condition
stock scanners, save/run/edit/delete them, view live results, export to Excel, and log in
with email/password or Google.

## 1. Two small backend changes you need first

Your backend already has everything else it needs (JWT, saved scanners, Excel export,
Google OAuth). Two things are missing for a browser-based frontend specifically:

1. **CORS** — nothing in your project currently allows a different-origin frontend
   (`localhost:5173`) to call the API (`localhost:8080`). Add
   `backend-snippets/CorsConfig.java` to `src/main/java/.../config/`.
2. **Google OAuth redirect** — `GoogleOAuth2SuccessHandler` currently writes the JWT
   response as raw JSON into the page. A browser doing the Google redirect can't hand
   that to React — the user would just see plain text. See
   `backend-snippets/GoogleOAuth2SuccessHandler_PATCH.java` for the two small edits
   (redirect to `/oauth/callback?token=...` instead of writing JSON).

Both are copy-paste, a few lines each — nothing structural changes.

## 2. Setup

```bash
npm install
cp .env.example .env   # adjust VITE_API_BASE_URL if your backend isn't on :8080
npm run dev
```

Runs at `http://localhost:5173`. Make sure your Spring Boot app is running on the URL
in `.env` and that the required env vars for JWT/Angel One/Google are set on the backend.

## 3. What's included

- **Auth** — register/login forms, Google Sign-In button, JWT stored and attached to
  every request automatically (`src/api/client.js`).
- **Scanner Builder** (`/app/scanner`) — add/remove conditions (indicator or price on
  either side, operator, timeframe, Supertrend's ATR period + multiplier), pick a
  universe and ALL/ANY match type, save, and run — matches `CreateScannerRequestDto` /
  `ConditionDto` exactly.
- **Saved Scanners** (`/app/saved-scanners`) — list, run, edit, delete, export to Excel.
- **Results table** — live-styled with up/down coloring, matches `ScannerResultDto`.

## 4. Notes

- The indicator/operator strings in `src/constants/scannerOptions.js` are copied
  directly from `ConditionEvaluatorImpl.java` — if you add a new indicator on the
  backend, add it there too.
- There's no backend endpoint to "test run" conditions without saving — so **Save & Run
  Scan** saves first, then runs. That's a backend constraint (`runScanner(id)` only works
  on a persisted scanner), not a frontend choice.
- Results support pagination (10/20/50/100 rows per page, selectable) and click-to-sort
  on the Chg % and Volume columns (first click = ascending, second click = descending).
- Styling is plain Tailwind utility classes (no component library), dark trading-terminal
  theme, in `tailwind.config.js`.
