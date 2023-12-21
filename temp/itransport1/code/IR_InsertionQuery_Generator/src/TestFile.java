import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class TestFile {

	public static void main(String[] args) {

		// dissemlCxml, dissemlCCoordxml, dissemlCxyCoorxml, dissemCxml_roadgrp_v1
		Timestamp sDate, eDate;
		Calendar currentTime;
		currentTime = Calendar.getInstance();
		eDate = new Timestamp(currentTime.getTime().getTime());
		currentTime.set(currentTime.HOUR_OF_DAY, currentTime.get(currentTime.HOUR_OF_DAY) - 8);
		sDate = new Timestamp(currentTime.getTime().getTime());

		System.out.println(sDate.toString() + "|" + eDate.toString());
		TestFile file = new TestFile();
		file.run_datequery();
		file.run();
	}

	// dissemlCxmlDateQuery
	public void run_datequery() {
		String sDateStr = "2019-10-2 00:00:00.0";
				String eDateStr = "2019-10-04 17:18:13.659";
		Calendar currentTime;
		Date sDate = null;
		Date eDate = null;
		long rangeStartToCurrent;
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
		long sevenDays = 604800000;

		if (sDateStr == null) {
			System.out.println("Please input start time!");
		} else {
			currentTime = Calendar.getInstance();
			try {
				sDate = simpleDateFormat.parse(sDateStr);
				if (eDateStr != null && eDateStr.compareToIgnoreCase("") != 0)
					eDate = simpleDateFormat.parse(eDateStr);
				else
					eDate = currentTime.getTime();
			} catch (Exception ex) {
				System.out.println("Date parsing exception " + ex);
			}

			// Check if within seven days
			rangeStartToCurrent = currentTime.getTime().getTime() - sDate.getTime();

			if (rangeStartToCurrent > sevenDays) {
				System.out.println("You are only allowed to query data within 7 days" + rangeStartToCurrent);
				currentTime.set(currentTime.DAY_OF_MONTH, currentTime.get(currentTime.DAY_OF_MONTH) - 7);
				sDate = currentTime.getTime();
			}
			System.out.println(sDate.toString() + "|" + eDate.toString());
		}

	}

	@SuppressWarnings("null")
	public void run() {
		Timestamp sDate, eDate;
		Calendar currentTime;
		currentTime = Calendar.getInstance();

//return LIVE IR (no end time) + Over IR End time from last 5 mins - 20180917
		currentTime.add(Calendar.MINUTE, -5);
		sDate = new Timestamp(currentTime.getTimeInMillis());
		eDate = null;
		System.out.println(sDate.toString() + "|" + eDate);
	}
}