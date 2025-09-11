package com.adelahmadi.springit.config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

/**
 * Configuration class to set up custom validation with Spring's application
 * context.
 */
@Configuration // Marks this class as a configuration class
public class ValidationConfig {

    /*
     * Configure a LocalValidatorFactoryBean to integrate with Spring's
     * application context for dependency injection in validators
     */
    @Bean
    public LocalValidatorFactoryBean validator(ApplicationContext applicationContext) {
        LocalValidatorFactoryBean localValidatorFactoryBean = new LocalValidatorFactoryBean();
        localValidatorFactoryBean.setConstraintValidatorFactory(
                new org.springframework.validation.beanvalidation.SpringConstraintValidatorFactory(
                        applicationContext.getAutowireCapableBeanFactory()));
        return localValidatorFactoryBean;
    }
}
