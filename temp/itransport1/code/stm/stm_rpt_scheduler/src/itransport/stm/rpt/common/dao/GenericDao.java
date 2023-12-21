package itransport.stm.rpt.common.dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;

/**
 * 
 * @author suharman.djaja
 *
 */
public interface GenericDao 
{
	public Session getSession();

	public Object findById(String id, boolean lock) throws HibernateException;

	public List findAll(Object entity) throws HibernateException;

	public Object makePersistent(Object entity) throws HibernateException;

	public void createPersistent(Object obj) throws HibernateException;

	public void makeTransient(Object entity) throws HibernateException;
}
