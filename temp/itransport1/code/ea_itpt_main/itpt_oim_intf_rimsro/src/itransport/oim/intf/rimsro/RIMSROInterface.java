package itransport.oim.intf.rimsro;

import itransport.structincident;
import itransport.oim.rimsro.corba.RIMSRO_OIE_Interface;

import java.io.FileInputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.SimpleTimeZone;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;


/** 
 * This class reads road opening data from LTA's database and send it to OI Engine on daily 
 * basis.
 *
 * @author	Wang Shao Jun (CET)
 * @project	TI_HUB
 * @version     6.1
 * *****************************************************************
 * MJRF:0036: some database fields are removed from Staging DB as
 * eRMS is up
 * *****************************************************************
 * @edited by ckc on 19 Jun 10: change debug print msg
 */
public class RIMSROInterface 
{
	private static Logger log = Logger.getLogger(RIMSROInterface.class);
	//error log directory
	private DB_Handler _db_agent;
	private String _hostname;
	private String _listenport;
	private String _serviceid;
	private String _username;
	private String _passwd;
	private String _retrievingtime; 
	//private long _r_TimeSec;		// data retrieving time in secs.
	private boolean _first_connect = true;
	private int _r_hour;
	private int _r_min;
	protected static RIMSRO_OIE_Interface _intf = null;
	protected static boolean _dataStatus = false;
	protected static boolean _connStatus = false;
	private ScheduledExecutorService executorService;
	
	//*** Real Time Road Works use ***
	private long _realtimeroadworks_init_delay;
	private long _realtimeroadworks_period;
	private long _realtimeroadworks_pastDataDayLength;
	private boolean _realtimeroadworks_retrieve_by_start_time = false;
	private long _realtimeroadworks_closePastDataDayLength;

	private static final long CONST_DEFAULT_REALTIMEROADWORKS_INITIAL_DELAY = 1 * 60 * 1000; //1 minutes = 1000ms * 60sec * 1
	private static final long CONST_DEFAULT_REALTIMEROADWORKS_PERIOD = 1 * 60 * 1000; //1 minutes = 1000ms * 60sec * 1
	private static final long CONST_DEFAULT_REALTIMEROADWORKS_PAST_DATA_DAY_LENGTH = 30; //30 days
	private static final long CONST_DEFAULT_REALTIMEROADWORKS_CLOSE_PAST_DATA_DAY_LENGTH = -1; //-1 days - disable closing of old past data
	private static final boolean CONST_DEFAULT_REALTIMEROADWORKS_RETRIEVE_BY_START_TIME = false; 
	
	//*** eRMS use ***
	private long _erms_first_start_init_delay;
	
	private int _erms_viewjobdetail_time_hr;
	private int _erms_viewjobdetail_time_min;
	private int _erms_approaddetail_time_hr;
	private int _erms_approaddetail_time_min;
	private int _erms_roaddetail_time_hr;
	private int _erms_roaddetail_time_min;
	private int _erms_maintroadrestrict_time_hr;
	private int _erms_maintroadrestrict_time_min;
	private int _erms_exprswywrkallw_time_hr;
	private int _erms_exprswywrkallw_time_min;
	
	private static final long CONST_DEFAULT_ERMS_INITIAL_DELAY_FOR_FIRST_START = 5 * 60 * 1000; //5 minutes = 1000ms * 60sec * 1
	private static final long CONST_DEFAULT_ERMS_RETRIVAL_PERIOD = 24 * 60 * 60 *1000; //Daily
	//default retrieve time 23:00 hrs daily
	private static final int CONST_DEFAULT_ERMS_HOUR = 23; 
	private static final int CONST_DEFAULT_ERMS_MINUTE = 00;
	

		
	public static void main(String []argv) 
	{
		if (argv.length < 2) 
		{
			log.error("Usage: java RIMS_Importer <rimsro-properties-file> <oiengine-property-file");
			System.exit(0);
		}
		
		RIMSROInterface rims_obj = new RIMSROInterface(argv);
		
		log.info("Threads Initialization start!");
		//Init an executor service
		rims_obj.initExecutorService();
		
		//Retrieve data every 5 mins
		//Init Real Time Road Works Thread
		rims_obj.initRealTimeRoadWorksThread();

		//eRMS - Retrieve data once daily at time indicated in rimsro-properties-file for the following
		//Init View Job Detail Thread
		rims_obj.initViewJobDetailThread();
		
		//Init Applicaiton Road Detail Thread
		rims_obj.initApplicationRoadDetailThread();
		
		//Init Road Detail Thread
		rims_obj.initRoadDetailThread();
		
		//Init Maintain Road Restriction Thread
		rims_obj.initMaintainRoadRestrictionThread();
		
		//Init Expressway Work Allow Thread
		rims_obj.initExpresswayWorkAllowThread();
		
		//Register an executor service shut down hook
		rims_obj.registerExecutorServiceShutDownHook();
		log.info("Threads Initialization done!");
		
		//RimsRO - Retrieve data once daily at time indicated in rimsro-properties-file
		rims_obj.doit();
				
	} /* END OF main() */

