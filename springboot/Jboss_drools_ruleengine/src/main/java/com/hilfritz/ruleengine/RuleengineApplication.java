package com.hilfritz.ruleengine;

import com.hilfritz.ruleengine.model.Product;
import com.hilfritz.ruleengine.rule.DroolsBeanFactory;
import com.hilfritz.ruleengine.rule.RuleManager;
import com.hilfritz.ruleengine.util.RuleEngineLog;
import jakarta.annotation.PostConstruct;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.kie.api.io.Resource;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Qualifier;
@SpringBootApplication
public class RuleengineApplication {

	//RuleEngineLog logger = new RuleEngineLog();
	private static final Logger LOGGER = LogManager.getLogger(RuleEngineLog.class);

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
	public RuleengineApplication(
			DroolsBeanFactory droolsBeanFactory,
			@Qualifier("getDrlKSession") KieSession drlKSession,
			@Qualifier("getXlsKSession") KieSession xlsKSession) {
		this.droolsBeanFactory = droolsBeanFactory;
		this.drlKSession = drlKSession;
		this.xlsKSession = xlsKSession;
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

		LOGGER.info(">>>>>>>>>>> DATA BEFORE RULE ENGINE >>>>>>>>>>> ");

		LOGGER.info("Gold discount: "+gold.getDiscount());
		LOGGER.info("silver discount: "+silver.getDiscount());
		LOGGER.info("bronze discount: "+bronze.getDiscount());
		LOGGER.info("diamond discount: "+diamond.getDiscount());


		drlKSession.insert(gold);
		drlKSession.insert(silver);
		drlKSession.insert(bronze);
		drlKSession.insert(diamond);
		LOGGER.info("[ruleengine]:  start");
		drlKSession.fireAllRules();
		LOGGER.info("[ruleengine]:  end");

		LOGGER.info(">>>>>>>>>>> DATA AFTER RULE ENGINE >>>>>>>>>>> ");
		LOGGER.info("Gold discounts: "+gold.getDiscount());
		LOGGER.info("silver discount: "+silver.getDiscount());
		LOGGER.info("diamond discount: "+diamond.getDiscount());


	}
	public void executeRuleEngineFromXLS(){

		Resource resource = ResourceFactory.newClassPathResource("offer.xls", getClass());
		xlsKSession = new DroolsBeanFactory().getKieSession(resource);

		Product gold = new Product("Gold", 2222, 0.0f);
		Product silver = new Product("Silver", 1111, 0.0f);
		Product bronze= new Product("Bronze", 3333, 0.0f);
		Product diamond= new Product("diamond", 4444, 70f);
		LOGGER.info(">>>>>>>>>>> DATA BEFORE RULE ENGINE >>>>>>>>>>> ");

		LOGGER.info("executeRuleEngineFromXLS(): Gold discount: "+gold.getDiscount());
		LOGGER.info("executeRuleEngineFromXLS(): silver discount: "+silver.getDiscount());
		LOGGER.info("executeRuleEngineFromXLS(): bronze discount: "+bronze.getDiscount());
		LOGGER.info("executeRuleEngineFromXLS(): diamond discount: "+diamond.getDiscount());


		drlKSession.insert(gold);
		drlKSession.insert(silver);
		drlKSession.insert(bronze);
		drlKSession.insert(diamond);
		LOGGER.info("[ruleengine]:  start");
		xlsKSession.fireAllRules();
		LOGGER.info("[ruleengine]:  end");

		LOGGER.info(">>>>>>>>>>> DATA AFTER RULE ENGINE >>>>>>>>>>> ");
		LOGGER.info("executeRuleEngineFromXLS(): Gold discount: "+gold.getDiscount());
		LOGGER.info("executeRuleEngineFromXLS(): silver discount: "+silver.getDiscount());
		LOGGER.info("executeRuleEngineFromXLS(): diamond discount: "+diamond.getDiscount());

	}



}
