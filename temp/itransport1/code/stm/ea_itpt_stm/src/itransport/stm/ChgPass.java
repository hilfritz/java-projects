package itransport.stm;

import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;

import java.sql.*;

import javax.sql.DataSource;

import javax.naming.InitialContext;

import itransport.stm.*;


public class ChgPass extends HttpServlet {

    private String validChangePage;
    private String invalidLogonPage;
    private String passwordErrPage;
    private String confirmErrPage;
    private String pwdTooLongErr;
    private String serverAddress = SMconstant.WEBSERVER_IPADDRESS;
    private String oracledriver = SMconstant.ORACLE_DRIVER;
    private String oracleurl = SMconstant.ORACLE_URL;
    private String oracleusername = SMconstant.ORACLE_DBO_USERNAME;
    private String oraclepassword = SMconstant.ORACLE_DBO_PASSWORD;
    private String WebSessionTout = SMconstant.WEBSESSION_TOUT;

    public void init() throws javax.servlet.ServletException {
        validChangePage = serverAddress + "ChgPassOk.html";
        if (validChangePage == null)
            throw new ServletException("web.xml error: init parameter 'validChangePage' not found");
        invalidLogonPage = serverAddress + "ChgPassErr.html";
        if (invalidLogonPage == null)
            throw new ServletException("web.xml error: init parameter 'invalidLogonPage' not found");

        passwordErrPage = serverAddress + "ChgPassErr.html";
        if (passwordErrPage == null)
            throw new ServletException("web.xml error: init parameter 'passwordErrPage' not found");
        confirmErrPage = serverAddress + "ConfirmErr.html";
        if (confirmErrPage == null)
            throw new ServletException("web.xml error: init parameter 'confirmErrPage' not found");
        pwdTooLongErr = serverAddress + "PwdTooLongErr.html";
        if (passwordErrPage == null)
            throw new ServletException("web.xml error: init parameter 'PwdTooLongErr' not found");
    }

    protected void doPost(javax.servlet.http.HttpServletRequest request, 
                          javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException, 
                                                                                  IOException {

        response.setContentType("Text/html");
        PrintWriter out = response.getWriter();
        String sessUserId = 
            (String)request.getSession(true).getAttribute("userId");
        //out.println(sessUserId+":1"+"<BR>");
        String oldpass = request.getParameter("oldpassword");
        String newpass = request.getParameter("newpassword");
        String confirmpass = request.getParameter("confirmpassword");
        String oprName = "";
        String chgpassStr = "";

        int errFlag = 0;
        boolean validChange = false;
        boolean validUsername = false;
        boolean validPassword = false;
        boolean validConfirm = false;

        if (!(newpass.equals(confirmpass))) { // if new password not match with confirm password
            response.sendRedirect(confirmErrPage);
            errFlag = 1;
        }

        if ((newpass == null) || (confirmpass == null) || 
            (newpass.length() == 0)) {
            response.sendRedirect(passwordErrPage);
            errFlag = 1;
        }

        if (newpass.length() > 8) {
            response.sendRedirect(pwdTooLongErr);
            errFlag = 1;
        }

        if (errFlag == 0) {
            Connection conn = null;

            try {
                Class.forName(oracledriver);
                conn = 
DriverManager.getConnection(oracleurl, oracleusername, oraclepassword);

                Statement stmt = conn.createStatement();
                //ResultSet rs = stmt.executeQuery("SELECT * FROM USER_M");
                ResultSet rs = 
                    stmt.executeQuery("SELECT PWDDEcryption(password) PASSWORD FROM dbo.STAT_USER where username='" + 
                                      sessUserId + "'");

                while (rs.next()) {
                    if (oldpass.equals(rs.getString("PASSWORD"))) {
                        //out.println(sessUserId+":2"+"<BR>");

                        chgpassStr = 
                                "Update dbo.STAT_USER set PASSWORD=PWDEncryption('" + 
                                newpass + "') Where USERNAME='" + sessUserId + 
                                "'";
                        //chgpassStr = "Update STAT_USER set STATUS='1' Where USERNAME='" + userId + "'";
                        //out.println(chgpassStr);
                        int rowsAffected = stmt.executeUpdate(chgpassStr);

                        stmt.execute("Alter user " + sessUserId + 
                                     " identified by " + newpass);
                        //out.println(sessUserId+":3"+"<BR>");

                        validChange = true;
                        //boolean ret= stmt.execute(chgpassStr);
                    } else {
                        //out.println("pwd error");
                        response.sendRedirect(passwordErrPage);
                    }
                }
                conn.close();
            } catch (SQLException e) {
                out.println("SQLException: " + e.getMessage() + "<BR>");
                while ((e = e.getNextException()) != null)
                    out.println(e.getMessage() + "<BR>");
            } catch (ClassNotFoundException e) {
                out.println("ClassNotFoundException: " + e.getMessage() + 
                            "<BR>");
            } finally {
                //Clean up resources, close the connection.
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (Exception ignored) {
                    }
                }
            }

            if (validChange) {
                response.sendRedirect(validChangePage);
            } else
                out.println("The user " + sessUserId + 
                            " does not exist in database, inform DBA!!!<BR>");
        } // errFlag = 0
    }

}
