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
import itpt.stm.constants.StaticConstant;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatAdminFunc;
import itpt.stm.dao.entity.StatAdminGroupFuncAssoc;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatAdminFuncDao;
import itpt.stm.dao.hibernate.StatAdminGroupFuncAssocDao;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class DeleteAdminFunction extends GenericServlet {
	private static Log logger = LogFactory.getLog(DeleteAdminFunction.class);

	private String VIEWADMINFUNCTIONS_PAGE = "/viewadminfunctions";
	private String INVALIDREQUESTERROR_PAGE = "/displaymessage?err=IR";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {
		logger.info("doPost: Entering DeleteAdminFunction");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);

		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String funcid = request.getParameter("id");
		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		StringBuffer VIEWPAGE_CUSTOM = new StringBuffer(subPath + VIEWADMINFUNCTIONS_PAGE);
		VIEWPAGE_CUSTOM.append("?pg=" + page);
		VIEWPAGE_CUSTOM.append("&ordBy=" + orderBy);

		StatAdminFuncDao statAdminFuncDao = null;
		StatActionLogDao statActionLogDao = null;

		DaoFactory factory = DaoFactory.getInstance();

		try {
			statAdminFuncDao = factory.getStatAdminFuncDao();
			statActionLogDao = factory.getStatActionLogDao();
			StatAdminGroupFuncAssocDao statAdminGroupFuncAssocDao = factory.getStatAdminGroupFuncAssocDao();

			if (!StringUtils.isEmpty(funcid) && StringUtils.isNumeric(funcid)) {
				StatAdminFunc StatAdminFunc = (StatAdminFunc) statAdminFuncDao.findByPK(new Long(funcid), false);
				String funcname = (StatAdminFunc != null) ? StatAdminFunc.getFuncName() : "";

				logger.info("funcid = " + funcid);

				// delete the association
				java.util.List statAdminGroupFuncList = statAdminGroupFuncAssocDao
						.findAll(new StatAdminGroupFuncAssoc());
				if (statAdminGroupFuncList != null) {
					for (Iterator itr = statAdminGroupFuncList.iterator(); itr.hasNext();) {
						StatAdminGroupFuncAssoc statAdminGroupFuncAssoc = (StatAdminGroupFuncAssoc) itr.next();
						if (statAdminGroupFuncAssoc.getStatAdminGroupFuncAssocPK().getFuncId().compareTo(
								new Long(funcid)) == 0) {
							logger.info("removing funcid[" + funcid + "] from StatAdminGroupFuncAssoc group["
									+ statAdminGroupFuncAssoc.getStatAdminGroupFuncAssocPK().getGroupId() + "]");
							itr.remove();
							statAdminGroupFuncAssocDao.makeTransient(statAdminGroupFuncAssoc);
						}
					}
				}

				statAdminFuncDao.deleteFunction(new Long(funcid));

				// audit trail
				Object[] arguments = { funcname };

				AuditTarget deleteAuditTarget = AuditTarget.DELETE_ADMIN_FUNCTION_SUCCESSFULL;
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
			} else {
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + INVALIDREQUESTERROR_PAGE);
				dispatcher.forward(request, response);
			}
		} catch (HibernateException le) {

			logger.trace("ERR_DELADFUNC_GET: " + ExceptionUtil.getStackTrace(le));

			// record an audit trail
			try {
				logger.info("funcid = " + funcid);
				StatAdminFunc StatAdminFunc = (StatAdminFunc) statAdminFuncDao.findByPK(new Long(funcid), false);
				if (StatAdminFunc != null) {
					String funcname = (StatAdminFunc != null) ? StatAdminFunc.getFuncName() : "";

					// audit trail
					Object[] arguments = { funcname };

					AuditTarget deleteAuditTarget = AuditTarget.DELETE_ADMIN_FUNCTION_FAILED;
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
		}
	}
}
