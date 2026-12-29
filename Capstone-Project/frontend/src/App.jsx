import React from 'react';
import { Link, NavLink, Route, Routes, useNavigate } from 'react-router-dom';
import { PrivateRoute, useAuth } from './Auth';
import { Login, Register } from './pages/Accounts';
import { Search, Details } from './pages/Properties';
import { Agent, Admin, Enquiries, Visits, Notifications } from './pages/Dashboards';
export default function App(){
 const { user,logout }=useAuth(); const navigate=useNavigate();
 const member=user&&<><NavLink to="/enquiries">Enquiries</NavLink><NavLink to="/visits">Visits</NavLink><NavLink to="/notifications">Notifications</NavLink></>;
 return <><header className="topbar"><div className="nav-inner"><Link className="brand" to="/"><span className="brand-icon">⌂</span><span>EstateBridge<small>PROPERTY MANAGEMENT</small></span></Link><nav aria-label="Main navigation"><NavLink to="/" end>Explore</NavLink>{member}{user?.role==='AGENT'&&<NavLink to="/agent">Agent dashboard</NavLink>}{user?.role==='ADMIN'&&<NavLink to="/admin">Admin dashboard</NavLink>}</nav><div className="account">{user?<><span>{user.name}<small>{user.role}</small></span><button className="secondary" onClick={()=>{logout();navigate('/');}}>Sign out</button></>:<><Link to="/login">Sign in</Link><Link className="button" to="/register">Register</Link></>}</div></div></header><main className="shell"><Routes>
 <Route path="/" element={<Search/>}/><Route path="/properties/:id" element={<Details/>}/><Route path="/login" element={<Login/>}/><Route path="/register" element={<Register/>}/>
 <Route path="/enquiries" element={<PrivateRoute><Enquiries/></PrivateRoute>}/><Route path="/visits" element={<PrivateRoute><Visits/></PrivateRoute>}/><Route path="/notifications" element={<PrivateRoute><Notifications/></PrivateRoute>}/>
 <Route path="/agent" element={<PrivateRoute roles={['AGENT']}><Agent/></PrivateRoute>}/><Route path="/admin" element={<PrivateRoute roles={['ADMIN']}><Admin/></PrivateRoute>}/><Route path="*" element={<div className="panel"><h1>Page not found</h1><Link to="/">Explore properties</Link></div>}/></Routes></main><footer><span>EstateBridge · Real Estate Property Management System</span><span>Wipro TalentNext Phase 2 · Mohammed Saalif Udyawar</span></footer></>;
}
