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

public class ModifyAdminFunction extends GenericServlet {
	private static Log logger = LogFactory.getLog(ModifyFunction.class);

	private String VIEWADMINFUNCTIONS_PAGE = "/viewadminfunctions";
	private String MODIFYADMINFUNCTION_PAGE = "/EditAdminFunction.jsp";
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

		StatAdminFuncDao statAdminFuncDao = null;
		DaoFactory factory = DaoFactory.getInstance();
		try {
			statAdminFuncDao = factory.getStatAdminFuncDao();

			if (!StringUtils.isEmpty(funcid) && StringUtils.isNumeric(funcid)) {
				StatAdminFunc statAdminFunc = (StatAdminFunc) statAdminFuncDao.findByPK(new Long(funcid), false);
				if (statAdminFunc != null) {
					StatAdminFuncVO statAdminFuncVO = new StatAdminFuncVO();
					BeanUtils.copyProperties(statAdminFuncVO, statAdminFunc);

					String checksum = StringUtil.generateChecksum(statAdminFuncVO.getFuncId() + "");
					statAdminFuncVO.setChecksum(checksum);

					request.setAttribute(StaticConstant.RESULT, statAdminFuncVO);
					request.setAttribute(StaticConstant.ERROR_MESSAGE, null);
					request.setAttribute(StaticConstant.CURRENT_PAGE, new Integer(page));
					request.setAttribute(StaticConstant.ORDER_BY, orderBy);
					RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + MODIFYADMINFUNCTION_PAGE);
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
		// String[] dbobjectlist = request.getParameterValues("dbobjectlist");
		String isMenuDisplayable = request.getParameter("menudisplayable");
		String checksum = request.getParameter("checksum");

		int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
				.intValue() : 1;
		String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : "";

		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		StringBuffer VIEWPAGE_CUSTOM = new StringBuffer(subPath + VIEWADMINFUNCTIONS_PAGE);
		VIEWPAGE_CUSTOM.append("?pg=" + page);
		VIEWPAGE_CUSTOM.append("&ordBy=" + orderBy);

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
				// search if the funcname is already exists
				StatAdminFunc statAdminFunc = statAdminFuncDao.findByPK(new Long(funcid), false);
				if (statAdminFunc != null) {
					// check for checksum
					String genChecksum = StringUtil.generateChecksum(statAdminFunc.getFuncId() + "");
					logger.info("checksum = " + checksum);
					logger.info("genChecksum = " + genChecksum);
					if (StringUtils.isEmpty(checksum) || !checksum.equalsIgnoreCase(genChecksum)
							|| !StringUtils.isEmpty(funcid) && !StringUtils.isNumeric(funcid)) {
						RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + INVALIDREQUESTERROR_PAGE);
						dispatcher.forward(request, response);
					} else {
						StatAdminFunc existingStatAdminFunc = (StatAdminFunc) statAdminFuncDao
								.findByFunctionName(funcname);
						if (existingStatAdminFunc != null
								&& existingStatAdminFunc.getFuncId() != statAdminFunc.getFuncId()) {
							String errorMessage = StringUtil.formatWithArguments(resourceBundle
									.getString("functionalreadyexists.error"), new Object[] { funcname });
							throw new ObjectAlreadyExistException(errorMessage);
						}

						statAdminFunc.setFuncName(funcname);
						statAdminFunc.setFuncDetail(funcdetail);
						statAdminFunc.setFuncPath(funcpath);

						/*
						 * StringBuffer dbObject = new StringBuffer(); if (dbobjectlist != null && dbobjectlist.length >
						 * 0) { for(int i = 0; i < dbobjectlist.length; i++) { if
						 * (!StringUtils.isEmpty(dbobjectlist[i])) { if (i > 0) { dbObject.append(","); }
						 * dbObject.append(dbobjectlist[i]); } } statAdminFunc.setDbObject(dbObject.toString()); }
						 */
						statAdminFunc.setIsMenuDisplayable(isMenuDisplayable);
						statAdminFuncDao.makePersistent(statAdminFunc);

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

				StatAdminFuncVO statAdminFuncVO = new StatAdminFuncVO();
				statAdminFuncVO.setFuncId(new Long(funcid));
				statAdminFuncVO.setFuncName(funcname);
				statAdminFuncVO.setFuncDetail(funcdetail);
				statAdminFuncVO.setFuncPath(funcpath);

				statAdminFuncVO.setIsMenuDisplayable(isMenuDisplayable);

				/*
				 * StringBuffer dbObject = new StringBuffer(); if (dbobjectlist != null && dbobjectlist.length > 0) {
				 * for(int i = 0; i < dbobjectlist.length; i++) { if (!StringUtils.isEmpty(dbobjectlist[i])) { if (i >
				 * 0) { dbObject.append(","); } dbObject.append(dbobjectlist[i]); } }
				 * statAdminFuncVO.setDbObject(dbObject.toString()); }
				 */
				statAdminFuncVO.setResultList(resultList);
				statAdminFuncVO.setChecksum(checksum);

				request.setAttribute(StaticConstant.RESULT, statAdminFuncVO);
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessages);
				request.setAttribute(StaticConstant.CURRENT_PAGE, new Integer(page));
				request.setAttribute(StaticConstant.ORDER_BY, orderBy);
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + MODIFYADMINFUNCTION_PAGE);
				dispatcher.forward(request, response);
			}

			factory.closeSession();
		}
	}
}
