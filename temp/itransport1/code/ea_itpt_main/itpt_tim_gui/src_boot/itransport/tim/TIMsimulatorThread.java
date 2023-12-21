package itransport.tim;

/**
 * <p>Title: TI-Hub Simulator</p>
 * <p>Description: This class is used to read data from text files and simulate EA data input 
 * Dissemination Server </p>
 * @author: Sylvie TANG
 * @version 1.0
 */

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import itransport.Tech_Alarm_GLIDE;
import itransport.structincident;
import itransport.tim.common.TiHubCommon;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.utils.TiHubConstant;

public class TIMsimulatorThread implements Runnable {

	private static String dataFolder = "";

	/** constructor */
	public TIMsimulatorThread() {

	}

	/** thread starts here */
	public void start(String dataFolderPath) {
		dataFolder = dataFolderPath;
		TiHubCommon.getErrorLog().write("Data Folder is: " + dataFolder);
		final Thread d = new Thread(this);
		d.start();
	}

	/** main process of the thread */
	public void run() {
		// wait till the interval
		try {
			TiHubCommon.getErrorLog().write("TIMSimulator thread started");
			Thread.sleep(2000);
		} catch (final Exception se) {
			TiHubCommon.getErrorLog().write(se);
		}

		String[] irFiles = new String[4];

		while (true) {// send data out
			// Data fusion: traffic measures (except adjusted speed)
			TiHubFusionEngineSimulator.fuseData(dataFolder + "EA_TrafficMeasures.txt");
			TiHubFusionEngineSimulator.fuseEMASData(dataFolder + "EMAS_TrafficMeasures.txt");

			
			
			// Data fusion: adjusted speed
			TiHubFusionEngineAdjSpeedSimulator.fuseData(dataFolder + "EA_AdjSpeed.txt");

			// message canning and sending to Dissem
			irFiles[0] = dataFolder + "IR1.txt";
			irFiles[1] = dataFolder + "IR2.txt";
			irFiles[2] = dataFolder + "IR3.txt";
			irFiles[3] = dataFolder + "IR4.txt";
			TiHubMsgCanningSimulator.canMessage(irFiles);

			// GLIDE technical alarm
			checkGlideTechnicalAlarm(dataFolder + "GlideAlarm.txt");

			// VMS message
			checkVMSmessage(dataFolder + "vms.txt");

			// AVMS message
			checkAVMSmessage(dataFolder + "avms.txt");

			// RO opening
			checkRO(dataFolder + "ro.txt");

			// PGS
			TiHubDissPgsCmsTest.checkPgsInfo(dataFolder + "pgsInfo.txt");

			// EA travel time
			TiHubTravelTimeTest.checkEaTravelTime(dataFolder + "eaTT.txt");

			try {
				Thread.sleep(2000);
			} catch (final Exception te) {
				TiHubCommon.getErrorLog().write(te);
			}
		}
	}

	private void checkRO(String fileName) {
		File file = new File(fileName);
		StringTokenizer st;
		ArrayList incList = new ArrayList();

		String num, typ, ori, ver, road_name, ptz, ptzpos, ld1, ld2, comm, others;
		int sdt_date, sdt_time, edt_date, edt_time, upid1, dnid1, upid2, dnid2, cnum;

		if (file.exists()) {
			try {
				FileReader fReader = new FileReader(fileName);
				BufferedReader br = new BufferedReader(fReader);
				String brLine = br.readLine();

				while (brLine != null) {
					// Format of the txt file
					// num;typ;sdt_date;sdt_time;edt_date;edt_time;ori;ver;road_name;upid1;dnid1;upid2;dnid2;ptz;ptzpos;ld1;ld2;comm;cnum;others
					// 1;Road Work;20101101;0;20101121;0;test;1;Jurong;0;0;0;0; ; ; ; ;test;0;testing;
					st = new StringTokenizer(brLine, ";");
					// num
					num = st.nextToken();

					// typ
					typ = st.nextToken();

					// sdt_date
					sdt_date = Integer.parseInt(st.nextToken());

					// sdt_time
					sdt_time = Integer.parseInt(st.nextToken());

					// edt_date
					edt_date = Integer.parseInt(st.nextToken());

					// edt_time
					edt_time = Integer.parseInt(st.nextToken());

					// ori
					ori = st.nextToken();

					// ver
					ver = st.nextToken();

					// road_name
					road_name = st.nextToken();

					// upid1;dnid1;upid2;dnid2
					upid1 = Integer.parseInt(st.nextToken());
					upid2 = Integer.parseInt(st.nextToken());
					dnid1 = Integer.parseInt(st.nextToken());
					dnid2 = Integer.parseInt(st.nextToken());

					// ptz;ptzpos;ld1;ld2;comm;
					ptz = st.nextToken();
					ptzpos = st.nextToken();
					ld1 = st.nextToken();
					ld2 = st.nextToken();
					comm = st.nextToken();

					// cnum
					cnum = Integer.parseInt(st.nextToken());

					// others
					others = st.nextToken();

					structincident structInc = new structincident(num, typ, sdt_date, sdt_time, edt_date, edt_time,
							ori, ver, road_name, upid1, dnid1, upid2, dnid2, ptz, ptzpos, ld1, ld2, comm, cnum, others);

					incList.add(structInc);

					brLine = br.readLine();
				}
				br.close();

				// delete the file

				file.delete();
				TiHubCommon.getErrorLog().write("File " + fileName + " deleted.",
						TiHubConstant.getWriteIntoLogFileFlag());

			} catch (Exception e) {
				System.out.println("Exception in Tihub simulator, RO testing: " + e);
			}

			OIE_DEMImpl odImpl = new OIE_DEMImpl();
			odImpl.OD_RIMS_RO((structincident[]) incList.toArray(new structincident[0]));

		}
	}

