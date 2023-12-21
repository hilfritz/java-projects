package itpt.stm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;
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
import itpt.stm.dao.hibernate.StatGroupUserAssocDao;
import itpt.stm.dao.hibernate.StatUserDao;
import itpt.stm.dao.vo.StatUserVO;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.NavigatorPage;

public class ViewUsers extends GenericServlet {
	private static Log logger = LogFactory.getLog(ViewUsers.class);

	private String VIEWUSERS_PAGE = "/ViewUsers.jsp";
	private String CUSTOMMESSAGE_PAGE = "/displaymessage?err=CM";

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		logger.trace("Entering ViewUsers doGet..");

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

			StatUserDao statUserDao = factory.getStatUserDao();
			StatGroupUserAssocDao statGroupUserAssocDao = factory.getStatGroupUserAssocDao();

			ResultList resultList = statUserDao.displayUsers(page, totalRowPerpage,
					!StringUtils.isEmpty(orderBy) ? orderByArr : null);
			if (resultList != null && resultList.getResults() != null && resultList.getResults().size() > 0) {
				List tempList = new ArrayList();
				for (Iterator itr = resultList.getResults().iterator(); itr.hasNext();) {
					StatUserVO statUserVO = (StatUserVO) itr.next();
					if (statUserVO.getUserId() != null) {
						ResultList resultList1 = statGroupUserAssocDao.findByUserId(statUserVO.getUserId());
						if (resultList1 != null && resultList1.getResults() != null) {
							Set groups = new HashSet(resultList1.getResults());
							statUserVO.setGroups(groups);
						}
					}
					tempList.add(statUserVO);
				}
				resultList.setResults(tempList);

				logger.trace("viewUsers::totalRows = " + resultList.getTotal());
				logger.trace("viewUsers::totalRowPerpage = " + totalRowPerpage);
				navigatorPage = new NavigatorPage(resultList.getTotal(), totalRowPerpage);
				navigatorPage.setPage(page);
				navigatorPage.setClassPaginated("paginated");
				navigatorPage.setClassTarget("target");
				navigatorPage.getMaxPage();
				navigatorPage.setTargetLink(request.getContextPath() + subPath + "/viewusers");
			}

			request.setAttribute(StaticConstant.PAGINATED_LIST, navigatorPage);
			request.setAttribute(StaticConstant.RESULT_LIST, resultList);

			String errorMessage = (String) request.getAttribute(StaticConstant.ERROR_MESSAGE);
			logger.trace("ERROR_MESSAGE = " + errorMessage);
			if (!StringUtils.isEmpty(errorMessage)) {
				request.setAttribute(StaticConstant.ERROR_MESSAGE, errorMessage);
			}

			RequestDispatcher dispatcher = request.getRequestDispatcher(subPath + VIEWUSERS_PAGE);
			dispatcher.forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Encountered Exception = " + ExceptionUtil.getStackTrace(e));

			ExceptionUtil.handleException(e, request, response, resourceBundle, subPath + CUSTOMMESSAGE_PAGE);
		} finally {
			factory.closeSession();
		}
	}
}
