package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;

import java.util.UUID;

@Component
@Scope("prototype")
public class HandlingSMSSendingTask implements Runnable {
    private static final Logger logger = LoggerFactory.getLogger(HandlingSMSSendingTask.class);
    String threadId = null;
    String parentThreadUUID = null;
    String taskUUID = null;
    @Override
    public void run() {
        //DO LONG WORK HERE
        testUrl();
    }


    public void testUrl(){
        String uuid = String.valueOf(UUID.randomUUID());
        try {
            String parentThreadUUID = getParentThreadUUID();

            String sendingURL = "http://127.0.0.1:5000/users";
            long startTime = System.currentTimeMillis();
            logger.info("Sending: " + sendingURL+" parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid);

            //for(int i = 0; i <= maxRetry; ++i) {
                URL url = new URL(sendingURL+"?id="+uuid);
                //HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                //conn.setConnectTimeout(1);    //timeout for connection

                //conn.setReadTimeout(5000);    //timeout when waiting for server end-point reply

                conn.setDoOutput(true);
                conn.setRequestMethod("GET");

                int responseCode = conn.getResponseCode();

                if (responseCode != 200) {
                    logger.info("SMS sent failed: HTTP response code=" + responseCode+" parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+getBenchmarkTimingMs(startTime));
                    conn.disconnect();
                } else {
                    BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder responseBuilder = new StringBuilder();
                    String line;
                    while((line = br.readLine()) != null) {
                        responseBuilder.append(line);
                    }
                    br.close();
                    conn.disconnect();
                    String response = responseBuilder.toString();
                    logger.info("SMS response: response:" + response+" parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+getBenchmarkTimingMs(startTime));
                }
           // }

        }catch (SocketTimeoutException ex) {
            logger.info(Thread.currentThread().getName() + " SocketTimeoutException  parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+ex.getLocalizedMessage(), ex);
        }catch (IOException ex) {
            logger.info(Thread.currentThread().getName() + " IOException  parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+ex.getLocalizedMessage(), ex);
        }catch (Exception ex) {
            logger.info(Thread.currentThread().getName() + "Exception parent-thread-uuid="+parentThreadUUID+" sms-task-uuid="+uuid+" "+ex.getLocalizedMessage(), ex);
        }
    }


    private String getBenchmarkTimingMs(long startTime){
        long endTime = System.currentTimeMillis();
        return "Total-spent-time=" + (endTime-startTime) + "ms";
    }

    public void setParentThreadId(String threadId) {
        this.threadId = threadId;
    }

    public String getParentThreadUUID() {
        return parentThreadUUID;
    }

    public void setParentThreadUUID(String parentThreadUUID) {
        this.parentThreadUUID = parentThreadUUID;
    }

    public String getTaskUUID() {
        return taskUUID;
    }

    public void setTaskUUID(String taskUUID) {
        this.taskUUID = taskUUID;
    }

}