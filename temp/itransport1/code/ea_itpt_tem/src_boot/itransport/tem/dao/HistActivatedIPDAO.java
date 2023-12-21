package itransport.tem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.businessobject.HistActivatedIPCmd;
import itransport.tem.businessobject.HistCLLock;
import itransport.tem.businessobject.HistFaxCmd;
import itransport.tem.businessobject.HistFisSign;
import itransport.tem.businessobject.HistFmsSign;
import itransport.tem.businessobject.HistKPESign;
import itransport.tem.businessobject.HistLPLock;
import itransport.tem.businessobject.HistLUSSign;
import itransport.tem.businessobject.HistPageCmd;
import itransport.tem.businessobject.HistPhoneCmd;
import itransport.tem.businessobject.HistSPLock;
import itransport.tem.businessobject.HistTEDSign;
import itransport.tem.businessobject.HistTIDSign;
import itransport.tem.businessobject.HistTMDSign;
import itransport.tem.businessobject.HistTSDSign;
import itransport.tem.businessobject.HistTTDSign;
import itransport.tem.businessobject.IpTem;
import itransport.tem.exception.DAORuntimeException;
import itransport.tem.exception.ObjectNotFoundException;
import itransport.tem.ime.TEMException;

public class HistActivatedIPDAO {
	private static final Log LOG = LogFactory.getLog(HistActivatedIPDAO.class);

	static public HistActivatedIPCmd findByIP(final int irId, final int ipId) throws TEMException, DAORuntimeException,
			ObjectNotFoundException {
		Collection result = null;
		ResultSet resultSet = null;
		PreparedStatement stmtSelect = null;
		final Connection conn = UtilDAO.getHistDBConnection();
		HistActivatedIPCmd thePlan = null;

		try {
			final StringBuffer sbSelect = new StringBuffer(80);

			sbSelect
					.append("SELECT distinct tab1.IR_ID, tab1.IP_ID, trunc(tab1.ACTIVATED_DATE), tab2.EQT_CTRL_TYPE, tab2.EQT_SITE_ID, tab2.CMD_LIST,  tab2.CMD_ID, tab2.SYS_ID, tab2.ACK ");
			sbSelect.append("FROM DBO.HIST_ACTIVATED_IP tab1, table(tab1.activated_ip) tab2 ");
			sbSelect.append("WHERE tab1.IR_ID = ? ");
			sbSelect.append("AND tab1.IP_ID = ?");

			stmtSelect = conn.prepareStatement(sbSelect.toString());

			stmtSelect.setInt(1, irId);
			stmtSelect.setInt(2, ipId);

			resultSet = stmtSelect.executeQuery();
			thePlan = buildPlan(resultSet);

		} catch (final SQLException ex) {
			LOG.error("SQLException in PlanDAO.findByIR " + ex.getMessage());
			throw new DAORuntimeException("Exception in PlanDAO.findByIR for IR " + irId + ": " + ex.getMessage());
		} finally {
			UtilDAO.closeStatement(stmtSelect);
			UtilDAO.closeResultSet(resultSet);
			UtilDAO.closeDBConnection(conn);
		}

		return thePlan;

	}

	static public Collection findByIR(final int irId) throws TEMException, DAORuntimeException, ObjectNotFoundException {
		Collection result = null;
		ResultSet resultSet = null;
		PreparedStatement stmtSelect = null;
		final Connection conn = UtilDAO.getOpeDBConnection();

		try {
			final StringBuffer sbSelect = new StringBuffer(80);

			sbSelect
					.append("SELECT distinct tab1.IR_ID, tab1.IP_ID, trunc(tab1.ACTIVATED_DATE), tab2.EQT_CTRL_TYPE, tab2.EQT_SITE_ID, tab2.CMD_LIST,  tab2.SYS_ID, tab2.ACK ");
			sbSelect.append("FROM DBO.HIST_ACTIVATED_IP tab1, table(tab1.activated_ip) tab2 ");
			sbSelect.append(" WHERE IR_ID = ? ");
			sbSelect.append(" ORDER BY IP_ID ");

			stmtSelect = conn.prepareStatement(sbSelect.toString());

			stmtSelect.setInt(1, irId);

			resultSet = stmtSelect.executeQuery();
			result = makePlanObjectFromResultSet(resultSet);

		} catch (final SQLException ex) {
			LOG.error("SQLException in PlanDAO.findByIR " + ex.getMessage());
			throw new DAORuntimeException("Exception in PlanDAO.findByIR for IR " + irId + ": " + ex.getMessage());
		} finally {
			UtilDAO.closeStatement(stmtSelect);
			UtilDAO.closeResultSet(resultSet);
			UtilDAO.closeDBConnection(conn);
		}

		return result;

	}

