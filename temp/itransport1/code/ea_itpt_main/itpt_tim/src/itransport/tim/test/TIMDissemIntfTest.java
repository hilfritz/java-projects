package itransport.tim.test;

import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.diss.corba.DEM_DISS;
import itransport.tim.diss.corba.DEM_DISSHelper;
import itransport.tim.utils.TiHubConstant;

import java.io.BufferedReader;
import java.io.FileReader;

import org.apache.log4j.Logger;
import org.omg.PortableServer.POA;


public class TIMDissemIntfTest {
	private static final Logger log = Logger.getLogger(TIMDissemIntfTest.class);

	public void main(final String[] args) {
		
		log.info("Testing Dissem <--> TIM communication");
		POA myPoa;
		try {
			
			// Get Dissem Corba Server
			DEM_DISS demDiss = getDissemCorbaServer();			
			
			// Ping TEM server
			log.info("Try pinging Dissem");
			demDiss.DD_Ping();			
			log.info("DD_Ping() successful");
			
					
		} catch (Exception e) {
			log.error("Unexpected exception", e);
		}
	}
	
	public static DEM_DISS getDissemCorbaServer() {
		BufferedReader input = null;
		String ior = null;
		org.omg.CORBA.Object obj = null;

		DEM_DISS demDiss = null;
		try {
			input = new BufferedReader(new FileReader(TiHubConstant.getDISSIORName()));
			// log.info(TiHubConstant.getDISSIORName());
			ior = input.readLine();
			obj = TiHubCommonCorba.getOrb().string_to_object(ior);
			demDiss = DEM_DISSHelper.narrow(obj);
			// log.info("get Dissemination Server CORBA Server success");
		} catch (final Exception e) {
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubVBJUtility.getDISSCorbaServer "+e.toString());
			// log.info("get Dissemination Server CORBA Server not success");
			// e.printStackTrace();
		} 

		return demDiss;
	}
}
