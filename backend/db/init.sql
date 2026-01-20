CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- MERCHANTS
CREATE TABLE merchants (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  name TEXT NOT NULL,
  email TEXT UNIQUE NOT NULL,
  api_key TEXT NOT NULL,
  api_secret TEXT NOT NULL,
  webhook_url TEXT,
  webhook_secret VARCHAR(64),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO merchants (name, email, api_key, api_secret, webhook_secret)
VALUES (
  'Test Merchant',
  'test@example.com',
  'key_test_abc123',
  'secret_test_xyz789',
  'whsec_test_abc123'
);

-- PAYMENTS
CREATE TABLE payments (
  id VARCHAR(64) PRIMARY KEY,
  merchant_id UUID REFERENCES merchants(id),
  order_id VARCHAR(64),
  amount INTEGER NOT NULL,
  currency VARCHAR(10) DEFAULT 'INR',
  method VARCHAR(20),
  vpa VARCHAR(100),
  status VARCHAR(20),
  captured BOOLEAN DEFAULT FALSE,
  error_code TEXT,
  error_description TEXT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP
);

-- REFUNDS
CREATE TABLE refunds (
  id VARCHAR(64) PRIMARY KEY,
  payment_id VARCHAR(64) REFERENCES payments(id),
  merchant_id UUID REFERENCES merchants(id),
  amount INTEGER NOT NULL,
  reason TEXT,
  status VARCHAR(20) DEFAULT 'pending',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  processed_at TIMESTAMP
);

CREATE INDEX idx_refunds_payment_id ON refunds(payment_id);

-- WEBHOOK LOGS
CREATE TABLE webhook_logs (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  merchant_id UUID REFERENCES merchants(id),
  event VARCHAR(50),
  payload JSONB,
  status VARCHAR(20) DEFAULT 'pending',
  attempts INTEGER DEFAULT 0,
  last_attempt_at TIMESTAMP,
  next_retry_at TIMESTAMP,
  response_code INTEGER,
  response_body TEXT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_webhook_merchant ON webhook_logs(merchant_id);
CREATE INDEX idx_webhook_status ON webhook_logs(status);
CREATE INDEX idx_webhook_retry
  ON webhook_logs(next_retry_at)
  WHERE status = 'pending';

-- IDEMPOTENCY KEYS
CREATE TABLE idempotency_keys (
  key VARCHAR(255),
  merchant_id UUID REFERENCES merchants(id),
  response JSONB NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  expires_at TIMESTAMP NOT NULL,
  PRIMARY KEY (key, merchant_id)
);
