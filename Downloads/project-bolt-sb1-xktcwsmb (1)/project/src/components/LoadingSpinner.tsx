function LoadingSpinner() {
  return (
    <div className="flex flex-col items-center gap-4">
      <div className="w-12 h-12 border-4 border-slate-600 border-t-white rounded-full animate-spin"></div>
      <p className="text-slate-300 font-medium">Carregando repositórios...</p>
    </div>
  );
}

export default LoadingSpinner;
