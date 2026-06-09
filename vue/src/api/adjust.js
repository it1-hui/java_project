import request from './request'
export const listAdjusts = params => request.get('/adjusts', { params })
export const saveAdjust = data => request.post('/adjusts', data)
export const auditAdjust = (id, params) => request.put(`/adjusts/${id}/audit`, null, { params })
