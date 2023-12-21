package itpt.stm.commons.dao.hibernate;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Example;

import itpt.stm.commons.dao.GenericDao;
import itpt.stm.dao.entity.StatGroup;


/**
 * 
 * @author suharman.djaja
 *
 */
public abstract class GenericHibernateDao implements GenericDao
{
	private static Log logger = LogFactory.getLog(GenericHibernateDao.class);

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

		SessionFactory factory = session.getSessionFactory();
		try
		{
			if (factory != null && factory.getFilterDefinition("myFilter") != null)
			{
				session.enableFilter("myFilter");
			}
		}
		catch(HibernateException e)
		{
			logger.error("Filter definition 'myFilter' cannot be enable.");
		}

		return session;
	}

	/**
	 * Find ID by <CODE>String</CODE> data type 
	 * 
	 * @param id  - <CODE>String</CODE> type
	 * @param lock
	 */
	public Object findById(String id, boolean lock) throws HibernateException
	{
		return findBySerializeId(id, lock);
	}

	/**
	 * Find ID by <CODE>Long</CODE> data type 
	 * 
	 * @param id  - <CODE>Long</CODE> type
	 * @param lock
	 */
	public Object findById(Long id, boolean lock) throws HibernateException
	{
		return findBySerializeId(id, lock);
	}

	/**
	 * Return the persistent instance of the given entity class with the given identifier, or null if there is no such persistent instance. 
	 * (If the instance is already associated with the session, return that instance. This method never returns an uninitialized instance.) 
	 */
	public Object findBySerializeId(Serializable id, boolean lock) throws HibernateException
	{
		Object obj;
		if (lock)
		{
			obj = getSession().get(getPersistentClass(), id, LockOptions.UPGRADE);
		} 
		else
		{
			obj = getSession().get(getPersistentClass(), id);
		}

		return obj;
	}

	/**
	 * Return the persistent instance of the given entity class with the given identifier, assuming that the instance exists. 
	 * This method might return a proxied instance that is initialized on-demand, when a non-identifier method is accessed.
	 * 
	 * You should not use this method to determine if an instance exists (use get() instead). 
	 * Use this only to retrieve an instance that you assume exists, where non-existence would be an actual error. 
	 */
	public Object findByLoadSerializeId(Serializable id, boolean lock) throws HibernateException
	{
		Object obj;
		if (lock)
		{
			obj = getSession().load(getPersistentClass(), id, LockOptions.UPGRADE);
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

	public Object mergePersistent(Object obj) throws HibernateException
	{
		return getSession().merge(obj);
	}

	public void evictPersistent(Object obj) throws HibernateException
	{
		getSession().evict(obj);
	}

	public void refreshObj(Serializable id) throws HibernateException
	{
		getSession().refresh(id);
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