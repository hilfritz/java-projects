package itransport.oim.intf.umh;

/**
 * <p>Title: UMH Interface - UPeriodicThread</p>
 * <p>Description: Parent class for threaded classes that need to execute tasks on a periodic basis</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 3.2
 */

abstract class UPeriodicThread extends UPersistentThread {
    protected long _period = 0;

    public UPeriodicThread(long period) {
        super();
        _period = period;
    }

    @Override
	protected long getWaitTime() {
        return getWaitTime(super._startMark, super._endMark);
    }

    @Override
	protected long getWaitTime(long startMark, long endMark) {
        long waitTime = 1;
        long elapsedTime = endMark - startMark;
        if (elapsedTime < _period) {
            waitTime = _period - elapsedTime;
        }
        else {
            int elapsedIntCnt = getElapsedIntervalCount(elapsedTime);
            waitTime = _period - (elapsedTime - (elapsedIntCnt * _period));
        }

        // Prevent infinite wait when zero is passed to wait(). Periodic thread must not go into infinite wait state
        if (waitTime <= 0)
            waitTime = 1;

        return waitTime;
    }

    private int getElapsedIntervalCount(long elapsedTime) {
        int i = 0;
        long overflow = elapsedTime - _period;
        while (overflow >= 0) {
            overflow = overflow - _period;
            i++;
        }
        return i;
    }

    @Override
	abstract void performTask();

/*
    protected String _clName = "";
    protected String _pkgName = "";
    protected long _startMark = 0;
    protected long _endMark = 0;
    protected long _sleepInterval = 0;
    protected boolean _ready = false;
    protected boolean _pause = false;
    private Thread _thread = null;

    public UPeriodicThread() {
      _clName = this.getClass().getName();
      _pkgName = this.getClass().getPackage().getName();
      _thread = new Thread(this);
    }

    abstract public void run();

    protected synchronized void startThread(boolean startPaused) {
        _ready = true;
        _pause = startPaused;
        _thread.start();
    }

    protected synchronized void stopThread() {
        _ready = false;
        _thread.interrupt();
    }

    protected synchronized void pauseThread() {
        _pause = true;
        _thread.interrupt();
    }

    protected synchronized void resumeThread() {
        _pause = false;
        _thread.interrupt();
    }

    protected long getCurrentTime() {
        return System.currentTimeMillis();
    }

    protected long getSleepTime() {
        return getSleepTime(_startMark, _endMark);
    }

    protected long getSleepTime(long startMark, long endMark) {
        long sleepTime = 0;
        long elapsedTime = endMark - startMark;
        if (elapsedTime < _sleepInterval) {
            sleepTime = _sleepInterval - elapsedTime;
        }
        else {
            int elapsedIntCnt = getElapsedIntervalCount(elapsedTime);
            sleepTime = _sleepInterval - (elapsedTime - (elapsedIntCnt * _sleepInterval));
        }

        return sleepTime;
    }

    private int getElapsedIntervalCount(long elapsedTime) {
        int i = 0;
        long overflow = elapsedTime - _sleepInterval;
        while (overflow >= 0) {
            overflow = overflow - _sleepInterval;
            i++;
        }
        return i;
    }
*/
}