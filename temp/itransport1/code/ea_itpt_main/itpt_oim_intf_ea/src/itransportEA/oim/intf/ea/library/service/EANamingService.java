package itransportEA.oim.intf.ea.library.service;

import itransport.utils.NamingService;
import itransport.utils.exception.NamingServiceException;
import itransportEA.EA_itransport_Interface;
import itransportEA.oim.intf.ea.corba.server.EAServer;
import itransportEA.oim.intf.ea.util.BeanFactory;
import itransportEA.oim.intf.ea.util.Constant;
import itransportEA.oim.intf.ea.util.CorbaUtil;
import itransportEA.oim.intf.ea.util.EAProperties;

/**
 * <p>
 * Title: EANamingService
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

public class EANamingService extends NamingService {

	public EANamingService() throws NamingServiceException {
		super(CorbaUtil.getEAORB(), Constant.INITIAL_REFERENCE);
	}

	/**
	 * register naming service
	 * 
	 * @throws Exception
	 */
	@Override
	public void register() throws Exception {
		EAServer _server = BeanFactory.getITEAServer(); // EA_itransport_InterfacePOA
		this.m_root_poa.activate_object(_server);
		EA_itransport_Interface servant = _server._this(CorbaUtil.getEAORB());
		// this.register(STProperties.getFullSTContextName(), servant);
		this.register(EAProperties.getNamingContext(), servant);
	}

	/**
	 * destroy the service.
	 * 
	 * @throws Exception
	 */
	@Override
	public void destroy() throws Exception {
		this.shutdown();
		CorbaUtil.resetEAORB();
		this.m_orb = null;
	}
}
