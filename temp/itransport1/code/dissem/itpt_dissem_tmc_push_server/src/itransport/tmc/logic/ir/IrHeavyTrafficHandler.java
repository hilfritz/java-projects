package itransport.tmc.logic.ir;

import itransport.tmc.dataobject.TmcIncidentDO;
import itransport.tmc.dataobject.TmcIrTypeMapping;
import itransport.tmc.dataobject.TmcLocationCode;
import itransport.tmc.logic.TmcXmlTagGenerator;

import java.io.ByteArrayOutputStream;

/**
 * This class will handle for Heavy Traffic IR Type
 * 
 * @author kokkuan.ang
 * 
 */
public class IrHeavyTrafficHandler {

	public static
			int
			handleHeavyTrafficAlertC(ByteArrayOutputStream byteArrayOutputStream, TmcIncidentDO incident,
										TmcIrTypeMapping irTypeMapping, TmcLocationCode locationCode, int seqId)
																												throws Exception {
		String updateClassId = "" + irTypeMapping.getTmcUpdateClass();
		String eventCode = "" + irTypeMapping.getTmcEventCode();
		String quantifier = "";

		TmcXmlTagGenerator.generateAlertC(byteArrayOutputStream,
				seqId,
				updateClassId,
				locationCode,
				eventCode,
				quantifier);

		seqId++;
		return seqId;
	}

}
