import static org.junit.Assert.*;

import junit.framework.TestCase;
import itransportEA.TravelTimeData;
import itransportEA.oim.intf.ea.buffer.TravelTimeManager;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;


public class TestTravelTimeManager extends TestCase {

	@Before
	public void setUp() throws Exception {
		super.setUp();
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void testAdd() {
		TravelTimeData data = new TravelTimeData();
		data.ODID = 1234;
		data.travelTime = 56;
		
		TravelTimeData data2 = new TravelTimeData();
		data2.ODID = 1235;
		data2.travelTime = 70;
		
		TravelTimeData data4 = new TravelTimeData();
		data4.ODID = 1235;
		data4.travelTime = 99;
		
		TravelTimeData[] list= new TravelTimeData[3];
		list[0]= data;
		list[1]= data2;
		list[2]= data4;
		                                          
		TravelTimeManager manager = new TravelTimeManager();
		manager.add(list);
		System.out.println("raw data list size ="+list.length);
		
		TravelTimeData[] out = manager.getList();
		
		for(TravelTimeData data3: out)
		{
			System.out.println(data3);
		}
		
		System.out.println("list size ="+manager.getBuffer().size());
	}


}
