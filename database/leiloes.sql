-- Banco de dados do sistema de leilões (MySQL 8+)
-- Execute no MySQL Workbench ou: mysql -u root -p < leiloes.sql

CREATE DATABASE IF NOT EXISTS leiloes
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE leiloes;

CREATE TABLE IF NOT EXISTS produtos (
  id INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(255) NOT NULL,
  valor INT NOT NULL,
  status VARCHAR(50) NOT NULL,
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
