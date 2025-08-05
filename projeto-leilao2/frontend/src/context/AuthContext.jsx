// contexts/AuthContext.jsx
import React, { createContext, useContext, useState, useEffect } from 'react';
import authService from '../services/AuthService';

const AuthContext = createContext();

export const useAuth = () => {
    const context = useContext(AuthContext);
    if (!context) {
        throw new Error('useAuth deve ser usado dentro de um AuthProvider');
    }
    return context;
};

export const AuthProvider = ({ children }) => {
    const [user, setUser] = useState(null);
    const [isAuthenticated, setIsAuthenticated] = useState(false);
    const [loading, setLoading] = useState(true);

    // Verificar autenticação ao carregar o app
    useEffect(() => {
        const checkAuth = () => {
            const isAuth = authService.isAuthenticated();
            const currentUser = authService.getCurrentUser();

            setIsAuthenticated(isAuth);
            setUser(currentUser);
            setLoading(false);
        };

        checkAuth();
    }, []);

    // Função de login
    const login = async (credentials) => {
        try {
            const result = await authService.login(credentials);

            if (result.success) {
                setUser(result.data.user);
                setIsAuthenticated(true);
                return { success: true };
            } else {
                return { success: false, message: result.message };
            }
        } catch (error) {
            return { success: false, message: 'Erro inesperado no login' };
        }
    };

    // Função de registro
    const register = async (userData) => {
        try {
            const result = await authService.register(userData);
            return result;
        } catch (error) {
            return { success: false, message: 'Erro inesperado no cadastro' };
        }
    };

    // Função de logout
    const logout = () => {
        authService.logout();
        setUser(null);
        setIsAuthenticated(false);
    };

    // Função de recuperar senha
    const recoverPassword = async (email) => {
        try {
            const result = await authService.recoverPassword(email);
            return result;
        } catch (error) {
            return { success: false, message: 'Erro ao enviar email de recuperação' };
        }
    };

    // Função de alterar senha
    const changePassword = async (data) => {
        try {
            const result = await authService.changePassword(data);
            return result;
        } catch (error) {
            return { success: false, message: 'Erro ao alterar senha' };
        }
    };

    // Função de atualizar usuário
    const updateUser = async (userData) => {
        try {
            const result = await authService.updateUser(user.id, userData);

            if (result.success) {
                setUser(result.data);
            }

            return result;
        } catch (error) {
            return { success: false, message: 'Erro ao atualizar usuário' };
        }
    };

    const contextValue = {
        user,
        isAuthenticated,
        loading,
        login,
        register,
        logout,
        recoverPassword,
        changePassword,
        updateUser
    };

    return (
        <AuthContext.Provider value={contextValue}>
            {children}
        </AuthContext.Provider>
    );
};