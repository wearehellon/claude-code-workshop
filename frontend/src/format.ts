/** Format a normalized Celsius value for display. */
export function formatTemp(valueCelsius: number | null): string {
  if (valueCelsius === null || Number.isNaN(valueCelsius)) {
    return '—'
  }
  return `${valueCelsius.toFixed(1)} °C`
}

/** Human-friendly relative time, e.g. "3 min ago". */
export function timeAgo(iso: string | null, now: Date = new Date()): string {
  if (!iso) {
    return 'never'
  }
  const seconds = Math.max(0, Math.floor((now.getTime() - new Date(iso).getTime()) / 1000))
  if (seconds < 60) {
    return `${seconds} s ago`
  }
  const minutes = Math.floor(seconds / 60)
  if (minutes < 60) {
    return `${minutes} min ago`
  }
  const hours = Math.floor(minutes / 60)
  if (hours < 48) {
    return `${hours} h ago`
  }
  return `${Math.floor(hours / 24)} days ago`
}
