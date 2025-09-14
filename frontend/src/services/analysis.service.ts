export interface AnalysisResponse {
     success: boolean;
     metadata?: {
          projectPath: string;
          analysisTimeMs: number;
          filesAnalyzed: number;
          classesFound: number;
          languagesDetected: string[];
     };
     // Adicione outros campos conforme ProjectAnalysisResult
}

export class AnalysisService {
     private readonly  baseUrl = 'http://localhost:8080';

     async analyzeProject(projectPath: string): Promise<AnalysisResponse> {
          const url = new URL('/api/analyze', this.baseUrl);
          url.searchParams.set('path', projectPath);
          const response = await fetch(url.toString(), {
               method: 'GET',
               headers: {
                    'Content-Type': 'application/json'
               }
          });

          if (!response.ok) {
               const errorText = await response.text();
               throw new Error(errorText || `HTTP ${response.status}`);
          }

          return response.json();
     }
}
// Instância singleton
export const analysisService = new AnalysisService();