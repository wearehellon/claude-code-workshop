import { Link } from 'react-router-dom'
import type { DeviceSummary } from '../api/client'
import { formatTemp, timeAgo } from '../format'
import StatusBadge from './StatusBadge'

export default function DeviceCard({ device }: { device: DeviceSummary }) {
  return (
    <Link to={`/devices/${device.id}`} className="device-card">
      <div className="device-card-top">
        <h2>{device.name}</h2>
        <StatusBadge status={device.status} />
      </div>
      <p className="device-location">{device.location}</p>
      <p className="device-value">{formatTemp(device.latestValueCelsius)}</p>
      <p className="device-updated">Updated {timeAgo(device.latestReadingAt)}</p>
    </Link>
  )
}
