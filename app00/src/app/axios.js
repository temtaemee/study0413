import axios from 'axios';

const api = axios.create({
  baseURL: 'http://127.0.0.1/api/',
  timeout: 3000,
});

export default api;
