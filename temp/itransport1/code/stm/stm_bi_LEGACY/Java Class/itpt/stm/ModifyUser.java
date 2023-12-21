package itpt.stm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.StringTokenizer;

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
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.constants.StaticConstant;
import itpt.stm.constants.basecode.AccessLevelCode;
import itpt.stm.constants.basecode.UserDisabledCode;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatGroup;
import itpt.stm.dao.entity.StatGroupUserAssoc;
import itpt.stm.dao.entity.StatUser;
import itpt.stm.dao.hibernate.StatACLDao;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatGroupDao;
import itpt.stm.dao.hibernate.StatGroupUserAssocDao;
import itpt.stm.dao.hibernate.StatUserDao;
import itpt.stm.dao.vo.StatUserVO;
import itpt.stm.exceptions.UserException;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class ModifyUser extends GenericServlet {
	private static Log logger = LogFactory.getLog(ModifyUser.class);

	private String VIEWUSERS_PAGE = "/viewusers";
	private String MODIFYUSER_PAGE = "/EditUser.jsp";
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

		StatUserDao statUserDao = null;
		StatGroupDao statGroupDao = null;
		DaoFactory factory = DaoFactory.getInstance();
		try {
			statUserDao = factory.getStatUserDao();
			statGroupDao = factory.getStatGroupDao();

			if (!StringUtils.isEmpty(userid) && StringUtils.isNumeric(userid)) {
				StatUser statUser = (StatUser) statUserDao.findByPK(new Long(userid), false);
				if (statUser != null) {
					String password = StringUtil.replace(statUser.getPassword(), "'", "''");
					String decryptedPassword = statUserDao.decryptPass(password);

					StatUserVO statUserVO = new StatUserVO();
					BeanUtils.copyProperties(statUserVO, statUser);
					if (StringUtils.isEmpty(statUserVO.getRealName())) {
						statUserVO.setRealName("");
					}
					statUserVO.setPassword(decryptedPassword);

					String checksum = StringUtil.generateChecksum(statUserVO.getUserId() + statUserVO.getUsername());
					statUserVO.setChecksum(checksum);

					// get all groups
					ResultList resultList = statGroupDao.listAll();
					statUserVO.setResultList(resultList);

					// get current groups
					List groupsHTML = new ArrayList();
					for (Iterator itr = statUser.getGroups().iterator(); itr.hasNext();) {
						StatGroupUserAssoc statGroupUserAssoc = (StatGroupUserAssoc) itr.next();
						if (statGroupUserAssoc != null) {
							StatGroup statGroup = statGroupUserAssoc.getStatGroup();
							logger.info("statGroup = " + statGroup);
							if (statGroup != null) {
								String option = statGroup.getGroupId() + "|" + statGroup.getGroupName();
								groupsHTML.add(option);
							}
						}
					}
					statUserVO.setGroupsHTML(groupsHTML);
					if (!StringUtils.isEmpty(counterStr)) {
						int counter = new Integer(counterStr).intValue();
						statUserVO.setCounter(++counter);
					}

					request.setAttribute(StaticConstant.RESULT, statUserVO);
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
		String accessLevel = request.getParameter("accessLevel");
		String newpassword = request.getParameter("newpassword");
		String confirmpassword = request.getParameter("confirmpassword");
		String attempt = request.getParameter("attempt");
		String disabled = request.getParameter("disabled");
		String checksum = request.getParameter("checksum");
		String[] groups = request.getParameterValues("currentgroups");
		String discovereraccess = request.getParameter("discovereraccess");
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
		StatGroupDao statGroupDao = null;
		try {
			StatUserDao statUserDao = factory.getStatUserDao();
			StatGroupUserAssocDao statGroupUserAssocDao = factory.getStatGroupUserAssocDao();
			statActionLogDao = factory.getStatActionLogDao();
			statGroupDao = factory.getStatGroupDao();
			StatACLDao statACLDao = factory.getStatACLDao();

			/**
			 * Perform validation
			 */
			/*
			 * if (StringUtils.isEmpty(realname)) { errorMessages.add(resourceBundle.getString("realname.required")); }
			 */
			if (StringUtils.isEmpty(accessLevel) || "none".equalsIgnoreCase(accessLevel)) {
				errorMessages.add(resourceBundle.getString("accesslevel.required"));
			}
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
				StatUser statUser = (StatUser) statUserDao.findByPK(new Long(userid), false);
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
						// List deleteGroupRoleNameList = new ArrayList();
						// List groupRoleNameList = new ArrayList();
						boolean isObjectDeleted = false;
						Set groupList = new HashSet();

						if (sessionUtil.getUser() != null
								&& !sessionUtil.getUser().getUsername().equalsIgnoreCase(statUser.getUsername())) {
							// delete the current user-group
							for (Iterator itr = statUser.getGroups().iterator(); itr.hasNext();) {
								StatGroupUserAssoc statGroupUserAssoc = (StatGroupUserAssoc) itr.next();

								logger.info("delete group = "
										+ statGroupUserAssoc.getStatGroupUserAssocPK().getGroupId());
								itr.remove();
								statGroupUserAssocDao.makeTransient(statGroupUserAssoc);

								/*
								 * if (statGroupUserAssoc.getStatGroup() != null &&
								 * !StringUtils.isEmpty(statGroupUserAssoc.getStatGroup().getGroupRoleName())) {
								 * deleteGroupRoleNameList.add(statGroupUserAssoc.getStatGroup().getGroupRoleName()); }
								 */
								isObjectDeleted = true;
							}

							statUser = (StatUser) statUserDao.findByPK(new Long(userid), false);

							boolean adminFuncAvailable = false;
							for (int i = 0; groups != null && i < groups.length; i++) {
								logger.info("group = " + groups[i]);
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

									StatGroupUserAssoc statGroupUserAssoc = new StatGroupUserAssoc(
											statUser.getUserId(), new Long(groupId));
									groupList.add(statGroupUserAssoc);
									// groupRoleNameList.add(groupRoleName);
								}
							}

							if (adminFuncAvailable
									&& AccessLevelCode.NORMAL_USER.getKey().equalsIgnoreCase(accessLevel)) {
								throw new UserException(resourceBundle.getString("admingroups.error"));
							}

							// Han Jing on 10-10-2011 - clarified don't need such feature to control DB objects.
							/*
							 * boolean isAdministrator =
							 * AccessLevelCode.ADMINISTRATOR.getKey().equalsIgnoreCase(accessLevel) ? true : false;
							 * statACLDao.revokeRoleFromUser(deleteGroupRoleNameList, username, resourceBundle);
							 * statACLDao.grantRoleToUser(groupRoleNameList, username, isAdministrator, resourceBundle);
							 * //if the user was an admin user if (!isAdministrator &&
							 * AccessLevelCode.ADMINISTRATOR.getKey
							 * ().equalsIgnoreCase(statUser.getAccessLevel().toString())) {
							 * statACLDao.revokeAdminUser(username, resourceBundle); } else if (isAdministrator) {
							 * statACLDao.grantAdminUser(username, resourceBundle); }
							 */
						} else {
							logger.info("Trying to modify himself..");
						}

						String encryptedPassword = statUserDao.encryptPass(newpassword);
						statUser.setPassword(encryptedPassword);
						statUser.setAccessLevel(new Integer(accessLevel));
						statUser.setRealName(realname);

						statUser.setDisabled(disabled);

						if (UserDisabledCode.NO.getKey().equalsIgnoreCase(disabled)) {
							statUser.setAttempt(new Integer(0));
						}

						// to force the deleted one-to-many association objects
						if (isObjectDeleted) {
							logger.info("force flush on modifyUser");
							factory.flushSession();
						}
						if (groupList != null && groupList.size() > 0) {
							statUser.setGroups(groupList);
						}

						if (!StaticConstant.ORACLE_DISCOVERY_CREATED.equalsIgnoreCase(discovereraccess)) {
							if (StaticConstant.ORACLE_DISCOVERY_CREATED
									.equalsIgnoreCase(statUser.getStatusDiscoverer())) {
								// UnGrant oracle discoverer access
								statACLDao.ungrantDiscovererAccess(username, resourceBundle);

								// Delete user for discoverer purpose
								statACLDao.deleteUser(username, resourceBundle);
							}

							statUser.setStatusDiscoverer(StaticConstant.ORACLE_DISCOVERY_NOTCREATED);
						} else {
							if (!StaticConstant.ORACLE_DISCOVERY_CREATED.equalsIgnoreCase(statUser
									.getStatusDiscoverer())) {
								// Create oracle user for discoverer purpose
								statACLDao.createDiscovererUser(username, confirmpassword, resourceBundle);

								// Grant oracle discoverer access
								statACLDao.grantDiscovererAccess(username, resourceBundle);
							}

							statUser.setStatusDiscoverer(StaticConstant.ORACLE_DISCOVERY_CREATED);
						}

						statUserDao.makePersistent(statUser);

						// audit trail
						Object[] arguments = { username };

						AuditTarget modifyUserAuditTarget = AuditTarget.MODIFY_USER_SUCCESSFULL;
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
		} catch (UserException ue) {
			ue.printStackTrace();
			logger.error("Encountered UserException = " + ExceptionUtil.getStackTrace(ue));

			errorMessages.add(ue.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered Exception = " + ExceptionUtil.getStackTrace(e));

			errorMessages.add(resourceBundle.getString("savingerror.message"));
		} finally {
			// display error messages
			if (errorMessages != null && errorMessages.size() > 0) {
				logger.info("come here");
				StatUserVO statUserVO = new StatUserVO();
				statUserVO.setUserId(new Long(userid));
				statUserVO.setUsername(username);
				statUserVO.setAccessLevel(new Integer(accessLevel));
				statUserVO.setRealName(realname);
				statUserVO.setPassword(newpassword);
				statUserVO.setAttempt(StringUtils.isNumeric(attempt) ? new Integer(attempt) : new Integer(0));
				statUserVO.setDisabled(disabled);
				statUserVO.setChecksum(checksum);

				if (groups != null && groups.length > 0) {
					List groupList = new ArrayList();
					for (int i = 0; i < groups.length; i++) {
						if (!StringUtils.isEmpty(groups[i])) {
							groupList.add(groups[i]);
						}
					}
					statUserVO.setGroupsHTML(groupList);
				}

				ResultList resultList = statGroupDao.listAll();
				statUserVO.setResultList(resultList);

				if (!StringUtils.isEmpty(counterStr)) {
					int counter = new Integer(counterStr).intValue();
					statUserVO.setCounter(++counter);
				}

				logger.info("redirect");
				request.setAttribute(StaticConstant.RESULT, statUserVO);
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
