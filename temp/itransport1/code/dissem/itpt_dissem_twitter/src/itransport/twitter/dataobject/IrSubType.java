package itransport.twitter.dataobject;

import java.util.HashMap;

public class IrSubType {
	private HashMap<Integer, Integer>	subTypes	= new HashMap<Integer, Integer>();

	/**
	 * Add subType
	 * 
	 * @param subType
	 */
	public void addSubType(Integer subType) {
		subTypes.put(subType, subType);
	}

	/**
	 * Check whether subType exists
	 * 
	 * @param subType
	 * @return
	 */
	public boolean contains(Integer subType) {
		return subTypes.containsKey(subType);
	}
}
