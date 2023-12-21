package itpt.stm;

import java.io.IOException;
import java.util.Iterator;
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
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.constants.StaticConstant;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatAdminGroupFuncAssoc;
import itpt.stm.dao.entity.StatGroup;
import itpt.stm.dao.entity.StatGroupFuncAssoc;
import itpt.stm.dao.entity.StatGroupUserAssoc;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatAdminGroupFuncAssocDao;
import itpt.stm.dao.hibernate.StatGroupDao;
import itpt.stm.dao.hibernate.StatGroupFuncAssocDao;
import itpt.stm.dao.hibernate.StatGroupUserAssocDao;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class DeleteGroup extends GenericServlet {
	private static Log logger = LogFactory.getLog(DeleteGroup.class);

	private String VIEWGROUPS_PAGE = "/viewgroups";
	private String INVALIDREQUESTERROR_PAGE = "/displaymessage?err=IR";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {
		logger.info("Entering DeleteGroup doPost..");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);
		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String groupid = request.getParameter("id");
		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		StringBuffer VIEWPAGE_CUSTOM = new StringBuffer(subPath + VIEWGROUPS_PAGE);
		VIEWPAGE_CUSTOM.append("?pg=" + page);
		VIEWPAGE_CUSTOM.append("&ordBy=" + orderBy);

		StatGroupDao statGroupDao = null;
		StatActionLogDao statActionLogDao = null;

		DaoFactory factory = DaoFactory.getInstance();
		try {
			statGroupDao = factory.getStatGroupDao();
			statActionLogDao = factory.getStatActionLogDao();
			// StatACLDao statACLDao = factory.getStatACLDao();
			StatGroupFuncAssocDao statGroupFuncAssocDao = factory.getStatGroupFuncAssocDao();
			StatAdminGroupFuncAssocDao statAdminGroupFuncAssocDao = factory.getStatAdminGroupFuncAssocDao();
			StatGroupUserAssocDao statGroupUserAssocDao = factory.getStatGroupUserAssocDao();

			if (!StringUtils.isEmpty(groupid) && StringUtils.isNumeric(groupid)) {
				StatGroup statGroup = (StatGroup) statGroupDao.findByPK(new Long(groupid), false);
				String groupname = (statGroup != null) ? statGroup.getGroupName() : "";
				// String grouprolename = (statGroup != null) ? statGroup.getGroupRoleName() : "";

				// delete the group-admin-function
				if (statGroup.getAdminFunctions() != null) {
					for (Iterator itr = statGroup.getAdminFunctions().iterator(); itr.hasNext();) {
						StatAdminGroupFuncAssoc statAdminGroupFuncAssoc = (StatAdminGroupFuncAssoc) itr.next();
						itr.remove();
						statAdminGroupFuncAssocDao.makeTransient(statAdminGroupFuncAssoc);
					}
				}

				// delete the group-function
				if (statGroup.getFunctions() != null) {
					for (Iterator itr = statGroup.getFunctions().iterator(); itr.hasNext();) {
						StatGroupFuncAssoc statGroupFuncAssoc = (StatGroupFuncAssoc) itr.next();
						itr.remove();
						statGroupFuncAssocDao.makeTransient(statGroupFuncAssoc);
					}
				}

				// delete the group-user
				ResultList resultList = statGroupUserAssocDao.findByGroupId(new Long(groupid));
				if (resultList != null && resultList.getResults() != null) {
					for (Iterator itr = resultList.getResults().iterator(); itr.hasNext();) {
						StatGroupUserAssoc statGroupUserAssoc = (StatGroupUserAssoc) itr.next();
						itr.remove();
						statGroupUserAssocDao.makeTransient(statGroupUserAssoc);
					}
				}

				statGroupDao.deleteGroup(new Long(groupid));

				// delete role in oracle
				// Han Jing on 10-10-2011 - clarified don't need such feature.
				/*
				 * if (!StringUtils.isEmpty(grouprolename)) { statACLDao.deleteRole(statGroup.getGroupRoleName(),
				 * resourceBundle); }
				 */

				// audit trail
				Object[] arguments = { groupname };

				AuditTarget deleteAuditTarget = AuditTarget.DELETE_GROUP_SUCCESSFULL;
				deleteAuditTarget.setArguments(arguments);

				if (sessionUtil != null && sessionUtil.getUser() != null) {
					statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
							deleteAuditTarget);
				}
				factory.flushSession();

				// success
				StringBuffer message = new StringBuffer();
				message.append(StringUtil.formatWithArguments(resourceBundle.getString(deleteAuditTarget.getKey()),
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
				logger.info("groupid = " + groupid);
				StatGroup statGroup = (StatGroup) statGroupDao.findByPK(new Long(groupid), false);
				if (statGroup != null) {
					String groupname = (statGroup != null) ? statGroup.getGroupName() : "";

					// audit trail
					Object[] arguments = { groupname };

					AuditTarget deleteAuditTarget = AuditTarget.DELETE_GROUP_FAILED;
					deleteAuditTarget.setArguments(arguments);

					if (sessionUtil != null && sessionUtil.getUser() != null) {
						statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
								deleteAuditTarget);
					}
					factory.flushSession();

					StringBuffer message = new StringBuffer();
					message.append(StringUtil.formatWithArguments(resourceBundle.getString(deleteAuditTarget.getKey()),
							arguments));
					message.append(StringUtil.formatWithArguments(resourceBundle.getString("return.message"),
							new Object[] { request.getContextPath() + VIEWPAGE_CUSTOM }));
					request.setAttribute(StaticConstant.CUSTOM_MESSAGE, message.toString());
					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + CUSTOMMESSAGE_PAGE);
					dispatcher.forward(request, response);
				} else {
					ExceptionUtil.handleException(le, request, response, resourceBundle, subPath + CUSTOMMESSAGE_PAGE);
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