	static public Collection findByDates(final String startDate, final String endDate) throws TEMException,
			DAORuntimeException, ObjectNotFoundException {
		Collection result = null;
		ResultSet resultSet = null;
		PreparedStatement stmtSelect = null;
		final Connection conn = UtilDAO.getOpeDBConnection();

		try {
			final StringBuffer sbSelect = new StringBuffer(80);

			sbSelect
					.append("SELECT distinct tab1.IR_ID, tab1.IP_ID, trunc(tab1.ACTIVATED_DATE), tab2.EQT_CTRL_TYPE, tab2.EQT_SITE_ID, tab2.CMD_LIST,  tab2.SYS_ID, tab2.ACK ");
			sbSelect.append("FROM DBO.HIST_ACTIVATED_IP tab1, table(tab1.activated_ip) tab2 ");
			sbSelect
					.append(" WHERE activated_date > to_date(?, 'dd/mm/yyyy') and activated_date < to_date(?, 'dd/mm/yyyy') ");
			sbSelect.append(" ORDER BY IR_ID, IP_ID ");

			stmtSelect = conn.prepareStatement(sbSelect.toString());

			stmtSelect.setString(1, startDate);
			stmtSelect.setString(2, endDate);

			resultSet = stmtSelect.executeQuery();
			result = makePlanObjectFromResultSet(resultSet);

		} catch (final SQLException ex) {
			LOG.error("SQLException in findByDates " + ex.getMessage());
			throw new DAORuntimeException("Exception in findByDates: " + ex.getMessage());
		} finally {
			UtilDAO.closeStatement(stmtSelect);
			UtilDAO.closeResultSet(resultSet);
			UtilDAO.closeDBConnection(conn);
		}

		return result;

	}

	static public Collection makePlanObjectFromResultSet(final ResultSet resultSet) throws java.sql.SQLException,
			TEMException {
		final Collection result = new java.util.ArrayList();

		HistActivatedIPCmd plan = null;
		int previousIpId = 0;
		int previousIrId = 0;

		while (resultSet.next()) {
			final int irId = resultSet.getInt("IR_ID");
			final int ipId = resultSet.getInt("IP_ID");

			if (irId != previousIrId) {
				plan = new IpTem();
			} else {
				// check if the ipId has changed. If so, create a new plan
				if (previousIpId != ipId) {
					plan = new IpTem();
				}
			}
			// We have one plan with several lists of equipment
			plan.setIRID(irId);
			plan.setIPID(ipId);

			setPlanEquipments(plan, resultSet);

			if (previousIpId != ipId || previousIrId != irId) {
				result.add(plan);
				previousIpId = ipId;
				previousIrId = irId;
			}

		}

		return result;
	}

	static public HistActivatedIPCmd buildPlan(final ResultSet resultSet) throws java.sql.SQLException, TEMException {

		HistActivatedIPCmd plan = new HistActivatedIPCmd();
		int previousIpId = 0;

		int irId = -1;
		int ipId = -1;
		// Date activatedDate = -1;

		while (resultSet.next()) {
			irId = resultSet.getInt("IR_ID");
			ipId = resultSet.getInt("IP_ID");

			// We have one plan with several lists of equipment
			plan.setIRID(irId);
			plan.setIPID(ipId);

			setPlanEquipments(plan, resultSet);

		}

		return plan;
	}

