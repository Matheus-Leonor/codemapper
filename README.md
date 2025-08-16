# CodeMapper - Engenharia Reversa Inteligente

## 📌 Visão Geral
O CodeMapper é uma ferramenta para análise e mapeamento inteligente de codebases,
com recursos de:
- **Scanner de Projeto**: analisa relações entre classes e módulos.
- **Detector de Duplicação**: identifica e compara códigos semelhantes.
- **Gerador de Diagramas**: cria UML, fluxogramas e gráficos de dependência.
- **Documentação Viva**: gera documentação atualizada com base no código real.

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
