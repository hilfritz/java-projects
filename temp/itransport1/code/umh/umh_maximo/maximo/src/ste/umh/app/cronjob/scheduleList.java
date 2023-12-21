package ste.umh.app.cronjob;


import java.sql.*;
import java.text.*;
import java.util.*;
import java.io.*;
import java.text.DateFormat;
import java.io.Serializable;
import psdi.server.*;

public class scheduleList {
   
	/*
	 *	Author : Adji	
	 *
	 *	@CVS $Revision: 1.3 $
 	 *	@Date Modified $Date: 2005/06/22 10:40:20 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: scheduleList.java,v $
 	 *	@Revision History Revision 1.3  2005/06/22 10:40:20  adji
 	 *	@Revision History adji20050622 : add in cvs log
 	 *	@Revision History
	 *
	 */


    String myclassname;
    String cls_desc;
    String start_date  ;
    String start_time ;
    String mytime_dur;
    String x_date  ;
    String x_time ;
    String mypop;
    int cron_type,interval_time,task_uid;
        
	GregorianCalendar myXTimeDate,myStartTimeDate;
	
    private java.sql.Connection  con = null;
    java.util.Date d;
    
	private String databaseName= "";
	private String userName = "";
	private String password = "";
	private String maximoDirectory = "";
	private String serverName = "";
	private String portNumber = "";
	private String dburl = "";
	private final String selectMethod = "cursor";
    Format formatter;
 
 	public void scheduleList(){
 		
				
 	}
 	

	public void setScheduleBasicData(String smaximoDirectory,String suserName,String spassword,String sdburl){
		
		this.maximoDirectory = smaximoDirectory;
		this.password = spassword;
		this.userName = suserName;
		this.dburl = sdburl;
		
	}

    public void setTask_uid( int value )
    {
        this.task_uid = value;
    }
    
    public int getTask_uid()
    {
        return task_uid;
    }
    
    
    
    public void setInterval_time( int value )
    {
        this.interval_time = value;
    }
    
    
    public void setClassname(String value)
    {
        this.myclassname = value;
    }
    
    public void setMycls_desc(String value)
    {
        this.cls_desc = value;
    }
    
    public void setMycron_type( int value )
    {
        this.cron_type = value;
    }
    
    public void setStart_date(String value)
    {
        this.start_date = value;
    }
    
    public void setStart_time(String value)
    {
        this.start_time = value;
    }
    
    public void setMytime_dur(String value)
    {
        this.mytime_dur = value;
    }
    
    public void setX_date(String value)
    {
        this.x_date = value;
    }
    
    public void setX_time(String value)
    {
        this.x_time = value;
    }
    
   
    
    //begin return data
    

    
    public int getInterval_time()
    {
        return interval_time;
    }
    
    
    public String getClassname()
    {
        return myclassname;
    }
    
    public String getMycls_desc()
    {
        return cls_desc ;
    }
    
    public int getMycron_type()
    {
        return cron_type ;
    }
    
    public String getMycronType()
    {
    	if(cron_type == 1){
    		return "Repetition Type";
    		}
    	else{
    		return "Fixed Type";
    		}
    		
    }
    
    
    public String getMytimeDur()
    {
    	if(mytime_dur.equals("s")){
    		return "Second(s)";
    		}
    	else if(mytime_dur.equals("m")){
    		return "Minute(s)";
    		}
    	else if(mytime_dur.equals("H")){
    		return "Hour(s)";
    		}
    	else if(mytime_dur.equals("D")){
    		return "Day(s)";
    		}
    	else if(mytime_dur.equals("w")){
    		return "Week(s)";
    		}
    	else if(mytime_dur.equals("M")){
    		return "Month(s)";
    		}
    	else if(mytime_dur.equals("y")){
    		return "Year(s)";
    		}
    	else{
    		return mytime_dur;
    	}
        
    }
    
    
    public String getStart_date()
    {
        formatter = new SimpleDateFormat("dd MMMM yyyy");
        d = myStartTimeDate.getTime();
        return formatter.format(d);
    }
    
