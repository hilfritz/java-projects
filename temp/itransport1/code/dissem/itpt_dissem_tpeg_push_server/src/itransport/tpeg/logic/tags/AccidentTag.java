package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class AccidentTag {
	/**
	 * Generate the tag for TPEG accidents
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @throws Exception
	 */
	public static void
			generateAccidentsTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident) throws Exception {
		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_NUMBER_OF, "1");
		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_ACCIDENTS,
				attributes).getBytes());

		PositionTag.generatePositionTag(byteArrayOutputStream, incident);

		VehiclesTag.generateAccidentsVehiclesTag(byteArrayOutputStream, incident);

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_ACCIDENTS).getBytes());
	}
}
