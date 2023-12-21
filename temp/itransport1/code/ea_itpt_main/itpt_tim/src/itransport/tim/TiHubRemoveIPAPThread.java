package itransport.tim;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to remove TEM plan and activated plan from 
 * historical database (HIST_TEM_PLAN & HIST_ACTIVATED_IP) for simulated IR.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang DongYun
 * @version 1.0
 */

import itransport.tim.db.TiHubDBAccess;

import java.sql.Connection;
import java.sql.PreparedStatement;

import org.apache.log4j.Logger;

public class TiHubRemoveIPAPThread implements Runnable {
	private static final Logger log = Logger.getLogger(TiHubRemoveIPAPThread.class);
	
	private final int _irID;

	/** constructor */
	public TiHubRemoveIPAPThread(final int irID) {
		this._irID = irID;
	}

	/** thread starts here */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		PreparedStatement ps = null;
		Connection conn = null;

		try {
			// get i-transport historical database connection
			conn = TiHubDBAccess.getHistConnection();
			if (this._irID == 0) {// remove all TEM plan and activated plan for simulated IR
				// log.info("remove all TEM plan and activated plan from hist DB for all simulated IR");
				log.info(
						"remove all TEM plan and activated plan from hist DB for all simulated IR");
				ps = conn.prepareStatement("delete from dbo.HIST_TEM_PLAN where IR_ID>=100000000");
				ps.executeUpdate();
				ps = conn.prepareStatement("delete from dbo.HIST_ACTIVATED_IP where IR_ID>=100000000");
				ps.executeUpdate();
			} else {
				// log.info("delete TEM plan and activated plan from hist DB for simulated IR: "+_irID);
				log.info(
						"delete TEM plan and activated plan from hist DB for simulated IR: " + this._irID);
				ps = conn.prepareStatement("delete from dbo.HIST_TEM_PLAN where IR_ID=?");
				ps.setInt(1, this._irID);
				ps.executeUpdate();
				ps = conn.prepareStatement("delete from dbo.HIST_ACTIVATED_IP where IR_ID=?");
				ps.setInt(1, this._irID);
				ps.executeUpdate();
			}
			conn.commit();
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
		} finally {
			TiHubDBAccess.close(ps);
			TiHubDBAccess.closeHIS(conn);
		}
	}
}