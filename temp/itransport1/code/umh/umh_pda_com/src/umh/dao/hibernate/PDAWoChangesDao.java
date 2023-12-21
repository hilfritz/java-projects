package umh.dao.hibernate;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.transform.AliasToBeanResultTransformer;

import umh.common.dao.hibernate.GenericHibernateDao;
import umh.common.dao.hibernate.ResultList;
import umh.dao.entity.PDAWoChanges;
import umh.dao.vo.PDAWoChangesVO;

public class PDAWoChangesDao extends GenericHibernateDao 
{
	public Class getPersistentClass()
	{
		return PDAWoChanges.class;
	}

	/**
	 * Find all the records that have not been sync to the MAXIMO database
	 * 
	 * @param certainFields   - the fields need to be retrieved
	 * @param sortBy
	 * @param sortDir
	 * @param start
	 * @param limit
	 * @return ResultList object
	 */
	public ResultList findAllByUnsyncRecord(List certainFields, String sortBy, String sortDir, int start, int limit)
	{
		Criteria criteria = getSession().createCriteria(PDAWoChanges.class);

		criteria.add( Expression.or(Expression.isNull("this.syncFlag"), Expression.eq("this.syncFlag", "N")) );

		ResultList rs = new ResultList();

		String rowDistinct = (certainFields != null && certainFields.size() > 0) ? (String) certainFields.get(0) : "this.id";
		criteria.setProjection(Projections.distinct(Projections.countDistinct(rowDistinct)));
		Object countResult = criteria.uniqueResult();
		long total = (countResult != null) ? ((Integer)countResult).longValue() : 0;
		rs.setTotal(total);

		if (total > 0)
		{
			criteria.setProjection(null);
			criteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
			
			ProjectionList projectionList = Projections.projectionList();
			Field[] fields = PDAWoChanges.class.getDeclaredFields();
			for (int i = 0; i < fields.length; i++)
			{
				if (!fields[i].getType().isPrimitive())
				{
					if (certainFields != null)
					{
						if (certainFields.contains(fields[i].getName()))
						{
							projectionList.add(Projections.property(fields[i].getName()).as(fields[i].getName()));
						}
					}
					else
					{
						projectionList.add(Projections.property(fields[i].getName()).as(fields[i].getName()));
					}
				}
			}

			criteria.setProjection( Projections.distinct( projectionList ) );
			criteria.setResultTransformer( new AliasToBeanResultTransformer(PDAWoChangesVO.class));
			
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
				criteria.addOrder( Order.asc("this.id") );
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
