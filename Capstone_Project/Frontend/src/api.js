import axios from 'axios';
let token = null, expired = () => {};
export const setAccessToken = value => { token = value; };
export const setExpiredHandler = fn => { expired = fn; };
export const api = axios.create({ baseURL: '/api', timeout: 15000, allowAbsoluteUrls: false });
api.interceptors.request.use(config => { if (token && !config.url.startsWith('/auth/')) config.headers.Authorization = 'Bearer ' + token; return config; });
api.interceptors.response.use(response => response, error => { if (error.response?.status === 401 && token && !String(error.config?.url).startsWith('/auth/')) { token = null; expired(); } return Promise.reject(error); });
export function errorText(error) { return error.response?.data?.message || (error.response?.status === 403 ? 'You do not have permission for this action.' : error.response?.status === 503 ? 'A service is temporarily unavailable. Please retry.' : !error.response && error.code === 'ECONNABORTED' ? 'The request timed out. Please retry.' : !error.response && error.request ? 'Unable to reach the API gateway. Check that the services are running.' : error.message || 'Something went wrong.'); }
