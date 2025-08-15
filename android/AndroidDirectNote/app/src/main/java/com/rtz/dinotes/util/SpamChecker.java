package com.rtz.dinotes.util;

public class SpamChecker {
    private long captureTimestamp = 0;
    private static final long EXPECTED_DELAY_MS = 1500;
    public static SpamChecker get(){
        return new SpamChecker();
    }
    public static SpamChecker get(long ms){
        return new SpamChecker(ms);
    }
    public SpamChecker(){
        this.captureTimestamp = System.currentTimeMillis();
    }
    SpamChecker(long ms){
        this.captureTimestamp = ms;
    }

    public boolean isSpamClick(){
        return !isDelayOk();
    }
    public boolean isDelayOk(){
        return (System.currentTimeMillis() - this.captureTimestamp) > EXPECTED_DELAY_MS;
    }

}
