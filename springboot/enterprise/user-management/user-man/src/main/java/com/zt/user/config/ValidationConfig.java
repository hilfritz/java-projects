package com.zt.user.config;

import org.hibernate.validator.HibernateValidator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

@Configuration
public class ValidationConfig {
    @Bean
    public LocalValidatorFactoryBean validatorFactoryBean() {
        LocalValidatorFactoryBean validatorFactoryBean = new LocalValidatorFactoryBean();
        validatorFactoryBean.setProviderClass(HibernateValidator.class);
        return validatorFactoryBean;
        //ValidatorFactoryBean validatorFactoryBean = new ValidatorFactoryBean();
        //validatorFactoryBean.setProviderClass(HibernateValidator.class); // Remove this line
        //return validatorFactoryBean;
    }
}