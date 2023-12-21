package itpt.stm.dao.hibernate;

import java.lang.reflect.Field;
import java.util.List;
import java.util.StringTokenizer;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.transform.Transformers;

import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.dao.entity.StatReportType;
import itpt.stm.dao.vo.StatReportTypeVO;

public class StatReportTypeDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(StatReportTypeDao.class);

	public Class getPersistentClass()
	{
		return StatReportType.class;
	}

	public StatReportType findByPK(Long id, boolean lock) throws HibernateException
	{
		return (StatReportType) findById(id, lock);
	}

	public void deleteReportType(Long id) throws HibernateException
	{
		StatReportType statReportType = (StatReportType) this.findById(id, false);
		if (statReportType != null)
		{
			super.makeTransient(statReportType);
		}
	}

	public ResultList listAll()
	{
		logger.trace("Entering listAll..");

		ResultList resultList = new ResultList();
		Criteria criteria =  getSession().createCriteria(getPersistentClass());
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
		criteria.setResultTransformer(Transformers.aliasToBean(StatReportTypeVO.class));
		criteria.addOrder(Order.asc("reportTypeId"));

		List list = criteria.list();
		resultList.setTotal(list.size());
		resultList.setResults(list);
	
		return resultList;
	}
	
	public ResultList displayReportTypes(int page, int rowPerPages, String[] orderBy)
	{
		logger.trace("Entering displayReportTypes..");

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
		criteria.setResultTransformer(Transformers.aliasToBean(StatReportTypeVO.class));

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
			criteria.addOrder(Order.asc("reportTypeId"));
		}

		resultList.setResults( criteria.list() );

		return resultList;
	}
}
