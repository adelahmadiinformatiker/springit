package com.adelahmadi.springit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * JPA configuration class to enable auditing features.
 */
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware") // Enable JPA Auditing and specify the AuditorAware bean
public class JpaConfig {

    /*
     * Bean definition for AuditorAware to provide the current auditor (user) for
     * auditing purposes.
     */
    @Bean
    public AuditorAware<String> auditorAware() {
        return new AuditorAwareImpl();
    }
}
