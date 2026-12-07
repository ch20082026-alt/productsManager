# productsManager
# Products Manager

Aplicacao front-end desenvolvida com Angular para o gerenciamento de produtos, estoque, dashboard e indicadores.

## Visao geral

O projeto atualmente possui paginas e rotas separadas para:

- Pagina inicial
- Produtos
- Dashboard
- Analytics
- Estoque

A tela de produtos apresenta resumos de:

- Total de produtos
- Total de categorias
- Total de fornecedores
- Total de clientes

> Os dados exibidos na interface sao exemplos estaticos. O projeto ainda nao possui integracao com API ou banco de dados.

## Tecnologias

- Angular 22
- TypeScript 6
- RxJS 7
- SCSS
- Vitest
- Angular CLI

## Pre-requisitos

- Node.js
- npm
- Angular CLI

O Angular CLI pode ser executado diretamente pelo projeto, sem instalacao global:

```bash
npm install
npx ng serve
```

## Instalacao

Clone o repositorio e acesse a pasta do projeto:

```bash
git clone <url-do-repositorio>
cd products_manager
```

Instale as dependencias:

```bash
npm install
```

## Executando o projeto

Inicie o servidor de desenvolvimento:

```bash
npm start
```

Ou:

```bash
npx ng serve
```

Acesse `http://localhost:4200/` no navegador.

## Rotas

| Caminho | Pagina |
| --- | --- |
| `/home` | Pagina inicial |
| `/products` | Resumo de produtos |
| `/dashboard` | Dashboard |
| `/analytics` | Pagina de analytics |
| `/stock` | Pagina de estoque |

A rota raiz `/` redireciona para `/home`. Caminhos desconhecidos tambem redirecionam para `/home`.

## Scripts disponiveis

| Comando | Descricao |
| --- | --- |
| `npm start` | Inicia o servidor de desenvolvimento |
| `npm run build` | Cria o build de producao em `dist/` |
| `npm run watch` | Gera builds continuamente em modo desenvolvimento |
| `npm test` | Executa os testes unitarios com Vitest |
| `npm run ng -- <comando>` | Executa um comando do Angular CLI |

## Testes

Execute a suite de testes unitarios:

```bash
npm test
```

## Build

Para gerar uma versao pronta para producao:

```bash
npm run build
```

Os arquivos gerados ficam no diretorio `dist/`.

## Estrutura do projeto

```text
src/
  app/
    app.routes.ts       # Configuracao das rotas
    app.ts              # Componente raiz
    app.html            # Estrutura raiz
    home/               # Pagina inicial
    products/           # Pagina de produtos
    dashboard/          # Pagina de dashboard
    analystics/         # Pagina de analytics
    stock/              # Pagina de estoque
  index.html
  main.ts
  styles.scss
public/
angular.json
package.json
tsconfig.json
```

## Desenvolvimento

Para criar novos componentes e recursos com os padroes do Angular CLI:

```bash
npx ng generate component nome-do-componente
npx ng generate service nome-do-servico
npx ng generate interface nome-da-interface
```

## Limitacoes atuais

- Os dados sao estaticos.
- Nao ha persistencia de informacoes.
- Nao existem operacoes de cadastro, edicao ou exclusao.
- As paginas de dashboard, analytics e estoque ainda contem apenas uma estrutura inicial.