	/**
	 * It reads properties file and initializes some variables. 
	 * 
	 * @param prop_file	properties file
	 */
	public RIMSROInterface(String[] prop_files) 
	{
		Properties pp = new Properties();

		try 
		{
			FileInputStream fis = new FileInputStream(prop_files[0]);
			pp.load(fis);
			fis.close();
			_hostname = pp.getProperty("hostname");
			_listenport = pp.getProperty("listener_port");
			_serviceid = pp.getProperty("service_id");
			_username = pp.getProperty("username");
			_passwd = pp.getProperty("password");
			JCU mjcu = new JCU();
			_passwd = mjcu.decrypt(_passwd);
			//log.info("Password: "+_passwd);
			_retrievingtime = pp.getProperty("retrieving_time");
			
			//*** real time road works use ***
			String str_realtimeroadworks_init_delay = pp.getProperty("realtimeroadworks_init_delay");
			String str_realtimeroadworks_period = pp.getProperty("realtimeroadwork_retrieval_period");
			String str_realtimeroadworks_pastDataDayLength = pp.getProperty("realtimeroadwork_retrieval_pastDataDayLength");
			String str_realtimeroadworks_by_start_time = pp.getProperty("realtimeroadwork_retrieval_by_start_time");
			String str_realtimeroadworks_closePastDataDayLength = pp.getProperty("realtimeroadwork_retrieval_closePastDataDayLength");
			
			try{
				_realtimeroadworks_init_delay = Long.parseLong(str_realtimeroadworks_init_delay);
				log.info("Real Time Road Works Parameters - Delay = "+_realtimeroadworks_init_delay);
			}catch(Exception e){
				log.error("Configuration for Real Time Road Works Task Initial Delay Fail. Use the default delay "+CONST_DEFAULT_REALTIMEROADWORKS_INITIAL_DELAY+"ms.", e);
				_realtimeroadworks_init_delay = CONST_DEFAULT_REALTIMEROADWORKS_INITIAL_DELAY;
			}
			
			try{
				_realtimeroadworks_period = Long.parseLong(str_realtimeroadworks_period);
				log.info("Real Time Road Works Parameters - Period = "+_realtimeroadworks_period);
			}catch(Exception e){
				log.error("Configuration for Real Time Road Works Task Retrieval Period Fail. Use the default period "+CONST_DEFAULT_REALTIMEROADWORKS_PERIOD+"ms.", e);
				_realtimeroadworks_period = CONST_DEFAULT_REALTIMEROADWORKS_PERIOD;
			}
			
			try{
				_realtimeroadworks_pastDataDayLength = Long.parseLong(str_realtimeroadworks_pastDataDayLength);
				log.info("Real Time Road Works Parameters - Past Data Day Length = "+_realtimeroadworks_pastDataDayLength);
			}catch(Exception e){
				log.error("Configuration for Real Time Road Works Task Past Data Day Length Fail. Use the default period "+CONST_DEFAULT_REALTIMEROADWORKS_PAST_DATA_DAY_LENGTH+"ms.", e);
				_realtimeroadworks_pastDataDayLength = CONST_DEFAULT_REALTIMEROADWORKS_PAST_DATA_DAY_LENGTH;
			}
			
			try{
				_realtimeroadworks_retrieve_by_start_time = Boolean.parseBoolean(str_realtimeroadworks_by_start_time);
				log.info("Real Time Road Works Parameters - Retrive data via Start Time = "+String.valueOf(_realtimeroadworks_retrieve_by_start_time));
			}catch(Exception e){
				log.error("Configuration for Real Time Road Works - Retrive data via Start Time Fail. Use the default "+String.valueOf(CONST_DEFAULT_REALTIMEROADWORKS_RETRIEVE_BY_START_TIME)+".", e);
				_realtimeroadworks_retrieve_by_start_time = CONST_DEFAULT_REALTIMEROADWORKS_RETRIEVE_BY_START_TIME;
			}
			
			
			try{
				_realtimeroadworks_closePastDataDayLength = Long.parseLong(str_realtimeroadworks_closePastDataDayLength);
				log.info("Real Time Road Works Parameters - Close Past Data Day Length = "+_realtimeroadworks_closePastDataDayLength);
			}catch(Exception e){
				e.printStackTrace();
				log.error("Configuration for Real Time Road Works Close Task Past Data Day Length Fail. Use the default period "+CONST_DEFAULT_REALTIMEROADWORKS_CLOSE_PAST_DATA_DAY_LENGTH+"days.", e);
				_realtimeroadworks_closePastDataDayLength = CONST_DEFAULT_REALTIMEROADWORKS_CLOSE_PAST_DATA_DAY_LENGTH;
			}
			
			
			
			//*** eRMS use ***
			String str_erms_first_start_init_delay = pp.getProperty("erms_first_start_init_delay");
			try{
				_erms_first_start_init_delay = Long.parseLong(str_erms_first_start_init_delay);
				log.info("erms_first_start_init_delay = "+_erms_first_start_init_delay);
			}catch(Exception e){
				log.error("Configuration for _erms_first_start_init_delay failed. Use the default delay "+CONST_DEFAULT_ERMS_INITIAL_DELAY_FOR_FIRST_START+"ms.", e);
				_erms_first_start_init_delay = CONST_DEFAULT_ERMS_INITIAL_DELAY_FOR_FIRST_START;
			}
			
			//View Job Detail
			String str_erms_viewjobdetail_time = pp.getProperty("erms_viewjobdetail_time");
			try{
				int ix = str_erms_viewjobdetail_time.indexOf(':');
				_erms_viewjobdetail_time_hr = Integer.parseInt(str_erms_viewjobdetail_time.substring(0, ix));
				_erms_viewjobdetail_time_min = Integer.parseInt(str_erms_viewjobdetail_time.substring(ix+1));
				log.info("erms_viewjobdetail_time = "+_erms_viewjobdetail_time_hr+":"+_erms_viewjobdetail_time_min);
			}catch(Exception e){
				log.error("Configuration for _erms_viewjobdetail_time failed. Use the default time "+CONST_DEFAULT_ERMS_HOUR+":"+CONST_DEFAULT_ERMS_MINUTE, e);
				_erms_viewjobdetail_time_hr = CONST_DEFAULT_ERMS_HOUR;
				_erms_viewjobdetail_time_min = CONST_DEFAULT_ERMS_MINUTE;
			}
			
			//Application Road Detail
			String str_erms_approaddetail_time = pp.getProperty("erms_applicationroaddetail_time");
			try{
				int ix = str_erms_approaddetail_time.indexOf(':');
				_erms_approaddetail_time_hr = Integer.parseInt(str_erms_approaddetail_time.substring(0, ix));
				_erms_approaddetail_time_min = Integer.parseInt(str_erms_approaddetail_time.substring(ix+1));
				log.info("erms_approaddetail_time = "+_erms_approaddetail_time_hr+":"+_erms_approaddetail_time_min);
			}catch(Exception e){
				log.error("Configuration for _erms_approaddetail_time failed. Use the default time "+CONST_DEFAULT_ERMS_HOUR+":"+CONST_DEFAULT_ERMS_MINUTE, e);
				_erms_approaddetail_time_hr = CONST_DEFAULT_ERMS_HOUR;
				_erms_approaddetail_time_min = CONST_DEFAULT_ERMS_MINUTE;
			}
					
			//Road Detail
			String str_erms_roaddetail_time = pp.getProperty("erms_roaddetail_time");
			try{
				int ix = str_erms_roaddetail_time.indexOf(':');
				_erms_roaddetail_time_hr = Integer.parseInt(str_erms_roaddetail_time.substring(0, ix));
				_erms_roaddetail_time_min = Integer.parseInt(str_erms_roaddetail_time.substring(ix+1));
				log.info("erms_roaddetail_time = "+_erms_roaddetail_time_hr+":"+_erms_roaddetail_time_min);
			}catch(Exception e){
				log.error("Configuration for _erms_roaddetail_time failed. Use the default time "+CONST_DEFAULT_ERMS_HOUR+":"+CONST_DEFAULT_ERMS_MINUTE, e);
				_erms_roaddetail_time_hr = CONST_DEFAULT_ERMS_HOUR;
				_erms_roaddetail_time_min = CONST_DEFAULT_ERMS_MINUTE;
			}
			
			//Maintain Road Restriction
			String str_erms_maintroadrestrict_time = pp.getProperty("erms_maintroadrestrict_time");
			try{
				int ix = str_erms_maintroadrestrict_time.indexOf(':');
				_erms_maintroadrestrict_time_hr = Integer.parseInt(str_erms_maintroadrestrict_time.substring(0, ix));
				_erms_maintroadrestrict_time_min = Integer.parseInt(str_erms_maintroadrestrict_time.substring(ix+1));
				log.info("erms_maintroadrestrict_time = "+_erms_maintroadrestrict_time_hr+":"+_erms_maintroadrestrict_time_min);
			}catch(Exception e){
				log.error("Configuration for _erms_maintroadrestrict_time failed. Use the default time "+CONST_DEFAULT_ERMS_HOUR+":"+CONST_DEFAULT_ERMS_MINUTE, e);
				_erms_maintroadrestrict_time_hr = CONST_DEFAULT_ERMS_HOUR;
				_erms_maintroadrestrict_time_min = CONST_DEFAULT_ERMS_MINUTE;
			}
			
			//Expressway Work Allow
			String str_erms_exprswywrkallw_time = pp.getProperty("erms_exprswywrkallw_time");
			try{
				int ix = str_erms_exprswywrkallw_time.indexOf(':');
				_erms_exprswywrkallw_time_hr = Integer.parseInt(str_erms_exprswywrkallw_time.substring(0, ix));
				_erms_exprswywrkallw_time_min = Integer.parseInt(str_erms_exprswywrkallw_time.substring(ix+1));
				log.info("erms_exprswywrkallw_time = "+_erms_exprswywrkallw_time_hr+":"+_erms_exprswywrkallw_time_min);
			}catch(Exception e){
				log.error("Configuration for _erms_exprswywrkallw_time failed. Use the default time "+CONST_DEFAULT_ERMS_HOUR+":"+CONST_DEFAULT_ERMS_MINUTE, e);
				_erms_exprswywrkallw_time_hr = CONST_DEFAULT_ERMS_HOUR;
				_erms_exprswywrkallw_time_min = CONST_DEFAULT_ERMS_MINUTE;
			}
			
			log.info("Properties Initialization for RIMSRO done!");
		}
		catch (Exception e)
		{  
			log.error("RIMS_Importer.RIMS_Importer ",e);
			System.exit(1);
		}

		// get data retrieving time in sec.
		int ix = _retrievingtime.indexOf(':');
		//long r_hour = Long.parseLong(_retrievingtime.substring(0, ix));
		//long r_min = Long.parseLong(_retrievingtime.substring(ix+1));
		_r_hour = Integer.parseInt(_retrievingtime.substring(0, ix));
		_r_min = Integer.parseInt(_retrievingtime.substring(ix+1));
		//_r_TimeSec = getTimeInSec(r_hour, r_min, 0);

		//log.info("data retrieving time : "+_r_TimeSec);
		log.info("RIMSRO data retrieving time : "+_r_hour+":"+_r_min);

		// set time zone
		SimpleTimeZone stz = new SimpleTimeZone(28800000, "SGT");
		TimeZone.setDefault(stz);

		_db_agent = new DB_Handler(_hostname, _listenport, _serviceid, _username, _passwd);
		new RIMSROCorbaClientThread(prop_files[1]).start();
	} /* END OF CONSTRUCTOR */

