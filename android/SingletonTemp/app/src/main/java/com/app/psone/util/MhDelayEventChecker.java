package com.app.psone.util;

public class MhDelayEventChecker {
    private static final long DEFAULT_DELAY_MILLIS = 1000; // 1 second
    private long lastClickTime;
    private long delayMillis;
    public MhDelayEventChecker() {
        this.delayMillis = DEFAULT_DELAY_MILLIS;
    }

    public MhDelayEventChecker(long delayMillis) {
        this.delayMillis = delayMillis;
    }

    public boolean isNotTooFast() {
        long currentTime = System.currentTimeMillis();

        // Check if the time difference between the current click and the last click is greater than the delay
        if (currentTime - lastClickTime > delayMillis) {
            lastClickTime = currentTime; // Update the last click time
            return true; // Allow handling the click
        }

        return false; // Ignore the click within the specified delay
    }
}
