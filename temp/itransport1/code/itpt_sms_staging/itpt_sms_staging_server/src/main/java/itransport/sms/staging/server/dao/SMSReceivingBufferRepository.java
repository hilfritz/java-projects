package itransport.sms.staging.server.dao;

import java.util.List;
import java.util.UUID;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.core.env.Environment;

import itransport.sms.staging.common.model.constant.SMSSendStatus;
import itransport.sms.staging.common.model.data.SMSReceiving;
import itransport.sms.staging.common.model.data.User;
import itransport.sms.staging.server.util.Constant;

@Repository
public class SMSReceivingBufferRepository {
	private final Logger logger = LoggerFactory.getLogger(SMSReceivingBufferRepository.class);

	@Resource
	private Environment env;
	 
	@Autowired
	private UserRepository userRepo;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public String generateSMSID() {
		UUID uniqueKey = UUID.randomUUID();
		return uniqueKey.toString();
	}

	public List<SMSReceiving> findAllSMSReceivingBuffer() {
		logger.debug("findAllSMSReceivingBuffer()... started.");
		String query = "SELECT * FROM SMS_Staging_SMSReceivingBuffer";
		List<SMSReceiving> SMSReceivingBuffer = jdbcTemplate.query(query,
				new BeanPropertyRowMapper<SMSReceiving>(SMSReceiving.class));
		if (SMSReceivingBuffer.size() > 0)
			logger.info("findAllSMSReceivingBuffer()... ended. [" + SMSReceivingBuffer.size() + "]");
		return SMSReceivingBuffer;
	}

	public List<SMSReceiving> findAllNotSentSMSReceivingBuffer() {
		logger.debug("findAllNotSentSMSReceivingBuffer()... started.");
		String query = "SELECT * FROM SMS_Staging_SMSReceivingBuffer WHERE ((Status = 'FAILED' OR Status = 'NEW') "
				+ "OR (Status = 'SENDING' AND Sent_Time <= CURRENT_TIMESTAMP() - INTERVAL 3 MINUTE)) "
				+ "AND To_User_ID IN "
				+ "(SELECT User_ID FROM SMS_Staging_User WHERE Receiving_IP <> \"\")";
		List<SMSReceiving> SMSReceivingBuffer = jdbcTemplate.query(query,
				new BeanPropertyRowMapper<SMSReceiving>(SMSReceiving.class));
		if (SMSReceivingBuffer.size() > 0)
			logger.info("findAllNotSentSMSReceivingBuffer()... ended. [" + SMSReceivingBuffer.size() + "]");
		return SMSReceivingBuffer;
	}

	public List<SMSReceiving> findSMSReceivingBufferByUserName(String userName) {
		logger.debug("findSMSReceivingBufferByUserName()... started.");
		User user = userRepo.getUserByUserName(userName);
		String query = "SELECT * FROM SMS_Staging_SMSReceivingBuffer WHERE To_User_ID=?";
		List<SMSReceiving> SMSReceivingBuffer = jdbcTemplate.query(query, new Object[] { user.getUser_ID() },
				new BeanPropertyRowMapper<SMSReceiving>(SMSReceiving.class));
		logger.debug("findSMSReceivingBufferByUserName()... ended. [" + SMSReceivingBuffer.size() + "]");
		return SMSReceivingBuffer;
	}

	public String addSMSReceivingBuffer(String receivedID, String receivedNumber, String account, String receivedMSG) {
		logger.debug("addSMSReceivingBuffer()... started." + receivedID);
		int updatedRow = 0;
		java.sql.Timestamp time = new java.sql.Timestamp(System.currentTimeMillis());
		String SMSID = generateSMSID();
		int userID = -1;
		try {
			if (account != null) {
				userID = userRepo.getUserIDByUserName(account);
			}

			String query = "INSERT INTO SMS_Staging_SMSReceivingBuffer (SMS_ID, Received_ID, To_User_ID, Received_Time, "
					+ "From_Number, SMS_Content, Status, Sent_Time) values (?,?,?,?,?,?,?,?)";
			updatedRow = jdbcTemplate.update(query, SMSID, receivedID, userID, time, receivedNumber, receivedMSG,
					SMSSendStatus.NEW.toString(), null);
		} catch (Exception e) {
			logger.error("Failed to insert received SMS into buffer", e);
			return null;
		}
		logger.info("addSMSReceivingBuffer()... ended. (" + updatedRow + "-[" + SMSID + "])");
		return SMSID;
	}

	public boolean updateSendingStatus(String SMSID, SMSSendStatus newStatus) {
		logger.debug("updateSendingStatus()... started. SMSID=" + SMSID);
		if (!isSMSIDExist(SMSID)) {
			logger.warn("updateSendingStatus() cannot be completed because no SMSReceiving with SMSID.");
			return false;
		}
		String query;
		int updated;
		java.sql.Timestamp time = new java.sql.Timestamp(System.currentTimeMillis());
		query = "UPDATE SMS_Staging_SMSReceivingBuffer SET Status=?, Sent_Time=? WHERE SMS_ID=?";
		updated = jdbcTemplate.update(query, newStatus.toString(), time, SMSID);
		logger.debug("updateSendingStatus()... ended. [" + updated + "]");
		return true;
	}

	public boolean isSMSIDExist(String SMSID) {
		logger.debug("isSMSIDExist()... started.");
		if (SMSID == null) {
			logger.warn("isSMSIDExist() cannot be completed because null SMSID.");
			return false;
		}
		String query = "SELECT COUNT(*) FROM SMS_Staging_SMSReceivingBuffer WHERE SMS_ID=?";
		boolean result = jdbcTemplate.queryForObject(query, new Object[] { SMSID }, Integer.class) > 0;
		logger.debug("isSMSIDExist()... ended. [" + result + "]");
		return result;
	}
	
}