    /**
     * Initialize thread for initializing RIMS Real Time Road Works
     */
    public void initRealTimeRoadWorksThread(){
		log.info("Scheduling Real Time Road Works Retrieval Task with " +
				"initial delay=" + _realtimeroadworks_init_delay + "ms & " +
				"period=" + _realtimeroadworks_period + "ms.");
		
		Runnable realTimeRoadWorksRetrievalTask = new Runnable(){
			@Override
    		public void run(){
				DB_Handler realTimeRoadWork_DB_agent = new DB_Handler(_hostname, _listenport, _serviceid, _username, _passwd);
				RIMSRORealTimeRoadWorksThread.start(realTimeRoadWork_DB_agent, _realtimeroadworks_pastDataDayLength, _realtimeroadworks_retrieve_by_start_time, _realtimeroadworks_closePastDataDayLength);
    		}
		};
		executorService.scheduleAtFixedRate(realTimeRoadWorksRetrievalTask, _realtimeroadworks_init_delay, _realtimeroadworks_period, TimeUnit.MILLISECONDS);
			
    	log.info("Real Time Road Works Retrieval Task scheduled...");
    }
    
    /**
     * eRMS Threads initializations
     */
    public void initViewJobDetailThread()
    {
		Runnable eRMSViewJobDetailRetrievalTask = new Runnable(){
			@Override
    		public void run(){
    			DB_Handler _DB_agent = new DB_Handler(_hostname, _listenport, _serviceid, _username, _passwd);
    			ERMSViewJobDetailThread.start(_DB_agent);
    		}
		};
		
    	//For first connection, we will retrieve the data after the initial delay period indicated in rimsro-properties-file
    	//schedule one shot execution service
    	if(_first_connect)
    	{
    		log.info("Scheduling first connect View Job Detail Retrieval Task with "+"initial delay="+_erms_first_start_init_delay+" ms");
    		executorService.schedule(eRMSViewJobDetailRetrievalTask, _erms_first_start_init_delay, TimeUnit.MILLISECONDS);
    	}
    	
    	//schedule subsequent retrieve data daily
    	//determine the first delay for the subsequent retrieval of data.
    	long timeDelay = calDelay(_erms_viewjobdetail_time_hr, _erms_viewjobdetail_time_min);
    	   	
		//Schedule fixed rate 24Hour
    	executorService.scheduleAtFixedRate(eRMSViewJobDetailRetrievalTask, timeDelay, CONST_DEFAULT_ERMS_RETRIVAL_PERIOD, TimeUnit.MILLISECONDS);
    	
    	log.info("View Job Detail Retrieval Tasks scheduled...");
    }
    
