package itransport.oim.oie.intf.emas;

import java.io.ByteArrayOutputStream;

import org.apache.log4j.Logger;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;

import itransport.byteSeqHolder;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;

public class EMAS_SFTP_Traffic_Alert {
	private static Logger log = Logger.getLogger(EMAS_SFTP_Traffic_Alert.class);

	public static int retrieveEmasTrafficAlertImage(String filename, byteSeqHolder snapshotFile) {
		Session session = null;
		ChannelSftp sftpChannel = null;

		try {
			JSch jsch = new JSch();
			session = jsch.getSession(Configs.getEmasTrafficAlertSftpUsername(), Configs.getEmasTrafficAlertSftpIp(),
					Configs.getEmasTrafficAlertSftpPort());
			session.setPassword(Configs.getEmasTrafficAlertSftpPassword());
			session.setConfig("StrictHostKeyChecking", "no");
			session.setTimeout(5000); // 5 sec
			session.connect();

			sftpChannel = (ChannelSftp) session.openChannel("sftp");
			sftpChannel.connect();
			sftpChannel.cd(Configs.getEmasTrafficAlertSftpRemotePath());

			log.debug("Download from EMAS SFTP Start path=" + Configs.getEmasTrafficAlertSftpRemotePath()
					+ ", filename=" + filename);

			ByteArrayOutputStream buffer = new ByteArrayOutputStream();
			sftpChannel.get(filename, buffer);

			log.debug("Download from EMAS SFTP End path=" + Configs.getEmasTrafficAlertSftpRemotePath() + ", filename="
					+ filename + ", size=" + buffer.size());

			snapshotFile.value = buffer.toByteArray();
			return GlobalVars.RETURN_SUCCESS;
		} catch (Exception ex) {
			log.error("Error in retrieveEmasTrafficAlertImage, filename=" + filename, ex);
			return GlobalVars.RETURN_FAILED;
		} finally {
			if (sftpChannel != null) {
				sftpChannel.disconnect();
			}

			if (session != null) {
				session.disconnect();
			}
		}
	}
}
