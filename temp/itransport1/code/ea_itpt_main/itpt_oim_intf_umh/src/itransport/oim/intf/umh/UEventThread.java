package itransport.oim.intf.umh;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 0.0.1
 */

abstract class UEventThread implements Runnable {
    protected String _clName = "";
    protected String _pkgName = "";
    protected boolean _ready = false;
    protected boolean _pause = false;
    private Thread _thread = null;

    public UEventThread() {
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
        _thread = new Thread(this);
    }

    @Override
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
}