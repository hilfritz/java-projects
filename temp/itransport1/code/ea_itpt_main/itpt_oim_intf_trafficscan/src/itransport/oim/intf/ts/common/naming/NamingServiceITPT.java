package itransport.oim.intf.ts.common.naming;

import itransport.oim.intf.ts.util.BeanFactory;
import itransport.utils.NamingService;
import itransport.utils.exception.NamingServiceException;

import org.omg.CORBA.ORB;

/**
 * <p>Title: NamingServiceITPT</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * NamingServiceITPT: Abstract of ITransport side's Name Server <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 * 
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed ITNamingService to NamingServiceITPT
 * 1.1        20050920  TMY       Added description to class
 */

public class NamingServiceITPT
    extends NamingService {

    /**
     * construct a <code>ITNamingService</code> with the specified <p>
     * orb and initial reference.
     *
     * @param _orb ORB
     * @param _initial_reference String
     * @exception NamingServiceException
     * */
    public NamingServiceITPT(ORB _orb, String _initial_reference) throws NamingServiceException {
        super(_orb, _initial_reference);
    }

    /**
     * register naming service
     *
     * @exception NamingServiceException
     * */
    public void register() throws NamingServiceException {
        throw new UnsupportedOperationException(super.UNSUPPORTED_OPERATION);
    }

    /**
     * destroy the service.
     *
     * @exception Exception
     * */
    public void destroy() throws Exception {
        this.shutdown();
        BeanFactory.resetORBITPT();
        this.m_orb = null;
    }
}