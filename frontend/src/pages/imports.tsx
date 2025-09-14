import { useState } from "react";
import ProjectSelector from "../components/ProjectSelector.tsx";
import type { AnalysisResponse, ClassInfo } from "../services/analysis.service";

const ImportInput = () => {
     const [analysisData, setAnalysisData] = useState<AnalysisResponse | null>(null);
     const [selectedClass, setSelectedClass] = useState<ClassInfo | null>(null);
     const [searchTerm, setSearchTerm] = useState("");

     const handleAnalysisResult = (result: AnalysisResponse) => {
          setAnalysisData(result);
          setSelectedClass(null);
     };

     // Filtrar classes baseado na busca
     const filteredClasses = analysisData?.data.analysisResult.classes.filter(cls =>
          cls.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
          cls.packageName?.toLowerCase().includes(searchTerm.toLowerCase()) ||
          cls.imports.some(imp => imp.toLowerCase().includes(searchTerm.toLowerCase()))
     ) || [];

     // Extrair todos os imports únicos
     const allImports = Array.from(new Set(
          analysisData?.data.analysisResult.classes.flatMap(cls => cls.imports) || []
     )).sort();

     const handleImportClick = (importName: string) => {
          // Buscar classes que usam este import
          const classesUsingImport = analysisData?.data.analysisResult.classes.filter(cls =>
               cls.imports.includes(importName)
          ) || [];

          console.log(`Import "${importName}" usado por:`, classesUsingImport);
          // Aqui você pode implementar navegação ou filtragem
          setSearchTerm(importName);
     };

     const handleClassClick = (cls: ClassInfo) => {
          setSelectedClass(cls);
     };

     if (!analysisData) {
          return (
               <div className="flex-1 p-6">
                    <h1 className="text-2xl font-bold mb-6">Análise de Imports</h1>
                    <ProjectSelector onResult={handleAnalysisResult} />
               </div>
          );
     }

     return (
          <div className="flex-1 p-6">
               <div className="mb-6">
                    <h1 className="text-2xl font-bold mb-2">Imports - {analysisData.data.projectPath}</h1>
                    <div className="text-sm text-gray-400">
                         {analysisData.data.analysisResult.metrics.totalClasses} classes, {analysisData.data.analysisResult.metrics.totalImports} imports únicos
                    </div>
               </div>

               {/* Busca */}
               <div className="mb-6">
                    <input
                         type="text"
                         placeholder="Buscar por classe, package ou import..."
                         value={searchTerm}
                         onChange={(e) => setSearchTerm(e.target.value)}
                         className="w-full px-4 py-2 bg-gray-800 border border-gray-600 rounded-lg text-white focus:outline-none focus:border-blue-500"
                    />
               </div>

               <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
                    {/* Lista de Imports */}
                    <div className="bg-gray-800 rounded-lg p-4">
                         <h2 className="text-lg font-semibold mb-4">Todos os Imports ({allImports.length})</h2>
                         <div className="max-h-96 overflow-y-auto">
                              {allImports.map((imp, index) => (
                                   <div
                                        key={index}
                                        onClick={() => handleImportClick(imp)}
                                        className="p-2 hover:bg-gray-700 cursor-pointer rounded border-b border-gray-600 last:border-b-0"
                                   >
                                        <div className="font-mono text-sm text-blue-400">{imp}</div>
                                   </div>
                              ))}
                         </div>
                    </div>

                    {/* Lista de Classes */}
                    <div className="bg-gray-800 rounded-lg p-4">
                         <h2 className="text-lg font-semibold mb-4">Classes ({filteredClasses.length})</h2>
                         <div className="max-h-96 overflow-y-auto">
                              {filteredClasses.map((cls, index) => (
                                   <div
                                        key={index}
                                        onClick={() => handleClassClick(cls)}
                                        className={`p-3 hover:bg-gray-700 cursor-pointer rounded border-b border-gray-600 last:border-b-0 ${
                                             selectedClass?.name === cls.name ? 'bg-blue-900' : ''
                                        }`}
                                   >
                                        <div className="font-semibold text-green-400">{cls.name}</div>
                                        <div className="text-sm text-gray-400">{cls.packageName || 'default package'}</div>
                                        <div className="text-xs text-gray-500 mt-1">{cls.imports.length} imports</div>
                                   </div>
                              ))}
                         </div>
                    </div>
               </div>

               {/* Detalhes da Classe Selecionada */}
               {selectedClass && (
                    <div className="mt-6 bg-gray-800 rounded-lg p-4">
                         <h2 className="text-lg font-semibold mb-4">
                              Detalhes: {selectedClass.name}
                         </h2>
                         <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                              <div>
                                   <h3 className="font-medium text-gray-300 mb-2">Informações</h3>
                                   <div className="space-y-1 text-sm">
                                        <div><span className="text-gray-400">Package:</span> {selectedClass.packageName || 'default'}</div>
                                        <div><span className="text-gray-400">Arquivo:</span> {selectedClass.filePath}</div>
                                        <div><span className="text-gray-400">Métodos:</span> {selectedClass.methods.length}</div>
                                        <div><span className="text-gray-400">Fields:</span> {selectedClass.fields.length}</div>
                                   </div>
                              </div>
                              <div>
                                   <h3 className="font-medium text-gray-300 mb-2">Imports ({selectedClass.imports.length})</h3>
                                   <div className="max-h-40 overflow-y-auto">
                                        {selectedClass.imports.map((imp, idx) => (
                                             <div
                                                  key={idx}
                                                  onClick={() => handleImportClick(imp)}
                                                  className="text-xs font-mono text-blue-400 hover:text-blue-300 cursor-pointer p-1 hover:bg-gray-700 rounded"
                                             >
                                                  {imp}
                                             </div>
                                        ))}
                                   </div>
                              </div>
                         </div>
                    </div>
               )}

               {/* Botão para nova análise */}
               <div className="mt-6 text-center">
                    <button
                         onClick={() => {
                              setAnalysisData(null);
                              setSelectedClass(null);
                              setSearchTerm("");
                         }}
                         className="px-4 py-2 bg-gray-700 hover:bg-gray-600 text-white rounded-lg"
                    >
                         Analisar Outro Projeto
                    </button>
               </div>
          </div>
     );
};

export default ImportInput