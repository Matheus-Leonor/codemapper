import { useState } from "react";
import {
     analysisService,
     type AnalysisResponse,
} from "../services/analysis.service";

type Props = {
     onResult?: (response: AnalysisResponse) => void; // opcional: para avisar o pai
};

// Fallback para seleção de pasta no browser
async function selectFolderWeb(): Promise<string | null> {
     return new Promise((resolve) => {
          const input = document.createElement("input");
          input.type = "file";
          input.webkitdirectory = true;
          input.onchange = (e) => {
               const files = (e.target as HTMLInputElement).files;
               if (files && files[0]) {
                    // Simula um path para desenvolvimento web
                    const folderName =
                         files[0].webkitRelativePath.split("/")[0];
                    resolve(`/tmp/${folderName}`); // Path simulado
               } else {
                    resolve(null);
               }
          };
          input.click();
     });
}

export default function ProjectSelector({ onResult }: Props) {
     const [loading, setLoading] = useState(false);
     const [lastPath, setLastPath] = useState<string | null>(null);
     const [error, setError] = useState<string | null>(null);
     const [progress, setProgress] = useState<number>(0);

     async function handlePick() {
          setError(null);

          // 1) Seletor de pasta via Electron
          let selection: string | null = null;

          if (window.electronAPI) {
               // Electron environment
               selection = await window.electronAPI.openDirectory();
          } else {
               // Fallback para web browser (desenvolvimento)
               selection = await selectFolderWeb();
          }

          if (!selection) return;

          setLastPath(selection);
          setError(null);
     }

     const handleAnalyse = async () => {
          if (!lastPath) return;
          setProgress(0);
          setLoading(true);

          try {
               const interval = setInterval(() => {
                    setProgress((prev) => (prev >= 90 ? 90 : prev + 10));
               }, 300);

               const result = await analysisService.analyzeProject(lastPath);

               clearInterval(interval);
               setProgress(100);

               onResult?.(result);
          } catch (e) {
               setError((e as Error).message);
          } finally {
               setLoading(false);
          }
     };

     return (
          <div className="flex justify-center items-center w-full min-h-screen gap-2">
               <div className="flex flex-col gap-[50px]">
                    <div className="flex gap-2">
                         <button
                              onClick={handlePick}
                              disabled={loading}
                              className="px-4 py-2 cursor-pointer rounded-4xl bg-purple-800  text-white disabled:opacity-50 resize-none"
                         >
                              {loading
                                   ? "Select path"
                                   : "Select path"}
                         </button>
                         <div
                              className={`flex flex-col border-2 border-purple-700 rounded-4xl w-[400px] py-4.5 ${
                                   loading ? "border-purple-800/50" : ""
                              }`}
                         >
                              {lastPath && (
                                   <p className="px-5 h-5  text-blue-50">
                                        <span className="font-mono">
                                             {lastPath}
                                        </span>
                                   </p>
                              )}
                         </div>
                         <button
                              onClick={handleAnalyse}
                              disabled={loading}
                              className="block cursor-pointer px-4 py-2 rounded-4xl bg-purple-800 text-white disabled:opacity-50 resize-none"
                         >
                              {loading ? "Analisando…" : "Analyse "}
                         </button>
                    </div>
                    <div>
                         {loading && (
                              <div className="w-full bg-gray-200 rounded-full h-4">
                                   <div
                                        className="bg-purple-700 h-4 rounded-full transition-all duration-300"
                                        style={{ width: `${progress}%` }}
                                   ></div>
                              </div>
                         )}
                    </div>
               </div>
               {error && <p className="text-sm text-red-600">Erro: {error}</p>}
          </div>
     );
}
