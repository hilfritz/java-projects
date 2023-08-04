package com.hilfritz.ruleengine.rule;

import org.kie.api.io.Resource;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RuleManager {

    private KieSession drlKSession;
    private KieSession xlsKSession;
    private void initDrlKSession(){
        //Resource resource = ResourceFactory.newClassPathResource("com/hilfritz/ruleengine/Rules.drl", getClass());
        Resource resource = ResourceFactory.newClassPathResource("Rules.drl", getClass());
        drlKSession = new DroolsBeanFactory().getKieSession(resource);
    }

    private void initXlsKSession(){
        //Resource resource = ResourceFactory.newClassPathResource("com/hilfritz/ruleengine/Rules.drl", getClass());
        Resource resource = ResourceFactory.newClassPathResource("offer.xls", getClass());
        xlsKSession = new DroolsBeanFactory().getKieSession(resource);
    }

    @Bean
    public KieSession getDrlKSession(){
        if (drlKSession ==null){
            initDrlKSession();
        }
        return drlKSession;
    }

    @Bean
    public KieSession getXlsKSession() {
        if (xlsKSession==null){
            initXlsKSession();
        }
        return xlsKSession;
    }
}
