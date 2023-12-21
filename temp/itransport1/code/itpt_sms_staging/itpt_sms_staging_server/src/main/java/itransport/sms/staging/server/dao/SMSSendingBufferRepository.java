package itransport.sms.staging.server.dao;

import java.sql.PreparedStatement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import javax.annotation.Resource;
import javax.management.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import itransport.sms.staging.common.model.constant.SMSSendStatus;
import itransport.sms.staging.common.model.data.SMSSending;
import itransport.sms.staging.common.model.data.User;
import itransport.sms.staging.server.controller.ConfigurationController;
import itransport.sms.staging.server.util.Constant;

@Repository
public class SMSSendingBufferRepository {
	private final Logger logger = LoggerFactory.getLogger(SMSSendingBufferRepository.class);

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

	public String formartContendForAdmin(String smsContent, String phoneNumber) {
		smsContent = smsContent.replaceAll(Constant.XX_NUMBERS,
				ConfigurationController.getInstance().getThreshold_count());
		smsContent = smsContent.replaceAll(Constant.YY_HOURS,
				ConfigurationController.getInstance().getThreshold_hour());
		smsContent = smsContent.replaceAll(Constant.BLOCK_PHONE_NUMBER, phoneNumber);
		logger.info("formartContendForAdmin()... ended. [" + smsContent + "]");
		return smsContent;
	}

	public List<SMSSending> findAllSMSSendingBuffer() {
		logger.debug("findAllSMSSendingBuffer()... started.");
		String query = "SELECT * FROM SMS_Staging_SMSSendingBuffer";
		List<SMSSending> SMSSendingBuffer = jdbcTemplate.query(query,
				new BeanPropertyRowMapper<SMSSending>(SMSSending.class));
		if (SMSSendingBuffer.size() > 0)
			logger.info("findAllSMSSendingBuffer()... ended. [" + SMSSendingBuffer.size() + "]");
		return SMSSendingBuffer;
	}

	/**
	 * added on: April 4, 2022
	 * @return
	 */
	public List<SMSSending> findAllNotSentWithoutSendingStatusSMSSendingBuffer() {
		logger.debug("findAllNotSentWithoutSendingStatusSMSSendingBuffer()... started.");
		String query = "SELECT * FROM SMS_Staging_SMSSendingBuffer WHERE (Status = 'FAILED' OR Status = 'NEW')";
		List<SMSSending> SMSSendingBuffer = jdbcTemplate.query(query,
				new BeanPropertyRowMapper<SMSSending>(SMSSending.class));
		if (SMSSendingBuffer.size() > 0)
			logger.info("findAllNotSentWithoutSendingStatusSMSSendingBuffer()... ended. [" + SMSSendingBuffer.size() + "]");
		return SMSSendingBuffer;
	}

	public List<SMSSending> findAllNotSentSMSSendingBuffer() {
		logger.debug("findAllNotSentSMSSendingBuffer()... started.");
		String query = "SELECT * FROM SMS_Staging_SMSSendingBuffer WHERE (Status = 'FAILED' OR Status = 'NEW') OR "
				+ "(Status = 'SENDING' AND Sent_Time <= CURRENT_TIMESTAMP() - INTERVAL 3 MINUTE)";
		List<SMSSending> SMSSendingBuffer = jdbcTemplate.query(query,
				new BeanPropertyRowMapper<SMSSending>(SMSSending.class));
		if (SMSSendingBuffer.size() > 0)
			logger.info("findAllNotSentSMSSendingBuffer()... ended. [" + SMSSendingBuffer.size() + "]");
		return SMSSendingBuffer;
	}

	public boolean isSMSIDExist(String SMSID) {
		logger.debug("isSMSIDExist()... started.");
		if (SMSID == null) {
			logger.warn("isSMSIDExist() cannot be completed because null SMSID.");
			return false;
		}
		String query = "SELECT COUNT(*) FROM SMS_Staging_SMSSendingBuffer WHERE SMS_ID=?";
		boolean result = jdbcTemplate.queryForObject(query, new Object[] { SMSID }, Integer.class) > 0;
		logger.debug("isSMSIDExist()... ended. [" + result + "]");
		return result;
	}

	public SMSSending getSMSSendingByID(String SMSID) {
		logger.debug("getSMSSendingByID()... started. SMSID=" + SMSID);
		if (SMSID == null) {
			logger.warn("getSMSSendingByID() cannot be completed because null SMSID.");
			return null;
		}
		String query = "SELECT * FROM SMS_Staging_SMSSendingBuffer WHERE SMS_ID=?";
		SMSSending SMSStatus = jdbcTemplate.queryForObject(query, new Object[] { SMSID }, SMSSending.class);
		logger.debug("getSMSSendingByID()... ended.");
		return SMSStatus;
	}