    public void initApplicationRoadDetailThread()
    {
		Runnable eRMSAppRoadDetailRetrievalTask = new Runnable(){
			@Override
    		public void run(){
    			DB_Handler _DB_agent = new DB_Handler(_hostname, _listenport, _serviceid, _username, _passwd);
    			ERMSApplicationRoadDetailThread.start(_DB_agent);
    		}
		};
		
    	//For first connection, we will retrieve the data after the initial delay period indicated in rimsro-properties-file
    	//schedule one shot execution service
    	if(_first_connect)
    	{
    		log.info("Scheduling first connect Application Road Detail Retrieval Task with "+"initial delay="+_erms_first_start_init_delay+" ms");
    		executorService.schedule(eRMSAppRoadDetailRetrievalTask, _erms_first_start_init_delay, TimeUnit.MILLISECONDS);
    	}
    	
    	//schedule subsequent retrieve data daily
    	//determine the first delay for the subsequent retrieval of data.
    	long timeDelay = calDelay(_erms_approaddetail_time_hr, _erms_approaddetail_time_min);
    	
		//Schedule fixed rate 24Hour
    	executorService.scheduleAtFixedRate(eRMSAppRoadDetailRetrievalTask, timeDelay, CONST_DEFAULT_ERMS_RETRIVAL_PERIOD, TimeUnit.MILLISECONDS);
    	
    	log.info("Application Road Detail Retrieval Tasks scheduled...");
		
    }
    
    public void initRoadDetailThread()
    {
		Runnable eRMSRoadDetailRetrievalTask = new Runnable(){
			@Override
    		public void run(){
    			DB_Handler _DB_agent = new DB_Handler(_hostname, _listenport, _serviceid, _username, _passwd);
    			ERMSRoadDetailThread.start(_DB_agent);
    		}
		};
		
    	//For first connection, we will retrieve the data after the initial delay period indicated in rimsro-properties-file
    	//schedule one shot execution service
    	if(_first_connect)
    	{
    		log.info("Scheduling first connect Road Detail Retrieval Task with "+"initial delay="+_erms_first_start_init_delay+" ms");
    		executorService.schedule(eRMSRoadDetailRetrievalTask, _erms_first_start_init_delay, TimeUnit.MILLISECONDS);
    	}
    	
    	//schedule subsequent retrieve data daily
    	//determine the first delay for the subsequent retrieval of data.
    	long timeDelay = calDelay(_erms_roaddetail_time_hr, _erms_roaddetail_time_min);
    	
		//Schedule fixed rate 24Hour
    	executorService.scheduleAtFixedRate(eRMSRoadDetailRetrievalTask, timeDelay, CONST_DEFAULT_ERMS_RETRIVAL_PERIOD, TimeUnit.MILLISECONDS);
    	
    	log.info("Road Detail Retrieval Tasks scheduled...");
    }
    
    public void initMaintainRoadRestrictionThread()
    {
		Runnable eRMSMaintainRoadRestrictTask = new Runnable(){
			@Override
    		public void run(){
    			DB_Handler _DB_agent = new DB_Handler(_hostname, _listenport, _serviceid, _username, _passwd);
    			ERMSMaintainRoadRestrictionThread.start(_DB_agent);
    		}
		};
		
    	//For first connection, we will retrieve the data after the initial delay period indicated in rimsro-properties-file
    	//schedule one shot execution service
    	if(_first_connect)
    	{
    		log.info("Scheduling first connect Maintain Road Restriction Retrieval Task with "+"initial delay="+_erms_first_start_init_delay+" ms");
    		executorService.schedule(eRMSMaintainRoadRestrictTask, _erms_first_start_init_delay, TimeUnit.MILLISECONDS);
    	}
    	
    	//schedule subsequent retrieve data daily
    	//determine the first delay for the subsequent retrieval of data.
    	long timeDelay = calDelay(_erms_maintroadrestrict_time_hr, _erms_maintroadrestrict_time_min);
    	
		//Schedule fixed rate 24Hour
    	executorService.scheduleAtFixedRate(eRMSMaintainRoadRestrictTask, timeDelay, CONST_DEFAULT_ERMS_RETRIVAL_PERIOD, TimeUnit.MILLISECONDS);
    	
    	log.info("Maintain Road Restriction Retrieval Tasks scheduled...");
    }
    
