import request from './request'
export const listUsers = params => request.get('/users', { params })
export const saveUser = data => request.post('/users', data)
export const updateUser = data => request.put('/users', data)
export const deleteUser = id => request.delete(`/users/${id}`)
