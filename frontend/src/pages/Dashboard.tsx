import { useEffect, useState } from 'react'
import { fetchDevices, type DeviceSummary } from '../api/client'
import DeviceCard from '../components/DeviceCard'

const REFRESH_INTERVAL_MS = 10_000

export default function Dashboard() {
  const [devices, setDevices] = useState<DeviceSummary[]>([])
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    let cancelled = false

    const load = () => {
      fetchDevices()
        .then((data) => {
          if (!cancelled) {
            setDevices(data)
            setError(null)
          }
        })
        .catch((e: Error) => {
          if (!cancelled) {
            setError(e.message)
          }
        })
    }

    load()
    const timer = setInterval(load, REFRESH_INTERVAL_MS)
    return () => {
      cancelled = true
      clearInterval(timer)
    }
  }, [])

  if (error) {
    return <p className="error">Could not load devices: {error}. Is the backend running on port 8080?</p>
  }

  return (
    <>
      <div className="page-heading">
        <h1>Devices</h1>
        <p>{devices.length} sensors reporting across the facility</p>
      </div>
      <div className="device-grid">
        {devices.map((device) => (
          <DeviceCard key={device.id} device={device} />
        ))}
      </div>
    </>
  )
}