	public static void setPlanEquipments(final HistActivatedIPCmd thePlan, final ResultSet resultSet)
			throws TEMException, SQLException {

		final int cmdId = 0; // resultSet.getInt("CMD_ID");
		final String sysId = resultSet.getString("SYS_ID");
		final String eqtCtrlType = resultSet.getString("EQT_CTRL_TYPE");
		final String eqtSiteId = resultSet.getString("EQT_SITE_ID");
		final String cmdList = resultSet.getString("CMD_LIST");
		final String cmdStatus = "";// resultSet.getString("CMD_STATUS");
		final int acknowledge = resultSet.getInt("ACK");

		if (eqtCtrlType.equalsIgnoreCase("TID")) {
			final HistTIDSign tid = new HistTIDSign(eqtSiteId);
			// tid.setCommandListNoDelay(cmdList);
			tid.setRawCmdList(cmdList);
			tid.setCmdStatus(cmdStatus);
			tid.setSysID(sysId);
			tid.setAcknowledge(acknowledge);
			tid.setCmdID(String.valueOf(cmdId));

			thePlan.getTIDList().add(tid);

		} else if (eqtCtrlType.equalsIgnoreCase("TTD")) {
			final HistTTDSign ttd = new HistTTDSign(eqtSiteId);
			// ttd.setCommandListNoDelay(cmdList);
			ttd.setRawCmdList(cmdList);
			ttd.setCmdStatus(cmdStatus);
			ttd.setSysID(sysId);
			ttd.setAcknowledge(acknowledge);
			ttd.setCmdID(String.valueOf(cmdId));

			thePlan.getTTDList().add(ttd);

		} else if (eqtCtrlType.equalsIgnoreCase("TED")) {
			final HistTEDSign ted = new HistTEDSign(eqtSiteId);
			// ted.setCommandListNoDelay(cmdList);
			ted.setRawCmdList(cmdList);
			ted.setCmdStatus(cmdStatus);
			ted.setSysID(sysId);
			ted.setAcknowledge(acknowledge);
			ted.setCmdID(String.valueOf(cmdId));

			thePlan.getTEDList().add(ted);

		} else if (eqtCtrlType.equalsIgnoreCase("TMD")) {
			final HistTMDSign tmd = new HistTMDSign(eqtSiteId);
			// tmd.setCommandListNoDelay(cmdList);
			tmd.setRawCmdList(cmdList);
			tmd.setCmdStatus(cmdStatus);
			tmd.setSysID(sysId);
			tmd.setAcknowledge(acknowledge);
			tmd.setCmdID(String.valueOf(cmdId));

			thePlan.getTMDList().add(tmd);

		} else if (eqtCtrlType.equalsIgnoreCase("TSD")) {
			final HistTSDSign tsd = new HistTSDSign(eqtSiteId);
			// tsd.setCommandListNoDelay(cmdList);
			tsd.setRawCmdList(cmdList);
			tsd.setCmdStatus(cmdStatus);
			tsd.setSysID(sysId);
			tsd.setAcknowledge(acknowledge);
			tsd.setCmdID(String.valueOf(cmdId));

			thePlan.getTSDList().add(tsd);

		} else if (eqtCtrlType.equalsIgnoreCase("LUS")) {
			final HistLUSSign lus = new HistLUSSign(eqtSiteId);
			// lus.setCommandListNoDelay(cmdList);
			lus.setRawCmdList(cmdList);
			lus.setCmdStatus(cmdStatus);
			lus.setSysID(sysId);
			lus.setAcknowledge(acknowledge);
			lus.setCmdID(String.valueOf(cmdId));

			thePlan.getLUSList().add(lus);

		} else if (eqtCtrlType.equalsIgnoreCase("SP") || eqtCtrlType.equalsIgnoreCase("APS")) { // TODO: check if the
			// code for SPLock
			// is SP
			final HistSPLock spLock = new HistSPLock(eqtSiteId);
			// spLock.setCommandListNoDelay(cmdList);
			spLock.setRawCmdList(cmdList);
			spLock.setCmdStatus(cmdStatus);
			spLock.setSysID(sysId);
			spLock.setAcknowledge(acknowledge);
			spLock.setCmdID(String.valueOf(cmdId));

			thePlan.getSPLocksList().add(spLock);

		} else if (eqtCtrlType.equalsIgnoreCase("LP")) { // TODO: check if the
			// code for LPLock
			// is LP
			final HistLPLock lpLock = new HistLPLock(eqtSiteId);
			// lpLock.setCommandListNoDelay(cmdList);
			lpLock.setRawCmdList(cmdList);
			lpLock.setCmdStatus(cmdStatus);
			lpLock.setSysID(sysId);
			lpLock.setAcknowledge(acknowledge);
			lpLock.setCmdID(String.valueOf(cmdId));

			thePlan.getLPLocksList().add(lpLock);

		} else if (eqtCtrlType.equalsIgnoreCase("CL")) { // TODO: check if the code for CLLock is CL
			final HistCLLock clLock = new HistCLLock(eqtSiteId);
			// clLock.setCommandListNoDelay(cmdList);
			clLock.setRawCmdList(cmdList);
			clLock.setCmdStatus(cmdStatus);
			clLock.setSysID(sysId);
			clLock.setAcknowledge(acknowledge);
			clLock.setCmdID(String.valueOf(cmdId));

			thePlan.getCLLocksList().add(clLock);
		} else if (eqtCtrlType.equalsIgnoreCase("PAGE")) { // TODO: check if the code for PageCmd is PAGE
			final HistPageCmd pageCmd = new HistPageCmd();
			// pageCmd.setCommandListNoDelay(cmdList);
			pageCmd.setRawCmdList(cmdList);
			pageCmd.setCmdStatus(cmdStatus);
			pageCmd.setSysID(sysId);
			pageCmd.setAcknowledge(acknowledge);
			pageCmd.setCmdID(String.valueOf(cmdId));

			thePlan.getPageCmdList().add(pageCmd);

		} else if (eqtCtrlType.equalsIgnoreCase("FAX")) { // TODO: check if the
			// code for FaxCmd
			// is FAX
			final HistFaxCmd fax = new HistFaxCmd();
			// fax.setCommandListNoDelay(cmdList);
			fax.setRawCmdList(cmdList);
			fax.setCmdStatus(cmdStatus);
			fax.setSysID(sysId);
			fax.setAcknowledge(acknowledge);
			fax.setCmdID(String.valueOf(cmdId));

			thePlan.getFaxCmdList().add(fax);

		} else if (eqtCtrlType.equalsIgnoreCase("PHONE")) { // TODO: check if the code for PhoneCmd is PHONE
			final HistPhoneCmd phne = new HistPhoneCmd();
			// phne.setCommandListNoDelay(cmdList);
			phne.setRawCmdList(cmdList);
			phne.setCmdStatus(cmdStatus);
			phne.setSysID(sysId);
			phne.setAcknowledge(acknowledge);
			phne.setCmdID(String.valueOf(cmdId));

			thePlan.getPhoneCmdList().add(phne);
		} else if (eqtCtrlType.equalsIgnoreCase("KPE")) {
			final HistKPESign kpe = new HistKPESign();
			// kpe.setCommandList(cmdList);
			kpe.setRawCmdList(cmdList);

			thePlan.getKpeList().add(kpe);
		} else if (eqtCtrlType.equalsIgnoreCase("AVMS")) {
			final HistFmsSign fms = new HistFmsSign(eqtSiteId, eqtCtrlType);
			// fms.setCommandList(cmdList);
			fms.setRawCmdList(cmdList);

			thePlan.getFmsList().add(fms);
		} else if (eqtCtrlType.equalsIgnoreCase("NES") || eqtCtrlType.equalsIgnoreCase("NLTS")) {
			final HistFisSign fis = new HistFisSign(eqtSiteId, eqtCtrlType);
			// fis.setCommandList(cmdList);
			fis.setRawCmdList(cmdList);
			thePlan.getFisList().add(fis);
		} else {
			throw new TEMException("Equipment type unknown : " + eqtCtrlType);
		}
	}
}
