package itransport.tim;

import itransport.tim.common.TiHubCommon;

/**
 * <p>
 * Title: TI-Hub application
 * </p>
 * <p>
 * Description: This class is used to write message to GIS-Admin socket server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Wang DongYun
 * @version 1.0
 */

public class TiHubSocketWriter implements Runnable {
	boolean run_flag = true;

	/** default constructor */
	public TiHubSocketWriter() {
	}

	/** starts this thread */
	public void start() {
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		String str;
		// while (true)
		while (this.run_flag) {
			str = TiHubCommon.getSocketMsg().get();
			if (str != null) {
				if (TiHubSocketWrapper.isAfterPing()) {
					TiHubSocketWrapper.writeLine(str);
					// log.info("after write msg");
					// if (flag)
					// {
					// TiHubApp._socketMsg.remove();
					// }
				}
			}
		}
	}

	/** stop the thread running */
	public void stop() {
		// _thread.destroy();
		this.run_flag = false;
		TiHubCommon.getSocketMsg().put(null);
	}
}