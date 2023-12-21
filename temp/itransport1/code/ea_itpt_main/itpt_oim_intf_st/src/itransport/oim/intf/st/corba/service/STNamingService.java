package itransport.oim.intf.st.corba.service;

import itransport.oim.intf.st.corba.server.STServer;
import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.CorbaUtil;
import itransport.oim.intf.st.util.STProperties;
import itransport.utils.NamingService;
import itransport.utils.exception.NamingServiceException;
import itransportITPMS.ITPMS_itransport_Interface;

/**
 * <p>
 * Title: STNamingService
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class STNamingService extends NamingService {

	public STNamingService() throws NamingServiceException {
		super(CorbaUtil.getSTORB(), Constant.INITIAL_REFERENCE);
	}

	/**
	 * register naming service
	 * 
	 * @throws Exception
	 */
	@Override
	public void register() throws Exception {
		final STServer _server = BeanFactory.getITSTServer(); // ITPMS_itransport_InterfacePOA
		this.m_root_poa.activate_object(_server);
		final ITPMS_itransport_Interface servant = _server._this(CorbaUtil.getSTORB());
		// this.register(STProperties.getFullSTContextName(), servant);
		this.register(STProperties.getNamingContext(), servant);
	}

	/**
	 * destroy the service.
	 * 
	 * @throws Exception
	 */
	@Override
	public void destroy() throws Exception {
		shutdown();
		CorbaUtil.resetSTORB();
		this.m_orb = null;
	}
}
