package itpt.stm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ResourceBundle;
import java.util.StringTokenizer;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itpt.stm.commons.Configurator;
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.constants.StaticConstant;
import itpt.stm.constants.basecode.FunctionTypeCode;
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.hibernate.StatFuncDao;
import itpt.stm.dao.hibernate.StatReportTypeDao;
import itpt.stm.dao.vo.StatFuncVO;
import itpt.stm.dao.vo.StatReportTypeVO;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.NavigatorPage;

public class ViewFunctions extends GenericServlet {
	private static Log logger = LogFactory.getLog(ViewFunctions.class);

	private String VIEWFUNCTIONTYPE_PAGE = "/AdminFunction/Admin/ViewFunctionType.jsp";
	private String VIEWFUNCTIONS_PAGE = "/ViewFunctions.jsp";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.trace("Entering ViewFunctions doGet..");

		setCredential(request);
		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		DaoFactory factory = DaoFactory.getInstance();
		try {
			StatReportTypeDao statReportTypeDao = factory.getStatReportTypeDao();
			ResultList reportTypeList = statReportTypeDao.listAll();

			StatFuncVO statFuncVO = new StatFuncVO();

			String functype = request.getParameter("functype");
			String funcsubtype = request.getParameter("funcsubtype");
			logger.trace("funcsubtype = " + funcsubtype);

			if (!StringUtils.isEmpty(functype)) {
				int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
						.intValue() : 1;
				int totalRowPerpage = new Integer(Configurator.getString("jsp.paging.rowperpage",
						StaticConstant.DEFAULT_PAGING_PER_PAGE)).intValue();
				String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy")
						: null;
				NavigatorPage navigatorPage = null;

				// construct order by array
				String[] orderByArr = null;
				if (!StringUtils.isEmpty(orderBy)) {
					StringTokenizer st = new StringTokenizer(orderBy, ",");
					orderByArr = new String[st.countTokens()];
					int i = 0;
					while (st.hasMoreTokens()) {
						orderByArr[i] = st.nextToken();
					}
				}

				List funcSubTypeList = new ArrayList();
				if (reportTypeList != null && functype != null
						&& FunctionTypeCode.REPORT.getKey().equalsIgnoreCase(functype)) {
					for (Iterator itr = reportTypeList.getResults().iterator(); itr.hasNext();) {
						StatReportTypeVO statReportTypeVO = (StatReportTypeVO) itr.next();
						funcSubTypeList.add(statReportTypeVO);
					}
					statFuncVO.setFuncSubTypeHTML(funcSubTypeList);
				}

				if (!StringUtils.isEmpty(funcsubtype)) {
					statFuncVO.setFuncSubType(new Integer(funcsubtype));
				}

				StatFuncDao statFuncDao = factory.getStatFuncDao();
				ResultList resultList = statFuncDao.displayFunctions(new Integer(functype), (!StringUtils
						.isEmpty(funcsubtype) ? new Integer(funcsubtype) : null), page, totalRowPerpage, !StringUtils
						.isEmpty(orderBy) ? orderByArr : null);
				if (resultList != null && resultList.getResults().size() > 0) {
					logger.trace("viewFunctions::totalRows = " + resultList.getTotal());
					logger.trace("viewFunctions::totalRowPerpage = " + totalRowPerpage);
					navigatorPage = new NavigatorPage(resultList.getTotal(), totalRowPerpage);
					navigatorPage.setPage(page);
					navigatorPage.setClassPaginated("paginated");
					navigatorPage.setClassTarget("target");
					navigatorPage.getMaxPage();

					String url = request.getContextPath() + subPath + "/viewfunctions?functype=" + functype;
					if (!StringUtils.isEmpty(funcsubtype)) {
						url = url.concat("&funcsubtype=" + funcsubtype);
					}
					navigatorPage.setTargetLink(url);
				}

				request.setAttribute(StaticConstant.PAGINATED_LIST, navigatorPage);
				request.setAttribute(StaticConstant.RESULT_LIST, resultList);
				request.setAttribute(StaticConstant.RESULT, statFuncVO);

				String errorMessage = (String) request.getAttribute(StaticConstant.ERROR_MESSAGE);
				logger.trace("ERROR_MESSAGE = " + errorMessage);
				if (!StringUtils.isEmpty(errorMessage)) {
					request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessage);
				}

				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + VIEWFUNCTIONS_PAGE + "?functype="
						+ functype);
				dispatcher.forward(request, response);
			} else {
				RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + VIEWFUNCTIONTYPE_PAGE);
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
}
