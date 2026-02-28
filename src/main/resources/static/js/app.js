const API_URL = window.location.origin + '/api';

// --- Auth Utils ---
const getToken = () => localStorage.getItem('token');
const getUser = () => JSON.parse(localStorage.getItem('user'));

function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    window.location.href = 'index.html';
}

function checkAuth(role) {
    const user = getUser();
    if (!user || !getToken()) {
        window.location.href = 'index.html';
        return;
    }
    if (role && !user.roles.includes(role)) {
        alert('Unauthorized access');
        window.location.href = 'index.html';
    }
}

// --- API Wrapper ---
async function fetchApi(endpoint, method = 'GET', body = null) {
    const headers = { 'Content-Type': 'application/json' };
    const token = getToken();
    if (token) headers['Authorization'] = `Bearer ${token}`;

    const config = { method, headers };
    if (body) config.body = JSON.stringify(body);

    const response = await fetch(`${API_URL}${endpoint}`, config);
    if (response.status === 401) {
        logout();
        return;
    }
    return response;
}

// --- Common UI Logic ---
function showToast(message) {
    // Simple alert for now, can be upgraded to custom toast
    alert(message);
}
