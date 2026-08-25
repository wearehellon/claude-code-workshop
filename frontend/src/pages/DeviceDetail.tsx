import { useEffect, useState } from 'react'
import { NavLink, useParams } from 'react-router-dom'
import {
  fetchDevice,
  fetchDevices,
  fetchReadings,
  type DeviceSummary,
  type Reading,
} from '../api/client'
import { formatTemp, timeAgo } from '../format'
import StatusBadge from '../components/StatusBadge'

export default function DeviceDetail() {
  const { id } = useParams()
  const [device, setDevice] = useState<DeviceSummary | null>(null)
  const [readings, setReadings] = useState<Reading[]>([])
  const [allDevices, setAllDevices] = useState<DeviceSummary[]>([])
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    const deviceId = Number(id)
    fetchDevice(deviceId).then(setDevice).catch((e: Error) => setError(e.message))
    fetchReadings(deviceId).then(setReadings).catch((e: Error) => setError(e.message))
    fetchDevices().then(setAllDevices).catch((e: Error) => setError(e.message))
  }, [])

  if (error) {
    return <p className="error">Could not load device: {error}</p>
  }

  if (!device) {
    return <p className="muted">Loading…</p>
  }

  return (
    <div className="detail-layout">
      <nav className="device-nav">
        <p className="device-nav-title">All devices</p>
        {allDevices.map((d) => (
          <NavLink
            key={d.id}
            to={`/devices/${d.id}`}
            className={({ isActive }) => (isActive ? 'device-nav-link active' : 'device-nav-link')}
          >
            {d.name}
          </NavLink>
        ))}
      </nav>

      <section className="detail-main">
        <div className="page-heading">
          <h1>
            {device.name} <StatusBadge status={device.status} />
          </h1>
          <p>
            {device.location} · reports in {device.reportingUnit.toLowerCase()} · device #{id}
          </p>
        </div>

        <div className="stat-row">
          <div className="stat">
            <p className="stat-label">Latest value</p>
            <p className="stat-value">{formatTemp(device.latestValueCelsius)}</p>
          </div>
          <div className="stat">
            <p className="stat-label">Last update</p>
            <p className="stat-value">{timeAgo(device.latestReadingAt)}</p>
          </div>
          <div className="stat">
            <p className="stat-label">Readings (last 24 h)</p>
            <p className="stat-value">{readings.length}</p>
          </div>
        </div>

        <h2>History — last 24 hours</h2>
        {readings.length === 0 ? (
          <p className="muted">No readings in the selected window.</p>
        ) : (
          <table className="readings-table">
            <thead>
              <tr>
                <th>Time</th>
                <th>Value</th>
              </tr>
            </thead>
            <tbody>
              {readings.map((reading) => (
                <tr key={reading.id}>
                  <td>{new Date(reading.timestamp).toLocaleString()}</td>
                  <td>{formatTemp(reading.valueCelsius)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </section>
    </div>
  )
}
