// Tipagem para o electronAPI
export interface ElectronAPI {
  openDirectory: () => Promise<string | null>;
}

declare global {
  interface Window {
    electronAPI: ElectronAPI;
  }
}