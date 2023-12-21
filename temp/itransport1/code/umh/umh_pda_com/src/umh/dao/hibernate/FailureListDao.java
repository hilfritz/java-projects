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
import umh.dao.entity.FailureList;
import umh.dao.vo.FailureListVO;

public class FailureListDao extends GenericHibernateDao 
{
	public Class getPersistentClass()
	{
		return FailureList.class;
	}
	
	public ResultList findByExample(FailureListVO failureList, String sortBy, String sortDir, int start, int limit)
	{
		Criteria criteria = getSession().createCriteria(FailureList.class);

		if (!StringUtils.isEmpty(failureList.getFailurecode()))
		{
			criteria.add( Expression.eq("this.failurecode", failureList.getFailurecode()) );
		}

		if (failureList.getParent() != null)
		{
			criteria.add( Expression.eq("this.parent", failureList.getParent()) );
		}

		if (failureList.getFailurelist() != null)
		{
			criteria.add( Expression.eq("this.failurelist", failureList.getFailurelist()) );
		}

		if (!StringUtils.isEmpty(failureList.getType()))
		{
			criteria.add( Expression.eq("this.type", failureList.getType()) );
		}

		if (!StringUtils.isEmpty(failureList.getOrgid()))
		{
			criteria.add( Expression.eq("this.orgid", failureList.getOrgid()) );
		}

		if (!StringUtils.isEmpty(failureList.getSiteid()))
		{
			criteria.add( Expression.eq("this.siteid", failureList.getSiteid()) );
		}

		if (!StringUtils.isEmpty(failureList.getEqptFault()))
		{
			criteria.add( Expression.eq("this.eqptFault", failureList.getEqptFault()) );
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
					.add( Property.forName("failurelist").as("failurelist") )
					.add( Property.forName("type").as("type") )
					.add( Property.forName("orgid").as("orgid") )
					.add( Property.forName("siteid").as("siteid") )
					.add( Property.forName("eqptFault").as("eqptFault") )
			)
			.setResultTransformer( new AliasToBeanResultTransformer(FailureListVO.class));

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
	
	public ResultList findFailureCodeByParent(String siteId, String failureCode, String type, Long parent, boolean isRoot, 
			                                  String sortBy, String sortDir, int start, int limit)
	{
		Criteria criteria = getSession().createCriteria(FailureList.class);

		if (!StringUtils.isEmpty(siteId))
		{
			criteria.add( Expression.eq("this.siteid", siteId) );
		}

		if (!StringUtils.isEmpty(failureCode))
		{
			criteria.add( Expression.eq("this.failurecode", failureCode) );
		}

		if (parent != null)
		{
			criteria.add( Expression.eq("this.parent", parent) );
		}
		else if (isRoot)
		{
			criteria.add( Expression.isNull("this.parent") );
		}

		if (!StringUtils.isEmpty(type))
		{
			criteria.add( Expression.eq("this.type", type) );
		}
		else if (isRoot)
		{
			criteria.add( Expression.isNull("this.type") );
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
					.add( Property.forName("failurelist").as("failurelist") )
					.add( Property.forName("failurecode").as("failurecode") )
					.add( Property.forName("parent").as("parent") )
					.add( Property.forName("type").as("type") )
					.add( Property.forName("orgid").as("orgid") )
					.add( Property.forName("siteid").as("siteid") )
			)
			.setResultTransformer( new AliasToBeanResultTransformer(FailureListVO.class));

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
