package itransport.stm;

import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;

import java.sql.*;

public class Logoff extends HttpServlet {

    private String serverAddress = SMconstant.WEBSERVER_IPADDRESS;
    private String oracledriver = SMconstant.ORACLE_DRIVER;
    private String oracleurl = SMconstant.ORACLE_URL;
    private String oracleusername = SMconstant.ORACLE_DBO_USERNAME;
    private String oraclepassword = SMconstant.ORACLE_DBO_PASSWORD;

    private static final String logon = 
        "http://10.180.8.141/j2ee/itransport/TMLogOn.jsp";

    public void init() throws javax.servlet.ServletException {
    }

    public void doGet(HttpServletRequest request, 
                      HttpServletResponse response) throws ServletException, 
                                                           IOException {
        doPost(request, response);
    }

    protected void doPost(javax.servlet.http.HttpServletRequest request, 
                          javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException, 
                                                                                  IOException {

        response.setContentType("Text/html");
        PrintWriter out = response.getWriter();

        int status = 0;
        String strsql = "";
        String url = "";
        String userIP = request.getRemoteAddr();
        HttpSession currSession = request.getSession();

        String userId;
        //out.println(userId);

        String sql = "";
        int seq = 0;
        PreparedStatement ps = null;
        Connection conn = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
            conn = 
DriverManager.getConnection(oracleurl, oracleusername, oraclepassword);
            conn.setAutoCommit(false);

            //get userId from current session attributes
            //userId=(String)currSession.getAttribute("userId");

            //Update stat_user
            strsql = "UPDATE stat_user set STATUS=0, ATTEMPT=0 where ";
            //strsql=strsql+" username='"+userId+"'";
            strsql = 
                    strsql.concat("USERNAME=(select USERID from STAT_USER_ADDRESS where IPADDR='");
            strsql = strsql.concat(userIP + "')");
            ps = conn.prepareStatement(strsql);
            ps.executeUpdate();
            ps.close();

            //Update STAT_USER_ADDRESS
            strsql = "UPDATE STAT_USER_ADDRESS SET STATUS=0 where IPADDR='";
            strsql = strsql.concat(userIP + "'");
            ps = conn.prepareStatement(strsql);
            ps.executeUpdate();
            ps.close();

            currSession.setAttribute("userId", null);
            currSession.setAttribute("password", null);
            currSession.setAttribute("accLevel", null);
            currSession.setAttribute("deptId", null);
            conn.commit();
            conn.close();
            response.sendRedirect(logon);

        }

        catch (Exception e) {
            out.println("Exception1: " + e.getMessage());
            out.println(strsql);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (Exception ignore) {
                    out.println("Exception2: " + ignore.getMessage());
                }
            }
        }

        //              HttpSession currSession = request.getSession();
        //              currSession.setAttribute("userId", null);
        //              currSession.setAttribute("password", null);
        //              currSession.setAttribute("accLevel", null);
        //              currSession.setAttribute("deptId", null);
        //
        //              response.sendRedirect(logon);

        out.close();
    }

}

