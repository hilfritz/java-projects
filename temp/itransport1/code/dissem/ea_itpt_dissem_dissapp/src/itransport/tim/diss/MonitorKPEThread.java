// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   MonitorKPEThread.java

package itransport.tim.diss;

import itransport.tim.diss.mysqlbean.MySqlSvc;
import itransport.tim.diss.sysaw.DissemFiles;

import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Properties;

// Referenced classes of package itransport.tim.diss:
//            DissemGUI

public class MonitorKPEThread implements Runnable {

	private Calendar mKPEDownTime_;
	private Calendar mCurrTime_;
	private int mKPEThreadSleepTime_;
	private int mKPEDownTimeLimit_;

	public MonitorKPEThread() {
		mKPEThreadSleepTime_ = 5;
		mKPEDownTimeLimit_ = 45;
		if (DissemFiles.getProperties().getProperty("KPE_THREAD_SLEEP_TIME") != null)
			mKPEThreadSleepTime_ = Integer.parseInt(DissemFiles.getProperties()
					.getProperty("KPE_THREAD_SLEEP_TIME"));
		if (DissemFiles.getProperties().getProperty("KPE_DOWNTIME_LIMIT") != null)
			mKPEDownTimeLimit_ = Integer.parseInt(DissemFiles.getProperties()
					.getProperty("KPE_DOWNTIME_LIMIT"));
		KPEDown();
	}

	public void KPEUp() {
		mKPEDownTime_ = null;
		DissemGUI.setKPEStatus("UP", true);
		DissemGUI.setKPERecord("0");
		String tempStr = (new Timestamp(System.currentTimeMillis())).toString();
		DissemGUI.setKPETime(tempStr.substring(0, 19), true);
		DissemGUI.setKPEDeleteTime("0-0-0 00:00:00");
	}

	public void KPEDown() {
		mKPEDownTime_ = Calendar.getInstance();
		DissemGUI.setKPEStatus("DOWN", false);
		String tempStr = (new Timestamp(System.currentTimeMillis())).toString();
		DissemGUI.setKPETime(tempStr.substring(0, 19), false);
	}

	public void start() {
		Thread t = new Thread(this);
		t.setDaemon(true);
		t.start();
	}

	public void run() {
		do {
			do {
				do
					try {
						Thread.sleep(mKPEThreadSleepTime_ * 60000);
					} catch (Exception exception) {
					}
				while (mKPEDownTime_ == null);
				mCurrTime_ = Calendar.getInstance();
				mCurrTime_.add(12, -mKPEDownTimeLimit_);
			} while (!mCurrTime_.after(mKPEDownTime_));
			removeKPEMCEIR();
		} while (true);
	}

	private void removeKPEMCEIR() {
		MySqlSvc mSqlSvc_ = new MySqlSvc();
		mSqlSvc_.setHostname(DissemFiles.getProperties().getProperty("MYSQL_HOSTNAME"));
		mSqlSvc_.setPort(DissemFiles.getProperties().getProperty("MYSQL_PORT"));
		mSqlSvc_.setDBname(DissemFiles.getProperties().getProperty("MYSQL_DBNAME"));
		mSqlSvc_.setUsername(DissemFiles.getProperties().getProperty("MYSQL_USRENAME"));
		mSqlSvc_.setPassword(DissemFiles.getProperties().getProperty("MYSQL_PASSWORD"));
		String tempStr = (new Timestamp(System.currentTimeMillis())).toString();
		DissemGUI.setKPEDeleteTime(tempStr.substring(0, 19));
		if (mSqlSvc_.connect()) {
			System.out.println("Delete KPE/MCE Incident");
			Calendar cal = Calendar.getInstance();
			cal.set(12, -mKPEDownTimeLimit_);
			// WangDa update for MCE version
			int nDelRecord = mSqlSvc_
					.executeUpdate("DELETE FROM INCIDENT WHERE ROADNAME='KPE'");
			nDelRecord += mSqlSvc_
					.executeUpdate("DELETE FROM INCIDENT WHERE ROADNAME='MCE'");
			DissemGUI.setKPERecord("".concat(String.valueOf(String
					.valueOf(nDelRecord))));
			System.out.println(String.valueOf(String.valueOf((new StringBuffer(
					"deleted ")).append(nDelRecord).append(" KPE/MCE IR"))));
			mSqlSvc_.disconnect();
			mKPEDownTime_ = null;
		}
	}
}