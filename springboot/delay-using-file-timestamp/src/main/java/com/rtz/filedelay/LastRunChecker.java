package com.rtz.filedelay;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.lang.Exception;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LastRunChecker {
    public static final String DEFAULT_TIMESTAMP = "yyyy-MM-dd HH:mm:ss.SSS";
    public static final String DEFAULT_TIMESTAMP_FILE = "ltf.txt";

    private String timestampFormat = LastRunChecker.DEFAULT_TIMESTAMP;
    private String fileTimeStampPath = LastRunChecker.DEFAULT_TIMESTAMP_FILE;
    private SimpleDateFormat dateFormat = new SimpleDateFormat(timestampFormat);
    long delayMillis = 0;



    public static LastRunChecker getInstanceSec(int x){
        return new LastRunChecker(x);
    }

    public static LastRunChecker getInstanceMilli(long x){
        return new LastRunChecker(x);
    }

    LastRunChecker(int seconds, String timeStampFormat, String fileTimeStampPath){
        this.delayMillis = seconds * 1000L;
        this.timestampFormat = timeStampFormat;
        this.fileTimeStampPath = fileTimeStampPath;
        setTimestampFormat(timeStampFormat);
    }

    LastRunChecker(long delMillis, String timeStampFormat, String fileTimeStampPath){
        this.delayMillis = delMillis;
        this.timestampFormat = timeStampFormat;
        this.fileTimeStampPath = fileTimeStampPath;
        setTimestampFormat(timeStampFormat);
    }

    LastRunChecker(int seconds){
        this.delayMillis = seconds * 1000L;
    }
    LastRunChecker(long delMillis){
        this.delayMillis = delMillis;
    }
    private void log(String str){
        System.out.println(str);
    }
    public String convertDateToString(Date date){
        String retVal = null;
        try{
            retVal = dateFormat.format(date);
        }catch (Exception e){
            //e.printStackTrace();
            retVal = "no date";
        }
        return retVal;
    }

    public Date getLastRunDate(){
        return readLastUpdateTimestamp(fileTimeStampPath);
    }

    private Date readLastUpdateTimestamp(String filePath) {
        File file = new File(filePath);
        Date retVal = null;
        if (file.exists() && file.isFile()) {
            BufferedReader reader = null;
            try {
                reader = new BufferedReader(new FileReader(file));
                String timestampString = reader.readLine();
                retVal = dateFormat.parse(timestampString);
            } catch (Exception e) {
                e.printStackTrace();
                retVal = null;
            } finally {
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return retVal;
    }

    public boolean isPastDelay(Date now, Date lastRunDate){
        return isPastDelay(now, lastRunDate, fileTimeStampPath);
    }
    private boolean isPastDelay(Date now, Date lastRunDate, String path){
        File file = new File(path);
        boolean fileExist = file.exists() && file.isFile();
        if (!fileExist) {
            //FILE NOT EXIST - FIRST RUN
            //WRITE IMMEDIATELY
            updateLastUpdateTimestamp(path, now);
            return true;
        }

        //CONSECUTIVE RUNS
        //lastRunDate = readLastUpdateTimestamp(path);
        //if (lastRunDate==null){
        //    updateLastUpdateTimestamp(path, now);
        //    return true;
        //}

        long difference = calculateDelayInMillis(now, lastRunDate);
        //log("[CALC] difference:"+difference);
        //log("[CALC] delay:"+delayMillis);
        displayDifference(difference);
        if (difference > delayMillis){
            return true;
        }
        return false;
    }

    private void displayDifference(long difference){

        long totalSeconds = difference / 1000;
        long days = totalSeconds / 86400;
        long hours = (totalSeconds % 86400) / 3600;
        long minutes = ((totalSeconds % 86400) % 3600) / 60;
        long seconds = totalSeconds % 60;

        //System.out.println("[CALC] [DIFF] Milliseconds: " + difference);
        //log("[CALC] [DIFF] Days: "+days+" Time: " + hours + "hr " + minutes + "min " + seconds + "sec");

    }

    private static long calculateDelayInMillis(Date currentDate, Date lastRunDate) {
        long lastRunDateMillis = lastRunDate.getTime();
        long currentMillis = currentDate.getTime();
        return currentMillis - lastRunDateMillis;
    }

    public boolean updateLastUpdateTimestamp(Date date ) {
        return updateLastUpdateTimestamp(fileTimeStampPath, date);
    }
    private boolean updateLastUpdateTimestamp(String filePath, Date date ) {
        boolean retVal = false;
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileWriter(filePath));
            String currentTime = dateFormat.format(date);
            writer.println(currentTime);
            retVal = true;
        } catch (Exception e) {
            e.printStackTrace();
            retVal = false;
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
        return retVal;
    }

    public String getTimestampFormat() {
        return timestampFormat;
    }

    public String getFileTimeStampPath() {
        return fileTimeStampPath;
    }
    public void setTimestampFormat(String timestampFormat) {
        this.timestampFormat = timestampFormat;
        this.dateFormat = new SimpleDateFormat(timestampFormat);
    }
}
