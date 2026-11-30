# Tarefas planejadas

Especificações para ajustes no projeto. 

Cada item é independente e deve
ser implementado em um novo commit feito em uma **nova branch** (ou em um **fork**) com testes e cobertura (JaCoCo
≥ 95%) mantidos.

## Como contribuir

- Crie sempre uma nova branch a partir da `main` (ex: `feature/autenticar-lembrar`) ou faça um fork.
- Não faça commits direto na `main`.
- Mantenha os testes existentes verdes e adicione testes para as novas funcionalidades.
- Siga a divisão de camadas atual: `controller` (web), `service` (negócio), `dto`,
  `exception` e `enums`.

## Tarefas

### 1. `POST /autenticar` -> parâmetro opcional `lembrar`
- Adicionar ao JSON o campo opcional `lembrar` com os valores `"Sim"` ou `"Não"` (padrão `"Não"`).
- Se `lembrar = "Sim"`, o token JWT retornado deve ter validade de **24 horas**.
- Caso contrário, manter a validade atual (10 minutos).
- Ex: `{ "usuario": "user", "senha": "senha", "lembrar": "Não" }` -> 10 minutos
- Ex: `{ "usuario": "user", "senha": "senha", "lembrar": "Sim" }` -> 24 horas

### 2. `POST /api/calcular` -> parâmetro opcional `decimais`
- Adicionar ao JSON o campo opcional `decimais`, com o número máximo de casas decimais desejado
  para o resultado retornado pela API.
- Aplicar arredondamento no `resultado` conforme esse limite.
- Ex: Requisição -> `{ "valor1": 1, "valor2": 3, "opt": 4, "decimais": 2 }` Resultado -> `{ "resultado": 0.33 }`

### 3. `CalcularRequest` -> terceiro valor opcional `valor3`
- Adicionar o campo opcional `valor3` a `CalcularRequest` (sem tornar os demais comportamentos
  incompatíveis).

### 4. Resposta opcional sem casas decimais
- Permitir que o resultado seja retornado como inteiro quando aplicável.
- Ex: Requisição -> `{ "valor1": 1, "valor2": 3, "opt": 4, "decimais": 0 }` Resultado -> `{ "resultado": 0 }` 
- Ex: Requisição -> `{ "valor1": 10, "valor2": 3, "opt": 4, "decimais": 0 }` Resultado -> `{ "resultado": 3 }`

### 5. Nova operação `5` -> potenciação
- Adicionar a operação `opt = 5`: `valor1` elevado a `valor2`.
- Retornar **erro** se `valor3` for informado na requisição.

### 6. Nova operação `6` -> raiz
- Adicionar a operação `opt = 6`: raiz de `valor1` por `valor2`.
- Retornar **erro** se `valor3` for informado na requisição.

### 7. Novo endpoint `POST /api/calcular-letras`
- Transformar as letras de uma palavra (máximo **6 caracteres**) em números, usando A=1 … Z=26.
- Retornar os números concatenados como resultado.
- Ex: `{ "palavra": "Casa" }` -> `{ "resultado": 31191 }` (C=3, A=1, S=19, A=1).

### 8. `POST /api/calcular-letras` -> parâmetro `cifra`
- Adicionar ao JSON o parâmetro `cifra` com `"Sim"` ou `"Não"` (padrão `"Não"`).
- Se `cifra = "Sim"`, deslocar cada letra **3 posições à direita** no alfabeto antes de
  calcular o número.
- Ex: `{ "palavra": "Casa", "cifra": "Sim" }` -> `{ "resultado": 64224 }` (F=6, D=4, V=22, D=4).
- Para letras próximas do fim do alfabeto retornar para o início (ex: Z -> C).

### 9. Migração para Java 21 (opcional)
- Atualizar `java.version` para `21`.
- Migrar para Spring Boot 3.x e trocar os imports `javax.*` por `jakarta.*`
  (ex: `jakarta.validation`, `jakarta.servlet`).
- Ajustar a versão do Lombok e revisar dependências incompatíveis.
- Revisar a configuração do JaCoCo/cobertura e os testes para a nova versão.
