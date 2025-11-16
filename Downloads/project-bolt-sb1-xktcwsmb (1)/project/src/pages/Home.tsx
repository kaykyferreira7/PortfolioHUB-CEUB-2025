import { Github } from 'lucide-react';

interface HomeProps {
  onNavigateToProjects: () => void;
}

function Home({ onNavigateToProjects }: HomeProps) {
  return (
    <div className="min-h-screen flex flex-col items-center justify-center px-4">
      <div className="max-w-md w-full bg-white rounded-2xl shadow-2xl p-8 space-y-6">
        <div className="text-center space-y-2">
          <h1 className="text-4xl font-bold text-slate-900">PortfolioHUB</h1>
          <p className="text-slate-600">
            Visualize seus projetos do GitHub de forma elegante
          </p>
        </div>

        <div className="space-y-4">
          <button
            onClick={onNavigateToProjects}
            className="w-full bg-slate-900 hover:bg-slate-800 text-white font-semibold py-4 px-6 rounded-xl flex items-center justify-center gap-3 transition-all duration-200 shadow-lg hover:shadow-xl transform hover:-translate-y-0.5"
          >
            <Github className="w-6 h-6" />
            Login com GitHub
          </button>

          <p className="text-xs text-center text-slate-500">
            OAuth 2.0 Authentication (Demo)
          </p>
        </div>

        <div className="pt-4 border-t border-slate-200">
          <div className="text-sm text-slate-600 space-y-2">
            <p className="font-semibold">Funcionalidades:</p>
            <ul className="list-disc list-inside space-y-1 text-slate-500">
              <li>Integração com GitHub API</li>
              <li>Listagem de repositórios</li>
              <li>Autenticação segura via Bearer Token</li>
            </ul>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Home;
