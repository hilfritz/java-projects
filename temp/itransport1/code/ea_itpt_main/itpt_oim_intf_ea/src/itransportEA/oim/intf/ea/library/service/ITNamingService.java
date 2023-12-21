package itransportEA.oim.intf.ea.library.service;

import itransport.oim.eaintf.corba.OI_EA_Interface;
import itransport.utils.NamingService;
import itransport.utils.exception.NamingServiceException;
import itransportEA.oim.intf.ea.corba.server.OIEServer;
import itransportEA.oim.intf.ea.util.BeanFactory;
import itransportEA.oim.intf.ea.util.Constant;
import itransportEA.oim.intf.ea.util.CorbaUtil;
import itransportEA.oim.intf.ea.util.EAProperties;

/**
 * <p>
 * Title: ITNamingService
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 1.0
 */

public class ITNamingService extends NamingService {

	public ITNamingService() throws NamingServiceException {
		super(CorbaUtil.getITORB(), Constant.INITIAL_REFERENCE);

	}

	/**
	 * register naming service
	 * 
	 * @throws Exception
	 * @see NamingService
	 */
	@Override
	public void register() throws Exception {
		OIEServer _server = BeanFactory.getITOIEServer();
		this.m_root_poa.activate_object(_server);
		OI_EA_Interface servant = _server._this(CorbaUtil.getITORB());
		this.register(EAProperties.getFullITContextName(), servant);
	}

	/**
	 * destroy the service.
	 */
	@Override
	public void destroy() throws Exception {
		this.shutdown();
		CorbaUtil.resetITORB();
		this.m_orb = null;
	}
}
