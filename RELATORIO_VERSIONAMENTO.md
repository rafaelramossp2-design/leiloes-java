# Relatório — evidências de versionamento (Leilões)

> **Entrega:** converta este arquivo para **PDF** ou **DOCX** no Word/LibreOffice e insira as **capturas de tela** nos espaços indicados.  
> **Link do repositório remoto (GitHub):** _cole aqui após o `git push`_

---

## 1. Comandos utilizados (Git)

Os comandos abaixo foram usados para inicializar o repositório e registrar commits. **Copie do seu terminal** o histórico real se tiver comandos adicionais (ex.: `git remote`, `git push`).

```text
cd Desktop\SENAC\leiloes-java
git init
git config user.name "Seu Nome"
git config user.email "seu.email@exemplo.com"

git add .
git status
git commit -m "mensagem do commit"
git log --oneline
```

Após criar o repositório no GitHub:

```text
git remote add origin https://github.com/USUARIO/REPOSITORIO.git
git branch -M main
git push -u origin main
```

### Saída do `git log --oneline` (exemplo do ambiente de desenvolvimento)

```text
ec670a1 docs: atualiza exemplo de git log no relatório
f6223f1 Correção de bug em UiTheme (botões sem cor no look-and-feel Nimbus)
96bcc07 docs: README e relatório de versionamento; remove forms NetBeans desatualizados
c35c73a feat: tela principal cadastroVIEW, salvar produto e mensagens de sucesso/erro
17ecd88 feat: listagem de produtos na tabela com dados do MySQL
e5463d7 style: tema visual (cores, fontes e bordas) para telas Swing
a3b2452 feat: DTO, conexão MySQL e DAO (cadastro e listagem no banco)
8ecbc6c Config: projeto NetBeans, script MySQL leiloes e driver JDBC no classpath
```

Após novos commits no seu PC, atualize esta lista (rode `git log --oneline` de novo).

---

## 2. Capturas de tela do repositório remoto (GitHub)

### 2.1 Tela inicial do repositório

_(insira print da página principal do repositório no GitHub)_

### 2.2 Ramificações (branches)

_(print da página **Branches** ou da lista de branches no GitHub)_

### 2.3 Histórico de commits

_(print da aba **Commits** ou do histórico no GitHub Desktop / site)_

---

## 3. Resumo do que foi implementado (referência)

| Commit (mensagem) | Conteúdo |
|-------------------|----------|
| Config: projeto NetBeans, script MySQL leiloes e driver JDBC no classpath | `database/leiloes.sql`, `lib/mysql-connector-j-8.4.0.jar`, configuração Ant/NetBeans |
| feat: DTO, conexão MySQL e DAO (cadastro e listagem no banco) | `ProdutosDTO`, `conectaDAO`, `ProdutosDAO` |
| style: tema visual (cores, fontes e bordas) para telas Swing | `UiTheme.java` |
| feat: listagem de produtos na tabela com dados do MySQL | `listagemVIEW.java` |
| feat: tela principal cadastroVIEW, salvar produto e mensagens de sucesso/erro | `cadastroVIEW.java` (tela principal e fluxo de salvar) |
| docs: README e relatório… | `README.md`, `RELATORIO_VERSIONAMENTO.md`, remoção de `.form` desatualizados |
| Correção de bug em UiTheme… | `setOpaque(true)` nos botões para o Nimbus respeitar as cores |

---

## 4. Testes manuais sugeridos (para o relatório)

1. Executar o projeto no NetBeans e confirmar que a **primeira tela** é o **cadastro**.
2. Cadastrar produto com nome e valor válidos → mensagem de **sucesso**.
3. Cadastrar com valor inválido → mensagem de **aviso**.
4. Abrir **Listar produtos** e conferir linhas na tabela; usar **Atualizar listagem** após novos cadastros.
5. Fechar a janela de listagem e verificar que o **cadastro** continua aberto.

---

## 5. Observação sobre o banco de dados

O arquivo `database/leiloes.sql` deve ser executado no MySQL antes dos testes. Sem o banco `leiloes` e a tabela `produtos`, o salvamento retornará falha e será exibida mensagem de erro.
