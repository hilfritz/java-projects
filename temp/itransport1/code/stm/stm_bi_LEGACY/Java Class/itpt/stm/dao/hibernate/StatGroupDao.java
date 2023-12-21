package itpt.stm.dao.hibernate;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.List;
import java.util.StringTokenizer;


import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;

import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.dao.entity.StatGroup;
import itpt.stm.dao.vo.StatGroupVO;

public class StatGroupDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(StatGroupDao.class);

	public Class getPersistentClass()
	{
		return StatGroup.class;
	}

	public StatGroup findByPK(Long id, boolean lock) throws HibernateException
	{
		return (StatGroup) findById(id, lock);
	}

	/**
	 * Find by group name
	 */
	public StatGroup findByGroupName(String groupName) throws HibernateException
	{
		Criteria criteria =  getSession().createCriteria(getPersistentClass());

		if (!StringUtils.isEmpty(groupName))
		{
			criteria.add( Restrictions.ilike("this.groupName", groupName) );

			return (StatGroup) criteria.uniqueResult();
		}

		return null;
	}

	/**
	 * Get next sequence number from DBO.STATGROUP_SEQ
	 */
	public Long getNextSequence()
	{
		long sequence = 0;

		String sql = "SELECT DBO.STATGROUP_SEQ.nextval FROM dual";
		Query query = getSession().createSQLQuery(sql);
		
		BigDecimal result = (BigDecimal) query.uniqueResult();
		if (result != null)
		{
			sequence = result.longValue();
		}
		return new Long(sequence);
	}

	public void deleteGroup(Long id) throws HibernateException
	{
		StatGroup statGroup = (StatGroup) this.findById(id, false);
		if (statGroup != null)
		{
			super.makeTransient(statGroup);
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
			if (!fields[i].getType().isPrimitive() && !fields[i].getType().isInterface())
			{
				projectionList.add(Projections.property(fields[i].getName()).as(fields[i].getName()));
			}
		}
		criteria.setProjection( projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(StatGroupVO.class));
		criteria.addOrder(Order.asc("groupName"));

		List list = criteria.list();
		resultList.setTotal(list.size());
		resultList.setResults(list);
	
		return resultList;
	}

	public ResultList displayGroups(int page, int rowPerPages, String[] orderBy)
	{
		logger.trace("Entering displayGroups..");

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
			if (!fields[i].getType().isPrimitive() && !fields[i].getType().isInterface())
			{
				projectionList.add(Projections.property(fields[i].getName()).as(fields[i].getName()));
			}
		}
		criteria.setProjection( projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(StatGroupVO.class));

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
			criteria.addOrder(Order.asc("groupName"));
		}

		resultList.setResults( criteria.list() );

		return resultList;
	}
}
