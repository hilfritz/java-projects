package umh.customtype;

import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import org.hibernate.Hibernate;
import org.hibernate.HibernateException;
import org.hibernate.usertype.UserType;

public class IntegerType implements UserType 
{
	private static final int[] SQL_TYPES = {Types.NUMERIC };

	public int[] sqlTypes() { return SQL_TYPES; }

	public Class returnedClass() { return IntegerType.class; }

	public boolean isMutable() { return false; }

	public Object deepCopy(Object value) {
		return value; 
	}

	public boolean equals(Object x, Object y) 
	{
		if (x == y) return true;
		if (x == null || y == null) return false;
		return x.equals(y);
	}

	public Object nullSafeGet(ResultSet resultSet,
							  String[] names,
							  Object owner)
			throws HibernateException, SQLException 
	{
		String numberStr = resultSet.getString(names[0]);
	    if (null == numberStr) return null;

		Integer number = new Integer(numberStr);
	    return number;
	}

	public void nullSafeSet(PreparedStatement statement,
							Object value,
							int index)
			throws HibernateException, SQLException 
	{
		Integer customField = (Integer) value;
	    if (null != customField) 
	    {
	        int number = customField.intValue();
	        Hibernate.INTEGER.nullSafeSet(statement, new Integer(number), index);
	    }
	}

	public Serializable disassemble(Object value) throws HibernateException {
		return (Serializable) value;
	}

	public Object assemble(Serializable cached, Object owner) throws HibernateException {
		return cached;
	}

	public Object replace(Object original, Object target, Object owner)
	throws HibernateException {
		return original;
	}

	public int hashCode(Object x) throws HibernateException {
		return x.hashCode();
	}
}

