package itpt.stm;

import java.io.IOException;
import java.util.ArrayList;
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
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatUser;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatUserDao;
import itpt.stm.dao.vo.StatUserVO;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class ChgPass extends GenericServlet {

	private static Log logger = LogFactory.getLog(ChgPass.class);

	private String VIEWCHANGEPASS_PAGE = "/changepass";
	private String CHANGEPASS_PAGE = "/ChangePass.jsp";
	private String INVALIDREQUESTERROR_PAGE = "/displaymessage?err=IR";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		logger.info("doGet: Changing Password");

		setCredential(request);

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);

		String subPath = Configurator.getString("jsp.GetPath", "");

		SessionUtil sessionUtil = SessionUtil.getInstance();

		sessionUtil.setHttpResponse(response);

		sessionUtil.setHttpRequest(request);

		String username = (sessionUtil.getUser() != null) ? sessionUtil.getUser().getUsername() : "";

		Long userid = (sessionUtil.getUser() != null) ? sessionUtil.getUser().getUserId() : new Long(0);

		try {
			StatUserVO statUserVO = new StatUserVO();

			statUserVO.setUsername(username);

			statUserVO.setUserId(userid);

			String checksum = StringUtil.generateChecksum(statUserVO.getUserId() + statUserVO.getUsername());

			statUserVO.setChecksum(checksum);

			request.setAttribute(StaticConstant.RESULT, statUserVO);

			RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CHANGEPASS_PAGE);

			dispatcher.forward(request, response);

		} catch (Exception e) {

			logger.trace("ERR_CHGPASS_GET: " + ExceptionUtil.getStackTrace(e));

			ExceptionUtil.handleException(e, request, response, resourceBundle, subPath + CUSTOMMESSAGE_PAGE);
		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {

		logger.info("doPost: Changing Password");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();

		sessionUtil.setHttpResponse(response);

		sessionUtil.setHttpRequest(request);

		if (!sessionUtil.checkValidSession()) {
			return;
		}

		String userid = request.getParameter("userid");

		String username = request.getParameter("username");

		String oldpassword = request.getParameter("oldpassword");

		String newpassword = request.getParameter("newpassword");

		String confirmpassword = request.getParameter("confirmnewpassword");

		String checksum = request.getParameter("checksum");

		String counterStr = request.getParameter("counter");

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);

		String subPath = Configurator.getString("jsp.GetPath", "");

		ArrayList errorMessages = new ArrayList();

		DaoFactory factory = DaoFactory.getInstance();

		StatActionLogDao statActionLogDao = null;

		try {

			logger.info("Checking Details...");

			StatUserDao statUserDao = factory.getStatUserDao();

			statActionLogDao = factory.getStatActionLogDao();

			if (StringUtils.isEmpty(oldpassword)) {
				errorMessages.add(resourceBundle.getString("oldpassword.required"));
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

			StatUser statUser = statUserDao.findByUsername(username);

			// check old password must be match with the database
			String decryptedPassword = statUserDao.decryptPass(statUser.getPassword());
			if (statUser != null && !oldpassword.equals(decryptedPassword)) {
				errorMessages.add(resourceBundle.getString("oldpasswordnotmatch.error"));
			}

			// No error
			if (errorMessages.size() <= 0) {
				if (statUser != null) {
					// check for checksum
					String genChecksum = StringUtil.generateChecksum(statUser.getUserId() + statUser.getUsername());
					logger.info("checksum = " + checksum);
					logger.info("genChecksum = " + genChecksum);
					if (StringUtils.isEmpty(checksum) || !checksum.equalsIgnoreCase(genChecksum)
							|| !StringUtils.isEmpty(userid) && !StringUtils.isNumeric(userid)) {
						RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + INVALIDREQUESTERROR_PAGE);
						dispatcher.forward(request, response);
					} else {
						String encryptedPassword = statUserDao.encryptPass(newpassword);

						statUser.setPassword(encryptedPassword);
						statUserDao.makePersistent(statUser);

						// audit trail
						Object[] arguments = { username };

						AuditTarget resetPassAuditTarget = AuditTarget.CHANGE_PASSWORD_SUCCESSFULL;
						resetPassAuditTarget.setArguments(arguments);

						if (sessionUtil != null && sessionUtil.getUser() != null) {
							statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
									resetPassAuditTarget);
						}
						factory.flushSession();

						// success
						StringBuffer message = new StringBuffer();
						message.append(StringUtil.formatWithArguments(resourceBundle.getString(resetPassAuditTarget
								.getKey()), arguments));
						message.append(StringUtil.formatWithArguments(resourceBundle.getString("return.message"),
								new Object[] { request.getContextPath() + subPath + VIEWCHANGEPASS_PAGE }));
						request.setAttribute(StaticConstant.CUSTOM_MESSAGE, message.toString());
						RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CUSTOMMESSAGE_PAGE);
						dispatcher.forward(request, response);
						return;
					}
				}
			}
		} catch (Exception e) {

			logger.trace("ERR_CHGPASS_POST: " + ExceptionUtil.getStackTrace(e));

			errorMessages.add(resourceBundle.getString("savingerror.message"));

		} finally {

			if (errorMessages != null && errorMessages.size() > 0) {
				StatUserVO statUserVO = new StatUserVO();
				statUserVO.setUsername(username);
				statUserVO.setUserId(new Long(userid));
				statUserVO.setOldPassword(oldpassword);
				statUserVO.setPassword(newpassword);
				statUserVO.setConfirmPassword(confirmpassword);
				statUserVO.setChecksum(checksum);

				if (!StringUtils.isEmpty(counterStr)) {
					int counter = new Integer(counterStr).intValue();
					statUserVO.setCounter(++counter);
				}

				request.setAttribute(StaticConstant.RESULT, statUserVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CHANGEPASS_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}
}
