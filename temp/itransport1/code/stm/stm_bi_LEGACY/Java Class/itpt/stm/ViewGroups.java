package itpt.stm;

import java.io.IOException;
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
import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.hibernate.StatGroupDao;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.NavigatorPage;

public class ViewGroups extends GenericServlet {
	private static Log logger = LogFactory.getLog(ViewUsers.class);

	private String VIEWGROUPS_PAGE = "/AdminFunction/Admin/ViewGroups.jsp";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.trace("Entering ViewGroups doGet..");

		setCredential(request);
		ResourceBundle resourceBundle = (ResourceBundle) getServletContext().getAttribute(
				StaticConstant.GLOBAL_RESOURCES);
		String subPath = Configurator.getString("jsp.GetPath", "");

		DaoFactory factory = DaoFactory.getInstance();
		try {
			int page = !StringUtils.isEmpty(request.getParameter("pg")) ? new Integer(request.getParameter("pg"))
					.intValue() : 1;
			int totalRowPerpage = new Integer(Configurator.getString("jsp.paging.rowperpage",
					StaticConstant.DEFAULT_PAGING_PER_PAGE)).intValue();
			String orderBy = !StringUtils.isEmpty(request.getParameter("ordBy")) ? request.getParameter("ordBy") : null;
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

			StatGroupDao statGroupDao = factory.getStatGroupDao();
			ResultList resultList = statGroupDao.displayGroups(page, totalRowPerpage,
					!StringUtils.isEmpty(orderBy) ? orderByArr : null);
			if (resultList != null && resultList.getResults().size() > 0) {
				logger.trace("viewGroups::totalRows = " + resultList.getTotal());
				logger.trace("viewGroups::totalRowPerpage = " + totalRowPerpage);
				navigatorPage = new NavigatorPage(resultList.getTotal(), totalRowPerpage);
				navigatorPage.setPage(page);
				navigatorPage.setClassPaginated("paginated");
				navigatorPage.setClassTarget("target");
				navigatorPage.getMaxPage();
				navigatorPage.setTargetLink(request.getContextPath() + subPath + "/viewgroups");
			}

			request.setAttribute(StaticConstant.PAGINATED_LIST, navigatorPage);
			request.setAttribute(StaticConstant.RESULT_LIST, resultList);

			String errorMessage = (String) request.getAttribute(StaticConstant.ERROR_MESSAGE);
			logger.trace("ERROR_MESSAGE = " + errorMessage);
			if (!StringUtils.isEmpty(errorMessage)) {
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessage);
			}

			RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + VIEWGROUPS_PAGE);
			dispatcher.forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered Exception = " + ExceptionUtil.getStackTrace(e));

			ExceptionUtil.handleException(e, request, response, resourceBundle, subPath + CUSTOMMESSAGE_PAGE);

			// request.setAttribute(StaticConstant.ERROR_MESSAGE, e.getMessage());
			// RequestDispatcher dispatcher = request.getRequestDispatcher(VIEWGROUPS_PAGE);
			// dispatcher.forward(request, response);
		} finally {
			factory.closeSession();
		}
	}
}
