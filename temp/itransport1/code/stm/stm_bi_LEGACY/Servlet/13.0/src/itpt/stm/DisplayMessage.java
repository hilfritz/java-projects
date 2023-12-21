package itpt.stm;

import java.io.IOException;
import java.util.ResourceBundle;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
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
import itpt.stm.GenericServlet;

public class DisplayMessage extends HttpServlet {

	private static Log logger = LogFactory.getLog(DisplayMessage.class);

	private static GenericServlet genServlet = new GenericServlet();
	
	private String DISPLAYMESSAGE_PAGE = "/DisplayMessage.jsp";

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {
		doGet(request, response);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		logger.info("Processing Class: DisplayMessage Method: doGet");

		String error = request.getParameter("err");
		String customMessage = (String) request.getAttribute(StaticConstant.CUSTOM_MESSAGE);

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		if (StaticConstant.INVALIDREQUEST_MESSAGE.equalsIgnoreCase(error)) {
			logger.info("Displaying Invalid Request Message");
			request.setAttribute("message", resourceBundle.getString("invalidrequest.message"));

		} else if (StaticConstant.ACCESSRIGHT_MESSAGE.equalsIgnoreCase(error)) {
			logger.info("Displaying Access right Message");
			request.setAttribute("message", resourceBundle.getString("accessright.message"));

		} else if (StaticConstant.SESSIONEXPIRED_MESSAGE.equalsIgnoreCase(error)) {
			logger.info("Displaying Session Expired Message");

			genServlet.setCredential(request);

			HttpSession session = null;
			
			DaoFactory factory = DaoFactory.getInstance();
			try {
				LoginDao loginDao = factory.getLoginDao();
				StatUserAddressDao statUserAddressDao = factory.getStatUserAddressDao();
				StatActionLogDao statActionLogDao = factory.getStatActionLogDao();
				StatUserDao statUserDao = factory.getStatUserDao();

				session = request.getSession();
				String userIP = request.getRemoteAddr();

				StatUserAddress statUserAddress = statUserAddressDao.findByIpAddress(userIP);
				logger.trace("statUserAddress = " + statUserAddress);
				if (statUserAddress != null) {
					StatUser statUser = statUserDao.findByPK(statUserAddress.getUserId(), false);
					if (statUser != null) {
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

				response.setHeader("Cache-Control", "no-cache");
				response.setHeader("Cache-Control", "no-store");
				response.setDateHeader("Expires", 0);
				response.setHeader("Pragma", "no-cache");

			} catch (Exception e) {
				e.printStackTrace();
				logger.error("Encountered exception = " + ExceptionUtil.getStackTrace(e));

			} finally {
				factory.closeSession();

			}
			
			request.setAttribute("message", resourceBundle.getString("sessionexpired.message"));

		} else if (StaticConstant.MULTIPLELOGON_MESSAGE.equalsIgnoreCase(error)) {
			logger.info("Displaying Multiple Logon Message");
			request.setAttribute("message", resourceBundle.getString("multiplelogon.message"));

		} else if (StaticConstant.CUSTOMIZE_MESSAGE.equalsIgnoreCase(error) && !StringUtils.isEmpty(customMessage)) {
			logger.info("Displaying Customized Message");
			request.setAttribute("message", customMessage);
		}

		RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + DISPLAYMESSAGE_PAGE);

		logger.debug("Dispatching ");

		dispatcher.forward(request, response);

		logger.info("Leaving Class: DisplayMessage Method: doGet");
	}
}
