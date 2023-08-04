package com.hilfritz.ruleengine.rule;

import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.io.Resource;
import org.kie.api.io.ResourceType;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class RuleManager {

    private KieSession drlKSession;
    private KieSession xlsKSession;
    private void initDrlKSession(){
        //Resource resource = ResourceFactory.newClassPathResource("com//hilfritz//ruleengine//Rules.drl", getClass());
        Resource resource = ResourceFactory.newClassPathResource("Rules.drl", getClass());
        drlKSession = new DroolsBeanFactory().getKieSession(resource);
    }

    /**
     * Allows loading of custom path of .drl rule file
     * Manual way
     */
    private void initDrlKSessionFromCustomPath(){
        KieServices kieServices = KieServices.Factory.get();
        KieFileSystem kfs = kieServices.newKieFileSystem();
        //FORMULATE THE PATH TO THE DRL FILE
        String currentPath = System.getProperty("user.dir");    //USER CURRENT PATH
        System.out.println("initDrlKSessionFromCustomPath(): Current working directory: " + currentPath);
        Path srcPath = Paths.get(currentPath, "src");
        Path mainPath = Paths.get(srcPath.toString(), "main");
        Path rscsPath = Paths.get(mainPath.toString(), "resources");
        File file = new File(rscsPath.toString()+"/com/hilfritz/ruleengine/Rules.drl");
        System.out.println("initDrlKSessionFromCustomPath(): rules path: " + file.getAbsolutePath());
        org.kie.api.io.Resource resource = kieServices.getResources().newFileSystemResource(file).setResourceType(ResourceType.DRL);
        kfs.write(resource);
        KieBuilder Kiebuilder = kieServices.newKieBuilder(kfs);
        Kiebuilder.buildAll();
        KieContainer kieContainer = kieServices.newKieContainer(kieServices.getRepository().getDefaultReleaseId());
        drlKSession = kieContainer.newKieSession();
    }

    private void initDrlKSessionFromCustomPath2(){
        Resource resource = ResourceFactory.newClassPathResource("com/hilfritz/ruleengine/Rules.drl", getClass());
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
            //BOTH METHOD CALLS BELOW LOADS DRL RULES FILE
            //initDrlKSession();
            //initDrlKSessionFromCustomPath();
            initDrlKSessionFromCustomPath2();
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
