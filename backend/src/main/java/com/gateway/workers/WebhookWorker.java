package com.gateway.workers;

import com.gateway.jobs.DeliverWebhookJob;
import com.gateway.utils.HmacUtil;
import org.springframework.stereotype.Component;

import java.net.HttpURLConnection;
import java.net.URL;

@Component
public class WebhookWorker {

    public void deliver(DeliverWebhookJob job) {
        try {
            String signature = HmacUtil.sign(job.payload, job.secret);

            HttpURLConnection conn =
                    (HttpURLConnection) new URL(job.url).openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("X-Webhook-Signature", signature);
            conn.setDoOutput(true);
            conn.getOutputStream().write(job.payload.getBytes());
            conn.getInputStream();
        } catch (Exception ignored) {
        }
    }
}
