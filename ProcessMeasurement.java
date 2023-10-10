package com.rtz.rbmq;

public class ProcessMeasurement {
    public static final StringBuilder processTook(long startTimestamp){
        long endTime = System.currentTimeMillis();
        return ProcessMeasurement.processTook(endTime, startTimestamp);
    }
    public static final StringBuilder processTook(long endTime, long startTimestamp){
        long elapsedTime = endTime - startTimestamp;
        // Calculate hours, minutes, seconds, and milliseconds
        long hours = (elapsedTime / 1000) / 3600;
        long minutes = ((elapsedTime / 1000) % 3600) / 60;
        long seconds = (elapsedTime / 1000) % 60;
        long milliseconds = elapsedTime % 1000;
//        return new StringBuilder()
//                .append("Elapsed Time: ")
//                .append(hours).append(" hours,")
//                .append(minutes).append("minutes,")
//                .append(seconds).append("seconds,")
//                .append(milliseconds).append("milliseconds");
        return new StringBuilder()
                .append("[")
                .append("Elapsed Time:")
                .append(hours).append("hr,")
                .append(minutes).append("min,")
                .append(seconds).append("sec,")
                .append(milliseconds).append("ms")
                .append("]")
                ;
    }
}
