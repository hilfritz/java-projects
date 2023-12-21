package itpt.stm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itpt.stm.audit.AuditTarget;
import itpt.stm.commons.Configurator;
import itpt.stm.constants.StaticConstant;
import itpt.stm.constants.basecode.UserDisabledCode;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatOracleUser;
import itpt.stm.dao.hibernate.StatACLDao;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatOracleUserDao;
import itpt.stm.dao.vo.StatOracleUserVO;
import itpt.stm.exceptions.ObjectAlreadyExistException;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class NewOracleUser extends GenericServlet {
	private static Log logger = LogFactory.getLog(NewOracleUser.class);

	private String NEWUSER_PAGE = "/NewOracleUser.jsp";
	private String VIEWUSERS_PAGE = "/vieworacleusers";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("Entering NewOracleUser doGet..");

		setCredential(request);
		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");
		String counterStr = request.getParameter("counter");

		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatOracleUserVO statOracleUserVO = new StatOracleUserVO();
			statOracleUserVO.setResultList(null);
			if (!StringUtils.isEmpty(counterStr)) {
				int counter = new Integer(counterStr).intValue();
				statOracleUserVO.setCounter(++counter);
			}

			request.setAttribute(StaticConstant.RESULT, statOracleUserVO);
			RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + NEWUSER_PAGE);
			dispatcher.forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered Exception = " + ExceptionUtil.getStackTrace(e));

			ExceptionUtil.handleException(e, request, response, resourceBundle, subPath + CUSTOMMESSAGE_PAGE);
		} finally {
			factory.closeSession();
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {
		logger.info("Entering NewUser doPost..");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);
		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String realname = request.getParameter("realname");
		String username = request.getParameter("username");
		String newpassword = request.getParameter("newpassword");
		String confirmpassword = request.getParameter("confirmpassword");
		String counterStr = request.getParameter("counter");

		setCredential(request);

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		List errorMessages = new ArrayList();
		DaoFactory factory = DaoFactory.getInstance();

		StatActionLogDao statActionLogDao = null;
		try {
			StatOracleUserDao statOracleUserDao = factory.getStatOracleUserDao();
			statActionLogDao = factory.getStatActionLogDao();
			StatACLDao statACLDao = factory.getStatACLDao();

			/**
			 * Perform validation
			 */
			if (StringUtils.isEmpty(username)) {
				errorMessages.add(resourceBundle.getString("username.required"));
			}
			if (StringUtils.isEmpty(newpassword)) {
				errorMessages.add(resourceBundle.getString("newpassword.required"));
			}
			if (StringUtils.isEmpty(confirmpassword)) {
				errorMessages.add(resourceBundle.getString("confirmpassword.required"));
			}

			// if new password not match with confirm password
			if (!(newpassword.equals(confirmpassword))) {
				errorMessages.add(resourceBundle.getString("passwordnotmatch.error"));
			}

			// No error
			if (errorMessages.size() <= 0) {
				// search if the username is already exists
				StatOracleUser existingUser = statOracleUserDao.findByUsername(username);
				if (existingUser != null) {
					String errorMessage = StringUtil.formatWithArguments(resourceBundle
							.getString("useralreadyexists.error"), new Object[] { username });
					throw new ObjectAlreadyExistException(errorMessage);
				} else {
					String encryptedPassword = statOracleUserDao.encryptPass(newpassword);

					Long sequenceNo = statOracleUserDao.getNextSequence();

					StatOracleUser statOracleUser = new StatOracleUser();
					statOracleUser.setUserId(sequenceNo);
					statOracleUser.setUsername(username);
					statOracleUser.setPassword(encryptedPassword);
					statOracleUser.setRealName(realname);
					statOracleUser.setDisabled(UserDisabledCode.NO.getKey());

					// Create oracle user for discoverer purpose
					statACLDao.createDiscovererUser(username, confirmpassword, resourceBundle);

					statOracleUserDao.createPersistent(statOracleUser);

					// audit trail
					Object[] arguments = { username };

					AuditTarget newUserAuditTarget = AuditTarget.CREATE_ORACLE_USER_SUCCESSFULL;
					newUserAuditTarget.setArguments(arguments);

					if (sessionUtil != null && sessionUtil.getUser() != null) {
						statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
								newUserAuditTarget);
					}
					factory.flushSession();

					// success
					StringBuffer message = new StringBuffer();
					message.append(StringUtil.formatWithArguments(
							resourceBundle.getString(newUserAuditTarget.getKey()), arguments));
					message.append(StringUtil.formatWithArguments(resourceBundle.getString("return.message"),
							new Object[] { request.getContextPath() + subPath + VIEWUSERS_PAGE + "" }));
					request.setAttribute(StaticConstant.CUSTOM_MESSAGE, message.toString());
					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CUSTOMMESSAGE_PAGE);
					dispatcher.forward(request, response);
				}
			}
		} catch (ObjectAlreadyExistException ue) {
			ue.printStackTrace();
			logger.error("Encountered ObjectAlreadyExistException = " + ExceptionUtil.getStackTrace(ue));

			errorMessages.add(ue.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered Exception = " + ExceptionUtil.getStackTrace(e));

			errorMessages.add(resourceBundle.getString("savingerror.message"));
		} finally {
			if (errorMessages != null && errorMessages.size() > 0) {
				StatOracleUserVO statOracleUserVO = new StatOracleUserVO();
				statOracleUserVO.setRealName(realname);
				statOracleUserVO.setUsername(username);
				statOracleUserVO.setPassword(newpassword);
				statOracleUserVO.setConfirmPassword(confirmpassword);

				if (!StringUtils.isEmpty(counterStr)) {
					int counter = new Integer(counterStr).intValue();
					statOracleUserVO.setCounter(++counter);
				}

				request.setAttribute(StaticConstant.RESULT, statOracleUserVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + NEWUSER_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}
}
