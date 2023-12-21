package itransport.oim.oie.ap;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import itransport.structAPCmd;
import itransport.oim.oie.corba.client.CorbaClientEMAS;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: AP comes from EMAS 1 bye 1 message from EMAS interface 2. This
 * class used to hold ELS ID, IR ID, AP ID and detail information for a given AP
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 * @see AP_Receiveing_Buffer
 */

public class AP_Msg_Wrapper {
	int _els_id;
	int _ap_id;
	int _ir_id;

	short _numCtrl;
	short _numFax;
	short _numPage;
	short _numPhone;

	short _cntCtrl;
	short _cntFax;
	short _cntPage;
	short _cntPhone;

	List<structAPCmd> list = new LinkedList<structAPCmd>();
	long _start_time;
	short _index;

	AP_Msg_Wrapper(int els_id, int ap_id, int ir_id, short numControl, short numFax, short numPaging, short numPhone) {
		_els_id = els_id;
		_ap_id = ap_id;
		_ir_id = ir_id;

		_numCtrl = numControl;
		_numFax = numFax;
		_numPage = numPaging;
		_numPhone = numPhone;

		_cntCtrl = 0;
		_cntFax = 0;
		_cntPage = 0;
		_cntPhone = 0;
		_index = 0;

		_start_time = System.currentTimeMillis();
	}

	boolean verify() {
		return _numCtrl == _cntCtrl && _numFax == _cntFax && _numPage == _cntPage && _numPhone == _cntPhone;
	}

	String getNumInfo() {
		StringBuffer sb = new StringBuffer();
		sb.append("AP_Msg_Wrapper, ELS ID=");
		sb.append(_els_id);
		sb.append("AP ID=");
		sb.append(_ap_id);
		sb.append("IR ID=");
		sb.append(_ir_id);
		sb.append("\n");

		sb.append("Ctrl Count=");
		sb.append(_cntCtrl);
		sb.append(", Expecting ");
		sb.append(_numCtrl);

		sb.append("\nFax Count=");
		sb.append(_cntFax);
		sb.append(", Expecting ");
		sb.append(_numFax);

		sb.append("\nPage Count=");
		sb.append(_cntPage);
		sb.append(", Expecting ");
		sb.append(_numPage);

		sb.append("\nPhone Count=");
		sb.append(_cntPhone);
		sb.append(", Expecting ");
		sb.append(_numPhone);

		return sb.toString();
	}

	void addFax(structAPCmd cmd) {
		cmd.cmd_status = "OA";
		cmd.cmd_id = String.valueOf(_index++);
		list.add(cmd);
		_cntFax++;
	}

	void addPage(structAPCmd cmd) {
		cmd.cmd_status = "OA";
		cmd.cmd_id = String.valueOf(_index++);
		list.add(cmd);
		_cntPage++;
	}

	void addPhone(structAPCmd cmd) {
		cmd.cmd_status = "OA";
		cmd.cmd_id = String.valueOf(_index++);
		list.add(cmd);
		_cntPhone++;
	}

	void addCtrl(structAPCmd cmd) {
		cmd.cmd_status = "OA";
		cmd.cmd_id = String.valueOf(_index++);
		list.add(cmd);
		_cntCtrl++;
	}

	void sendRejectAll() {
		Iterator<structAPCmd> it = list.iterator();
		while (it.hasNext()) {
			structAPCmd cmd = it.next();
			CorbaClientEMAS.OE_APAck(_ap_id, _els_id, cmd.req_id, "R");
		}
	}

	structAPCmd[] getCmdList() {
		return list.toArray(new structAPCmd[0]);
	}

	String getID() {
		return _els_id + "_" + _ap_id;
	}

	static String getID(int els_id, int ap_id) {
		return els_id + "_" + ap_id;
	}

	int getELSID() {
		return _els_id;
	}

	int getAPID() {
		return _ap_id;
	}

	int getIRID() {
		return _ir_id;
	}

	void resetTime() {
		_start_time = System.currentTimeMillis();
	}

	boolean timeout(int length) {
		long term = System.currentTimeMillis() - _start_time;
		return (term / 1000 > length);
	}
}
