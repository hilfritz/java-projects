package itransport.oim.intf.umh.servlets;

import itransport.oim.intf.umh.UConsts;
import itransport.oim.intf.umh.ULocator;
import itransport.oim.intf.umh.ULogger;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import winstone.WinstoneResponse;

public class ReceiveSmsServlet extends HttpServlet {

	private static final long serialVersionUID = 2049644535114173401L;

	private ULocator _locator = ULocator.getInstance();

	private static ULogger _log = ULogger.getLogger(ReceiveSmsServlet.class);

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
		
		String mno = request.getParameter("mno");
		String reply = request.getParameter("txt");
		String dtm = request.getParameter("dtm");

		_log.info("", dtm + " " + mno + " " + reply,
				UConsts.ERRCODE_EVENTTASKMGR_SMSREPLY_START);

		if (reply == null || reply.trim().isEmpty()) {
			_log.warn("Empty SMS received", dtm + " " + mno + " " + reply,
					UConsts.ERRCODE_EVENTTASKMGR_SMSREPLY_FAIL);
			throw new ServletException("Empty SMS received");
		}

		// Date Format : 02/06/10 14:19:18
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

		Date date = null;
		try {
			date = sdf.parse(dtm);
		} catch (Exception pe) {
			_log.exception(pe);
			date = new Date();
		}

		// populate the smsRecv structure corresponding to this SMS
		itransport.oim.intf.umh.corba.SMSRecv smsRecv = new itransport.oim.intf.umh.corba.SMSRecv();
		smsRecv.Msg = reply;
		smsRecv.RecvDateTime = date.getTime();

		// put smsRecv structure into send buffer
		try {
			_locator.bufferManager.getDBBufferOutSMS().put(smsRecv);
			_log.info("", dtm + " " + mno + " " + reply,
					UConsts.ERRCODE_EVENTTASKMGR_SMSREPLY_DONE);
		} catch (SQLException ex1) {
			_log.warn(ex1.toString(), dtm + " " + mno + " " + reply,
					UConsts.ERRCODE_EVENTTASKMGR_SMSREPLY_FAIL, ex1);
			throw new ServletException(ex1);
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