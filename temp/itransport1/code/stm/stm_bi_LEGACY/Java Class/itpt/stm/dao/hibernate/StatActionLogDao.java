package itpt.stm.dao.hibernate;

import java.text.MessageFormat;
import java.util.Date;
import java.util.ResourceBundle;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;

import itpt.stm.audit.AuditTarget;
import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.dao.entity.StatActionLog;
import itpt.stm.dao.entity.StatActionLogPK;


public class StatActionLogDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(StatActionLogDao.class);

	public Class getPersistentClass()
	{
		return StatActionLog.class;
	}

	public StatActionLog findByUserId(String userid, boolean lock) throws HibernateException
	{
		return (StatActionLog) findById(userid, lock);
	}

	public void recordAuditTrail(Long userId, String description)
	{
		StatActionLog statActionLog = new StatActionLog();
		
		StatActionLogPK statActionLogPK = new StatActionLogPK();
		
		statActionLogPK.setUserId(userId);
		
		statActionLogPK.setActionTime(new Date());
		
		statActionLog.setStatActionLogPK(statActionLogPK);

		description = (description != null && description.length() > 50) ? description.substring(0, 50) : description; 
		statActionLog.setActionDetail(description);
		
		createPersistent(statActionLog);
	}

	public void recordAuditTrail(Long userId, ResourceBundle resourceBundle, AuditTarget auditTarget)
	{
		String description = "";
		
		if (StringUtils.isEmpty(resourceBundle.getString(auditTarget.getKey())))
		{
			description = auditTarget.getDefaultValue();
		}
		else
		{
			description = resourceBundle.getString(auditTarget.getKey());
			description = MessageFormat.format(description, auditTarget.getArguments());
		}

		recordAuditTrail(userId, description);
	}
}
