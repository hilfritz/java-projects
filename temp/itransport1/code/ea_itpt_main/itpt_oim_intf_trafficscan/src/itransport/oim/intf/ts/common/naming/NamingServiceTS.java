package itransport.oim.intf.ts.common.naming;

import itransport.oim.intf.ts.bao.CorbaServerTS;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.PropertiesTSIntf;
import itransport.utils.NamingService;
import itransport.utils.exception.NamingServiceException;

import org.omg.CORBA.ORB;

import TS2IT.sendITObject;

/**
 * <p>Title: NamingServiceTS</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * NamingServiceTS: Abstract of TS side's Name Server
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 * 
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed TSNamingService to NamingServiceTS
 * 1.1        20050920  TMY       Added description to class
 */

public class NamingServiceTS
    extends NamingService {

    /**
     * construct a <code>TSNamingService</code> with the specified <p>
     * orb.
     *
     * @param _orb ORB
     * @param _initial_reference String
     * @exception NamingServiceException
     * */
    public NamingServiceTS(ORB _orb, String _initial_reference) throws NamingServiceException {
        super(_orb, _initial_reference);
    }

    /**
     * register naming service
     *
     * @exception NamingServiceException
     * */
    public void register() throws NamingServiceException {
        try {
            CorbaServerTS servant = new CorbaServerTS();
            this.m_root_poa.activate_object(servant);
            sendITObject sendIT = servant._this(this.m_orb);
            this.register(PropertiesTSIntf.getNameContextTSIT(), sendIT);
        }
        catch (Exception ex) {
            throw new NamingServiceException(ex);
        }
    }

    /**
     * destroy the service.
     *
     * @exception Exception
     * */
    public void destroy() throws Exception {
        this.shutdown();
        BeanFactory.resetORBTS(); // destroy ORB
        this.m_orb = null;
    }
}