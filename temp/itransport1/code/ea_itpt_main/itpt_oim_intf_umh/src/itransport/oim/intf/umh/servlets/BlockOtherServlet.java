package itransport.oim.intf.umh.servlets;

import itransport.oim.intf.umh.UConsts;
import itransport.oim.intf.umh.ULocator;
import itransport.oim.intf.umh.ULogger;

import java.io.IOException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import winstone.WinstoneResponse;

public class BlockOtherServlet extends HttpServlet {

	private static final long serialVersionUID = 2049644535114173401L;

	private ULocator _locator = ULocator.getInstance();

	private static ULogger _log = ULogger.getLogger(BlockOtherServlet.class);

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	@Override
	protected void service(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		/*
		 * Get the value of form parameter
		 */
		_log.info("getProtocol" + request.getProtocol());
		_log.info("getQueryString" + request.getQueryString());
		_log.info("getScheme" + request.getScheme());
		_log.info("getRequestURL" + request.getRequestURL());
		if (request.getContextPath() != null) {
			_log.info("Request by Context Path =" + request.getContextPath());
			if (request.getContextPath().contains(UConsts.BLOCK_PATH_ETC)
					|| request.getContextPath().contains(
							UConsts.BLOCK_PATH_PASSWD)
					|| request.getContextPath().contains(
							UConsts.BLOCK_PATH_DOT_DOT)) {
				throw new ServletException("Empty SMS received");
			}
		}

		if (request.getPathInfo() != null) {
			_log.info("Request by Path Info =" + request.getPathInfo());
			if (request.getPathInfo().contains(UConsts.BLOCK_PATH_ETC)
					|| request.getPathInfo()
							.contains(UConsts.BLOCK_PATH_PASSWD)
					|| request.getPathInfo().contains(
							UConsts.BLOCK_PATH_DOT_DOT)) {
				throw new ServletException("Empty SMS received");
			}
		}
		if (request.getPathTranslated() != null) {
			_log.info("Request by Path Translated ="
					+ request.getPathTranslated());
			if (request.getPathTranslated().contains(UConsts.BLOCK_PATH_ETC)
					|| request.getPathTranslated().contains(
							UConsts.BLOCK_PATH_PASSWD)
					|| request.getPathTranslated().contains(
							UConsts.BLOCK_PATH_DOT_DOT)) {
				throw new ServletException("Empty SMS received");
			}

		}
		if (request.getRequestURI() != null) {
			_log.info("Request by Path URI =" + request.getRequestURI());
			if (request.getRequestURI().contains(UConsts.BLOCK_PATH_ETC)
					|| request.getRequestURI().contains(
							UConsts.BLOCK_PATH_PASSWD)
					|| request.getRequestURI().contains(
							UConsts.BLOCK_PATH_DOT_DOT)) {
				throw new ServletException("Empty SMS received");
			}
		}
		
		response.setHeader("Server", "");
		response.setHeader("Content-Type", "");
		response.setHeader("X-Powered-By", "");
		response.setHeader("Location", "");
		response.setHeader("Connection", "");
		
		WinstoneResponse winstoneResponse = new WinstoneResponse();
		winstoneResponse.setHeader("Server", "");
		winstoneResponse.setHeader("Location", "");
		winstoneResponse.setHeader("Connection", "");
		winstoneResponse.setHeader("Date", "");
	}

	@Override
	public void destroy() {

	}
}