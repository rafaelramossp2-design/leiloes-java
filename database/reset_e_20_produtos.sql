-- Remove todos os produtos e insere 20 novos registros de exemplo.
-- Execute no MySQL Workbench ou: mysql -u root -p leiloes < reset_e_20_produtos.sql

USE leiloes;

TRUNCATE TABLE produtos;

INSERT INTO produtos (nome, valor, status) VALUES
('Quadro arte moderna', 850, 'A Venda'),
('Relógio de bolso antigo', 1200, 'A Venda'),
('Colecionável action figure', 320, 'A Venda'),
('Violão acústico usado', 2100, 'A Venda'),
('Notebook seminovo', 2800, 'A Venda'),
('Câmera fotográfica DSLR', 1950, 'A Venda'),
('Livro raro primeira edição', 450, 'A Venda'),
('Tapete persa pequeno', 3400, 'A Venda'),
('Cofre de ferro vintage', 680, 'A Venda'),
('Bicicleta urbana', 890, 'A Venda'),
('Console de videogame', 1650, 'A Venda'),
('Joias prata 925', 2200, 'A Venda'),
('Mesa de centro madeira', 750, 'A Venda'),
('Vitrola retrô', 980, 'A Venda'),
('Escultura em bronze', 4100, 'A Venda'),
('Kit ferramentas profissional', 540, 'A Venda'),
('Bolsa de couro legítimo', 420, 'A Venda'),
('Drone com câmera', 1350, 'A Venda'),
('Garrafa vinho reserva', 280, 'A Venda'),
('Pintura a óleo assinada', 5600, 'A Venda');
