package itransport.oim.intf.kpe.link;

import itransport.oim.intf.kpe.ServiceLocator;
import itransport.utils.exception.LinkException;

/**
 * <p>
 * Title: KPE Interface
 * </p>
 * <p>
 * Description: Handing of data transmission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public abstract class Link {
    protected boolean linkUp = false; // flag to indicate whether the link is up or not
    private boolean initialized = true; // flag to indicate whether the link is built up first time
    protected ServiceLocator locator = ServiceLocator.getInstance();
    protected String LINK_DOWN_MESSAGE = this.getClass() + " Down Already";
    protected String LINK_UP_MESSAGE = this.getClass() + " Up Already ";
    protected final static String UNSUPPORTED_OPERATION = "Unsupported Operation";
    private final Object lock = new Object();
    
    /**
     * set initialized status
     * 
     * @param _init
     *            boolean
     * */
    public void setInitialized(boolean _init) {
        synchronized (lock) {
            this.initialized = _init;
        }
    }
    
    /**
     * get initialized status
     * 
     * @return boolean
     * */
    public boolean isInitialized() {
        synchronized (lock) {
            return this.initialized;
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
     * if the _link is false that means the link is down already.
     * <p>
     * this system will set initialized true
     * 
     * @param _link
     *            boolean
     * */
    public synchronized void setLinkUp(boolean _link) {
        if (!_link) {
            this.setInitialized(true);
        }
        this.linkUp = _link;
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
    public abstract void startup();
}