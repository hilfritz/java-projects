package itpt.stm.utils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itpt.stm.SMconstant;
import itpt.stm.commons.Configurator;
import itpt.stm.commons.STMSession;
import itpt.stm.constants.StaticConstant;
import itpt.stm.constants.basecode.AccessLevelCode;
import itpt.stm.constants.basecode.FunctionTypeCode;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatAdminFunc;
import itpt.stm.dao.entity.StatAdminGroupFuncAssoc;
import itpt.stm.dao.entity.StatFunc;
import itpt.stm.dao.entity.StatGroup;
import itpt.stm.dao.entity.StatGroupFuncAssoc;
import itpt.stm.dao.entity.StatGroupUserAssoc;
import itpt.stm.dao.entity.StatUser;
import itpt.stm.dao.hibernate.LoginDao;
import itpt.stm.dao.hibernate.StatUserDao;
import itpt.stm.dao.vo.StatUserVO;

public class SessionUtil {
	private static Log logger = LogFactory.getLog(SessionUtil.class);

	private HttpServletRequest request;
	private HttpServletResponse response;
	private StatUserVO statUserVO;

	public static SessionUtil getInstance() {
		return SessionUtilSingletonHolder.getInstance();
	}

	/**
	 * Using holder pattern to implement lazy initialization and thread safe
	 */
	private static class SessionUtilSingletonHolder {
		private static final SessionUtil instance = new SessionUtil();

		static SessionUtil getInstance() {
			return SessionUtilSingletonHolder.instance;
		}
	}

	public SessionUtil() {
		setStatUserVO(null);
		setHttpResponse(null);
		setHttpRequest(null);
	}

