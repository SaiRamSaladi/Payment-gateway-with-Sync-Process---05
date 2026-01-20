module.exports = {
  entry: './src/sdk/PaymentGateway.js',
  output: {
    filename: 'checkout.js',
    library: 'PaymentGateway',
    libraryTarget: 'umd'
  }
}
