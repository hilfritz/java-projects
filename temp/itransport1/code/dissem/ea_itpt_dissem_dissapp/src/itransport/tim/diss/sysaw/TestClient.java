package itransport.tim.diss.sysaw;

import itransport.sysaw.corba.DissemUser;
import itransport.tim.diss.DEM_DISSImpl;

public class TestClient implements Runnable {
	private DEM_DISSImpl	dissemCorba	= null;

	public TestClient(DEM_DISSImpl dEM_DISSServant) {
		dissemCorba = dEM_DISSServant;
	}

	@Override
	public void run() {
		try {
			System.out.println("Starting TestClient");

			System.out.println("Testing DD_CreateDissemUser");

			DissemUser updatedUser = new DissemUser();
			updatedUser.name = "test99";
			updatedUser.password = "pass77";
			updatedUser.ipAddress = "132.103.12.1";
			updatedUser.portNumber = 1234;
			updatedUser.dataTypes = new String[] {"XML_TD", "XML_IC"};
			updatedUser.cameraIDs = new String[] {};
			updatedUser.staticFiles = new String[] {"STATIC_roadltasegment.txt"};

			//int result = dissemCorba.DD_CreateDissemUser("PUSH", updatedUser);
			
			int result = dissemCorba.DD_UpdateDissemUser("PUSH", updatedUser);

			System.out.println("result:" + result);

			System.out.println("Done! DD_CreateDissemUser");
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			System.out.println("Ending TestClient");
		}

	}
}
