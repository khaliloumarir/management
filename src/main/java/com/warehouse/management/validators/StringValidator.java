package com.warehouse.management.validators;

import org.owasp.html.HtmlPolicyBuilder;
import org.owasp.html.PolicyFactory;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StringValidator implements ConstraintValidator<StringObject,String> {
    private static final PolicyFactory POLICY = new HtmlPolicyBuilder().toFactory();

    @Override
    public boolean isValid(String name,ConstraintValidatorContext context){
        if(name==null) return true;

        
        String sanitized=POLICY.sanitize(name);

        return sanitized.equals(name);
    }
}
