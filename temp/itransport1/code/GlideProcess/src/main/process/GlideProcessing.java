package main.process;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.logging.Logger;

import com.opencsv.CSVReader;

import main.process.model.HistGlideAlarm;
import main.process.model.RawAlarm;
import main.process.util.TimestampUtil;

public class GlideProcessing {
	public static Logger log = Logger.getLogger(GlideProcessing.class.getName());
	private Map<String, String> alarmDescriptions = new HashMap<String, String>();

	private Map<String, String> zoneIds = new HashMap<String, String>();

	List<HistGlideAlarm> glideAlarms = new ArrayList<HistGlideAlarm>();

	private Map<String, HistGlideAlarm> processGlide = new HashMap<String, HistGlideAlarm>();

	private Map<String, String> failureClassCode = new HashMap<String, String>();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GlideProcessing gp = new GlideProcessing();
		gp.run();
	}

	private RawAlarm convert(String[] line) {
		return new RawAlarm(Long.parseLong(line[0]), Long.parseLong(line[1]), line[2], line[3], line[4],
				line[5].contains("RC") ? covertInt(line[5]) : Long.parseLong(line[5]), line[6], line[7], line[8],
				line[9], line[10]);
	}

	private int covertInt(String line) {
		if (line.contains("RC1")) {
			return 110000;
		} else if (line.contains("RC2")) {
			return 111000;
		} else if (line.contains("RC3")) {
			return 101000;
		} else if (line.contains("RC4")) {
			return 102000;
		} else if (line.contains("RC5")) {
			return 104000;
		} else if (line.contains("RC6")) {
			return 103000;
		} else if (line.contains("RC7")) {
			return 105000;
		} else if (line.contains("RC8")) {
			return 107000;
		} else if (line.contains("RC9")) {
			return 114000;
		} else if (line.contains("RC10")) {
			return 112000;
		} else if (line.contains("RC11")) {
			return 116000;
		} else if (line.contains("RC12")) {
			return 115000;
		} else if (line.contains("RC13")) {
			return 108000;
		} else if (line.contains("RC14")) {
			return 106000;
		} else if (line.contains("RC15")) {
			return 113000;
		} else if (line.contains("RC16")) {
			return 109000;
		} else if (line.contains("RC17")) {
			return 100000;
		} else if (line.contains("RC18")) {
			return 117000;
		} else {
			return 0;
		}
	}

	public void run() {
		setFailure();
//		log.info("description");
		setDesc();
		setZone();
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the file name Please dont not allow space in the filename:");
		while (sc.hasNext()) {
			String filename = sc.next();
			log.info("file =" + filename);
			String csvFile = "" + filename + ".csv";

			CSVReader reader = null;
			try {
				reader = new CSVReader(new FileReader(csvFile));
				String[] line;
				int i = 0;
				while ((line = reader.readNext()) != null) {
					if (i != 0) {
						processAlarm(convert(line));
					}
					if (i % 10000 == 0) {
						log.info("i=" + i);
					}
					i++;
				}
				log.info("finised process");
				if (processGlide.size() > 0) {
					for (int j = 0; i < processGlide.size(); j++) {
						processGlide.get(j).setEndTime(new Date(0));
						processGlide.get(j).setAckTime(new Date(0));
						glideAlarms.add(processGlide.remove(j));
					}
				}
				log.info("Save sql file =" + filename);
				printSql(glideAlarms, filename);
				log.info("Save csv file =" + filename);
				printCsv(glideAlarms, filename);
				glideAlarms = new ArrayList<>();
				processGlide = new HashMap<String, HistGlideAlarm>();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
//		log.info("am i here?? ");
//		String[] files = { "GLIDEalarms22to31March2020", "GLIDE_ALARM_01to21Oct2020", "GLIDEalarms01to30April2020_0",
//				"GLIDEalarms01to30April2020_1", "GLIDEalarms01to30April2020_2", "GLIDEalarms01to30April2020_3",
//				"GLIDE alarms01to31May2020_0", "GLIDE alarms01to31May2020_1", "GLIDE alarms01to31May2020_2" };
		String[] files = { "1_19August_0", "1_19August_1", "20August2020" };
//		log.info("file size={}", files.length);
		for (int k = 0; k < files.length; k++) {

		}

	}

	private void setZone() {
		CSVReader reader = null;
		try {
			String csvFile = "GLIDE_sitetozonemapping.csv";
			reader = new CSVReader(new FileReader(csvFile));
			String[] line;
			int i = 0;
			while ((line = reader.readNext()) != null) {
				if (i != 0) {
					if (line[0] != null) {
						log.info("zone=" + line[1] + " side=" + line[0]);
						zoneIds.put(line[0], line[1]);
					}

				}
				i++;
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	private void processAlarm(RawAlarm alarms) {
		if (processGlide.isEmpty())
			processGlide.put(formatAlarm(alarms), convertHist(alarms));

		boolean processed = false;
		for (int j = 0; j < processGlide.size(); j++) {
//			log.info("alarm site ={}, hist source={}, alarm type={}, hist alarm type={}, sign={}", alarms.getSite(),
//					processGlide.get(j).getSourceId(), getAlarmType(alarms), processGlide.get(j).getAlarmType(),
//					alarms.getSign());
			if (processGlide.get(formatAlarm(alarms)) != null
					&& (alarms.getSign() == null || alarms.getSign().equalsIgnoreCase("+"))) {
				processGlide.get(formatAlarm(alarms)).setCount(processGlide.get(formatAlarm(alarms)).getCount() + 1);
				processed = true;
			} else if (processGlide.get(formatAlarm(alarms)) != null && alarms.getSign().equalsIgnoreCase("-")) {
				if (processGlide.get(formatAlarm(alarms)).getStartTime().before(convertDate(alarms))) {
					processGlide.get(formatAlarm(alarms)).setEndTime(convertDate(alarms));
					processGlide.get(formatAlarm(alarms)).setAckTime(convertDate(alarms));
					glideAlarms.add(processGlide.remove(formatAlarm(alarms)));
					processed = true;
				}
			}
		}
		if (!processed) {
			processGlide.put(formatAlarm(alarms), convertHist(alarms));
		}

	}

	private void printCsv(List<HistGlideAlarm> histGlideAlarms, String fileName) {
		FileOutputStream outputStream;
		try {
			outputStream = new FileOutputStream("after" + fileName + ".csv");
			String firstRow = "ALARM_ID,ZONE_ID,GLIDE_SOURCE_ID,"
					+ "START_TIME,ACK_TIME, END_TIME,ALARM_TYPE,COUNT,USER_ID,"
					+ "USER_PROF,IW_ID,REPORT_TIME,WORK_ORDER_PRIORITY,REPORTED_FAILURE_CLASS,"
					+ "REMARKS,REPORTED_BY\r\n";
			byte[] firstBye = firstRow.getBytes();
			outputStream.write(firstBye);
			for (int i = 0; i < histGlideAlarms.size(); i++) {

				String content = histGlideAlarms.get(i).getAlarmId() + "," + histGlideAlarms.get(i).getZoneId() + ","
						+ histGlideAlarms.get(i).getSourceId() + "," + convert(histGlideAlarms.get(i).getStartTime())
						+ "," + convert(histGlideAlarms.get(i).getAckTime()) + ","
						+ convert(histGlideAlarms.get(i).getEndTime()) + "," + histGlideAlarms.get(i).getAlarmType()
						+ "," + histGlideAlarms.get(i).getCount() + "," + histGlideAlarms.get(i).getUserId() + ","
						+ histGlideAlarms.get(i).getUserProf() + "," + histGlideAlarms.get(i).getIwId() + ",null,"
						+ histGlideAlarms.get(i).getWorkOrderPriority() + ","
						+ histGlideAlarms.get(i).getReportedFailureClass() + "," + histGlideAlarms.get(i).getRemarks()
						+ "," + histGlideAlarms.get(i).getReportedBy() + "\r\n";
				byte[] strToBytes = content.getBytes();
				outputStream.write(strToBytes);
			}
			outputStream.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private void printSql(List<HistGlideAlarm> histGlideAlarms, String fileName) {

		FileOutputStream outputStream;
		try {
			outputStream = new FileOutputStream("" + fileName + ".sql");

			for (int i = 0; i < histGlideAlarms.size(); i++) {

				String content = "INSERT INTO DBO.HIST_GLIDE_TECHNICAL_ALARM (ALARM_ID, ZONE_ID, GLIDE_SOURCE_ID,"
						+ " START_TIME, ACK_TIME, END_TIME, ALARM_TYPE, COUNT, USER_ID,"
						+ " USER_PROF, IW_ID, REPORT_TIME, WORK_ORDER_PRIORITY, REPORTED_FAILURE_CLASS,"
						+ " REMARKS, REPORTED_BY) VALUES('" + histGlideAlarms.get(i).getAlarmId() + "', "
						+ histGlideAlarms.get(i).getZoneId() + ", " + histGlideAlarms.get(i).getSourceId()
						+ ", to_date('" + converts(histGlideAlarms.get(i).getStartTime())
						+ "','YYYY-MM-DD HH24:MI:SS')), to_date('" + converts(histGlideAlarms.get(i).getAckTime())
						+ "','YYYY-MM-DD HH24:MI:SS'), to_date('" + converts(histGlideAlarms.get(i).getEndTime())
						+ "','YYYY-MM-DD HH24:MI:SS')," + histGlideAlarms.get(i).getAlarmType() + ", "
						+ histGlideAlarms.get(i).getCount() + ", '" + histGlideAlarms.get(i).getUserId() + "', '"
						+ histGlideAlarms.get(i).getUserProf() + "', '" + histGlideAlarms.get(i).getIwId() + "', null, "
						+ histGlideAlarms.get(i).getWorkOrderPriority() + ", '"
						+ histGlideAlarms.get(i).getReportedFailureClass() + "', " + histGlideAlarms.get(i).getRemarks()
						+ "," + histGlideAlarms.get(i).getReportedBy() + ");\r\n";
				byte[] strToBytes = content.getBytes();
				outputStream.write(strToBytes);
			}
			outputStream.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private HistGlideAlarm convertHist(RawAlarm alarm) {
//		log.info("type={}", getAlarmType(alarm));
		return HistGlideAlarm.builder().startTime(convertDate(alarm)).alarmType(getAlarmType(alarm))
				.sourceId(alarm.getSite()).count(1).userId("STERIA").iwId("iw9").workOrderPriority(0).userProf("DEV")
				.zoneId(findZone(alarm)).alarmId(formatAlarm(alarm)).reportedFailureClass(convertFailureClass(alarm))
				.build();
	}

	private void setFailure() {
//		log.info("here ?? problem");
		CSVReader reader = null;
		try {
			reader = new CSVReader(new FileReader("problem.csv"));
			String[] line;
			int i = 0;
			while ((line = reader.readNext()) != null) {
				if (i != 0) {
					failureClassCode.put(line[0], line[1]);
					log.info("faile=" + failureClassCode.get(line[0]) + " key=" + line[0]);
				}
				i++;

			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	private String convertFailureClass(RawAlarm alarm) {
		return failureClassCode.get(alarm.getEvent());
	}

	private String formatAlarm(RawAlarm alarm) {
		return "GL_" + alarm.getSite() + "_" + getAlarmType(alarm);
	}

	private void setDesc() {

		CSVReader reader = null;
		try {
			reader = new CSVReader(new FileReader("gidedec.csv"));
			String[] line;
			int i = 0;
			while ((line = reader.readNext()) != null) {
				if (i != 0) {
					alarmDescriptions.put(line[0].toLowerCase(), line[1].toLowerCase());
					log.info("des=" + alarmDescriptions.get(line[0].toLowerCase()) + " key=" + line[0]);
				}
				i++;

			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private int getAlarmType(RawAlarm alarm) {

		return alarmDescriptions.get(alarm.getEvent().toLowerCase()) != null
				? Integer.parseInt(alarmDescriptions.get(alarm.getEvent().toLowerCase()))
				: (alarm.getDetail().equalsIgnoreCase("Communications failure - unreachable") ? 72
						: (alarm.getDetail().equalsIgnoreCase("Watchdog failure") ? 71 : 0));
	}

	private int findZone(RawAlarm rawAlarm) {
		return Integer.parseInt(
				zoneIds.get(Long.toString(rawAlarm.getSite())) != null ? zoneIds.get(Long.toString(rawAlarm.getSite()))
						: "-1");
	}

	public static String convert(Date date) {
		return new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").format(date);
	}

	public static String converts(Date date) {
		return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
	}

	public Date convertDate(RawAlarm alarm) {
		SimpleDateFormat formatYYYYMMDDHH24MISS = new SimpleDateFormat("dd-MMM-yy hh:mm:ss");
		try {
			return new Date(formatYYYYMMDDHH24MISS.parse(alarm.getDate() + " " + alarm.getTime()).getTime());
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return TimestampUtil.now();

	}
}
