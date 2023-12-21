package itransport.tem.test;

import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.structTEMIR;
import itransport.tem.demtem.corba.DEM_TEMImpl;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ruleengine.TEMEventDetail;
import itransport.tem.ruleengine.db.TEMPlanDBSender;
import itransport.tem.utils.TEMPpty;

public class EaIrTest {
	private static TEMPpty temPpty;
	private static final Log LOG = LogFactory.getLog(EaIrTest.class);

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// load the properties
		String[] args2 = null;

		temPpty = new TEMPpty(args[0]);
		LOG.trace("Properties loaded. " + temPpty.toString());

		args2 = new String[args.length - 1];
		for (int i = 1; i < args.length; i++) {
			args2[i - 1] = args[i];
		}

		// load the IR from the DB
		try {

			// in itrdev.tem_event_test: ir 22, 23, 24, 25
			Hashtable htEvents = TestMain.getEventsFromDB(args2);
			Hashtable htMains = new Hashtable();
			structTEMIR[] listIr = new structTEMIR[4];
			Enumeration enumeration = htEvents.keys();
			TEMEventDetail theEvent = null;
			int index = 0;
			Integer intDispIrId = new Integer(-99);
			while (enumeration.hasMoreElements()) {
				theEvent = (TEMEventDetail) htEvents.get(enumeration.nextElement());
				theEvent.setEaId("EAC_0");

				if (theEvent.getDisplayLinkIrId() < 0) {

					structTEMIR structIR = TEMNoCorba.constructTEMIR(theEvent);

					htMains.put(new Integer(theEvent.getIrId()), structIR);
				} else {
					intDispIrId = new Integer(theEvent.getDisplayLinkIrId());
					// objList.setAffectedEqtEAJunction(theEvent);
					structTEMIR structIR = TEMNoCorba.constructTEMIR(theEvent);
					listIr[index] = structIR;
					index++;
				}

			}

			if (htMains.containsKey(intDispIrId)) {
				structTEMIR mainJctIr = (structTEMIR) htMains.remove(intDispIrId);

				listIr[index] = mainJctIr;
				index++;
			}

			TEMEngine engineTEM = new TEMEngine(2);

			// set the plan sender to be into the database (IP_TEM)
			TEMEngine.setTEMSender(new TEMPlanDBSender());
			DEM_TEMImpl demTem = new DEM_TEMImpl();

			if (listIr.length > 0 && listIr[0] != null)
				demTem.DI_IRList_New(listIr);
			// demTem.DI_IRList_Update(listIr);

			Integer[] strArray = new Integer[htMains.size()];
			Enumeration keys = htMains.keys();
			int i = 0;
			while (keys.hasMoreElements()) {
				strArray[i] = (Integer) keys.nextElement();
				i = i + 1;
			}

			List list = Arrays.asList(strArray);
			Collections.sort(list);
			Iterator enMainsElem = list.iterator();
			while (enMainsElem.hasNext()) {
				demTem.DI_IR_New((structTEMIR) htMains.get(enMainsElem.next()));
			}
			System.out.println("loaded successfully");

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
