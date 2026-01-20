class PaymentGateway {
  constructor(opts) {
    this.opts = opts
  }

  open() {
    const modal = document.createElement('div')
    modal.id = 'payment-gateway-modal'
    modal.setAttribute('data-test-id', 'payment-modal')

    modal.innerHTML = `
      <iframe
        data-test-id="payment-iframe"
        src="http://localhost:3001"
      ></iframe>
      <button data-test-id="close-modal-button">×</button>
    `

    document.body.appendChild(modal)

    window.addEventListener('message', e => {
      if (e.data.type === 'payment_success') {
        this.opts.onSuccess?.(e.data.data)
        modal.remove()
      }
    })
  }
}

window.PaymentGateway = PaymentGateway
