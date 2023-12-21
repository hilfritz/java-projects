package itpt.stm;

import java.io.IOException;
import java.util.ResourceBundle;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;
import org.hibernate.Session;

import itpt.stm.audit.AuditTarget;
import itpt.stm.commons.Configurator;
import itpt.stm.commons.STMSession;
import itpt.stm.constants.StaticConstant;
import itpt.stm.constants.basecode.UserStatusCode;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatUser;
import itpt.stm.dao.entity.StatUserAddress;
import itpt.stm.dao.hibernate.LoginDao;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatUserAddressDao;
import itpt.stm.dao.hibernate.StatUserDao;
import itpt.stm.dao.vo.StatUserVO;
import itpt.stm.exceptions.LoginException;
import itpt.stm.utils.ExceptionUtil;

public class StatLogon extends GenericServlet {

	private static final long serialVersionUID = -9072338886372235873L;

	private static Log logger = LogFactory.getLog(StatLogon.class);

	private String LOGINPAGE = "/MainPage.jsp";
	
	private String SUCCESSPAGE = "/StatisticalModule.jsp";

	private String WebSessionTout = SMconstant.WEBSESSION_TOUT; 

	public void init() throws ServletException {
	}

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.debug("Entering Stat Logon doGet...");

		String subPath = Configurator.getString("jsp.GetPath", "");

		RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + LOGINPAGE);
		dispatcher.forward(request, response);
		
		//Creates session if there is no created sesesion
		request.getSession(true);
		logger.debug("Entering Stat Logon doGet... Completed");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {

		logger.trace("Entering Stat Logon doPost...");

		HttpSession session = null;
		
		StatUserVO statUserVO = null;
		
		String username = request.getParameter("userId");
		
		String password = request.getParameter("password");
		
		String userIP = request.getRemoteAddr();

		DaoFactory factory = DaoFactory.getInstance();
			
		LoginDao loginDao = factory.getLoginDao();
		
		StatUserDao statUserDao = factory.getStatUserDao();
		
		StatActionLogDao statActionLogDao = factory.getStatActionLogDao();
				
		StatUserAddressDao statUserAddressDao = factory.getStatUserAddressDao();
		
		// DON'T change it
		String adminUser = Configurator.getString("jsp.admin.user", StaticConstant.DEFAULT_ADMIN_USER);
		
		setCredential(adminUser);

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		
		String subPath = Configurator.getString("jsp.GetPath", "");

		try {
		
			statUserVO = (StatUserVO) loginDao.authenticate(username, password, resourceBundle);

			if (statUserVO != null) {

				int status = (statUserVO.getStatus() != null) ? statUserVO.getStatus().intValue() : -1;

		        if (status == 0) {
		            logger.debug("Status = 0");

		            session = request.getSession(true);
		          }
		          else
		          {
		            session = request.getSession(true);
		            if (session != null) {
		              logger.info("session.id = " + session.getId());
		              logger.info("session.creationTime = " + session.getCreationTime());
		              logger.info("session.lastAccessedTime = " + session.getLastAccessedTime());
		            }

		          }
		        
				// {
				StatUserAddress statUserAddress = statUserAddressDao.findByIpAddress(userIP);
				
				if (statUserAddress != null) {
					// check if the user is already logon
					if (statUserAddress.getStatus() != null && statUserAddress.getStatus().intValue() == UserStatusCode.RELEASED.toIntKey()) {
						statUserAddress.setUserId(statUserVO.getUserId());
						statUserAddress.setStatus(new Integer(UserStatusCode.LOCKED.getKey()));
						statUserAddressDao.makePersistent(statUserAddress);
						factory.flushSession();
					} else {
						// throw an error, that the IP address is used by someone else
						if (statUserAddress.getUserId() != null
								&& statUserAddress.getUserId() != statUserVO.getUserId()) {
						}
					}
				} else {
					StatUserAddress newStatUserAddress = new StatUserAddress();
					newStatUserAddress.setIpAddr(userIP);
					newStatUserAddress.setStatus(new Integer(UserStatusCode.LOCKED.getKey()));
					newStatUserAddress.setUserId(statUserVO.getUserId());

					statUserAddressDao.createPersistent(newStatUserAddress);
					factory.flushSession();
				}

				// put into a session
				STMSession stmSession = new STMSession();
				stmSession.setUser(statUserVO);
				
				session.setAttribute(StaticConstant.STMSession, stmSession);
				WebSessionTout = !StringUtils.isEmpty(WebSessionTout) ? WebSessionTout
						: StaticConstant.DEFAULT_WEBSESSION_TIMEOUT;
				session.setMaxInactiveInterval(Integer.parseInt(WebSessionTout));

				// audit trail
				if (status == 1) {
					statActionLogDao.recordAuditTrail(statUserVO.getUserId(), resourceBundle,
							AuditTarget.LOGIN_SUCCESSFULL);
				} else {
					statActionLogDao.recordAuditTrail(statUserVO.getUserId(), resourceBundle,
							AuditTarget.CONCURRENT_LOGIN);
				}
				factory.flushSession();

				response.sendRedirect(request.getContextPath() + subPath + SUCCESSPAGE);

			}
			
		} catch (HibernateException le) {
			le.printStackTrace();
			logger.error("Encountered HibernateException = " + ExceptionUtil.getStackTrace(le));

			String errorMessage = "";

			if (le.getCause().getClass().getName().indexOf("LoginException") != -1) {
				LoginException loginException = (LoginException) le.getCause();
				errorMessage = loginException.getMessage();
			} else {
				errorMessage = le.getMessage();
			}

			// record an audit trail
			try {
				StatUser statUser = statUserDao.findByUsername(username);
				if (statUser != null) {
					statActionLogDao.recordAuditTrail(statUser.getUserId(), errorMessage);
					factory.flushSession();
				}
			} catch (Exception e) {
				e.printStackTrace();
				logger.error("Error upon updating audit record = " + ExceptionUtil.getStackTrace(e));
			}

			request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessage);
			RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + LOGINPAGE);
			dispatcher.forward(request, response);
		} catch (Exception e) {
			// out.println("LogOn.Exception: " + e.getMessage() + " sql=" + strsql);
			e.printStackTrace();
			logger.error("Encountered exception = " + ExceptionUtil.getStackTrace(e));

			request.setAttribute(StaticConstant.ERROR_MESSAGE, e.getMessage());
			RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + LOGINPAGE);
			dispatcher.forward(request, response);
		} finally {

			factory.closeSession();
		}

	} 
}
