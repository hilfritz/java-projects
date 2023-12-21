package itransport.sysaw.utils;

/**
 *This class implements a Apache FTPSClient for file uploading and downloading.
 * User authentication is not implemented yet.
 */
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import itransport.sysaw.utils.SYSAWPpty;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import org.apache.log4j.Logger;

public class ItptSFTPClient {

    private static final Logger LOG = Logger.getLogger(ItptSFTPClient.class);

    public static byte[] downloadFile(String ipAddress, String path, String filename) {
        Session session = null;
        ChannelSftp sftpChannel = null;

        try {
            JSch jsch = new JSch();
            session = jsch.getSession(SYSAWPpty.sftpUserName, ipAddress, SYSAWPpty.sftpPort);
            session.setPassword(SYSAWPpty.sftpPassword);
            session.setConfig("StrictHostKeyChecking", "no");
            session.connect();

            sftpChannel = (ChannelSftp) session.openChannel("sftp");
            sftpChannel.connect();
            sftpChannel.cd(path);

            LOG.info("Download from SFTP Start path=" + path + ", filename=" + filename);

            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            sftpChannel.get(filename, buffer);

            LOG.info("Download from SFTP End path=" + path + ", filename=" + filename + ", size=" + buffer.size());

            return buffer.toByteArray();

        } catch (Exception ex) {
            LOG.error("Error in downloadFile", ex);
            return null;
        } finally {
            if (sftpChannel != null) {
                sftpChannel.disconnect();
            }

            if (session != null) {
                session.disconnect();
            }
        }
    }

    public static boolean uploadFile(String ipAddress, String path, String filename, String fileOnDisk) {
        Session session = null;
        ChannelSftp sftpChannel = null;

        try {
            JSch jsch = new JSch();
            session = jsch.getSession(SYSAWPpty.sftpUserName, ipAddress, SYSAWPpty.sftpPort);
            session.setPassword(SYSAWPpty.sftpPassword);
            session.setConfig("StrictHostKeyChecking", "no");
            session.connect();

            sftpChannel = (ChannelSftp) session.openChannel("sftp");
            sftpChannel.connect();
            sftpChannel.cd(path);

            LOG.info("Upload to SFTP Start path=" + path + ", filename=" + filename + ", fileOnDisk=" + fileOnDisk);

            sftpChannel.put(new BufferedInputStream(new FileInputStream(fileOnDisk)), filename, ChannelSftp.OVERWRITE);

            LOG.info("Upload to SFTP End path=" + path + ", filename=" + filename + ", fileOnDisk=" + fileOnDisk);

            return true;

        } catch (Exception ex) {
            LOG.error("Error in uploadFile", ex);
            return false;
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
