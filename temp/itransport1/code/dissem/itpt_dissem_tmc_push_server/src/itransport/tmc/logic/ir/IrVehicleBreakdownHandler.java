package itransport.tmc.logic.ir;

import itransport.tmc.dataobject.TmcIncidentDO;
import itransport.tmc.dataobject.TmcIrTypeMapping;
import itransport.tmc.dataobject.TmcLocationCode;
import itransport.tmc.logic.TmcXmlTagGenerator;

import java.io.ByteArrayOutputStream;
import java.util.HashSet;

/**
 * This class will handle for Vehicle Breakdown IR Type
 * 
 * @author kokkuan.ang
 * 
 */
public class IrVehicleBreakdownHandler {
	private static final HashSet<Integer>	numOfVehicleAsQuantifier	= new HashSet<Integer>();

	static {
		numOfVehicleAsQuantifier.add(0);
		numOfVehicleAsQuantifier.add(1);
		numOfVehicleAsQuantifier.add(2);
		numOfVehicleAsQuantifier.add(3);
		numOfVehicleAsQuantifier.add(4);
	}

	public static int handleVehicleBreakdownAlertC(ByteArrayOutputStream byteArrayOutputStream, TmcIncidentDO incident,
													TmcIrTypeMapping irTypeMapping, TmcLocationCode locationCode,
													int seqId) throws Exception {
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
			return "" + Math.max(incident.getNumOfVeh(), 1);
		} else {
			return "1";
		}
	}
}
