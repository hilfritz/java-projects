package itransport.tpeg;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.logic.tags.PositionTag;

import java.io.ByteArrayOutputStream;

public class test {
	public static void main(String args[]) {

		try {
			TpegIncidentDO incident = new TpegIncidentDO();
			incident.setLaneBlockage("22222111129");
			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			PositionTag.generatePositionTag(byteArrayOutputStream, incident);

			System.out.println("START");
			byteArrayOutputStream.writeTo(System.out);
			System.out.println("END");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
