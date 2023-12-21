package itpt.stm.dao.hibernate;

import java.lang.reflect.Field;
import java.util.StringTokenizer;


import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;

import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.dao.entity.StatAdminFunc;
import itpt.stm.dao.vo.StatAdminFuncVO;

public class StatAdminFuncDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(StatAdminFuncDao.class);

	public Class getPersistentClass()
	{
		return StatAdminFunc.class;
	}

	public StatAdminFunc findByPK(Long id, boolean lock) throws HibernateException
	{
		return (StatAdminFunc) findById(id, lock);
	}

	/**
	 * Find by function name
	 */
	public StatAdminFunc findByFunctionName(String functionName) throws HibernateException
	{
		Criteria criteria =  getSession().createCriteria(getPersistentClass());

		if (!StringUtils.isEmpty(functionName))
		{
			criteria.add( Restrictions.ilike("this.funcName", functionName.trim()) );

			return (StatAdminFunc) criteria.uniqueResult();
		}

		return null;
	}

	public ResultList listAll() throws HibernateException
	{
		ResultList resultList =  new ResultList();

		getSession().enableFilter("myFilter");
		Criteria criteria =  getSession().createCriteria(getPersistentClass());
		criteria.setProjection(Projections.rowCount());
		long totalRows = ((Long)criteria.uniqueResult()).longValue();
		resultList.setTotal(totalRows);

		criteria.setProjection(null);
		ProjectionList projectionList = Projections.projectionList();
		Field[] fields = getPersistentClass().getDeclaredFields();
		for (int i = 0; i < fields.length; i++)
		{
			if (!fields[i].getType().isPrimitive())
			{
				projectionList.add(Projections.property(fields[i].getName()).as(fields[i].getName()));
			}
		}
		criteria.setProjection( projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(StatAdminFuncVO.class));
		criteria.addOrder(Order.asc("funcName"));
		resultList.setResults( criteria.list() );

		return resultList;
	}

	public void deleteFunction(Long id) throws HibernateException
	{
		StatAdminFunc statAdminFunc = (StatAdminFunc) this.findById(id, false);
		if (statAdminFunc != null)
		{
			super.makeTransient(statAdminFunc);
		}
	}

	public ResultList displayFunctions(int page, int rowPerPages, String[] orderBy)
	{
		logger.trace("Entering displayFunctions..");

		ResultList resultList = new ResultList();

		Criteria criteria =  getSession().createCriteria(getPersistentClass());
		criteria.setProjection(Projections.rowCount());
		long totalRows = ((Long)criteria.uniqueResult()).longValue();
		resultList.setTotal(totalRows);

		criteria.setProjection(null);
		ProjectionList projectionList = Projections.projectionList();
		Field[] fields = getPersistentClass().getDeclaredFields();
		for (int i = 0; i < fields.length; i++)
		{
			if (!fields[i].getType().isPrimitive())
			{
				projectionList.add(Projections.property(fields[i].getName()).as(fields[i].getName()));
			}
		}
		criteria.setProjection( projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(StatAdminFuncVO.class));

		if (page > 0 && rowPerPages > 0)
		{
			//starts from zero (0)
			int firstResult = ((page-1)*rowPerPages);
			if (firstResult >= totalRows)
			{
				--page;
				firstResult = ((page-1)*rowPerPages);
			}
			criteria.setFirstResult( firstResult );
			criteria.setFetchSize(rowPerPages);
			criteria.setMaxResults(rowPerPages);
		}

		if (orderBy != null)
		{
			for(int i = 0; i < orderBy.length; i++)
			{
				String sortBy = "";
				String sortDir = "ASC";
				StringTokenizer st = new StringTokenizer(orderBy[i], " ");
				if (st.hasMoreTokens())
				{
					sortBy = st.nextToken();
				}

				if (st.hasMoreTokens())
				{
					sortDir = st.nextToken();
				}

				if ("ASC".equalsIgnoreCase(sortDir))
				{
					criteria.addOrder(Order.asc(sortBy));
				}
				else
				{
					criteria.addOrder(Order.desc(sortBy));
				}
			}
		}
		else
		{
			criteria.addOrder(Order.asc("funcName"));
		}

		resultList.setResults( criteria.list() );

		return resultList;
	}
}
