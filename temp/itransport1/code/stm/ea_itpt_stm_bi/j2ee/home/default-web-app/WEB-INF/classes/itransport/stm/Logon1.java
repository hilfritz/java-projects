package itransport.stm;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

//String SMweb="http://10.66.19.213:8888/reports/examples/Tools/";

public class Logon extends HttpServlet {

	private String validLogonPage;
	private String invalidLogonPage;
	private String usernameErrPage;
	private String passwordErrPage;
	private String serverAddress=SMconstant.WEBSERVER_IPADDRESS;
	private String oracledriver=SMconstant.ORACLE_DRIVER;
	private String oracleurl=SMconstant.ORACLE_URL;
	private String oracleusername=SMconstant.ORACLE_DBO_USERNAME;
	private String oraclepassword=SMconstant.ORACLE_DBO_PASSWORD;
	private String WebSessionTout=SMconstant.WEBSESSION_TOUT;
	private int iWebSessionTout;
	

	public void init() throws javax.servlet.ServletException {
		validLogonPage = serverAddress + "Template.html";
		
        if (validLogonPage==null) throw new ServletException("web.xml error: init parameter 'validLogonPage' not found");
        invalidLogonPage = serverAddress + "logonErr.html";
        if (invalidLogonPage==null) throw new ServletException("web.xml error: init parameter 'invalidLogonPage' not found");

		usernameErrPage = serverAddress + "usernameErr.html";
        if (usernameErrPage==null) throw new ServletException("web.xml error: init parameter 'usernameErrPage' not found");
        passwordErrPage = serverAddress + "usernameErr.html";
        if (passwordErrPage==null) throw new ServletException("web.xml error: init parameter 'usernameErrPage' not found");

	}	

	protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response)
		throws javax.servlet.ServletException, IOException {

		response.setContentType("Text/html");
		PrintWriter out = response.getWriter();

		String userId = request.getParameter("userId");
		String password = request.getParameter("password");

		String userIP = request.getRemoteAddr();
		String oprName="", oprDept="", oprLevel="";
		String strsql="";
		String activeTime="";
		String temp="";
		int		accLevel;
		int		attempt=0;
		boolean validLogon=false;
		boolean validUsername=false;
		boolean validPassword=false;
		boolean multiErr=false;
		boolean attemptErr=false;

		String actTemp="";
		String actNowTime="", actCurrDate="";
		String actTempDay="", actTempMon="";
		long actCurrTime = System.currentTimeMillis();
		java.sql.Timestamp act_ts = new java.sql.Timestamp(actCurrTime);
		int actCurrDay, actCurrMon, actCurrYer;
		int diffMinutes=0;

		PreparedStatement ps=null;
		Connection conn = null;
		try{
			/*Class.forName("oracle.jdbc.driver.OracleDriver");                                                                                
			conn = DriverManager.getConnection(                                    
                   "jdbc:oracle:thin:@10.66.66.12:1521:TT0103",      
                   "dbo",                                                   
                   "dbo");                                                  
			*/
			//Class.forName(oracledriver);    
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());                                                                            
			conn = DriverManager.getConnection(oracleurl, oracleusername, oraclepassword);                                   
                                                                                                                                       
			Statement stmt = conn.createStatement();        
		          
			strsql = "SELECT USERNAME, STATUS, ATTEMPT, PASSWORD, ACCESS_LEVEL, DEPT_ID, to_char(ACTIVE_TIME,'dd/mm/yyyy hh24:mi') ACTIVE_TIME1 FROM dbo.STAT_USER";
			ResultSet rs = stmt.executeQuery(strsql);         
                     
			multiErr=false;
			attemptErr=false;
			while(rs.next()){      
				oprName = rs.getString("USERNAME");                         
				out.println(rs.getString("USERNAME") + "<br>");
				if(oprName.equals(userId)){
					temp = rs.getString("STATUS");
					attempt = rs.getInt("ATTEMPT");
					activeTime = rs.getString("ACTIVE_TIME1");
					
					if(attempt > 2){
						response.sendRedirect(serverAddress + "ErrPage.jsp?Msg=2");
					}
					else {
						if(Integer.parseInt(temp) == 0){
							validUsername=true;
							if (password.equals(rs.getString("PASSWORD"))) {
								accLevel = rs.getInt("ACCESS_LEVEL");
								oprLevel = accLevel + "";
								oprDept = rs.getString("DEPT_ID");
								validPassword=true;
								validLogon=true;
								System.out.println("level: " + oprLevel);
							}
							else{
								//attempt = rs.getInt("ATTEMPT");
								if(attempt > 2){
									response.sendRedirect(serverAddress + "ErrPage.jsp?Msg=2");
								}
								else{
									attempt = attempt + 1;
									strsql = "update dbo.stat_user set ATTEMPT=";
									strsql = strsql.concat(attempt+"");
									strsql = strsql.concat(" where USERNAME='");
									strsql = strsql.concat(userId);
									strsql = strsql.concat("'");
									System.out.println("br>" + strsql);
									ps=conn.prepareStatement(strsql);
									ps.executeUpdate();
									conn.commit();
								}
							}// else
						}
						else{
							java.util.Calendar actCurrcal = java.util.Calendar.getInstance();
							actCurrDay = actCurrcal.get(actCurrcal.DAY_OF_MONTH);
							actCurrMon = actCurrcal.get(actCurrcal.MONTH);
							actCurrYer = actCurrcal.get(actCurrcal.YEAR);
		
							actCurrMon = actCurrMon + 1;
	
							if(actCurrMon < 10)	actTempMon="0";
							actTempMon = actTempMon.concat("" + actCurrMon);

							if(actCurrDay < 10)	actTempDay ="0";
							actTempDay = actTempDay.concat("" + actCurrDay);

							actCurrDate = actTempDay;
							actCurrDate = actCurrDate.concat("/");
							actCurrDate = actCurrDate.concat("" + actTempMon);
							actCurrDate = actCurrDate.concat("/");
							actCurrDate = actCurrDate.concat("" + actCurrYer);
		
							actTemp = "" + act_ts;
							actTemp = actTemp.substring(11,16);	// extract hh:mm
		
							actNowTime = actCurrDate;
							actNowTime = actNowTime.concat(" ");
							actNowTime = actNowTime.concat(actTemp);
		
							String act_sql="";
							
							act_sql = "Select (to_date('";
							act_sql = act_sql.concat(actNowTime);
							act_sql = act_sql.concat("','DD/MM/YYYY HH24:MI') - to_date('");
							act_sql = act_sql.concat(activeTime);
							act_sql = act_sql.concat("','DD/MM/YYYY HH24:MI')) * 24 * 60 Result1 from dual");
							
							Statement stmt2 = conn.createStatement();
							ResultSet rs2 = stmt2.executeQuery(act_sql);
							while(rs2.next()){
								diffMinutes = rs2.getInt("Result1");
							}
							
							iWebSessionTout = Integer.parseInt(WebSessionTout)/60;
							if(diffMinutes > (iWebSessionTout-1)){
								if (password.equals(rs.getString("PASSWORD"))) {
									accLevel = rs.getInt("ACCESS_LEVEL");
									oprLevel = accLevel + "";
									oprDept = rs.getString("DEPT_ID");
									validPassword=true;
									validLogon=true;
								}
							}
							else 
								response.sendRedirect(serverAddress + "ReLogOnPage.jsp?SessionTOut=" + iWebSessionTout + "&DiffMinute=" + diffMinutes);
							//response.sendRedirect(serverAddress + "ErrPage.jsp?Msg=1");
						}
					}// else
				}// if correct username
			}// while
	
			if (validLogon) {
				strsql = "update dbo.stat_user set STATUS=1, ATTEMPT=0 where USERNAME='";
				strsql = strsql.concat(userId);
				strsql = strsql.concat("'");
				System.out.println(strsql);
				ps=conn.prepareStatement(strsql);
				ps.executeUpdate();
				conn.commit();
			}

			conn.close();
		}// try
		catch(SQLException e){                                                                         
	        out.println("SQLException: " + e.getMessage() + "<BR>");               
			while((e = e.getNextException()) != null)                              
				out.println(e.getMessage() + "<BR>");                               
		}                                                                         
