import { useState } from "react";
import { analysisService, type AnalysisResponse } from "../services/analysis.service";


type Props = {
  onResult?: (response: AnalysisResponse) => void; // opcional: para avisar o pai
};

// Fallback para seleção de pasta no browser
async function selectFolderWeb(): Promise<string | null> {
     return new Promise((resolve) => {
          const input = document.createElement('input');
          input.type = 'file';
          input.webkitdirectory = true;
          input.onchange = (e) => {
               const files = (e.target as HTMLInputElement).files;
               if (files && files[0]) {
                    // Simula um path para desenvolvimento web
                    const folderName = files[0].webkitRelativePath.split('/')[0];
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

     async function handlePickAndAnalyze() {
          console.log('Iniciando handlePickAndAnalyze')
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
          setLoading(true);

          try {
               console.log('Chamando analysisService', selection)
               // 2) Usar o service (não mais fetch direto)
               const result = await analysisService.analyzeProject(selection);
               onResult?.(result);
               console.log('Sucesso ao chamar analysisService', selection)
          } catch (e) {
               console.log('Erro ao chamar analysisService', e)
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

        








