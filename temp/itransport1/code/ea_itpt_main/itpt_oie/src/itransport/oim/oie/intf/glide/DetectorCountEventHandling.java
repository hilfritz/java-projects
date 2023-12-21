package itransport.oim.oie.intf.glide;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.oim.oie.db.ope.DB_LinkID_Glide;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: GLIDE passes detector count, OIE sum up all detector count on
 * every link ID
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */
class DetectorVolStructWrapper {
	private List<itransport.DetectorCountStruct> _list = new LinkedList<itransport.DetectorCountStruct>();
	int _linkID;
	int _linkVol;

	DetectorVolStructWrapper(int linkID) {
		_linkID = linkID;
		_linkVol = 0;
	}

	/**
	 * Add element to list Yang xiaobo Modified 01/05/2006
	 * 
	 * @param detID
	 * @param vol
	 */

	void add(byte detID, short vol) {
		// add up vol of this detector id to linkVol (sum of all detectors of a
		// link id)
		// int deltaVol = vol * 12; //5 min data changed to 1 hour data

		// int deltaVol = vol * 4; //done by wdy on 20040825 because the glide
		// change the frequency to 15 minutes
		int deltaVol = vol * 12; // 5 min data changed to 1 hour data , version
									// 6.15
		itransport.DetectorCountStruct det = new itransport.DetectorCountStruct(detID, vol);
		_linkVol += deltaVol;
		_list.add(det);
	}

	itransport.DetectorCountStruct[] getArray() { // DetectorVolStruct
		return _list.toArray(new itransport.DetectorCountStruct[0]);
	}

	void release() {
		_list.clear();
		_list = null;
	}
}

public class DetectorCountEventHandling {
	private static Logger log = Logger.getLogger(DetectorCountEventHandling.class);

	/**
	 * sum up all dector volumn of a given link ID
	 * 
	 * @param data SiteDetectorCountStruct
	 * @return SiteVolStruct[]
	 */
	public static itransport.SiteVolStruct[] handle(itransport.SiteDetectorCountStruct data) {
		// comes from GLIDE (DetectorCountEvent) to OI

		// the buffer will hold detector vol of a given link id, which is found
		// from (site id+"_"+det)
		HashMap<Integer, DetectorVolStructWrapper> map = new HashMap<Integer, DetectorVolStructWrapper>();

		itransport.DetectorCountStruct[] dets = data.detCounts;
		for (int i = 0; i < dets.length; i++) {
			if (DB_LinkID_Glide.isDuplicate(data.siteId, dets[i].detId)) {
				continue;
			}
			// //changeFormat(dets[i]); Only do once
			int linkID = DB_LinkID_Glide.getLinkID(data.siteId, dets[i].detId);
			if (linkID != DB_LinkID_Glide.INVALIDATE_LINK_ID) {
				Integer key = new Integer(linkID);
				if (!map.containsKey(key)) {
					// a new link id need to be found
					DetectorVolStructWrapper wrapper = new DetectorVolStructWrapper(linkID);
					wrapper.add(dets[i].detId, dets[i].detCount);
					map.put(key, wrapper);
				} else {
					// the link id already in the buffer
					DetectorVolStructWrapper wrapper = map.get(key);
					wrapper.add(dets[i].detId, dets[i].detCount);
				}
			}
		}
		// now we have all information need to transfer buffer into
		// structLkVol[]
		return toLkVol(map);
	}

	/**
	 * Yang xiaobo To change itransport.SiteVolStruct[] stucture 01/05/2006
	 * 
	 * @param map
	 * @return
	 */

	private static itransport.SiteVolStruct[] toLkVol(HashMap<Integer, DetectorVolStructWrapper> map) {

		DetectorVolStructWrapper[] wrappers = map.values().toArray(new DetectorVolStructWrapper[0]);

		itransport.SiteVolStruct[] ret = new itransport.SiteVolStruct[wrappers.length];

		for (int i = 0; i < ret.length; i++) {
			ret[i] = new itransport.SiteVolStruct(wrappers[i]._linkID, wrappers[i]._linkVol);
		}
		return ret;
	}

	/**
	 * filterDetectorCounts Yang xiaobo
	 * 
	 * @param data DetectorCountStruct[]
	 * @return DetectorCountStruct[] version 6.34 a volume 2047 indicates that the
	 *         detecort had a DA alarm a volume 2046 indicates that the volume
	 *         record was not received
	 */

	public static itransport.DetectorCountStruct[] filterDetectorCounts(itransport.DetectorCountStruct[] data) {

		List<itransport.DetectorCountStruct> list = new LinkedList<itransport.DetectorCountStruct>();

		for (int i = 0; i < data.length; i++) {
			if ((data[i].detCount != 2047) && (data[i].detCount != 2046))
				list.add(data[i]);
		}
		itransport.DetectorCountStruct[] newdata = list.toArray(new itransport.DetectorCountStruct[0]);

		int filteredNum = data.length - newdata.length;
		if (filteredNum > 0)
			log.debug("DetectorCountEventHandling.filterDetectorCounts filtered data number = " + filteredNum);

		return newdata;

	}

//	public static void main(String[] args) {
//		itransport.DetectorCountStruct det = new itransport.DetectorCountStruct();
//		det.detCount = (short) -1;
//		System.out.println(det.detCount);
//
//		System.out.println(((det.detCount << 1) >> 1) & 0xffff);
//
//		System.out.println(det.detCount);
//
//	}

}
