package itpt.stm;


import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import itpt.stm.commons.STMSession;
import itpt.stm.commons.dao.hibernate.HibernateUtil;
import itpt.stm.constants.StaticConstant;
import itpt.stm.dao.vo.StatUserVO;

public class GenericServlet extends HttpServlet 
{
	protected void setCredential(HttpServletRequest request)
	{
		HttpSession session = request.getSession(false);
		if (session != null)
		{
		   STMSession stmSession = (STMSession) session.getAttribute(StaticConstant.STMSession);
		   if (stmSession != null)
		   {
			  StatUserVO statUserVO = stmSession.getUser();
			  if (statUserVO != null)
			  {
				  HibernateUtil.userName = statUserVO.getUsername();
			  }
		   }
		}
	}

	protected void setCredential(String username)
	{
		HibernateUtil.userName = username;
	}
}
