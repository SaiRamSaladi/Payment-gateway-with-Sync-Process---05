package com.gateway.config;

import com.gateway.models.Merchant;
import com.gateway.repositories.MerchantRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class ApiAuthFilter implements Filter {

    private final MerchantRepository merchantRepository;

    public ApiAuthFilter(MerchantRepository repo) {
        this.merchantRepository = repo;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        if (req.getRequestURI().startsWith("/api/v1/test")) {
            chain.doFilter(request, response);
            return;
        }

        String key = req.getHeader("X-Api-Key");
        String secret = req.getHeader("X-Api-Secret");

        Merchant merchant = merchantRepository
                .findByApiKeyAndApiSecret(key, secret)
                .orElseThrow();

        req.setAttribute("merchant", merchant);
        chain.doFilter(request, response);
    }
}
