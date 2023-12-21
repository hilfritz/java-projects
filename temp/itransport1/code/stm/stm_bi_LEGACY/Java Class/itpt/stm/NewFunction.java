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

public class NewFunction extends GenericServlet {
	private static Log logger = LogFactory.getLog(NewFunction.class);

	private String NEWFUNCTION_PAGE = "/NewFunction.jsp";
	private String VIEWFUNCTIONS_PAGE = "/viewfunctions";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("Entering NewFunction doGet..");

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		String functype = request.getParameter("functype");
		String counterStr = request.getParameter("counter");

		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatReportTypeDao statReportTypeDao = factory.getStatReportTypeDao();
			ResultList resultList = statReportTypeDao.listAll();

			StatFuncVO statFuncVO = new StatFuncVO();
			statFuncVO.setResultList(resultList);
			if (!StringUtils.isEmpty(functype)) {
				statFuncVO.setFuncType(new Integer(functype));
			}

			List funcSubTypeList = new ArrayList();
			if (resultList != null && statFuncVO.getFuncType() != null
					&& FunctionTypeCode.REPORT.getKey().equalsIgnoreCase(statFuncVO.getFuncType().toString())) {
				for (Iterator itr = resultList.getResults().iterator(); itr.hasNext();) {
					StatReportTypeVO statReportTypeVO = (StatReportTypeVO) itr.next();
					funcSubTypeList.add(statReportTypeVO);
				}
				statFuncVO.setFuncSubTypeHTML(funcSubTypeList);
			}
			// statFuncVO.setFuncSubTypeHTML(null);
			statFuncVO.setIsMenuDisplayable("Y");

			if (!StringUtils.isEmpty(counterStr)) {
				int counter = new Integer(counterStr).intValue();
				statFuncVO.setCounter(++counter);
			}

			request.setAttribute(StaticConstant.RESULT, statFuncVO);
			RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + NEWFUNCTION_PAGE);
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
		logger.info("Entering NewFunction doPost..");

		SessionUtil sessionUtil = SessionUtil.getInstance();
		sessionUtil.setHttpResponse(response);
		sessionUtil.setHttpRequest(request);
		if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true)) {
			return;
		}

		String funcname = request.getParameter("funcname");
		String funcdetail = request.getParameter("funcdetail");
		String funcpath = request.getParameter("funcpath");
		String functype = request.getParameter("functype");
		String funcsubtype = request.getParameter("funcsubtype");
		// String[] dbobjectlist = request.getParameterValues("dbobjectlist");
		String isMenuDisplayable = request.getParameter("menudisplayable");
		String counterStr = request.getParameter("counter");

		setCredential(request);

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		StringBuffer VIEWPAGE_CUSTOM = new StringBuffer(VIEWFUNCTIONS_PAGE);
		VIEWPAGE_CUSTOM.append("?functype=" + functype);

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
				StatFunc existingStatFunc = (StatFunc) statFuncDao.findByFunctionName(funcname);
				if (existingStatFunc != null) {
					String errorMessage = StringUtil.formatWithArguments(resourceBundle
							.getString("functionalreadyexists.error"), new Object[] { funcname });
					throw new ObjectAlreadyExistException(errorMessage);
				} else {
					StatFunc statFunc = new StatFunc();
					statFunc.setFuncName(funcname);
					statFunc.setFuncDetail(funcdetail);
					statFunc.setFuncPath(funcpath);
					if (StringUtils.isNumeric(functype)) {
						statFunc.setFuncType(new Integer(functype));
					}
					if (!StringUtils.isEmpty(funcsubtype)) {
						statFunc.setFuncSubType(new Integer(funcsubtype));
					}
					/*
					 * StringBuffer dbObject = new StringBuffer(); if (dbobjectlist != null && dbobjectlist.length > 0)
					 * { for(int i = 0; i < dbobjectlist.length; i++) { if (!StringUtils.isEmpty(dbobjectlist[i])) { if
					 * (i > 0) { dbObject.append(","); } dbObject.append(dbobjectlist[i]); } }
					 * statFunc.setDbObject(dbObject.toString()); }
					 */
					statFunc.setIsMenuDisplayable(isMenuDisplayable);
					statFuncDao.createPersistent(statFunc);

					// audit trail
					Object[] arguments = { funcname };

					AuditTarget newUserAuditTarget = AuditTarget.CREATE_FUNCTION_SUCCESSFULL;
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
							new Object[] { "" + request.getContextPath() + subPath + VIEWPAGE_CUSTOM }));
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
				ResultList resultList = statReportTypeDao.listAll();

				StatFuncVO statFuncVO = new StatFuncVO();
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

				List funcSubTypeList = new ArrayList();
				if (resultList != null) {
					for (Iterator itr = resultList.getResults().iterator(); itr.hasNext();) {
						StatReportTypeVO statReportTypeVO = (StatReportTypeVO) itr.next();
						funcSubTypeList.add(statReportTypeVO);
					}
					statFuncVO.setFuncSubTypeHTML(funcSubTypeList);
				}

				if (!StringUtils.isEmpty(counterStr)) {
					int counter = new Integer(counterStr).intValue();
					statFuncVO.setCounter(++counter);
				}

				request.setAttribute(StaticConstant.RESULT, statFuncVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + NEWFUNCTION_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}
}
