import { useState, useEffect } from 'react';
import { ArrowLeft, AlertCircle } from 'lucide-react';
import { fetchGitHubRepos } from '../services/github';
import { GitHubRepo } from '../types/github';
import ProjectCard from '../components/ProjectCard';
import LoadingSpinner from '../components/LoadingSpinner';

interface ProjectsProps {
  onNavigateToHome: () => void;
}

function Projects({ onNavigateToHome }: ProjectsProps) {
  const [repos, setRepos] = useState<GitHubRepo[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    loadRepos();
  }, []);

  const loadRepos = async () => {
    try {
      setLoading(true);
      setError(null);
      const data = await fetchGitHubRepos();
      setRepos(data);
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Erro ao carregar repositórios');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen">
      <header className="bg-slate-800 border-b border-slate-700 sticky top-0 z-10">
        <div className="max-w-7xl mx-auto px-4 py-4 flex items-center gap-4">
          <button
            onClick={onNavigateToHome}
            className="text-white hover:text-slate-300 transition-colors flex items-center gap-2"
          >
            <ArrowLeft className="w-5 h-5" />
            Voltar
          </button>
          <h1 className="text-2xl font-bold text-white">Meus Repositórios</h1>
        </div>
      </header>

      <main className="max-w-7xl mx-auto px-4 py-8">
        {loading && (
          <div className="flex justify-center items-center py-20">
            <LoadingSpinner />
          </div>
        )}

        {error && (
          <div className="bg-red-50 border border-red-200 rounded-xl p-6 flex items-start gap-3">
            <AlertCircle className="w-6 h-6 text-red-600 flex-shrink-0 mt-0.5" />
            <div>
              <h3 className="font-semibold text-red-900 mb-1">Erro ao carregar projetos</h3>
              <p className="text-red-700">{error}</p>
              <button
                onClick={loadRepos}
                className="mt-3 text-sm font-medium text-red-600 hover:text-red-800 underline"
              >
                Tentar novamente
              </button>
            </div>
          </div>
        )}

        {!loading && !error && repos.length === 0 && (
          <div className="text-center py-20">
            <p className="text-slate-400 text-lg">Nenhum repositório encontrado</p>
          </div>
        )}

        {!loading && !error && repos.length > 0 && (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {repos.map((repo) => (
              <ProjectCard key={repo.id} repo={repo} />
            ))}
          </div>
        )}
      </main>
    </div>
  );
}

export default Projects;
