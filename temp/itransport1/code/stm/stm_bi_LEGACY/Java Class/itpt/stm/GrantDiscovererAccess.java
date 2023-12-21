package itpt.stm;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ResourceBundle;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.exception.ExceptionUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;

import itpt.stm.audit.AuditTarget;
import itpt.stm.commons.Configurator;
import itpt.stm.constants.StaticConstant;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatOracleUser;
import itpt.stm.dao.hibernate.StatACLDao;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatOracleUserDao;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class GrantDiscovererAccess extends GenericServlet {
	private static Log logger = LogFactory.getLog(GrantDiscovererAccess.class);

	private String VIEWUSERS_PAGE = "/vieworacleusers";
	private String INVALIDREQUESTERROR_PAGE = "/displaymessage?err=IR";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {
		logger.info("Entering GrantDiscovererAccess doPost..");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);
		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String userid = request.getParameter("id");
		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		StringBuffer VIEWPAGE_CUSTOM = new StringBuffer(subPath + VIEWUSERS_PAGE);
		VIEWPAGE_CUSTOM.append("?pg=" + page);
		VIEWPAGE_CUSTOM.append("&ordBy=" + orderBy);

		StatOracleUserDao statOracleUserDao = null;
		StatActionLogDao statActionLogDao = null;

		DaoFactory factory = DaoFactory.getInstance();
		try {
			statOracleUserDao = factory.getStatOracleUserDao();
			statActionLogDao = factory.getStatActionLogDao();
			StatACLDao statACLDao = factory.getStatACLDao();

			if (!StringUtils.isEmpty(userid) && StringUtils.isNumeric(userid)) {
				StatOracleUser statOracleUser = (StatOracleUser) statOracleUserDao.findByPK(new Long(userid), false);
				String username = (statOracleUser != null) ? statOracleUser.getUsername() : "";
				// String password = StringUtil.replace(statOracleUser.getPassword(), "'", "''");
				// String decryptedPassword = statOracleUserDao.decryptPass(password);

				// grant privileges
				// if previously was ticked
				if (StaticConstant.ORACLE_DISCOVERY_CREATED.equalsIgnoreCase(statOracleUser.getStatusDiscoverer())) {
					// delete EUL
					/*
					 * Runtime run = Runtime.getRuntime(); logger.info("Executing Delete EUL.."); String command =
					 * StringUtil.formatWithArguments(resourceBundle.getString("delete_eul_user"), new Object[] {
					 * username, decryptedPassword}); logger.info("command = "+ command); //Process process =run.exec(
					 * "cmd /c c:\\j2sdk1.4.2_19\\bin\\java -jar c:\\oracle\\bi\\j2ee\\home\\default-web-app\\WEB-INF\\lib\\eulbuilder.jar -connect aaa/aaa@opedev -delete_eul -log c:\\oracle\\bi\\j2ee\\home\\default-web-app\\itransport\\logs\\euldelete.log "
					 * ); Process process = run.exec("cmd /c " + command); logger.info("after execute");
					 * 
					 * StreamCaptured errorStream = new StreamCaptured(process.getErrorStream(), "ERROR");
					 * errorStream.start();
					 * 
					 * StreamCaptured outputStream = new StreamCaptured(process.getInputStream(), "OUTPUT");
					 * outputStream.start();
					 * 
					 * logger.info("waitFor.."); int exitVal = process.waitFor(); logger.info("Process exitValue: " +
					 * exitVal);
					 * 
					 * if (exitVal > 0) { throw new
					 * HibernateException("Error upon deleting EUL from oracle discoverer."); }
					 */

					// UnGrant oracle discoverer access
					statACLDao.ungrantDiscovererAccess(username, resourceBundle);

					statOracleUser.setStatusDiscoverer(StaticConstant.ORACLE_DISCOVERY_NOTCREATED);
				} else {
					// create EUL
					/*
					 * Runtime run = Runtime.getRuntime(); logger.info("Executing Create EUL.."); String command =
					 * StringUtil.formatWithArguments(resourceBundle.getString("create_eul_user"), new Object[] {
					 * username, decryptedPassword}); logger.info("command = "+ command); Process process =
					 * run.exec("cmd /c " + command); logger.info("after execute");
					 * 
					 * StreamCaptured errorStream = new StreamCaptured(process.getErrorStream(), "ERROR");
					 * errorStream.start();
					 * 
					 * StreamCaptured outputStream = new StreamCaptured(process.getInputStream(), "OUTPUT");
					 * outputStream.start();
					 * 
					 * logger.info("waitFor.."); int exitVal = process.waitFor(); logger.info("Process exitValue: " +
					 * exitVal);
					 * 
					 * if (exitVal > 0) { throw new
					 * HibernateException("Error upon creating EUL for oracle discoverer."); }
					 */

					// Grant oracle discoverer access
					statACLDao.grantDiscovererAccess(username, resourceBundle);

					statOracleUser.setStatusDiscoverer(StaticConstant.ORACLE_DISCOVERY_CREATED);
				}
				statOracleUserDao.makePersistent(statOracleUser);

				// audit trail
				Object[] arguments = { username };

				AuditTarget grantDiscovererAuditTarget = (StaticConstant.ORACLE_DISCOVERY_CREATED
						.equalsIgnoreCase(statOracleUser.getStatusDiscoverer())) ? AuditTarget.UNGRANT_DISCOVERER_USER_SUCCESSFULL
						: AuditTarget.GRANT_DISCOVERER_USER_SUCCESSFULL;

				grantDiscovererAuditTarget.setArguments(arguments);

				if (sessionUtil != null && sessionUtil.getUser() != null) {
					statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
							grantDiscovererAuditTarget);
				}
				factory.flushSession();

				// success
				StringBuffer message = new StringBuffer();
				message.append(StringUtil.formatWithArguments(resourceBundle.getString(grantDiscovererAuditTarget
						.getKey()), arguments));
				message.append(StringUtil.formatWithArguments(resourceBundle.getString("return.message"),
						new Object[] { request.getContextPath() + VIEWPAGE_CUSTOM }));
				request.setAttribute(StaticConstant.CUSTOM_MESSAGE, message.toString());
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CUSTOMMESSAGE_PAGE);
				dispatcher.forward(request, response);
			} else {
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + INVALIDREQUESTERROR_PAGE);
				dispatcher.forward(request, response);
			}
		} catch (HibernateException le) {
			le.printStackTrace();
			logger.error("Encountered HibernateException = " + ExceptionUtil.getStackTrace(le));

			// record an audit trail
			try {
				StatOracleUser statOracleUser = (StatOracleUser) statOracleUserDao.findByPK(new Long(userid), false);
				if (statOracleUser != null) {
					String username = (statOracleUser != null) ? statOracleUser.getUsername() : "";

					// audit trail
					Object[] arguments = { username };

					AuditTarget grantDiscovererAuditTarget = (StaticConstant.ORACLE_DISCOVERY_CREATED
							.equalsIgnoreCase(statOracleUser.getStatusDiscoverer())) ? AuditTarget.UNGRANT_DISCOVERER_USER_FAILED
							: AuditTarget.GRANT_DISCOVERER_USER_FAILED;
					grantDiscovererAuditTarget.setArguments(arguments);

					if (sessionUtil != null && sessionUtil.getUser() != null) {
						statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
								grantDiscovererAuditTarget);
					}
					factory.flushSession();

					StringBuffer message = new StringBuffer();
					message.append(StringUtil.formatWithArguments(resourceBundle.getString(grantDiscovererAuditTarget
							.getKey()), arguments));
					message.append(StringUtil.formatWithArguments(resourceBundle.getString("return.message"),
							new Object[] { request.getContextPath() + VIEWPAGE_CUSTOM }));
					request.setAttribute(StaticConstant.CUSTOM_MESSAGE, message.toString());
					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CUSTOMMESSAGE_PAGE);
					dispatcher.forward(request, response);
				} else {
					ExceptionUtil.handleException(le, request, response, resourceBundle, subPath + CUSTOMMESSAGE_PAGE);
				}
			} catch (Exception e) {
				e.printStackTrace();
				logger.error("Encountered Exception = " + ExceptionUtil.getStackTrace(e));

				ExceptionUtil.handleException(e, request, response, resourceBundle, subPath + CUSTOMMESSAGE_PAGE);
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered Exception = " + ExceptionUtil.getStackTrace(e));

			ExceptionUtil.handleException(e, request, response, resourceBundle, subPath + CUSTOMMESSAGE_PAGE);
		} finally {
			factory.closeSession();
		}
	}

	class StreamCaptured extends Thread {
		InputStream is;
		String type;

		StreamCaptured(InputStream is, String type) {
			this.is = is;
			this.type = type;
		}

		public void run() {
			try {
				InputStreamReader isr = new InputStreamReader(is);
				BufferedReader br = new BufferedReader(isr);
				String line = null;
				while ((line = br.readLine()) != null) {
					logger.error(type + ": " + line);
				}
				br.close();
				isr.close();
			} catch (IOException ioe) {
				ioe.printStackTrace();
				logger.error("Encountered IOException = " + ExceptionUtils.getFullStackTrace(ioe));
			}
		}
	}
}
