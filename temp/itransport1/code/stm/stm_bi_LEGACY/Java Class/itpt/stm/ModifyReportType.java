package itpt.stm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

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

public class ModifyReportType extends GenericServlet {
	private static Log logger = LogFactory.getLog(ModifyReportType.class);

	private String VIEWREPORTTYPES_PAGE = "/viewreporttypes";
	private String MODIFYREPORTTYPE_PAGE = "/EditReportType.jsp";
	private String INVALIDREQUESTERROR_PAGE = "/displaymessage?err=IR";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("Entering ModifyReportType doGet..");

		setCredential(request);
		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		String reportid = request.getParameter("id");
		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";
		String counterStr = request.getParameter("counter");

		StatReportTypeDao statReportTypeDao = null;
		DaoFactory factory = DaoFactory.getInstance();
		try {
			statReportTypeDao = factory.getStatReportTypeDao();
			if (!StringUtils.isEmpty(reportid) && StringUtils.isNumeric(reportid)) {
				StatReportType statReportType = (StatReportType) statReportTypeDao.findByPK(new Long(reportid), false);
				if (statReportType != null) {
					StatReportTypeVO statReportTypeVO = new StatReportTypeVO();
					BeanUtils.copyProperties(statReportTypeVO, statReportType);

					String checksum = StringUtil.generateChecksum(statReportTypeVO.getReportTypeId() + "");
					statReportTypeVO.setChecksum(checksum);

					if (!StringUtils.isEmpty(counterStr)) {
						int counter = new Integer(counterStr).intValue();
						statReportTypeVO.setCounter(++counter);
					}

					request.setAttribute(StaticConstant.RESULT, statReportTypeVO);
					request.setAttribute(StaticConstant.ERROR_MESSAGE, null);
					request.setAttribute(StaticConstant.CURRENT_PAGE, new Integer(page));
					request.setAttribute(StaticConstant.ORDER_BY, orderBy);
					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + MODIFYREPORTTYPE_PAGE);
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
		logger.info("Entering ModifyReportType doPost..");

		setCredential(request);

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);
		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String id = request.getParameter("reporttypeid");
		String description = request.getParameter("reporttypedesc");
		String checksum = request.getParameter("checksum");
		String counterStr = request.getParameter("counter");

		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		StringBuffer VIEWPAGE_CUSTOM = new StringBuffer(subPath + VIEWREPORTTYPES_PAGE);
		VIEWPAGE_CUSTOM.append("?pg=" + page);
		VIEWPAGE_CUSTOM.append("&ordBy=" + orderBy);

		List errorMessages = new ArrayList();
		DaoFactory factory = DaoFactory.getInstance();

		StatActionLogDao statActionLogDao = null;
		try {
			StatReportTypeDao statReportTypeDao = factory.getStatReportTypeDao();
			statActionLogDao = factory.getStatActionLogDao();

			/**
			 * Perform validation
			 */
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
				// search if the report type is already exists
				StatReportType statReportType = statReportTypeDao.findByPK(new Long(id), false);
				if (statReportType != null) {
					// check for checksum
					String genChecksum = StringUtil.generateChecksum(statReportType.getReportTypeId() + "");
					logger.info("checksum = " + checksum);
					logger.info("genChecksum = " + genChecksum);
					if (StringUtils.isEmpty(checksum) || !checksum.equalsIgnoreCase(genChecksum)
							|| !StringUtils.isEmpty(id) && !StringUtils.isNumeric(id)) {
						RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + INVALIDREQUESTERROR_PAGE);
						dispatcher.forward(request, response);
					} else {
						if (!id.equalsIgnoreCase(statReportType.getReportTypeId().toString())) {
							String errorMessage = StringUtil.formatWithArguments(resourceBundle
									.getString("reporttypeidalreadyexists.error"), new Object[] { new Long(id) });
							throw new ObjectAlreadyExistException(errorMessage);
						}

						statReportType.setReportTypeDesc(description);
						statReportTypeDao.makePersistent(statReportType);

						// audit trail
						Object[] arguments = { new Long(id) };

						AuditTarget modifyUserAuditTarget = AuditTarget.MODIFY_REPORTTYPE_SUCCESSFULL;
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
				StatReportTypeVO statReportTypeVO = new StatReportTypeVO();
				statReportTypeVO.setReportTypeId(new Long(id));
				statReportTypeVO.setReportTypeDesc(description);
				statReportTypeVO.setChecksum(checksum);

				if (!StringUtils.isEmpty(counterStr)) {
					int counter = new Integer(counterStr).intValue();
					statReportTypeVO.setCounter(++counter);
				}

				request.setAttribute(StaticConstant.RESULT, statReportTypeVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				request.setAttribute(StaticConstant.CURRENT_PAGE, new Integer(page));
				request.setAttribute(StaticConstant.ORDER_BY, orderBy);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + MODIFYREPORTTYPE_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}

}