    public void initExpresswayWorkAllowThread()
    {
		Runnable eRMSExpresswayWorkAllowTask = new Runnable(){
			@Override
    		public void run(){
    			DB_Handler _DB_agent = new DB_Handler(_hostname, _listenport, _serviceid, _username, _passwd);
    			ERMSExpresswayWorkAllowThread.start(_DB_agent);
    		}
		};
		
    	//For first connection, we will retrieve the data after the initial delay period indicated in rimsro-properties-file
    	//schedule one shot execution service
    	if(_first_connect)
    	{
    		log.info("Scheduling first connect Expressway Work Allow Retrieval Task with "+"initial delay="+_erms_first_start_init_delay+" ms");
    		executorService.schedule(eRMSExpresswayWorkAllowTask, _erms_first_start_init_delay, TimeUnit.MILLISECONDS);
    	}
    	
    	//schedule subsequent retrieve data daily
    	//determine the first delay for the subsequent retrieval of data.
    	long timeDelay = calDelay(_erms_exprswywrkallw_time_hr, _erms_exprswywrkallw_time_min);
    	
		//Schedule fixed rate 24Hour
    	executorService.scheduleAtFixedRate(eRMSExpresswayWorkAllowTask, timeDelay, CONST_DEFAULT_ERMS_RETRIVAL_PERIOD, TimeUnit.MILLISECONDS);
    	
    	log.info("Expressway Work Allow Retrieval Tasks scheduled...");
    }
    
    //Time Difference calculation for scheduling
    public long calDelay(int retrieval_hr, int retrieval_min)
    {
		//Get Current time of the day
		Calendar cal = Calendar.getInstance();
		int current_time_hr = cal.get(Calendar.HOUR_OF_DAY);
		int current_time_min = cal.get(Calendar.MINUTE);
		log.info("Current Date: "+cal.get(Calendar.DATE));
		log.info("Current Time "+current_time_hr+":"+current_time_min);
		
		long currentTimeinMillisec = cal.getTimeInMillis();
		
		//Set the Hour and minute to retrieval time
		Calendar cal2 = Calendar.getInstance();
		cal2.set(Calendar.HOUR_OF_DAY, retrieval_hr);
		cal2.set(Calendar.MINUTE, retrieval_min);
		cal2.clear(Calendar.SECOND);
		cal2.clear(Calendar.MILLISECOND);
		long nextTime_hr = cal2.get(Calendar.HOUR_OF_DAY);
		long nextTime_min = cal2.get(Calendar.MINUTE);
		//log.info("Cal2 Date: "+cal2.get(Calendar.DATE));
		log.info("Defined Daily Retrieval Time: "+nextTime_hr+":"+nextTime_min);
		
		long nextTimeinMillisec = cal2.getTimeInMillis();
		
		//timeDiff is positive if Retrieval time is later than the current time
		long timeDiff = nextTimeinMillisec - currentTimeinMillisec;
		log.info("timeDiff: "+timeDiff+"ms");

    	//Retrieval time has already passed or
		//If retrieval time is near to the scheduled time (the first connect schedule has already took care of the first retrieval)
		//Calculate the delay for next retrieval on the next day
    	if( timeDiff <= _erms_first_start_init_delay )
    	{
    		if(timeDiff < 0)
    		{
    			log.info("Defined Daily Retrieval Time has passed.");
    		}
    		else
    		{
    			log.info("Defined Daily Retrieval Time is within the initial start up delay.");
    		}
    		
    		cal2.add(Calendar.DATE, 1);
    		cal2.set(Calendar.HOUR_OF_DAY, retrieval_hr);
    		cal2.set(Calendar.MINUTE, retrieval_min);
    		cal2.clear(Calendar.SECOND);
    		cal2.clear(Calendar.MILLISECOND);
    		nextTimeinMillisec = cal2.getTimeInMillis();
    		
    		timeDiff = nextTimeinMillisec - currentTimeinMillisec;
    		
    		nextTime_hr = cal2.get(Calendar.HOUR_OF_DAY);
    		nextTime_min = cal2.get(Calendar.MINUTE);
    	}
    	
    	log.info("Next Retrieval Date: "+cal2.get(Calendar.DATE));
    	log.info("Next Retrieval Time: "+nextTime_hr+":"+nextTime_min);
    	    	    	
    	return timeDiff;
    }
    
    //Multi-threading use
    private void initExecutorService()
    {
		executorService = Executors.newScheduledThreadPool(1);
    }
    
	private void registerExecutorServiceShutDownHook() 
	{
		Runtime.getRuntime().addShutdownHook(new Thread() {
			   @Override
			   public void run() {
				   executorService.shutdownNow();
			   }
			  });
	}
	
	/**
	 * It retrieves data at given time and send data at another given time. 
	 * It begins to try connecting to database at specified time, and keep on trying until 
	 * success or until a giveup time. once connected, it queries data then sleep, then send data 
	 * to data fusion at another specified time. this whole round is done once a day. If the 
	 * sending time is past when the connection is successful, it send data immediately, no more 
	 * sleep.
	 */
	public void doit() 
	{
		try
		{
			log.info("sleep for 5 minutes to let OIE Corba server ready");
			Thread.sleep(300000);//sleep for 5 minutes to let OIE Corba server ready
		}
		catch(Exception timeout)
		{}
		while (true) 
		{
			try 
			{
				if (!getConnected()) 
				{
					_dataStatus = false;
					continue;
				}
				
				List<structincident> plannedRoadOpenning = getPlannedRoadOpenning();
				List<structincident> ongoingRoadOpenning = getOngoingRoadOpenning();

				//          if (!_first_connect) sleepBeforeSendingData();
				//log.info("# RIMS Road Work Records to Send : " + si_v.size());
				log.info("# RIMS Road Work Records to Send : " + ongoingRoadOpenning.size());
				if (ongoingRoadOpenning.size()!=0)
				{
					_intf.RIMSRO_Road_Opening( (structincident[]) ongoingRoadOpenning.toArray(new structincident[0]));
					_dataStatus = true;
				}
				else
				{
					_dataStatus = false;
				}
				//log.info("The total records sent: "+si_v.size());
				log.info("The total records sent: "+ongoingRoadOpenning.size());
				ongoingRoadOpenning = null;

				//modified by wangdy on 20040827 as requested by LTA change request
				//log.info("# RIMS Road Work (Planed) Records to Send : " + plan_v.size());
				log.info("# RIMS Road Work (Planed) Records to Send : " + plannedRoadOpenning.size());
				if (plannedRoadOpenning.size()!=0)
				{
					_intf.RIMSRO_Road_Opening_Planned( (structincident[]) plannedRoadOpenning.toArray(new structincident[0]));
					_dataStatus = true;
				}
				//log.info("The total records sent: "+plan_v.size());
				log.info("The total records sent: "+plannedRoadOpenning.size());
				plannedRoadOpenning = null;
			} 
			catch(Exception e)
			{
				log.error("RIMS_Importer.doit ", e);
				//System.err.print("Exception: ");
				//System.err.println(e.getMessage());
				_dataStatus = false;
			}
			if (_first_connect) _first_connect = false;
		} /* while() */
	} /* END OF doit() */

