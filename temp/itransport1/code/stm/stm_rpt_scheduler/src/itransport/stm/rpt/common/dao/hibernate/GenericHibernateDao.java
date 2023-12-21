package itransport.stm.rpt.common.dao.hibernate;

import java.util.Iterator;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.Session;
import org.hibernate.criterion.Example;

import itransport.stm.rpt.common.dao.GenericDao;

/**
 * 
 * @author suharman.djaja
 *
 */
public abstract class GenericHibernateDao implements GenericDao
{
	private Session session;

	protected abstract Class getPersistentClass();

	public GenericHibernateDao()
	{
	}

	public GenericDao setSession(Session s)
	{
		this.session = s;
		
		return (GenericDao)this;
	}

	public Session getSession()
	{
		if (session == null)
			throw new IllegalStateException("Session has not been set on DAO before usage");
		
		return session;
	}

	/**
	 * Find ID by <CODE>String</CODE> data type 
	 * 
	 * @param id  - <CODE>String</CODE> type
	 * @param lock
	 * @return Hibernate Object
	 * @throws HibernateException
	 */
	public Object findById(String id, boolean lock) throws HibernateException
	{
		Object obj;
		if (lock)
		{
			obj = getSession().load(getPersistentClass(), id, LockMode.UPGRADE);
		} 
		else
		{
			obj = getSession().load(getPersistentClass(), id);
		}

		return obj;
	}

	/**
	 * Find ID by <CODE>Long</CODE> data type 
	 * 
	 * @param id  - <CODE>Long</CODE> type
	 * @param lock
	 * @return Hibernate Object
	 * @throws HibernateException
	 */
	public Object findById(Long id, boolean lock) throws HibernateException
	{
		Object obj;
		if (lock)
		{
			obj = getSession().load(getPersistentClass(), id, LockMode.UPGRADE);
		} 
		else
		{
			obj = getSession().load(getPersistentClass(), id);
		}

		return obj;
	}

	public List findAll(Object entity) throws HibernateException
	{
		return findByCriteria(entity, null);
	}

	public List findByCriteria(Object entity, List excludeProperty )
	{
		Criteria crit = getSession().createCriteria(getPersistentClass());
		Example example = Example.create(entity);

		if (excludeProperty != null && excludeProperty.size() > 0)
		{
			for (Iterator itr = excludeProperty.iterator(); itr.hasNext(); ) 
			{
				String exclude = (String) itr.next();
				example.excludeProperty(exclude);
			}
		}
		crit.add(example);
		return crit.list();
	}

	public Object makePersistent(Object obj) throws HibernateException
	{
		getSession().saveOrUpdate(obj);
		return obj;
	}

	public void createPersistent(Object obj) throws HibernateException
	{
		getSession().save(obj);
	}
	
	public void makeTransient(Object obj) throws HibernateException
	{
		getSession().delete(obj);
	}

	/**
	 * Use this inside subclasses as a convenience method.
	 */
//	protected List findByCriteria(Criterion... criterion)
//	{
//		Criteria crit = getSession().createCriteria(getPersistentClass());
//		
//		for (Criterion c : criterion)
//		{
//			crit.add(c);
//		}
//		
//		return crit.list();
//	}
}