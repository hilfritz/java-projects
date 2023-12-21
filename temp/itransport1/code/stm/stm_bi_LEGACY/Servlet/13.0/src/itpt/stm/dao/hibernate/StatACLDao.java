package itpt.stm.dao.hibernate;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;
import org.hibernate.impl.SessionImpl;
import org.hibernate.jdbc.Work;

import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.dao.entity.StatUser;
import itpt.stm.utils.StringUtil;


public class StatACLDao extends GenericHibernateDao 
{
	private static Log logger = LogFactory.getLog(StatACLDao.class);

	protected Class getPersistentClass() 
	{
		return StatUser.class;
	}

	public Connection getConnection()
	{
		//return getSession().connection();
		return ( ( SessionImpl ) getSession() ).getJDBCContext().getConnectionManager().getConnection();
	}

	/**
	 * DBO.PKG_STAT_ACM.CREATE_DISCOVERER_USER(p_user_name IN VARCHAR2, p_password IN VARCHAR2)
	 */
	public void createDiscovererUser(final String username, final String password, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::createDiscovererUser = "+ username);

		final String sql = resourceBundle.getString("create_discoverer_user.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);
				    cs.setString(2, password);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::createDiscovererUser result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::createDiscovererUser.");
	}

	/**
	 * DBO.PKG_STAT_ACM.GRANT_DISCOVERER_USER(p_user_name IN VARCHAR2)
	 */
	public void grantDiscovererAccess(final String username, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::grantDiscovererAccess = "+ username);

		final String sql = resourceBundle.getString("grant_discoverer_access.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::grantDiscovererAccess result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::grantDiscovererAccess.");
	}

	/**
	 * DBO.PKG_STAT_ACM.UNGRANT_DISCOVERER_USER(p_user_name IN VARCHAR2)
	 */
	public void ungrantDiscovererAccess(final String username, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::ungrantDiscovererAccess = "+ username);

		final String sql = resourceBundle.getString("ungrant_discoverer_access.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::ungrantDiscovererAccess result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::ungrantDiscovererAccess.");
	}

	/**
	 * DBO.PKG_STAT_ACM.CHANGE_USER_PASSWORD(p_user_name IN VARCHAR2, p_password IN VARCHAR2)
	 */
	public void changeUserPassword(final String username, final String password, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::changeUserPassword = "+ username);

		final String sql = resourceBundle.getString("change_user_password.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);
				    cs.setString(2, password);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::changeUserPassword result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::changeUserPassword.");
	}

	/**
	 * DBO.PKG_STAT_ACM.LOCK_USER(p_user_name IN VARCHAR2)
	 */
	public void lockUserAccount(final String username, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::lockUserAccount = "+ username);

		final String sql = resourceBundle.getString("lock_user_account.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::lockUserAccount result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::lockUserAccount.");
	}

	/**
	 * DBO.PKG_STAT_ACM.UNLOCK_USER(p_user_name IN VARCHAR2)
	 */
	public void unlockUserAccount(final String username, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::unlockUserAccount = "+ username);

		final String sql = resourceBundle.getString("unlock_user_account.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::unlockUserAccount result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::unlockUserAccount.");
	}

	/**
	 * DBO.PKG_STAT_ACM.CREATE_USER(p_user_name IN VARCHAR2, p_is_admin IN VARCHAR2)
	 */
	public void createUser(final String username, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::createUser = "+ username);

		final String sql = resourceBundle.getString("create_user.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::createUser result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::createUser.");
	}

	/**
	 * DBO.PKG_STAT_ACM.GRANT_ADMIN_USER(p_user_name IN VARCHAR2)
	 */
	public void grantAdminUser(final String username, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::grantAdminUser = "+ username);

		final String pkg_stat_acm = StringUtil.formatWithArguments(resourceBundle.getString("grant_pkg_stat_acm.acl"), new Object[] {username});
		final String sql = resourceBundle.getString("grant_admin_user.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::grantAdminUser result = "+ result);

				    if (cs != null)
				    	cs.close();

				    if (!StringUtils.isEmpty(pkg_stat_acm))
				    {
				    	logger.trace("ACL::grantAdminUser pkg_stat_acm = "+ pkg_stat_acm);
					    PreparedStatement ps = connection.prepareStatement(pkg_stat_acm);
					    ps.execute();
	
					    if (ps != null)
					    	ps.close();
				    }

				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::grantAdminUser.");
	}

	/**
	 * DBO.PKG_STAT_ACM.REVOKE_ADMIN_USER(p_user_name IN VARCHAR2)
	 */
	public void revokeAdminUser(final String username, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::revokeAdminUser = "+ username);

		final String pkg_stat_acm = StringUtil.formatWithArguments(resourceBundle.getString("revoke_pkg_stat_acm.acl"), new Object[] {username});
		final String sql = resourceBundle.getString("revoke_admin_user.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::revokeAdminUser result = "+ result);

				    if (cs != null)
				    	cs.close();

				    if (!StringUtils.isEmpty(pkg_stat_acm))
				    {
				    	logger.trace("ACL::revokeAdminUser pkg_stat_acm = "+ pkg_stat_acm);
					    PreparedStatement ps = connection.prepareStatement(pkg_stat_acm);
					    ps.execute();
	
					    if (ps != null)
					    	ps.close();
				    }

				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::revokeAdminUser.");
	}

	/**
	 * DBO.PKG_STAT_ACM.DELETE_USER(p_user_name IN VARCHAR2)
	 */
	public void deleteUser(final String username, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::deleteUser = "+ username);

		final String sql = resourceBundle.getString("drop_user.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::deleteUser result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::deleteUser = "+ username);
	}

	/**
	 * DBO.PKG_STAT_ACM.CREATE_ROLE(p_role_name IN VARCHAR2)
	 */
	public void createRole(final String rolename, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::createRole = "+ rolename);

		final String sql = resourceBundle.getString("create_role.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, rolename);

				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::createRole result = "+ result);
	
				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::createRole.");
	}

	/**
	 * DBO.PKG_STAT_ACM.DELETE_ROLE(p_role_name IN VARCHAR2)
	 */
	public void deleteRole(final String rolename, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::deleteRole = "+ rolename);

		final String sql = resourceBundle.getString("drop_role.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, rolename);
	
				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::deleteRole result = "+ result);
	
				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::deleteRole.");
	}

	/**
	 * DBO.PKG_STAT_ACM.GRANT_ROLE_TO_USER(p_user IN VARCHAR2, p_role IN VARCHAR2, p_is_admin IN VARCHAR2)
	 */
	public void grantRoleToUser(List roles, final String username, final boolean isAdmin, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::grantRoleToUser = "+ username);

		for(Iterator itr = roles.iterator(); itr.hasNext(); )
		{
			final String roleName = (String) itr.next();

			final String sql = resourceBundle.getString("grant_role_user.acl");
			if (!StringUtils.isEmpty(sql))
			{
				getSession().doWork( new Work() {
		    		public void execute(Connection connection) throws SQLException 
		    		{
		    			// Call a procedure with one IN parameter
		    			CallableStatement cs = connection.prepareCall(sql);

					    // Set the value for the IN parameter
					    cs.setString(1, username);
					    cs.setString(2, roleName);
					    cs.setString(3, (isAdmin) ? "Y":"N");
	
					    // Execute the stored procedure
					    boolean result = cs.execute();
					    logger.trace("ACL::grantRoleToUser result = "+ result);
	
					    if (cs != null)
					    	cs.close();
					    if (connection != null)
					    	connection.close();
		    		}
		    	});
			}
		}

		logger.trace("Leaving ACL::grantRoleToUser.");
	}
	
	/**
	 * DBO.PKG_STAT_ACM.REVOKE_ROLE_FROM_USER(p_user IN VARCHAR2, p_role IN VARCHAR2) 
	 */
	public void revokeRoleFromUser(List roles, final String username, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::revokeRoleFromUser = "+ username);

		for(Iterator itr = roles.iterator(); itr.hasNext(); )
		{
			final String roleName = (String) itr.next();

			final String sql = resourceBundle.getString("revoke_role_user.acl");
			if (!StringUtils.isEmpty(sql))
			{
				getSession().doWork( new Work() {
		    		public void execute(Connection connection) throws SQLException 
		    		{
		    			// Call a procedure with one IN parameter
		    			CallableStatement cs = connection.prepareCall(sql);

					    // Set the value for the IN parameter
					    cs.setString(1, username);
					    cs.setString(2, roleName);
	
					    // Execute the stored procedure
					    boolean result = cs.execute();
					    logger.trace("ACL::revokeRoleFromUser result = "+ result);
	
					    if (cs != null)
					    	cs.close();
					    if (connection != null)
					    	connection.close();
		    		}
		    	});
			}
		}

		logger.trace("Leaving ACL::revokeRoleFromUser.");
	}
	
	/**
	 * DBO.PKG_STAT_ACM.GRANT_PRIVILEGES_TO_USER(p_user IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2) 
	 */
	public void grantPrivilegesToUser(final String privileges, final String objectname, final String username, final boolean isAdmin, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::grantPrivilegesToUser = "+ username);

		final String sql = resourceBundle.getString("grant_privileges_user.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);
				    cs.setString(2, privileges);
				    cs.setString(3, objectname);
				    cs.setString(4, (isAdmin) ? "Y":"N");
	
				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::grantPrivilegesToUser result = "+ result);
	
				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::grantPrivilegesToUser.");
	}
	
	/**
	 * DBO.PKG_STAT_ACM.REVOKE_PRIVILEGES_FROM_USER(p_user IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2)
	 */
	public void revokePrivilegesFromUser(final String privileges, final String objectname, final String username, final boolean isAdmin, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::revokePrivilegesFromUser = "+ username);

		final String sql = resourceBundle.getString("revoke_privileges_user.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);
				    cs.setString(2, privileges);
				    cs.setString(3, objectname);
				    cs.setString(4, (isAdmin) ? "Y":"N");
	
				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::revokePrivilegesFromUser result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::revokePrivilegesFromUser.");
	}

	/**
	 * DBO.PKG_STAT_ACM.REVOKE_PRIVILEGE_FROM_USER(p_user IN VARCHAR2, p_privilege IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2)
	 */
	public void revokePrivilegeFromUser(final String privilege, final String objectname, final String username, final boolean isAdmin, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::revokePrivilegeFromUser = "+ username);

		final String sql = resourceBundle.getString("revoke_privilege_user.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, username);
				    cs.setString(2, privilege);
				    cs.setString(3, objectname);
				    cs.setString(4, (isAdmin) ? "Y":"N");
	
				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::revokePrivilegeFromUser result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::revokePrivilegeFromUser.");
	}

	/**
	 * DBO.PKG_STAT_ACM.GRANT_PRIVILEGES_TO_ROLE(p_role IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2) 
	 */
	public void grantPrivilegesToRole(final String privileges, final String objectname, final String rolename, final boolean isAdmin, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::grantPrivilegesToRole = "+ rolename);

		final String sql = resourceBundle.getString("grant_privileges_role.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, rolename);
				    cs.setString(2, privileges);
				    cs.setString(3, objectname);
				    cs.setString(4, (isAdmin) ? "Y":"N");
	
				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::grantPrivilegesToRole result = "+ result);
	
				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::grantPrivilegesToRole.");
	}
	
	/**
	 * DBO.PKG_STAT_ACM.REVOKE_PRIVILEGES_FROM_ROLE(p_role IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2)
	 */
	public void revokePrivilegesFromRole(final String privileges, final String objectname, final String rolename, final boolean isAdmin, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::revokePrivilegesFromRole = "+ rolename);

		final String sql = resourceBundle.getString("revoke_privileges_role.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, rolename);
				    cs.setString(2, privileges);
				    cs.setString(3, objectname);
				    cs.setString(4, (isAdmin) ? "Y":"N");
	
				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::revokePrivilegesFromRole result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::revokePrivilegesFromRole.");
	}
	
	/**
	 * DBO.PKG_STAT_ACM.REVOKE_PRIVILEGE_FROM_ROLE(p_role IN VARCHAR2, p_privilege IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2)
	 * - It's for single privilege
	 */
	public void revokePrivilegeFromRole(final String privilege, final String objectname, final String rolename, final boolean isAdmin, ResourceBundle resourceBundle) throws HibernateException
	{
		logger.trace("Entering ACL::revokePrivilegeFromRole = "+ rolename);

		final String sql = resourceBundle.getString("revoke_privilege_role.acl");
		if (!StringUtils.isEmpty(sql))
		{
			getSession().doWork( new Work() {
	    		public void execute(Connection connection) throws SQLException 
	    		{
	    			// Call a procedure with one IN parameter
	    			CallableStatement cs = connection.prepareCall(sql);

				    // Set the value for the IN parameter
				    cs.setString(1, rolename);
				    cs.setString(2, privilege);
				    cs.setString(3, objectname);
				    cs.setString(4, (isAdmin) ? "Y":"N");
	
				    // Execute the stored procedure
				    boolean result = cs.execute();
				    logger.trace("ACL::revokePrivilegeFromRole result = "+ result);

				    if (cs != null)
				    	cs.close();
				    if (connection != null)
				    	connection.close();
	    		}
	    	});
		}

		logger.trace("Leaving ACL::revokePrivilegeFromRole.");
	}
}
