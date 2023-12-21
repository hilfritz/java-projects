package itransport.sms.staging.umhclient.dao;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UMHReceivingSMSRepository {
	private final Logger logger = LoggerFactory.getLogger(UMHReceivingSMSRepository.class);
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public void addUMHSMSReceivingBuffer(String message) {
		logger.info("addUMHSMSReceivingBuffer()... started.");

		java.sql.Timestamp time = new java.sql.Timestamp(System.currentTimeMillis());
		int updatedRow = 0;
		try {
			String query = "INSERT INTO SMS_UMH_ReceivingBuffer (Received_Time, SMS_Content) values (?,?)";
			updatedRow = jdbcTemplate.update(query, time, message);
		} catch (Exception e) {
			logger.error("Failed to insert received SMS into buffer", e);
		}
		logger.info("addUMHSMSReceivingBuffer()... ended. (" + updatedRow + ")");
	}
}
