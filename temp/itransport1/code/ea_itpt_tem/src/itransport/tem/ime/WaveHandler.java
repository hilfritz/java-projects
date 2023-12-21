package itransport.tem.ime;

import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.utils.DataConfig;

public class WaveHandler extends Thread {
	private static final Log LOG = LogFactory.getLog(WaveHandler.class);
	private Hashtable waveTable;
	private boolean runThread;
	private DataConfig dataConf;
	private Thread wHandlerThread;
	private String sqlString;
	private Hashtable waveTbl;
	private int methodCode;

	public WaveHandler(int methCode) {
		this.dataConf = DataConfig.getDataConfig();
		this.wHandlerThread = null;
		this.runThread = true;
		this.sqlString = null;
		this.waveTbl = new Hashtable();
		this.methodCode = methCode;

		if (this.wHandlerThread == null) {
			if (methCode == 1) {
				LOG.debug("WaveHandler started with Rate Based Method ....");
			} else {
				LOG.debug("WaveHandler started with Segment Based Method ...");
			}
			wHandlerThread = new Thread(this, "Wave Handler");
			wHandlerThread.start();
		}
	}

	public void stopThread() {
		runThread = false;
		waveTable.clear();
	}

}
