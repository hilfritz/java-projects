package itransport.tpeg.logic.tags;

import itransport.tpeg.dataobject.TpegIncidentDO;
import itransport.tpeg.dataobject.TpegIrTypeMapping;
import itransport.tpeg.logic.TpegXmlTagGenerator;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public class WeatherTag {

	/**
	 * Generate the tag for TPEG weather
	 * 
	 * @param byteArrayOutputStream
	 * @param incident
	 * @param irTypeMapping
	 * @throws Exception
	 */
	public static void generateWeatherTag(ByteArrayOutputStream byteArrayOutputStream, TpegIncidentDO incident,
											TpegIrTypeMapping irTypeMapping) throws Exception {

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlStartTagWithNewLine(TpegConstants.TPEG_TAG_WEATHER, null)
														.getBytes());

		HashMap<String, String> attributes = TpegUtil.getNewLinkedHashMap();

		switch (irTypeMapping.getIrType()) {
			case TpegConstants.IR_TYPE_WEATHER:
				switch (irTypeMapping.getIrSubType()) {
					case 1:
						attributes.put(TpegConstants.TPEG_ATTRIBUTE_WIND_PROBLEM, "&rtm30_255;");
						break;
				}
				break;
		}
		attributes.put(TpegConstants.TPEG_ATTRIBUTE_WIND_SPEED, "50");

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlTagWithoutValue(TpegConstants.TPEG_TAG_WIND, attributes)
														.getBytes());

		byteArrayOutputStream.write(TpegXmlTagGenerator.getXmlEndTag(TpegConstants.TPEG_TAG_WEATHER).getBytes());
	}
}
