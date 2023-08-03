package com.hilfritz.ruleengine;

import com.hilfritz.ruleengine.model.Product;
import com.hilfritz.ruleengine.rule.DroolsBeanFactory;
import com.hilfritz.ruleengine.rule.RuleManager;
import com.hilfritz.ruleengine.util.SimpleLogger;
import jakarta.annotation.PostConstruct;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RuleengineApplication {

	SimpleLogger logger = new SimpleLogger();

	RuleManager ruleManager;
	DroolsBeanFactory droolsBeanFactory;

	@Autowired
	public RuleengineApplication(DroolsBeanFactory droolsBeanFactory,RuleManager ruleManager) {
		this.droolsBeanFactory = droolsBeanFactory;
		this.ruleManager = ruleManager;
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
		executeRuleEngine();
	}

	public void executeRuleEngine(){
		//RuleManager ruleManager = new RuleManager();
		KieSession ks = ruleManager.getkSession();

		Product gold = new Product("Gold", 1000.0f, 0.0f);
		Product silver = new Product("Silver", 100, 0.0f);
		Product bronze= new Product("Bronze", 50, 0.0f);
		Product diamond= new Product("diamond", 5000, 58f);

		logger.log(">>>>>>>>>>> DATA BEFORE RULE ENGINE >>>>>>>>>>> ");

		logger.log("Gold discount: "+gold.getDiscount());
		logger.log("silver discount: "+silver.getDiscount());
		logger.log("bronze discount: "+bronze.getDiscount());
		logger.log("diamond discount: "+diamond.getDiscount());

		ks.insert(gold);
		ks.insert(silver);
		ks.insert(bronze);
		ks.insert(diamond);
		ks.fireAllRules();

		logger.log(">>>>>>>>>>> DATA AFTER RULE ENGINE >>>>>>>>>>> ");
		logger.log("Gold discount: "+gold.getDiscount());
		logger.log("silver discount: "+silver.getDiscount());
		logger.log("diamond discount: "+diamond.getDiscount());


	}



}
