package itpt.stm.dao.hibernate;

import java.util.Date;
import java.util.ResourceBundle;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.LogFactory;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.transform.Transformers;
import org.hibernate.type.IntegerType;
import org.hibernate.type.LongType;

import itpt.stm.commons.Configurator;
import itpt.stm.commons.dao.hibernate.GenericHibernateDao;
import itpt.stm.constants.basecode.UserDisabledCode;
import itpt.stm.constants.basecode.UserStatusCode;
import itpt.stm.dao.entity.StatUser;
import itpt.stm.dao.vo.InterfaceVO;
import itpt.stm.dao.vo.StatUserVO;
import itpt.stm.exceptions.LoginException;
import itpt.stm.utils.ExceptionUtil;
import itpt.stm.utils.StringUtil;

public class LoginDao extends GenericHibernateDao {
	private static org.apache.commons.logging.Log logger = LogFactory.getLog(LoginDao.class);

	public Class getPersistentClass() {
		return StatUser.class;
	}

	public InterfaceVO authenticate(String username, String password, ResourceBundle resourceBundle)
			throws HibernateException {
		
		StatUserVO statUser = null;

		try {
			StringBuffer sqlQuery = new StringBuffer("SELECT USERNAME as username, REAL_NAME as realName, " 
										+ "STATUS as status, PWDDecryption(PASSWORD) as password, ATTEMPT as attempt, "
										+ "ACCESS_LEVEL as accessLevel, ACTIVE_TIME as activeTime, INACTIVE_TIME as inactiveTime, "
										+ "USER_ID as userId, DISABLED as disabled, SESSION_ID as sessionIdentification "
										+ "FROM STM_USER WHERE USERNAME = '"+username+"' AND 1=1");

			Query query = getSession().createSQLQuery(sqlQuery.toString()).addScalar("username").addScalar("realName")
					.addScalar("status", new IntegerType()).addScalar("password").addScalar("attempt",
							new IntegerType()).addScalar("accessLevel", new IntegerType()).addScalar("activeTime")
					.addScalar("userId", new LongType()).addScalar("disabled").addScalar("inactiveTime").addScalar("sessionIdentification")
					.setResultTransformer(Transformers.aliasToBean(StatUserVO.class));
			
			statUser = (StatUserVO) query.uniqueResult();
			
			if (statUser != null) {
				
				if (StringUtils.isEmpty(password) || (!password.equalsIgnoreCase(statUser.getPassword()))) {
					
					String loginAttempts = Configurator.getString("jsp.login.attempts", "3");
					
					if (statUser.getAttempt() != null
							&& statUser.getAttempt().intValue() > new Integer(loginAttempts).intValue()) {
						
						disabledUser(username);

						Object[] arguments = { loginAttempts };

						String errorMessage = StringUtil.formatWithArguments(resourceBundle
								.getString("user_disabled_attempts.message"), arguments);
						
						throw new LoginException(errorMessage);
						
					}
					increaseAttempt(username);

					throw new LoginException(resourceBundle.getString("wrong_password.error"));
					
				}

				if (UserDisabledCode.YES.getKey().equalsIgnoreCase(statUser.getDisabled())) {
					throw new LoginException(resourceBundle.getString("user_disabled.error"));
				}

				if (!StringUtils.isEmpty(statUser.getSessionIdentification())){
					throw new LoginException(resourceBundle.getString("user_already.login"));
				}
				
				// if login success
				loginSuccessfull(username);
				statUser.setActiveTime(new Date());
			} else {
				throw new LoginException(resourceBundle.getString("wrong_username.error"));
			}
		} catch (Exception e) {
			logger.error(ExceptionUtil.getStackTrace(e));
			throw new HibernateException(e);
		}

		return statUser;
	}

	public int checkInitSession(String sessionID) throws HibernateException {
		
		StringBuffer sqlQuery = new StringBuffer("SELECT USERNAME as username, REAL_NAME as realName, " 
				+ "STATUS as status, PWDDecryption(PASSWORD) as password, ATTEMPT as attempt, "
				+ "ACCESS_LEVEL as accessLevel, ACTIVE_TIME as activeTime, INACTIVE_TIME as inactiveTime, "
				+ "USER_ID as userId, DISABLED as disabled, SESSION_ID as sessionIdentification "
				+ "FROM STM_USER WHERE SESSION_ID = '"+sessionID+"' AND 1=1");
		
		Query query = getSession().createSQLQuery(sqlQuery.toString()).addScalar("username").addScalar("realName")
		.addScalar("status", new IntegerType()).addScalar("password").addScalar("attempt",
			new IntegerType()).addScalar("accessLevel", new IntegerType()).addScalar("activeTime")
		.addScalar("userId", new LongType()).addScalar("disabled").addScalar("inactiveTime").addScalar("sessionIdentification")
		.setResultTransformer(Transformers.aliasToBean(StatUserVO.class));
		
		StatUserVO statUser = (StatUserVO) query.uniqueResult();
		
		if (statUser != null) {
			return 1;
		}else{
			return 0;
		}
	}
	
	private void increaseAttempt(String username) throws HibernateException {
		String sql = "UPDATE itpt.stm.dao.entity.StatUser SET attempt=attempt+1 WHERE username = '" + username + "'";
		Query query = getSession().createQuery(sql);

		int result = query.executeUpdate();

		getSession().flush();

		logger.debug("Calling Attempt Status " + result);
	}

	private void disabledUser(String username) throws HibernateException {
		String sql = "UPDATE itpt.stm.dao.entity.StatUser SET disabled='" + UserDisabledCode.YES.getKey()
				+ "' WHERE username = '" + username + "'";
		Query query = getSession().createQuery(sql);

		int result = query.executeUpdate();

		getSession().flush();

		logger.debug("Calling Disable User Status " + result);
	}
 
	public void updateSessionID(String strSession) throws HibernateException{
		String sql = "UPDATE itpt.stm.dao.entity.StatUser SET session_id='' " +
				"WHERE session_id = '" + strSession + "'";
		Query query = getSession().createQuery(sql);

		int result = query.executeUpdate();

		getSession().flush();
		logger.debug("Calling Update Session ID Status" + result);
	}
	
	public void updateUserSession(String username, String stmSession) throws HibernateException {
		String sql = "UPDATE itpt.stm.dao.entity.StatUser SET session_id='" + stmSession
				+ "' WHERE username = '" + username + "'";
		Query query = getSession().createQuery(sql);

		int result = query.executeUpdate();

		getSession().flush();
		logger.debug("Calling Update User Session Status " + result);
	}
	
	private void loginSuccessfull(String username) throws HibernateException {
		String sql = "UPDATE itpt.stm.dao.entity.StatUser SET status=" + UserStatusCode.LOCKED.getKey()
				+ ", attempt=0, activeTime=sysdate WHERE username = '" + username + "'";
		Query query = getSession().createQuery(sql);

		int result = query.executeUpdate();

		getSession().flush();
		logger.debug("Calling Successful Login Status " + result);
	}

	public void logoff(String username) throws HibernateException {
		String sql = "UPDATE itpt.stm.dao.entity.StatUser SET status=" + UserStatusCode.RELEASED.getKey()
				+ ", attempt=0, session_id='', inactiveTime=sysdate WHERE username = '" + username + "'";
		Query query = getSession().createQuery(sql);

		int result = query.executeUpdate();

		getSession().flush();
		logger.debug("Calling Successful Logout Status " + result);
	}
}
