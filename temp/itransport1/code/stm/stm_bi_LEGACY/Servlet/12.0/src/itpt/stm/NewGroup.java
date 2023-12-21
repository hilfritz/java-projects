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
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatAdminGroupFuncAssoc;
import itpt.stm.dao.entity.StatGroup;
import itpt.stm.dao.entity.StatGroupFuncAssoc;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatAdminFuncDao;
import itpt.stm.dao.hibernate.StatFuncDao;
import itpt.stm.dao.hibernate.StatGroupDao;
import itpt.stm.dao.vo.StatGroupVO;
import itpt.stm.exceptions.ObjectAlreadyExistException;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class NewGroup extends GenericServlet {
	private static Log logger = LogFactory.getLog(NewGroup.class);

	private String NEWGROUP_PAGE = "/NewGroup.jsp";
	private String VIEWGROUPS_PAGE = "/viewgroups";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.trace("Entering NewGroup doGet..");

		setCredential(request);

		String groupname = request.getParameter("groupname");
		// String grouprolename = request.getParameter("grouprolename");
		String funcTypeStr = request.getParameter("functype");
		String counterStr = request.getParameter("counter");

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatAdminFuncDao statAdminFuncDao = (StatAdminFuncDao) factory.getStatAdminFuncDao();
			StatFuncDao statFuncDao = (StatFuncDao) factory.getStatFuncDao();

			ResultList resultList = null;
			if (!StringUtils.isEmpty(funcTypeStr) && StringUtils.isNumeric(funcTypeStr)) {
				Integer funcType = new Integer(funcTypeStr);

				if (StaticConstant.ADMINISTRATION_FUNCTION_TYPE.equalsIgnoreCase(funcTypeStr)) {
					resultList = statAdminFuncDao.listAll();
				} else {
					resultList = statFuncDao.findByFunctionType(funcType);
				}
			}

			StatGroupVO statGroupVO = new StatGroupVO();
			statGroupVO.setGroupName(groupname);
			// statGroupVO.setGroupRoleName(grouprolename);
			statGroupVO.setFuncType(funcTypeStr);
			statGroupVO.setResultList(resultList);
			if (!StringUtils.isEmpty(counterStr)) {
				int counter = new Integer(counterStr).intValue();
				statGroupVO.setCounter(++counter);
			}

			request.setAttribute(StaticConstant.RESULT, statGroupVO);
			RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + NEWGROUP_PAGE);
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
		logger.info("Entering NewGroup doPost..");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);
		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String groupname = request.getParameter("groupname");
		// String grouprolename = request.getParameter("grouprolename");
		String funcTypeStr = request.getParameter("functype");
		String[] functions = request.getParameterValues("currentfunctions");
		String counterStr = request.getParameter("counter");

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		List errorMessages = new ArrayList();
		DaoFactory factory = DaoFactory.getInstance();

		StatActionLogDao statActionLogDao = null;
		StatAdminFuncDao statAdminFuncDao = null;
		StatFuncDao statFuncDao = null;
		try {
			statActionLogDao = factory.getStatActionLogDao();
			StatGroupDao statGroupDao = factory.getStatGroupDao();
			statAdminFuncDao = (StatAdminFuncDao) factory.getStatAdminFuncDao();
			statFuncDao = (StatFuncDao) factory.getStatFuncDao();
			// StatACLDao statACLDao = factory.getStatACLDao();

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
				// search if the groupname is already exists
				StatGroup existingGroup = statGroupDao.findByGroupName(groupname);
				if (existingGroup != null) {
					String errorMessage = StringUtil.formatWithArguments(resourceBundle
							.getString("groupalreadyexists.error"), new Object[] { groupname });
					throw new ObjectAlreadyExistException(errorMessage);
				} else {
					Long sequenceNo = statGroupDao.getNextSequence();

					StatGroup statGroup = new StatGroup();
					statGroup.setGroupId(sequenceNo);
					statGroup.setGroupName(groupname);
					// statGroup.setGroupRoleName(grouprolename);

					Set adminFunctionList = new HashSet();
					Set functionList = new HashSet();
					for (int i = 0; functions != null && i < functions.length; i++) {
						if (!StringUtils.isEmpty(functions[i])) {
							StringTokenizer st = new StringTokenizer(functions[i], "|");
							String funcId = st.nextToken();

							if (StaticConstant.ADMINISTRATION_FUNCTION_TYPE.equalsIgnoreCase(funcTypeStr)) {
								StatAdminGroupFuncAssoc statAdminGroupFuncAssoc = new StatAdminGroupFuncAssoc(
										sequenceNo, new Long(funcId));
								statAdminGroupFuncAssoc.setOrderNo(new Integer(i));
								adminFunctionList.add(statAdminGroupFuncAssoc);
							} else {
								StatGroupFuncAssoc statGroupFuncAssoc = new StatGroupFuncAssoc(sequenceNo, new Long(
										funcId));
								statGroupFuncAssoc.setOrderNo(new Integer(i));
								functionList.add(statGroupFuncAssoc);
							}
						}

						statGroup.setFunctions(functionList);
						statGroup.setAdminFunctions(adminFunctionList);
					}
					statGroupDao.createPersistent(statGroup);

					// grant privileges
					// Han Jing on 10-10-2011 - clarified don't need such feature to control DB objects.
					/*
					 * boolean isAdministrator = sessionUtil.checkIsAdministrator(false);
					 * statACLDao.createRole(grouprolename, resourceBundle);
					 * 
					 * AccessControlListCode searchACLListCode = new AccessControlListCode(); for(int i = 0; functions
					 * != null && i < functions.length; i++) { if (!StringUtils.isEmpty(functions[i])) {
					 * logger.info("function = "+ functions[i]); StringTokenizer st = new StringTokenizer(functions[i],
					 * "|"); String funcId = st.nextToken();
					 * 
					 * String dbObjectFull = null; if
					 * (StaticConstant.ADMINISTRATION_FUNCTION_TYPE.equalsIgnoreCase(funcTypeStr)) { StatAdminFunc
					 * statAdminFunc = (StatAdminFunc) statAdminFuncDao.findByPK(new Long(funcId), false); if
					 * (statAdminFunc != null) { dbObjectFull = statAdminFunc.getDbObject(); } } else { StatFunc
					 * statFunc = (StatFunc) statFuncDao.findByPK(new Long(funcId), false); if (statFunc != null) {
					 * dbObjectFull = statFunc.getDbObject(); } }
					 * 
					 * logger.info("dbObjectFull = "+ dbObjectFull); if (!StringUtils.isEmpty(dbObjectFull)) {
					 * StringTokenizer st1 = new StringTokenizer(dbObjectFull, ","); while(st1.hasMoreTokens()) { String
					 * dbObject = st1.nextToken(); if (!StringUtils.isEmpty(dbObject)) { StringTokenizer st2 = new
					 * StringTokenizer(dbObject, ":"); String dbObjectName = st2.nextToken(); st2.nextToken(); String
					 * dbACLCode = st2.nextToken();
					 * 
					 * //grant privileges StringBuffer aclGrants = new StringBuffer(); for(int j = 0; j <
					 * dbACLCode.length(); j++) { logger.info("dbACLCode = "+ dbACLCode.charAt(j));
					 * AccessControlListCode aclListCode = (AccessControlListCode)
					 * searchACLListCode.findByKey(String.valueOf(dbACLCode.charAt(j))); if (aclListCode.isSelect() ||
					 * aclListCode.isInsert() || aclListCode.isUpdate() || aclListCode.isDelete() ||
					 * aclListCode.isExecute()) { if (aclGrants.toString().trim().length() > 0) { aclGrants.append(",");
					 * } aclGrants.append(aclListCode.getDescription()); } } logger.info("grantPrivilegesToRole = "+
					 * aclGrants.toString() + " on "+ dbObjectName + " to "+ grouprolename);
					 * statACLDao.grantPrivilegesToRole(aclGrants.toString(), dbObjectName, grouprolename, false,
					 * resourceBundle); } } } } }
					 */

					// audit trail
					Object[] arguments = { groupname };

					AuditTarget newGroupAuditTarget = AuditTarget.CREATE_GROUP_SUCCESSFULL;
					newGroupAuditTarget.setArguments(arguments);

					if (sessionUtil != null && sessionUtil.getUser() != null) {
						statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
								newGroupAuditTarget);
					}
					factory.flushSession();

					// success
					StringBuffer message = new StringBuffer();
					message.append(StringUtil.formatWithArguments(resourceBundle
							.getString(newGroupAuditTarget.getKey()), arguments));
					message.append(StringUtil.formatWithArguments(resourceBundle.getString("return.message"),
							new Object[] { "" + request.getContextPath() + subPath + VIEWGROUPS_PAGE + "" }));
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
				StatGroupVO statGroupVO = new StatGroupVO();
				statGroupVO.setGroupName(groupname);
				// statGroupVO.setGroupRoleName(grouprolename);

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
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + NEWGROUP_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}
}