    public String getStart_time()
    {
        formatter = new SimpleDateFormat("HH:mm");
        d = myStartTimeDate.getTime();
        return formatter.format(d);
    }
    
    
    public String getStart_date_input()
    {
        
        return start_date;
    }
    
    public String getStart_time_input()
    {
        return start_time;
    }
    
    
    public String getMytime_dur()
    {
        return mytime_dur ;
    }
    
    public String getX_date()
    {
		formatter = new SimpleDateFormat("dd MMMM yyyy");
        d = myXTimeDate.getTime();
        return formatter.format(d);
    }
    
    
    
    public String getX_time()
    {
    	formatter = new SimpleDateFormat("HH:mm");
    	d = myXTimeDate.getTime();
        return formatter.format(d);
    }
    
    
    
    public String getX_date_input()
    {
        return x_date;
    }
    
    
    
    public String getX_time_input()
    {
        return x_time;
    }
    
        protected static String logfile = "testfile.txt";
    
		public String getRunningClassResult(String steRunningClass){
			
			String outputResult = "";
				
				
				try{
//			
				Runtime ste_run = Runtime.getRuntime();
				Process ste_process;
				ste_process = ste_run.exec("java " + steRunningClass + "    " + maximoDirectory);		
				outputResult = OutputStrmInOut(ste_process,steRunningClass);

				    	}
						catch(Exception poe){
							
							outputResult = poe.toString();
							
						}
			
			
			return outputResult;
			
			
		}
      
        
	public String OutputStrmInOut(Process a,String className){
	
	
		StringBuffer l_sb = new StringBuffer();
		l_sb.append("Process started for " + className + "\n");
		
		try{
			
			
			InputStream stdnoerr = a.getInputStream();
	  String line = null;
	  InputStreamReader isr = new InputStreamReader(stdnoerr);
			BufferedReader br = new BufferedReader(isr);
	                    
	
	        while((line =br.readLine())  != null ){
	        	
	        	l_sb.append(line + "\n");
	
	        }
	        
	        
	        
	        //int exitVal = a.waitFor();
	        //System.out.println(exitVal);
	        
		}catch(Exception ioe){
			
			l_sb.append(ioe.toString());
			//System.out.println(ioe);
		}
		
		
		return l_sb.toString();
	}
		
    
    
