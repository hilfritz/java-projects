package itpt.stm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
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
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.constants.StaticConstant;
import itpt.stm.constants.basecode.FunctionTypeCode;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatFunc;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatFuncDao;
import itpt.stm.dao.hibernate.StatReportTypeDao;
import itpt.stm.dao.vo.StatFuncVO;
import itpt.stm.dao.vo.StatReportTypeVO;
import itpt.stm.exceptions.ObjectAlreadyExistException;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class ModifyFunction extends GenericServlet {
	private static Log logger = LogFactory.getLog(ModifyFunction.class);

	private String VIEWFUNCTIONS_PAGE = "/viewfunctions";
	private String MODIFYFUNCTION_PAGE = "/EditFunction.jsp";
	private String INVALIDREQUESTERROR_PAGE = "/displaymessage?err=IR";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("Entering ModifyFunction doGet..");

		setCredential(request);
		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		String funcid = request.getParameter("id");
		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";

		StatFuncDao statFuncDao = null;
		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatReportTypeDao statReportTypeDao = factory.getStatReportTypeDao();
			statFuncDao = factory.getStatFuncDao();

			if (!StringUtils.isEmpty(funcid) && StringUtils.isNumeric(funcid)) {
				StatFunc statFunc = (StatFunc) statFuncDao.findByPK(new Long(funcid), false);
				if (statFunc != null) {
					StatFuncVO statFuncVO = new StatFuncVO();
					BeanUtils.copyProperties(statFuncVO, statFunc);

					ResultList resultList = statReportTypeDao.listAll();
					statFuncVO.setResultList(resultList);

					List funcSubTypeList = new ArrayList();
					if (resultList != null && statFuncVO.getFuncType() != null
							&& FunctionTypeCode.REPORT.getKey().equalsIgnoreCase(statFuncVO.getFuncType().toString())) {
						for (Iterator itr = resultList.getResults().iterator(); itr.hasNext();) {
							StatReportTypeVO statReportTypeVO = (StatReportTypeVO) itr.next();
							funcSubTypeList.add(statReportTypeVO);
						}
						statFuncVO.setFuncSubTypeHTML(funcSubTypeList);
					}

					String checksum = StringUtil.generateChecksum(statFuncVO.getFuncId() + "");
					statFuncVO.setChecksum(checksum);

					request.setAttribute(StaticConstant.RESULT, statFuncVO);
					request.setAttribute(StaticConstant.ERROR_MESSAGE, null);
					request.setAttribute(StaticConstant.CURRENT_PAGE, new Integer(page));
					request.setAttribute(StaticConstant.ORDER_BY, orderBy);
					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + MODIFYFUNCTION_PAGE);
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

		String funcid = request.getParameter("funcid");
		String funcname = request.getParameter("funcname");
		String funcdetail = request.getParameter("funcdetail");
		String funcpath = request.getParameter("funcpath");
		String functype = request.getParameter("functype");
		String funcsubtype = request.getParameter("funcsubtype");
		// String[] dbobjectlist = request.getParameterValues("dbobjectlist");
		String isMenuDisplayable = request.getParameter("menudisplayable");
		String checksum = request.getParameter("checksum");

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

		List errorMessages = new ArrayList();
		DaoFactory factory = DaoFactory.getInstance();

		StatActionLogDao statActionLogDao = null;
		StatReportTypeDao statReportTypeDao = null;
		try {
			StatFuncDao statFuncDao = factory.getStatFuncDao();
			statActionLogDao = factory.getStatActionLogDao();
			statReportTypeDao = factory.getStatReportTypeDao();

			String reportKey = FunctionTypeCode.REPORT.getKey();

			/**
			 * Perform validation
			 */
			if (StringUtils.isEmpty(funcname)) {
				errorMessages.add(resourceBundle.getString("functionname.required"));
			}
			if (StringUtils.isEmpty(funcpath)) {
				errorMessages.add(resourceBundle.getString("functionpath.required"));
			}
			if (!StringUtils.isEmpty(reportKey) && reportKey.equalsIgnoreCase(functype)) {
				if (StringUtils.isEmpty(funcsubtype)) {
					errorMessages.add(resourceBundle.getString("functionsubtype.required"));
				}
			}

			// No error
			if (errorMessages.size() <= 0) {
				// search if the funcname is already exists
				StatFunc statFunc = statFuncDao.findByPK(new Long(funcid), false);
				if (statFunc != null) {
					// check for checksum
					String genChecksum = StringUtil.generateChecksum(statFunc.getFuncId() + "");
					logger.info("checksum = " + checksum);
					logger.info("genChecksum = " + genChecksum);
					if (StringUtils.isEmpty(checksum) || !checksum.equalsIgnoreCase(genChecksum)
							|| !StringUtils.isEmpty(funcid) && !StringUtils.isNumeric(funcid)) {
						RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + INVALIDREQUESTERROR_PAGE);
						dispatcher.forward(request, response);
					} else {
						StatFunc existingStatAdminFunc = (StatFunc) statFuncDao.findByFunctionName(funcname);
						if (existingStatAdminFunc != null && existingStatAdminFunc.getFuncId() != statFunc.getFuncId()) {
							String errorMessage = StringUtil.formatWithArguments(resourceBundle
									.getString("functionalreadyexists.error"), new Object[] { funcname });
							throw new ObjectAlreadyExistException(errorMessage);
						}

						statFunc.setFuncName(funcname);
						statFunc.setFuncDetail(funcdetail);
						statFunc.setFuncPath(funcpath);
						if (StringUtils.isNumeric(functype)) {
							statFunc.setFuncType(new Integer(functype));
						}
						if (!StringUtils.isEmpty(funcsubtype)) {
							statFunc.setFuncSubType(new Integer(funcsubtype));
						} else {
							statFunc.setFuncSubType(null);
						}

						/*
						 * StringBuffer dbObject = new StringBuffer(); if (dbobjectlist != null && dbobjectlist.length >
						 * 0) { for(int i = 0; i < dbobjectlist.length; i++) { if
						 * (!StringUtils.isEmpty(dbobjectlist[i])) { if (i > 0) { dbObject.append(","); }
						 * dbObject.append(dbobjectlist[i]); } } statFunc.setDbObject(dbObject.toString()); }
						 */
						statFunc.setIsMenuDisplayable(isMenuDisplayable);
						statFuncDao.makePersistent(statFunc);

						// audit trail
						Object[] arguments = { funcname };

						AuditTarget modifyUserAuditTarget = AuditTarget.MODIFY_FUNCTION_SUCCESSFULL;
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
				ResultList resultList = statReportTypeDao.listAll();

				StatFuncVO statFuncVO = new StatFuncVO();
				statFuncVO.setFuncId(new Long(funcid));
				statFuncVO.setFuncName(funcname);
				statFuncVO.setFuncDetail(funcdetail);
				statFuncVO.setFuncPath(funcpath);
				statFuncVO.setFuncType(new Integer(functype));
				if (!StringUtils.isEmpty(funcsubtype)) {
					statFuncVO.setFuncSubType(new Integer(funcsubtype));
				}

				/*
				 * StringBuffer dbObject = new StringBuffer(); if (dbobjectlist != null && dbobjectlist.length > 0) {
				 * for(int i = 0; i < dbobjectlist.length; i++) { if (!StringUtils.isEmpty(dbobjectlist[i])) { if (i >
				 * 0) { dbObject.append(","); } dbObject.append(dbobjectlist[i]); } }
				 * statFuncVO.setDbObject(dbObject.toString()); }
				 */
				statFuncVO.setIsMenuDisplayable(isMenuDisplayable);
				statFuncVO.setResultList(resultList);
				statFuncVO.setChecksum(checksum);

				List funcSubTypeList = new ArrayList();
				if (resultList != null) {
					for (Iterator itr = resultList.getResults().iterator(); itr.hasNext();) {
						StatReportTypeVO statReportTypeVO = (StatReportTypeVO) itr.next();
						funcSubTypeList.add(statReportTypeVO);
					}
					statFuncVO.setFuncSubTypeHTML(funcSubTypeList);
				}

				request.setAttribute(StaticConstant.RESULT, statFuncVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				request.setAttribute(StaticConstant.CURRENT_PAGE, new Integer(page));
				request.setAttribute(StaticConstant.ORDER_BY, orderBy);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + MODIFYFUNCTION_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}
}
