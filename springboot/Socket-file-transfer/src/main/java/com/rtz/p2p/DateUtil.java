package com.rtz.p2p;

public class DateUtil {
    public String calculateMillisecondDifference(long startTime, long endTime){
        long elapsedTime = endTime - startTime;
        long minutes = (elapsedTime / 1000) / 60;
        long seconds = (elapsedTime / 1000) % 60;
        long milliseconds = elapsedTime % 1000;
        return ("Execution Time: " + minutes + " mins " + seconds + " secs " + milliseconds + " ms");
    }

}