    public String updateEntry(){
    	
    	String[] myArray = new String[5];
		int my_uid;
		ResultSet rs;
		Statement stmt;
		
		//split x time and date
		StringTokenizer st = new StringTokenizer(x_date,",");
		myArray[2] = st.nextToken();
		myArray[1] = st.nextToken();
		myArray[0] = st.nextToken();
		
		
		st = new StringTokenizer(x_time,",");
		myArray[3] = st.nextToken();
		myArray[4] = st.nextToken();
		
		
		myXTimeDate = new GregorianCalendar(
			Integer.parseInt(myArray[2]),
			Integer.parseInt(myArray[1]),
		 	Integer.parseInt(myArray[0]), 
		 	Integer.parseInt(myArray[3]), 
		 	Integer.parseInt(myArray[4])
		 	);
			 	
			 	
			 	
		//split start time and date
		st = new StringTokenizer(start_date,",");
		myArray[2] = st.nextToken();
		myArray[1] = st.nextToken();
		myArray[0] = st.nextToken();
		
		
		st = new StringTokenizer(start_time,",");
		myArray[3] = st.nextToken();
		myArray[4] = st.nextToken();
			 	
		 	
		myStartTimeDate = new GregorianCalendar(
			Integer.parseInt(myArray[2]),
			Integer.parseInt(myArray[1]),
		 	Integer.parseInt(myArray[0]), 
		 	Integer.parseInt(myArray[3]), 
		 	Integer.parseInt(myArray[4])
		 	);
		 	
		
		        
	    try {
	    	
	        // Load the JDBC driver
	       
	        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
	        
	        con=DriverManager.getConnection(dburl, userName, password);
            stmt = con.createStatement();
            
//                                
//                rs = stmt.executeQuery("SELECT COUNT(*) AS MAXJOB FROM CRON_MASTER");
//                rs.next();
//                my_uid = rs.getInt("MAXJOB") ;
//				my_uid++;
			java.util.Date now = new java.util.Date(); 
			
			formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
			
			mypop = "UPDATE CRON_MASTER SET " +
            		" CLASS_NAME = '" + myclassname + "'" +
            		" ,CLASS_DESC = '" + cls_desc + "'" +
            		" ,CLASS_TYPE = " +  Integer.toString(cron_type) +
            		" ,MODIFIED_BY = 'MAXIMO'" +
            		" ,MODIFIED_DT = to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')" ;            		
            		
            		
            		
            		
            if(cron_type == 1){
				
				d = myStartTimeDate.getTime();
				
				mypop = mypop + ",INTERVAL_TIME = " + Integer.toString(interval_time) +
						" ,INTERVAL_TYPE = '" + mytime_dur + "'" +
						" ,START_TIME  = to_date('" + formatter.format(d) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " ;
						
									
			}
			else{
			
				d = myXTimeDate.getTime();
				
				mypop = mypop + " ,EXECUTION_TIME  = to_date('" + formatter.format(d) + ":00', 'yyyy/mm/dd hh24:mi:ss')  " ;
				
				
				
			}
			
            		 
            mypop = mypop + " WHERE TASK_UID = " + Integer.toString(getTask_uid()); 
			
		
			stmt.executeUpdate(mypop); 
//        		rs.close();
//                rs = null;
            mypop = "Changes are saved successfully";
            closeConnection();
			
	    }  catch (SQLException e) {
	        // Could not connect to the database
	        mypop = e.toString();
	    }



				
		return mypop;
    	
    }
    
    
   	public String selectData(){
   		
		String temp;
		ResultSet rs;
		Statement stmt;
		Time mytime;
		int mymonth ; 
		String[] myArray = new String[5];
   		
   		try {
		    	
	        // Load the JDBC driver
	       
	        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
	       
	        
			 
	        con=DriverManager.getConnection(dburl, userName, password);
	
            stmt = con.createStatement();
            
            rs = stmt.executeQuery("SELECT * FROM CRON_MASTER WHERE TASK_UID = " + Integer.toString(task_uid));
            rs.next();
            
            temp = rs.getString("CLASS_NAME");
            setClassname(temp);
            
			temp = rs.getString("CLASS_DESC");
            setMycls_desc(temp);
            
            temp = rs.getString("CLASS_TYPE");
            setMycron_type(Integer.parseInt(temp));
            
            
            if(cron_type == 1){
            	
			temp = rs.getString("INTERVAL_TYPE");
			setMytime_dur(temp);
				
				
			temp = rs.getString("INTERVAL_TIME");
            setInterval_time(Integer.parseInt(temp));
            
            
			d = rs.getDate("START_TIME");	
			formatter = new SimpleDateFormat("yyyy,M,d");
					
            setStart_date(formatter.format(d));
            //split start time and date
			StringTokenizer st = new StringTokenizer(start_date,",");
			myArray[2] = st.nextToken();
			myArray[1] = st.nextToken();
			myArray[0] = st.nextToken();
			mymonth = Integer.parseInt(myArray[1]);
			--mymonth;
			
			setStart_date(myArray[2]+"," + Integer.toString(mymonth) +","+myArray[0]);
			
			mytime = rs.getTime("START_TIME");
			formatter = new SimpleDateFormat("H,m");
            setStart_time(formatter.format(mytime));
            
            
//                formatter = new SimpleDateFormat("HH:mm:ss a");
//
//                s = formatter.format(mytime);
//
//                System.out.println("my tester ---------------- " + s);
//                
		 	
		 	
		
		
		
			st = new StringTokenizer(start_time,",");
			myArray[3] = st.nextToken();
			myArray[4] = st.nextToken();
		 	
		 	
			myStartTimeDate = new GregorianCalendar(
			Integer.parseInt(myArray[2]),
			mymonth,
		 	Integer.parseInt(myArray[0]), 
		 	Integer.parseInt(myArray[3]), 
		 	Integer.parseInt(myArray[4])
		 	);
		 	
		 	
		 	
            	}
            else{
            	
            d = rs.getDate("EXECUTION_TIME");	
			formatter = new SimpleDateFormat("yyyy,M,d");
				
            setX_date(formatter.format(d));
            
            
			mytime = rs.getTime("EXECUTION_TIME");
			formatter = new SimpleDateFormat("H,m");
            setX_time(formatter.format(mytime));
                
                
			//split x time and date
			StringTokenizer st = new StringTokenizer(x_date,",");
			myArray[2] = st.nextToken();
			myArray[1] = st.nextToken();
			myArray[0] = st.nextToken();
			mymonth = Integer.parseInt(myArray[1]);
			--mymonth;
			
			setX_date(myArray[2]+"," + Integer.toString(mymonth) +","+myArray[0]);
	
			
			st = new StringTokenizer(x_time,",");
			myArray[3] = st.nextToken();
			myArray[4] = st.nextToken();
		
			
			myXTimeDate = new GregorianCalendar(
				Integer.parseInt(myArray[2]),
				mymonth,
			 	Integer.parseInt(myArray[0]), 
			 	Integer.parseInt(myArray[3]), 
			 	Integer.parseInt(myArray[4])
			 	);
			 	
			 	
        	}
                
                
                
				
        		rs.close();
                rs = null;
                closeConnection();
				
		    }  catch (SQLException e) {
		        // Could not connect to the database
		        
		        return "error";
		        
		    }
		    

   		
		    return "";

   		}
   		
   		
   		
