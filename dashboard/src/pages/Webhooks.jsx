import React from 'react'

export default function Webhooks() {
  return (
    <div data-test-id="webhook-config">
      <h2>Webhook Configuration</h2>

      <form data-test-id="webhook-config-form">
        <input
          data-test-id="webhook-url-input"
          placeholder="https://yoursite.com/webhook"
        />
        <div>
          <span data-test-id="webhook-secret">whsec_test_abc123</span>
          <button data-test-id="regenerate-secret-button">Regenerate</button>
        </div>
        <button data-test-id="save-webhook-button">Save</button>
        <button data-test-id="test-webhook-button" type="button">
          Send Test Webhook
        </button>
      </form>

      <table data-test-id="webhook-logs-table">
        <tbody>
          <tr data-test-id="webhook-log-item">
            <td data-test-id="webhook-event">payment.success</td>
            <td data-test-id="webhook-status">success</td>
            <td data-test-id="webhook-attempts">1</td>
            <td data-test-id="webhook-response-code">200</td>
            <td>
              <button data-test-id="retry-webhook-button">Retry</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  )
}