	private void checkVMSmessage(String fileName) {
		File file = new File(fileName);
		StringTokenizer st;
		String eqtId = "", attribute = "", message = "";

		if (file.exists()) {
			try {
				FileReader fReader = new FileReader(fileName);
				BufferedReader br = new BufferedReader(fReader);
				String brLine = br.readLine();

				while (brLine != null) {
					// Format of the txt file
					// eqtId;attribute;message

					st = new StringTokenizer(brLine, ";");
					// eqtId id
					eqtId = st.nextToken();

					// attribute
					attribute = st.nextToken();

					// message
					message = st.nextToken();

					brLine = br.readLine();
				}
				br.close();

				// delete the file

				file.delete();
				TiHubCommon.getErrorLog().write("File " + fileName + " deleted.",
						TiHubConstant.getWriteIntoLogFileFlag());

			} catch (Exception e) {
				System.out.println("Exception in Tihub simulator, VMS message testing: " + e);
			}

			OIE_DEMImpl odImpl = new OIE_DEMImpl();
			odImpl.OD_EMAS_VMS_Message(eqtId, attribute, message);
		}

	}

	private void checkAVMSmessage(String fileName) {
		File file = new File(fileName);
		StringTokenizer st;
		String eqtId = "", message = "";

		if (file.exists()) {
			try {
				FileReader fReader = new FileReader(fileName);
				BufferedReader br = new BufferedReader(fReader);
				String brLine = br.readLine();

				while (brLine != null) {
					// Format of the txt file
					// eqtId;message

					st = new StringTokenizer(brLine, ";");
					// eqtId id
					eqtId = st.nextToken();

					// message
					message = st.nextToken();

					brLine = br.readLine();
				}
				br.close();

				// delete the file

				file.delete();
				TiHubCommon.getErrorLog().write("File " + fileName + " deleted.",
						TiHubConstant.getWriteIntoLogFileFlag());

			} catch (Exception e) {
				System.out.println("Exception in Tihub simulator, AVMS message testing: " + e);
			}

			OIE_DEMImpl odImpl = new OIE_DEMImpl();
			odImpl.OD_EA_VMS_Message(eqtId, message);
		}
	}