//		catch(ClassNotFoundException e){                                                                         
//			out.println("ClassNotFoundException: " + e.getMessage() + "<BR>");     
//		}                                                                         
		finally{                                                                         
         //Clean up resources, close the connection.                            
			if(conn != null){                                                                      
            try{                                                                   
				conn.close();                                                    
            }                                                                   
            catch (Exception ignored) {}                                        
         }// finally                                                                   
                     
	
		// update dbo.STAT_USER_ADDRESS table
		try{
			/*Class.forName("oracle.jdbc.driver.OracleDriver");                                                                                
			conn = DriverManager.getConnection(                                    
                   "jdbc:oracle:thin:@10.66.66.12:1521:TT0103",      
                   "dbo",                                                   
                   "dbo");                                                  
			*/
			//Class.forName(oracledriver);    
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());                                                                            
			conn = DriverManager.getConnection(oracleurl, oracleusername, oraclepassword);
                                                                                
			Statement stmt1 = conn.createStatement();        
		      
			strsql = "SELECT USERID FROM dbo.STAT_USER_ADDRESS where IPADDR='";
			strsql = strsql.concat(userIP);
			strsql = strsql.concat("'");
			ResultSet rs1 = stmt1.executeQuery(strsql);         
			if(rs1.next()){
				//userIP = rs1.getString("IPAddr");     
				// update the USERID field to current log in userid
				strsql = "update dbo.STAT_USER_ADDRESS set USERID='"; ;
				strsql = strsql.concat(userId);
				strsql = strsql.concat("', STATUS=1 where IPADDR='");
				strsql = strsql.concat(userIP);
				strsql = strsql.concat("'");

				System.out.println("<br>" + strsql + "<br>");
				ps=conn.prepareStatement(strsql);
				ps.executeUpdate();
				conn.commit();
			}	
			else{
				// create another record for new join in machine IP address
				strsql = "insert into dbo.STAT_USER_ADDRESS (IPADDR, USERID, STATUS) VALUES (?, ?, 1)"; 
				ps=conn.prepareStatement(strsql);
				ps.setString(1, userIP);
				ps.setString(2, userId);
				ps.executeUpdate();
				conn.commit();
			}
		  
			conn.close();
		} // try
		catch(SQLException e){                                                                      
			out.println("SQLException: " + e.getMessage() + "<BR>");               
			while((e = e.getNextException()) != null)                              
				out.println(e.getMessage() + "<BR>");                               
		}                                                                         
//		catch(ClassNotFoundException e){                                                                         
//			out.println("ClassNotFoundException: " + e.getMessage() + "<BR>");     
//		}                                                                         
		finally {                                                                         
         //Clean up resources, close the connection.                            
         if(conn != null){                                                                     
			try{                                                                   
				conn.close();                                                    
            }                                                                   
            catch (Exception ignored) {}                                        
         }                                                                      
		}//finally             


	if (validLogon) {
		HttpSession session = request.getSession();
		session.setAttribute("userId", userId);
		session.setAttribute("password", password);
		session.setAttribute("accLevel", oprLevel); 
		session.setAttribute("deptId", oprDept);
		session.setAttribute("siteid", "10001");
		session.setAttribute("totalbox", "2");
		session.setAttribute("totalph", "3");
		session.setAttribute("arminfo", "A302180A313180B322150B333150");
		session.setAttribute("selEwy", "CTE");
		session.setAttribute("selInc", "Bendemeer Rd");
		session.setAttribute("selStartDate", "01/01/2003");
		session.setAttribute("selStartHour", "00");
		session.setAttribute("selEndDate", "01/01/2003");
		session.setAttribute("selEndHour", "00");
		session.setAttribute("routegroup", "");
		session.setAttribute("filename", "");
		session.setAttribute("routedir", "");
		session.setAttribute("lastdate", "");
		session.setAttribute("routedesc","");
		session.setAttribute("routedver","");

		session.setMaxInactiveInterval(Integer.parseInt(WebSessionTout));
		//session.setAttribute("IW_IPAddr", IW_IPAddr);
		response.sendRedirect(validLogonPage);
	} 
	else {
		if (validUsername == false){
			response.sendRedirect(usernameErrPage);
		}
		else if(validPassword == false){
			response.sendRedirect(passwordErrPage);
		}
		
		//response.sendRedirect(invalidLogonPage);
	}// else
  }// post

	}//doPost
}// class
