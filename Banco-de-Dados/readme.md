# 🛒 TechStore — Consultas, Stored Procedures e Views (MySQL)

Atividade individual de banco de dados usando o schema **`loja_tech`** no MySQL Workbench.

## 📦 O que tem aqui

| Parte | Conteúdo |
|---|---|
| 1 | 10 consultas SQL (nível muito fácil) |
| 2 | 5 Stored Procedures (sem parâmetro, `IN`, `IN` + `OUT`) |
| 3 | 5 exemplos de situações onde **View** é melhor que Stored Procedure |

Arquivos:

- [`criar_banco_loja_tech.sql`](./criar_banco_loja_tech.sql): cria o banco, as 6 tabelas e a carga inicial (rodar primeiro)
- [`atividade_stored_procedures.sql`](./atividade_stored_procedures.sql): consultas, procedures e views

## 🚀 Como executar

1. Abra o MySQL Workbench e rode `criar_banco_loja_tech.sql`. Atenção: ele faz `DROP DATABASE IF EXISTS`, apaga o `loja_tech` anterior.
2. Abra `atividade_stored_procedures.sql`.
3. Execute tudo (⚡) ou bloco por bloco.
4. Teste as procedures com os `CALL` no fim da Parte 2.

## ⚙️ Boas práticas aplicadas

- `DROP PROCEDURE IF EXISTS` antes de cada `CREATE`
- `DELIMITER //` para criar o corpo da procedure
- Prefixo `p_` em todos os parâmetros
- Parâmetros `IN` para entrada e `OUT` para devolver valor
- Variáveis locais com prefixo `v_` e `DECLARE` no início do bloco
- Validação de entradas (`NULL`, vazio, registro inexistente)
- Registro das operações na tabela `log_operacoes` (auditoria)
- Sem `SELECT *` dentro das procedures

## 🧩 Stored Procedures

| Procedure | Tipo | Faz o quê |
|---|---|---|
| `listar_categorias_ativas()` | sem parâmetro | Lista categorias ativas em ordem alfabética |
| `buscar_pedidos_por_status(p_status)` | `IN` | Filtra pedidos pelo status |
| `inserir_categoria(p_nome, p_descricao)` | `IN` | Valida nome e duplicidade, insere categoria e grava no `log_operacoes` |
| `atualizar_telefone_cliente(p_id_cliente, p_telefone)` | `IN` | Valida telefone e cliente, atualiza e grava no `log_operacoes` |
| `contar_produtos_categoria(p_id_categoria, OUT p_total)` | `IN` + `OUT` | Conta produtos da categoria |

## 👁️ Views x Stored Procedures

**Regra simples:** se é só *ler* dados, sem parâmetro, e você quer usar como tabela (`WHERE`, `JOIN`, `ORDER BY`) → **View**.
Se precisa receber parâmetro, inserir/atualizar, ou ter lógica (`IF`, `LOOP`, `OUT`) → **Stored Procedure**.

| # | View | Situação | Por que View |
|---|---|---|---|
| 1 | `v_catalogo_produtos` | Vitrine do site com produto + categoria | JOIN fixo, só leitura, pode filtrar depois |
| 2 | `v_pedidos_clientes` | Relatório de atendimento com nome do cliente | Evita repetir o JOIN em toda consulta |
| 3 | `v_resumo_cliente` | Dashboard: qtd de pedidos e total gasto por cliente (sem cancelados) | Agregação pronta, o BI consulta como tabela |
| 4 | `v_estoque_baixo` | Alerta de reposição: `estoque <= estoque_minimo` | Regra de negócio central e sempre atualizada |
| 5 | `v_clientes_publico` | Time externo vê só id e nome, sem e-mail, CPF e telefone | Segurança: esconde colunas sensíveis |