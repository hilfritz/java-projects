package umh.dao.hibernate;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;
import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.transform.AliasToBeanResultTransformer;

import umh.common.dao.hibernate.GenericHibernateDao;
import umh.common.dao.hibernate.ResultList;
import umh.dao.entity.Equipment;
import umh.dao.entity.EquipmentXS;
import umh.dao.vo.EquipmentVO;

public class EquipmentDao extends GenericHibernateDao 
{
	public Class getPersistentClass()
	{
		return Equipment.class;
	}

	public ResultList findListByExample(EquipmentVO equipmentVO, List certainFields, String sortBy, String sortDir, int start, int limit)
	{
		Criteria criteria = getSession().createCriteria(EquipmentXS.class);

		if (!StringUtils.isEmpty(equipmentVO.getEqnum()))
		{
			criteria.add( Expression.eq("this.eqnum", equipmentVO.getEqnum()) );
		}

		if (!StringUtils.isEmpty(equipmentVO.getSiteid()))
		{
			criteria.add( Expression.eq("this.siteid", equipmentVO.getSiteid()) );
			criteria.add( Expression.isNotNull("this.failurecode") );
		}
		
		if (!StringUtils.isEmpty(equipmentVO.getOrgid()))
		{
			criteria.add( Expression.eq("this.orgid", equipmentVO.getOrgid()) );
		}

		ResultList rs = new ResultList();

		String rowDistinct = (certainFields != null && certainFields.size() > 0) ? (String) certainFields.get(0) : "this.eqnum";
		criteria.setProjection(Projections.distinct(Projections.countDistinct(rowDistinct)));
		long total = (criteria.uniqueResult() != null) ? ((Integer)criteria.uniqueResult()).longValue() : 0;
		rs.setTotal(total);

		if (total > 0)
		{
			criteria.setProjection(null);
			criteria.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
			
			ProjectionList projectionList = Projections.projectionList();
			Field[] fields = EquipmentXS.class.getDeclaredFields();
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
			criteria.setResultTransformer( new AliasToBeanResultTransformer(EquipmentVO.class));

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
				criteria.addOrder( Order.asc("eqnum") );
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
