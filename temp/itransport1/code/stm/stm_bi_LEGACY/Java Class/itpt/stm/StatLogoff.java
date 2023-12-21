package itpt.stm;

import java.io.IOException;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itpt.stm.audit.AuditTarget;
import itpt.stm.commons.Configurator;
import itpt.stm.constants.StaticConstant;
import itpt.stm.constants.basecode.UserStatusCode;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatUser;
import itpt.stm.dao.entity.StatUserAddress;
import itpt.stm.dao.hibernate.LoginDao;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatUserAddressDao;
import itpt.stm.dao.hibernate.StatUserDao;
import itpt.stm.utils.ExceptionUtil;

public class StatLogoff extends GenericServlet {
	private static Log logger = LogFactory.getLog(StatLogoff.class);

	private static final String LOGONPAGE = "/MainPage.jsp";

	public void init() throws ServletException {
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {
		logger.trace("Logging off..");

		setCredential(request);

		HttpSession session = null;
		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		DaoFactory factory = DaoFactory.getInstance();
		try {
			LoginDao loginDao = factory.getLoginDao();
			StatUserAddressDao statUserAddressDao = factory.getStatUserAddressDao();
			StatActionLogDao statActionLogDao = factory.getStatActionLogDao();
			StatUserDao statUserDao = factory.getStatUserDao();

			session = request.getSession();
			String userIP = request.getRemoteAddr();
			String getUsername = null;

			StatUserAddress statUserAddress = statUserAddressDao.findByIpAddress(userIP);
			logger.trace("statUserAddress = " + statUserAddress);
			if (statUserAddress != null) {
				StatUser statUser = statUserDao.findByPK(statUserAddress.getUserId(), false);
				if (statUser != null) {
					getUsername = statUser.getUsername();
					statActionLogDao.recordAuditTrail(statUser.getUserId(), resourceBundle,
							AuditTarget.LOGOFF_SUCCESSFULL);

					loginDao.logoff(statUser.getUsername());
				}

				statUserAddress.setStatus(new Integer(UserStatusCode.RELEASED.getKey()));
				statUserAddressDao.makePersistent(statUserAddress);
				factory.flushSession();
			}

			session = request.getSession(false);
			if (session != null) {
				session.invalidate();
				session = null;
			}
			
			loginDao.updateUserSession(getUsername, "");

			response.setHeader("Cache-Control", "no-cache");
			response.setHeader("Cache-Control", "no-store");
			response.setDateHeader("Expires", 0);
			response.setHeader("Pragma", "no-cache");

			response.sendRedirect(request.getContextPath() + subPath + LOGONPAGE);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception = " + ExceptionUtil.getStackTrace(e));

		} finally {
			factory.closeSession();

		}

	}

}
