package itpt.stm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.StringTokenizer;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itpt.stm.audit.AuditTarget;
import itpt.stm.commons.Configurator;
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.constants.StaticConstant;
import itpt.stm.constants.basecode.AccessLevelCode;
import itpt.stm.constants.basecode.UserDisabledCode;
import itpt.stm.constants.basecode.UserStatusCode;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatGroup;
import itpt.stm.dao.entity.StatGroupUserAssoc;
import itpt.stm.dao.entity.StatUser;
import itpt.stm.dao.hibernate.StatACLDao;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatGroupDao;
import itpt.stm.dao.hibernate.StatUserDao;
import itpt.stm.dao.vo.StatUserVO;
import itpt.stm.exceptions.ObjectAlreadyExistException;
import itpt.stm.exceptions.UserException;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class NewUser extends GenericServlet {
	private static Log logger = LogFactory.getLog(NewUser.class);

	private String NEWUSER_PAGE = "/NewUser.jsp";
	private String VIEWUSERS_PAGE = "/viewusers";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("Entering NewUser doGet..");

		setCredential(request);
		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");
		String counterStr = request.getParameter("counter");

		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatGroupDao statGroupDao = factory.getStatGroupDao();
			ResultList resultList = statGroupDao.listAll();

			StatUserVO statUserVO = new StatUserVO();
			statUserVO.setResultList(resultList);
			if (!StringUtils.isEmpty(counterStr)) {
				int counter = new Integer(counterStr).intValue();
				statUserVO.setCounter(++counter);
			}

			request.setAttribute(StaticConstant.RESULT, statUserVO);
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
		String accessLevel = request.getParameter("accessLevel");
		String newpassword = request.getParameter("newpassword");
		String confirmpassword = request.getParameter("confirmpassword");
		String[] groups = request.getParameterValues("currentgroups");
		String discovereraccess = request.getParameter("discovereraccess");
		String counterStr = request.getParameter("counter");

		logger.debug("RealName: " + realname + ", UserName: " + username);

		setCredential(request);

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);

		String subPath = Configurator.getString("jsp.GetPath", "");

		List errorMessages = new ArrayList();

		DaoFactory factory = DaoFactory.getInstance();

		StatActionLogDao statActionLogDao = null;

		try {

			StatUserDao statUserDao = factory.getStatUserDao();
			statActionLogDao = factory.getStatActionLogDao();
			StatACLDao statACLDao = factory.getStatACLDao();
			StatGroupDao statGroupDao = factory.getStatGroupDao();

			/**
			 * Perform validation
			 */
			/*
			 * if (StringUtils.isEmpty(realname)) { errorMessages.add(resourceBundle.getString("realname.required")); }
			 */
			if (StringUtils.isEmpty(username)) {
				errorMessages.add(resourceBundle.getString("username.required"));
			}
			if (StringUtils.isEmpty(accessLevel) || "none".equalsIgnoreCase(accessLevel)) {
				errorMessages.add(resourceBundle.getString("accesslevel.required"));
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
				StatUser existingUser = statUserDao.findByUsername(username);
				if (existingUser != null) {
					String errorMessage = StringUtil.formatWithArguments(resourceBundle
							.getString("useralreadyexists.error"), new Object[] { username });
					throw new ObjectAlreadyExistException(errorMessage);
				} else {
					String encryptedPassword = statUserDao.encryptPass(newpassword);

					Long sequenceNo = statUserDao.getNextSequence();

					StatUser statUser = new StatUser();
					statUser.setUserId(sequenceNo);
					statUser.setUsername(username);
					statUser.setPassword(encryptedPassword);
					statUser.setAccessLevel(new Integer(accessLevel));
					statUser.setRealName(realname);
					statUser.setStatus(new Integer(UserStatusCode.RELEASED.getKey()));
					statUser.setAttempt(new Integer(0));
					statUser.setDisabled(UserDisabledCode.NO.getKey());

					boolean adminFuncAvailable = false;
					// List groupRoleNameList = new ArrayList();
					if (groups != null && groups.length > 0) {
						Set groupList = new HashSet();
						for (int i = 0; i < groups.length; i++) {
							if (!StringUtils.isEmpty(groups[i])) {
								StringTokenizer st = new StringTokenizer(groups[i], "|");
								String groupId = st.nextToken();
								st.nextToken();
								// String groupRoleName = st.nextToken();

								StatGroup statGroup = (StatGroup) statGroupDao.findByPK(new Long(groupId), false);
								if (statGroup != null && statGroup.getAdminFunctions() != null) {
									List sortedList = new ArrayList(statGroup.getAdminFunctions());
									if (sortedList != null && sortedList.size() > 0) {
										adminFuncAvailable = true;
									}
								}

								StatGroupUserAssoc statGroupUserAssoc = new StatGroupUserAssoc(sequenceNo, new Long(
										groupId));
								groupList.add(statGroupUserAssoc);

								// groupRoleNameList.add(groupRoleName);
							}
						}

						if (adminFuncAvailable && AccessLevelCode.NORMAL_USER.getKey().equalsIgnoreCase(accessLevel)) {
							throw new UserException(resourceBundle.getString("admingroups.error"));
						}

						statUser.setGroups(groupList);
					}

					if (StaticConstant.ORACLE_DISCOVERY_CREATED.equalsIgnoreCase(discovereraccess)) {
						// Create oracle user for discoverer purpose
						statACLDao.createDiscovererUser(username, confirmpassword, resourceBundle);

						// Grant oracle discoverer access
						statACLDao.grantDiscovererAccess(username, resourceBundle);

						statUser.setStatusDiscoverer(StaticConstant.ORACLE_DISCOVERY_CREATED);
					}

					statUserDao.createPersistent(statUser);

					// Han Jing on 10-10-2011 - clarified don't need such feature to control DB objects.
					/*
					 * boolean isAdministrator = AccessLevelCode.ADMINISTRATOR.getKey().equalsIgnoreCase(accessLevel) ?
					 * true : false; statACLDao.createUser(username, resourceBundle); if (isAdministrator) {
					 * statACLDao.grantAdminUser(username, resourceBundle); }
					 * statACLDao.grantRoleToUser(groupRoleNameList, username, isAdministrator, resourceBundle);
					 */

					// audit trail
					Object[] arguments = { username };

					AuditTarget newUserAuditTarget = AuditTarget.CREATE_USER_SUCCESSFULL;
					newUserAuditTarget.setArguments(arguments);

					if (sessionUtil != null && sessionUtil.getUser() != null) {
						statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
								newUserAuditTarget);
					}
					factory.flushSession();

					logger.debug("##### Flushing Session ####");

					// success
					StringBuffer message = new StringBuffer();

					message.append(StringUtil.formatWithArguments(
							resourceBundle.getString(newUserAuditTarget.getKey()), arguments));
					message.append(StringUtil.formatWithArguments(resourceBundle.getString("return.message"),
							new Object[] { request.getContextPath() + subPath + VIEWUSERS_PAGE + "" }));

					logger.debug("message = " + message.toString());

					request.setAttribute(StaticConstant.CUSTOM_MESSAGE, message.toString());

					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CUSTOMMESSAGE_PAGE);

					logger.debug(request.getHeaderNames().toString());

					dispatcher.forward(request, response);
				}

				/*
				 * Connection conn = null; try { Class.forName(oracledriver); conn =
				 * DriverManager.getConnection(oracleurl, oracleusername, oraclepassword); Statement stmt =
				 * conn.createStatement(); insertStr =
				 * "insert into stat_user(username,password,access_level,dept_id,status,attempt) values("; insertStr +=
				 * "'" + userId1 + "',"; insertStr += "PWDEncryption('" + newpass + "'),"; insertStr += accLevel1 + ",";
				 * insertStr += "'" + deptId1 + "',"; insertStr += String.valueOf(status) + ",0)";
				 * 
				 * stmt.execute(insertStr);
				 * 
				 * newUserCreated = true; conn.close(); } catch (SQLException e) { out.println("SQLException: " +
				 * e.getMessage() + "<BR>"); out.println("Please contact DBA!!!" + "<BR>"); //while((e =
				 * e.getNextException()) != null) // out.println(e.getMessage() + "<BR>"); } catch
				 * (ClassNotFoundException e) { out.println("ClassNotFoundException: " + e.getMessage() + "<BR>"); }
				 * finally { //Clean up resources, close the connection. if (conn != null) { try { conn.close(); } catch
				 * (Exception ignored) { } } }
				 */

				// if (newUserCreated) {
				/*
				 * HttpSession session = request.getSession(true);
				 * 
				 * session.setAttribute("userId", userId); session.setAttribute("accLevel", accLevel);
				 * session.setAttribute("deptId", deptId);
				 * session.setMaxInactiveInterval(Integer.parseInt(WebSessionTout));
				 */
				// } else {
				// response.sendRedirect(invalidCreatePage);
				// }
			}
		} catch (ObjectAlreadyExistException oe) {
			oe.printStackTrace();
			logger.error("Encountered ObjectAlreadyExistException = " + ExceptionUtil.getStackTrace(oe));

			errorMessages.add(oe.getMessage());
		} catch (UserException ue) {
			ue.printStackTrace();
			logger.error("Encountered UserException = " + ExceptionUtil.getStackTrace(ue));

			errorMessages.add(ue.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered Exception = " + ExceptionUtil.getStackTrace(e));

			errorMessages.add(resourceBundle.getString("savingerror.message"));
		} finally {
			if (errorMessages != null && errorMessages.size() > 0) {
				StatGroupDao statGroupDao = factory.getStatGroupDao();
				ResultList resultList = statGroupDao.listAll();

				StatUserVO statUserVO = new StatUserVO();
				statUserVO.setRealName(realname);
				statUserVO.setUsername(username);
				statUserVO.setAccessLevel(new Integer(accessLevel));
				statUserVO.setPassword(newpassword);
				statUserVO.setConfirmPassword(confirmpassword);

				if (groups != null && groups.length > 0) {
					List groupList = new ArrayList();
					for (int i = 0; i < groups.length; i++) {
						if (!StringUtils.isEmpty(groups[i])) {
							groupList.add(groups[i]);
						}
					}
					statUserVO.setGroupsHTML(groupList);
				}
				statUserVO.setResultList(resultList);

				if (!StringUtils.isEmpty(counterStr)) {
					int counter = new Integer(counterStr).intValue();
					statUserVO.setCounter(++counter);
				}

				request.setAttribute(StaticConstant.RESULT, statUserVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + NEWUSER_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}
}
