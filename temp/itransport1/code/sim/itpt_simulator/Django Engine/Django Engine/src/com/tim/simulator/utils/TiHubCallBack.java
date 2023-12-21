package com.tim.simulator.utils;

/**
 * <p>Title: i-transport project </p>
 * <p>Description: This class is used to capture the failover event and re-create
 * connection pools. Currently this class is not in use.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import com.tim.simulator.db.DBConnection;
import com.tim.simulator.db.TiHubDBAccess;

import java.sql.Connection;

import oracle.jdbc.OracleOCIFailover;

import org.apache.log4j.Logger;

public class TiHubCallBack implements OracleOCIFailover {
	private static final Logger log = Logger.getLogger(TiHubCallBack.class);
	
	public TiHubCallBack() {
	}

	public int callbackFn(final Connection mconn, final Object ctxt, final int type, final int event) {
		String failoverType = null;

		switch (type) {
		case FO_SESSION:
			failoverType = "SESSION";
			break;
		case FO_SELECT:
			failoverType = "SELECT";
			break;
		default:
			failoverType = "NONE";
		}
		switch (event) {
		case FO_BEGIN:
			// TestInsert.pool_ = null;
			// TestInsert.getOPEConnectionPools();
			// TestSelect.pool_ = null;
			// TestSelect.getOPEConnectionPools();
			// log.info(ctxt+":"+failoverType+" failling over...");
			log.info(ctxt + ":" + failoverType + " failling over...");
			break;
		case FO_END:
			DBConnection.setOpeCxPool(null);
			DBConnection.setHistCxPool(null);
			TiHubDBAccess.getOPEConnectionPools();
			TiHubDBAccess.getHISConnectionPools();
			// log.info(ctxt+": failover ended.");
			log.info(ctxt + ": failling ended.");
			break;
		case FO_ABORT:
			// log.info(ctxt+": failover aborted.");
			log.info(ctxt + ": failover aborted.");
			break;
		case FO_REAUTH:
			// log.info(ctxt+": failover.");
			log.info(ctxt + ": failover.");
			break;
		case FO_ERROR:
			// log.info(ctxt+": failover error gotten. Sleeping...");
			log.info(ctxt + ": failover error gotten. Sleeping...");
			try {
				Thread.sleep(100);
			} catch (final InterruptedException e) {
				log.warn("TiHubCallBack.callbackFn " + e.toString());
				// log.info("Thread.sleep has problem: "+e.toString());
			}
			return FO_RETRY;
		default:
			// log.info(ctxt+": bak failover event.");
			log.info(ctxt + ": bak failover event.");
		}
		return 0;
	}
}