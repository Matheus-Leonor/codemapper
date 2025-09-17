import type { Config } from "tailwindcss";
import scrollbar from "tailwind-scrollbar"; // plugin da scrollbar

const config: Config = {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {},
  },
  plugins: [
    scrollbar, // ativa o plugin
  ],
};

export default config;
