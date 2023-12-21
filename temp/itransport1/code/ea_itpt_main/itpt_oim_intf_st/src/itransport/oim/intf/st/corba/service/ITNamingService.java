package itransport.oim.intf.st.corba.service;

import itransport.oim.intf.st.corba.server.OIEServer;
import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.CorbaUtil;
import itransport.oim.intf.st.util.STProperties;
import itransport.oim.stintf.corba.OI_ST_Interface;
import itransport.utils.NamingService;
import itransport.utils.exception.NamingServiceException;

/**
 * <p>
 * Title: ITNamingService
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
		final OIEServer _server = BeanFactory.getITOIEServer();
		this.m_root_poa.activate_object(_server);
		final OI_ST_Interface servant = _server._this(CorbaUtil.getITORB());
		this.register(STProperties.getFullITContextName(), servant);
	}

	/**
	 * destroy the service.
	 */
	@Override
	public void destroy() throws Exception {
		shutdown();
		CorbaUtil.resetITORB();
		this.m_orb = null;
	}
}
