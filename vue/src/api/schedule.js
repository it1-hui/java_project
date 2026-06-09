import request from './request'
export const listSchedules = params => request.get('/schedules', { params })
export const saveSchedule = data => request.post('/schedules', data)
export const updateSchedule = data => request.put('/schedules', data)
export const deleteSchedule = id => request.delete(`/schedules/${id}`)
export const suggestSchedule = data => request.post('/schedules/suggest', data)
export const teacherCourses = params => request.get('/schedules/teacher', { params })