	/**
	 * Checks if user session is valid
	 */
	public boolean checkValidSession() {

		logger.debug("Entering checkValidSession with Session Time Out " + SMconstant.WEBSESSION_TOUT);

		boolean result = false;

		String WebSessionTout = SMconstant.WEBSESSION_TOUT;

		String subPath = Configurator.getString("jsp.GetPath", "");

		DaoFactory factory = DaoFactory.getInstance();
		
		LoginDao loginDao = factory.getLoginDao();
		
		try {
			HttpSession session = getHttpRequest().getSession(false);

			logger.debug("Session ID: " + session.getId());

			if (session != null) {

				STMSession stmSession = (STMSession) session.getAttribute(StaticConstant.STMSession);

				if (stmSession == null) {

					getHttpResponse().sendRedirect(
							getHttpRequest().getContextPath() + subPath + "/displaymessage?err=SE");

				} else {

					setStatUserVO(stmSession.getUser());
					result = true;

					// check access time
					int sessionDuration = Integer.parseInt(!StringUtils.isEmpty(WebSessionTout) ? WebSessionTout
							: StaticConstant.DEFAULT_WEBSESSION_TIMEOUT) / 60;
					int minutes = 0;
					boolean sessionExpired = false;
					if (getStatUserVO() != null) {
						if (getStatUserVO().getActiveTime() != null) {
							minutes = (int) (((System.currentTimeMillis() - getStatUserVO().getActiveTime().getTime()) / 1000) / 3600);
						}

						if (minutes > sessionDuration) {
							
							loginDao.updateUserSession(getStatUserVO().getUsername(), "");
							
							getHttpResponse().sendRedirect(
									getHttpRequest().getContextPath() + subPath + "/displaymessage?err=SE");
							result = false;
							sessionExpired = true;
						}

						if (!sessionExpired) {
							setActiveTime();
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception = " + ExceptionUtil.getStackTrace(e));
		}

		return result;
	}

	public StatUserVO getUser() {
		return getStatUserVO();
	}

	/**
	 * Checks if the user is special user "STATADMIN"
	 */
	public boolean checkIsSpecialUser() {

		logger.trace("Entering checkIsSpecialUser.");

		StatUserVO user = getStatUserVO();

		logger.trace("Username: " + user.getUsername() + ", User ID: " + user.getUserId() + " Session: "
				+ user.getStatus());

		if (user != null && user.getUsername() != null) {
			if (user.getUsername().equalsIgnoreCase(
					Configurator.getString("jsp.admin.user", StaticConstant.DEFAULT_ADMIN_USER))) {
				logger.trace("Username: " + user.getUsername() + " is special user");
				return true;
			}
		}

		logger.trace("Username: " + user.getUsername() + " is not special user");
		return false;
	}

	/**
	 * Checks if the user has an administrator access
	 */
	public boolean checkIsAdministrator() {
		return checkIsAdministrator(false);
	}

	/**
	 * Checks if the user has an administrator access
	 * 
	 * @showError - display on error page
	 */
	public boolean checkIsAdministrator(boolean showError) {
		logger.debug("Entering checkIsAdministrator.");

		String subPath = Configurator.getString("jsp.GetPath", "");
		boolean result = false;
		try {
			StatUserVO user = getStatUserVO();
			if (user != null) {
				String accLevel = (user.getAccessLevel() != null) ? user.getAccessLevel().toString() : "";
				if (!AccessLevelCode.ADMINISTRATOR.getKey().equals(accLevel)) {
					if (showError) {
						getHttpResponse().sendRedirect(
								getHttpRequest().getContextPath() + subPath + "/displaymessage?err=AR");
					}
				} else {
					result = true;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception = " + ExceptionUtil.getStackTrace(e));
		}

		logger.debug("Leaving checkIsAdministrator = " + result);

		return result;
	}

	/**
	 * Checks if the user has discoverer access
	 * 
	 * @showError - display on error page
	 */
	public boolean checkIsDiscovererUser() {
		logger.debug("Entering checkIsDiscovererUser..");
		boolean result = false;

		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatUserVO user = getStatUserVO();
			StatUserDao statUserDao = factory.getStatUserDao();

			StatUser statUser = statUserDao.findByPK(user.getUserId(), false);
			if (statUser != null && "Y".equalsIgnoreCase(statUser.getStatusDiscoverer())) {
				result = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception = " + ExceptionUtil.getStackTrace(e));
		}

		logger.debug("Leaving checkIsDiscovererUser = " + result);

		return result;
	}

	/**
	 * Checks based on access level
	 * 
	 * @showError - display on error page
	 */
	public boolean checkAccessLevel(List accessLevelList, boolean showError) {
		logger.debug("Entering checkAccessLevel.");

		boolean result = false;
		try {
			StatUserVO user = getStatUserVO();
			if (user != null) {
				String accLevel = (user.getAccessLevel() != null) ? user.getAccessLevel().toString() : "";
				for (Iterator itr = accessLevelList.iterator(); itr.hasNext();) {
					String accessLevel = (String) itr.next();
					if (accLevel.equalsIgnoreCase(accessLevel)) {
						result = true;
						break;
					}
				}

				if (!result && showError) {
					getHttpResponse().sendRedirect(getHttpRequest().getContextPath() + "/displaymessage?err=AR");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception = " + ExceptionUtil.getStackTrace(e));
		}

		logger.debug("Leaving checkAccessLevel = " + result);

		return result;
	}

	/**
	 * Checks if the user has group permission access
	 */
	public boolean hasGroupAccess(String groupName) {
		logger.debug("Entering hasGroupAccess[" + groupName + "].");

		boolean result = false;
		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatUserVO user = getStatUserVO();
			StatUserDao statUserDao = factory.getStatUserDao();

			StatUser statUser = statUserDao.findByPK(user.getUserId(), false);
			if (statUser != null && statUser.getGroups() != null) {
				for (Iterator itr = statUser.getGroups().iterator(); itr.hasNext();) {
					StatGroupUserAssoc statGroupUserAssoc = (StatGroupUserAssoc) itr.next();
					StatGroup statGroup = statGroupUserAssoc.getStatGroup();
					if (statGroup != null && statGroup.getGroupName() != null) {
						if (statGroup.getGroupName().equalsIgnoreCase(groupName)) {
							result = true;
						}
					}

					if (result) {
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception = " + ExceptionUtil.getStackTrace(e));
		}

		logger.debug("Leaving hasGroupAccess = " + result);

		return result;
	}

	/**
	 * Checks if the user has function permission access
	 */
	public boolean hasFunctionAccess(String functionType, String functionName, String functionSubType, boolean showError) {
		logger.debug("Entering hasFunctionAccess funcType[" + functionType + "], funcName[" + functionName + "].");

		boolean result = false;
		String subPath = Configurator.getString("jsp.GetPath", "");
		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatUserVO user = getStatUserVO();
			StatUserDao statUserDao = factory.getStatUserDao();

			StatUser statUser = statUserDao.findByPK(user.getUserId(), false);
			if (statUser != null) {
				String accLevel = (user.getAccessLevel() != null) ? user.getAccessLevel().toString() : "";
				String adminUser = Configurator.getString("jsp.admin.user", StaticConstant.DEFAULT_ADMIN_USER);
				if (!statUser.getUsername().equalsIgnoreCase(adminUser) && statUser.getGroups() != null) {
					for (Iterator itr = statUser.getGroups().iterator(); itr.hasNext();) {
						StatGroupUserAssoc statGroupUserAssoc = (StatGroupUserAssoc) itr.next();
						StatGroup statGroup = statGroupUserAssoc.getStatGroup();
						if (statGroup != null && statGroup.getAdminFunctions() != null) {
							for (Iterator itr1 = statGroup.getAdminFunctions().iterator(); itr1.hasNext();) {
								StatAdminGroupFuncAssoc statAdminGroupFuncAssoc = (StatAdminGroupFuncAssoc) itr1.next();
								StatAdminFunc statAdminFunc = statAdminGroupFuncAssoc.getStatAdminFunc();
								if (statAdminFunc != null) {
									if (!StringUtils.isEmpty(statAdminFunc.getFuncName())
											&& statAdminFunc.getFuncName().equalsIgnoreCase(functionName)) {
										result = true;
										break;
									}
								}
							}
						}

						if (statGroup != null && statGroup.getFunctions() != null) {
							for (Iterator itr1 = statGroup.getFunctions().iterator(); itr1.hasNext();) {
								StatGroupFuncAssoc statGroupFuncAssoc = (StatGroupFuncAssoc) itr1.next();
								StatFunc statFunc = statGroupFuncAssoc.getStatFunc();
								if (statFunc != null) {
									String funcType = (statFunc.getFuncType() != null) ? statFunc.getFuncType()
											.toString() : "";
									String funcSubType = (statFunc.getFuncSubType() != null) ? statFunc
											.getFuncSubType().toString() : "";
									boolean isReportFuncType = (FunctionTypeCode.REPORT.getKey()
											.equalsIgnoreCase(statFunc.getFuncType().toString())) ? true : false;
									if (!isReportFuncType && funcType.equalsIgnoreCase(functionType)
											|| !StringUtils.isEmpty(statFunc.getFuncName())
											&& statFunc.getFuncName().equalsIgnoreCase(functionName)
											|| isReportFuncType && funcType.equalsIgnoreCase(functionType)
											&& !StringUtils.isEmpty(functionSubType)
											&& funcSubType.equalsIgnoreCase(functionSubType)) {
										result = true;
										break;
									}
								}
							}
						}

						if (result) {
							break;
						}
					}
				} else {
					result = true;
				}
			}

			if (!result && showError) {
				getHttpResponse().sendRedirect(getHttpRequest().getContextPath() + subPath + "/displaymessage?err=AR");
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception = " + ExceptionUtil.getStackTrace(e));
		}

		logger.debug("Leaving hasFunctionAccess = " + result);
		return result;
	}

	public void accessRightError() {
		String subPath = Configurator.getString("jsp.GetPath", "");
		try {
			getHttpResponse().sendRedirect(getHttpRequest().getContextPath() + subPath + "/displaymessage?err=AR");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Retrieves functions based on function type
	 */
	public List getFunctionType(String functionType) {

		logger.trace("Processing getFunctionType, Function Type:" + functionType);

		List result = new ArrayList();

		DaoFactory factory = DaoFactory.getInstance();

		try {

			StatUserVO user = getStatUserVO();

			StatUserDao statUserDao = factory.getStatUserDao();

			StatUser statUser = statUserDao.findByPK(user.getUserId(), false);

			if (statUser != null && statUser.getGroups() != null) {

				for (Iterator itr = statUser.getGroups().iterator(); itr.hasNext();) {

					StatGroupUserAssoc statGroupUserAssoc = (StatGroupUserAssoc) itr.next();

					StatGroup statGroup = statGroupUserAssoc.getStatGroup();

					if (statGroup != null && statGroup.getFunctions() != null) {

						List sortedList = new ArrayList(statGroup.getFunctions());

						Collections.sort(sortedList, StatGroupFuncAssoc.SORT_BY_ORDERNO);

						for (Iterator itr1 = sortedList.iterator(); itr1.hasNext();) {

							StatGroupFuncAssoc statGroupFuncAssoc = (StatGroupFuncAssoc) itr1.next();

							StatFunc statFunc = statGroupFuncAssoc.getStatFunc();

							if (statFunc != null) {

								String funcType = (statFunc.getFuncType() != null) ? statFunc.getFuncType().toString()
										: "";
								if (funcType.equalsIgnoreCase(functionType)) {
									result.add(statFunc);
								}
							}
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception on getFunctionType = " + ExceptionUtil.getStackTrace(e));
		}

		logger.trace("Leaving getFunctionType");
		return result;
	}

	/**
	 * Retrieves admin functions
	 */
	public List getAdminFunction() {
		logger.debug("Entering getAdminFunction.");

		List result = new ArrayList();
		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatUserVO user = getStatUserVO();
			StatUserDao statUserDao = factory.getStatUserDao();

			StatUser statUser = statUserDao.findByPK(user.getUserId(), false);
			if (statUser != null && statUser.getGroups() != null) {
				for (Iterator itr = statUser.getGroups().iterator(); itr.hasNext();) {
					StatGroupUserAssoc statGroupUserAssoc = (StatGroupUserAssoc) itr.next();
					StatGroup statGroup = statGroupUserAssoc.getStatGroup();
					if (statGroup != null && statGroup.getAdminFunctions() != null) {
						List sortedList = new ArrayList(statGroup.getAdminFunctions());
						Collections.sort(sortedList, StatAdminGroupFuncAssoc.SORT_BY_ORDERNO);

						for (Iterator itr1 = sortedList.iterator(); itr1.hasNext();) {
							StatAdminGroupFuncAssoc statAdminGroupFuncAssoc = (StatAdminGroupFuncAssoc) itr1.next();
							StatAdminFunc statAdminFunc = statAdminGroupFuncAssoc.getStatAdminFunc();
							if (statAdminFunc != null) {
								result.add(statAdminFunc);
							}
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception on getAdminFunction = " + ExceptionUtil.getStackTrace(e));
		}

		logger.debug("Leaving getAdminFunction = " + result);
		return result;
	}

	/**
	 * Retrieves all the groups
	 */
	public List getGroups() {
		logger.debug("Entering getGroups.");

		List result = new ArrayList();
		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatUserVO user = getStatUserVO();
			StatUserDao statUserDao = factory.getStatUserDao();

			StatUser statUser = statUserDao.findByPK(user.getUserId(), false);
			if (statUser != null) {
				result = new ArrayList(statUser.getGroups());
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception on getGroups = " + ExceptionUtil.getStackTrace(e));
		}

		logger.debug("Leaving getGroups.");
		return result;
	}

	public void setActiveTime() {

		DaoFactory factory = DaoFactory.getInstance();
		try {
			factory.closeSession();
			StatUserVO user = getStatUserVO();
			StatUserDao statUserDao = factory.getStatUserDao();
			statUserDao.setActiveTime(user.getUsername());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered exception on setActiveTime = " + ExceptionUtil.getStackTrace(e));
		} finally {
			factory.closeSession();
		}

	}

	public long getUsedTimeForSession() {
		try {
			HttpSession session = getHttpRequest().getSession(false);
			if (session != null) {
				long diffMilliSeconds = session.getLastAccessedTime() - session.getCreationTime();
				return diffMilliSeconds;
			}
		} catch (IllegalStateException ise) {
			// ignore: invalidated session
		}
		return -1;
	}

	public long getTTLForSession() {
		try {
			HttpSession session = getHttpRequest().getSession(false);
			if (session != null) {
				long diffMilliSeconds = (1000 * session.getMaxInactiveInterval())
						- (System.currentTimeMillis() - session.getLastAccessedTime());
				return diffMilliSeconds;
			}
		} catch (IllegalStateException ise) {
			// ignore: invalidated session
		}
		return -1;
	}

	public long getInactiveTimeForSession() {
		try {
			HttpSession session = getHttpRequest().getSession(false);
			if (session != null) {
				long diffMilliSeconds = System.currentTimeMillis() - session.getLastAccessedTime();
				return diffMilliSeconds;
			}
		} catch (IllegalStateException ise) {
			// ignore: invalidated session
		}
		return -1;
	}

	private HttpServletRequest getHttpRequest() {
		return this.request;
	}

	public void setHttpRequest(HttpServletRequest request) {
		this.request = request;
	}

	private HttpServletResponse getHttpResponse() {
		return this.response;
	}

	public void setHttpResponse(HttpServletResponse response) {
		this.response = response;
	}

	private StatUserVO getStatUserVO() {
		return statUserVO;
	}

	private void setStatUserVO(StatUserVO statUserVO) {
		this.statUserVO = statUserVO;
	}
}