	public boolean updateSendingStatus(String SMSID, SMSSendStatus newStatus, int reponseCode) {
		logger.debug("updateSendingStatus()... started. SMSID=" + SMSID);
		String lta_SMSId = env.getProperty(Constant.LTA_USER_SMSID);
		String mydelim = Constant.DELIM;
		StringTokenizer smsIds = new StringTokenizer(lta_SMSId, mydelim);
		while (smsIds.hasMoreTokens()) {
			if (SMSID.equalsIgnoreCase(smsIds.nextToken())) {
				logger.warn("SMS Id will not be updated as SMS id belong to LTA");
				return true;
			}
		}
		if (!isSMSIDExist(SMSID)) {
			logger.warn("updateSendingStatus() cannot be completed because no SMSSending with SMSID.");
			return false;
		}
		String query;
		int updated;
		java.sql.Timestamp time = new java.sql.Timestamp(System.currentTimeMillis());
		query = "UPDATE SMS_Staging_SMSSendingBuffer SET Status=?, Sent_time=?, Received_Status=? WHERE SMS_ID=?";
		updated = jdbcTemplate.update(query, newStatus.toString(), time, reponseCode, SMSID);
		logger.debug("updateSendingStatus()... ended. [" + updated + "]");
		return true;
	}

	public boolean updateSendingStatus(List<Object[]> SMSID_newStatus) {
		logger.debug("updateSendingStatus()... started. size=" + SMSID_newStatus.size());
		String query = "UPDATE SMS_Staging_SMSSendingBuffer SET Status=? WHERE SMS_ID=?";
		int[] updated = jdbcTemplate.batchUpdate(query, SMSID_newStatus);
		for (int i = 0; i < updated.length; i++) {
			if (updated[i] <= 0) {
				logger.warn("updateSendingStatus adnormal result ==> SMSID[" + SMSID_newStatus.get(i)[0]
						+ "], newStatus[" + SMSID_newStatus.get(i)[1] + "] is only updated -" + updated[i] + ";");
			}
		}
		logger.debug("updateSendingStatus()... ended. [" + updated + "]");
		return true;
	}

	public String addSMSSendingRequest(String sender, String number, String message) {
		logger.debug("addSMSSendingRequest()... started. " + sender + "|" + number + "|" + message);
		boolean checkStatus = toRemoveIfExceedsCertainHours(number);
		String SMSID = generateSMSID();
		java.sql.Timestamp time = new java.sql.Timestamp(System.currentTimeMillis());
		int updatedRow = 0;
		try {
			User user = userRepo.getUserByUserName(sender);
			String query = "INSERT INTO SMS_Staging_SMSSendingBuffer (SMS_ID, User_ID, Received_Time, Phone_Number, SMS_Content, Status, Sent_Time, Received_Status) values (?,?,?,?,?,?,?,?)";
			if (checkStatus)
				updatedRow = jdbcTemplate.update(query, SMSID, user.getUser_ID(), time, number, message,
						SMSSendStatus.NEW.toString(), null, null);
			else
				updatedRow = jdbcTemplate.update(query, SMSID, user.getUser_ID(), time, number, message,
						SMSSendStatus.BLOCK.toString(), new Date(), Constant.RECEIVED_CODE);
		} catch (Exception e) {
			logger.info("Failed to insert SMS Request into buffer", e);
			return null;
		}
		logger.info("addSMSSendingRequest()... ended. (" + updatedRow + "-[" + SMSID + "])");
		// return getSMSSendingByID(SMSID);
		return SMSID;
	}

	public boolean checkRequiredToBlockPhoneNumber(String phoneNumber, String smsId) {
		String query = "SELECT * FROM SMS_Staging_SMSSendingBuffer WHERE (Phone_Number = " + phoneNumber + ") and "
				+ "( Sent_Time >= CURRENT_TIMESTAMP() - INTERVAL "
				+ ConfigurationController.getInstance().getThreshold_hour()
				+ " HOUR and Status = 'SENT' ) ORDER BY Sent_Time DESC ";
		logger.debug("Query String =" + query);
		List<SMSSending> SMSSendingBuffer = jdbcTemplate.query(query,
				new BeanPropertyRowMapper<SMSSending>(SMSSending.class));
		boolean checker = false;
		logger.debug("Data Size =" + SMSSendingBuffer.size());
		if (!SMSSendingBuffer.isEmpty()) {
			if (SMSSendingBuffer.size() > Integer
					.parseInt(ConfigurationController.getInstance().getThreshold_count())) {
				checker = true;
				updateBlockPhoneNumberStatus(phoneNumber);
			}
		}

		logger.info("SMS_Staging_SMSSendingBuffer checkRequiredToBlockPhoneNumber()... ended. [checker: " + checker
				+ ", Phone_Number: " + phoneNumber + "]");
		return checker;
	}

