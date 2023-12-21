package umh.dao.hibernate;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import umh.common.dao.hibernate.GenericHibernateDao;
import umh.common.dao.hibernate.ResultList;
import umh.constants.WorkType;
import umh.dao.entity.Workorder;
import umh.dao.vo.InterfaceVO;

public class WorkorderDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(WorkorderDao.class);

	public Class getPersistentClass()
	{
		return Workorder.class;
	}

	/**
	 * Search Workorder and return list of brief Workorder
	 */
	/*public ResultList searchWOMessageQuery(String woType, String equipmentId, String wonum, Double taskId, String rfid, boolean isTLS,
			                               List certainFields, String sortBy, String sortDir, int start, int limit )
	{
		StringBuffer sqlCountQuery = new StringBuffer();

		StringBuffer sqlFieldsQuery = new StringBuffer();
		sqlFieldsQuery.append("SELECT w.wonum, e.eqnum, w.eqptTyp, w.faultDetectDt, w.reportdate, w.taskid, w.parent " );
		
		StringBuffer sqlQuery = new StringBuffer();
		sqlQuery.append("from workorder as w ");
		sqlQuery.append("left outer join equipment as e ");
		sqlQuery.append("left outer join location as l ");
		sqlQuery.append("where w.eqnum = e.eqnum " );
		sqlQuery.append("and w.location = l.location " );
		sqlQuery.append("and w.status in ('APPR', 'ACK', 'INPRG', 'WEOT', 'EOT', 'RJEOT', 'REJECT')");
		
		if (!StringUtils.isEmpty(woType))
		{
			sqlQuery.append("and w.worktype = '"+woType+"'");
		}
		if (!StringUtils.isEmpty(equipmentId))
		{
			sqlQuery.append("and e.eqnum = '"+equipmentId+"'");
		}
		if (!StringUtils.isEmpty(rfid))
		{
			if (!isTLS)
			{
				sqlQuery.append("and e.eqptrfid = '"+rfid+"'");
			}
			else if (isTLS)
			{
				sqlQuery.append("and l.locrfid = '"+rfid+"'");
			}
		}
		if (!StringUtils.isEmpty(wonum))
		{
			sqlQuery.append("and w.wonum = '"+wonum+"'");
		}
		if (taskId != null)
		{
			sqlQuery.append("w.taskid = "+taskId+" ");
		}

		ResultList rs = new ResultList();

		String rowDistinct = (certainFields != null && certainFields.size() > 0) ? (String) certainFields.get(0) : "this.wonum";
		sqlCountQuery.append("SELECT COUNT(distinct :rowDistinct) ");
		sqlCountQuery.append(sqlQuery.toString());

		Query countQuery = getSession().createQuery( sqlCountQuery.toString() );
		countQuery.setString("rowDistinct", rowDistinct);
		if (!StringUtils.isEmpty(woType))
		{
			countQuery.setString("woType", woType);
		}
		if (!StringUtils.isEmpty(equipmentId))
		{
			countQuery.setString("equipmentId", equipmentId);
		}
		if (!StringUtils.isEmpty(rfid))
		{
			countQuery.setString("rfid", rfid);
		}
		if (!StringUtils.isEmpty(wonum))
		{
			countQuery.setString("wonum", wonum);
		}
		if (taskId != null)
		{
			countQuery.setDouble("taskId", taskId.doubleValue());
		}
		
		Object uniqueResult = countQuery.uniqueResult();
		long total = (uniqueResult != null) ? ((Integer)uniqueResult).longValue() : 0;
		rs.setTotal(total);

		if (total > 0)
		{
			sqlFieldsQuery.append( sqlQuery.toString() );
			Query query = getSession().createSQLQuery( sqlFieldsQuery.toString() );
			
			criteria.setProjection( Projections.projectionList()
					.add( Property.forName("wonum").as("wonum") )
					.add( Property.forName("equipment.eqnum").as("eqnum") )
					.add( Property.forName("eqptTyp").as("eqptTyp") )
					.add( Property.forName("faultDetectDt").as("faultDetectDt") )
					.add( Property.forName("reportdate").as("reportdate") )
					.add( Property.forName("taskid").as("taskid") )
					.add( Property.forName("parent").as("parent") )
			)
			.setResultTransformer( new AliasToBeanResultTransformer(CMWorkorderVO.class));

			if (StringUtils.isNotEmpty(sortBy)) 
			{
				if ("ASC".equalsIgnoreCase(sortDir)) 
				{
					criteria.addOrder(Order.asc(sortBy));
				} else {
					criteria.addOrder(Order.desc(sortBy));
				}
			}

			criteria.addOrder( Order.desc("notifyDt") );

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
	}*/

	/**
	 * Search Workorder and return list of brief Workorder
	 */
	public ResultList searchWOMessage(String woType, String equipmentId, String wonum, Double taskId, String rfid, boolean isTLS, 
			                          String username, String groupAdminName, 
			                          List certainFields, String sortBy, String sortDir, int start, int limit )
	{
		logger.debug("Entering searchWOMessage - woType["+woType+"]");

		Query query = null;
		ResultList rs = new ResultList();

		if (!StringUtils.isEmpty(wonum) && StringUtils.isEmpty(equipmentId) && StringUtils.isEmpty(rfid))
		{
			if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(woType))
			{
				query = getSession().getNamedQuery("searchTotalCMWOByWonum");
			}
			else
			{
				query = getSession().getNamedQuery("searchTotalPMWOByWonum");
			}
		}
		else if (StringUtils.isEmpty(wonum) && !StringUtils.isEmpty(equipmentId) && StringUtils.isEmpty(rfid))
		{
			if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(woType))
			{
				query = getSession().getNamedQuery("searchTotalCMWOByEqnum");
			}
			else
			{
				query = getSession().getNamedQuery("searchTotalPMWOByEqnum");
			}
		}
		else if (StringUtils.isEmpty(wonum) && StringUtils.isEmpty(equipmentId) && !StringUtils.isEmpty(rfid))
		{
			if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(woType))
			{
				query = getSession().getNamedQuery("searchTotalCMWOByRfid");
			}
			else
			{
				query = getSession().getNamedQuery("searchTotalPMWOByRfid");
			}
		}
		else
		{
			if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(woType))
			{
				query = getSession().getNamedQuery("searchTotalCMWOByAll");
			}
			else
			{
				query = getSession().getNamedQuery("searchTotalPMWOByAll");
			}

			if (StringUtils.isEmpty(rfid))
			{
				rfid = "%";
			}
		}

		if (!StringUtils.isEmpty(wonum))
		{
			query.setString("wonum", wonum);
		}
		if (!StringUtils.isEmpty(equipmentId))
		{
			query.setString("eqnum", equipmentId);
		}
		if (!StringUtils.isEmpty(rfid))
		{
			query.setString("rfid", rfid);
		}
		query.setString("worktype", woType);
		query.setString("username", username);
		query.setString("grpadminname", groupAdminName);

		Object uniqueResult = query.uniqueResult();
		long total = (uniqueResult != null) ? ((Long)uniqueResult).longValue() : 0;
		rs.setTotal(total);

		if (!StringUtils.isEmpty(wonum) && StringUtils.isEmpty(equipmentId) && StringUtils.isEmpty(rfid))
		{
			if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(woType))
			{
				query = getSession().getNamedQuery("searchCMWOByWonum");
			}
			else
			{
				query = getSession().getNamedQuery("searchPMWOByWonum");
			}
		}
		else if (StringUtils.isEmpty(wonum) && !StringUtils.isEmpty(equipmentId) && StringUtils.isEmpty(rfid))
		{
			if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(woType))
			{
				query = getSession().getNamedQuery("searchCMWOByEqnum");
			}
			else
			{
				query = getSession().getNamedQuery("searchPMWOByEqnum");
			}
		}
		else if (StringUtils.isEmpty(wonum) && StringUtils.isEmpty(equipmentId) && !StringUtils.isEmpty(rfid))
		{
			if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(woType))
			{
				query = getSession().getNamedQuery("searchCMWOByRfid");
			}
			else
			{
				query = getSession().getNamedQuery("searchPMWOByRfid");
			}
		}
		else
		{
			if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(woType))
			{
				query = getSession().getNamedQuery("searchCMWOByAll");
			}
			else
			{
				query = getSession().getNamedQuery("searchPMWOByAll");
			}

			if (StringUtils.isEmpty(rfid))
			{
				rfid = "%";
			}
		}

		if (!StringUtils.isEmpty(wonum))
		{
			query.setString("wonum", wonum);
		}
		if (!StringUtils.isEmpty(equipmentId))
		{
			query.setString("eqnum", equipmentId);
		}
		if (!StringUtils.isEmpty(rfid))
		{
			query.setString("rfid", rfid);
		}
		query.setString("worktype", woType);
		query.setString("username", username);
		query.setString("grpadminname", groupAdminName);

		if (limit > 0) 
        {
			query.setFirstResult(start);
			query.setMaxResults(limit);
        }

		List list = query.list();
		if (list != null && list.size() > 0)
		{
			rs.setResults(list);
		}
		else
		{
			rs.setResults(new ArrayList());
		}

		return rs;

		/*Criteria criteria = getSession().createCriteria(Workorder.class);
		if (!isTLS)
		{
			criteria.createAlias("equipment", "equipment");
		}
		criteria.setFetchMode("equipment", FetchMode.JOIN);
		criteria.createAlias("location", "location");
		criteria.setFetchMode("location", FetchMode.JOIN);

		criteria.add( Expression.in("status", new String[] {"APPR", "ACK", "INPRG", "WEOT", "EOT", "RJEOT", "REJECT"}) );

		if (!StringUtils.isEmpty(woType))
		{
			criteria.add( Expression.eq("this.worktype", woType) );
			
			if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(woType))
			{
				criteria.add( Expression.isNull("this.parent") );
			}
			else
			{
				criteria.add( Expression.isNotNull("this.parent") );
			}
		}	
		if (!StringUtils.isEmpty(equipmentId))
		{
			criteria.add( Expression.eq("equipment.eqnum", equipmentId) );
		}
		if (!StringUtils.isEmpty(rfid))
		{
			//if (!isTLS)
			//{
				criteria.add( Expression.or(Restrictions.eq("equipment.eqptrfid", rfid), 
						         Expression.and(Expression.eq("location.locrfid", rfid), Expression.eq("location.locationsPK.siteid", "TLS"))));
			//}
			//else if (isTLS)
			//{
			//	criteria.add( Expression.and(Expression.eq("location.locrfid", rfid), Expression.eq("location.siteid", "TLS")) );
			//}
		}
		if (!StringUtils.isEmpty(wonum))
		{
			criteria.add( Expression.eq("this.wonum", wonum) );
		}
		if (taskId != null)
		{
			criteria.add( Expression.eq("this.taskid", taskId) );
		}

		ResultList rs = new ResultList();

		String rowDistinct = (certainFields != null && certainFields.size() > 0) ? (String) certainFields.get(0) : "this.wonum";
		criteria.setProjection(Projections.distinct(Projections.countDistinct(rowDistinct)));
		Object uniqueResult = criteria.uniqueResult();
		long total = (uniqueResult != null) ? ((Integer)uniqueResult).longValue() : 0;
		rs.setTotal(total);

		if (total > 0)
		{
			criteria.setProjection(null);
			criteria.setResultTransformer(Criteria.ROOT_ENTITY);

			criteria.setProjection( Projections.projectionList()
					.add( Property.forName("wonum").as("wonum") )
					.add( Property.forName("equipment.eqnum").as("eqnum") )
					.add( Property.forName("eqptTyp").as("eqptTyp") )
					.add( Property.forName("faultDetectDt").as("faultDetectDt") )
					.add( Property.forName("reportdate").as("reportdate") )
					.add( Property.forName("taskid").as("taskid") )
					.add( Property.forName("parent").as("parent") )
			)
			.setResultTransformer( new AliasToBeanResultTransformer(CMWorkorderVO.class));

			if (StringUtils.isNotEmpty(sortBy)) 
			{
				if ("ASC".equalsIgnoreCase(sortDir)) 
				{
					criteria.addOrder(Order.asc(sortBy));
				} else {
					criteria.addOrder(Order.desc(sortBy));
				}
			}

			criteria.addOrder( Order.desc("notifyDt") );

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

		return rs;*/
	}

	/**
	 * Search Workorder based on workorder number
	 * 
	 * @param wonum   - the workorder number
	 * @param taskId  - the workorder taskid for CM / parent for PM
	 * @param workType - CM/PM
	 * 
	 * @return workorder details
	 */
	public InterfaceVO searchWODetail(String wonum, String taskId, String workType )
	{
		logger.debug("Entering searchWODetail.. = "+ workType);

		//Criteria criteria = getSession().createCriteria(Workorder.class);

		Query query = null;

		if (WorkType.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(workType))
		{
			/*criteria.setProjection( Projections.distinct( Projections.projectionList()
					.add( Property.forName("wonum").as("wonum") )
					.add( Property.forName("equipment.eqnum").as("eqnum") )
					.add( Property.forName("equipment.eqptrfid").as("eqptrfid") ) 
					.add( Property.forName("eqptTyp").as("eqptTyp") )
					.add( Property.forName("siteid").as("siteid") )
					.add( Property.forName("location.locationsPK.location").as("location") )
					.add( Property.forName("reptFailurecode").as("reptFailurecode") )
					.add( Property.forName("reptProblemcode").as("reptProblemcode") )
					.add( Property.forName("wopriority").as("wopriority") )
					.add( Property.forName("status").as("status") )
					.add( Property.forName("manInprgTm").as("manInprgTm") )
					.add( Property.forName("manFinalTm").as("manFinalTm") )
					.add( Property.forName("failurecode").as("failurecode") )
					.add( Property.forName("problemcode").as("problemcode") )
					.add( Property.forName("tskCausecode").as("tskCausecode") )
					.add( Property.forName("tskRemedycode").as("tskRemedycode") )
					.add( Property.forName("weatherCondSunny").as("weatherCondSunny") )
					.add( Property.forName("weatherCondDrizz").as("weatherCondDrizz") )
					.add( Property.forName("weatherCondRain").as("weatherCondRain") )
					.add( Property.forName("weatherCondHrain").as("weatherCondHrain") )
					.add( Property.forName("weatherCondLight").as("weatherCondLight") )
					.add( Property.forName("weatherCondThund").as("weatherCondThund") )
					.add( Property.forName("rmkCt").as("rmkCt") )
					// to retrieve ITSC verification name
					.add( Property.forName("rmk").as("rmk") )
					.add( Property.forName("rmkRemedy").as("rmkRemedy") )
					.add( Property.forName("manJobdoneTm").as("manJobdoneTm") )
					.add( Property.forName("pdaInprgSimnum").as("pdaInprgSimnum") )
					.add( Property.forName("manJobdoneFnlTm").as("manJobdoneFnlTm") )
					.add( Property.forName("pdaInprgscdSimnum").as("pdaInprgscdSimnum") )
					.add( Property.forName("pdaJobdoneSimnum").as("pdaJobdoneSimnum") )
					.add( Property.forName("pdaJobdonescdSimnum").as("pdaJobdonescdSimnum") )
					.add( Property.forName("assContractor").as("assContractor") ) )
			)
			.createAlias("equipment", "equipment")
			.setFetchMode("equipment", FetchMode.JOIN)
			.createAlias("location", "location")
			.setFetchMode("location", FetchMode.JOIN)
			.setResultTransformer( new AliasToBeanResultTransformer(CMWorkorderDetailVO.class));*/
			
			if (!StringUtils.isEmpty(wonum))
			{
				query = getSession().getNamedQuery("woCMRequestByWonum");
			}
			else if (!StringUtils.isEmpty(taskId))
			{
				query = getSession().getNamedQuery("woCMRequestByTaskid");
			}
		}
		else if (WorkType.PREVENTIVE_MAINTENANCE.equalsIgnoreCase(workType))
		{
			/*criteria.setProjection( Projections.projectionList()
					.add( Property.forName("wonum").as("wonum") )
					.add( Property.forName("taskid").as("taskid") )
					.add( Property.forName("equipment.eqnum").as("eqnum") )
					.add( Property.forName("equipment.eqptrfid").as("eqptrfid") )
					.add( Property.forName("eqptTyp").as("eqptTyp") )
					.add( Property.forName("location.locationsPK.location").as("location") )
					.add( Property.forName("siteid").as("siteid") )
					.add( Property.forName("actPmDt").as("actPmDt") )
					.add( Property.forName("actCompPmDt").as("actCompPmDt") )
					.add( Property.forName("defectFound").as("defectFound") )
					.add( Property.forName("rmkCt").as("defectFoundRmk") )
					.add( Property.forName("reptFailurecode").as("reptFailurecode") )
					.add( Property.forName("assContractor").as("assContractor") )
					.add( Property.forName("rmk").as("rmk") )
					.add( Property.forName("status").as("status") )
			)
			//.createAlias("equipment", "equipment")
			.setFetchMode("equipment", FetchMode.JOIN)
			.createAlias("location", "location")
			.setFetchMode("location", FetchMode.JOIN)
			.setResultTransformer( new AliasToBeanResultTransformer(PMWorkorderDetailVO.class));
			*/
			
			if (!StringUtils.isEmpty(wonum) && StringUtils.isEmpty(taskId))
			{
				query = getSession().getNamedQuery("woPMRequestByWonum");
			}
			else if (!StringUtils.isEmpty(wonum) && !StringUtils.isEmpty(taskId))
			{
				query = getSession().getNamedQuery("woPMRequestByTaskid");
			}
		}

		/*if (!StringUtils.isEmpty(wonum))
		{
			criteria.add( Expression.eq("this.wonum", wonum) );
		}
		if (!StringUtils.isEmpty(taskId))
		{
			criteria.add( Expression.eq("this.taskid", taskId) );
		}
		criteria.add( Expression.eq("this.worktype", workType) );

		InterfaceVO result = (InterfaceVO) criteria.uniqueResult();*/

		if (!StringUtils.isEmpty(wonum))
		{
			query.setString("wonum", wonum);
		}
		if (!StringUtils.isEmpty(taskId))
		{
			query.setString("parent", taskId);
		}
		query.setString("worktype", workType);
		 
		InterfaceVO result = (InterfaceVO) query.uniqueResult();

		logger.debug("result = "+ result);

		return result;
	}
}
