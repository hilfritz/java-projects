package itransport.tmc.logic.ir;

import itransport.tmc.dataobject.TmcIncidentDO;
import itransport.tmc.dataobject.TmcIrTypeMapping;
import itransport.tmc.dataobject.TmcLocationCode;
import itransport.tmc.logic.TmcXmlTagGenerator;

import java.io.ByteArrayOutputStream;
import java.util.HashSet;

/**
 * This class will handle for Roadwork IR Type
 * 
 * @author kokkuan.ang
 * 
 */
public class IrRoadworkHandler {
	private static final HashSet<Integer>	numOfRoadworkAsQuantifier	= new HashSet<Integer>();
	private static final HashSet<Integer>	longerEvent					= new HashSet<Integer>();

	static {
		numOfRoadworkAsQuantifier.add(0);
		numOfRoadworkAsQuantifier.add(1);
		numOfRoadworkAsQuantifier.add(2);
		numOfRoadworkAsQuantifier.add(3);
		numOfRoadworkAsQuantifier.add(4);
		numOfRoadworkAsQuantifier.add(5);
		numOfRoadworkAsQuantifier.add(6);
		numOfRoadworkAsQuantifier.add(7);
		numOfRoadworkAsQuantifier.add(8);

		longerEvent.add(3);
		longerEvent.add(5);
	}

	public static
			int
			handleRoadworkAlertC(ByteArrayOutputStream byteArrayOutputStream, TmcIncidentDO incident,
									TmcIrTypeMapping irTypeMapping, TmcLocationCode locationCode, int seqId)
																											throws Exception {
		String updateClassId = "" + irTypeMapping.getTmcUpdateClass();
		String eventCode = "" + irTypeMapping.getTmcEventCode();
		String quantifier = getQuantifier(incident, irTypeMapping);

		TmcXmlTagGenerator.generateAlertC(byteArrayOutputStream,
				seqId,
				updateClassId,
				locationCode,
				eventCode,
				quantifier);

		seqId++;
		return seqId;
	}

	/**
	 * Return the quantifier for the TMC Event
	 * 
	 * @param incident
	 * @param irTypeMapping
	 * @return
	 */
	private static String getQuantifier(TmcIncidentDO incident, TmcIrTypeMapping irTypeMapping) {
		int irSubType = irTypeMapping.getIrSubType();

		if (numOfRoadworkAsQuantifier.contains(irSubType)) {
			return "1";
		} else {
			return "";
		}
	}

}
