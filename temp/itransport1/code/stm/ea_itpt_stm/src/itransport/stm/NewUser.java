package itransport.stm;

import javax.servlet.*;
import javax.servlet.http.*;

import java.io.*;

import java.sql.*;

import javax.sql.DataSource;

import javax.naming.InitialContext;

import itransport.stm.*;


public class NewUser extends HttpServlet {

    private String validCreatePage;
    private String invalidCreatePage;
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
        validCreatePage = serverAddress + "CreateUserOK.html";
        invalidCreatePage = serverAddress + "CreateUserErr.html";

        if (validCreatePage == null)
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
        String deptId1 = request.getParameter("deptId1");
        String accLevel1 = request.getParameter("accLevel1");

        String newpass = request.getParameter("newpassword");
        String confirmpass = request.getParameter("confirmpassword");
        boolean newUserCreated = false;

        int status = 0;

        int errFlag = 0;
        int acc_level = 0;

        String insertStr = "";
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
                insertStr = 
                        "insert into stat_user(username,password,access_level,dept_id,status,attempt) values(";
                insertStr += "'" + userId1 + "',";
                insertStr += "PWDEncryption('" + newpass + "'),";
                insertStr += accLevel1 + ",";
                insertStr += "'" + deptId1 + "',";
                insertStr += String.valueOf(status) + ",0)";

                stmt.execute(insertStr);
                newUserCreated = true;
                conn.close();
            } catch (SQLException e) {
                out.println("SQLException: " + e.getMessage() + "<BR>");
                out.println("Please contact DBA!!!" + "<BR>");
                //while((e = e.getNextException()) != null)
                //   out.println(e.getMessage() + "<BR>");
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

            if (newUserCreated) {
                response.sendRedirect(validCreatePage);
                /*
          HttpSession session = request.getSession(true);

          session.setAttribute("userId", userId);
          session.setAttribute("accLevel", accLevel);
          session.setAttribute("deptId", deptId);
          session.setMaxInactiveInterval(Integer.parseInt(WebSessionTout));
          */
            } else {
                response.sendRedirect(invalidCreatePage);
            }
        } // errFlag = 0
    }

}
