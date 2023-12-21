package itransport.oim.intf.umh.servlets;

import itransport.oim.intf.umh.UConsts;
import itransport.oim.intf.umh.ULogger;

import java.io.IOException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import winstone.WinstoneResponse;

public class FailedSmsServlet extends HttpServlet {

	private static final long serialVersionUID = -7094523740224798396L;

	private ULogger _log =  ULogger.getLogger(FailedSmsServlet.class);

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}


	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		/*
		 * Get the value of form parameter
		 */
		
		String mno = request.getParameter("mno");
		String txt = request.getParameter("txt");
		String status = request.getParameter("dtm");

		_log.warn(status, mno +" "+ txt +" "+ status, UConsts.ERRCODE_PTHD_SMSSVC_FAIL);
		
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