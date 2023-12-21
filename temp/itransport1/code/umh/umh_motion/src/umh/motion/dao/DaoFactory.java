package umh.motion.dao;

import umh.motion.dao.jdbc.CompanyDao;
import umh.motion.dao.jdbc.EquipmentDao;
import umh.motion.dao.jdbc.EquipmentTypeDao;
import umh.motion.dao.jdbc.FailureClassDao;
import umh.motion.dao.jdbc.LaborDao;
import umh.motion.dao.jdbc.LaborGroupsDao;
import umh.motion.dao.jdbc.LocationDao;
import umh.motion.dao.jdbc.LocationTypeDao;
import umh.motion.dao.jdbc.LoginDao;
import umh.motion.dao.jdbc.OracleDaoFactory;
import umh.motion.dao.jdbc.RequestWorkorderIDDao;
import umh.motion.dao.jdbc.ServiceContractDao;
import umh.motion.dao.jdbc.WOPriorityDao;
import umh.motion.dao.jdbc.WorkorderDao;

public abstract class DaoFactory {
	public static DaoFactory getInstance() {
		return DaoFactorySingletonHolder.getInstance();
	}

	/**
	 * Using holder pattern to implement lazy initialization and thread safe
	 */
	private static class DaoFactorySingletonHolder {
		private static final OracleDaoFactory instance = new OracleDaoFactory();

		static OracleDaoFactory getInstance() {
			return DaoFactorySingletonHolder.instance;
		}
	}

	public abstract CompanyDao getCompanyDao();

	public abstract LoginDao getLoginDao();

	public abstract EquipmentDao getEquipmentDao();

	public abstract EquipmentTypeDao getEquipmentTypeDao();

	public abstract LocationTypeDao getLocationTypeDao();

	public abstract LocationDao getLocationDao();

	public abstract WOPriorityDao getWOPriorityDao();

	public abstract LaborDao getLaborDao();

	public abstract LaborGroupsDao getLaborGroupsDao();

	public abstract FailureClassDao getFailureClassDao();

	public abstract ServiceContractDao getServiceContractDao();

	public abstract RequestWorkorderIDDao getRequestWorkorderIDDao();

	public abstract WorkorderDao getWorkorderDao();
}
