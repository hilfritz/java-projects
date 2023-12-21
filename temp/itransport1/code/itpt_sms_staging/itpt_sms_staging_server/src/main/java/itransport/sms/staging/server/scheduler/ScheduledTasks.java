package itransport.sms.staging.server.scheduler;

import static itransport.sms.staging.server.util.Constant.BYPASS_OTP;
import static itransport.sms.staging.common.model.constant.SMSSendStatus.SENDING;
import java.util.List;
import java.util.UUID;

import itransport.sms.staging.server.controller.ConfigurationController;
import org.springframework.context.ApplicationContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import itransport.sms.staging.common.model.data.SMSReceiving;
import itransport.sms.staging.common.model.data.SMSSending;
import itransport.sms.staging.server.dao.SMSReceivingBufferRepository;
import itransport.sms.staging.server.dao.SMSSendingBufferRepository;
import itransport.sms.staging.server.task.HandlingSMSReceivingTask;
import itransport.sms.staging.server.task.HandlingSMSSendingTask;

@Component
public class ScheduledTasks {
	private static final Logger logger = LoggerFactory.getLogger(ScheduledTasks.class);

	@Autowired
	private TaskExecutor taskExecutor;

	@Autowired
	private SMSSendingBufferRepository sendRepo;

	@Autowired
	private SMSReceivingBufferRepository receiveRepo;

	@Autowired
	private ApplicationContext applicationContext;

	@Scheduled(fixedDelayString = "${schedulerFixedInterval}", initialDelay = 10000)
	public void scheduleTaskWithFixedRate() {
		String threadUUID = UUID.randomUUID().toString();
		logger.info("Start Handling sending SMS task wake up: thread-uuid="+threadUUID);
		handleSendingTask(threadUUID);
		logger.info("End Handling sending SMS task wake up: thread-uuid="+threadUUID);
		logger.info("Start Handling Receiving SMS task wake up: thread-uuid="+threadUUID);
		handleReceivingTask();
		logger.info("End Handling Receiving SMS task wake up: thread-uuid="+threadUUID);
	}

	public void handleSendingTask(String threadUUID) {
		int maxRetry = ConfigurationController.getInstance().getMaxRetry();
		int sendSmsHttpsConnectTimeoutMs = ConfigurationController.getInstance().getSendSmsHttpsConnectTimeoutMs();
		int sendSmsHttpsReadTimeoutMs = ConfigurationController.getInstance().getSendSmsHttpsReadTimeoutMs();
		//List<SMSSending> allNotSentSMSs = sendRepo.findAllNotSentSMSSendingBuffer();
		List<SMSSending> allNotSentSMSs = sendRepo.findAllNotSentWithoutSendingStatusSMSSendingBuffer();
		boolean informNumberIsBlock = false;
		for (SMSSending sms : allNotSentSMSs) {
			if (sms.getSMS_Content().toUpperCase().contains(BYPASS_OTP)) {
				logger.info("By passing OTP message phone={}, content={}", sms.getPhone_Number(), sms.getSMS_Content());
				sendRepo.updateSendingStatus(sms.getSMS_ID(), SENDING, -1);
				HandlingSMSSendingTask sendingTask = applicationContext.getBean(HandlingSMSSendingTask.class);
				sendingTask.setSendSmsHttpsConnectTimeoutMs(sendSmsHttpsConnectTimeoutMs);
				sendingTask.setSendSmsHttpsReadTimeoutMs(sendSmsHttpsReadTimeoutMs);
				sendingTask.setMaxRetry(maxRetry);
				sendingTask.setParentThreadUUID(threadUUID);
				sendingTask.setSMS(sms);
				taskExecutor.execute(sendingTask);
			} else {
				logger.info("Verify normal for exceed certain number message phone={}, content={}", sms.getPhone_Number(), sms.getSMS_Content());
				if ((!sendRepo.isPhoneNumberBlock(sms.getPhone_Number(), sms.getSMS_ID()))) {
					informNumberIsBlock = sendRepo.checkRequiredToBlockPhoneNumber(sms.getPhone_Number(),
							sms.getSMS_ID());
					if (!informNumberIsBlock) {
						sendRepo.updateSendingStatus(sms.getSMS_ID(), SENDING, -1);
						HandlingSMSSendingTask sendingTask = applicationContext.getBean(HandlingSMSSendingTask.class);
						sendingTask.setSendSmsHttpsReadTimeoutMs(sendSmsHttpsReadTimeoutMs);
						sendingTask.setSendSmsHttpsConnectTimeoutMs(sendSmsHttpsConnectTimeoutMs);
						sendingTask.setMaxRetry(maxRetry);
						sendingTask.setParentThreadUUID(threadUUID);
						sendingTask.setSMS(sms);
						taskExecutor.execute(sendingTask);
					} else {
						logger.info("Sending To LTA as the number exceed certain limits. ");
						for (SMSSending smsSending : sendRepo.getAdministratorAccount()) {
							smsSending.setSMS_Content(sendRepo.formartContendForAdmin(smsSending.getSMS_Content(),
									sms.getPhone_Number()));
							HandlingSMSSendingTask sendingTask = applicationContext
									.getBean(HandlingSMSSendingTask.class);
							sendingTask.setSendSmsHttpsReadTimeoutMs(sendSmsHttpsReadTimeoutMs);
							sendingTask.setSendSmsHttpsConnectTimeoutMs(sendSmsHttpsConnectTimeoutMs);
							sendingTask.setMaxRetry(maxRetry);
							sendingTask.setParentThreadUUID(threadUUID);
							sendingTask.setSMS(smsSending);
							taskExecutor.execute(sendingTask);
						}
					}
				} else {
					logger.info("SMS did not send out due to exceed certain number");
				}
			}

		}
	}

	private void handleReceivingTask() {
		List<SMSReceiving> allNotSentSMSs = receiveRepo.findAllNotSentSMSReceivingBuffer();
		for (SMSReceiving sms : allNotSentSMSs) {
			receiveRepo.updateSendingStatus(sms.getSMS_ID(), SENDING);
			HandlingSMSReceivingTask sendingTask = applicationContext.getBean(HandlingSMSReceivingTask.class);
			sendingTask.setSMS(sms);
			taskExecutor.execute(sendingTask);
		}
	}
}
