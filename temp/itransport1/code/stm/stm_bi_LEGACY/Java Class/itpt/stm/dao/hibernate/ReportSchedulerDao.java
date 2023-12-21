package itpt.stm.dao.hibernate;

import java.sql.SQLException;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.jdbc.Work;

import itpt.stm.commons.dao.hibernate.GenericHibernateDao;

public class ReportSchedulerDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(ReportSchedulerDao.class);

	public Class getPersistentClass()
	{
		return null;
	}

    public void jdbcExecute(Work work) throws SQLException
    {
    	getSession().doWork(work);
    }
}
