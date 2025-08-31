import type { Config } from "tailwindcss"

const config: Config = {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}", // pega tudo dentro de src
  ],
  theme: {
    extend: {},
  },
  plugins: [],
}

export default config