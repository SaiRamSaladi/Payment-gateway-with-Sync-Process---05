import React from 'react'

export default function CheckoutForm() {
  const success = () => {
    window.parent.postMessage({
      type: 'payment_success',
      data: { paymentId: 'pay_test_123' }
    }, '*')
  }

  return (
    <div>
      <h3>Checkout</h3>
      <button onClick={success}>Pay</button>
    </div>
  )
}