	public String saveEntry(){
		
		String[] myArray = new String[5];
		int my_uid;
		ResultSet rs;
		Statement stmt;
		
		//split x time and date
		StringTokenizer st = new StringTokenizer(x_date,",");
		myArray[2] = st.nextToken();
		myArray[1] = st.nextToken();
		myArray[0] = st.nextToken();
		
		
		st = new StringTokenizer(x_time,",");
		myArray[3] = st.nextToken();
		myArray[4] = st.nextToken();
		
		
		myXTimeDate = new GregorianCalendar(
			Integer.parseInt(myArray[2]),
			Integer.parseInt(myArray[1]),
		 	Integer.parseInt(myArray[0]), 
		 	Integer.parseInt(myArray[3]), 
		 	Integer.parseInt(myArray[4])
		 	);
		 	
			 	
			 	
		//split start time and date
		st = new StringTokenizer(start_date,",");
		myArray[2] = st.nextToken();
		myArray[1] = st.nextToken();
		myArray[0] = st.nextToken();
		
		
		st = new StringTokenizer(start_time,",");
		myArray[3] = st.nextToken();
		myArray[4] = st.nextToken();
			 	
		 	
		myStartTimeDate = new GregorianCalendar(
			Integer.parseInt(myArray[2]),
			Integer.parseInt(myArray[1]),
		 	Integer.parseInt(myArray[0]), 
		 	Integer.parseInt(myArray[3]), 
		 	Integer.parseInt(myArray[4])
		 	);
		 	
		
		        
	    try {
	    	
	        // Load the JDBC driver
	        
	        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
	        
			 
	        con=DriverManager.getConnection(dburl, userName, password);
	
            stmt = con.createStatement();
            
                            
            rs = stmt.executeQuery("SELECT max(task_uid) AS MAXJOB FROM CRON_MASTER");
            rs.next();
            my_uid = rs.getInt("MAXJOB") ;
			my_uid++;
			java.util.Date now = new java.util.Date(); 
			
			formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm");	
			
			mypop = "INSERT INTO CRON_MASTER " +
            		"(TASK_UID,CLASS_NAME,CLASS_DESC,CLASS_TYPE,MODIFIED_BY,MODIFIED_DT" ;
			
			if(cron_type == 1){
				
				d = myStartTimeDate.getTime();
				mypop = mypop + ",INTERVAL_TIME,INTERVAL_TYPE,START_TIME ) VALUES  " +
				"(" + Integer.toString(my_uid) + ",'" + myclassname + "','" +  cls_desc + "'," + 
            	Integer.toString(cron_type) + ",'MAXIMO',to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')" +
				"," + Integer.toString(interval_time) + ",'" + mytime_dur + "'," +
				"to_date('" + formatter.format(d) + ":00', 'yyyy/mm/dd hh24:mi:ss') )" ;
									
			}
			else{
			
				d = myXTimeDate.getTime();
				mypop = mypop + ",EXECUTION_TIME ) VALUES  " +
				"(" + Integer.toString(my_uid) + ",'" + myclassname + "','" +  cls_desc + "'," + 
            	Integer.toString(cron_type) + ",'MAXIMO',to_date('" + formatter.format(now) + ":00', 'yyyy/mm/dd hh24:mi:ss')" +
				",to_date('" + formatter.format(d) + ":00', 'yyyy/mm/dd hh24:mi:ss') )" ;
				
				
			}
			
			stmt.executeUpdate(mypop); 
    		rs.close();
            rs = null;
            mypop = "Changes are saved successfully";
            closeConnection();
			
	    }  catch (SQLException e) {
	        // Could not connect to the database
	        System.out.println(e);
	        mypop = e.toString();
	    }



				
		return mypop;

	
	
	
	}
   	
   	
   	public String deleteResult(){
   		
		Statement stmt;
		
			
			        
		    try {
		    	
		        // Load the JDBC driver
		       
		        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		        
				 
		        con=DriverManager.getConnection(dburl, userName, password);
		
                stmt = con.createStatement();
                
                
                stmt.executeUpdate("DELETE FROM CRON_MASTER WHERE TASK_UID = " + Integer.toString(task_uid));               
                
                
                mypop = "Cron Job is deleted successfully";
                closeConnection();
				
		    }  catch (SQLException e) {
		        // Could not connect to the database
		        mypop = e.toString();
		    }



				
		return mypop;
   		
   		
   		
   		
   		
   		
   	}
   	  	
       	
    
