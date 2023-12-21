package itransport.oim.intf.ts;

import itransport.oim.intf.ts.common.exception.LinkManagerException;
import itransport.oim.intf.ts.common.link.Link;
import itransport.oim.intf.ts.util.BeanFactory;

import java.util.Hashtable;
import java.util.Map;

import org.apache.log4j.Logger;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * Link manager class : to generate new link or remove link from System <p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class LinkManager {
    private static Logger log = Logger.getLogger(LinkManager.class);

    private static Map _links = null;

    private LinkManager() {
        _links = new Hashtable();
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
     * get a link object based on the key passed in. If the link dosen't exist in the <p>
     * Map links, get a new Link object to put it into the map links and return the object <p>
     *
     * @param key String class name of link
     * @return Link
     * @exception LinkManagerException
     * */
    public Link getLink(String key) throws LinkManagerException {
        try {
            synchronized (_links) {
                if (_links.containsKey(key)) {
                    return (Link) _links.get(key);
                }
                else {
                    Link link = (Link) BeanFactory.newInstance(key);
                    _links.put(key, link);
                    log.debug("New Link object created. LinkManager key=" + key);
                    return link;
                }
            }
        }
        catch (Exception ex) {
        	log.debug("Get link Error. LinkManager key=" + key, ex);
            throw new LinkManagerException(ex);
        }
    }

    /**
     * total number of the link inside the map links
     *
     * @return int
     * */
    public int getNumOfLinks() {
        return _links.size();
    }

    /**
     * remove a link from the map links based on the key passed in
     *
     * @param key String
     * @return Link
     * */
    public Link remove(String key) {
        return (Link) _links.remove(key);
    }

    /**
     * clear the map links
     * */
    public void clearLink() {
        _links.clear();
    }
}