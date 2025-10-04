
(() => {
  const tokenKey = 'bp_token';
  const userKey = 'bp_user';
  function setToken(t){ localStorage.setItem(tokenKey, t); }
  function getToken(){ return localStorage.getItem(tokenKey); }
  function setUser(u){ localStorage.setItem(userKey, u); }
  function getUser(){ return localStorage.getItem(userKey); }
  window.bp = { authHeaders: () => getToken()?{ 'Authorization':'Bearer '+getToken(), 'Content-Type':'application/json'}:{'Content-Type':'application/json'}, setToken, getToken, setUser, getUser };
})();
