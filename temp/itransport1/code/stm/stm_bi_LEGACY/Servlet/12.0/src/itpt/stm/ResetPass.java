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
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatUser;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatUserDao;
import itpt.stm.dao.vo.StatUserVO;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class ResetPass extends GenericServlet {
	private static Log logger = LogFactory.getLog(ResetPass.class);

	private String RESETPASS_VIEW = "/resetpass";
	private String RESETPASS_PAGE = "/ResetPass.jsp";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("Entering ResetPass doGet..");

		String subPath = Configurator.getString("jsp.GetPath", "");

		StatUserVO statUserVO = new StatUserVO();
		statUserVO.setCounter(0);
		request.setAttribute(StaticConstant.RESULT, statUserVO);
		RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + RESETPASS_PAGE);
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {
		logger.info("Entering ResetPass doPost..");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);
		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String username = request.getParameter("username");
		String newpassword = request.getParameter("newpassword");
		String confirmpassword = request.getParameter("confirmpassword");
		String counterStr = request.getParameter("counter");

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		StringBuffer RESETPAGE_CUSTOM = new StringBuffer(subPath + RESETPASS_VIEW);

		List errorMessages = new ArrayList();
		DaoFactory factory = DaoFactory.getInstance();

		StatActionLogDao statActionLogDao = null;
		try {
			StatUserDao statUserDao = factory.getStatUserDao();
			statActionLogDao = factory.getStatActionLogDao();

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
				StatUser statUser = statUserDao.findByUsername(username);
				if (statUser != null) {
					String encryptedPassword = statUserDao.encryptPass(newpassword);

					statUser.setPassword(encryptedPassword);
					statUserDao.makePersistent(statUser);

					// audit trail
					Object[] arguments = { username };

					AuditTarget resetPassAuditTarget = AuditTarget.RESET_PASSWORD_SUCCESSFULL;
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
							new Object[] { request.getContextPath() + RESETPAGE_CUSTOM }));
					request.setAttribute(StaticConstant.CUSTOM_MESSAGE, message.toString());
					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CUSTOMMESSAGE_PAGE);
					dispatcher.forward(request, response);
				} else {
					errorMessages.add(StringUtil.formatWithArguments(resourceBundle.getString("user_notexists.error"),
							new Object[] { username }));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered Exception = " + ExceptionUtil.getStackTrace(e));

			errorMessages.add(resourceBundle.getString("savingerror.message"));
		} finally {
			if (errorMessages != null && errorMessages.size() > 0) {
				StatUserVO statUserVO = new StatUserVO();
				statUserVO.setUsername(username);
				statUserVO.setPassword(newpassword);
				statUserVO.setConfirmPassword(confirmpassword);

				if (!StringUtils.isEmpty(counterStr)) {
					int counter = new Integer(counterStr).intValue();
					statUserVO.setCounter(++counter);
				}

				request.setAttribute(StaticConstant.RESULT, statUserVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + RESETPASS_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}

	/*
	 * private String validChangePage; private String invalidLogonPage; private String passwordErrPage; private String
	 * confirmErrPage; private String pwdTooLongErr; private String serverAddress = SMconstant.WEBSERVER_IPADDRESS;
	 * private String oracledriver = SMconstant.ORACLE_DRIVER; private String oracleurl = SMconstant.ORACLE_URL; private
	 * String oracleusername = SMconstant.ORACLE_DBO_USERNAME; private String oraclepassword =
	 * SMconstant.ORACLE_DBO_PASSWORD; private String WebSessionTout = SMconstant.WEBSESSION_TOUT;
	 * 
	 * public void init() throws javax.servlet.ServletException { validChangePage = serverAddress + "ResetPassOK.html";
	 * if (validChangePage == null) throw new
	 * ServletException("web.xml error: init parameter 'validChangePage' not found"); invalidLogonPage = serverAddress +
	 * "ChgPassErr.html"; if (invalidLogonPage == null) throw new
	 * ServletException("web.xml error: init parameter 'invalidLogonPage' not found");
	 * 
	 * passwordErrPage = serverAddress + "ChgPassErr.html"; if (passwordErrPage == null) throw new
	 * ServletException("web.xml error: init parameter 'passwordErrPage' not found"); confirmErrPage = serverAddress +
	 * "ConfirmErr.html"; if (confirmErrPage == null) throw new
	 * ServletException("web.xml error: init parameter 'confirmErrPage' not found"); pwdTooLongErr = serverAddress +
	 * "PwdTooLongErr.html"; if (passwordErrPage == null) throw new
	 * ServletException("web.xml error: init parameter 'PwdTooLongErr' not found"); }
	 * 
	 * protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse
	 * response) throws javax.servlet.ServletException, IOException {
	 * 
	 * response.setContentType("Text/html"); PrintWriter out = response.getWriter();
	 * 
	 * String userId1 = request.getParameter("userId1"); String newpass = request.getParameter("newpassword"); String
	 * confirmpass = request.getParameter("confirmpassword"); String oprName = ""; String chgpassStr = "";
	 * 
	 * //out.println("1"+request.getSession(true).getAttribute("userId"));
	 * 
	 * int errFlag = 0; int acc_level = 0; String accLevel = ""; String deptId = ""; boolean validChange = false;
	 * boolean validUsername = false; boolean validPassword = false; boolean validConfirm = false;
	 * 
	 * int cnt = 0;
	 * 
	 * if (!(newpass.equals(confirmpass))) { // if new password not match with confirm password
	 * response.sendRedirect(confirmErrPage); errFlag = 1; }
	 * 
	 * if ((newpass == null) || (confirmpass == null) || (newpass.length() == 0)) {
	 * response.sendRedirect(passwordErrPage); errFlag = 1; }
	 * 
	 * if (newpass.length() > 8) { response.sendRedirect(pwdTooLongErr); errFlag = 1; }
	 * 
	 * if (errFlag == 0) { Connection conn = null;
	 * 
	 * // out.println("2"+request.getSession(true).getAttribute("userId"));
	 * 
	 * try { Class.forName(oracledriver); conn = DriverManager.getConnection(oracleurl, oracleusername, oraclepassword);
	 * 
	 * Statement stmt = conn.createStatement(); //ResultSet rs = stmt.executeQuery("SELECT * FROM USER_M"); ResultSet rs
	 * = stmt.executeQuery("SELECT count(*) cnt FROM dbo.STM_USER where username='" + userId1 + "'"); while (rs.next())
	 * cnt = rs.getInt("CNT"); if (cnt == 1) { chgpassStr = "Update dbo.STM_USER set PASSWORD=PWDEncryption('" + newpass
	 * + "') Where USERNAME='" + userId1 + "'"; stmt.executeUpdate(chgpassStr); stmt.execute("Alter user " + userId1 +
	 * " identified by " + newpass); validChange = true; } stmt.close(); rs.close(); conn.close(); } catch (SQLException
	 * e) { out.println("SQLException: " + e.getMessage() + "<BR>"); } catch (ClassNotFoundException e) {
	 * out.println("ClassNotFoundException: " + e.getMessage() + "<BR>"); } finally { //Clean up resources, close the
	 * connection. if (conn != null) { try { conn.close(); } catch (Exception ignored) { } } }
	 * 
	 * if (cnt == 0) { out.println("The user name is invalid, please check it!!!" + "<BR>"); } else if (validChange) {
	 * response.sendRedirect(validChangePage); } else response.sendRedirect(invalidLogonPage);
	 * 
	 * } // errFlag = 0 }
	 */

}
