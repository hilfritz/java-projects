import oracle.jdbc.driver.*;
import java.sql.*;
import java.util.Properties;
import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class SendStaticData{
	
	public static void main(String [] args){
		
	Connection connection = null;

 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
// 		String DBpassword=new String();
 		String encPassword = new String();
		String decPassword = new String();
 		String maximoRoot = args[0];
 		
 		String umhProp = args[0]+"umh.properties";
		
		System.out.println(umhProp);
		String dirLog = new String();
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
//	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		System.out.println(serverName);
	 		encPassword=pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
			dirLog = pt.getProperty("PTY_DIR_LOG");
	 		configStream.close();
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
		
		try{
			SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
			java.util.Date now = new java.util.Date();
			String dailylogDate=simpledateformat.format(now);
			FileWriter file2 = new FileWriter(dirLog+"SendStaticData"+dailylogDate+".txt",true);
			PrintWriter fileOutput = new PrintWriter(file2);
			/*
			 *	Load the JDBC driver
			 */
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        /*
	         *	Create a connection to the database
	         */
	        String url = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connection = DriverManager.getConnection(url, DBusername, decPassword);
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = null;
	        String SQLstatement = new String();
	        
	        /*
	         *	Delete all the contents in table
	         *	UMH_SS_PROBLEMCODE_TEMP_T, UMH_SS_FAILURECLASS_TEMP_T, UMH_SS_SIGNALINV_TEMP_T,
	         *	UMH_SS_LABORCODE_TEMP_T, UMH_SS_CONTRACTOR_TEMP_T, UMH_SS_WO_STATUS_TEMP_T
	         */
	        
	        SQLstatement = "DELETE FROM UMH_SS_PROBLEMCODE_TEMP_T";
	        statement.executeUpdate(SQLstatement);
	        
	        SQLstatement = "DELETE FROM UMH_SS_FAILURECLASS_TEMP_T";
        	statement.executeUpdate(SQLstatement);
        	
        	SQLstatement = "DELETE FROM UMH_SS_SIGNALINV_TEMP_T";
        	statement.executeUpdate(SQLstatement);
        	
        	SQLstatement = "DELETE FROM UMH_SS_LABORCODE_TEMP_T";
	        statement.executeUpdate(SQLstatement);
	        
	        SQLstatement = "DELETE FROM UMH_SS_CONTRACTOR_TEMP_T";
        	statement.executeUpdate(SQLstatement);
        	
        	SQLstatement = "DELETE FROM UMH_SS_WO_STATUS_TEMP_T";
        	statement.executeUpdate(SQLstatement);
	        
	        /*
	         *	Populate UMH_SS_PROBLEMCODE_TEMP_T Table.
	         *
	         */
	        //System.out.println("BAKA");
	        
	        pstmt = connection.prepareStatement("SELECT FC_TO_ITPT,FAILURELIST,FAILURECODE,PARENT,SITEID FROM MAXIMO.FAILURELIST "+
	        										"WHERE TYPE = 'PROBLEM'");
	        
	        ResultSet rset = pstmt.executeQuery();
	        System.out.println("Populate UMH_SS_PROBLEMCODE_TEMP_T");
	        int count1=0;
	        while(rset.next()){
	        	//System.out.println("BAKA");
	        	String FCToItpt = rset.getString(1);
	        	String FailureList = rset.getString(2);
	        	String FailureCode = rset.getString(3);
	        	String Parent = rset.getString(4);
	        	String sourceID=rset.getString(5);
	        	
	        	pstmt = connection.prepareStatement("SELECT DESCRIPTION FROM MAXIMO.FAILURECODE "+
	        											"WHERE FAILURECODE ='"+FailureCode+"' "+
	        											"AND SITEID='"+sourceID+"'");
	        	ResultSet rset1 = pstmt.executeQuery();
	        	//rset1.next();
	        	//System.out.println(FailureCode);
	        	//System.out.println(Parent);
	        	String Description = new String();
	        	if(rset1.next()){
		        	Description = rset1.getString(1);	
	        	}
	        	
	        	
	        	rset1.close();
	        	pstmt.close();
	        	//System.out.println("KORE");
	        	pstmt = connection.prepareStatement("SELECT FAILURECODE,TO_ITPT FROM MAXIMO.FAILURELIST "+
	        											"WHERE FAILURELIST ='"+Parent+"' and parent is null "+
	        											"AND SITEID='"+sourceID+"'");
	        	rset1 = pstmt.executeQuery();
	        	String FailureClass = new String();
	        	String toItpt = new String();
//	        	rset1.next();
	        	if(rset1.next()){
//	        		System.out.println("fff");
	        		 FailureClass = rset1.getString(1);
		        	 toItpt =rset1.getString(2);
		        	 
		        	 String DescriptionString = new String();
		        	if(Description!=null && !Description.equalsIgnoreCase("null")){
		       			char [] DescriptionChar = Description.toCharArray();
			        	for(int i=0;i<Description.length();i++){
			        		if(new Character(DescriptionChar[i]).toString().equals("'")){
			        			DescriptionString = DescriptionString.concat("'");
			        		}
			        		DescriptionString=DescriptionString.concat(new Character(DescriptionChar[i]).toString());
			        	}
			        	
		        	}
		        	else{
		        		DescriptionString="";
		        	}
		        	
		        	if(toItpt.equalsIgnoreCase("Y") ){
			        	SQLstatement = "INSERT INTO UMH_SS_PROBLEMCODE_TEMP_T VALUES('"+FailureClass+"','"+
			        						FCToItpt+"','"+DescriptionString+"')";
			        	statement.executeUpdate(SQLstatement);	
		        	}
	        	
	        	}
	        	else{
//	        		System.out.println("nothing");
	        		System.out.println("SELECT FAILURECODE,TO_ITPT FROM MAXIMO.FAILURELIST "+
	        											"WHERE FAILURELIST ='"+Parent+"' and parent is null "+
	        											"AND SITEID='"+sourceID+"'");
//	        		
	        	}   	
	        	
	        	System.out.println(FailureClass+" "+FailureCode+" "+FCToItpt+" "+Description);
	        	//fileOutput.println(FailureClass+" "+FailureCode+" "+Description);
	        	
	        	
		        	
	        	pstmt.close();
	        	rset1.close();
	        	
	        	count1++;
	        }

	        /*
	         *	Populate UMH_SS_FAILURECLASS_TEMP_T Table.
	         *
	         */	        
	        pstmt = connection.prepareStatement("SELECT FAILURECODE, SITEID FROM MAXIMO.FAILURELIST "+
	        										"WHERE PARENT IS NULL AND TO_ITPT ='Y'");
	        rset = pstmt.executeQuery();
	        System.out.println("Populate UMH_SS_FAILURECLASS_TEMP_T");
	        int count=0;
	        while(rset.next()){
			//System.out.println("SO DESU NE");	        	
	        	String FailureClass = rset.getString(1);
	        	String sourceID = rset.getString(2);
	        	
	        	pstmt = connection.prepareStatement("SELECT DESCRIPTION FROM MAXIMO.FAILURECODE "+
	        											"WHERE FAILURECODE ='"+FailureClass+"'");
	        	ResultSet rset1 = pstmt.executeQuery();
	        	rset1.next();
	        	String Description = rset1.getString(1);
	        	
	        	System.out.println(FailureClass+" "+Description);
	        	
	        	String DescriptionString = new String();
	        	if(Description!=null && !Description.equalsIgnoreCase("null")){
		        	char [] DescriptionChar = Description.toCharArray();
		        	for(int i=0;i<Description.length();i++){
		        		if(new Character(DescriptionChar[i]).toString().equals("'")){
		        			DescriptionString = DescriptionString.concat("'");
		        		}
		        		DescriptionString=DescriptionString.concat(new Character(DescriptionChar[i]).toString());
		        	}	
	        	}
	        	else{
	        		DescriptionString="";
	        	}
	        	
	        	SQLstatement = "INSERT INTO UMH_SS_FAILURECLASS_TEMP_T VALUES('"+FailureClass+"','"+
	        						DescriptionString+"','"+sourceID+"')";
	        	
	        	statement.executeUpdate(SQLstatement);
	        	
	        	pstmt.close();
	        	rset1.close();
	        	count++;
	        }
	        
	        /*
	         *	Populate UMH_SS_SIGNALINV_TEMP_T Table
	         *	
	         */
	        
	        pstmt = connection.prepareStatement("SELECT LOCATION, DESCRIPTION, "+
	        									"JUNC_TYP FROM MAXIMO.LOCATIONS WHERE SITEID='TLS' "+
	        									"AND LOC_TYP='JUNCTION'");
	        rset = pstmt.executeQuery();
	        System.out.println("Populate UMH_SS_SIGNALINV_TEMP_T");
	        while(rset.next()){
	        	
	        	String Location = rset.getString(1);
	        	String Description = rset.getString(2);
	        	String JuncTyp = rset.getString(3);
	        	
	        	String DescriptionString = new String();
	        	if(Description!=null && !Description.equalsIgnoreCase("null")){
		        	char [] DescriptionArray = Description.toCharArray();
		        	for(int i=0;i<Description.length();i++){
		        		if(new Character(DescriptionArray[i]).toString().equals("'")){
		        			DescriptionString = DescriptionString.concat("'");
		        		}
		        		DescriptionString=DescriptionString.concat(new Character(DescriptionArray[i]).toString());
		        	}	
	        	}
	        	else{
	        		DescriptionString="";
	        	}
	        	
	        	
	        	
	        	
	        	
	        	//System.out.println(DescriptionString);
	        	pstmt = connection.prepareStatement("SELECT PARENT FROM MAXIMO.LOCATIONS "+
	        										"WHERE LOCATION ='"+Location+"'");
	        	ResultSet rset1 = pstmt.executeQuery();
	        	rset1.next();
	        	String Region = rset1.getString(1);	        	
	        	pstmt.close();
//	        	pstmt = connection.prepareStatement("SELECT DESCRIPTION FROM MAXIMO.DYNA_LIST "+
//	        										"WHERE NAME ='"+JuncTyp+"'");
//	        	rset1 = pstmt.executeQuery();
//	        	rset1.next();
//	        	String Junc_Type = rset1.getString(1);
				String Junc_Type = JuncTyp;
	        	
	        	if(Junc_Type==null || Junc_Type.equalsIgnoreCase("null")){
	        		Junc_Type="";
	        	}
	        	
	        	if(Region==null || Region.equalsIgnoreCase("null")){
	        		Region="";
	        	}
	        	
	        	SQLstatement = "INSERT INTO UMH_SS_SIGNALINV_TEMP_T VALUES('"+Location+"','"+
	        						DescriptionString+"','"+Junc_Type+"','"+Region+"')";
	        	//System.out.println(SQLstatement);
	        	
	        	statement.executeUpdate(SQLstatement);
	        	
	        	rset1.close();
	        	pstmt.close();

	        }	        
	        
	        /*
	         *	Populate UMH_SS_LABORCODE_TEMP_T Table
	         *	
	         */
	       	System.out.println("Populate UMH_SS_LABORCODE_TEMP_T"); 
	       	pstmt = connection.prepareStatement("SELECT LABORCODE, NAME "+
	        									"FROM MAXIMO.LABOR WHERE ORGID ='LTA'");
	        rset = pstmt.executeQuery();
	        
	        while(rset.next()){
	        	
	        	String LaborCode = rset.getString(1);
	        	String LaborName = rset.getString(2);
				
				String LaborNameString = new String();
				if(LaborName!=null && !LaborName.equalsIgnoreCase("null")){
					char [] LaborNameChar = LaborName.toCharArray();
		        	for(int i=0;i<LaborName.length();i++){
		        		if(new Character(LaborNameChar[i]).toString().equals("'")){
		        			LaborNameString = LaborNameString.concat("'");
		        		}
		        		LaborNameString=LaborNameString.concat(new Character(LaborNameChar[i]).toString());
		        	}	
				}
				else{
					LaborNameString="";
				}
	        	
	        	
	        	SQLstatement = "INSERT INTO UMH_SS_LABORCODE_TEMP_T VALUES('"+LaborCode+"','"+
	        						LaborNameString+"')";
	        	//System.out.println(SQLstatement);
	        	statement.executeUpdate(SQLstatement);

	        }	        
	        
	        /*
	         *	Populate UMH_SS_CONTRACTOR_TEMP_T Table
	         *	
	         */
	       System.out.println("Populate UMH_SS_CONTRACTOR_TEMP_T");  
	        pstmt = connection.prepareStatement("SELECT COMPANY, NAME, "+
	        									"PHONE, FAX FROM MAXIMO.COMPANIES "+
	        									"WHERE ORGID ='LTA'" );
	        rset = pstmt.executeQuery();
	        
	        while(rset.next()){
	        	
	        	String Contractor_ID = rset.getString(1);
	        	String Company_Name = rset.getString(2);
	        	String Tel_Number = rset.getString(3);
	        	String Fax_Number = rset.getString(4);
	        	
	        	String Company_NameString = new String();
	        	if(Company_Name!=null && !Company_Name.equalsIgnoreCase("null")){
		        	char [] Company_NameChar = Company_Name.toCharArray();
		        	for(int i=0;i<Company_Name.length();i++){
		        		
		        		if(new Character(Company_NameChar[i]).toString().equals("'")){
		        			Company_NameString = Company_NameString.concat("'");
		        		}
		        		Company_NameString=Company_NameString.concat(new Character(Company_NameChar[i]).toString());
		        	}	
	        	}
	        	else{
	        		Company_NameString="";
	        	}
	        	
	        	if(Tel_Number==null || Tel_Number.equalsIgnoreCase("null")){
	        		Tel_Number="";
	        	}
	        	
	        	if(Fax_Number==null || Fax_Number.equalsIgnoreCase("null")){
	        		Fax_Number="";
	        	}
	        	
	        	
	        	SQLstatement = "INSERT INTO UMH_SS_CONTRACTOR_TEMP_T VALUES('"+Contractor_ID+"','"+
	        						Company_NameString+"','"+Tel_Number+"','"+Fax_Number+"')";
	        	//System.out.println(SQLstatement);
	        	statement.executeUpdate(SQLstatement);

	        }	        

	        /*
	         *	Populate UMH_SS_WO_STATUS_TEMP_T Table
	         *	
	         */
	        System.out.println("Populate UMH_SS_WO_STATUS_TEMP_T"); 
	        pstmt = connection.prepareStatement("SELECT VALUE, VALDESC "+
	        									"FROM MAXIMO.VALUELIST "+
	        									"WHERE LISTNAME = 'WOSTATUS'");
	        rset = pstmt.executeQuery();
	        
	        while(rset.next()){
	        	
	        	String Status = rset.getString(1);
	        	String Description = rset.getString(2);
				
				String DescriptionString = new String();
				if(Description!=null && !Description.equalsIgnoreCase("null")){
					char [] DescriptionChar = Description.toCharArray();
		        	for(int i=0;i<Description.length();i++){
		        		if(new Character(DescriptionChar[i]).toString().equals("'")){
		        			DescriptionString = DescriptionString.concat("'");
		        		}
		        		DescriptionString=DescriptionString.concat(new Character(DescriptionChar[i]).toString());
		        	}	
				}
				else{
					DescriptionString="";
				}
	        	
	        	SQLstatement = "INSERT INTO UMH_SS_WO_STATUS_TEMP_T VALUES('"+Status+"','"+
	        						DescriptionString+"')";
	        	
	        	statement.executeUpdate(SQLstatement);
	        	
	        	//System.out.println(Status);
	        	//System.out.println(Description);

	        }
	        
	        pstmt.close();	        	        
	        rset.close();
	        statement.close();
	        connection.close();
	        fileOutput.close();
	        
	        /*
	         *	Start to send to Staging Server
	         */
	        SendData2Staging(umhProp);

		}catch (Exception e) {
	    	System.out.println(e);
	        try{
	        	SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMdd");
				java.util.Date now = new java.util.Date();
				String dailylogDate=simpledateformat.format(now);
				FileWriter file2 = new FileWriter(".//StaticDataExceptionErrorLog"+dailylogDate+".txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}catch(IOException ioe){
				System.out.println(ioe);
				
			}// end catch(IOException ioe)
	    }// end catch (Exception e)
		
	}// end public static void main(String [] args)
	
	public static void SendData2Staging(String umhProp) throws Exception{
	
		Connection connection = null;
		Connection connectionUMH = null;

 		String SS_serverName = new String();
 		String SS_portNumber = new String();
 		String SS_sid = new String();
 		String SS_DBusername = new String();
// 		String SS_DBpassword=new String();
 		String encSSPassword = new String();
		String decSSPassword = new String();
		
 		String serverName = new String();
 		String portNumber = new String();
 		String sid = new String();
 		String DBusername = new String();
// 		String DBpassword=new String();
 		String encPassword = new String();
		String decPassword = new String();

			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			SS_serverName = pt.getProperty("PTY_SS_DBSERVERNAME");
	 		SS_portNumber = pt.getProperty("PTY_SS_DBPORTNUMBER");
	 		SS_sid = pt.getProperty("PTY_SS_DBSID");
	 		SS_DBusername = pt.getProperty("PTY_SS_DBUSERNAME");
//	 		SS_DBpassword=pt.getProperty("PTY_SS_DBPASSWORD");
	 		System.out.println(SS_serverName);
	 		System.out.println(SS_sid);
	 		encSSPassword=pt.getProperty("PTY_ENCSSDBLOGIN");
	 		byte[] decSS = new sun.misc.BASE64Decoder().decodeBuffer(encSSPassword);
			decSSPassword = new String(decSS, "UTF8");
			
	 		serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
//	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		System.out.println(serverName);
	 		System.out.println(sid);
	 		encPassword=pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
	 		

		

			
			/*
			 *	Load the JDBC driver
			 */
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        /*
	         *	Create a connection to the STAGING SERVER database
	         */
	        String url = "jdbc:oracle:thin:@" + SS_serverName.trim() + ":" + SS_portNumber.trim() + ":" + SS_sid.trim();
	        connection = DriverManager.getConnection(url, SS_DBusername.trim(), decSSPassword.trim());
	        Statement statement = connection.createStatement();
	        PreparedStatement pstmt = null;
	        String SQLstatement = new String();
	        
	        // Create a connection to the UMH DATABASE SERVER database
	        String urlUMH = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connectionUMH = DriverManager.getConnection(urlUMH, DBusername, decPassword);
	        Statement statementUMH = connectionUMH.createStatement();
	        PreparedStatement pstmtUMH = null;
	        String SQLstatementUMH = new String();
	        
			/*
	         *	Delete all the contents in table
	         *	UMH_PROBLEMCODE, UMH_FAILURECLASS, UMH_SIGNALINV,
	         *	UMH_LABORCODE, UMH_CONTRACTOR, UMH_WO_STATUS
	         */
	        
	        SQLstatement = "DELETE FROM UMH_PROBLEMCODE";
	        statement.executeUpdate(SQLstatement);
	        
	        SQLstatement = "DELETE FROM UMH_FAILURECLASS";
        	statement.executeUpdate(SQLstatement);
        	
        	SQLstatement = "DELETE FROM UMH_SIGNALINV";
        	statement.executeUpdate(SQLstatement);
        	
        	SQLstatement = "DELETE FROM UMH_LABORCODE";
	        statement.executeUpdate(SQLstatement);
	        
	        SQLstatement = "DELETE FROM UMH_CONTRACTOR";
        	statement.executeUpdate(SQLstatement);
        	
        	SQLstatement = "DELETE FROM UMH_WO_STATUS";
        	statement.executeUpdate(SQLstatement);
        	
        	/*
	         *	Populate UMH_PROBLEMCODE Table.
	         *
	         */
	        pstmtUMH = connectionUMH.prepareStatement("SELECT * FROM UMH_SS_PROBLEMCODE_TEMP_T");
	        
	        ResultSet rset = pstmtUMH.executeQuery();
			System.out.println("Populate UMH_PROBLEMCODE");
	        while(rset.next()){
	        	
	        	String FailureClass = rset.getString(1);
	        	String ProblemCode = rset.getString(2);
	        	String Description = rset.getString(3);
	        	
	        	System.out.println(FailureClass+" "+ProblemCode+" "+Description);
	        	
	        	String DescriptionString = new String();
	        	if(Description!=null && !Description.equalsIgnoreCase("null")){
		        	char [] DescriptionChar = Description.toCharArray();
		        	for(int i=0;i<Description.length();i++){
		        		if(new Character(DescriptionChar[i]).toString().equals("'")){
		        			DescriptionString = DescriptionString.concat("'");
		        		}
		        		DescriptionString=DescriptionString.concat(new Character(DescriptionChar[i]).toString());
		        	}	
	        	}
	        	else{
	        		DescriptionString="";
	        	}
	        	
	        	
	        	SQLstatement = "INSERT INTO UMH_PROBLEMCODE VALUES('"+FailureClass+"','"+
	        						ProblemCode+"','"+DescriptionString+"')";
	        	
	        	statement.executeUpdate(SQLstatement);
	        	
	        	
	        }

	        rset.close();
	        pstmtUMH.close();
	        /*
	         *	Populate UMH_FAILURECLASS Table.
	         *
	         */	        
	        pstmtUMH = connectionUMH.prepareStatement("SELECT * FROM UMH_SS_FAILURECLASS_TEMP_T");
	        rset = pstmtUMH.executeQuery();
	        System.out.println("Populate UMH_FAILURECLASS");
	        while(rset.next()){

	        	String FailureClass = rset.getString(1);
	        	String Description = rset.getString(2);
	        	String sourceID=rset.getString(3);
	        	System.out.println(FailureClass+" "+Description+" "+sourceID);
	        	
	        	String DescriptionString = new String();
	        	if(Description!=null && !Description.equalsIgnoreCase("null")){
		        	char [] DescriptionChar = Description.toCharArray();
		        	for(int i=0;i<Description.length();i++){
		        		if(new Character(DescriptionChar[i]).toString().equals("'")){
		        			DescriptionString = DescriptionString.concat("'");
		        		}
		        		DescriptionString=DescriptionString.concat(new Character(DescriptionChar[i]).toString());
		        	}	
	        	}
	        	else{
	        		DescriptionString="";
	        	}
	        	
	        	SQLstatement = "INSERT INTO UMH_FAILURECLASS VALUES('"+sourceID+"','"+
	        						FailureClass+"','"+DescriptionString+"')";
	        	
	        	statement.executeUpdate(SQLstatement);
	        	
	        }
	        
	        rset.close();
	        pstmtUMH.close();
	        
	        /*
	         *	Populate UMH_SIGNALINV Table
	         *	
	         */
	        System.out.println("Populate UMH_SIGNALINV");
	        pstmtUMH = connectionUMH.prepareStatement("SELECT * FROM UMH_SS_SIGNALINV_TEMP_T ");
	        rset = pstmtUMH.executeQuery();
	        
	        while(rset.next()){
	        	
	        	String Location = rset.getString(1);
	        	String Description = rset.getString(2);
	        	String DescriptionString = new String();
	        	
	        	if(Description!=null && !Description.equalsIgnoreCase("null")){
	        		char [] DescriptionArray = Description.toCharArray();
		        	for(int i=0;i<Description.length();i++){
		        		if(new Character(DescriptionArray[i]).toString().equals("'")){
		        			DescriptionString = DescriptionString.concat("'");
		        		}
		        		DescriptionString=DescriptionString.concat(new Character(DescriptionArray[i]).toString());
		        	}	
	        	}
	        	else{
	        		DescriptionString=Description;
	        	}
	        	
	        	
	        	String Junc_Type = rset.getString(3);
	        	String Region = rset.getString(4);
	        	
	        	if(Junc_Type==null || Junc_Type.equalsIgnoreCase("null")){
	        		Junc_Type="";
	        	}
	        	
	        	if(Region==null || Region.equalsIgnoreCase("null")){
	        		Region="";
	        	}
	        	
	        	SQLstatement = "INSERT INTO UMH_SIGNALINV VALUES('"+Location+"','"+
	        						DescriptionString+"','"+Junc_Type+"','"+Region+"')";
	        	
	        	statement.executeUpdate(SQLstatement);
	        	
	        	System.out.println(Location+" "+DescriptionString+" "+Junc_Type+" "+Region);

	        }
	        rset.close();
	        pstmtUMH.close();
	        
	        /*
	         *	Populate UMH_LABORCODE Table
	         *	
	         */
	        
	        pstmtUMH = connectionUMH.prepareStatement("SELECT * FROM UMH_SS_LABORCODE_TEMP_T");
	        rset = pstmtUMH.executeQuery();
	        System.out.println("Populate UMH_LABORCODE");
	        while(rset.next()){
	        	
	        	String LaborCode = rset.getString(1);
	        	String LaborName = rset.getString(2);
				
				String LaborNameString=new String();
				if(LaborName!=null && !LaborName.equalsIgnoreCase("null")){
					char [] LaborNameChar = LaborName.toCharArray();
		        	for(int i=0;i<LaborName.length();i++){
		        		if(new Character(LaborNameChar[i]).toString().equals("'")){
		        			LaborNameString = LaborNameString.concat("'");
		        		}
		        		LaborNameString=LaborNameString.concat(new Character(LaborNameChar[i]).toString());
		        	}	
	        	}
	        	else{
	        		LaborNameString="";
	        	}
	        	
	        	SQLstatement = "INSERT INTO UMH_LABORCODE VALUES('"+LaborCode+"','"+
	        						LaborNameString+"')";
	        	
	        	statement.executeUpdate(SQLstatement);

	        }	        
	        rset.close();
	        pstmtUMH.close();

	        /*
	         *	Populate UMH_CONTRACTOR Table
	         *	
	         */
	        System.out.println("Populate UMH_CONTRACTOR");
	        pstmtUMH = connectionUMH.prepareStatement("SELECT * FROM UMH_SS_CONTRACTOR_TEMP_T");
	        rset = pstmtUMH.executeQuery();
	        
	        while(rset.next()){
	        	
	        	String Contractor_ID = rset.getString(1);
	        	String Company_Name = rset.getString(2);
	        	String Tel_Number = rset.getString(3);
	        	String Fax_Number = rset.getString(4);
	        	
	        	String Company_NameString= new String();
	        	if(Company_Name!=null && !Company_Name.equalsIgnoreCase("null")){
					char [] Company_NameChar = Company_Name.toCharArray();
		        	for(int i=0;i<Company_Name.length();i++){
		        		if(new Character(Company_NameChar[i]).toString().equals("'")){
		        			Company_NameString = Company_NameString.concat("'");
		        		}
		        		Company_NameString=Company_NameString.concat(new Character(Company_NameChar[i]).toString());
		        	}	
	        	}
	        	else{
	        		Company_NameString="";
	        	}
	        	
	        	if(Tel_Number==null || Tel_Number.equalsIgnoreCase("null")){
	        		Tel_Number="";
	        	}
	        	
	        	if(Fax_Number==null || Fax_Number.equalsIgnoreCase("null")){
	        		Fax_Number="";
	        	}
	        	
	        	/*
	        	 *	Get Company Contact and Fax Number
	        	 */
//	        	pstmtUMH = connectionUMH.prepareStatement("SELECT * FROM UMH_SS_CONTRACTOR_TEMP_T");
//		        rset = pstmtUMH.executeQuery();
	        	
	        	
	        	SQLstatement = "INSERT INTO UMH_CONTRACTOR VALUES('"+Contractor_ID+"','"+
	        						Company_NameString+"','"+Tel_Number+"','"+Fax_Number+"')";
	        	System.out.println(SQLstatement);
	        	statement.executeUpdate(SQLstatement);

	        }
	        
	        rset.close();
	        pstmtUMH.close();
	        
	        /*
	         *	Populate UMH_WO_STATUS Table
	         *	
	         */
	        System.out.println("Populate UMH_WO_STATUS");
	        pstmtUMH = connectionUMH.prepareStatement("SELECT * FROM UMH_SS_WO_STATUS_TEMP_T");
	        rset = pstmtUMH.executeQuery();
	        
	        while(rset.next()){
	        	
	        	String Status = rset.getString(1);
	        	String Description = rset.getString(2);
				
				String DescriptionString=new String();
				if(Description!=null && !Description.equalsIgnoreCase("null")){
					char [] DescriptionChar = Description.toCharArray();
		        	for(int i=0;i<Description.length();i++){
		        		if(new Character(DescriptionChar[i]).toString().equals("'")){
		        			DescriptionString = DescriptionString.concat("'");
		        		}
		        		DescriptionString=DescriptionString.concat(new Character(DescriptionChar[i]).toString());
		        	}	
	        	}
	        	else{
	        		DescriptionString="";
	        	}
	        	
	        	SQLstatement = "INSERT INTO UMH_WO_STATUS VALUES('"+Status+"','"+
	        						DescriptionString+"')";
	        	
	        	statement.executeUpdate(SQLstatement);
	        	
	        	//System.out.println(Status);
	        	//System.out.println(Description);

	        }

	        rset.close();
	        pstmtUMH.close();

	        statement.close();
	        connection.close();
	        
	        connectionUMH.close();        	        	        	        
	        
	}// end public static void SendData2Staging()
}// end public class SendStaticData