	private void checkGlideTechnicalAlarm(String fileName) {

		StringTokenizer st;
		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

		String alarmId = "", frn = "", status = "", userId = "", remarks = "", desc = "", UMHSendFlag = "", reportedFailureClass = "", UMHRemarks = "";
		String reportedBy = "", callerName = "", callerContactNo = "", csoName = "";
		int sourceId, nodeId, alarmType, rawAlarmId;
		byte zoneId, glideUserId, workOrderPriority;
		long ackDate = 0l, detectDate = 0l, clearDate = 0l, reportTime = 0l, callerTime = 0l;
		boolean dup;
		short count, callerOrigin;

		File file = new File(fileName);
		Tech_Alarm_GLIDE glideAlarm = null;

		if (file.exists()) {
			try {

				FileReader fReader = new FileReader(fileName);
				BufferedReader br = new BufferedReader(fReader);
				String brLine = br.readLine();

				while (brLine != null) {
					// Format of the txt file
					// alarmId;sourceId;nodeId;alarmType;frn;zoneId;status;ackDate;detectDate;clearDate;count;userId;glideUserId;
					// rawAlarmId;remarks;desc;UMHSendFlag;reportTime;woPriority;reportedFailureClass;UMHRemarks;reportedBy;callerName;
					// callerContactNo;callerTime;csoName;dup;callerOrigin

					st = new StringTokenizer(brLine, ";");
					// alarm id
					alarmId = st.nextToken();

					// source id
					sourceId = Integer.parseInt(st.nextToken());

					// node id
					nodeId = Integer.parseInt(st.nextToken());

					// alarmType
					alarmType = Integer.parseInt(st.nextToken());

					// frn
					frn = st.nextToken();

					// zoneId
					zoneId = Byte.parseByte(st.nextToken());

					// status
					status = st.nextToken();

					// ack date
					String ackDateStr = (String) st.nextToken();
					if (!ackDateStr.equals("0")) {
						ackDate = ((Date) formatter.parse(ackDateStr)).getTime();
					}

					// detect date
					String detectDateStr = (String) st.nextToken();
					if (!detectDateStr.equals("0")) {
						detectDate = ((Date) formatter.parse(detectDateStr)).getTime();
					}

					// clearDate
					String clearDateStr = (String) st.nextToken();
					if (!clearDateStr.equals("0")) {
						clearDate = ((Date) formatter.parse(clearDateStr)).getTime();
					}

					// count
					count = Short.parseShort(st.nextToken());

					// userId
					userId = st.nextToken();

					// glideUserId
					glideUserId = Byte.parseByte(st.nextToken());

					// rawAlarmId
					rawAlarmId = Integer.parseInt(st.nextToken());

					// remarks
					remarks = st.nextToken();

					// desc
					desc = st.nextToken();

					// umhSendflag
					UMHSendFlag = st.nextToken();

					// alarmId;sourceId;nodeId;alarmType;frn;zoneId;status;ackDate;detectDate;clearDate;count;userId;glideUserId;
					// rawAlarmId;remarks;desc;UMHSendFlag;reportTime;woPriority;reportedFailureClass;UMHRemarks;reportedBy;callerName;
					// callerContactNo;callerTime;csoName;dup;callerOrigin

					// report time
					String reportTimeStr = (String) st.nextToken();
					if (!reportTimeStr.equals("0")) {
						reportTime = ((Date) formatter.parse(reportTimeStr)).getTime();
					}

					// woPriority
					workOrderPriority = Byte.parseByte(st.nextToken());

					// reported failure class
					reportedFailureClass = st.nextToken();

					// UMHRemarks
					UMHRemarks = st.nextToken();

					// reportedBy
					reportedBy = st.nextToken();

					// callerName
					callerName = st.nextToken();

					// caller contact number
					callerContactNo = st.nextToken();

					// callerTime
					String callerTimeStr = (String) st.nextToken();
					if (!callerTimeStr.equals("0")) {
						callerTime = ((Date) formatter.parse(callerTimeStr)).getTime();
					}

					// csoName
					csoName = st.nextToken();

					// dup
					dup = Boolean.parseBoolean(st.nextToken());

					// callerOrigin
					callerOrigin = Short.parseShort(st.nextToken());

					glideAlarm = new Tech_Alarm_GLIDE(alarmId, sourceId, nodeId, alarmType, frn, zoneId, status,
							ackDate, detectDate, clearDate, count, userId, glideUserId, rawAlarmId, remarks, desc,
							UMHSendFlag, reportTime, workOrderPriority, reportedFailureClass, UMHRemarks, reportedBy,
							callerName, callerContactNo, callerTime, csoName, dup, callerOrigin);

					brLine = br.readLine();
				}
				br.close();

				// delete the file

				file.delete();
				TiHubCommon.getErrorLog().write("File " + fileName + " deleted.",
						TiHubConstant.getWriteIntoLogFileFlag());

			} catch (Exception e) {
				System.out.println("Exception in FusionEnginesimulator: " + e);
			}

			OIE_DEMImpl odImpl = new OIE_DEMImpl();
			if (glideAlarm != null) {
				odImpl.OD_GLIDE_Tech_Alarm(glideAlarm);

			}
		}

	}

}