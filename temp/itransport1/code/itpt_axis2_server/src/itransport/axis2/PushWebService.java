package itransport.axis2;

import javax.activation.DataHandler;
import javax.activation.FileDataSource;

import org.apache.log4j.Logger;

public class PushWebService {
	private static final Logger	log			= Logger.getLogger(PushWebService.class);
	private static final String	IMAGE_URL	= "/usr/local/itransport/dissem/axis2/images/image.bmp";

	public Incident[] getIncident() {
		Incident[] output = null;
		try {
			output = new Incident[5];

			for (int i = 0; i < output.length; i++) {
				output[i] = new Incident();
				output[i].setMsg("Accident at AYE " + i);
				output[i].setRoadName("AYE");
				output[i].setType(0);
				output[i].setStartXCoor(123.22);
				output[i].setStartYCoor(123.22);
				output[i].setEndXCoor(123.22);
				output[i].setEndYCoor(123.22);
				output[i].setDownLinkId(33221);
				output[i].setUpLinkId(33221);
			}
		} catch (Exception ex) {
			log.error("Error in getIncident", ex);
			output = null;
		}

		return output;
	}

	public FileWrapper getImage() {
		FileWrapper fileWrapper = null;
		try {
			FileDataSource dataSource = new FileDataSource(IMAGE_URL);
			DataHandler fileDataHandler = new DataHandler(dataSource);

			// Put inside wrapper which will preserve the filename
			fileWrapper = new FileWrapper();
			fileWrapper.setFile(fileDataHandler);
			fileWrapper.setFilename(dataSource.getName());
		} catch (Exception ex) {
			log.error("Error in getImage", ex);
			fileWrapper = null;
		}

		return fileWrapper;
	}
}
