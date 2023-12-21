package umh.dao.hibernate;

import java.util.ArrayList;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Property;
import org.hibernate.transform.AliasToBeanResultTransformer;

import umh.common.dao.hibernate.GenericHibernateDao;
import umh.common.dao.hibernate.ResultList;
import umh.dao.entity.FailureCode;
import umh.dao.vo.FailureCodeVO;

public class FailureCodeDao extends GenericHibernateDao 
{
	public Class getPersistentClass()
	{
		return FailureCode.class;
	}
	
	public ResultList findByExample(FailureCodeVO failureCode, String sortBy, String sortDir, int start, int limit)
	{
		Criteria criteria = getSession().createCriteria(FailureCode.class);

		if (!StringUtils.isEmpty(failureCode.getFailurecode()))
		{
			criteria.add( Expression.eq("this.failurecode", failureCode.getFailurecode()) );
		}

		if (!StringUtils.isEmpty(failureCode.getOrgid()))
		{
			criteria.add( Expression.eq("this.orgid", failureCode.getOrgid()) );
		}

		if (!StringUtils.isEmpty(failureCode.getSiteid()))
		{
			criteria.add( Expression.eq("this.siteid", failureCode.getSiteid()) );
		}

		if (!StringUtils.isEmpty(failureCode.getEqptFault()))
		{
			criteria.add( Expression.eq("this.eqptFault", failureCode.getEqptFault()) );
		}

		ResultList rs = new ResultList();
		
		criteria.setProjection(Projections.rowCount());
		long total = (criteria.uniqueResult() != null) ? ((Integer)criteria.uniqueResult()).longValue() : 0;
		rs.setTotal(total);

		if (total > 0)
		{
			criteria.setProjection(null);
			criteria.setResultTransformer(Criteria.ROOT_ENTITY);

			criteria.setProjection( Projections.projectionList()
					.add( Property.forName("failurecode").as("failurecode") )
					.add( Property.forName("description").as("description") )
					.add( Property.forName("orgid").as("orgid") )
					.add( Property.forName("siteid").as("siteid") )
					.add( Property.forName("eqptFault").as("eqptFault") )
			)
			.setResultTransformer( new AliasToBeanResultTransformer(FailureCodeVO.class));

			if (StringUtils.isNotEmpty(sortBy)) 
			{
				if ("ASC".equalsIgnoreCase(sortDir)) 
				{
					criteria.addOrder(Order.asc(sortBy));
				} else {
					criteria.addOrder(Order.desc(sortBy));
				}
			}
			else
			{
				criteria.addOrder( Order.asc("failurecode") );
			}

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
