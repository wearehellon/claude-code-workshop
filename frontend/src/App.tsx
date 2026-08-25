import { Link, Route, Routes } from 'react-router-dom'
import Dashboard from './pages/Dashboard'
import DeviceDetail from './pages/DeviceDetail'

export default function App() {
  return (
    <div className="app">
      <header className="app-header">
        <Link to="/" className="app-title">
          <span className="app-logo">◗</span> Aurora
        </Link>
        <span className="app-subtitle">Facility monitoring</span>
      </header>
      <main>
        <Routes>
          <Route path="/" element={<Dashboard />} />
          <Route path="/devices/:id" element={<DeviceDetail />} />
        </Routes>
      </main>
    </div>
  )
}
