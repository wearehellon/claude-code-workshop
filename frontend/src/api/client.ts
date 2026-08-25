export type DeviceStatus = 'ONLINE' | 'STALE' | 'OFFLINE'
export type TemperatureUnit = 'CELSIUS' | 'FAHRENHEIT' | 'KELVIN'

export interface DeviceSummary {
  id: number
  name: string
  location: string
  reportingUnit: TemperatureUnit
  active: boolean
  status: DeviceStatus
  latestValueCelsius: number | null
  latestReadingAt: string | null
}

export interface Reading {
  id: number
  deviceId: number
  valueCelsius: number
  timestamp: string
}

async function getJson<T>(url: string): Promise<T> {
  const response = await fetch(url)
  if (!response.ok) {
    throw new Error(`Request to ${url} failed with status ${response.status}`)
  }
  return response.json() as Promise<T>
}

export function fetchDevices(): Promise<DeviceSummary[]> {
  return getJson('/api/devices')
}

export function fetchDevice(id: number): Promise<DeviceSummary> {
  return getJson(`/api/devices/${id}`)
}

export function fetchReadings(id: number, hours = 24): Promise<Reading[]> {
  return getJson(`/api/devices/${id}/readings?hours=${hours}`)
}
