import { useState, useCallback } from 'react'
import { api } from '../lib/api'

export interface User {
  id: number
  firstName: string
  email: string
  username: string
  profilePictureUrl?: string
  coverPhotoUrl?: string
  bio?: string
  location?: string
  website?: string
}

const USER_KEY = 'twitter_user'

function getStoredUser(): User | null {
  try {
    const s = sessionStorage.getItem(USER_KEY)
    return s ? JSON.parse(s) : null
  } catch {
    return null
  }
}

function setStoredUser(user: User | null) {
  if (user) sessionStorage.setItem(USER_KEY, JSON.stringify(user))
  else sessionStorage.removeItem(USER_KEY)
}

export function useAuth() {
  const [user, setUser] = useState<User | null>(getStoredUser)

  const login = useCallback(async (email: string, password: string) => {
    const res = await api.post<User>('/api/users/login', { email, password })
    const u = res.data
    setUser(u)
    setStoredUser(u)
    return u
  }, [])

  const register = useCallback(async (firstName: string, email: string, password: string, confirmPassword: string) => {
    const res = await api.post<User>('/api/users/register', {
      firstName,
      email,
      password,
      confirmPassword,
    })
    const u = res.data
    setUser(u)
    setStoredUser(u)
    return u
  }, [])

  const logout = useCallback(() => {
    setUser(null)
    setStoredUser(null)
  }, [])

  return { user, login, register, logout }
}
