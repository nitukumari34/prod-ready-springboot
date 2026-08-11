package com.springboot.nitu.prod_ready_feature.prod_ready_feature.auth;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImpl implements AuditorAware<String> {

    //security context
    //get authentication
    //get the principle
    //get the username
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("Nitu kumari");
    }
}
