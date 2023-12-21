package itpt.stm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.beanutils.BeanUtils;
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
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class ModifyOracleUser extends GenericServlet {
	private static Log logger = LogFactory.getLog(ModifyOracleUser.class);

	private String VIEWUSERS_PAGE = "/vieworacleusers";
	private String MODIFYUSER_PAGE = "/EditOracleUser.jsp";
	private String INVALIDREQUESTERROR_PAGE = "/displaymessage?err=IR";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("Entering ModifyUser doGet..");

		setCredential(request);

		String userid = request.getParameter("id");
		String counterStr = request.getParameter("counter");
		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		StatOracleUserDao statOracleUserDao = null;
		DaoFactory factory = DaoFactory.getInstance();
		try {
			statOracleUserDao = factory.getStatOracleUserDao();

			if (!StringUtils.isEmpty(userid) && StringUtils.isNumeric(userid)) {
				StatOracleUser statOracleUser = (StatOracleUser) statOracleUserDao.findByPK(new Long(userid), false);
				if (statOracleUser != null) {
					String password = StringUtil.replace(statOracleUser.getPassword(), "'", "''");
					String decryptedPassword = statOracleUserDao.decryptPass(password);

					StatOracleUserVO statOracleUserVO = new StatOracleUserVO();
					BeanUtils.copyProperties(statOracleUserVO, statOracleUser);
					if (StringUtils.isEmpty(statOracleUserVO.getRealName())) {
						statOracleUserVO.setRealName("");
					}
					statOracleUserVO.setPassword(decryptedPassword);

					String checksum = StringUtil.generateChecksum(statOracleUserVO.getUserId()
							+ statOracleUserVO.getUsername());
					statOracleUserVO.setChecksum(checksum);

					if (!StringUtils.isEmpty(counterStr)) {
						int counter = new Integer(counterStr).intValue();
						statOracleUserVO.setCounter(++counter);
					}

					request.setAttribute(StaticConstant.RESULT, statOracleUserVO);
					request.setAttribute(StaticConstant.ERROR_MESSAGE, null);
					request.setAttribute(StaticConstant.CURRENT_PAGE, new Integer(page));
					request.setAttribute(StaticConstant.ORDER_BY, orderBy);
					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + MODIFYUSER_PAGE);
					dispatcher.forward(request, response);
				}
			} else {
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + INVALIDREQUESTERROR_PAGE);
				dispatcher.forward(request, response);
			}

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
		logger.info("Entering ModifyUser doPost..");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);
		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String userid = request.getParameter("userid");
		String realname = request.getParameter("realname");
		String username = request.getParameter("username");
		String newpassword = request.getParameter("newpassword");
		String confirmpassword = request.getParameter("confirmpassword");
		String disabled = request.getParameter("disabled");
		String checksum = request.getParameter("checksum");
		String counterStr = request.getParameter("counter");

		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		StringBuffer VIEWPAGE_CUSTOM = new StringBuffer(subPath + VIEWUSERS_PAGE);
		VIEWPAGE_CUSTOM.append("?pg=" + page);
		VIEWPAGE_CUSTOM.append("&ordBy=" + orderBy);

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
			if (StringUtils.isEmpty(newpassword)) {
				errorMessages.add(resourceBundle.getString("newpassword.required"));
			}
			if (StringUtils.isEmpty(confirmpassword)) {
				errorMessages.add(resourceBundle.getString("confirmpassword.required"));
			}
			if (StringUtils.isEmpty(disabled)) {
				errorMessages.add(resourceBundle.getString("disabledstatus.required"));
			}

			// if new password not match with confirm password
			if (!(newpassword.equals(confirmpassword))) {
				errorMessages.add(resourceBundle.getString("passwordnotmatch.error"));
			}

			// No error
			if (errorMessages.size() <= 0) {
				// search if the username is already exists
				StatOracleUser statOracleUser = (StatOracleUser) statOracleUserDao.findByPK(new Long(userid), false);
				if (statOracleUser != null) {
					// check for checksum
					String genChecksum = StringUtil.generateChecksum(statOracleUser.getUserId()
							+ statOracleUser.getUsername());
					logger.info("checksum = " + checksum);
					logger.info("genChecksum = " + genChecksum);
					if (StringUtils.isEmpty(checksum) || !checksum.equalsIgnoreCase(genChecksum)
							|| !StringUtils.isEmpty(userid) && !StringUtils.isNumeric(userid)) {
						RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + INVALIDREQUESTERROR_PAGE);
						dispatcher.forward(request, response);
					} else {
						// List deleteGroupRoleNameList = new ArrayList();
						// List groupRoleNameList = new ArrayList();
						boolean isObjectDeleted = false;

						String encryptedPassword = statOracleUserDao.encryptPass(newpassword);
						statOracleUser.setPassword(encryptedPassword);
						statOracleUser.setRealName(realname);
						statOracleUser.setDisabled(disabled);

						// grant privileges
						statACLDao.changeUserPassword(username, confirmpassword, resourceBundle);
						if (UserDisabledCode.YES.getKey().equalsIgnoreCase(disabled)) {
							statACLDao.lockUserAccount(username, resourceBundle);
						} else {
							statACLDao.unlockUserAccount(username, resourceBundle);
						}

						// to force the deleted one-to-many association objects
						if (isObjectDeleted) {
							logger.info("force flush on modifyUser");
							factory.flushSession();
						}
						statOracleUserDao.makePersistent(statOracleUser);

						// audit trail
						Object[] arguments = { username };

						AuditTarget modifyUserAuditTarget = AuditTarget.MODIFY_ORACLE_USER_SUCCESSFULL;
						modifyUserAuditTarget.setArguments(arguments);

						if (sessionUtil != null && sessionUtil.getUser() != null) {
							statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
									modifyUserAuditTarget);
						}
						factory.flushSession();

						// success
						StringBuffer message = new StringBuffer();
						message.append(StringUtil.formatWithArguments(resourceBundle.getString(modifyUserAuditTarget
								.getKey()), arguments));
						message.append(StringUtil.formatWithArguments(resourceBundle.getString("return.message"),
								new Object[] { request.getContextPath() + VIEWPAGE_CUSTOM }));
						request.setAttribute(StaticConstant.CUSTOM_MESSAGE, message.toString());
						RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CUSTOMMESSAGE_PAGE);
						dispatcher.forward(request, response);
					}
				} else {
					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + INVALIDREQUESTERROR_PAGE);
					dispatcher.forward(request, response);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered Exception = " + ExceptionUtil.getStackTrace(e));

			errorMessages.add(resourceBundle.getString("savingerror.message"));
		} finally {
			// display error messages
			if (errorMessages != null && errorMessages.size() > 0) {
				logger.info("come here");
				StatOracleUserVO statOracleUserVO = new StatOracleUserVO();
				statOracleUserVO.setUserId(new Long(userid));
				statOracleUserVO.setUsername(username);
				statOracleUserVO.setRealName(realname);
				statOracleUserVO.setPassword(newpassword);
				statOracleUserVO.setDisabled(disabled);
				statOracleUserVO.setChecksum(checksum);

				if (!StringUtils.isEmpty(counterStr)) {
					int counter = new Integer(counterStr).intValue();
					statOracleUserVO.setCounter(++counter);
				}

				logger.info("redirect");
				request.setAttribute(StaticConstant.RESULT, statOracleUserVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				request.setAttribute(StaticConstant.CURRENT_PAGE, new Integer(page));
				request.setAttribute(StaticConstant.ORDER_BY, orderBy);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + MODIFYUSER_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}
}
