import React from 'react'
import ReactDOM from 'react-dom/client'
import Webhooks from './pages/Webhooks'
import Docs from './pages/Docs'

ReactDOM.createRoot(document.getElementById('root')).render(
  <React.StrictMode>
    <Webhooks />
    <Docs />
  </React.StrictMode>
)
