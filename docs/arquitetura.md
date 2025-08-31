# CodeMapper — Architecture Guideline (Backend)
> **Descrição:** Fonte CANÔNICA das decisões de arquitetura do backend. Use em todas as sessões do Claude. Atualize apenas quando houver mudança estrutural. Não armazene segredos.

## Stack & Módulos
- Stack: Kotlin + Ktor (Engine: CIO), ANTLR4 (Java primeiro; Kotlin depois), Coroutines, kotlinx.serialization.
- Módulos alvo:
  - :api      → rotas Ktor (/api/analyze) e DTOs
  - :analysis → parsing (ANTLR), visitors e agregação (ClassInfo/MethodInfo/FieldInfo…)
  - :fs       → scanner de diretórios/arquivos, filtros e métricas (LOC simples)
  - :core     → utilidades (config, erros, logging)

## Pipeline Determinístico
0) Request Handling → valida params; responde JSON  
1) Validation      → checa path/permissões/diretório  
2) Discovery       → encontra .java (fase 1), .kt (fase 2); ignora build/, out/, .git/, .gradle/, node_modules/  
3) Parsing (ANTLR) → AST real (evitar regex simplista no core)  
4) Relationship    → imports/extends/params/fields → grafo  
5) Response        → JSON: metadata, classes, relationships, insights (opcional)

## Estado Atual (snapshot de trabalho)
- Stage 0/1/2: OK com melhorias (validação robusta; LOC/contagens)
- Stage 3: **PRIORITÁRIO** — usar visitor ANTLR (Java9*) no lugar do coletor regex
- Stage 4: Planejado — índice de classes, resolução de imports, edges por tipo

## ANTLR4 (essencial)
- Gramática em `src/main/antlr/`
- `generateGrammarSource` gera `build/generated-src/antlr/main`
- Fluxo: Lexer → Parser → BaseVisitor → extrair classes/métodos/props/imports

## API /api/analyze (alvo)
GET `/api/analyze?path=<abs_path>`  
Response (exemplo):
{
  "success": true,
  "metadata": { "projectPath": "...", "filesAnalyzed": 123, "classesFound": 89, "languagesDetected": ["java"] },
  "classes": [ { "name": "...", "package": "...", "methods": [...], "fields": [...], "imports": [...] } ],
  "relationships": [ { "from": "...", "to": "...", "type": "DEPENDENCY" } ]
}

## Roadmap Curto Prazo
- P0: Corrigir Visitor Java (ANTLR) e remover coletor regex do core
- P1: LOC/contagens no Discovery; progresso por arquivo
- P2: Índice de classes → resolução de import → grafo básico
