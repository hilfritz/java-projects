package com.hilfritz.ruleengine.rule;

import org.kie.api.io.Resource;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;

public class RuleManager {

    private KieSession kSession;
    private void init(){
        //Resource resource = ResourceFactory.newClassPathResource("com/hilfritz/ruleengine/Rules.drl", getClass());
        Resource resource = ResourceFactory.newClassPathResource("Rules.drl", getClass());
        kSession = new DroolsBeanFactory().getKieSession(resource);
    }

    public KieSession getkSession(){
        if (kSession==null){
            init();
        }
        return kSession;
    }
}
