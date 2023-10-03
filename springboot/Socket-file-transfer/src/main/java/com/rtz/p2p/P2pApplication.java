package com.rtz.p2p;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;
import java.net.Socket;

@SpringBootApplication
public class P2pApplication implements CommandLineRunner {
	private static final String MODE_SENDER = "sender";
	private static final String MODE_RECEIVER = "receiver";

	private static final Logger LOG = LoggerFactory.getLogger(P2pApplication.class);
	FolderUtil folderUtil = new FolderUtil();
	DateUtil dateUtil = new DateUtil();

	private final AppConfig appConfig;

	@Autowired
	public P2pApplication(AppConfig appConfig) {
		this.appConfig = appConfig;
	}

	public static void main(String[] args) {
		SpringApplication.run(P2pApplication.class, args);
	}



	@Override
	public void run(String... args) throws Exception {
		FileTransferPeerToPeer p2p = new FileTransferPeerToPeer();

		LOG.info(" [property] START");
		String appName = appConfig.getAppName();
		String ipForPeer = appConfig.getIpForPeer();
		String sendFilePath = appConfig.getSendFilePath();
		String sendFolderPath = appConfig.getSendFolderPath();
		String receiveFilePath = appConfig.getReceiveFilePath();
		String receiveFolderPath = appConfig.getReceiveFolderPath();
		String mode = appConfig.getMode();
		String port = appConfig.getPort();
		LOG.info(" [property] appName="+appName);
		LOG.info(" [property] ipForPeer="+ipForPeer);
		LOG.info(" [property] sendFilePath="+sendFilePath);
		LOG.info(" [property] sendFolderPath="+sendFolderPath);
		LOG.info(" [property] receiveFilePath="+receiveFilePath);
		LOG.info(" [property] receiveFolderPath="+receiveFolderPath);
		LOG.info(" [property] mode="+mode);
		LOG.info(" [property] END");
		LOG.info(" [init-folders] START");
		folderUtil.createFolderStructure(sendFolderPath);
		LOG.info(" [init-folders] send folder "+(folderUtil.isFolderExist(sendFilePath)?"exist": "error - not existing"));
		folderUtil.createFolderStructure(receiveFolderPath);
		LOG.info(" [init-folders] receive folder "+(folderUtil.isFolderExist(receiveFolderPath)?"exist": "error - not existing"));
		LOG.info(" [init-folders] END");
		if (mode.equalsIgnoreCase(MODE_SENDER)){
			LOG.info("[Send] start");
			File file = new File(sendFilePath);
			if (file.exists()){
				LOG.info("[Send] sending file: "+sendFilePath);
			}else{
				LOG.info("[Send] no file to send, terminating ... ");
				System.exit(0);
				return;
			}

			LOG.info("[Send] start");

			int retry = 0;
			boolean res = false;
			long start = System.currentTimeMillis();
			while (!res) {
				Thread.sleep(1000);
				if (retry>0){
					LOG.info("[Send] retry times: "+retry);
				}
				retry++;
				res = p2p.sendFile(ipForPeer, Integer.parseInt(port), new File(sendFilePath));
			}
			LOG.info("[Send] end - took: "+dateUtil.calculateMillisecondDifference(System.currentTimeMillis(), start));

		}else if (mode.equalsIgnoreCase(MODE_RECEIVER)){
			LOG.info("[Receive] start");
			int retry = 0;
			boolean res = false;
			long start = System.currentTimeMillis();
			while (!res) {
				Thread.sleep(1000);
				if (retry>0){
					LOG.info("[Receive] retry times: "+retry);
				}
				retry++;
				res = p2p.receiveFile(ipForPeer, Integer.parseInt(port), receiveFolderPath);
			}
			LOG.info("[Receive] end - took: "+dateUtil.calculateMillisecondDifference(System.currentTimeMillis(), start));
		}else {
			LOG.error("Usage: java mode [sender|receiver]");
		}

	}
}
