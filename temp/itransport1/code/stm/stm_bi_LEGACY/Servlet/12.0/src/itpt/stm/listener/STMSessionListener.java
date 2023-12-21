package itpt.stm.listener;

import itpt.stm.dao.DaoFactory;
import itpt.stm.dao.hibernate.LoginDao;

import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class STMSessionListener implements HttpSessionListener{

	private static Log logger = LogFactory.getLog(STMSessionListener.class);
	private static String oldSessionID = null;
	
	/*Gets the old session id*/
	public void sessionCreated(HttpSessionEvent arg0) {
		HttpSession session = arg0.getSession();
		oldSessionID = session.getId();
	}

	/*Destroys the old session id when browser is closed and create new session id for the user*/
	public void sessionDestroyed(HttpSessionEvent arg0) {
		
		HttpSession session = arg0.getSession();
		DaoFactory factory = DaoFactory.getInstance();
		
		LoginDao loginDao = factory.getLoginDao();
		loginDao.updateSessionID(session.getId());
		
		logger.debug("HttpSession Destroyed ID: "+oldSessionID);
		logger.debug("HttpSession Create ID: "+session.getId());
	}
	
}
