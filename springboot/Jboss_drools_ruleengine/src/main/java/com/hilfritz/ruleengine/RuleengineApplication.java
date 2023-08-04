package com.hilfritz.ruleengine;

import com.hilfritz.ruleengine.model.Product;
import com.hilfritz.ruleengine.rule.DroolsBeanFactory;
import com.hilfritz.ruleengine.rule.RuleManager;
import com.hilfritz.ruleengine.util.SimpleLogger;
import jakarta.annotation.PostConstruct;
import org.kie.api.io.Resource;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RuleengineApplication {

	SimpleLogger logger = new SimpleLogger();

	RuleManager ruleManager;
	KieSession drlKSession;
	KieSession xlsKSession;
	DroolsBeanFactory droolsBeanFactory;

	/*
	@Autowired
	public RuleengineApplication(DroolsBeanFactory droolsBeanFactory,RuleManager ruleManager) {
		this.droolsBeanFactory = droolsBeanFactory;
		this.ruleManager = ruleManager;
	}

	 */

	@Autowired
	public RuleengineApplication(DroolsBeanFactory droolsBeanFactory,KieSession drlKSession) {
		this.droolsBeanFactory = droolsBeanFactory;
		this.drlKSession = drlKSession;
	}



	public static void main(String[] args) {
		SpringApplication.run(RuleengineApplication.class, args);
	}


	/**
	 * use @PostConstruct annotation on a method inside the SpringBootDemoApplication class.
	 * This method will be automatically executed after the bean is constructed, and the application context is created.
	 */
	@PostConstruct
	public void init() {
		// Call the test() method explicitly when the application starts
		executeRuleEngineFromDRLFile();
		//executeRuleEngineFromXLS();
	}

	public void executeRuleEngineFromDRLFile(){
		//RuleManager ruleManager = new RuleManager();
		//KieSession ks = ruleManager.getkSession();

		Product gold = new Product("Gold", 1000.0f, 0.0f);
		Product silver = new Product("Silver", 100, 0.0f);
		Product bronze= new Product("Bronze", 50, 0.0f);
		Product diamond= new Product("diamond", 5000, 58f);

		logger.log(">>>>>>>>>>> DATA BEFORE RULE ENGINE >>>>>>>>>>> ");

		logger.log("Gold discount: "+gold.getDiscount());
		logger.log("silver discount: "+silver.getDiscount());
		logger.log("bronze discount: "+bronze.getDiscount());
		logger.log("diamond discount: "+diamond.getDiscount());


		drlKSession.insert(gold);
		drlKSession.insert(silver);
		drlKSession.insert(bronze);
		drlKSession.insert(diamond);
		logger.log("[ruleengine]:  start");
		drlKSession.fireAllRules();
		logger.log("[ruleengine]:  end");

		logger.log(">>>>>>>>>>> DATA AFTER RULE ENGINE >>>>>>>>>>> ");
		logger.log("Gold discount: "+gold.getDiscount());
		logger.log("silver discount: "+silver.getDiscount());
		logger.log("diamond discount: "+diamond.getDiscount());


	}
	public void executeRuleEngineFromXLS(){

		Resource resource = ResourceFactory.newClassPathResource("offer.xls", getClass());
		xlsKSession = new DroolsBeanFactory().getKieSession(resource);

		Product gold = new Product("Gold", 2222, 0.0f);
		Product silver = new Product("Silver", 1111, 0.0f);
		Product bronze= new Product("Bronze", 3333, 0.0f);
		Product diamond= new Product("diamond", 4444, 70f);
		logger.log(">>>>>>>>>>> DATA BEFORE RULE ENGINE >>>>>>>>>>> ");

		logger.log("executeRuleEngineFromXLS(): Gold discount: "+gold.getDiscount());
		logger.log("executeRuleEngineFromXLS(): silver discount: "+silver.getDiscount());
		logger.log("executeRuleEngineFromXLS(): bronze discount: "+bronze.getDiscount());
		logger.log("executeRuleEngineFromXLS(): diamond discount: "+diamond.getDiscount());


		drlKSession.insert(gold);
		drlKSession.insert(silver);
		drlKSession.insert(bronze);
		drlKSession.insert(diamond);
		logger.log("[ruleengine]:  start");
		xlsKSession.fireAllRules();
		logger.log("[ruleengine]:  end");

		logger.log(">>>>>>>>>>> DATA AFTER RULE ENGINE >>>>>>>>>>> ");
		logger.log("executeRuleEngineFromXLS(): Gold discount: "+gold.getDiscount());
		logger.log("executeRuleEngineFromXLS(): silver discount: "+silver.getDiscount());
		logger.log("executeRuleEngineFromXLS(): diamond discount: "+diamond.getDiscount());

	}



}
