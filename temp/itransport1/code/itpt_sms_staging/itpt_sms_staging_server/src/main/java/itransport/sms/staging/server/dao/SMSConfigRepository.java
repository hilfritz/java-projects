package itransport.sms.staging.server.dao;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SMSConfigRepository {
	private final Logger logger = LoggerFactory.getLogger(SMSConfigRepository.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public String getConfiguration(String key) {
		logger.debug("getConfiguration()... started. Key[" + key + "]");

		String value = null;
		String query = "SELECT ConfigValue FROM SMS_Staging_Configuration WHERE ConfigKey=?";
		value = jdbcTemplate.queryForObject(query, new Object[] { key }, String.class);

		logger.debug("getConfiguration()... ended.");

		return value;
	}

	public static boolean isConfigurationStringEmpty(String value){
		if (value==null){
			return true;
		}
		return value.isEmpty();
	}

}
