import { describe, expect, it } from 'vitest'
import { formatTemp, timeAgo } from './format'

describe('formatTemp', () => {
  it('formats a value with one decimal and unit', () => {
    expect(formatTemp(21.456)).toBe('21.5 °C')
    expect(formatTemp(-195.75)).toBe('-195.8 °C')
  })

  it('renders a dash for missing values', () => {
    expect(formatTemp(null)).toBe('—')
  })
})

describe('timeAgo', () => {
  const now = new Date('2026-08-18T12:00:00Z')

  it('renders seconds, minutes, hours and days', () => {
    expect(timeAgo('2026-08-18T11:59:45Z', now)).toBe('15 s ago')
    expect(timeAgo('2026-08-18T11:45:00Z', now)).toBe('15 min ago')
    expect(timeAgo('2026-08-18T06:00:00Z', now)).toBe('6 h ago')
    expect(timeAgo('2026-08-14T12:00:00Z', now)).toBe('4 days ago')
  })

  it('renders "never" for missing timestamps', () => {
    expect(timeAgo(null, now)).toBe('never')
  })
})
