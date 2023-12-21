package itransport.utils.tests;

import itransport.oim.oie.Configs;
import itransport.utils.PropertiesUtil;

import java.util.Properties;

import junit.framework.TestCase;

import org.omg.CORBA.ORB;

public abstract class AbstractCorbaTest extends TestCase {

	protected org.omg.CosNaming.NamingContextExt context = null;

	@Override
	public void setUp() throws Exception {
		super.setUp();
		Configs.loadProperties("C:/Projects/itransport/dev/itpt_main/itpt_oie/target/generated-package/data-dev-steria/oiengine.properties");

		// Init ORB
		Properties p = System.getProperties();

		p.put("ORBInitRef", Configs.getORBInitRef());
		p.put("ORBDefaultInitRef", Configs.getORBDefaultInitRef());
		p.putAll(PropertiesUtil.getVbrokerProperties());

		System.setProperties(p);
		String[] args = new String[0]; // to make ORB.init() happy
		ORB orb = ORB.init(args, null);

		// NAming Context
		org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
		context = org.omg.CosNaming.NamingContextExtHelper.narrow(obj);

	}
}
