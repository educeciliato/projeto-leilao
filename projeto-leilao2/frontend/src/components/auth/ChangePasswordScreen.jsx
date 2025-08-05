import React, { useState } from 'react';
import { Mail, Lock, Eye, EyeOff, Check, X, ArrowLeft, Key } from 'lucide-react';
import LoginScreen from './components/auth/LoginScreen';
import RegisterScreen from './components/auth/RegisterScreen';

const ChangePasswordScreen = ({ onNavigate }) => {
  const [showPassword, setShowPassword] = useState(false);
  const [changePasswordData, setChangePasswordData] = useState({
    email: '',
    code: '',
    newPassword: '',
    confirmPassword: ''
  });

  // Validação de senha em tempo real
  const validatePassword = (password) => {
    const validations = {
      minLength: password.length >= 6,
      hasUppercase: /[A-Z]/.test(password),
      hasLowercase: /[a-z]/.test(password),
      hasNumber: /\d/.test(password),
      hasSpecialChar: /[!@#$%^&*(),.?":{}|<>]/.test(password)
    };
    
    return validations;
  };

  const passwordValidations = validatePassword(changePasswordData.newPassword);
  const passwordsMatch = changePasswordData.newPassword === changePasswordData.confirmPassword;
  const isFormValid = Object.values(passwordValidations).every(v => v) && passwordsMatch && changePasswordData.code && changePasswordData.email;

  // Componente de validação visual
  const ValidationItem = ({ isValid, text }) => (
    <div className={`flex items-center gap-2 text-sm ${isValid ? 'text-green-600' : 'text-red-500'}`}>
      {isValid ? <Check size={16} /> : <X size={16} />}
      <span>{text}</span>
    </div>
  );

  const handleChangePassword = () => {
    if (!isFormValid) {
      alert('Por favor, preencha todos os campos corretamente');
      return;
    }
    
    // Aqui você pode adicionar a lógica de alteração de senha
    alert('Senha alterada com sucesso!');
    onNavigate('login');
  };

  return (
    <div className="max-w-md mx-auto bg-white rounded-lg shadow-lg p-8">
      <div className="text-center mb-8">
        <h1 className="text-3xl font-bold text-gray-800 mb-2">Alterar Senha</h1>
        <p className="text-gray-600">Digite o código e sua nova senha</p>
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
              value={changePasswordData.email}
              onChange={(e) => setChangePasswordData({...changePasswordData, email: e.target.value})}
              className="w-full pl-10 pr-4 py-3 border border-gray-300 rounded-md focus:ring-2 focus:ring-blue-500 focus:border-transparent"
              placeholder="seu@email.com"
            />
          </div>
        </div>
        
        <div>
          <label className="block text-sm font-medium text-gray-700 mb-2">
            Código de Verificação
          </label>
          <div className="relative">
            <Key className="absolute left-3 top-3 h-5 w-5 text-gray-400" />
            <input
              type="text"
              value={changePasswordData.code}
              onChange={(e) => setChangePasswordData({...changePasswordData, code: e.target.value})}
              className="w-full pl-10 pr-4 py-3 border border-gray-300 rounded-md focus:ring-2 focus:ring-blue-500 focus:border-transparent"
              placeholder="Digite o código recebido"
              maxLength="6"
            />
          </div>
          <p className="text-xs text-gray-500 mt-1">
            Código de 6 dígitos enviado para seu e-mail
          </p>
        </div>
        
        <div>
          <label className="block text-sm font-medium text-gray-700 mb-2">
            Nova Senha
          </label>
          <div className="relative">
            <Lock className="absolute left-3 top-3 h-5 w-5 text-gray-400" />
            <input
              type={showPassword ? "text" : "password"}
              value={changePasswordData.newPassword}
              onChange={(e) => setChangePasswordData({...changePasswordData, newPassword: e.target.value})}
              className="w-full pl-10 pr-12 py-3 border border-gray-300 rounded-md focus:ring-2 focus:ring-blue-500 focus:border-transparent"
              placeholder="Nova senha"
            />
            <button
              type="button"
              onClick={() => setShowPassword(!showPassword)}
              className="absolute right-3 top-3 text-gray-400 hover:text-gray-600"
            >
              {showPassword ? <EyeOff size={20} /> : <Eye size={20} />}
            </button>
          </div>
          
          {/* Validações em tempo real */}
          {changePasswordData.newPassword && (
            <div className="mt-3 p-3 bg-gray-50 rounded-md space-y-2">
              <p className="text-sm font-medium text-gray-700 mb-2">Requisitos da senha:</p>
              <ValidationItem 
                isValid={passwordValidations.minLength} 
                text="Mínimo 6 caracteres" 
              />
              <ValidationItem 
                isValid={passwordValidations.hasUppercase} 
                text="1 letra maiúscula" 
              />
              <ValidationItem 
                isValid={passwordValidations.hasLowercase} 
                text="1 letra minúscula" 
              />
              <ValidationItem 
                isValid={passwordValidations.hasNumber} 
                text="1 número" 
              />
              <ValidationItem 
                isValid={passwordValidations.hasSpecialChar} 
                text="1 caractere especial (!@#$%^&*)" 
              />
            </div>
          )}
        </div>
        
        <div>
          <label className="block text-sm font-medium text-gray-700 mb-2">
            Confirmar Nova Senha
          </label>
          <div className="relative">
            <Lock className="absolute left-3 top-3 h-5 w-5 text-gray-400" />
            <input
              type={showPassword ? "text" : "password"}
              value={changePasswordData.confirmPassword}
              onChange={(e) => setChangePasswordData({...changePasswordData, confirmPassword: e.target.value})}
              className="w-full pl-10 pr-4 py-3 border border-gray-300 rounded-md focus:ring-2 focus:ring-blue-500 focus:border-transparent"
              placeholder="Confirme a nova senha"
            />
          </div>
          
          {/* Validação de senhas iguais */}
          {changePasswordData.confirmPassword && (
            <div className="mt-2">
              <ValidationItem 
                isValid={passwordsMatch} 
                text="Senhas coincidem" 
              />
            </div>
          )}
        </div>
        
        <div className="flex gap-4">
          <button
            onClick={() => onNavigate('login')}
            className="flex-1 bg-gray-500 text-white py-3 px-4 rounded-md hover:bg-gray-600 transition duration-200 font-medium flex items-center justify-center gap-2"
          >
            <ArrowLeft size={16} />
            Cancelar
          </button>
          <button
            onClick={handleChangePassword}
            disabled={!isFormValid}
            className="flex-1 bg-green-600 text-white py-3 px-4 rounded-md hover:bg-green-700 disabled:bg-gray-400 disabled:cursor-not-allowed transition duration-200 font-medium"
          >
            Alterar Senha
          </button>
        </div>
      </div>

      <div className="mt-6 text-center">
        <button
          onClick={() => onNavigate('recover')}
          className="text-blue-600 hover:text-blue-800 text-sm font-medium"
        >
          Não recebeu o código? Reenviar
        </button>
      </div>
    </div>
  );
};

export default ChangePasswordScreen;