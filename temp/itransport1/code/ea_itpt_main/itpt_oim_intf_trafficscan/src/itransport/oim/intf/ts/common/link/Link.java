package itransport.oim.intf.ts.common.link;

import itransport.oim.intf.ts.common.ServiceLocator;
import itransport.oim.intf.ts.common.exception.LinkException;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * The Link is established between Server and Client. Only Server side can <p>
 * build or destroy the Link. The Client side only can check the link is up <P>
 * or not.
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public abstract class Link {
    protected boolean linkUp = false; //flag to indicate whether the link is up or not
    private boolean _initialEstab = true; //flag to indicate whether link has just been established
    protected ServiceLocator locator = ServiceLocator.getInstance();
    protected String LINK_DOWN_MESSAGE = "Link is down.";
    protected String LINK_UP_MESSAGE = "Link is up.";
    protected final static String UNSUPPORTED_OPERATION = "Unsupported Operation";
    private Object _lock = new Object();

    /**
     * set whether link is in the initial stage of establishment
     *
     * @param initialEstab boolean
     * */
    public void setInitialEstab(boolean initialEstab) {
        synchronized (_lock) {
            this._initialEstab = initialEstab;
        }
    }

    /**
     * check whether link is in the initial stage of establishment
     *
     * @return boolean
     * */
    public boolean isInitialEstab() {
        synchronized (_lock) {
            return this._initialEstab;
        }
    }

    /**
     * return linkUp status
     *
     * @return boolean
     * */
    public synchronized boolean isLinkUp() {
        return this.linkUp;
    }

    /**
     * if the linkStatus is false that means the link is down already. <p>
     * this system will set initialized true
     *
     * @param linkStatus boolean
     * */
    public synchronized void setLinkStatus(boolean linkStatus) {
        if (!linkStatus) {
            this.setInitialEstab(true);
        }
        this.linkUp = linkStatus;
    }

    /**
     * abstract method, to check the link
     * */
    public abstract void check();

    /**
     * abstract method, to build a new link
     *
     * @exception LinkException
     * */
    public abstract void build() throws LinkException;

    /**
     * abstract method, to shutdown the existing link
     * */
    public abstract void shutdown();

    /**
     * link start up
     *
     * @exception LinkException
     * */
    public abstract void startup() throws LinkException;
}