	private List<structincident> getPlannedRoadOpenning() {
		List<structincident> result = new ArrayList<structincident>();
		
		// Get Start & End Date
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH,1);
		String sDate = new Timestamp(cal.getTime().getTime()).toString().substring(0,10)+" 000000"; 
		cal.add(Calendar.MONTH,6);
		String eDate = new Timestamp(cal.getTime().getTime()).toString().substring(0,10)+" 000000";  
		
		List<String> criteria = new ArrayList<String>();
		criteria.add("est_start_date>to_date('" +sDate+"','YYYY-MM-DD Hh24MISS')");
		criteria.add("est_start_date<=to_date('" +eDate+"','YYYY-MM-DD Hh24MISS')");

		log.info("Retrieving Planned Road Openning Informations::");
		result.addAll(getRoadOpenningFromLTA_INTERNAL(criteria));
		log.info("Retrieved " + result.size() + " after from LTA_INTERNAL (Planned RO)");
		result.addAll(getRoadOpenningFromKRDL_TRNCHNG(criteria));
		log.info("Retrieved " + result.size() + " after from KRDL_TRNCHNG (Planned RO)");
		
		return result;
	}

	private List<structincident> getRoadOpenningFromLTA_INTERNAL(List<String> criterias) {
		List<structincident> result = new ArrayList<structincident>();
		// Tian He: LTA_INTERNAL_PLAN is requested to be ignored by AiSeong on 05/02/2016
//		String strQuery = "select * from lta_internal_plan where est_start_date>to_date('" +
//		sDate+"','YYYY-MM-DD Hh24MISS') and est_start_date<=to_date('"+
//		eDate+"','YYYY-MM-DD HH24MISS') order by est_start_date";
		
		// Preparing Query
		StringBuilder sb = new StringBuilder();
		sb.append("select * from lta_internal ");
		if(!criterias.isEmpty()){
			sb.append(" where ");
		}
		Iterator<String> iter = criterias.iterator();
		while(iter.hasNext()){
			sb.append(iter.next() + " ");
			
			if(iter.hasNext()){
				sb.append(" AND ");
			}
		}
		sb.append(" order by est_start_date");
		String strQuery = sb.toString();
		
		log.info("Select from LTA_INTERNAL with :: " + strQuery);
		log.info("Gathering Road Openning Information from LTA_INTERNAL: Critiria => " + criterias.toString());
		ResultSet  rs = _db_agent.execWithStatementRelease(strQuery);
		// --
		log.info("/=====================================================================\\");
		try {
			while (rs.next())
			{
				String trnchng_appl_nbr = getResultSetString(rs, "TRNCHNG_APPL_NBR");
				String applcnt_name = getResultSetString(rs, "APPLCNT_NAME");
				String applcnt_desgn = getResultSetString(rs, "APPLCNT_DESGN");
				String applcnt_tel_nbr = getResultSetString(rs, "APPLCNT_TEL_NBR");
				String applcnt_pager_nbr = getResultSetString(rs, "APPLCNT_PAGER_NBR");
				String svc_dept_name = getResultSetString(rs, "SVC_DEPT_NAME");
				String cont_name = getResultSetString(rs, "CONT_NAME");
				String cont_tel_nbr = getResultSetString(rs, "CONT_TEL_NBR");
				String opening_desc = getResultSetString(rs, "OPENING_DESC");
				String road_name = getResultSetString(rs, "ROAD_NAME");
				String loc_desc = getResultSetString(rs, "LOC_DESC");
				int est_start_date = convRoDate(getResultSetString(rs, "EST_START_DATE"));
				int est_end_date = convRoDate(getResultSetString(rs, "EST_END_DATE"));
				String ro_other_ = "applcnt_name="+applcnt_name+
				"|applcnt_desgn="+applcnt_desgn+
				"|opening_desc="+opening_desc+
				"|applcnt_pager_nbr="+applcnt_pager_nbr+
				"|cont_tel_nbr="+cont_tel_nbr+
				"|applcnt_tel_nbr="+applcnt_tel_nbr+
				"|loc_desc="+loc_desc+
				"|cont_name="+cont_name;
				
				structincident currRoadOpenning = new structincident("RMI"+trnchng_appl_nbr, 
						"ROAD WORK", est_start_date, 0, est_end_date, 2359, (svc_dept_name == null)?"":svc_dept_name,
								"", (road_name == null)?"":road_name, 0, 0, 0, 0, "", "",
										"", "", "", 0, ro_other_);
				result.add(currRoadOpenning);
			}
		} catch (Exception e) {
			log.error("Error encountered when retrieving Road Openning from LTA_INTERNAL", e);
		} finally{
			if(rs!=null){
				try {
					rs.close();
				} catch (Exception e) {
					log.error("Error encountered when closing ResultSet for retrieving Road Openning (LTA_INTERNAL)", e);
				}
				rs = null;
			}
		}
		log.info("\\=====================================================================/");
		return result;
	}

	private List<structincident> getRoadOpenningFromKRDL_TRNCHNG(List<String> criterias) {
		List<structincident> result = new ArrayList<structincident>();
		
		if(checkKRDL_LOGNeedUpdate()){
			// Preparing Query
			StringBuilder sb = new StringBuilder();
			sb.append("select * from krdl_trnchng ");
			if(!criterias.isEmpty()){
				sb.append(" where ");
			}
			Iterator<String> iter = criterias.iterator();
			while(iter.hasNext()){
				sb.append(iter.next() + " ");
				
				if(iter.hasNext()){
					sb.append(" AND ");
				}
			}
			String strQuery = sb.toString();
			
			log.info("Select from KRDL_TRNCHNG with :: " + strQuery);
			log.info("Gathering Road Openning from KRDL_TRNCHNG: Critiria => " + criterias.toString());
			ResultSet  rs = _db_agent.exec(strQuery);
			// --
			log.info("/=====================================================================\\");
			try {
				while (rs.next())
				{
					String appl_nbr_ = getResultSetString(rs, "TRNCHNG_APPL_NBR");
					String emerg_ind_ = getResultSetString(rs, "EMERG_IND");
					String svc_dept_name_ = getResultSetString(rs, "SVC_DEPT_NAME");
					String opening_desc_ = getResultSetString(rs, "OPENING_DESC");
					String applcnt_name_ = getResultSetString(rs, "APPLCNT_NAME");		
					String div_name_ = getResultSetString(rs, "DIV_NAME");
					String recd_date_ = getResultSetString(rs, "RECD_DATE");
					String apprv_date_ = getResultSetString(rs, "APPRV_DATE");
					String apprv_off_rem_ = getResultSetString(rs, "APPRV_OFF_REM");
					String appl_status_ = getResultSetString(rs, "APPL_STATUS");
					String loc_desc_ = getResultSetString(rs, "LOC_DESC");
					String est_start_date_ = getResultSetString(rs, "EST_START_DATE");
					String est_end_date_ = getResultSetString(rs, "EST_END_DATE");
					String road_name_ = getResultSetString(rs, "ROAD_NAME");
					String tel_nbr_ = getResultSetString(rs, "APPLCNT_TEL_NBR");
					int tel_exten_ = rs.getInt("APPLCNT_TEL_EXTEN");
					String pager_nbr_ = getResultSetString(rs, "APPLCNT_PAGER_NBR");
					String fax_nbr_ = getResultSetString(rs, "APPLCNT_FAX_NBR");
					int iEstStartDate = convRoDate(est_start_date_);
					int iEstEndDate = convRoDate(est_end_date_);

					String ro_other_ = "emerg_ind="+emerg_ind_+
					"|opening_desc="+opening_desc_+
					"|applcnt_name="+applcnt_name_+
					"|div_name="+div_name_+
					"|recd_date="+recd_date_+
					"|apprv_date="+apprv_date_+
					"|apprv_off_rem="+apprv_off_rem_+
					"|appl_status="+appl_status_+
					"|loc_desc="+loc_desc_+
					"|applcnt_tel_nbr="+tel_nbr_+
					"|appl_tel_exten="+tel_exten_+
					"|appl_pager_nbr="+pager_nbr_+
					"|appl_fax_bnr="+fax_nbr_;

					structincident currRoadOpenning = new structincident("RM"+appl_nbr_, "ROAD WORK",
							iEstStartDate, 0, iEstEndDate, 2359, (svc_dept_name_ == null)?"":svc_dept_name_,
									"", (road_name_ == null)?"":road_name_, 0, 0, 0, 0, "", "", "",
											"", "", 0, ro_other_);
					result.add(currRoadOpenning);
				}
			} catch (Exception e) {
				log.error("Error encountered when retrieving Road Openning from KRDL_TRNCHNG", e);
			} finally{
				if(rs!=null){
					try {
						rs.close();
					} catch (Exception e) {
						log.error("Error encountered when closing ResultSet for retrieving Road Openning (KRDL_TRNCHNG)", e);
					}
					rs = null;
				}
			}
			log.info("\\=====================================================================/");
		}else{
			_dataStatus = false;
			_db_agent.disconnt();
		}
		
		return result;
	}

	private List<structincident> getOngoingRoadOpenning() {
		List<structincident> result = new ArrayList<structincident>();
		
		// Get Tomorrow Date (This should be ran @ 11pm of today, so get for tomorrow...)
		Calendar cal2 = Calendar.getInstance();
		cal2.add(Calendar.DAY_OF_MONTH,1);
		String strDate = new Timestamp(cal2.getTime().getTime()).toString().substring(0,10)+" 000000"; 
		
		List<String> criteria = new ArrayList<String>();
		criteria.add("est_start_date<=to_date('" +strDate+"','YYYY-MM-DD Hh24MISS')");
		criteria.add("est_end_date>to_date('" +strDate+"','YYYY-MM-DD Hh24MISS')");
		
		log.info("Retrieving Planned Road Openning Informations::");
		result.addAll(getRoadOpenningFromLTA_INTERNAL(criteria));
		log.info("Retrieved " + result.size() + " after from LTA_INTERNAL (Ongoing RO)");
		result.addAll(getRoadOpenningFromKRDL_TRNCHNG(criteria));
		log.info("Retrieved " + result.size() + " after from KRDL_TRNCHNG (Ongoing RO)");
		
		return result;
	}
	
	private boolean checkKRDL_LOGNeedUpdate() {
		boolean result = false;
		ResultSet rsinfo = null;
		try {
			// check the transaction log
			String query_string = "select LAST_TRN_DATE from KRDL_LOG where to_char(LAST_TRN_DATE,"
					+ "'YYYY-MM-DD')=to_char(sysdate,'YYYY-MM-DD')";
			// log.info("select data from KRDL_LOG");
			// --
			// log.info("select data from KRDL_LOG");
			log.info(query_string);
			log.info(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
			// --
			rsinfo = _db_agent.exec(query_string);
			result = rsinfo.next();
		} catch (SQLException e) {
			log.error("Error Encountered when checking KRDL_LOG table", e);
			result = false;
		}finally{
			if(rsinfo!=null){
				try {
					rsinfo.close();
				} catch (SQLException e) {
					log.error("Error Encountered when releasing ResultSet for KRDL_LOG table", e);
				}finally{
					rsinfo = null;
				}
			}
		}
		result = (result || _first_connect);
		return result;
	}

	/**
	 * Try connecting to database from a certain time and keep on trying until 23 hours
	 * elapsed.
	 *
	 * @return	boolean true if connection to database is successful. false otherwise.
	 */
	private boolean getConnected() 
	{
		if (!_first_connect)
			//sleepTilSomeTime(_r_TimeSec);
			sleepTilSomeTime();

		long end_tm =  System.currentTimeMillis() + 23*60*60*1000;
		while (true) 
		{
			//log.info("Trying to connect to RIMS database server ..."); 
			log.info("Trying to connect to RIMS database server ...");
			if (_db_agent.connect()) return true;
			if (System.currentTimeMillis() > end_tm) return false;
			try 
			{      
				Thread.sleep(5*60*1000);
			} 
			catch (Exception e) 
			{ 
				log.error("RIMS_Importer.getConnected "+e.toString());
				//e.printStackTrace(); 
			}     
		}
	} /* END OF getConnected() */

	/**
	 * Sleep until it is time to send the data. If current time is past data sending
	 * time, return immediately without sleeping. Otherwise, sleep until data sending
	 * time.
	 */
	//  private void sleepBeforeSendingData() 
	//  {
	//    // get current hour & min
	//    Calendar cal = Calendar.getInstance();
	//    long cur_hour = cal.get(Calendar.HOUR_OF_DAY);
	//    long cur_min = cal.get(Calendar.MINUTE);
	//    long cur_sec = cal.get(Calendar.SECOND);
	//    long cur_TimeSec = getTimeInSec(cur_hour, cur_min, cur_sec);
	//    log.info("cur_TimeSec = "+cur_TimeSec);
	//    if (_r_TimeSec < _s_TimeSec ) 
	//    {
	//      if (cur_TimeSec < _r_TimeSec || cur_TimeSec > _s_TimeSec) 
	//        return;
	//    } 
	//    else 
	//    {
	//      if (cur_TimeSec < _r_TimeSec && cur_TimeSec > _s_TimeSec) 
	//        return;
	//    }
	//    sleepTilSomeTime(_s_TimeSec);
	//  } /* END OF sleepBeforeSendingData() */

	/**
	 * Sleep until the specified time.
	 *
	 * @param	time_awaken	the number of seconds from midnight 00:00.
	 */
	//private void sleepTilSomeTime(long time_awaken) 
	//  private void sleepTilSomeTime(long time_awaken)
	//  {      
	//    long delay_millisec;
	//
	//    Calendar cal = Calendar.getInstance();
	//    long hour = cal.get(Calendar.HOUR_OF_DAY);
	//    long min = cal.get(Calendar.MINUTE);
	//    log.info("cur hour="+hour+":"+min);
	//    long sec = cal.get(Calendar.SECOND);
	//    delay_millisec = (time_awaken - getTimeInSec(hour, min, sec)) * 1000;
	//    if (delay_millisec < 0) 
	//    {
	//      delay_millisec = 24*60*60*1000 + delay_millisec;
	//    } 
	//    try 
	//    {
	//      log.info("will sleep "+delay_millisec+" milli-seconds");
	//      log.info("before sleep, time is "+Calendar.getInstance().getTime().toString());
	//      Thread.sleep(delay_millisec);
	//      log.info("after sleep, time is "+Calendar.getInstance().getTime().toString());
	//    } 
	//    catch (Exception e) 
	//    { 
	//      log.info("RIMS_Importer.sleepTilSomeTime "+e.toString());
	//      e.printStackTrace(); 
	//    }
	//  } /* END OF sleepTilSomeTime() */
	private void sleepTilSomeTime()
	{     
		int m_hour, m_min;
		boolean flag = true;
		Calendar cal = null;

		//log.info("before sleep, time is " + Calendar.getInstance().getTime().toString());
		//sleep 5 minutes first
		try
		{
			Thread.sleep(300000);
		}
		catch(Exception e)
		{
			//e.printStackTrace();
			log.info("RIMS_Importer.sleepTilSomeTime " + e.toString());
		}
		//check the time is correct every one minutes
		while (flag)
		{
			cal = Calendar.getInstance();
			m_hour = cal.get(Calendar.HOUR_OF_DAY);
			m_min = cal.get(Calendar.MINUTE);
			if ((m_hour==_r_hour) && (m_min==_r_min))
			{
				flag = false;
			}
			else
			{//sleep one minute
				try 
				{
					Thread.sleep(60000);
				}
				catch (Exception e) 
				{
					//e.printStackTrace();
					log.error("RIMS_Importer.sleepTilSomeTime " + e.toString());
				}
			}
		}
		//log.info("after sleep, time is " + Calendar.getInstance().getTime().toString());
		log.info("after sleep, time is " + Calendar.getInstance().getTime().toString());
	} /* END OF sleepTilSomeTime() */


	/**
	 * Convert a date field from road opening database to yyyymmdd in int.
	 * the format of original date data is "yyyy-mm-dd hh:mm:ss.t".
	 */
	private int convRoDate(String rdop_date) 
	{
		int spc_ix = rdop_date.indexOf(' ');
		StringTokenizer d_tok = new StringTokenizer(rdop_date.substring(0, spc_ix), "-");
		int yyyy = Integer.parseInt(d_tok.nextToken());
		int mm = Integer.parseInt(d_tok.nextToken());
		int dd = Integer.parseInt(d_tok.nextToken());
		d_tok = null;
		return yyyy * 10000 + mm * 100 + dd;
	} /* END OF convRoDate() */
	
	private String getResultSetString(ResultSet rs, String Key) throws Exception{
		if(rs==null || Key==null || Key.isEmpty()){
			throw new Exception("Error: getResultSetString() invalid inputs.");
		}
		String resultString = rs.getString(Key);
		if(resultString == null){
			resultString = "";
		}
		if(resultString.length()==1 && resultString.equalsIgnoreCase(Character.toString('\0'))){
			return " ";
		}
		return resultString.replaceAll("\0", " ");
	}

} /* END OF CLASS: RIMS_Importer() */