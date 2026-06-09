import request from './request'
export const listReservations = params => request.get('/reservations', { params })
export const saveReservation = data => request.post('/reservations', data)
export const auditReservation = (id, params) => request.put(`/reservations/${id}/audit`, null, { params })
export const deleteReservation = id => request.delete(`/reservations/${id}`)
