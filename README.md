# CodeMapper - Engenharia Reversa Inteligente

## 📌 Visão Geral
O CodeMapper é uma ferramenta para análise e mapeamento inteligente de codebases,
com recursos de:
- **Scanner de Projeto**: analisa relações entre classes e módulos.
- **Detector de Duplicação**: identifica e compara códigos semelhantes.
- **Gerador de Diagramas**: cria UML, fluxogramas e gráficos de dependência.
- **Documentação Viva**: gera documentação atualizada com base no código real.

## 🏗️ Arquitetura Geral
```
┌─────────────────────────────────────┐
│         React Frontend              │ ← UI rica (D3.js, React Flow)
│  (roda dentro do Tauri webview)     │
├─────────────────────────────────────┤
│         Tauri Bridge                │ ← IPC/HTTP local
├─────────────────────────────────────┤
│      Kotlin + Ktor Backend          │ ← Parser + análise
│   (processo separado, API local)    │
└─────────────────────────────────────┘
```
## 🏗️ Arquitetura Scanner ( Deterministica + Hibrida)
```
┌─────────────────────────────────┐
│    Camada IA (Opcional)         │ ← Insights, explicações
├─────────────────────────────────┤
│    Engine Determinística        │ ← Estrutura, relações  
├─────────────────────────────────┤
│    File System                  │ ← Código fonte
└─────────────────────────────────┘
```
## 📂 Estrutura de Diretorios 
```
codemapper/
├── engine/                ← Kotlin determinístico
│   ├── parser/            
│   ├── analyzer/          
│   └── metrics/           
├── ai-layer/              ← IA opcional
│   ├── insights/          
│   ├── explanations/      
│   └── documentation/    
└── frontend/              ← React
    ├── structure-view/    ← Sempre disponível
    └── insights-view/     ← Só se IA enabled

```
## 🖥️ Stack
- **Backend**: Kotlin (engine de análise)
- **Frontend**: React + Tauri
- **UI/UX**: Figma
- **Diagramas**: Draw.io (arquivos em `/docs`)

## 🚀 Como Rodar
```bash
# Clonar repositório
git clone https://github.com/Matheus-Leonor/codemapper.git
cd codemapper

# Rodar backend
cd backend
./gradlew run

# Rodar frontend
cd frontend
npm install
npm run tauri dev
