const { contextBridge, ipcRenderer } = require('electron');

// Expõe APIs específicas para o renderer process
contextBridge.exposeInMainWorld('electronAPI', {
  // Função para abrir seletor de diretório
  openDirectory: () => ipcRenderer.invoke('dialog:openDirectory')
});