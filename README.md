# Leilões — projeto NetBeans (Java Swing + MySQL)

## Requisitos

- JDK compatível com o projeto (NetBeans 29 costuma usar JDK 21+).
- MySQL 8 em execução.
- Apache NetBeans (projeto Ant).

## Banco de dados

1. Abra o MySQL Workbench ou o cliente `mysql`.
2. Execute o script em `database/leiloes.sql` (cria o banco `leiloes` e a tabela `produtos`).
3. Ajuste usuário e senha em `src/conectaDAO.java` se não for `root` sem senha.

## Driver JDBC

O arquivo `lib/mysql-connector-j-8.4.0.jar` já está referenciado em **Propriedades do projeto → Bibliotecas → Classpath** (`nbproject/project.properties`).

## Executar no NetBeans

1. **Arquivo → Abrir projeto** e selecione esta pasta.
2. Confirme a classe principal: **cadastroVIEW** (Propriedades → Executar).
3. **Executar projeto** (F6).

Fluxo: abre a **cadastroVIEW** (tela principal) → **Salvar produto** grava no banco → **Listar produtos** abre a listagem (fechar a listagem não encerra o cadastro).

## Git

O repositório local contém commits descritos no arquivo `RELATORIO_VERSIONAMENTO.md`. Para publicar no GitHub, crie um repositório vazio e:

```bash
git remote add origin https://github.com/SEU_USUARIO/SEU_REPO.git
git branch -M main
git push -u origin main
```

Substitua o link na entrega do relatório.
