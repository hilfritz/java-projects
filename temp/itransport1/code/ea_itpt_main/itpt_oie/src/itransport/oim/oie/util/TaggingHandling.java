package itransport.oim.oie.util;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.Equip_Tagging;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.ope.DB_EA_Equip_Tagging;
import itransport.oim.oie.db.ope.DB_EMAS_Equip_Tagging;
import itransport.oim.oie.intf.emas.EMAS_RC_Tagging_Item;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Keep all tagging information in this buffer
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
public class TaggingHandling {
	private static Logger log = Logger.getLogger(TaggingHandling.class);
	public static Map<String, Equip_Tagging> _buffer = new HashMap<String, Equip_Tagging>();

	public static final short TAGGED_NO = 1;
	public static final short TAGGED_YES2 = 2;
	public static final short TAGGED_YES3 = 3;

	private static int _tagged_count = 0;

	// Added, April 01, 2004, a tagging control acked by emas, so we set tagging
	// status
	// NOTE: now it is different from previous design that tagging status
	// changed on getting
	// it from RT attribute--- Chen Gang
	public static void taggingAcked(EMAS_RC_Tagging_Item item) {
		log.debug("TaggingHandling.taggingAcked, item=" + item.toString());

		Equip_Tagging newData = new Equip_Tagging();
		newData.comments = item.getComments();
		newData.equipID = item.getEquipID();
		newData.tagging = item.getTagging();
		newData.userID = item.getUserID();

		Equip_Tagging oldData = readFromBuffer(newData.equipID);
		taggingCountChange(newData, oldData);
	}

	private static synchronized void addToBuffer(Equip_Tagging data) {
		_buffer.put(data.equipID, data); // overwrite any old value if any
		saveToDB(data);
	}

	private static synchronized Equip_Tagging readFromBuffer(String equip_id) {
		return _buffer.get(equip_id);
	}

	// April 01, 2004, next function modified because we now set tagging status
	// after ack got.---Chne Gang.
	public static void updateTagging(String equip_id, String newValue, String comments, String user) {
		// tagging status comes from RT Attribute
		log.debug("TaggingHandling.updateTagging, equip_id=" + equip_id + ",newValue=" + newValue + ", comments="
				+ comments + ", user=" + user);
		short tagging;
		try {
			tagging = Short.parseShort(newValue);
		} catch (NumberFormatException e) {
			ErrorHandling.MiscError("Tagging Value Should Be A Short Number, new Value=" + newValue, e);
			return;
		}

		if (tagging != TAGGED_NO && tagging != TAGGED_YES2 && tagging != TAGGED_YES3) {
			log.debug("Invalid Tagging Value Will Be Ignored, Equip ID=" + equip_id + ",Value=" + newValue);
			return;
		}

		Equip_Tagging oldData = readFromBuffer(equip_id);
		Equip_Tagging newData = new Equip_Tagging(equip_id, tagging, comments, user); // userID;
		taggingCountChange(newData, oldData);
	}

	private static synchronized void taggingCountChange(Equip_Tagging newData, Equip_Tagging oldData) {
		// if the tagging is a new one
		if (oldData == null) {
			addToBuffer(newData);
			if (isTagged(newData)) {
				incCount();
			}
			return;
		}

		// the new data is different, add the new tagging value into buffer
		addToBuffer(newData);
		if (!isTagged(oldData) && isTagged(newData)) {
			// not tagged --->tagged
			incCount();
		}
		if (isTagged(oldData) && !isTagged(newData)) {
			// tagged-->not tagged
			decCount();
		}
	}

	private static void saveToDB(Equip_Tagging data) {
		try {
			DB_EMAS_Equip_Tagging.save(data.userID, data.equipID, String.valueOf(data.tagging), data.comments);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public static boolean isTagged(String equip_id) {
		// if a equipment is tagged, it's tagging status should be "2" or "3"
		Equip_Tagging data = readFromBuffer(equip_id);
		if (data == null) {
			return false;
		} else {
			return isTagged(data);
		}
	}

	public static Equip_Tagging getTag(String equip_id) {
		Equip_Tagging data = readFromBuffer(equip_id);
		if (data != null) {
			return data;
		} else {
			return new Equip_Tagging(equip_id, TAGGED_NO, "", ""); // userID;
		}
	}

	public static String getTaggingValue(String equip_id) {
		Equip_Tagging data = readFromBuffer(equip_id);
		if (data != null) {
			return String.valueOf(data.tagging);
		} else {
			return String.valueOf(TAGGED_NO);
		}
	}

	// return equip id list which are tagged--Mar. 03, 2004, Chen Gang
	public static synchronized String[] getTaggedEqtIDList() {
		List<String> list = new LinkedList<String>();
		Iterator<Equip_Tagging> it = _buffer.values().iterator();
		while (it.hasNext()) {
			Equip_Tagging data = it.next();
			if (data.tagging == TAGGED_YES2 || data.tagging == TAGGED_YES3) {
				list.add(data.equipID);
			}
		}
		return list.toArray(new String[0]);
	}

	private static synchronized void incCount() {
		// exist==0, no tagged equipment, 1--one or more equipment tagged
		_tagged_count++;
		if (_tagged_count == 1) {
			CorbaEventChannel.taggingUpdate((short) 1);
		}
	}

	private static synchronized void decCount() {
		// exist==0, no tagged equipment, 1--one or more equipment tagged
		_tagged_count--;
		if (_tagged_count == 0) {
			CorbaEventChannel.taggingUpdate((short) 0);
		}
	}

	public static synchronized void informIW() {
		if (_tagged_count > 0) {
			CorbaEventChannel.taggingUpdate((short) 1);
		} else {
			CorbaEventChannel.taggingUpdate((short) 0);
		}
	}

	private static boolean isTagged(Equip_Tagging data) {
		return data.tagging == TAGGED_YES2 || data.tagging == TAGGED_YES3;
	}

	public static synchronized void initBufferFromDB() {
		itransport.Equip_Tagging[] data = DB_EMAS_Equip_Tagging.readFromDB();
		for (int i = 0; i < data.length; i++) {
			_buffer.put(data[i].equipID, data[i]);
			// remember the total number of tagged equip
			if (isTagged(data[i])) {
				_tagged_count++;
			}
		}

		data = DB_EA_Equip_Tagging.readFromDB();
		for (int i = 0; i < data.length; i++) {
			_buffer.put(data[i].equipID, data[i]);
			// remember the total number of tagged equip
			if (isTagged(data[i])) {
				_tagged_count++;
			}
		}

	}
}
