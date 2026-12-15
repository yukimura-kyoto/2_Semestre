USE loja_tech;

SELECT nome, email FROM clientes;

SELECT nome, preco FROM produtos WHERE preco < 500.00;

SELECT * FROM pedidos WHERE status = 'pendente';

SELECT nome, preco FROM produtos ORDER BY preco DESC;

SELECT id_produto, nome, preco FROM produtos WHERE nome LIKE '%Monitor%';

SELECT nome, estoque FROM produtos
WHERE id_categoria = 3 AND estoque > 40;

SELECT COUNT(*) AS total_clientes FROM clientes;

SELECT SUM(valor_total) AS faturamento_bruto FROM pedidos;

SELECT p.nome AS produto, c.nome AS categoria
FROM produtos p
INNER JOIN categorias c ON c.id_categoria = p.id_categoria;

SELECT pe.id_pedido, pe.status, pe.valor_total
FROM pedidos pe
INNER JOIN clientes cl ON cl.id_cliente = pe.id_cliente
WHERE cl.nome = 'Ana Silva';

DELIMITER //

DROP PROCEDURE IF EXISTS listar_categorias_ativas//
CREATE PROCEDURE listar_categorias_ativas()
BEGIN
    SELECT id_categoria, nome, descricao
    FROM categorias
    WHERE ativo = TRUE
    ORDER BY nome ASC;
END//

DROP PROCEDURE IF EXISTS buscar_pedidos_por_status//
CREATE PROCEDURE buscar_pedidos_por_status(
    IN p_status VARCHAR(20)
)
BEGIN
    SELECT id_pedido, id_cliente, data_pedido, valor_total
    FROM pedidos
    WHERE status = p_status;
END//

DROP PROCEDURE IF EXISTS inserir_categoria//
CREATE PROCEDURE inserir_categoria(
    IN p_nome VARCHAR(100),
    IN p_descricao TEXT
)
BEGIN
    DECLARE v_existe INT DEFAULT 0;

    IF p_nome IS NULL OR TRIM(p_nome) = '' THEN
        SELECT 'ERRO: O nome da categoria e obrigatorio.' AS mensagem;
    ELSE

        SELECT COUNT(*) INTO v_existe
        FROM categorias
        WHERE nome = TRIM(p_nome);

        IF v_existe > 0 THEN
            SELECT 'ERRO: Ja existe uma categoria com este nome.' AS mensagem;
        ELSE
            INSERT INTO categorias (nome, descricao)
            VALUES (TRIM(p_nome), p_descricao);

            INSERT INTO log_operacoes (tabela_afetada, operacao, descricao)
            VALUES ('categorias', 'INSERT',
                    CONCAT('Categoria criada: ', TRIM(p_nome)));

            SELECT CONCAT('Categoria cadastrada com sucesso! ID: ',
                          LAST_INSERT_ID()) AS mensagem;
        END IF;
    END IF;
END//

DROP PROCEDURE IF EXISTS atualizar_telefone_cliente//
CREATE PROCEDURE atualizar_telefone_cliente(
    IN p_id_cliente INT,
    IN p_telefone VARCHAR(15)
)
BEGIN
    DECLARE v_existe INT DEFAULT 0;

    IF p_telefone IS NULL OR TRIM(p_telefone) = '' THEN
        SELECT 'ERRO: O telefone e obrigatorio.' AS mensagem;
    ELSE

        SELECT COUNT(*) INTO v_existe
        FROM clientes
        WHERE id_cliente = p_id_cliente;

        IF v_existe = 0 THEN
            SELECT 'ERRO: Cliente nao encontrado.' AS mensagem;
        ELSE
            UPDATE clientes
            SET telefone = TRIM(p_telefone)
            WHERE id_cliente = p_id_cliente;

            INSERT INTO log_operacoes (tabela_afetada, operacao, descricao)
            VALUES ('clientes', 'UPDATE',
                    CONCAT('Telefone do cliente #', p_id_cliente,
                           ' alterado para ', TRIM(p_telefone)));

            SELECT 'Telefone atualizado com sucesso!' AS mensagem;
        END IF;
    END IF;
END//

DROP PROCEDURE IF EXISTS contar_produtos_categoria//
CREATE PROCEDURE contar_produtos_categoria(
    IN p_id_categoria INT,
    OUT p_total INT
)
BEGIN
    SELECT COUNT(*) INTO p_total
    FROM produtos
    WHERE id_categoria = p_id_categoria;
END//

DELIMITER ;

CALL listar_categorias_ativas();
CALL buscar_pedidos_por_status('pendente');
CALL inserir_categoria('Games', 'Consoles e acessorios');
CALL inserir_categoria('', 'Nome vazio');
CALL atualizar_telefone_cliente(1, '11999990000');
CALL atualizar_telefone_cliente(99, '11999990000');
CALL contar_produtos_categoria(3, @total);
SELECT @total AS total_produtos;

SELECT * FROM log_operacoes;

DROP VIEW IF EXISTS v_catalogo_produtos;
CREATE VIEW v_catalogo_produtos AS
SELECT p.id_produto, p.nome AS produto, p.preco, c.nome AS categoria
FROM produtos p
INNER JOIN categorias c ON c.id_categoria = p.id_categoria
WHERE p.ativo = TRUE;

DROP VIEW IF EXISTS v_pedidos_clientes;
CREATE VIEW v_pedidos_clientes AS
SELECT pe.id_pedido, cl.nome AS cliente, pe.data_pedido, pe.status, pe.valor_total
FROM pedidos pe
INNER JOIN clientes cl ON cl.id_cliente = pe.id_cliente;

DROP VIEW IF EXISTS v_resumo_cliente;
CREATE VIEW v_resumo_cliente AS
SELECT cl.id_cliente, cl.nome,
       COUNT(pe.id_pedido) AS qtd_pedidos,
       SUM(pe.valor_total) AS total_gasto
FROM clientes cl
INNER JOIN pedidos pe ON pe.id_cliente = cl.id_cliente
WHERE pe.status <> 'cancelado'
GROUP BY cl.id_cliente, cl.nome;

DROP VIEW IF EXISTS v_estoque_baixo;
CREATE VIEW v_estoque_baixo AS
SELECT id_produto, nome, estoque, estoque_minimo
FROM produtos
WHERE ativo = TRUE
  AND estoque <= estoque_minimo;

DROP VIEW IF EXISTS v_clientes_publico;
CREATE VIEW v_clientes_publico AS
SELECT id_cliente, nome
FROM clientes
WHERE ativo = TRUE;

SELECT * FROM v_catalogo_produtos WHERE preco < 500;
SELECT * FROM v_pedidos_clientes;
SELECT * FROM v_resumo_cliente ORDER BY total_gasto DESC;
SELECT * FROM v_estoque_baixo;
SELECT * FROM v_clientes_publico;