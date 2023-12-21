package umh.dao.hibernate;

import java.lang.reflect.Field;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.transform.AliasToBeanResultTransformer;

import umh.common.dao.hibernate.GenericHibernateDao;
import umh.dao.entity.WorkPriority;
import umh.dao.entity.WorkPriorityPK;
import umh.dao.vo.WorkPriorityVO;

public class WorkPriorityDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(WorkPriorityDao.class);

	public Class getPersistentClass()
	{
		return WorkPriority.class;
	}
	
	public String findPriorityDesc(WorkPriorityPK workPriorityPK)
	{
		logger.debug("Entering findPriorityDesc..");

		//delete all the session that already inactive for one hour ago
		String sql = "SELECT prrtyDesc FROM umh.dao.entity.WorkPriority WHERE compId.siteid = :siteid and compId.orgid = :orgid and compId.priority = :priority";
		Query query = getSession().createQuery(sql)
		.setString("siteid", workPriorityPK.getSiteid())
		.setString("orgid", workPriorityPK.getOrgid())
		.setInteger("priority", workPriorityPK.getPriority().intValue());

		String result = (String) query.uniqueResult();
		
		logger.debug("result = "+result);

		return result;
	}

	public WorkPriorityVO findById(WorkPriorityPK workPriorityPK)
	{
		Criteria criteria = getSession().createCriteria(WorkPriority.class);

		ProjectionList projectionList = Projections.projectionList();
		
		projectionList.add(Projections.property("this.compId.siteid").as("siteid"));
		projectionList.add(Projections.property("this.compId.orgid").as("orgid"));
		projectionList.add(Projections.property("this.compId.priority").as("priority"));

		Field[] fields = WorkPriority.class.getDeclaredFields();
		for (int i = 0; i < fields.length; i++)
		{
			if (!fields[i].getType().isPrimitive() && !"umh.dao.entity.WorkPriorityPK".equalsIgnoreCase(fields[i].getType().getName()))
			{
				projectionList.add(Projections.property(fields[i].getName()).as(fields[i].getName()));
			}
		}

		criteria.setProjection(null);
		criteria.setProjection( Projections.distinct( projectionList ) );	

		criteria.add( Expression.eq("this.compId.siteid", workPriorityPK.getSiteid()) );
		criteria.add( Expression.eq("this.compId.orgid", workPriorityPK.getOrgid()) );
		criteria.add( Expression.eq("this.compId.priority", workPriorityPK.getPriority()) );

		criteria.setResultTransformer( new AliasToBeanResultTransformer(WorkPriorityVO.class));

		return (WorkPriorityVO) criteria.uniqueResult();
	}
}
