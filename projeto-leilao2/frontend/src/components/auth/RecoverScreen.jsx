import React, { useState } from 'react';
import { Mail, ArrowLeft } from 'lucide-react';

import LoginScreen from './components/auth/LoginScreen';
import RegisterScreen from './components/auth/RegisterScreen';

const RecoverScreen = ({ onNavigate }) => {
  const [recoverData, setRecoverData] = useState({ email: '' });

  const handleRecover = () => {
    if (!recoverData.email) {
      alert('Por favor, digite seu e-mail');
      return;
    }
    
    // Aqui você pode adicionar a lógica de recuperação
    alert('E-mail de recuperação enviado!');
  };

  return (
    <div className="max-w-md mx-auto bg-white rounded-lg shadow-lg p-8">
      <div className="text-center mb-8">
        <h1 className="text-3xl font-bold text-gray-800 mb-2">Recuperar Senha</h1>
        <p className="text-gray-600">Digite seu e-mail para receber instruções</p>
      </div>
      
      <div className="space-y-6">
        <div>
          <label className="block text-sm font-medium text-gray-700 mb-2">
            E-mail
          </label>
          <div className="relative">
            <Mail className="absolute left-3 top-3 h-5 w-5 text-gray-400" />
            <input
              type="email"
              value={recoverData.email}
              onChange={(e) => setRecoverData({...recoverData, email: e.target.value})}
              className="w-full pl-10 pr-4 py-3 border border-gray-300 rounded-md focus:ring-2 focus:ring-blue-500 focus:border-transparent"
              placeholder="seu@email.com"
            />
          </div>
        </div>
        
        <div className="flex gap-4">
          <button
            onClick={() => onNavigate('login')}
            className="flex-1 bg-gray-500 text-white py-3 px-4 rounded-md hover:bg-gray-600 transition duration-200 font-medium flex items-center justify-center gap-2"
          >
            <ArrowLeft size={16} />
            Voltar
          </button>
          <button
            onClick={handleRecover}
            className="flex-1 bg-blue-600 text-white py-3 px-4 rounded-md hover:bg-blue-700 transition duration-200 font-medium"
          >
            Recuperar Senha
          </button>
        </div>
      </div>
      
      <div className="mt-6 text-center">
        <button
          onClick={() => onNavigate('changePassword')}
          className="text-blue-600 hover:text-blue-800 text-sm font-medium"
        >
          Já tem o código? Alterar senha
        </button>
      </div>

      <div className="mt-4 p-4 bg-blue-50 rounded-lg">
        <p className="text-sm text-blue-700">
          <strong>Instruções:</strong> Após clicar em "Recuperar Senha", você receberá um e-mail com um código de verificação. Use esse código na tela de alteração de senha.
        </p>
      </div>
    </div>
  );
};

export default RecoverScreen;