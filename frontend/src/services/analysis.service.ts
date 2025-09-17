export interface ClassInfo {
     name: string;
     packageName: string | null;
     filePath: string;
     methods: MethodInfo[];
     fields: FieldInfo[];
     imports: string[];
     modifiers: string[];
     linesOfCode: number | null;
     superclass: string | null;
     interfaces: string[];
}

export interface MethodInfo {
     name: string;
     returnType: string | null;
     parameters: ParameterInfo[];
     modifiers: string[];
     linesOfCode: number | null;
}

export interface ParameterInfo {
     name: string;
     type: string | null;
}

export interface FieldInfo {
     name: string;
     type: string | null;
     modifiers: string[];
}

type Any = [
     {
          any:string,
     }
]     


export interface AnalysisResponse {
     success: boolean;
     message: string;
     data: {
          projectPath: string;
          projectStats: {
               totalFiles: number;
               codeFiles: number;
               totalLines: number;
               codeLines: number;
          };
          analysisResult: {
               classes: ClassInfo[];
               totalFiles: number;
               successfulFiles: number;
               errors: Any[];
               metrics: {
                    totalClasses: number;
                    totalMethods: number;
                    totalFields: number;
                    totalImports: number;
                    averageMethodsPerClass: number;
                    averageFieldsPerClass: number;
                    packageDistribution: Record<string, number>;
               };
               relationships: Any;
          };
     };
}

export class AnalysisService {
     private readonly baseUrl = "http://localhost:8080";

     async analyzeProject(projectPath: string): Promise<AnalysisResponse> {
          const url = new URL("/api/analyze", this.baseUrl);
          url.searchParams.set("path", projectPath);
          const response = await fetch(url.toString(), {
               method: "GET",
               headers: {
                    "Content-Type": "application/json",
               },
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
