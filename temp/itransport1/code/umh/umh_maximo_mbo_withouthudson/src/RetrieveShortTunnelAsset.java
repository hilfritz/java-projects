import oracle.jdbc.driver.*;
import java.sql.*;
import java.util.Properties;
import java.util.Date;
import java.util.StringTokenizer;
import java.io.*;
import java.text.*;

public class RetrieveShortTunnelAsset{
	
	private static Connection connectionSS = null;
	private static Connection connectionUMH = null;

	private static String SS_serverName = new String();
	private static String SS_portNumber = new String();
	private static String SS_sid = new String();
	private static String SS_DBusername = new String();
// 		String SS_DBpassword=new String();
	private static String encSSPassword = new String();
	private static String decSSPassword = new String();
	
	private static String serverName = new String();
	private static String portNumber = new String();
	private static String sid = new String();
	private static String DBusername = new String();
// 		String DBpassword=new String();
	private static String encPassword = new String();
	private static String decPassword = new String();
	private static String dirLog = new String();
	
	private static String concatFCT="0";
		
	public static void main(String [] args){
		
 		String maximoRoot = args[0];
 		
 		String umhProp = args[0]+"umh.properties";
		
		System.out.println(umhProp);
		
		GetPropertyFile(umhProp);
		
		try{
			
			// Load the JDBC driver
	        String driverName = "oracle.jdbc.driver.OracleDriver";
	        Class.forName(driverName);
	    
	        // Create a connection to the STAGING SERVER database
	        String urlSS = "jdbc:oracle:thin:@" + SS_serverName.trim() + ":" + SS_portNumber.trim() + ":" + SS_sid.trim();
	        System.out.println(urlSS);
	        connectionSS = DriverManager.getConnection(urlSS, SS_DBusername.trim(), decSSPassword.trim());
	        Statement statementSS = connectionSS.createStatement();
	        PreparedStatement pstmtSS = null;
	        ResultSet rsetSS = null;
	        String SQLstatementSS = new String();
	        
	        // Create a connection to the UMH DATABASE SERVER database
	        String urlUMH = "jdbc:oracle:thin:@" + serverName + ":" + portNumber + ":" + sid;
	        connectionUMH = DriverManager.getConnection(urlUMH, DBusername, decPassword);
	        Statement statementUMH = connectionUMH.createStatement();
	        PreparedStatement pstmtUMH = null;
	        ResultSet rsetUMH =null;
	        String SQLstatementUMH = new String();
	        	
        	System.out.println("Short Tunnel Equipment List :UPDATING UMH");
	        /*
	         *	Delete all the contents in table
	         *	SHORTTUN_EQPT_TEMP_T
	         */
	        
	        SQLstatementUMH = "DELETE FROM SHORTTUN_EQPT_TEMP_T";
	        statementUMH.executeUpdate(SQLstatementUMH);
	        
	        System.out.println("UPDATING UMH SHORTTUN_EQPT_TEMP_T");
        				
        	/*
        	 *	Update ITPT_LL_LINENUM_TEMP_T
        	 */
        	 pstmtSS = connectionSS.prepareStatement("SELECT * FROM FCT.FCT_EQUIPMENT");
        	 rsetSS = pstmtSS.executeQuery();
        	 
        	 System.out.println("Update SHORTTUN_EQPT_TEMP_T");
        	 
        	 while(rsetSS.next()){
        	 	
        	 	String EQPT_CODE = rsetSS.getString("EQPT_CODE");
        	 	if( EQPT_CODE !=null ){
        	 		EQPT_CODE=EQPT_CODE.trim().toUpperCase();
        	 		if(concatFCT.equalsIgnoreCase("1")){
        	 			EQPT_CODE=AddFCT(EQPT_CODE);
        	 		}
        	 	}
        	 	
        	 	String EQPT_TYP = rsetSS.getString("EQPT_TYP");
        	 	if(EQPT_TYP !=null ){
        	 		EQPT_TYP=EQPT_TYP.trim().toUpperCase();
        	 	}
        	 	
        	 	String EQUIPMENT_DESCRIPTION = rsetSS.getString("EQUIPMENT_DESCRIPTION");
        	 	if( EQUIPMENT_DESCRIPTION !=null ){
        	 		EQUIPMENT_DESCRIPTION=EQUIPMENT_DESCRIPTION.trim();
        	 	}
        	 	
        	 	String LOCATION_CODE = rsetSS.getString("LOCATION_CODE");
        	 	if(LOCATION_CODE !=null ){
        	 		LOCATION_CODE=LOCATION_CODE.trim().toUpperCase();
        	 	}
        	 	
        	 	String LOCATION_DESCRIPTION = rsetSS.getString("LOCATION_DESCRIPTION");
        	 	if( LOCATION_DESCRIPTION!=null ){
        	 		LOCATION_DESCRIPTION=LOCATION_DESCRIPTION.trim();
        	 	}
        	 	
        	 	String DISABLE = rsetSS.getString("DISABLE");
        	 	if( DISABLE!=null ){
        	 		DISABLE=DISABLE.trim().toUpperCase();	
        	 	}
        	 	else{
        	 		DISABLE="N";
        	 	}
        	 	
        	 	String SITE = rsetSS.getString("SITE");
        	 	if( SITE!=null ){
        	 		SITE=SITE.trim().toUpperCase();	
        	 	}
        	 	
        	 	String FAILURE_CLASS = rsetSS.getString("FAILURE_CLASS");
        	 	if( FAILURE_CLASS!=null ){
        	 		FAILURE_CLASS=FAILURE_CLASS.trim().toUpperCase();	
        	 	}
        	 	
        	 	String EQUIPMENT_DESCRIPTIONString = new String();
        	 	String LOCATION_DESCRIPTIONString = new String();
        	 	
        	 	EQUIPMENT_DESCRIPTIONString = AddApostrophe(EQUIPMENT_DESCRIPTION);
        	 	LOCATION_DESCRIPTIONString = AddApostrophe(LOCATION_DESCRIPTION);
       	 	
        	 	pstmtUMH = connectionUMH.prepareStatement("SELECT EQNUM "+
        	 			"FROM MAXIMO.EQUIPMENT "+
        	 			"WHERE SITEID='"+SITE+"' AND EQNUM='"+EQPT_CODE+"'");
        	 	rsetUMH = pstmtUMH.executeQuery();
        	 	
        	 	if(rsetUMH.next()){
	        	 	SQLstatementUMH="INSERT INTO SHORTTUN_EQPT_TEMP_T "+
		        	 		"(EQPT_CODE,EQPT_TYP,EQUIPMENT_DESCRIPTION,"+
		        	 		"LOCATION_CODE,LOCATION_DESCRIPTION, "+
		        	 		"DISABLE,SITE,ADD_MAX,EXIST_MAX,FAILURE_CLASS) "+
	        	 		"VALUES('"+EQPT_CODE+"','"+EQPT_TYP+"','"+EQUIPMENT_DESCRIPTIONString+
	        	 		"','"+LOCATION_CODE+"','"+LOCATION_DESCRIPTIONString+
	        	 		"','"+DISABLE+"','"+SITE+"','false','','"+FAILURE_CLASS+"')";
	        	 	//System.out.println(SQLstatementUMH);
	        	 	statementUMH.executeUpdate(SQLstatementUMH);	
        	 	}
        	 	else{
        	 		SQLstatementUMH="INSERT INTO SHORTTUN_EQPT_TEMP_T "+
		        	 		"(EQPT_CODE,EQPT_TYP,EQUIPMENT_DESCRIPTION,"+
		        	 		"LOCATION_CODE,LOCATION_DESCRIPTION, "+
		        	 		"DISABLE,SITE,ADD_MAX,EXIST_MAX,FAILURE_CLASS) "+
	        	 		"VALUES('"+EQPT_CODE+"','"+EQPT_TYP+"','"+EQUIPMENT_DESCRIPTIONString+
	        	 		"','"+LOCATION_CODE+"','"+LOCATION_DESCRIPTIONString+
	        	 		"','"+DISABLE+"','"+SITE+"','true','','"+FAILURE_CLASS+"')";
	        	 	//System.out.println(SQLstatementUMH);
	        	 	statementUMH.executeUpdate(SQLstatementUMH);
        	 	}
        	 	pstmtUMH.close();
        	 	rsetUMH.close();
        	 	
        	 }
        	 rsetSS.close();
        	 pstmtSS.close();

        	 
        	 /*
        	  *	Get Discrepancy List
	          */
        	 GetAssetNotExistInShortTun();
	        
	        statementSS.close();
	        statementUMH.close();
	        connectionSS.close();
	        connectionUMH.close();	        
	        
		}catch (Exception e) {
			
	    	System.out.println(e);
	    	try{
				FileWriter file2 = new FileWriter(dirLog+"ShortTunAssetExceptionErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}catch(IOException ioe){
				System.out.println(ioe);
				
			}
		}
	}
	
	public static void GetAssetNotExistInShortTun(){
		
	
		try{

	        Statement statement = connectionUMH.createStatement();
	        PreparedStatement pstmt = null;
	        ResultSet rset = null;
	        String SQLstatement = new String();
	        
	        pstmt = connectionUMH.prepareStatement("SELECT EQNUM,EQPT_TYP,"+
	        				"DESCRIPTION,"+
		        	 		"LOCATION, DISABLED,SITEID,FAILURECODE "+
		        	 	"FROM MAXIMO.EQUIPMENT "+
		        	 	"WHERE SITEID IN (SELECT DISTINCT(SITE) FROM SHORTTUN_EQPT_TEMP_T)");
		    System.out.println("SELECT EQNUM,EQPT_TYP,"+
	        				"DESCRIPTION,"+
		        	 		"LOCATION, DISABLED,SITEID,FAILURECODE "+
		        	 	"FROM MAXIMO.EQUIPMENT "+
		        	 	"WHERE SITEID IN (SELECT DISTINCT(SITE) FROM SHORTTUN_EQPT_TEMP_T)");
		    rset = pstmt.executeQuery();
		    
		   while(rset.next()){
		    	String EQPT_CODE = rset.getString("EQNUM");
        	 	String EQPT_TYP = rset.getString("EQPT_TYP");
        	 	String EQUIPMENT_DESCRIPTION = rset.getString("DESCRIPTION");
        	 	String LOCATION_CODE = rset.getString("LOCATION");
        	 	String LOCATION_DESCRIPTION = "";
        	 	String DISABLE = rset.getString("DISABLED");
        	 	String SITE = rset.getString("SITEID");
        	 	String EQUIPMENT_DESCRIPTIONString = "";
        	 	String LOCATION_DESCRIPTIONString = "";
        	 	String FAILURECODE = rset.getString("FAILURECODE");
        	 	
        	 	System.out.println(EQPT_CODE);
        	 	PreparedStatement pstmt2 = connectionUMH.prepareStatement("SELECT DESCRIPTION "+
        	 			"FROM MAXIMO.LOCATIONS "+
        	 			"WHERE LOCATION='"+LOCATION_CODE+"' AND SITEID='"+SITE+"'");
        	 	ResultSet rset2 = pstmt2.executeQuery();
        	 	
        	 	if(rset.next()){
        	 		LOCATION_DESCRIPTION = rset.getString("DESCRIPTION");
        	 	}
        	 	rset2.close();
        	 	pstmt2.close();
        	 	
        	 	EQUIPMENT_DESCRIPTIONString = AddApostrophe(EQUIPMENT_DESCRIPTION);
        	 	LOCATION_DESCRIPTIONString = AddApostrophe(LOCATION_DESCRIPTION);
        	 	
        	 	PreparedStatement pstmt1 = connectionUMH.prepareStatement("SELECT EQPT_CODE "+
        	 			"FROM SHORTTUN_EQPT_TEMP_T "+
        	 			"WHERE SITE='"+SITE+"' AND EQPT_CODE='"+EQPT_CODE+"'");
        	 	ResultSet rset1 = pstmt1.executeQuery();
        	 	
        	 	if(!rset1.next()){
        	 		SQLstatement="INSERT INTO SHORTTUN_EQPT_TEMP_T "+
		        	 		"(EQPT_CODE,EQPT_TYP,EQUIPMENT_DESCRIPTION,"+
		        	 		"LOCATION_CODE,LOCATION_DESCRIPTION, "+
		        	 		"DISABLE,SITE,ADD_MAX,EXIST_MAX,FAILURE_CLASS) "+
	        	 		"VALUES('"+EQPT_CODE+"','"+EQPT_TYP+"','"+EQUIPMENT_DESCRIPTIONString+
	        	 		"','"+LOCATION_CODE+"','"+LOCATION_DESCRIPTIONString+
	        	 		"','"+DISABLE+"','"+SITE+"','','true','"+FAILURECODE+"')";
	        	 	System.out.println(SQLstatement);
	        	 	statement.executeUpdate(SQLstatement);
        	 	}
        	 	rset1.close();
        	 	pstmt1.close();		    	
		    }

	        rset.close();
	        pstmt.close();
	        statement.close();
	        
		}catch (Exception e) {
	    	System.out.println(e);
	        try{
				FileWriter file2 = new FileWriter(dirLog+"ShortTunAssetExceptionErrorLog.txt",true);
				PrintWriter fileOutput = new PrintWriter(file2);
				fileOutput.println("Date/Time Error :"+new Date());
				fileOutput.println("Exception Error :"+e);
				fileOutput.println();
				fileOutput.close();				
			}catch(IOException ioe){
				System.out.println(ioe);
				
			}
		}// end catch (Exception e)
	}
	
	private static void GetPropertyFile(String umhProp){
		
		try{
			Properties pt = new Properties();
			InputStream configStream = new FileInputStream(umhProp);
			pt.load(configStream);

			SS_serverName = pt.getProperty("PTY_SS_DBSERVERNAME");
	 		SS_portNumber = pt.getProperty("PTY_SS_DBPORTNUMBER");
	 		SS_sid = pt.getProperty("PTY_SS_DBSID");
	 		SS_DBusername = pt.getProperty("PTY_SS_DBUSERNAME");
//	 		SS_DBpassword=pt.getProperty("PTY_SS_DBPASSWORD");
	 		encSSPassword=pt.getProperty("PTY_ENCSSDBLOGIN");
	 		byte[] decSS = new sun.misc.BASE64Decoder().decodeBuffer(encSSPassword);
			decSSPassword = new String(decSS, "UTF8");
			
			serverName = pt.getProperty("PTY_DBSERVERNAME");
	 		portNumber = pt.getProperty("PTY_DBPORTNUMBER");
	 		sid = pt.getProperty("PTY_DBSID");
	 		DBusername = pt.getProperty("PTY_DBUSERNAME");
//	 		DBpassword=pt.getProperty("PTY_DBPASSWORD");
	 		encPassword=pt.getProperty("PTY_ENCUMHDBLOGIN");
	 		byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(encPassword);
			decPassword = new String(dec, "UTF8");
	 		dirLog = pt.getProperty("PTY_DIR_LOG");
	 		concatFCT=pt.getProperty("PTY_ADDFCT");
	 		configStream.close();
		}catch(IOException ioe){
			System.out.println("IO Exception :"+ioe);
		}
	}
	
	private static String AddApostrophe(String Str){
		
		String StrString = new String();
		if(Str != null &&!Str.equalsIgnoreCase("null") ){
	        	 	
    	 	char [] StrArray = Str.toCharArray();
			
			for(int i=0;i<StrArray.length;i++){
				if(new Character(StrArray[i]).toString().equals("'")){
					StrString = StrString.concat("'");
				}
				StrString = StrString.concat(new Character(StrArray[i]).toString());
			}	
	 	}
	 	
	 	return StrString;
		
	}
	
	private static String AddFCT(String Str){
		
		String StrString = "FCT_";

	 	
	 	return StrString.concat(Str);
		
	}
		
}