package umh.dao.hibernate;

import java.util.ArrayList;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Property;
import org.hibernate.transform.AliasToBeanResultTransformer;

import umh.common.dao.hibernate.GenericHibernateDao;
import umh.common.dao.hibernate.ResultList;
import umh.dao.entity.SiteUser;
import umh.dao.vo.SiteUserVO;

public class SiteUserDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(SiteUserDao.class);

	public Class getPersistentClass()
	{
		return SiteUser.class;
	}
	
	/**
	 * Search SiteUser
	 */
	public ResultList findByUser(String username, String sortBy, String sortDir, int start, int limit )
	{
		Criteria criteria = getSession().createCriteria(SiteUser.class);
		criteria.createAlias("site", "site");

		//site must be active
		criteria.add( Expression.eq("site.disabled", "N") );

		if (!StringUtils.isEmpty(username))
		{
			criteria.add( Expression.ilike("this.username", "%"+username.toLowerCase()+"%") );
		}

		ResultList rs = new ResultList();

		criteria.setProjection(Projections.rowCount());
		Object uniqueResult = criteria.uniqueResult();
		long total = (uniqueResult != null) ? ((Integer)uniqueResult).longValue() : 0;
		rs.setTotal(total);

		if (total > 0)
		{
			criteria.setProjection(null);
			criteria.setResultTransformer(Criteria.ROOT_ENTITY);

			criteria.setProjection( Projections.projectionList()
					.add( Property.forName("site.siteid").as("siteid") )
					.add( Property.forName("username").as("username") )
					.add( Property.forName("orgid").as("orgid") )
					.add( Property.forName("laborcode").as("laborcode") )
			)
			.setResultTransformer( new AliasToBeanResultTransformer(SiteUserVO.class));

			if (StringUtils.isNotEmpty(sortBy)) 
			{
				if ("ASC".equalsIgnoreCase(sortDir)) 
				{
					criteria.addOrder(Order.asc(sortBy));
				} else {
					criteria.addOrder(Order.desc(sortBy));
				}
			}

			criteria.addOrder( Order.desc("username") );

			if (limit > 0) 
	        {
				criteria.setFirstResult(start);
				criteria.setMaxResults(limit);
	        }

			rs.setResults(criteria.list());
		}
		else
		{
			rs.setResults(new ArrayList());
		}
		
		return rs;
	}
}
