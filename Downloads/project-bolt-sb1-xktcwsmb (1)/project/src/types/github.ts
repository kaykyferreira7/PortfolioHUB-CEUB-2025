export interface GitHubRepo {
  id: number;
  name: string;
  full_name: string;
  description: string | null;
  html_url: string;
  updated_at: string;
  created_at: string;
  language: string | null;
  stargazers_count: number;
  forks_count: number;
  private: boolean;
}
