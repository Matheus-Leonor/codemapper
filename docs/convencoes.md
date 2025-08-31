# CodeMapper — Conventions (Editable)
> **Descrição:** Documento VIVO. Ajuste preferências de estilo, nomes e padrões de resposta. O wrapper sempre envia este arquivo ao Claude.

## Linguagem & Nomes
- Identificadores em inglês (ASCII).
- Tipos: PascalCase; membros: camelCase; consts: UPPER_SNAKE_CASE.

## DSL (keywords mínimas)
`when`, `if`, `then`, `else`, `task`, `flow`, `action`, `rule`

## Modelos de Saída (DTOs)
- `ClassInfo(name, packageName, filePath, methods[], fields[], imports[], modifiers[], linesOfCode?)`
- `MethodInfo(name, returnType?, parameters[])`
- `ParameterInfo(name, type?)`
- `FieldInfo(name, type?, modifiers[])`

## Scanner
- Ignorar: `build/`, `out/`, `.git/`, `.gradle/`, `node_modules/`
- Extensões alvo: `.java` (fase 1), `.kt` (fase 2)

## Erros
- Mensagens claras; sem stacktrace bruto para o cliente.

## Área livre (edite à vontade)
- …
