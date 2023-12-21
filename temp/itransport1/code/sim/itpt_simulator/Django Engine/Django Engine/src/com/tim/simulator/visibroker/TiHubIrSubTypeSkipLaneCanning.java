package com.tim.simulator.visibroker;

import java.util.HashMap;
import java.util.HashSet;

import org.apache.log4j.Logger;

/**
 * This class will store the list of Incident Type/Sub Type that skip canning of
 * lane blockage
 * 
 * @author kokkuan.ang
 * 
 */
public class TiHubIrSubTypeSkipLaneCanning {
	private static final Logger log = Logger.getLogger(TiHubIrSubTypeSkipLaneCanning.class);
	
	private static final HashMap<Integer, HashSet<Integer>>	irSubTypeSkipLaneCanning	= new HashMap<Integer, HashSet<Integer>>();

	public static void init(String configString) {

		synchronized (irSubTypeSkipLaneCanning) {
			irSubTypeSkipLaneCanning.clear();

			log.info("IR_SUB_TYPE_SKIP_LANE_CANNING: " + configString);

			// Only process if configured
			if (configString.length() > 0) {
				String[] irTypeSets = configString.split(";");

				// Process the IR Types
				for (String irTypeSet : irTypeSets) {
					String[] temp = irTypeSet.split("=");

					int irType = Integer.parseInt(temp[0]);
					String[] irSubTypeSets = temp[1].split(",");

					// Process the IR Sub Types
					HashSet<Integer> irSubTypes = new HashSet<Integer>();
					for (String subType : irSubTypeSets) {
						irSubTypes.add(Integer.parseInt(subType));
					}

					irSubTypeSkipLaneCanning.put(irType, irSubTypes);
				}
			}
		}
	}

	/**
	 * Check if the IR Type/Sub Type is allowed to skip lane blockage canning
	 * 
	 * @param irType
	 * @param irSubType
	 * @return
	 */
	public static boolean isIrTypeSubTypeSkipLaneCanning(int irType, int irSubType) {

		synchronized (irSubTypeSkipLaneCanning) {

			// Try to get the IR Type
			HashSet<Integer> irSubTypes = irSubTypeSkipLaneCanning.get(irType);
			if (irSubTypes != null) {
				// Try to get the IR Sub Type
				return irSubTypes.contains(irSubType);
			} else {
				return false;
			}
		}
	}
}
