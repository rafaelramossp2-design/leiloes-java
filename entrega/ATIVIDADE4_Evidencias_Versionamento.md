# Atividade 4 — Evidências de versionamento (Git)

**Aluno:** _preencher_  
**Curso / Disciplina:** _preencher_  
**Data:** 20/03/2026  

---

## 1. Repositório remoto (Rafael)

**Link do repositório no GitHub:**  
https://github.com/rafaelramossp2-design/leiloes-java  

> _Instrução para entrega:_ após o `git push`, insira aqui uma **captura de tela** da página inicial do repositório no navegador.

---

## 2. Ramificação `melhorias`

Foi utilizada uma branch separada da principal (`master` / `main`) para registrar as melhorias da atividade.

**Comandos típicos utilizados:**

```text
git checkout -b melhorias
git add .
git status
git commit -m "mensagem descrevendo a funcionalidade"
git push -u origin melhorias
```

> _Evidência:_ **print** da página **Branches** do GitHub mostrando a branch `melhorias`.

---

## 3. Commits da branch `melhorias` (atividade — vendas e listagens)

Cada funcionalidade foi registrada em um commit próprio, na ordem abaixo:

| # | Hash   | Data       | Mensagem do commit |
|---|--------|------------|--------------------|
| 1 | 49e1247 | 2026-03-20 | feat: ProdutosDAO — método venderProduto (atualiza status para Vendido) |
| 2 | 2cd8759 | 2026-03-20 | feat: ProdutosDAO — listarProdutosVendidos (filtro por status Vendido) |
| 3 | 2d74290 | 2026-03-20 | feat: criada tela vendasVIEW (listagem apenas de itens vendidos) |
| 4 | 160d2cb | 2026-03-20 | feat: listagem — botão Vender produto e integração com venderProduto() |
| 5 | f20addd | 2026-03-20 | feat: listagem — botão Consultar Vendas abrindo vendasVIEW |
| 6 | 1ae2d49 | 2026-03-20 | feat: cadastro — botão Consultar Vendas abrindo vendasVIEW |
| 7 | f44b148 | 2026-03-20 | chore: script SQL para limpar produtos e inserir 20 exemplos |

> _Evidência:_ **print** da aba **Commits** no GitHub (ou do histórico no GitHub Desktop / `git log --oneline --graph`).

**Saída local do comando** `git log melhorias --oneline -10` _(cole aqui após executar no seu PC):_

```text
f44b148 chore: script SQL para limpar produtos e inserir 20 exemplos
1ae2d49 feat: cadastro — botão Consultar Vendas abrindo vendasVIEW
f20addd feat: listagem — botão Consultar Vendas abrindo vendasVIEW
160d2cb feat: listagem — botão Vender produto e integração com venderProduto()
2d74290 feat: criada tela vendasVIEW (listagem apenas de itens vendidos)
2cd8759 feat: ProdutosDAO — listarProdutosVendidos (filtro por status Vendido)
49e1247 feat: ProdutosDAO — método venderProduto (atualiza status para Vendido)
```

---

## 4. Mesclagem (`merge`) com a branch principal

Após implementar e testar, a branch `melhorias` foi mesclada na principal.

**Commit de merge no repositório local:**

| Hash    | Data       | Mensagem |
|---------|------------|----------|
| 4f17ef7 | 2026-03-20 | Merge branch 'melhorias' into master |

**Comando utilizado (exemplo):**

```text
git checkout master
git merge --no-ff melhorias -m "Merge branch 'melhorias' into master"
```

**Alternativa no GitHub:** após `git push -u origin melhorias`, usar **Compare & pull request** → **Create pull request** → **Merge pull request**.

> _Evidência:_ **print** do Pull Request merged ou do histórico com o commit de merge visível.

---

## 5. Histórico recente completo (referência)

```text
4f17ef7 | 2026-03-20 | Merge branch 'melhorias' into master
f44b148 | 2026-03-20 | chore: script SQL para limpar produtos e inserir 20 exemplos
1ae2d49 | 2026-03-20 | feat: cadastro — botão Consultar Vendas abrindo vendasVIEW
f20addd | 2026-03-20 | feat: listagem — botão Consultar Vendas abrindo vendasVIEW
160d2cb | 2026-03-20 | feat: listagem — botão Vender produto e integração com venderProduto()
2d74290 | 2026-03-20 | feat: criada tela vendasVIEW (listagem apenas de itens vendidos)
2cd8759 | 2026-03-20 | feat: ProdutosDAO — listarProdutosVendidos (filtro por status Vendido)
49e1247 | 2026-03-20 | feat: ProdutosDAO — método venderProduto (atualiza status para Vendido)
```

---

## 6. Observação sobre permissão no GitHub

Se o `git push` retornar **403 Permission denied**, é necessário ser **colaborador** do repositório `rafaelramossp2-design/leiloes-java` ou enviar as alterações via **fork** + Pull Request.

---

## Como gerar o PDF deste documento

1. Abra este arquivo no **Word** ou **LibreOffice Writer** (importar Markdown se precisar) e use **Salvar como PDF**.  
2. Ou abra o arquivo **`ATIVIDADE4_Evidencias_Versionamento.html`** (mesma pasta) no Chrome/Edge e use **Imprimir → Salvar como PDF**.
