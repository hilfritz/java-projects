package itransport.sms.staging.client.dao;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import itransport.sms.staging.client.dao.entity.SMS_SENDING_BUFFER;
import itransport.sms.staging.common.model.constant.SMSSendStatus;

@Repository
public class SendingSMSRepository {
	private final Logger logger = LoggerFactory.getLogger(SendingSMSRepository.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public String generateSMSID() {
		UUID uniqueKey = UUID.randomUUID();
		return uniqueKey.toString();
	}
	
	public boolean isSMSIDExist(String SMSID) {
		logger.info("isSMSIDExist()... started.");
		if (SMSID == null) {
			logger.warn("isSMSIDExist() cannot be completed because null SMSID.");
			return false;
		}
		String query = "SELECT COUNT(*) FROM SMS_SENDING_BUFFER WHERE SMS_ID=?";
		boolean result = jdbcTemplate.queryForObject(query, new Object[] { SMSID }, Integer.class) > 0;
		logger.info("isSMSIDExist()... ended. [" + result + "]");
		return result;
	}

	public List<SMS_SENDING_BUFFER> loadAllSendingSMS() {
		logger.info("loadAllSendingSMS()... started.");

		String query = "SELECT * FROM SMS_SENDING_BUFFER";
		List<SMS_SENDING_BUFFER> SMSBufferList = jdbcTemplate.query(query,
				new BeanPropertyRowMapper<SMS_SENDING_BUFFER>(SMS_SENDING_BUFFER.class));

		logger.info("loadAllSendingSMS()... ended. [" + SMSBufferList.size() + "]");
		return SMSBufferList;
	}

	public String addSMSSendingRequest(String username, String number, String message) {
		logger.info("addSMSSendingRequest()... started.");

		String SMSID = generateSMSID();
		java.sql.Timestamp time = new java.sql.Timestamp(System.currentTimeMillis());
		int updatedRow = 0;
		try {
			String query = "INSERT INTO SMS_SENDING_BUFFER (SMS_ID, PHONE_NUMBER, CONTENT, STATUS, USER_NAME, REQUEST_TIME, FORWARD_TIME, SENT_TIME, GATEWAY_INFO) values (?,?,?,?,?,?,?,?,?)";
			updatedRow = jdbcTemplate.update(query, SMSID, number, message, SMSSendStatus.SENDING.toString(), username,
					time, time, 0, null);
		} catch (Exception e) {
			logger.error("Failed to insert SMS Request into buffer", e);
			return null;
		}
		logger.info("addSMSSendingRequest()... ended. (" + updatedRow + "-[" + SMSID + "])");
		return SMSID;
	}
	
	public boolean updateSendingStatus(String SMSID, SMSSendStatus newStatus, String gatewayInfo) {
		logger.info("updateSendingStatus()... started. SMSID=" + SMSID);
		if (!isSMSIDExist(SMSID)) {
			logger.warn("updateSendingStatus() cannot be completed because no SMSSending with SMSID.");
			return false;
		}
		String query;
		int updated;
		if (newStatus.equals(SMSSendStatus.SENT)) {
			java.sql.Timestamp time = new java.sql.Timestamp(System.currentTimeMillis());
			query = "UPDATE SMS_SENDING_BUFFER SET STATUS=?, SENT_TIME=?, GATEWAY_INFO=? WHERE SMS_ID=?";
			updated = jdbcTemplate.update(query, newStatus.toString(), time, gatewayInfo, SMSID);
		} else {
			query = "UPDATE SMS_SENDING_BUFFER SET STATUS=?, GATEWAY_INFO=? WHERE SMS_ID=?";
			updated = jdbcTemplate.update(query, newStatus.toString(), gatewayInfo, SMSID);
		}
		logger.info("updateSendingStatus()... ended. [" + updated + "]");
		return true;
	}
}
