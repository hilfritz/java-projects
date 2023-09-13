package com.rtz.timestampreader;

import java.sql.Date;
import java.text.SimpleDateFormat;

public class LogDate {
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss,SSS");
    public LogDate(){

    }
    public String getTimestamp(){
        Date date = new Date(System.currentTimeMillis());
        String formattedDate = dateFormat.format(date);
        return formattedDate;
    }
    public String getTimeStamp(Date date){
        return dateFormat.format(date);
    }
    public String getTimeStamp(long l){
        return dateFormat.format(new Date(l));
    }
}
