package itransport.stm;

import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;

import java.sql.*;


public class Logon extends HttpServlet {

    private String validLogonPage;
    private String invalidLogonPage;
    private String usernameErrPage;
    private String passwordErrPage;
    private String serverAddress = SMconstant.WEBSERVER_IPADDRESS;//"http://stm.itransport/j2ee/itransport/";    
    private String oracledriver = SMconstant.ORACLE_DRIVER;
    private String oracleurl = SMconstant.ORACLE_URL;
    private String oracleusername = SMconstant.ORACLE_DBO_USERNAME;
    private String oraclepassword = SMconstant.ORACLE_DBO_PASSWORD;
    private String WebSessionTout = SMconstant.WEBSESSION_TOUT;//Integer.toString(1200);
    private int iWebSessionTout;


    public void init() throws javax.servlet.ServletException {
        validLogonPage = serverAddress + "Template.jsp";

        if (validLogonPage == null)
            throw new ServletException("web.xml error: init parameter 'validLogonPage' not found");
        invalidLogonPage = serverAddress + "logonErr.html";
        if (invalidLogonPage == null)
            throw new ServletException("web.xml error: init parameter 'invalidLogonPage' not found");

        usernameErrPage = serverAddress + "usernameErr.html";
        if (usernameErrPage == null)
            throw new ServletException("web.xml error: init parameter 'usernameErrPage' not found");
        passwordErrPage = serverAddress + "usernameErr.html";
        if (passwordErrPage == null)
            throw new ServletException("web.xml error: init parameter 'usernameErrPage' not found");

    }

