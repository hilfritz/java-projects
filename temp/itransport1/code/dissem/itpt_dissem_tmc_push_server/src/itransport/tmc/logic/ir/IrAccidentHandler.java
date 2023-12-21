package itransport.tmc.logic.ir;

import itransport.tmc.dataobject.TmcIncidentDO;
import itransport.tmc.dataobject.TmcIrTypeMapping;
import itransport.tmc.dataobject.TmcLocationCode;
import itransport.tmc.logic.TmcXmlTagGenerator;

import java.io.ByteArrayOutputStream;
import java.util.HashSet;

/**
 * This class will handle for Accident IR Type
 * 
 * @author kokkuan.ang
 * 
 */
public class IrAccidentHandler {
	private static final HashSet<Integer>	numOfVehAsQuantifier		= new HashSet<Integer>();
	private static final HashSet<Integer>	numOfAccidentAsQuantifier	= new HashSet<Integer>();
	private static final HashSet<Integer>	twoVehAsQuantifier			= new HashSet<Integer>();

	static {
		numOfVehAsQuantifier.add(0);
		numOfVehAsQuantifier.add(1);
		numOfVehAsQuantifier.add(2);

		twoVehAsQuantifier.add(7);

		numOfAccidentAsQuantifier.add(8);
	}

	public static
			int
			handleAccidentAlertC(ByteArrayOutputStream byteArrayOutputStream, TmcIncidentDO incident,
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

		if (numOfVehAsQuantifier.contains(irSubType)) {
			return "" + Math.max(1, incident.getNumOfVeh());
		} else if (numOfAccidentAsQuantifier.contains(irSubType)) {
			return "1";
		} else if (twoVehAsQuantifier.contains(irSubType)) {
			return "2";
		} else {
			return "";
		}
	}

}
