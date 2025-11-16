import { ExternalLink, Star, GitFork, Calendar } from 'lucide-react';
import { GitHubRepo } from '../types/github';

interface ProjectCardProps {
  repo: GitHubRepo;
}

function ProjectCard({ repo }: ProjectCardProps) {
  const formatDate = (dateString: string) => {
    const date = new Date(dateString);
    return new Intl.DateTimeFormat('pt-BR', {
      day: '2-digit',
      month: '2-digit',
      year: 'numeric',
      hour: '2-digit',
      minute: '2-digit',
    }).format(date);
  };

  return (
    <div className="bg-white rounded-xl shadow-lg hover:shadow-xl transition-all duration-300 overflow-hidden border border-slate-200 flex flex-col">
      <div className="p-6 flex-1 flex flex-col">
        <div className="flex items-start justify-between gap-3 mb-3">
          <h3 className="text-xl font-bold text-slate-900 flex-1 line-clamp-2">
            {repo.name}
          </h3>
          <a
            href={repo.html_url}
            target="_blank"
            rel="noopener noreferrer"
            className="text-slate-400 hover:text-slate-600 transition-colors flex-shrink-0"
          >
            <ExternalLink className="w-5 h-5" />
          </a>
        </div>

        <p className="text-slate-600 text-sm mb-4 line-clamp-3 flex-1">
          {repo.description || 'Sem descrição disponível'}
        </p>

        <div className="space-y-3 pt-3 border-t border-slate-100">
          <div className="flex items-center gap-2 text-sm text-slate-500">
            <Calendar className="w-4 h-4" />
            <span className="font-medium">Atualizado:</span>
            <span>{formatDate(repo.updated_at)}</span>
          </div>

          <div className="flex items-center gap-4 text-sm text-slate-500">
            <div className="flex items-center gap-1">
              <Star className="w-4 h-4" />
              <span>{repo.stargazers_count}</span>
            </div>
            <div className="flex items-center gap-1">
              <GitFork className="w-4 h-4" />
              <span>{repo.forks_count}</span>
            </div>
            {repo.language && (
              <span className="px-2 py-1 bg-slate-100 rounded-full text-xs font-medium">
                {repo.language}
              </span>
            )}
          </div>
        </div>
      </div>
    </div>
  );
}

export default ProjectCard;