    protected void doPost(javax.servlet.http.HttpServletRequest request, 
                          javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException, 
                                                                                  IOException {

        response.setContentType("Text/html");        
        PrintWriter out = response.getWriter();

        String userId = request.getParameter("userId");
        String password = request.getParameter("password");             
        
        String userIP = request.getRemoteAddr();
        String oprName = "", oprDept = "", oprLevel = "";
        String strsql = "", strsql1 = "";
        String activeTime = "";
        int temp = 0;
        int accLevel;
        int attempt = 0;
        boolean validLogon = false;
        boolean validUsername = false;
        boolean validPassword = false;
        boolean multiErr = false;
        boolean attemptErr = false;
        String act_sql = "";

        String actTemp = "";
        String actNowTime = "", actCurrDate = "";
        String actTempDay = "", actTempMon = "";
        long actCurrTime = System.currentTimeMillis();
        java.sql.Timestamp act_ts = new java.sql.Timestamp(actCurrTime);
        int actCurrDay, actCurrMon, actCurrYer;
        int diffMinutes = 0;
        int times = 0;

        java.util.Calendar actCurrcal = java.util.Calendar.getInstance();
        actCurrDay = actCurrcal.get(actCurrcal.DAY_OF_MONTH);
        actCurrMon = actCurrcal.get(actCurrcal.MONTH);
        actCurrYer = actCurrcal.get(actCurrcal.YEAR);

        actCurrMon = actCurrMon + 1;

        if (actCurrMon < 10)
            actTempMon = "0";
        actTempMon = actTempMon.concat("" + actCurrMon);

        if (actCurrDay < 10)
            actTempDay = "0";
        actTempDay = actTempDay.concat("" + actCurrDay);

        actCurrDate = actTempDay;
        actCurrDate = actCurrDate.concat("/");
        actCurrDate = actCurrDate.concat("" + actTempMon);
        actCurrDate = actCurrDate.concat("/");
        actCurrDate = actCurrDate.concat("" + actCurrYer);

        actTemp = "" + act_ts;
        actTemp = actTemp.substring(11, 16); // extract hh:mm

        actNowTime = actCurrDate;
        actNowTime = actNowTime.concat(" ");
        actNowTime = actNowTime.concat(actTemp);

        PreparedStatement ps = null;
        Connection conn = null;
        Statement stmt = null;
        Statement stmt2 = null;
        Statement stmt3 = null;        
        try {        	                
            DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
            conn = DriverManager.getConnection(oracleurl, oracleusername, oraclepassword);
            //conn = DriverManager.getConnection("jdbc:oracle:thin:@10.180.8.54:1521:itrhis", "dbo", "dbo");            
            conn.setAutoCommit(false);
            stmt = conn.createStatement();
            stmt2 = conn.createStatement();
            stmt3 = conn.createStatement();

            strsql = 
                    "SELECT STATUS, PWDDecryption(PASSWORD) PASSWORD, ATTEMPT, ACCESS_LEVEL, DEPT_ID,to_char(ACTIVE_TIME,'dd/mm/yyyy hh24:mi') AS ACTIVE_TIME1 ";
            strsql = strsql.concat("FROM STAT_USER ");
            strsql = strsql.concat("where username='" + userId + "' ");
            out.println("Before getting user info");
            ResultSet rs = stmt.executeQuery(strsql);
            out.println("After getting user info");                                   
            strsql1 = strsql;

            multiErr = false;
            attemptErr = false;
            validUsername = false;
            validPassword = false;
            validLogon = false;
            temp = 0;

            while (rs.next()) {
                validUsername = true;

                temp = rs.getInt("STATUS");
                attempt = rs.getInt("ATTEMPT");
                activeTime = rs.getString("ACTIVE_TIME1");                              

                if (temp == 0) {
                    //status=0
                    out.println("Status = 0");                    
                    if (password.equals(rs.getString("PASSWORD"))) {
                        out.println("Correct password: " + 
                                    rs.getString("PASSWORD"));                        
                        validPassword = true;
                        validLogon = true;
                        accLevel = rs.getInt("ACCESS_LEVEL");
                        oprLevel = accLevel + "";
                        oprDept = rs.getString("DEPT_ID");

                        strsql = 
                                "update stat_user set STATUS=1, ATTEMPT=0, ACTIVE_TIME=to_date('";

                        strsql = strsql.concat(actNowTime);
                        strsql = 
                                strsql.concat("','DD/MM/YYYY HH24:MI') where USERNAME='");
                        strsql = strsql.concat(userId);
                        strsql = strsql.concat("'");
                        ps = conn.prepareStatement(strsql);
                        out.println("<pre>Before writing user info to db \n</pre>");
                        ps.executeUpdate();
                        out.println("<pre>After writing user info to db \n</pre>");
                        ps.close();

                        times = 11;
                    } else {
                        out.println("<pre>Password incorrect ;\n </pre>");

                        validLogon = false;
                        attempt = attempt + 1;
                        strsql = "update stat_user set ATTEMPT=";
                        strsql = strsql.concat(attempt + "");
                        strsql = strsql.concat(" where USERNAME='");
                        strsql = strsql.concat(userId);
                        strsql = strsql.concat("'");
                        ps = conn.prepareStatement(strsql);
                        ps.executeUpdate();
                        ps.close();
                        times = 12;
                    }
                } else { //status=1
                    out.println("<pre>Status=1; Not get password yet; \n </pre>");

                    if (password.equals(rs.getString("PASSWORD"))) {
                        out.println("<pre>Status=1; Password correct ;\n </pre>");

                        validPassword = true;
                        act_sql = "Select (to_date('";
                        act_sql = act_sql.concat(actNowTime);
                        act_sql = 
                                act_sql.concat("','DD/MM/YYYY HH24:MI') - to_date('");
                        act_sql = act_sql.concat(activeTime);
                        act_sql = 
                                act_sql.concat("','DD/MM/YYYY HH24:MI')) * 24 * 60 Result1 from dual");

                        out.println("<pre>Status=1; Before select date;\n </pre>");
                        ResultSet rs2 = stmt2.executeQuery(act_sql);
                        out.println("<pre>Status=1; After select date;\n </pre>");

                        while (rs2.next()) {
                            out.println("<pre>Status=1; Before get from Result1;\n </pre>");
                            diffMinutes = rs2.getInt("Result1");
                            out.println("<pre>Status=1; After get from Result1;\n </pre>");
                        }                        
                        iWebSessionTout = 
                                Integer.parseInt(WebSessionTout) / 60;
                        diffMinutes = 1000;
                        out.println("<pre>" + iWebSessionTout + "</pre>");
                        if (diffMinutes > (iWebSessionTout - 1)) {
                            out.println("<pre>Before getting pw/pre>");
                            out.println("<pre>Password : " + 
                                        rs.getString("PASSWORD") + " </pre>");
                            out.println("<pre>Status=1; Before get access level;\n </pre>");
                            //accLevel = rs.getInt("ACCESS_LEVEL");
                            accLevel = 1;
                            out.println("<pre>Status=1; After get access level;\n </pre>");
                            oprLevel = accLevel + "";
                            out.println("<pre>Status=1; Before get dept id;\n </pre>");
                            oprDept = rs.getString("DEPT_ID");
                            out.println("<pre>Status=1; After get dept id;\n </pre>");
                            strsql = 
                                    "update stat_user set STATUS=1, ATTEMPT=0, ACTIVE_TIME=to_date('";
                            strsql = strsql.concat(actNowTime);
                            strsql = 
                                    strsql.concat("','DD/MM/YYYY HH24:MI') where USERNAME='");
                            strsql = strsql.concat(userId);
                            strsql = strsql.concat("'");
                            out.println("<pre>Status=1; Before set date;\n </pre>");
                            ps = conn.prepareStatement(strsql);
                            ps.executeUpdate();
                            out.println("<pre>Status=1; After set date;\n </pre>");
                            ps.close();
                            validLogon = true;
                            times = 13;
                        } else {
                            validLogon = false;
                            out.println("times=" + times);
                            out.println("strsql=" + strsql1);
                            out.println("Please login again");

                            //if(!isupdate)
                            response.sendRedirect(serverAddress + 
                                                  "ReLogOnPage.jsp?SessionTOut=" + 
                                                  iWebSessionTout + 
                                                  "&DiffMinute=" + 
                                                  diffMinutes);
                            return;
                        }
                    }
                } //status=1
            } // while

            if (validLogon) {
                strsql = "SELECT USERID FROM STAT_USER_ADDRESS where IPADDR='";
                strsql = strsql.concat(userIP);
                strsql = strsql.concat("'");
                ResultSet rs1 = stmt3.executeQuery(strsql);
                if (rs1.next()) {
                    //userIP = rs1.getString("IPAddr");
                    // update the USERID field to current log in userid
                    strsql = "update STAT_USER_ADDRESS set USERID='";
                    strsql = strsql.concat(userId);
                    //strsql = strsql.concat("', STATUS=1 where IPADDR='");
                    //Thanh - dont lock user 	
                    strsql = strsql.concat("', STATUS=0 where IPADDR='");
                    strsql = strsql.concat(userIP);
                    strsql = strsql.concat("'");
                    ps = conn.prepareStatement(strsql);
                    out.println("<pre>Status=1; Before set ip address;\n </pre>");
                    ps.executeUpdate();
                    out.println("<pre>Status=1; After set ip address;\n </pre>");
                    ps.close();
                } else {
                    // create another record for new join in machine IP address
                    strsql = 
                            "insert into STAT_USER_ADDRESS (IPADDR, USERID, STATUS) VALUES (?, ?, 1)";
                    ps = conn.prepareStatement(strsql);
                    ps.setString(1, userIP);
                    ps.setString(2, userId);
                    out.println("<pre>Status=1; Before set ip address;\n </pre>");
                    ps.executeUpdate();
                    out.println("<pre>Status=1; After set ip address;\n </pre>");
                    ps.close();
                }
            } //valid logon

        } // try
        catch (Exception e) {
            out.println("LogOn.Exception: " + e.getMessage() + " sql=" + 
                        strsql);
            e.printStackTrace();
        } finally {
            //Clean up resources, close the connection.
            if (conn != null) {
                try {
                    stmt.close();
                    stmt2.close();
                    stmt3.close();
                    ps.close();
                    conn.commit();
                    conn.close();
                } catch (Exception ignored) {
                    //out.println("Exception: "+ignored.getMessage());
                    //return;
                }
            } // finally
        }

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
            session.setAttribute("routedesc", "");
            session.setAttribute("routedver", "");
            session.setMaxInactiveInterval(Integer.parseInt(WebSessionTout));            
            response.sendRedirect(validLogonPage);

        } else {
            if (validUsername == false) {
                response.sendRedirect(usernameErrPage);
                //	out.println("serverAddress= " + serverAddress +" sql = " + strsql);
            } else if (validPassword == false) {
                response.sendRedirect(passwordErrPage);
                //			out.println("serverAddress= " + serverAddress +" sql = " + strsql);
            }
        } //else

    } //doPost
}// class
