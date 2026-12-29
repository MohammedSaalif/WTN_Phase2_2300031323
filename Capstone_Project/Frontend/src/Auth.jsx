import React from 'react';
import { createContext, useContext, useState, useEffect } from 'react';
import { api, setAccessToken, setExpiredHandler } from './api';
import { Navigate, useLocation } from 'react-router-dom';
const Context = createContext(null);
export function AuthProvider({children}) {
  const [user,setUser] = useState(null);
  const [notice,setNotice] = useState('');
  useEffect(() => { setExpiredHandler(() => { setUser(null); setNotice('Your session expired. Sign in again.'); }); return () => setExpiredHandler(() => {}); }, []);
  async function login(credentials) { const {data} = await api.post('/auth/login', credentials); if (!data.token || !['ADMIN','AGENT','CUSTOMER'].includes(data.role)) throw Error('The server returned an invalid session.'); const {token,...profile} = data; setAccessToken(token); setUser(profile); setNotice(''); return profile; }
  function logout(){setAccessToken(null);setUser(null);setNotice('');}
  return <Context.Provider value={{user,login,logout,notice}}>{children}</Context.Provider>;
}
export const useAuth = () => useContext(Context);
export function PrivateRoute({roles,children}) { const {user} = useAuth(); const location = useLocation(); if(!user) return <Navigate to="/login" state={{from:location.pathname}} replace/>; if(roles && !roles.includes(user.role)) return <section className="panel"><h2>Access restricted</h2><p>This screen is not available to your role.</p></section>; return children; }
