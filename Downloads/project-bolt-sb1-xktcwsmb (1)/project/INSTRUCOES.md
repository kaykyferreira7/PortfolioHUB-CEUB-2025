# PortfolioHUB - Instruções de Execução

## Descrição do Projeto

PortfolioHUB é um aplicativo web que demonstra integração com a API do GitHub para exibir repositórios de usuários. O projeto implementa:

- **Simulação de Login OAuth**: Página inicial com botão "Login com GitHub"
- **Integração com API**: Chamada GET à API REST do GitHub (`/users/:username/repos`)
- **Segurança**: Uso de variáveis de ambiente para autenticação via Bearer Token
- **Exibição de Dados**: Lista repositórios com nome, descrição e data de atualização

## Arquitetura Modular

```
src/
├── components/          # Componentes reutilizáveis
│   ├── ProjectCard.tsx  # Card de exibição de repositório
│   └── LoadingSpinner.tsx # Indicador de carregamento
├── pages/              # Páginas da aplicação
│   ├── Home.tsx        # Página inicial com botão OAuth
│   └── Projects.tsx    # Página de listagem de projetos
├── services/           # Serviços de integração
│   └── github.ts       # Cliente da API do GitHub
├── types/              # Definições de tipos TypeScript
│   └── github.ts       # Tipos para dados do GitHub
└── App.tsx            # Componente principal
```

## Pré-requisitos

- Node.js (versão 18 ou superior)
- npm ou yarn
- Token de Acesso Pessoal do GitHub (opcional, mas recomendado)

## Configuração

### 1. Instalar Dependências

```bash
npm install
```

### 2. Configurar Variáveis de Ambiente

Crie um arquivo `.env` na raiz do projeto:

```bash
cp .env.example .env
```

Edite o arquivo `.env` e adicione suas credenciais:

```env
VITE_GITHUB_USERNAME=seu_usuario_github
VITE_GITHUB_PAT=seu_token_pessoal_github
```

### 3. Obter Token do GitHub (GITHUB_PAT)

1. Acesse: https://github.com/settings/tokens
2. Clique em "Generate new token" > "Generate new token (classic)"
3. Dê um nome descritivo (ex: "PortfolioHUB Demo")
4. Selecione o escopo: `public_repo` (ou `repo` para repositórios privados)
5. Clique em "Generate token"
6. Copie o token e adicione ao arquivo `.env`

**Importante**: O token aumenta o limite de requisições da API de 60 para 5000 por hora.

## Executar o Projeto

### Modo Desenvolvimento

```bash
npm run dev
```

O aplicativo estará disponível em: `http://localhost:5173`

### Build para Produção

```bash
npm run build
```

### Visualizar Build de Produção

```bash
npm run preview
```

## Como Usar

1. **Página Inicial**: Ao acessar a aplicação, você verá a página inicial com o botão "Login com GitHub"
2. **Navegar para Projetos**: Clique no botão para acessar a rota `/projetos`
3. **Visualizar Repositórios**: A aplicação fará uma chamada à API do GitHub e exibirá:
   - Nome do projeto
   - Descrição
   - Data da última atualização
   - Estrelas e forks
   - Linguagem de programação

## Requisitos Atendidos

### 1. Simulação de Login OAuth
- ✅ Página inicial (/) com botão "Login com GitHub"
- ✅ Interface visualmente atraente e profissional

### 2. Integração com API (Implementação)
- ✅ Rota `/projetos` funcional
- ✅ Chamada GET à API REST do GitHub
- ✅ Endpoint: `https://api.github.com/users/:username/repos`
- ✅ Usuário configurável via variável de ambiente

### 3. Segurança e Exibição
- ✅ Uso de Variável de Ambiente (VITE_GITHUB_PAT)
- ✅ Autenticação via Bearer Token
- ✅ Exibição de: Nome, Descrição e Data de Atualização
- ✅ Informações adicionais: Estrelas, Forks e Linguagem

## Segurança

- ✅ Token armazenado em variável de ambiente (não commitado)
- ✅ Uso de Bearer Token para autenticação
- ✅ Validação de erros da API
- ✅ Tratamento de casos de erro (token inválido, usuário não encontrado)

## Tecnologias Utilizadas

- **React 18**: Framework JavaScript para UI
- **TypeScript**: Tipagem estática
- **Vite**: Build tool rápida e moderna
- **Tailwind CSS**: Framework CSS utility-first
- **Lucide React**: Biblioteca de ícones
- **GitHub REST API**: API para buscar repositórios

## Estrutura de Dados

A aplicação consome a API do GitHub e processa os seguintes campos:

```typescript
interface GitHubRepo {
  id: number;
  name: string;
  description: string | null;
  html_url: string;
  updated_at: string;
  language: string | null;
  stargazers_count: number;
  forks_count: number;
}
```

## Tratamento de Erros

- Token inválido ou expirado
- Usuário do GitHub não encontrado
- Limite de requisições excedido
- Problemas de rede

## Demonstração para o Professor

Este projeto demonstra:

1. **Gestão de Usuários**: Simulação de OAuth com GitHub
2. **Integração com API**: Implementação completa de chamadas REST
3. **Segurança**: Uso adequado de variáveis de ambiente e Bearer Token
4. **Uso de Ferramentas Colaborativas**: Desenvolvimento com Vite + React (moderno)
5. **Código Modular**: Separação clara de responsabilidades
6. **Boas Práticas**: TypeScript, tratamento de erros, UI responsiva

## Suporte

Para dúvidas ou problemas:
- Verifique se o token do GitHub está configurado corretamente
- Confirme que o usuário existe no GitHub
- Verifique o console do navegador para mensagens de erro
- Certifique-se de que todas as dependências foram instaladas
