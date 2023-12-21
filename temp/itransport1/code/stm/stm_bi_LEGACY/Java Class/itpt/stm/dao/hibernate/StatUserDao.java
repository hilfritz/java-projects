package itpt.stm.dao.hibernate;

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

import itpt.stm.commons.Configurator;
import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.commons.dao.hibernate.ResultList;
import itpt.stm.constants.StaticConstant;
import itpt.stm.constants.basecode.UserDisabledCode;
import itpt.stm.dao.entity.StatUser;
import itpt.stm.dao.vo.StatUserVO;

public class StatUserDao extends GenericHibernateDao {
	private static Log logger = LogFactory.getLog(StatUserDao.class);

	public Class getPersistentClass() {
		return StatUser.class;
	}

	public StatUser findByPK(Long id, boolean lock) throws HibernateException {
		return (StatUser) findById(id, lock);
	}

	/**
	 * Find by username
	 */
	public StatUser findByUsername(String username) throws HibernateException {
		Criteria criteria = getSession().createCriteria(getPersistentClass());

		if (!StringUtils.isEmpty(username)) {
			criteria.add(Restrictions.ilike("this.username", username));

			return (StatUser) criteria.uniqueResult();
		}

		return null;
	}

	public Long getLatestUserId() throws HibernateException {
		long maxUserId = 0;

		Criteria criteria = getSession().createCriteria(StatUser.class);

		criteria.setProjection(Projections.max("userId"));

		BigDecimal result = (BigDecimal) criteria.uniqueResult();
		if (result != null) {
			maxUserId = result.longValue();
		}
		return new Long(maxUserId);
	}

	/**
	 * Get next sequence number from STATUSER_SEQ
	 */
	public Long getNextSequence() {
		long sequence = 0;

		String sql = "SELECT DBO.STATUSER_SEQ.nextval FROM dual";
		Query query = getSession().createSQLQuery(sql);

		BigDecimal result = (BigDecimal) query.uniqueResult();
		if (result != null) {
			sequence = result.longValue();
		}
		return new Long(sequence);
	}

	public String encryptPass(String password) throws HibernateException {
		String encryptedPass = null;

		String sql = "SELECT PWDEncryption('" + password + "') FROM dual";
		Query query = getSession().createSQLQuery(sql);

		List result = query.list();
		if (result != null && result.size() > 0) {
			encryptedPass = (String) result.get(0);
		}

		return encryptedPass;
	}

	public String decryptPass(String password) throws HibernateException {
		String encryptedPass = null;

		String sql = "SELECT PWDDecryption('" + password + "') FROM dual";
		Query query = getSession().createSQLQuery(sql);

		List result = query.list();
		if (result != null && result.size() > 0) {
			encryptedPass = (String) result.get(0);
		}

		return encryptedPass;
	}

	public void lockUnlockUser(Long id) throws HibernateException {
		StatUser statUser = (StatUser) this.findById(id, false);
		if (statUser != null) {
			if (UserDisabledCode.YES.getKey().equalsIgnoreCase(statUser.getDisabled())) {
				statUser.setDisabled(UserDisabledCode.NO.getKey());
			} else {
				statUser.setDisabled(UserDisabledCode.YES.getKey());
			}

			super.makePersistent(statUser);
			getSession().flush();
		}
	}

	public void deleteUser(Long id) throws HibernateException {
		StatUser statUser = (StatUser) this.findById(id, false);
		if (statUser != null) {
			super.makeTransient(statUser);
		}
	}

	public void setActiveTime(String username) throws HibernateException {
		logger.trace("Entering setActiveTime = " + username);

		String sql = "UPDATE itpt.stm.dao.entity.StatUser SET activeTime=sysdate WHERE username = '" + username + "'";
		Query query = getSession().createQuery(sql);

		int result = query.executeUpdate();

		getSession().flush();
		logger.trace("Leaving setActiveTime = " + result);
	}

	public ResultList displayUsers(int page, int rowPerPages, String[] orderBy) {
		logger.trace("Entering displayUsers..");

		ResultList resultList = new ResultList();
		String adminUser = Configurator.getString("jsp.admin.user", StaticConstant.DEFAULT_ADMIN_USER);

		Criteria criteria = getSession().createCriteria(getPersistentClass());
		criteria.add(Restrictions.not(Restrictions.ilike("this.username", adminUser.toLowerCase())));

		criteria.setProjection(Projections.rowCount());
		long totalRows = ((Long) criteria.uniqueResult()).longValue();
		resultList.setTotal(totalRows);

		criteria.setProjection(null);
		ProjectionList projectionList = Projections.projectionList();
		Field[] fields = getPersistentClass().getDeclaredFields();
		for (int i = 0; i < fields.length; i++) {
			if (!fields[i].getType().isPrimitive() && !fields[i].getType().isInterface()) {
				projectionList.add(Projections.property(fields[i].getName()).as(fields[i].getName()));
			}
		}
		criteria.setProjection(projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(StatUserVO.class));

		if (page > 0 && rowPerPages > 0) {
			// starts from zero (0)
			int firstResult = ((page - 1) * rowPerPages);
			if (firstResult >= totalRows) {
				--page;
				firstResult = ((page - 1) * rowPerPages);
			}
			criteria.setFirstResult(firstResult);
			criteria.setFetchSize(rowPerPages);
			criteria.setMaxResults(rowPerPages);
		}

		if (orderBy != null) {
			for (int i = 0; i < orderBy.length; i++) {
				String sortBy = "";
				String sortDir = "ASC";
				StringTokenizer st = new StringTokenizer(orderBy[i], " ");
				if (st.hasMoreTokens()) {
					sortBy = st.nextToken();
				}

				if (st.hasMoreTokens()) {
					sortDir = st.nextToken();
				}

				if ("ASC".equalsIgnoreCase(sortDir)) {
					criteria.addOrder(Order.asc(sortBy));
				} else {
					criteria.addOrder(Order.desc(sortBy));
				}
			}
		} else {
			criteria.addOrder(Order.asc("username"));
		}

		resultList.setResults(criteria.list());

		return resultList;
	}
}
