package itransport.stm;

import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;

import java.sql.*;

import javax.sql.DataSource;

import javax.naming.InitialContext;

import itransport.stm.*;

public class ResetPass extends HttpServlet {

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
        validChangePage = serverAddress + "ResetPassOK.html";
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

        String userId1 = request.getParameter("userId1");
        String newpass = request.getParameter("newpassword");
        String confirmpass = request.getParameter("confirmpassword");
        String oprName = "";
        String chgpassStr = "";

        //out.println("1"+request.getSession(true).getAttribute("userId"));

        int errFlag = 0;
        int acc_level = 0;
        String accLevel = "";
        String deptId = "";
        boolean validChange = false;
        boolean validUsername = false;
        boolean validPassword = false;
        boolean validConfirm = false;

        int cnt = 0;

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

            //  out.println("2"+request.getSession(true).getAttribute("userId"));

            try {
                Class.forName(oracledriver);
                conn = 
DriverManager.getConnection(oracleurl, oracleusername, oraclepassword);

                Statement stmt = conn.createStatement();
                //ResultSet rs = stmt.executeQuery("SELECT * FROM USER_M");
                ResultSet rs = 
                    stmt.executeQuery("SELECT count(*) cnt FROM dbo.STAT_USER where username='" + 
                                      userId1 + "'");
                while (rs.next())
                    cnt = rs.getInt("CNT");
                if (cnt == 1) {
                    chgpassStr = 
                            "Update dbo.STAT_USER set PASSWORD=PWDEncryption('" + 
                            newpass + "') Where USERNAME='" + userId1 + "'";
                    stmt.executeUpdate(chgpassStr);
                    stmt.execute("Alter user " + userId1 + " identified by " + 
                                 newpass);
                    validChange = true;
                }
                stmt.close();
                rs.close();
                conn.close();
            } catch (SQLException e) {
                out.println("SQLException: " + e.getMessage() + "<BR>");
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

            if (cnt == 0) {
                out.println("The user name is invalid, please check it!!!" + 
                            "<BR>");
            } else if (validChange) {
                response.sendRedirect(validChangePage);
            } else
                response.sendRedirect(invalidLogonPage);

        } // errFlag = 0
    }

}
