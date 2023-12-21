package itransport.sms.staging.client.dao;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import itransport.sms.staging.client.dao.entity.CONFIGURATION;

@Repository
public class ConfigurationRepository {
	private final Logger logger = LoggerFactory.getLogger(ConfigurationRepository.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public List<CONFIGURATION> getAllConfiguration() {
		logger.info("getAllConfiguration()... started.");

		String query = "SELECT * FROM CONFIGURATION";
		List<CONFIGURATION> configurationList = jdbcTemplate.query(query,
				new BeanPropertyRowMapper<CONFIGURATION>(CONFIGURATION.class));

		logger.info("getAllConfiguration()... ended. [" + configurationList.size() + "]");
		return configurationList;
	}
	
	public String getConfigurationValue(String key) {
		logger.info("getConfiguration()... started.");
		String query = "SELECT VALUE FROM CONFIGURATION WHERE KEY=?";
		String result = jdbcTemplate.queryForObject(query, new Object[] { key }, String.class);
		logger.info("getConfiguration()... ended.");
		return result;
	}
	
	public boolean addConfiguration(CONFIGURATION configuration) {
		logger.info("addConfiguration()... started.");
		int updatedRow = 0;
		try {
			String query = "INSERT INTO CONFIGURATION (KEY,VALUE,TYPE,DESCRIPTION,GROUP,READONLY) VALUES (?,?,?,?,?,?)";
			updatedRow = jdbcTemplate.update(query, configuration.getKEY(), configuration.getVALUE(),
					configuration.getTYPE(), configuration.getDESCRIPTION(), configuration.getGROUP(),
					configuration.getREADONLY());
		} catch (Exception e) {
			logger.error("Failed to add configuration", e);
			return false;
		}
		logger.info("addConfiguration()... ended.[" + updatedRow + "]");
		return true;
	}
}
