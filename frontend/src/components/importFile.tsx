import { useState } from "react";
import { open } from "@tauri-apps/plugin-dialog";

type AnalyzeResponse = {
  success: boolean;
  metadata?: {
    projectPath: string;
    analysisTimeMs: number;
    filesAnalyzed: number;
    classesFound: number;
    languagesDetected: string[];
  };
  // …adicione outras partes se quiser (classes, relationships)
};

type Props = {
  onResult?: (response: AnalyzeResponse) => void; // opcional: para avisar o pai
};

export default function SelectProjectButton({ onResult }: Props) {
  const [loading, setLoading] = useState(false);
  const [lastPath, setLastPath] = useState<string | null>(null);
  const [error, setError] = useState<string | null>(null);

  async function handlePickAndAnalyze() {
    setError(null);

    // 1) Abrir seletor nativo de PASTA
    const selection = await open({
      directory: true,
      multiple: false,
      defaultPath: lastPath ?? undefined, // reabrir na última pasta (opcional)
    });

    // Cancelou ou selecionou múltiplos (não aceitamos múltiplos aqui)
    if (!selection || Array.isArray(selection)) return;

    setLastPath(selection);
    setLoading(true);
    try {
      // 2) Chamar backend Ktor
      const res = await fetch("http://localhost:8080/api/analyze", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ path: selection }),
      });
// true !true stts 200
      if (!res.ok) {
        const txt = await res.text();
        throw new Error(txt || `HTTP ${res.status}`);
      }

      const data = (await res.json()) as AnalyzeResponse;

      // 3) Entregar o resultado para quem chamou (ou gerenciar estado local)
      onResult?.(data);
    } catch (e) {
      setError((e as Error).message);
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="flex justify-center items-center w-screen h-screen gap-2">
      <button
        onClick={handlePickAndAnalyze}
        disabled={loading}
        className="px-4 py-2 rounded bg-blue-600 text-white disabled:opacity-50"
      >
        {loading ? "Analisando…" : "Selecionar projeto e analisar"}
      </button>

      {lastPath && (
        <p className="text-sm text-gray-600">
          Último caminho: <span className="font-mono">{lastPath}</span>
        </p>
      )}

      {error && <p className="text-sm text-red-600">Erro: {error}</p>}
    </div>
  );
}


        








