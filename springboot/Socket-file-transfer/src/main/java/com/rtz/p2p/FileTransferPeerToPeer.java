package com.rtz.p2p;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.net.Socket;

public class FileTransferPeerToPeer {
    private static final Logger LOG = LoggerFactory.getLogger(FileTransferPeerToPeer.class);
    public boolean sendFile(String ip, int port,File fileToSend) {
        try {
            Socket socket = new Socket(ip, port);
            FileInputStream fileInputStream = new FileInputStream(fileToSend);
            OutputStream outStream = socket.getOutputStream();

            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fileInputStream.read(buffer)) != -1) {
                outStream.write(buffer, 0, bytesRead);
            }

            fileInputStream.close();
            outStream.close();
            LOG.info("File sent successfully.");
        }catch (Exception e){
            //e.printStackTrace();
            //LOG.error("File not sent.", e);
        }

        return false;
    }

    public boolean receiveFile(String ip, int port, String saveDirectoryPath){
        try {
            Socket socket = new Socket(ip, port);
            LOG.info("Waiting for a connection...");
            LOG.info("Connected to " + socket.getInetAddress());

            InputStream inStream = socket.getInputStream();

            // Read the filename from the stream
            ByteArrayOutputStream filenameBuffer = new ByteArrayOutputStream();
            int byteRead;
            while ((byteRead = inStream.read()) != 0) {
                filenameBuffer.write(byteRead);
            }
            String filename = filenameBuffer.toString();

            // Construct the full path where the file will be saved
            String filePath = saveDirectoryPath + File.separator + filename;

            FileOutputStream fileOutStream = new FileOutputStream(filePath);
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inStream.read(buffer)) != -1) {
                fileOutStream.write(buffer, 0, bytesRead);
            }

            fileOutStream.close();
            inStream.close();
            LOG.info("File received successfully: " + filePath);
            return true;
        }catch (Exception e){
            //LOG.error("file not received, ",e);
        }
        return false;
    }
}