        public String getResult(){
        	
        String mypop = "";
        
        StringBuffer l_sb = new StringBuffer();
        
        ResultSet rs;
        Statement stmt;
        
        l_sb.append("<div id=\"tableContainer\" class=\"tableContainer\"><table align=\"center\" width=\"800\" class=\"MFParentTableBgColor\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" " +
        		" ><tr><td width=\"100%\">" +
				" 	<table width=\"100%\" border=\"0\" cellspacing=\"1\" cellpadding=\"5\">" +
				" 	<tr><td align=\"center\" width=\"*\" class=\"MFTableHeader\">Class Name</td>" +
				" 	    <td align=\"center\" class=\"MFTableHeader\">Description</td>" +
				" 	    <td align=\"center\" width=\"80\" class=\"MFTableHeader\">Modified By</td>" +
				" 	    <td align=\"center\" width=\"100\" class=\"MFTableHeader\">Modified Date</td>" +
				" 	    <td align=\"center\" width=\"30\" class=\"MFTableHeader\"><img style=\"cursor:hand;\"  src=\"../../images/nav_icon_detreport.gif\" border=\"0\" alt=\"View Cron Job\"  ></td>" +
				" 	    <td align=\"center\" width=\"30\" class=\"MFTableHeader\"><img style=\"cursor:hand;\"  src=\"../../images/icon_reqlineitems.gif\" border=\"0\" alt=\"Edit Cron Job\" ></td>" +
				" 	    <td align=\"center\" width=\"30\" class=\"MFTableHeader\"><img style=\"cursor:hand;\"  src=\"../../images/btn_garbage.gif\" border=\"0\" alt=\"Delete Cron Job\"  ></td>" +
				" 	    <td align=\"center\" width=\"30\" class=\"MFTableHeader\">Run</td>" +
				" 	</tr>" );
				
        
		    try {
		    	
		        // Load the JDBC driver
		       
		        DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		        
				 
		        con=DriverManager.getConnection(dburl, userName, password);
                
                stmt = con.createStatement();
				
				rs = stmt.executeQuery("SELECT * FROM CRON_MASTER ORDER BY CLASS_NAME");
				
				int myrownum = 0;
				String a,b,c,d,e;

				while (rs.next()) {
					
					
				    a = rs.getString("CLASS_NAME");
				    b = rs.getString("CLASS_DESC");
				    c = rs.getString("MODIFIED_BY");
					d = rs.getString("MODIFIED_DT");
					e = rs.getString("TASK_UID");
				    
				    
				    if(myrownum % 2 == 0){
				    l_sb.append("<tr>" +
				" 	<td class=\"MFTableContentRowEven\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + c + "</td>" +
				" 	<td class=\"MFTableContentRowEven\">" + d + "</td>" +
				" 	<td class=\"MFTableContentRowEven\"  align=\"center\"><img  style=\"cursor:hand;\" onclick=\"myview('" + e + "');\" src=\"../../images/nav_icon_detreport.gif\" border=\"0\" alt=\"View Cron Job\"  ></td>" +
				" 	<td class=\"MFTableContentRowEven\"  align=\"center\"><img style=\"cursor:hand;\" onclick=\"myedit('" + e + "');\" src=\"../../images/icon_reqlineitems.gif\" border=\"0\" alt=\"Edit Cron Job\" ></td>" +
				" 	<td class=\"MFTableContentRowEven\"  align=\"center\"><img style=\"cursor:hand;\" onclick=\"mydel('" + e + "');\" src=\"../../images/btn_garbage.gif\" border=\"0\" alt=\"Delete Cron Job\"  ></td>" +
				" 	<td class=\"MFTableContentRowEven\"  align=\"center\" style=\"cursor:hand;\" onclick=\"myrun('" + a + "');\">Run</td>" +
				" 	</tr>");
				    	}
				   	else{
				   		
				   		l_sb.append("<tr>" +
				" 	<td class=\"MFTableContentRowOdd\">" + a + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + b + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + c + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\">" + d + "</td>" +
				" 	<td class=\"MFTableContentRowOdd\"  align=\"center\"><img  style=\"cursor:hand;\" onclick=\"myview('" + e + "');\" src=\"../../images/nav_icon_detreport.gif\" border=\"0\" alt=\"View Cron Job\"  ></td>" +
				" 	<td class=\"MFTableContentRowOdd\"  align=\"center\"><img style=\"cursor:hand;\" onclick=\"myedit('" + e + "');\" src=\"../../images/icon_reqlineitems.gif\" border=\"0\" alt=\"Edit Cron Job\" ></td>" +
				" 	<td class=\"MFTableContentRowOdd\"  align=\"center\"><img style=\"cursor:hand;\" onclick=\"mydel('" + e + "');\" src=\"../../images/btn_garbage.gif\" border=\"0\" alt=\"Delete Cron Job\"  ></td>" +
				" 	<td class=\"MFTableContentRowOdd\"  align=\"center\" style=\"cursor:hand;\" onclick=\"myrun('" + a + "');\">Run</td>" +
				" 	</tr>");
				
				   	}
				    
				    myrownum++;
				    //mypop = s + "   " + n;
				    //System.out.println(s + "   " + n);
				    
				    
				    
				}
				
				
        
        			rs.close();
                    rs = null;
                    closeConnection();
				
		    }  catch (SQLException e) {
		        // Could not connect to the database
		        mypop = e.toString();
		    }


         l_sb.append("</table>" +
				" 	</td>" +
				" </tr>" +
				" </table></div>" );
				
				
                    return l_sb.toString();
        //return mypop;
       	}
       	   	
       	   	
       	   	
     private void closeConnection(){
          try{
               if(con!=null)
                    con.close();
               con=null;
          }catch(Exception e){
               e.printStackTrace();
          }
     }
     

   
   
}
