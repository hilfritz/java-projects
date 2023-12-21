import itransport.oim.oie.Configs;
import itransport.oim.oie.Glide_DetectNoDataTask;
import itransport.oim.oie.GlobalVars;
import junit.framework.TestCase;

import org.apache.log4j.Logger;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class TestGlide extends TestCase {
	private static Logger log = Logger.getLogger(TestGlide.class);

	@Override
	@Before
	public void setUp() throws Exception {
		super.setUp();
		Configs.loadProperties("E:/Projects/RP147/ea_oi/Steria/oiengine.properties");
		GlobalVars.initDBPools();
	}

	@Override
	@After
	public void tearDown() throws Exception {
	}

	//
	// @Test
	// public void testWeekend() {
	// Calendar cal = new GregorianCalendar(2011, 04, 2);
	// boolean result = DB_Holiday.isPublicHoliday(cal);
	//
	// int day = cal.get(Calendar.DAY_OF_WEEK);
	// // check if it is a Saturday or Sunday
	// if (day == Calendar.SATURDAY || day == Calendar.SUNDAY) {
	// // print the day - but you could add them to a list or whatever
	// GlobalVars.trace("This is weekend. "
	// + cal.get(Calendar.DAY_OF_MONTH));
	// result = false;
	// } else
	// result = true;
	// assertEquals(true, result);
	//
	// cal = new GregorianCalendar(2011, 04, 3);
	// day = cal.get(Calendar.DAY_OF_WEEK);
	// // check if it is a Saturday or Sunday
	// if (day == Calendar.SATURDAY || day == Calendar.SUNDAY) {
	// // print the day - but you could add them to a list or whatever
	// GlobalVars.trace("This is weekend. "
	// + cal.get(Calendar.DAY_OF_MONTH));
	// result = false;
	// } else
	// result = true;
	// assertEquals(true, result);
	//
	// cal = new GregorianCalendar(2011, 04, 4);
	// day = cal.get(Calendar.DAY_OF_WEEK);
	// // check if it is a Saturday or Sunday
	// if (day == Calendar.SATURDAY || day == Calendar.SUNDAY) {
	// // print the day - but you could add them to a list or whatever
	// GlobalVars.trace("This is weekend. "
	// + cal.get(Calendar.DAY_OF_MONTH));
	// result = false;
	// } else
	// result = true;
	// assertEquals(true, result);
	//
	// }

	// @Test
	// public void testHoliday(){
	// DB_Holiday.init();
	//
	// Calendar cal = new GregorianCalendar(2010,04,26);
	// boolean result = DB_Holiday.isPublicHoliday(cal);
	// assertEquals(true, result);
	//
	// cal = new GregorianCalendar(2010,04,27);
	// result = DB_Holiday.isPublicHoliday(cal);
	// assertEquals(false, result);
	// }

	// @Test
	// public void testSetStartTime()
	// {
	// Calendar calendar = new GregorianCalendar();
	// String am_peak_start_time = "08:30AM";
	// String pm_peak_start_time = "04:30PM";
	// String am_pm;
	//
	// int hour = calendar.get(Calendar.HOUR);
	// int minute = calendar.get(Calendar.MINUTE);
	// System.out.println("start hour ="+hour+", minute ="+minute);
	//
	// if (calendar.get(Calendar.AM_PM) == 0) {
	// int shour = Integer.parseInt(am_peak_start_time.substring(0, 2));
	// int smin = Integer.parseInt(am_peak_start_time.substring(3, 5));
	//
	// calendar.set(Calendar.HOUR_OF_DAY, shour);
	// calendar.set(Calendar.AM_PM,Calendar.AM);
	// calendar.set(Calendar.MINUTE, smin);
	//
	//
	// } else {
	// int shour = Integer.parseInt(pm_peak_start_time.substring(0, 2));
	// int smin = Integer.parseInt(pm_peak_start_time.substring(3, 5));
	//
	// calendar.set(Calendar.HOUR_OF_DAY, shour);
	// calendar.set(Calendar.AM_PM,Calendar.PM);
	// calendar.set(Calendar.MINUTE, smin);
	//
	// }
	//
	// System.out.println("start time="+calendar.toString());
	// }

	@Test
	public void testThread() {
		System.out.println("Test Thread");
		Glide_DetectNoDataTask thread = Glide_DetectNoDataTask.getInstance();
		thread.sendAlarmToUMH("NDD");
		thread.sendAlarmToUMH("NDU");
	}

	// @Test
	// public void testReloadPropertiesFile() throws Exception
	// {
	// System.out.println("testReloadPropertiesFile");
	// Configs.reloadProperties();
	// Glide_DetectNoDataThread.reloadConfigs();
	// Thread.sleep(20*1000);
	// System.out.println("testReloadPropertiesFile 2");
	// Configs.reloadProperties();
	// Glide_DetectNoDataThread.reloadConfigs();
	// }
}
