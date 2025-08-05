const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

// Configurar interceptor para adicionar token automaticamente
axios.interceptors.request.use(
    (config) => {
        const token = localStorage.getItem('authToken');
        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
    },
    (error) => {
        return Promise.reject(error);
    }
);

// Interceptor para lidar com respostas não autorizadas
axios.interceptors.response.use(
    (response) => response,
    (error) => {
        if (error.response?.status === 401) {
            // Token expirado ou inválido
            localStorage.removeItem('authToken');
            localStorage.removeItem('user');
            window.location.href = '/login';
        }
        return Promise.reject(error);
    }
);

export const authService = {
    // Login do usuário
    login: async (credentials) => {
        try {
            const response = await axios.post(`${API_BASE_URL}/auth/login`, credentials);
            const { token, user } = response.data;

            // Salvar token e dados do usuário
            localStorage.setItem('authToken', token);
            localStorage.setItem('user', JSON.stringify(user));

            return { success: true, data: { token, user } };
        } catch (error) {
            return {
                success: false,
                message: error.response?.data?.message || 'Erro no login'
            };
        }
    },

    // Registro de novo usuário
    register: async (userData) => {
        try {
            const response = await axios.post(`${API_BASE_URL}/users`, userData);
            return { success: true, data: response.data };
        } catch (error) {
            return {
                success: false,
                message: error.response?.data?.message || 'Erro no cadastro'
            };
        }
    },

    // Logout
    logout: () => {
        localStorage.removeItem('authToken');
        localStorage.removeItem('user');
        window.location.href = '/login';
    },

    // Recuperar senha
    recoverPassword: async (email) => {
        try {
            const response = await axios.post(`${API_BASE_URL}/auth/recover-password`, { email });
            return { success: true, message: 'Email de recuperação enviado' };
        } catch (error) {
            return {
                success: false,
                message: error.response?.data?.message || 'Erro ao enviar email'
            };
        }
    },

    // Alterar senha com código
    changePassword: async (data) => {
        try {
            const response = await axios.put(`${API_BASE_URL}/auth/change-password`, data);
            return { success: true, message: 'Senha alterada com sucesso' };
        } catch (error) {
            return {
                success: false,
                message: error.response?.data?.message || 'Erro ao alterar senha'
            };
        }
    },

    // Verificar se o usuário está logado
    isAuthenticated: () => {
        const token = localStorage.getItem('authToken');
        const user = localStorage.getItem('user');
        return !!(token && user);
    },

    // Obter dados do usuário logado
    getCurrentUser: () => {
        const user = localStorage.getItem('user');
        return user ? JSON.parse(user) : null;
    },

    // Atualizar dados do usuário
    updateUser: async (userId, userData) => {
        try {
            const response = await axios.put(`${API_BASE_URL}/users/${userId}`, userData);

            // Atualizar dados locais
            localStorage.setItem('user', JSON.stringify(response.data));

            return { success: true, data: response.data };
        } catch (error) {
            return {
                success: false,
                message: error.response?.data?.message || 'Erro ao atualizar usuário'
            };
        }
    }
};

export default authService;