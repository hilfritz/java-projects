package itransport.oim.intf.kpe.corba.services;

import itransport.library.corba.NamingService;
import itransport.oim.intf.kpe.corba.server.ITOIEServer;
import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;
import itransport.oim.intf.kpe.util.KPECorbaUtil;
import itransport.oim.intf.kpe.util.KPEProperties;
import itransport.oim.kpeintf.corba.OI_KPE_Interface;
import itransport.utils.exception.NamingServiceException;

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

public class ITNamingService extends NamingService {
    /**
     * construct a <code>ITNamingService</code>
     * 
     * @exception NamingServiceException
     * */
    public ITNamingService() throws NamingServiceException {
        super(KPECorbaUtil.getITORB(), Constant.INITIAL_REFERENCE);
    }
    
    /**
     * register naming service
     * 
     * @exception Exception
     * */
    @Override
    public void register() throws Exception {
        ITOIEServer serverImpl = BeanFactory.getITOIEServer();
        this.m_root_poa.activate_object(serverImpl);
        OI_KPE_Interface servant = serverImpl._this(KPECorbaUtil.getITORB());
        this.register(KPEProperties.getFullKpeContextName(), servant);
    }
    
    /**
     * destroy the service.
     * 
     * @exception Exception
     * */
    @Override
    public void destroy() throws Exception {
        this.shutdown();
        KPECorbaUtil.resetITORB();
        this.m_orb = null;
    }
}
