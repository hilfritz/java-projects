package com.hilfritz.ruleengine;

import com.hilfritz.ruleengine.util.RuleEngineLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

/**
 * Class is similar functionality with RuleengineApplication.java
 * only different style of implementation
 */
//@SpringBootApplication
public class RuleengineApplication2 implements CommandLineRunner {

	private final RuleEngineLog logger;

	@Autowired
	public RuleengineApplication2(RuleEngineLog logger) {
		this.logger = logger;
	}

	public static void main(String[] args) {
		//SpringApplication.run(RuleengineApplication2.class, args);
	}

	public void executeRuleEngine(){
		logger.log(">>>>>>>>>>>>>>>>");
		logger.log("RuleengineApplication2: executeRuleEngine: Start...");
		logger.log("RuleengineApplication2: executeRuleEngine: End...");
		logger.log(">>>>>>>>>>>>>>>>");
	}

	@Override
	public void run(String... args) throws Exception {
		executeRuleEngine();
	}
}
