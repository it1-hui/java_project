import request from './request'
export const getOverview = () => request.get('/statistics/overview')
export const getBuildingStats = () => request.get('/statistics/building')
export const getDeviceStats = () => request.get('/statistics/device')
export const getUtilization = params => request.get('/statistics/utilization', { params })
