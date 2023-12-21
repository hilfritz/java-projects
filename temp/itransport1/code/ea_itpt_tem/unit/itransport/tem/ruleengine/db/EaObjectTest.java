package itransport.tem.ruleengine.db;

import java.sql.SQLException;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import junit.framework.TestCase;

import ilog.rules.dbms.IlrDbDataSource;
import itransport.tem.utils.TEMPpty;

public class EaObjectTest extends TestCase {
	private static final Log LOG = LogFactory.getLog(EwayObjectTest.class);

	protected void setUp() throws Exception {
		super.setUp();

	}

	public void testgetAllUpstreamObj() {

		TEMPpty temPpty = new TEMPpty("./data/tem.properties");
		IlrDbDataSource dtSrc = new DbSource().getDbSource();
		float refPoint = 5;
		int dir = 1;
		String eacId = "EAC_0";

		try {
			Vector vect = EaObject.getAllUpstreamObj(dtSrc, new EaObjectSelection(), true, refPoint, dir, eacId);

			System.out.println(vect);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
