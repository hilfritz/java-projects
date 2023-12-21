package itpt.stm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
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
import org.hibernate.Hibernate;

import itpt.stm.audit.AuditTarget;
import itpt.stm.commons.Configurator;
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.constants.StaticConstant;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatAdminFunc;
import itpt.stm.dao.entity.StatAdminGroupFuncAssoc;
import itpt.stm.dao.entity.StatFunc;
import itpt.stm.dao.entity.StatGroup;
import itpt.stm.dao.entity.StatGroupFuncAssoc;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatAdminFuncDao;
import itpt.stm.dao.hibernate.StatAdminGroupFuncAssocDao;
import itpt.stm.dao.hibernate.StatFuncDao;
import itpt.stm.dao.hibernate.StatGroupDao;
import itpt.stm.dao.hibernate.StatGroupFuncAssocDao;
import itpt.stm.dao.vo.StatGroupVO;
import itpt.stm.exceptions.ObjectAlreadyExistException;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class ModifyGroup extends GenericServlet {
	private static Log logger = LogFactory.getLog(ModifyGroup.class);

	private String VIEWGROUPS_PAGE = "/viewgroups";
	private String MODIFYGROUP_PAGE = "/EditGroup.jsp";
	private String INVALIDREQUESTERROR_PAGE = "/displaymessage?err=IR";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("Entering ModifyGroup doGet..");

		setCredential(request);
		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		String groupid = request.getParameter("id");
		String groupname = request.getParameter("groupname");
		// String grouprolename = request.getParameter("grouprolename");
		String funcTypeStr = request.getParameter("functype");
		String counterStr = request.getParameter("counter");
		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";

		StatGroupDao statGroupDao = null;
		DaoFactory factory = DaoFactory.getInstance();
		try {
			statGroupDao = factory.getStatGroupDao();
			StatAdminFuncDao statAdminFuncDao = (StatAdminFuncDao) factory.getStatAdminFuncDao();
			StatFuncDao statFuncDao = (StatFuncDao) factory.getStatFuncDao();

			if (!StringUtils.isEmpty(groupid) && StringUtils.isNumeric(groupid)) {
				ResultList resultList = null;
				if (!StringUtils.isEmpty(funcTypeStr) && StringUtils.isNumeric(funcTypeStr)) {
					Integer funcType = new Integer(funcTypeStr);

					if (StaticConstant.ADMINISTRATION_FUNCTION_TYPE.equalsIgnoreCase(funcTypeStr)) {
						resultList = statAdminFuncDao.listAll();
					} else {
						resultList = statFuncDao.findByFunctionType(funcType);
					}
				}

				StatGroup statGroup = (StatGroup) statGroupDao.findByPK(new Long(groupid), false);
				if (statGroup != null) {
					Hibernate.initialize(statGroup);
					Hibernate.initialize(statGroup.getAdminFunctions());
					Hibernate.initialize(statGroup.getFunctions());

					StatGroupVO statGroupVO = new StatGroupVO();
					BeanUtils.copyProperties(statGroupVO, statGroup);

					String checksum = StringUtil.generateChecksum(statGroupVO.getGroupId() + "");
					statGroupVO.setChecksum(checksum);
					statGroupVO.setFuncType(funcTypeStr);
					statGroupVO.setResultList(resultList);
					if (!StringUtils.isEmpty(groupname)) {
						statGroupVO.setGroupName(groupname);
					}
					/*
					 * if (!StringUtils.isEmpty(grouprolename)) { statGroupVO.setGroupRoleName(grouprolename); }
					 */

					// get current functions
					List functionsHTML = new ArrayList();
					if (StaticConstant.ADMINISTRATION_FUNCTION_TYPE.equalsIgnoreCase(funcTypeStr)) {
						List sortedList = new ArrayList(statGroup.getAdminFunctions());
						Collections.sort(sortedList, StatAdminGroupFuncAssoc.SORT_BY_ORDERNO);

						for (Iterator itr = sortedList.iterator(); itr.hasNext();) {
							StatAdminGroupFuncAssoc statAdminGroupFuncAssoc = (StatAdminGroupFuncAssoc) itr.next();
							if (statAdminGroupFuncAssoc != null) {
								StatAdminFunc statAdminFunc = statAdminGroupFuncAssoc.getStatAdminFunc();
								if (statAdminFunc == null) {
									statAdminFunc = (StatAdminFunc) statAdminFuncDao.findByPK(statAdminGroupFuncAssoc
											.getStatAdminGroupFuncAssocPK().getFuncId(), false);
								}
								if (statAdminFunc != null) {
									String option = statAdminFunc.getFuncId() + "|" + statAdminFunc.getFuncName() + "|"
											+ statAdminFunc.getFuncDetail();
									logger.info(option);
									functionsHTML.add(option);
								}
							}
						}
					} else if (!StringUtils.isEmpty(funcTypeStr) && StringUtils.isNumeric(funcTypeStr)) {
						List sortedList = new ArrayList(statGroup.getFunctions());
						Collections.sort(sortedList, StatGroupFuncAssoc.SORT_BY_ORDERNO);

						for (Iterator itr = sortedList.iterator(); itr.hasNext();) {
							StatGroupFuncAssoc statGroupFuncAssoc = (StatGroupFuncAssoc) itr.next();
							if (statGroupFuncAssoc != null) {
								StatFunc statFunc = statGroupFuncAssoc.getStatFunc();
								if (statFunc == null) {
									statFunc = (StatFunc) statFuncDao.findByPK(statGroupFuncAssoc
											.getStatGroupFuncAssocPK().getFuncId(), false);
								}
								if (statFunc != null && statFunc.getFuncType() != null
										&& funcTypeStr.equalsIgnoreCase(statFunc.getFuncType().toString())) {
									String option = statFunc.getFuncId() + "|" + statFunc.getFuncName() + "|"
											+ statFunc.getFuncDetail();
									functionsHTML.add(option);
								}
							}
						}
					}
					statGroupVO.setFunctionsHTML(functionsHTML);
					if (!StringUtils.isEmpty(counterStr)) {
						int counter = new Integer(counterStr).intValue();
						statGroupVO.setCounter(++counter);
					}

					request.setAttribute(StaticConstant.RESULT, statGroupVO);
					request.setAttribute(StaticConstant.ERROR_MESSAGE, null);
					request.setAttribute(StaticConstant.CURRENT_PAGE, new Integer(page));
					request.setAttribute(StaticConstant.ORDER_BY, orderBy);
					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + MODIFYGROUP_PAGE);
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
		logger.info("Entering ModifyGroup doPost..");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);
		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String groupid = request.getParameter("groupid");
		String groupname = request.getParameter("groupname");
		// String grouprolename = request.getParameter("grouprolename");
		String checksum = request.getParameter("checksum");
		String funcTypeStr = request.getParameter("functype");
		String[] functions = request.getParameterValues("currentfunctions");
		String counterStr = request.getParameter("counter");

		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		StringBuffer VIEWPAGE_CUSTOM = new StringBuffer(subPath + VIEWGROUPS_PAGE);
		VIEWPAGE_CUSTOM.append("?pg=" + page);
		VIEWPAGE_CUSTOM.append("&ordBy=" + orderBy);

		List errorMessages = new ArrayList();
		DaoFactory factory = DaoFactory.getInstance();

		StatActionLogDao statActionLogDao = null;
		StatAdminFuncDao statAdminFuncDao = null;
		StatFuncDao statFuncDao = null;
		try {
			StatGroupDao statGroupDao = factory.getStatGroupDao();
			statActionLogDao = factory.getStatActionLogDao();
			statAdminFuncDao = (StatAdminFuncDao) factory.getStatAdminFuncDao();
			statFuncDao = (StatFuncDao) factory.getStatFuncDao();
			StatGroupFuncAssocDao statGroupFuncAssocDao = factory.getStatGroupFuncAssocDao();
			StatAdminGroupFuncAssocDao statAdminGroupFuncAssocDao = factory.getStatAdminGroupFuncAssocDao();
			// StatACLDao statACLDao = factory.getStatACLDao();

			/**
			 * Perform validation
			 */
			if (StringUtils.isEmpty(groupname)) {
				errorMessages.add(resourceBundle.getString("groupname.required"));
			}
			/*
			 * if (StringUtils.isEmpty(grouprolename)) {
			 * errorMessages.add(resourceBundle.getString("grouprolename.required")); } if
			 * (!StringUtils.isAlphanumeric(grouprolename)) { if (!StringUtils.contains(grouprolename, "_")) {
			 * errorMessages.add(resourceBundle.getString("grouprolenamemustalphanumeric.required")); } }
			 */

			// No error
			if (errorMessages.size() <= 0) {
				// search if the group name is already exists
				StatGroup statGroup = statGroupDao.findByPK(new Long(groupid), false);
				if (statGroup != null) {
					String existingGroupName = statGroup.getGroupName();
					// String existingRoleName = statGroup.getGroupRoleName();

					// check for checksum
					String genChecksum = StringUtil.generateChecksum(statGroup.getGroupId() + "");
					logger.info("checksum = " + checksum);
					logger.info("genChecksum = " + genChecksum);
					if (StringUtils.isEmpty(checksum) || !checksum.equalsIgnoreCase(genChecksum)
							|| !StringUtils.isEmpty(groupid) && !StringUtils.isNumeric(groupid)) {
						RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + INVALIDREQUESTERROR_PAGE);
						dispatcher.forward(request, response);
					} else {
						StatGroup existingStatGroup = statGroupDao.findByGroupName(groupname);
						if (!groupname.equalsIgnoreCase(existingGroupName) && existingStatGroup != null) {
							String errorMessage = StringUtil.formatWithArguments(resourceBundle
									.getString("groupalreadyexists.error"), new Object[] { groupname });
							throw new ObjectAlreadyExistException(errorMessage);
						}

						// AccessControlListCode searchACLListCode = new AccessControlListCode();
						boolean isObjectDeleted = false;
						if (StaticConstant.ADMINISTRATION_FUNCTION_TYPE.equalsIgnoreCase(funcTypeStr)
								&& statGroup.getAdminFunctions() != null) {
							// delete the current group-admin-function
							logger.info("statGroup.getAdminFunctions().size() = "
									+ statGroup.getAdminFunctions().size());
							for (Iterator itr = statGroup.getAdminFunctions().iterator(); itr.hasNext();) {
								StatAdminGroupFuncAssoc statAdminGroupFuncAssoc = (StatAdminGroupFuncAssoc) itr.next();

								StatAdminFunc statAdminFunc = statAdminGroupFuncAssoc.getStatAdminFunc();
								logger.info("statAdminFunc = " + statAdminFunc);
								if (statAdminFunc != null) {
									// Han Jing on 10-10-2011 - clarified don't need such feature to control DB objects.
									/*
									 * String dbObjectFull = statAdminFunc.getDbObject();
									 * 
									 * if (!StringUtils.isEmpty(dbObjectFull)) { StringTokenizer st = new
									 * StringTokenizer(dbObjectFull, ","); while(st.hasMoreTokens()) { String dbObject =
									 * st.nextToken(); logger.info("delete adminfunc dbObject = "+ dbObject); if
									 * (!StringUtils.isEmpty(dbObject)) { StringTokenizer st1 = new
									 * StringTokenizer(dbObject, ":"); String dbObjectName = st1.nextToken();
									 * st1.nextToken(); String dbACLCode = st1.nextToken();
									 * 
									 * //Check for more than privileges has been assigned to the group int selectCount =
									 * 0; int insertCount = 0; int updateCount = 0; int deleteCount = 0; int
									 * executeCount = 0; for(Iterator itr1 = statGroup.getAdminFunctions().iterator();
									 * itr1.hasNext(); ) { StatAdminGroupFuncAssoc statAdminGroupFuncAssoc1 =
									 * (StatAdminGroupFuncAssoc) itr1.next(); StatAdminFunc statAdminFunc1 =
									 * statAdminGroupFuncAssoc1.getStatAdminFunc();
									 * 
									 * logger.info("dbObjectName = "+ dbObjectName);
									 * logger.info("statAdminFunc1.getDbObject() = "+ statAdminFunc1.getDbObject()); if
									 * (!StringUtils.isEmpty(statAdminFunc1.getDbObject()) &&
									 * statAdminFunc1.getDbObject().indexOf(dbObjectName) != -1) { String[] dbObjectArr
									 * = statAdminFunc1.getDbObject().split(",");
									 * 
									 * for(int i = 0; i < dbObjectArr.length; i++) { if
									 * (!StringUtils.isEmpty(dbObjectArr[i])) { String[] privelgesArr =
									 * dbObjectArr[i].split(":"); String name = privelgesArr[0]; String type =
									 * privelgesArr[1]; String aclCode = privelgesArr[2];
									 * 
									 * logger.info("name = "+ name); if (!name.equalsIgnoreCase(dbObjectName)) {
									 * continue; }
									 * 
									 * for(int j = 0; j < aclCode.length(); j++) { AccessControlListCode aclListCode =
									 * (AccessControlListCode)
									 * searchACLListCode.findByKey(String.valueOf(aclCode.charAt(j))); if
									 * (aclListCode.isSelect()) { selectCount++; } if (aclListCode.isInsert()) {
									 * insertCount++; } if (aclListCode.isUpdate()) { updateCount++; } if
									 * (aclListCode.isDelete()) { deleteCount++; } if (aclListCode.isExecute()) {
									 * executeCount++; } } } } } } logger.info("selectCount = "+ selectCount);
									 * logger.info("insertCount = "+ insertCount); logger.info("updateCount = "+
									 * updateCount); logger.info("deleteCount = "+ deleteCount);
									 * logger.info("executeCount = "+ executeCount);
									 * 
									 * //revoke privileges for(int j = 0; j < dbACLCode.length(); j++) {
									 * logger.info("aclCode = "+ dbACLCode.charAt(j)); AccessControlListCode aclListCode
									 * = (AccessControlListCode)
									 * searchACLListCode.findByKey(String.valueOf(dbACLCode.charAt(j))); if
									 * (aclListCode.isSelect() && selectCount < 2 || aclListCode.isInsert() &&
									 * insertCount < 2 || aclListCode.isUpdate() && updateCount < 2 ||
									 * aclListCode.isDelete() && deleteCount < 2 || aclListCode.isExecute() &&
									 * executeCount < 2) { logger.info("revokePrivilegesFromRole = REVOKE "+
									 * aclListCode.getDescription() + " on "+ dbObjectName + " FROM "+
									 * existingRoleName);
									 * statACLDao.revokePrivilegeFromRole(aclListCode.getDescription(), dbObjectName,
									 * existingRoleName, false, resourceBundle); } } } } }
									 */
									logger.info("delete statAdminFunc = " + statAdminFunc);
									itr.remove();
									statAdminGroupFuncAssocDao.makeTransient(statAdminGroupFuncAssoc);
									isObjectDeleted = true;
								}
							}// delete current-group admin function
						} else if (statGroup.getFunctions() != null) {
							logger.info("statGroup.getFunctions().size() = " + statGroup.getFunctions().size());
							// delete the current group-function
							for (Iterator itr = statGroup.getFunctions().iterator(); itr.hasNext();) {
								StatGroupFuncAssoc statGroupFuncAssoc = (StatGroupFuncAssoc) itr.next();

								StatFunc statFunc = statGroupFuncAssoc.getStatFunc();
								logger.info("statFunc = " + statFunc);

								if (statFunc != null && statFunc.getFuncType() != null
										&& funcTypeStr.equalsIgnoreCase(statFunc.getFuncType().toString())) {
									// Han Jing on 10-10-2011 - clarified don't need such feature to control DB objects.
									/*
									 * String dbObjectFull = statFunc.getDbObject();
									 * 
									 * if (!StringUtils.isEmpty(dbObjectFull)) { StringTokenizer st = new
									 * StringTokenizer(dbObjectFull, ","); while(st.hasMoreTokens()) { String dbObject =
									 * st.nextToken(); logger.info("delete dbObject = "+ dbObject); if
									 * (!StringUtils.isEmpty(dbObject)) { StringTokenizer st1 = new
									 * StringTokenizer(dbObject, ":"); String dbObjectName = st1.nextToken();
									 * st1.nextToken(); String dbACLCode = st1.nextToken();
									 * 
									 * //Check for more than privileges has been assigned to the group int selectCount =
									 * 0; int insertCount = 0; int updateCount = 0; int deleteCount = 0; int
									 * executeCount = 0; for(Iterator itr1 = statGroup.getFunctions().iterator();
									 * itr1.hasNext(); ) { StatGroupFuncAssoc statGroupFuncAssoc1 = (StatGroupFuncAssoc)
									 * itr1.next(); StatFunc statFunc1 = statGroupFuncAssoc1.getStatFunc();
									 * 
									 * if (!StringUtils.isEmpty(statFunc1.getDbObject()) &&
									 * statFunc1.getDbObject().indexOf(dbObjectName) != -1) { String[] dbObjectArr =
									 * statFunc1.getDbObject().split(",");
									 * 
									 * for(int i = 0; i < dbObjectArr.length; i++) { if
									 * (!StringUtils.isEmpty(dbObjectArr[i])) { String[] privelgesArr =
									 * dbObjectArr[i].split(":"); String name = privelgesArr[0]; String type =
									 * privelgesArr[1]; String aclCode = privelgesArr[2];
									 * 
									 * if (!name.equalsIgnoreCase(dbObjectName)) { continue; }
									 * 
									 * for(int j = 0; j < aclCode.length(); j++) { AccessControlListCode aclListCode =
									 * (AccessControlListCode)
									 * searchACLListCode.findByKey(String.valueOf(aclCode.charAt(j))); if
									 * (aclListCode.isSelect()) { selectCount++; } if (aclListCode.isInsert()) {
									 * insertCount++; } if (aclListCode.isUpdate()) { updateCount++; } if
									 * (aclListCode.isDelete()) { deleteCount++; } if (aclListCode.isExecute()) {
									 * executeCount++; } } } } } } logger.info("selectCount = "+ selectCount);
									 * logger.info("insertCount = "+ insertCount); logger.info("updateCount = "+
									 * updateCount); logger.info("deleteCount = "+ deleteCount);
									 * logger.info("executeCount = "+ executeCount);
									 * 
									 * //revoke privileges for(int j = 0; j < dbACLCode.length(); j++) {
									 * AccessControlListCode aclListCode = (AccessControlListCode)
									 * searchACLListCode.findByKey(String.valueOf(dbACLCode.charAt(j))); if
									 * (aclListCode.isSelect() && selectCount < 2 || aclListCode.isInsert() &&
									 * insertCount < 2 || aclListCode.isUpdate() && updateCount < 2 ||
									 * aclListCode.isDelete() && deleteCount < 2 || aclListCode.isExecute() &&
									 * executeCount < 2) { logger.info("revokePrivilegesFromRole = REVOKE "+
									 * aclListCode.getDescription() + " on "+ dbObjectName + " FROM "+
									 * existingRoleName);
									 * statACLDao.revokePrivilegeFromRole(aclListCode.getDescription(), dbObjectName,
									 * existingRoleName, false, resourceBundle); } } } } }
									 */

									logger.info("delete statFunc = " + statFunc);
									itr.remove();
									statGroupFuncAssocDao.makeTransient(statGroupFuncAssoc);
									isObjectDeleted = true;
								}
							}// delete current-group function
						}

						// delete the existing role in oracle
						/*
						 * if (existingRoleName != null && !existingRoleName.equalsIgnoreCase(grouprolename)) {
						 * statACLDao.deleteRole(existingRoleName, resourceBundle); //create new role
						 * statACLDao.createRole(grouprolename, resourceBundle); }
						 * 
						 * for(int i = 0; functions != null && i < functions.length; i++) { if
						 * (!StringUtils.isEmpty(functions[i])) { StringTokenizer st = new StringTokenizer(functions[i],
						 * "|"); String funcId = st.nextToken();
						 * 
						 * String dbObjectFull = null; if
						 * (StaticConstant.ADMINISTRATION_FUNCTION_TYPE.equalsIgnoreCase(funcTypeStr)) { StatAdminFunc
						 * statAdminFunc = (StatAdminFunc) statAdminFuncDao.findByPK(new Long(funcId), false); if
						 * (statAdminFunc != null) { dbObjectFull = statAdminFunc.getDbObject(); } } else { StatFunc
						 * statFunc = (StatFunc) statFuncDao.findByPK(new Long(funcId), false); if (statFunc != null) {
						 * dbObjectFull = statFunc.getDbObject(); } }
						 * 
						 * if (!StringUtils.isEmpty(dbObjectFull)) { StringTokenizer st1 = new
						 * StringTokenizer(dbObjectFull, ","); while(st1.hasMoreTokens()) { String dbObject =
						 * st1.nextToken(); logger.info("dbObject = "+ dbObject);
						 * 
						 * if (!StringUtils.isEmpty(dbObject)) { StringTokenizer st2 = new StringTokenizer(dbObject,
						 * ":"); String dbObjectName = st2.nextToken(); st2.nextToken(); String dbACLCode =
						 * st2.nextToken();
						 * 
						 * //grant privileges StringBuffer aclGrants = new StringBuffer(); for(int j = 0; j <
						 * dbACLCode.length(); j++) { logger.info("find aclCode = "+ dbACLCode.charAt(j));
						 * AccessControlListCode aclListCode = (AccessControlListCode)
						 * searchACLListCode.findByKey(String.valueOf(dbACLCode.charAt(j))); if (aclListCode.isSelect()
						 * || aclListCode.isInsert() || aclListCode.isUpdate() || aclListCode.isDelete() ||
						 * aclListCode.isExecute()) { if (aclGrants.toString().trim().length() > 0) {
						 * aclGrants.append(","); } aclGrants.append(aclListCode.getDescription()); } }
						 * logger.info("grantPrivilegesToRole = "+ aclGrants.toString() + " on "+ dbObjectName + " to "+
						 * grouprolename); statACLDao.grantPrivilegesToRole(aclGrants.toString(), dbObjectName,
						 * grouprolename, false, resourceBundle); } } }//end if dbObjectFull } }
						 */

						statGroup.setGroupName(groupname);
						// statGroup.setGroupRoleName(grouprolename);

						Set adminFunctionList = new HashSet();
						Set functionList = new HashSet();
						logger.info("functions = " + functions);
						for (int i = 0; functions != null && i < functions.length; i++) {
							if (!StringUtils.isEmpty(functions[i])) {
								logger.info("function = " + functions[i]);
								StringTokenizer st = new StringTokenizer(functions[i], "|");
								String funcId = st.nextToken();

								if (StaticConstant.ADMINISTRATION_FUNCTION_TYPE.equalsIgnoreCase(funcTypeStr)) {
									StatAdminGroupFuncAssoc statAdminGroupFuncAssoc = new StatAdminGroupFuncAssoc(
											statGroup.getGroupId(), new Long(funcId));
									statAdminGroupFuncAssoc.setOrderNo(new Integer(i));
									adminFunctionList.add(statAdminGroupFuncAssoc);
								} else {
									StatGroupFuncAssoc statGroupFuncAssoc = new StatGroupFuncAssoc(statGroup
											.getGroupId(), new Long(funcId));
									statGroupFuncAssoc.setOrderNo(new Integer(i));
									functionList.add(statGroupFuncAssoc);
								}
							}
						}

						// to force the deleted one-to-many association objects
						if (isObjectDeleted) {
							logger.info("force flush");
							factory.flushSession();
						}

						statGroup.setFunctions(functionList);
						statGroup.setAdminFunctions(adminFunctionList);
						statGroupDao.makePersistent(statGroup);

						// audit trail
						Object[] arguments = { groupname };

						AuditTarget modifyUserAuditTarget = AuditTarget.MODIFY_GROUP_SUCCESSFULL;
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
				StatGroupVO statGroupVO = new StatGroupVO();
				statGroupVO.setGroupId(new Long(groupid));
				statGroupVO.setGroupName(groupname);
				// statGroupVO.setGroupRoleName(grouprolename);
				statGroupVO.setChecksum(checksum);

				ResultList resultList = null;
				if (!StringUtils.isEmpty(funcTypeStr) && StringUtils.isNumeric(funcTypeStr)) {
					Integer funcType = new Integer(funcTypeStr);

					if (StaticConstant.ADMINISTRATION_FUNCTION_TYPE.equalsIgnoreCase(funcTypeStr)) {
						resultList = statAdminFuncDao.listAll();
					} else {
						resultList = statFuncDao.findByFunctionType(funcType);
					}
				}
				statGroupVO.setResultList(resultList);
				statGroupVO.setFuncType(funcTypeStr);

				if (functions != null && functions.length > 0) {
					List functionsList = new ArrayList();
					for (int i = 0; i < functions.length; i++) {
						if (!StringUtils.isEmpty(functions[i])) {
							functionsList.add(functions[i]);
						}
					}
					statGroupVO.setFunctionsHTML(functionsList);
				}

				if (!StringUtils.isEmpty(counterStr)) {
					int counter = new Integer(counterStr).intValue();
					statGroupVO.setCounter(++counter);
				}

				request.setAttribute(StaticConstant.RESULT, statGroupVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				request.setAttribute(StaticConstant.CURRENT_PAGE, new Integer(page));
				request.setAttribute(StaticConstant.ORDER_BY, orderBy);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + MODIFYGROUP_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}
}
