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
import itpt.stm.dao.entity.StatReportType;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatReportTypeDao;
import itpt.stm.dao.vo.StatReportTypeVO;
import itpt.stm.exceptions.ObjectAlreadyExistException;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class NewReportType extends GenericServlet {
	private static Log logger = LogFactory.getLog(NewReportType.class);

	private String NEWREPORTTYPE_PAGE = "/NewReportType.jsp";
	private String VIEWREPORTTYPES_PAGE = "/viewreporttypes";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("Entering NewReportType doGet..");

		setCredential(request);
		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		String counterStr = request.getParameter("counter");

		try {
			StatReportTypeVO statReportTypeVO = new StatReportTypeVO();

			if (!StringUtils.isEmpty(counterStr)) {
				int counter = new Integer(counterStr).intValue();
				statReportTypeVO.setCounter(++counter);
			}

			request.setAttribute(StaticConstant.RESULT, statReportTypeVO);
			RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + NEWREPORTTYPE_PAGE);
			dispatcher.forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered Exception = " + ExceptionUtil.getStackTrace(e));

			ExceptionUtil.handleException(e, request, response, resourceBundle, subPath + CUSTOMMESSAGE_PAGE);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
			IOException {
		logger.info("Entering NewReportType doPost..");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);
		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String id = request.getParameter("reporttypeid");
		String description = request.getParameter("reporttypedesc");
		String counterStr = request.getParameter("counter");

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		List errorMessages = new ArrayList();
		DaoFactory factory = DaoFactory.getInstance();

		StatActionLogDao statActionLogDao = null;
		try {
			StatReportTypeDao statReportTypeDao = factory.getStatReportTypeDao();
			statActionLogDao = factory.getStatActionLogDao();

			if (StringUtils.isEmpty(id)) {
				errorMessages.add(resourceBundle.getString("reporttypeid.required"));
			}
			if (!StringUtils.isNumeric(id)) {
				errorMessages.add(resourceBundle.getString("reporttypeidmustbenumeric.required"));
			}
			if (StringUtils.isEmpty(description)) {
				errorMessages.add(resourceBundle.getString("reporttypedesc.required"));
			}

			// No error
			if (errorMessages.size() <= 0) {
				StatReportType existingStatReportType = (StatReportType) statReportTypeDao
						.findByPK(new Long(id), false);
				if (existingStatReportType != null) {
					String errorMessage = StringUtil.formatWithArguments(resourceBundle
							.getString("reporttypeidalreadyexists.error"), new Object[] { new Long(id) });
					throw new ObjectAlreadyExistException(errorMessage);
				} else {
					StatReportType statReportType = new StatReportType();
					statReportType.setReportTypeId(new Long(id));
					statReportType.setReportTypeDesc(description);

					statReportTypeDao.createPersistent(statReportType);

					// audit trail
					Object[] arguments = { new Long(id) };

					AuditTarget newUserAuditTarget = AuditTarget.CREATE_REPORTTYPE_SUCCESSFULL;
					newUserAuditTarget.setArguments(arguments);

					if (sessionUtil != null && sessionUtil.getUser() != null) {
						statActionLogDao.recordAuditTrail(sessionUtil.getUser().getUserId(), resourceBundle,
								newUserAuditTarget);
					}
					factory.flushSession();

					// success
					StringBuffer message = new StringBuffer();
					message.append(StringUtil.formatWithArguments(
							resourceBundle.getString(newUserAuditTarget.getKey()), arguments));
					message.append(StringUtil.formatWithArguments(resourceBundle.getString("return.message"),
							new Object[] { "" + request.getContextPath() + subPath + VIEWREPORTTYPES_PAGE + "" }));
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
				StatReportTypeVO statReportTypeVO = new StatReportTypeVO();
				statReportTypeVO.setReportTypeId(new Long(id));
				statReportTypeVO.setReportTypeDesc(description);

				if (!StringUtils.isEmpty(counterStr)) {
					int counter = new Integer(counterStr).intValue();
					statReportTypeVO.setCounter(++counter);
				}

				request.setAttribute(StaticConstant.RESULT, statReportTypeVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + NEWREPORTTYPE_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}
}