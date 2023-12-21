package itpt.stm.audit;

public class AuditTarget 
{
	/**
	 * Login/Logoff
	 */
	public static final AuditTarget LOGIN_SUCCESSFULL = new AuditTarget( "login_success.message", "Login successfull." );
	public static final AuditTarget LOGOFF_SUCCESSFULL = new AuditTarget( "logout_success.message", "Logout successfull." );
	public static final AuditTarget CONCURRENT_LOGIN = new AuditTarget( "concurrent_login.message", "Concurrent login." );

	/**
	 * User management
	 */
	public static final AuditTarget CREATE_USER_SUCCESSFULL = new AuditTarget( "create_user_success.message", "Create user {0} is successfull." );
	public static final AuditTarget DELETE_USER_SUCCESSFULL = new AuditTarget( "delete_user_success.message", "Delete user {0} is successfull." );
	public static final AuditTarget DELETE_USER_FAILED = new AuditTarget( "delete_user_failed.message", "Delete user {0} is failed." );
	public static final AuditTarget MODIFY_USER_SUCCESSFULL = new AuditTarget( "modify_user_success.message", "Modify user {0} is successfull." );
	public static final AuditTarget RESET_PASSWORD_SUCCESSFULL = new AuditTarget( "resetpass_success.message", "Reset password for user {0} is successfull." );
	public static final AuditTarget CHANGE_PASSWORD_SUCCESSFULL = new AuditTarget( "changepass_success.message", "Reset password for user {0} is successfull.");
	public static final AuditTarget LOCKUNLOCK_SUCCESSFULL = new AuditTarget("lockunlock_success.message", "User {0} has been {1} successfully.");
	public static final AuditTarget LOCKUNLOCK_FAILED = new AuditTarget("lockunlock_failed.message", "Failed to locked/unlocked user {0}.");

	/**
	 * User management
	 */
	public static final AuditTarget CREATE_ORACLE_USER_SUCCESSFULL = new AuditTarget( "create_oracle_user_success.message", "Create oracle user {0} is successfull." );
	public static final AuditTarget DELETE_ORACLE_USER_SUCCESSFULL = new AuditTarget( "delete_oracle_user_success.message", "Delete oracle user {0} is successfull." );
	public static final AuditTarget DELETE_ORACLE_USER_FAILED = new AuditTarget( "delete_oracle_user_failed.message", "Delete oracle user {0} is failed." );
	public static final AuditTarget MODIFY_ORACLE_USER_SUCCESSFULL = new AuditTarget( "modify_oracle_user_success.message", "Modify oracle user {0} is successfull." );

	/**
	 * User Discoverer management
	 */
	public static final AuditTarget GRANT_DISCOVERER_USER_SUCCESSFULL = new AuditTarget( "grant_discoverer_user_success.message", "Grant oracle discoverer to user {0} is successfull." );
	public static final AuditTarget GRANT_DISCOVERER_USER_FAILED = new AuditTarget( "grant_discoverer_user_failed.message", "Grant oracle discoverer to user {0} is failed." );
	public static final AuditTarget UNGRANT_DISCOVERER_USER_SUCCESSFULL = new AuditTarget( "ungrant_discoverer_user_success.message", "UnGrant oracle discoverer to user {0} is successfull." );
	public static final AuditTarget UNGRANT_DISCOVERER_USER_FAILED = new AuditTarget( "ungrant_discoverer_user_failed.message", "UnGrant oracle discoverer to user {0} is failed." );

	/**
	 * Group management
	 */
	public static final AuditTarget CREATE_GROUP_SUCCESSFULL = new AuditTarget( "create_group_success.message", "Create group {0} is  successfull." );
	public static final AuditTarget DELETE_GROUP_SUCCESSFULL = new AuditTarget( "delete_group_success.message", "Delete group {0} is  successfull." );
	public static final AuditTarget DELETE_GROUP_FAILED = new AuditTarget( "delete_group_failed.message", "Delete group {0} is failed." );
	public static final AuditTarget MODIFY_GROUP_SUCCESSFULL = new AuditTarget( "modify_group_success.message", "Modify group {0} is successfull." );

	/**
	 * Report type
	 */
	public static final AuditTarget CREATE_REPORTTYPE_SUCCESSFULL = new AuditTarget( "create_reporttype_success.message", "Create report type {0} is  successfull." );
	public static final AuditTarget DELETE_REPORTTYPE_SUCCESSFULL = new AuditTarget( "delete_reporttype_success.message", "Delete report type {0} is  successfull." );
	public static final AuditTarget DELETE_REPORTTYPE_FAILED = new AuditTarget( "delete_reporttype_failed.message", "Delete report type {0} is failed." );
	public static final AuditTarget MODIFY_REPORTTYPE_SUCCESSFULL = new AuditTarget( "modify_reporttype_success.message", "Modify report type {0} is successfull." );

	/**
	 * Function
	 */
	public static final AuditTarget CREATE_FUNCTION_SUCCESSFULL = new AuditTarget( "create_function_success.message", "Create function {0} is  successfull." );
	public static final AuditTarget DELETE_FUNCTION_SUCCESSFULL = new AuditTarget( "delete_function_success.message", "Delete function {0} is  successfull." );
	public static final AuditTarget DELETE_FUNCTION_FAILED = new AuditTarget( "delete_function_failed.message", "Delete function {0} is failed." );
	public static final AuditTarget MODIFY_FUNCTION_SUCCESSFULL = new AuditTarget( "modify_function_success.message", "Modify function {0} is successfull." );

	/**
	 * Admin Function
	 */
	public static final AuditTarget CREATE_ADMIN_FUNCTION_SUCCESSFULL = new AuditTarget( "create_admin_function_success.message", "Create admin function {0} is  successfull." );
	public static final AuditTarget DELETE_ADMIN_FUNCTION_SUCCESSFULL = new AuditTarget( "delete_admin_function_success.message", "Delete admin function {0} is  successfull." );
	public static final AuditTarget DELETE_ADMIN_FUNCTION_FAILED = new AuditTarget( "delete_admin_function_failed.message", "Delete admin function {0} is failed." );
	public static final AuditTarget MODIFY_ADMIN_FUNCTION_SUCCESSFULL = new AuditTarget( "modify_admin_function_success.message", "Modify admin function {0} is successfull." );

	private String key;
	private String defaultValue;
	private Object[] args;

	private AuditTarget( String key, String defaultValue )
	{
		this.key = key;
		this.defaultValue = defaultValue;
	}

	public String getKey()
	{
		return this.key;
	}

	public String getDefaultValue()
	{
		return defaultValue;
	}

	public void setArguments(Object[] obj)
	{
		this.args = obj;
	}

	public Object[] getArguments()
	{
		return this.args;
	}
}
