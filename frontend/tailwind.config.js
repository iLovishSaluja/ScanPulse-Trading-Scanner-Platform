/** @type {import('tailwindcss').Config} */
export default {
  content: ["./index.html", "./src/**/*.{js,jsx}"],
  theme: {
    extend: {
      colors: {
        base: "#0A0E14",
        panel: "#10151D",
        panel2: "#161C26",
        line: "#232B37",
        ink: "#E7ECF2",
        mute: "#8993A3",
        amber: {
          DEFAULT: "#F5A524",
          soft: "#3A2C10",
        },
        cyan: {
          DEFAULT: "#22D3EE",
        },
        up: "#16C784",
        down: "#F0465C",
      },
      fontFamily: {
        display: ["'Space Grotesk'", "sans-serif"],
        body: ["'Inter'", "sans-serif"],
        mono: ["'JetBrains Mono'", "monospace"],
      },
      boxShadow: {
        glow: "0 0 0 1px rgba(245,165,36,0.15), 0 0 24px rgba(245,165,36,0.08)",
      },
      keyframes: {
        ticker: {
          "0%": { transform: "translateX(0%)" },
          "100%": { transform: "translateX(-50%)" },
        },
      },
      animation: {
        ticker: "ticker 40s linear infinite",
      },
    },
  },
  plugins: [],
};
