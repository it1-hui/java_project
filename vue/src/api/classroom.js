import request from './request'
export const listClassrooms = params => request.get('/classrooms', { params })
export const saveClassroom = data => request.post('/classrooms', data)
export const updateClassroom = data => request.put('/classrooms', data)
export const deleteClassroom = id => request.delete(`/classrooms/${id}`)
