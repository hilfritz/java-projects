package itpt.stm;

import java.io.IOException;
import java.util.ResourceBundle;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;

import itpt.stm.audit.AuditTarget;
import itpt.stm.commons.Configurator;
import itpt.stm.constants.StaticConstant;
import itpt.stm.constants.basecode.UserDisabledCode;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatUser;
import itpt.stm.dao.hibernate.StatACLDao;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatOracleUserDao;
import itpt.stm.dao.hibernate.StatUserDao;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class LockUnlockUser extends GenericServlet {
	private static Log logger = LogFactory.getLog(LockUnlockUser.class);

	private String VIEWUSERS_PAGE = "/viewusers";
	private String INVALIDREQUESTERROR_PAGE = "/displaymessage?err=IR";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {
		logger.info("Entering LockUnlockUser doPost..");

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

		StatUserDao statUserDao = null;
		StatActionLogDao statActionLogDao = null;

		DaoFactory factory = DaoFactory.getInstance();
		try {
			statUserDao = factory.getStatUserDao();
			StatACLDao statACLDao = factory.getStatACLDao();
			StatOracleUserDao statOracleUserDao = factory.getStatOracleUserDao();
			statActionLogDao = factory.getStatActionLogDao();

			if (!StringUtils.isEmpty(userid) && StringUtils.isNumeric(userid)) {
				StatUser statUser = (StatUser) statUserDao.findByPK(new Long(userid), false);
				String username = (statUser != null) ? statUser.getUsername() : "";

				String status = "";
				if (UserDisabledCode.YES.getKey().equalsIgnoreCase(statUser.getDisabled())) {
					status = "unlocked";
					if (StaticConstant.ORACLE_DISCOVERY_CREATED.equalsIgnoreCase(statUser.getStatusDiscoverer())) {
						statACLDao.unlockUserAccount(username, resourceBundle);
					}
				} else {
					status = "locked";
					if (StaticConstant.ORACLE_DISCOVERY_CREATED.equalsIgnoreCase(statUser.getStatusDiscoverer())) {
						statACLDao.lockUserAccount(username, resourceBundle);
					}
				}

				statUserDao.lockUnlockUser(new Long(userid));

				// audit trail
				Object[] arguments = { username, status };

				AuditTarget lockUnlockAuditTarget = AuditTarget.LOCKUNLOCK_SUCCESSFULL;
				lockUnlockAuditTarget.setArguments(arguments);

				if (sessionUtil != null && sessionUtil.getUser() != null) {
					statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
							lockUnlockAuditTarget);
				}

				// success
				StringBuffer message = new StringBuffer();
				message.append(StringUtil.formatWithArguments(resourceBundle.getString(lockUnlockAuditTarget.getKey()),
						arguments));
				message.append(StringUtil.formatWithArguments(resourceBundle.getString("return.message"),
						new Object[] { request.getContextPath() + VIEWPAGE_CUSTOM }));
				request.setAttribute(StaticConstant.CUSTOM_MESSAGE, message.toString());
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CUSTOMMESSAGE_PAGE);
				dispatcher.forward(request, response);
				// response.sendRedirect(request.getContextPath()+VIEWPAGE_CUSTOM);
			} else {
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + INVALIDREQUESTERROR_PAGE);
				dispatcher.forward(request, response);
			}
		} catch (HibernateException le) {
			le.printStackTrace();
			logger.error("Encountered HibernateException = " + ExceptionUtil.getStackTrace(le));

			// record an audit trail
			try {
				StatUser statUser = (StatUser) statUserDao.findByPK(new Long(userid), false);
				if (statUser != null) {
					String username = (statUser != null) ? statUser.getUsername() : "";

					// audit trail
					Object[] arguments = { username };

					AuditTarget lockUnlockAuditTarget = AuditTarget.LOCKUNLOCK_FAILED;
					lockUnlockAuditTarget.setArguments(arguments);

					if (sessionUtil != null && sessionUtil.getUser() != null) {
						statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
								lockUnlockAuditTarget);
					}
					factory.flushSession();

					StringBuffer message = new StringBuffer();
					message.append(StringUtil.formatWithArguments(resourceBundle.getString(lockUnlockAuditTarget
							.getKey()), arguments));
					message.append(StringUtil.formatWithArguments(resourceBundle.getString("return.message"),
							new Object[] { request.getContextPath() + VIEWPAGE_CUSTOM }));
					request.setAttribute(StaticConstant.CUSTOM_MESSAGE, message.toString());
					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CUSTOMMESSAGE_PAGE);
					dispatcher.forward(request, response);
				}
			} catch (Exception e) {
				e.printStackTrace();
				logger.error("Error upon updating audit record = " + ExceptionUtil.getStackTrace(e));

				ExceptionUtil.handleException(e, request, response, resourceBundle, subPath + CUSTOMMESSAGE_PAGE);
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception = " + ExceptionUtil.getStackTrace(e));

			ExceptionUtil.handleException(e, request, response, resourceBundle, subPath + CUSTOMMESSAGE_PAGE);
		} finally {
			factory.closeSession();
		}
	}

}
