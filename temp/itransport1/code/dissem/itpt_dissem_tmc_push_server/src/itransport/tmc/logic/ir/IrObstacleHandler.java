package itransport.tmc.logic.ir;

import itransport.tmc.dataobject.TmcIncidentDO;
import itransport.tmc.dataobject.TmcIrTypeMapping;
import itransport.tmc.dataobject.TmcLocationCode;
import itransport.tmc.logic.TmcXmlTagGenerator;

import java.io.ByteArrayOutputStream;
import java.util.HashSet;

/**
 * This class will handle for Obstacle IR Type
 * 
 * @author kokkuan.ang
 * 
 */
public class IrObstacleHandler {
	private static final HashSet<Integer>	numOfVehicleAsQuantifier	= new HashSet<Integer>();
	private static final HashSet<Integer>	numOfObjectAsQuantifier		= new HashSet<Integer>();
	private static final HashSet<Integer>	dynamicEvent				= new HashSet<Integer>();

	static {
		numOfVehicleAsQuantifier.add(13);

		numOfObjectAsQuantifier.add(0);
		numOfObjectAsQuantifier.add(7);
		numOfObjectAsQuantifier.add(8);

		dynamicEvent.add(0);
		dynamicEvent.add(3);
		dynamicEvent.add(7);
		dynamicEvent.add(8);
		dynamicEvent.add(10);
		dynamicEvent.add(11);
		dynamicEvent.add(12);
		dynamicEvent.add(13);
	}

	public static
			int
			handleObstacleAlertC(ByteArrayOutputStream byteArrayOutputStream, TmcIncidentDO incident,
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

		if (numOfVehicleAsQuantifier.contains(irSubType)) {
			return "" + Math.max(1, incident.getNumOfVeh());
		} else if (numOfObjectAsQuantifier.contains(irSubType)) {
			return "1";
		} else {
			return "";
		}
	}

}
