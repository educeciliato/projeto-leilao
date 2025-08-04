import React, { useState } from 'react';
import LoginScreen from './LoginScreen';
import RegisterScreen from './RegisterScreen';
import RecoverScreen from './RecoverScreen';
import ChangePasswordScreen from './ChangePasswordScreen';

const App = () => {
  const [currentScreen, setCurrentScreen] = useState('login');

  // Função para navegar entre telas
  const handleNavigate = (screen) => {
    setCurrentScreen(screen);
  };

  // Renderizar a tela atual
  const renderScreen = () => {
    switch(currentScreen) {
      case 'login': 
        return <LoginScreen onNavigate={handleNavigate} />;
      case 'register': 
        return <RegisterScreen onNavigate={handleNavigate} />;
      case 'recover': 
        return <RecoverScreen onNavigate={handleNavigate} />;
      case 'changePassword': 
        return <ChangePasswordScreen onNavigate={handleNavigate} />;
      default: 
        return <LoginScreen onNavigate={handleNavigate} />;
    }
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-indigo-100 flex items-center justify-center p-4">
      {renderScreen()}
      
      {/* Navegação de desenvolvimento - Remover em produção */}
      <div className="fixed bottom-4 left-4 bg-white rounded-lg shadow-lg p-4">
        <p className="text-sm font-medium text-gray-700 mb-2">Navegação (Dev):</p>
        <div className="grid grid-cols-2 gap-2">
          <button 
            onClick={() => setCurrentScreen('login')}
            className={`px-3 py-1 text-xs rounded transition-colors ${
              currentScreen === 'login' ? 'bg-blue-500 text-white' : 'bg-gray-200 hover:bg-gray-300'
            }`}
          >
            Login
          </button>
          <button 
            onClick={() => setCurrentScreen('register')}
            className={`px-3 py-1 text-xs rounded transition-colors ${
              currentScreen === 'register' ? 'bg-blue-500 text-white' : 'bg-gray-200 hover:bg-gray-300'
            }`}
          >
            Cadastro
          </button>
          <button 
            onClick={() => setCurrentScreen('recover')}
            className={`px-3 py-1 text-xs rounded transition-colors ${
              currentScreen === 'recover' ? 'bg-blue-500 text-white' : 'bg-gray-200 hover:bg-gray-300'
            }`}
          >
            Recuperar
          </button>
          <button 
            onClick={() => setCurrentScreen('changePassword')}
            className={`px-3 py-1 text-xs rounded transition-colors ${
              currentScreen === 'changePassword' ? 'bg-blue-500 text-white' : 'bg-gray-200 hover:bg-gray-300'
            }`}
          >
            Alterar
          </button>
        </div>
      </div>
    </div>
  );
};

export default App;