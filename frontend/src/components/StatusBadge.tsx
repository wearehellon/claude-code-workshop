import type { DeviceStatus } from '../api/client'

const LABELS: Record<DeviceStatus, string> = {
  ONLINE: 'Online',
  STALE: 'Stale',
  OFFLINE: 'Offline',
}

export default function StatusBadge({ status }: { status: DeviceStatus }) {
  return <span className={`badge badge-${status.toLowerCase()}`}>{LABELS[status]}</span>
}
