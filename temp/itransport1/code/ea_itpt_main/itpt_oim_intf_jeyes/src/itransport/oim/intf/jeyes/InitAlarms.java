package itransport.oim.intf.jeyes;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import JE_ITPT.JeEqtFaultStruct;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class InitAlarms {
	private static Logger log = Logger.getLogger(InitAlarms.class);
	public static JeEqtFaultStruct[] readAlarms() throws FileNotFoundException,
	IOException {
		String fName = Configs.getInitAlarmsFile();

		List lines = load(fName);
		List alarms=new LinkedList();

		long curTime = System.currentTimeMillis();
		int i = 0;
		while (lines.size() > 0) {
			String line = (String) lines.remove(0);
			line=line.trim();
			if(line.length()>5 && !line.startsWith("#"))
				alarms.add(parseLine(line, curTime));
		}
		return (JeEqtFaultStruct[])alarms.toArray(new JeEqtFaultStruct[0]);
	}

	private static JeEqtFaultStruct parseLine(String line, long curTime) {
		StringTokenizer st = new StringTokenizer(line, ",");
		if (st.countTokens() < 6) {
			log.warn("Wrong Format=" + line);
			return null;
		}
		else {
			//Eqpt_Code, Failure Class, Failure Class Description, Problem Code,Attr value
			JeEqtFaultStruct ret = new JeEqtFaultStruct();
			ret.equipment_code = st.nextToken().trim();
			ret.failure_class = st.nextToken().trim();
			st.nextToken(); //skip fclass description
			ret.problem_code = st.nextToken().trim();
			st.nextToken();//skip pcode description
			ret.eqt_attribute = st.nextToken().trim();
			ret.detection_date = curTime;
			return ret;
		}

	}

	private static List load(String fileName) throws FileNotFoundException,
	IOException {
		List list = new LinkedList();
		BufferedReader reader = null;
		try {
			reader = new BufferedReader(new InputStreamReader(new
					FileInputStream(fileName)));

			String line = reader.readLine();
			while (line != null){
				list.add(line);
				line = reader.readLine();
			}
			return list;
		}
		finally {
			if (reader != null)
				reader.close();
		}
	}

}
