import { GitHubRepo } from '../types/github';

const GITHUB_USERNAME = import.meta.env.VITE_GITHUB_USERNAME || 'octocat';
const GITHUB_PAT = import.meta.env.VITE_GITHUB_PAT;

export async function fetchGitHubRepos(): Promise<GitHubRepo[]> {
  const headers: HeadersInit = {
    'Accept': 'application/vnd.github.v3+json',
  };

  if (GITHUB_PAT) {
    headers['Authorization'] = `Bearer ${GITHUB_PAT}`;
  }

  const response = await fetch(
    `https://api.github.com/users/${GITHUB_USERNAME}/repos?sort=updated&per_page=100`,
    { headers }
  );

  if (!response.ok) {
    if (response.status === 401) {
      throw new Error('Token de autenticação inválido. Verifique VITE_GITHUB_PAT.');
    }
    if (response.status === 404) {
      throw new Error(`Usuário '${GITHUB_USERNAME}' não encontrado.`);
    }
    throw new Error(`Erro na API do GitHub: ${response.status}`);
  }

  const data = await response.json();
  return data;
}
