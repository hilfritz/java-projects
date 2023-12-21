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
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.constants.StaticConstant;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.entity.StatAdminFunc;
import itpt.stm.dao.hibernate.StatActionLogDao;
import itpt.stm.dao.hibernate.StatAdminFuncDao;
import itpt.stm.dao.hibernate.StatReportTypeDao;
import itpt.stm.dao.vo.StatAdminFuncVO;
import itpt.stm.exceptions.ObjectAlreadyExistException;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.SessionUtil;
import itpt.stm.utils.StringUtil;

public class NewAdminFunction extends GenericServlet {
	private static Log logger = LogFactory.getLog(NewAdminFunction.class);

	private String NEWADMINFUNCTION_PAGE = "/NewAdminFunction.jsp";
	private String VIEWADMINFUNCTIONS_PAGE = "/viewadminfunctions";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.info("Entering NewAdminFunction doGet..");

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");
		String counterStr = request.getParameter("counter");

		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatReportTypeDao statReportTypeDao = factory.getStatReportTypeDao();
			ResultList resultList = statReportTypeDao.listAll();

			StatAdminFuncVO statAdminFuncVO = new StatAdminFuncVO();
			statAdminFuncVO.setResultList(resultList);
			statAdminFuncVO.setIsMenuDisplayable("Y");

			if (!StringUtils.isEmpty(counterStr)) {
				int counter = new Integer(counterStr).intValue();
				statAdminFuncVO.setCounter(++counter);
			}

			request.setAttribute(StaticConstant.RESULT, statAdminFuncVO);
			RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + NEWADMINFUNCTION_PAGE);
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
		// String[] dbobjectlist = request.getParameterValues("dbobjectlist");
		String isMenuDisplayable = request.getParameter("menudisplayable");
		String counterStr = request.getParameter("counter");

		setCredential(request);

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		List errorMessages = new ArrayList();
		DaoFactory factory = DaoFactory.getInstance();

		StatActionLogDao statActionLogDao = null;
		StatReportTypeDao statReportTypeDao = null;
		try {
			StatAdminFuncDao statAdminFuncDao = factory.getStatAdminFuncDao();
			statActionLogDao = factory.getStatActionLogDao();
			statReportTypeDao = factory.getStatReportTypeDao();

			/**
			 * Perform validation
			 */
			if (StringUtils.isEmpty(funcname)) {
				errorMessages.add(resourceBundle.getString("functionname.required"));
			}
			if (StringUtils.isEmpty(funcpath)) {
				errorMessages.add(resourceBundle.getString("functionpath.required"));
			}

			// No error
			if (errorMessages.size() <= 0) {
				StatAdminFunc existingStatAdminFunc = (StatAdminFunc) statAdminFuncDao.findByFunctionName(funcname);
				if (existingStatAdminFunc != null) {
					String errorMessage = StringUtil.formatWithArguments(resourceBundle
							.getString("functionalreadyexists.error"), new Object[] { funcname });
					throw new ObjectAlreadyExistException(errorMessage);
				} else {
					StatAdminFunc statAdminFunc = new StatAdminFunc();
					statAdminFunc.setFuncName(funcname);
					statAdminFunc.setFuncDetail(funcdetail);
					statAdminFunc.setFuncPath(funcpath);

					/*
					 * StringBuffer dbObject = new StringBuffer(); if (dbobjectlist != null && dbobjectlist.length > 0)
					 * { for(int i = 0; i < dbobjectlist.length; i++) { if (!StringUtils.isEmpty(dbobjectlist[i])) { if
					 * (i > 0) { dbObject.append(","); } dbObject.append(dbobjectlist[i]); } }
					 * statAdminFunc.setDbObject(dbObject.toString()); }
					 */
					statAdminFunc.setIsMenuDisplayable(isMenuDisplayable);
					statAdminFuncDao.createPersistent(statAdminFunc);

					// audit trail
					Object[] arguments = { funcname };

					AuditTarget newUserAuditTarget = AuditTarget.CREATE_ADMIN_FUNCTION_SUCCESSFULL;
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
							new Object[] { "" + request.getContextPath() + subPath + VIEWADMINFUNCTIONS_PAGE + "" }));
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

				StatAdminFuncVO statAdminFuncVO = new StatAdminFuncVO();
				statAdminFuncVO.setFuncName(funcname);
				statAdminFuncVO.setFuncDetail(funcdetail);
				statAdminFuncVO.setFuncPath(funcpath);

				/*
				 * StringBuffer dbObject = new StringBuffer(); if (dbobjectlist != null && dbobjectlist.length > 0) {
				 * for(int i = 0; i < dbobjectlist.length; i++) { if (!StringUtils.isEmpty(dbobjectlist[i])) { if (i >
				 * 0) { dbObject.append(","); } dbObject.append(dbobjectlist[i]); } }
				 * statAdminFuncVO.setDbObject(dbObject.toString()); }
				 */
				statAdminFuncVO.setIsMenuDisplayable(isMenuDisplayable);
				statAdminFuncVO.setResultList(resultList);

				if (!StringUtils.isEmpty(counterStr)) {
					int counter = new Integer(counterStr).intValue();
					statAdminFuncVO.setCounter(++counter);
				}

				request.setAttribute(StaticConstant.RESULT, statAdminFuncVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + NEWADMINFUNCTION_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}
}
