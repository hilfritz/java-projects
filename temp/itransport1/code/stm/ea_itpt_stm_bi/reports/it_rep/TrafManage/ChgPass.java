package TrafManage;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import javax.sql.DataSource;
import javax.naming.InitialContext;
import TrafManage.*;


public class ChgPass extends HttpServlet {

  private String validChangePage;
  private String invalidLogonPage;
  private String passwordErrPage;
  private String confirmErrPage;

   public void init() throws javax.servlet.ServletException {
        validChangePage = "http://10.66.8.168:8888/reports/examples/Tools/ChgPassOk.html";
        if (validChangePage==null) throw new ServletException("web.xml error: init parameter 'validChangePage' not found");
        invalidLogonPage = "http://10.66.8.168:8888/reports/examples/Tools/ChgPassErr.html";
        if (invalidLogonPage==null) throw new ServletException("web.xml error: init parameter 'invalidLogonPage' not found");

		passwordErrPage = "http://10.66.8.168:8888/reports/examples/Tools/ChgPassErr.html";
        if (passwordErrPage==null) throw new ServletException("web.xml error: init parameter 'passwordErrPage' not found");
        confirmErrPage = "http://10.66.8.168:8888/reports/examples/Tools/ConfirmErr.html";
        if (confirmErrPage==null) throw new ServletException("web.xml error: init parameter 'confirmErrPage' not found");

  }

   protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response)
      throws javax.servlet.ServletException, IOException {

	response.setContentType("Text/html");
    PrintWriter out = response.getWriter();

  	String userId = request.getParameter("userId");
	//String userId = "stat";
	String oldpass = request.getParameter("oldpassword");
	String newpass = request.getParameter("newpassword");
	String confirmpass = request.getParameter("confirmpassword");
	String oprName = "";
	String chgpassStr = "";

	int		errFlag = 0;
	int		accLevel;
	boolean validChange=false;
	boolean validUsername=false;
	boolean validPassword=false;
	boolean validConfirm=false;

	if(!(newpass.equals(confirmpass))){			// if new password not match with confirm password
		response.sendRedirect(confirmErrPage);
		errFlag = 1;
	}

	if((newpass == null)||(confirmpass == null)||(newpass.length()==0)){
		response.sendRedirect(passwordErrPage);
		errFlag = 1;
	}

	if(errFlag == 0){
	Connection conn = null;
      try
      {
         Class.forName("oracle.jdbc.driver.OracleDriver");                                                                                
         conn = DriverManager.getConnection(                                    
                   "jdbc:oracle:thin:@10.66.66.12:1521:TT0103",      
                   "SCOTT",                                                   
                   "tiger");                                                  
                                                                                
         Statement stmt = conn.createStatement();                               
         //ResultSet rs = stmt.executeQuery("SELECT * FROM USER_M");         
		 ResultSet rs = stmt.executeQuery("SELECT * FROM STAT_USER");         
                           
		 while(rs.next())                                                       
         {       
			oprName = rs.getString("USERNAME");                         
			if(oprName.equals(userId)){
				if (oldpass.equals(rs.getString("PASSWORD"))) {
					chgpassStr = "Update STAT_USER set PASSWORD='" + newpass + "' Where USERNAME='" + userId + "'";
					//chgpassStr = "Update STAT_USER set STATUS='1' Where USERNAME='" + userId + "'";
					out.println(chgpassStr);
					int rowsAffected = stmt.executeUpdate(chgpassStr);
					validChange=true;
				}
				else{
					response.sendRedirect(passwordErrPage);
				}
			}
         }    
         conn.close();
      } catch(SQLException e)                                                     
      {                                                                         
         out.println("SQLException: " + e.getMessage() + "<BR>");               
         while((e = e.getNextException()) != null)                              
            out.println(e.getMessage() + "<BR>");                               
      }                                                                         
      catch(ClassNotFoundException e)                                           
      {                                                                         
         out.println("ClassNotFoundException: " + e.getMessage() + "<BR>");     
      }                                                                         
      finally                                                                   
      {                                                                         
         //Clean up resources, close the connection.                            
         if(conn != null)                                                       
         {                                                                      
            try                                                                 
            {                                                                   
               conn.close();                                                    
            }                                                                   
            catch (Exception ignored) {}                                        
         }                                                                      
      }               
	

	if (validChange) {
		response.sendRedirect(validChangePage);
	} 
	}// errFlag = 0
  }
   
}
