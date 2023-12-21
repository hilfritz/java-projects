package itransport.oim.intf.rimsro;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.Properties;
import java.util.SimpleTimeZone;
import java.util.StringTokenizer;
import java.util.TimeZone;

import org.apache.log4j.Logger;

/** 
 * This class reads new/changed road opening data from the taxt file when the DBLINK between RIMS and Stagging
 * server is down and send store them in the Stagging server database.
 *
 * @author	Wang Dong Yun
 * @project	i-transport
 */
public class RIMS_Uploader 
{
	private static Logger log = Logger.getLogger(RIMS_Uploader.class);
	private DB_Access _db_agent;
	private String _hostname;
	private String _listenport;
	private String _serviceid;
	private String _username;
	private String _passwd;
	private String _logfilename;
	private String _recordfilename; 
	private boolean _first_connect;

	public static void main(String []argv) 
	{
		if (argv.length < 3) 
		{
			log.info("Usage: java RIMS_Uploader <properties-file> <KRDL_LOG file> <KRDL_TRNCHNG file>");
			System.exit(0);
		}
		log.info("RIMS Uploader Program Started.");
		RIMS_Uploader rims_obj = new RIMS_Uploader(argv);
		rims_obj.doit();
	} /* END OF main() */

	/**
	 * It reads properties file and initializes some variables. 
	 * 
	 * @param prop_file	properties file
	 */
	public RIMS_Uploader(String[] in_file) 
	{
		Properties pp = new Properties();

		_logfilename = in_file[1];
		_recordfilename = in_file[2];
		try 
		{
			FileInputStream fis = new FileInputStream(in_file[0]);
			pp.load(fis);
			fis.close();

			_hostname = pp.getProperty("hostname");
			_listenport = pp.getProperty("listener_port");
			_serviceid = pp.getProperty("service_id");
			_username = pp.getProperty("username");
			_passwd = pp.getProperty("password");
		}
		catch (Exception e) 
		{
			log.error(e); 
			System.exit(1);
		}
		// set time zone
		SimpleTimeZone stz = new SimpleTimeZone(28800000, "SGT");
		TimeZone.setDefault(stz);
		_db_agent = new DB_Access(_hostname, _listenport, _serviceid, _username, _passwd);
	} /* END OF CONSTRUCTOR */

	/**
	 * It retrieves data from text file and store it in the databsae.
	 */
	public void doit() 
	{
		String input;
		String query_string;
		int i,len,sLoc,eLoc,rec_no;
		String last_trn_date,method;
		StringTokenizer st;
		String temp[];
		String tmp[];

		try
		{
			BufferedReader log_br=new BufferedReader(new FileReader(_logfilename));
			tmp = new String[4];
			getConnected();
			rec_no = 0;
			input = log_br.readLine();
			while (input!=null)
			{
				len = input.length();
				sLoc = 0;
				eLoc = -1;
				i = 0;
				while (eLoc < len-1)
				{
					sLoc = eLoc + 1;
					eLoc = input.indexOf("|",sLoc);
					if (sLoc==eLoc)
					{
						tmp[i++] = null;
					}
					else
					{
						tmp[i++] = input.substring(sLoc,eLoc);
					}
				}
				query_string = "insert into RO_INTERFACE.KRDL_LOG values (SNOSEQ.NEXTVAL"+
				",to_date('"+tmp[1]+"','DD/MM/YYYY'),"+((tmp[2]==null)?"0":tmp[2])+
				",'"+((tmp[3]==null)?"":tmp[3])+"')"; 
				_db_agent.execUpdate(query_string);
				rec_no++;
				//log.info(query_string);
				input = log_br.readLine();
			}
			log_br.close();
			log.info("inserted "+rec_no+" records into KRDL_LOG");           

			BufferedReader record_br = new BufferedReader(new FileReader(_recordfilename));
			temp = new String[29];
			input = record_br.readLine();
			rec_no = 0;
			while (input!=null)
			{
				len = input.length();
				sLoc = 0;
				eLoc = -1;
				i = 0;
				while (eLoc < len-1)
				{
					sLoc = eLoc + 1;
					eLoc = input.indexOf("|",sLoc);
					if (sLoc==eLoc)
					{
						temp[i++] = null;
					}
					else
					{
						temp[i++] = input.substring(sLoc,eLoc);
					}
					//log.info(temp[i-1]==null);
				}
				query_string = "insert into RO_INTERFACE.KRDL_TRNCHNG values ("+((temp[0]==null)?"0":temp[0])+
				","+((temp[1]==null)?"0":temp[1])+","+((temp[2]==null)?"0":temp[2])+",'"+
				((temp[3]==null)?" ":temp[3])+"','"+((temp[4]==null)?" ":temp[4])+"','"+
				((temp[5]==null)?" ":temp[5])+"','"+((temp[6]==null)?" ":temp[6])+"','"+
				((temp[7]==null)?" ":temp[7])+"','"+((temp[8]==null)?" ":temp[8])+"','"+
				((temp[9]==null)?" ":temp[9])+"','"+((temp[10]==null)?" ":temp[10])+
				"',to_date('"+((temp[11]==null)?"01/01/1970":temp[11])+"','DD/MM/YYYY'),"+
				"to_date('"+((temp[12]==null)?"01/01/1970":temp[12])+"','DD/MM/YYYY'),'"+
				((temp[13]==null)?" ":temp[13])+"','"+((temp[14]==null)?" ":temp[14])+"','"+
				((temp[15]==null)?" ":temp[15])+"','"+((temp[16]==null)?" ":temp[16])+"','"+
				((temp[17]==null)?" ":temp[17])+"','"+((temp[18]==null)?" ":temp[18])+"',"+
				"to_date('"+((temp[19]==null)?"01/01/1970":temp[19])+"','DD/MM/YYYY'),"+
				"to_date('"+((temp[20]==null)?"01/01/1970":temp[20])+"','DD/MM/YYYY'),'"+
				((temp[21]==null)?" ":temp[21])+"',"+((temp[22]==null)?"0":temp[22])+","+
				((temp[23]==null)?"0":temp[23])+",'"+((temp[24]==null)?" ":temp[24])+"',"+
				((temp[25]==null)?"0":temp[25])+","+((temp[26]==null)?"0":temp[26])+","+
				((temp[27]==null)?"0":temp[27])+","+((temp[28]==null)?"0":temp[28])+")";
				//log.info(query_string);
				_db_agent.execUpdate(query_string);
				rec_no++;
				input = record_br.readLine();
			}
			record_br.close();
			log.info("inserted "+rec_no+" records into KRDL_TRNCHNG");           
			_db_agent.disconnt();
		}
		catch(Exception e)
		{
			log.error(e);
		}
	} /* end of doit */

	/**
	 * Try connecting to database from a certain time and keep on trying until 23 hours
	 * elapsed.
	 *
	 * @return	boolean true if connection to database is successful. false otherwise.
	 */
	private boolean getConnected() 
	{
		while (true)
		{
			log.info("Trying to connect to RIMS database server ..."); 
			if (_db_agent.connect()) 
				return true;
			try 
			{
				Thread.sleep(5*60*1000);
			}
			catch (Exception e)
			{ 
				log.error(e);
			}
		}
	} /* END OF getConnected() */
} /* END OF CLASS: RIMS_Uploader() */