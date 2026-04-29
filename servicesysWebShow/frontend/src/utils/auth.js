import Cookies from 'js-cookie'

const TokenKey = 'token'

export function getToken() {
  return Cookies.get(TokenKey) || localStorage.getItem('token')
}

export function setToken(token) {
  Cookies.set(TokenKey, token)
  localStorage.setItem('token', token)
  return token
}

export function removeToken() {
  Cookies.remove(TokenKey)
  localStorage.removeItem('token')
  return null
}
