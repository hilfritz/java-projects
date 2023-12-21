package itransport.oim.intf.kpe.link;

import itransport.oim.intf.kpe.util.KPEUtil;

import java.util.Hashtable;
import java.util.Map;

import org.apache.log4j.Logger;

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

public class LinkManager {
    private final static Logger log = Logger.getLogger(LinkManager.class);
    private static Map<String, Link> links = null;
    
    private LinkManager() {
        links = new Hashtable<String, Link>();
    }
    
    /**
     * private static inner class, only for initializing LinkManager object.
     * */
    private static class ManagerHolder {
        static final LinkManager manager = new LinkManager();
    }
    
    /**
     * get a LinkManager object
     * 
     * @return LinkManaer
     * */
    public static LinkManager getInstance() {
        return ManagerHolder.manager;
    }
    
    /**
     * get a link object based on the key passed in. If the link dosen't exist in the
     * <p>
     * Map links, get a new Link object to put it into the map links and return the object
     * <p>
     * 
     * @param key
     *            String class name of link
     * @return Link
     * */
    public Link getLink(String key) {
        try {
            synchronized (links) {
                if (links.containsKey(key)) {
                    return links.get(key);
                } else {
                    Link link = (Link) KPEUtil.newInstance(key);
                    links.put(key, link);
                    log.info("[LinkManager]Link Generated. key = " + key);
                    return link;
                }
            }
        } catch (Exception ex) {
            log.debug("[LinkManager]getLink() error, key = " + key, ex);
        }
        return null;
    }
    
    /**
     * total number of the link inside the map links
     * 
     * @return int
     * */
    public int getNumOfLinks() {
        return links.size();
    }
    
    /**
     * remove a link from the map links based on the key passed in
     * 
     * @param key
     *            String
     * @return Link
     * */
    public Link remove(String key) {
        return links.remove(key);
    }
    
    /**
     * clear the map links
     * */
    public void clearLink() {
        links.clear();
    }
}