	public boolean isPhoneNumberBlock(String phoneNumber, String smsId) {
		String query = "SELECT * FROM SMS_Staging_SMSSendingBuffer WHERE (Phone_Number = " + phoneNumber + ") AND "
				+ " Status = 'BLOCK' AND Sent_Time >= CURRENT_TIMESTAMP() - INTERVAL "
				+ ConfigurationController.getInstance().getThreshold_hour() + " HOUR ORDER BY Sent_Time DESC ";
		List<SMSSending> SMSSendingBuffer = jdbcTemplate.query(query,
				new BeanPropertyRowMapper<SMSSending>(SMSSending.class));
		boolean checker = false;

		if (!SMSSendingBuffer.isEmpty()) {
			checker = true;
		}

		logger.info("SMS_Staging_SMSSendingBuffer isPhoneNumberBlock()... ended. [checker: " + checker
				+ ", Phone_Number: " + phoneNumber + "]");
		return checker;
	}

	private boolean toRemoveIfExceedsCertainHours(String phoneNumber) {
		String queryMin = "SELECT TIMESTAMPDIFF(HOUR, MIN(Sent_Time), MAX(Sent_Time)) FROM SMS_Staging_SMSSendingBuffer WHERE (Phone_Number = "
				+ phoneNumber + ") AND " + " Status = '" + SMSSendStatus.BLOCK.toString()
				+ "' AND Sent_Time >= CURRENT_TIMESTAMP() - INTERVAL "
				+ (Integer.parseInt(ConfigurationController.getInstance().getThreshold_hour()) * 2) + " HOUR ";
		String hourDiff = jdbcTemplate.queryForObject(queryMin, String.class);
		boolean check = true;
		logger.info(
				"SMS_Staging_SMSSendingBuffer toRemoveIfExceedsCertainHours()... ended. [hourDiff: " + hourDiff + "]");
		if (hourDiff != null) {
			try {
				Integer timeDiff = Integer.parseInt(hourDiff);
				logger.info("SMS_Staging_SMSSendingBuffer toRemoveIfExceedsCertainHours()... ended. [timeDiff: "
						+ timeDiff + "]");
				if (timeDiff <= Integer.parseInt(ConfigurationController.getInstance().getThreshold_hour())) {
					check = false;
				}
			} catch (Exception e) {
				logger.error(e.getMessage());
			}
		}
		logger.info("SMS_Staging_SMSSendingBuffer toRemoveIfExceedsCertainHours()... ended. [checker: " + check
				+ ", Phone_Number: " + phoneNumber + "]");
		return check;
	}

	public boolean updateBlockPhoneNumberStatus(String phoneNumber) {
		java.sql.Timestamp time = new java.sql.Timestamp(System.currentTimeMillis());
		String query = "UPDATE SMS_Staging_SMSSendingBuffer SET Status=?, Sent_Time=?, Received_Status=? WHERE Phone_Number=? AND (Status=? OR Status=? ) ";
		int updated = jdbcTemplate.update(query, SMSSendStatus.BLOCK.toString(), time, Constant.RECEIVED_CODE,
				phoneNumber, SMSSendStatus.SENDING.toString(), SMSSendStatus.NEW.toString());
		logger.info("updateBlockPhoneNumberStatus()... ended. [" + updated + "]");
		return true;
	}

	public List<SMSSending> getAdministratorAccount() {
		logger.info("getAdministratorAccount()... started." + SMSSendStatus.ADMINISTRA.toString());
		String query = "SELECT * FROM SMS_Staging_SMSSendingBuffer WHERE Status='" + SMSSendStatus.ADMINISTRA.toString()
				+ "'";
		List<SMSSending> SMSStatus = jdbcTemplate.query(query, new BeanPropertyRowMapper<SMSSending>(SMSSending.class));
		logger.info("getAdministratorAccount()... ended.");
		return SMSStatus;
	}

}
