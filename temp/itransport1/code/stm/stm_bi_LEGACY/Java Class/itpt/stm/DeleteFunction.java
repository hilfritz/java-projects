package itpt.stm;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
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
import itpt.stm.dao.entity.StatFunc;
import itpt.stm.dao.entity.StatGroupFuncAssoc;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatFuncDao;
import itpt.stm.dao.hibernate.StatGroupFuncAssocDao;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class DeleteFunction extends GenericServlet {
	private static Log logger = LogFactory.getLog(DeleteFunction.class);

	private String VIEWFUNCTIONS_PAGE = "/viewfunctions";
	private String INVALIDREQUESTERROR_PAGE = "/displaymessage?err=IR";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {
		logger.info("Entering DeleteFunction doPost..");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);
		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String funcid = request.getParameter("id");
		String functype = request.getParameter("functype");
		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		StringBuffer VIEWPAGE_CUSTOM = new StringBuffer(subPath + VIEWFUNCTIONS_PAGE);
		VIEWPAGE_CUSTOM.append("?functype=" + functype);
		VIEWPAGE_CUSTOM.append("&pg=" + page);
		VIEWPAGE_CUSTOM.append("&ordBy=" + orderBy);

		StatFuncDao statFuncDao = null;
		StatActionLogDao statActionLogDao = null;

		DaoFactory factory = DaoFactory.getInstance();

		try {
			statFuncDao = factory.getStatFuncDao();
			statActionLogDao = factory.getStatActionLogDao();
			StatGroupFuncAssocDao statGroupFuncAssocDao = factory.getStatGroupFuncAssocDao();

			if (!StringUtils.isEmpty(funcid) && StringUtils.isNumeric(funcid)) {
				StatFunc statFunc = (StatFunc) statFuncDao.findByPK(new Long(funcid), false);
				String funcname = (statFunc != null) ? statFunc.getFuncName() : "";

				logger.info("funcid = " + funcid);

				// delete the association
				List statGroupFuncList = statGroupFuncAssocDao.findAll(new StatGroupFuncAssoc());
				if (statGroupFuncList != null) {
					for (Iterator itr = statGroupFuncList.iterator(); itr.hasNext();) {
						StatGroupFuncAssoc statGroupFuncAssoc = (StatGroupFuncAssoc) itr.next();
						if (statGroupFuncAssoc.getStatGroupFuncAssocPK().getFuncId().compareTo(new Long(funcid)) == 0) {
							logger.info("removing funcid[" + funcid + "] from StatGroupFuncAssoc group["
									+ statGroupFuncAssoc.getStatGroupFuncAssocPK().getGroupId() + "]");
							itr.remove();
							statGroupFuncAssocDao.makeTransient(statGroupFuncAssoc);
						}
					}
				}

				statFuncDao.deleteFunction(new Long(funcid));

				// audit trail
				Object[] arguments = { funcname };

				AuditTarget deleteAuditTarget = AuditTarget.DELETE_FUNCTION_SUCCESSFULL;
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
			le.printStackTrace();
			logger.error("Encountered HibernateException = " + ExceptionUtil.getStackTrace(le));

			// record an audit trail
			try {
				logger.info("funcid = " + funcid);
				StatFunc statFunc = (StatFunc) statFuncDao.findByPK(new Long(funcid), false);
				if (statFunc != null) {
					String funcname = (statFunc != null) ? statFunc.getFuncName() : "";

					// audit trail
					Object[] arguments = { funcname };

					AuditTarget deleteAuditTarget = AuditTarget.DELETE_FUNCTION_FAILED;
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
