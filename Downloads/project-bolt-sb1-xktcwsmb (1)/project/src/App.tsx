import { useState } from 'react';
import Home from './pages/Home';
import Projects from './pages/Projects';

function App() {
  const [currentPage, setCurrentPage] = useState<'home' | 'projects'>('home');

  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-900 to-slate-800">
      {currentPage === 'home' ? (
        <Home onNavigateToProjects={() => setCurrentPage('projects')} />
      ) : (
        <Projects onNavigateToHome={() => setCurrentPage('home')} />
      )}
    </div>
  );
}

export default App;
