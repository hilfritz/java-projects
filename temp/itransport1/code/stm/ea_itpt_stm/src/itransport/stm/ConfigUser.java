package itransport.stm

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class ConfigUser extends HttpServlet{
	private String EditUser;
	private String CreateUserUnsuccessfulPage;
	private String DeleteUserSuccessfulPage;
	private String DeleteUserUnsuccessfulPage;
	private String LockSuccessfulPage;
	private String UnlockSuccessfulPage;
	private String LockUnsuccessfulPage;
	private String UnlockUnsuccessfulPage;
	private String serverAddress = SMconstant.WEBSERVER_IPADDRESS;
    private String oracledriver = SMconstant.ORACLE_DRIVER;
    private String oracleurl = SMconstant.ORACLE_URL;
    private String oracleusername = SMconstant.ORACLE_DBO_USERNAME;
    private String oraclepassword = SMconstant.ORACLE_DBO_PASSWORD;

    public void init() throws javax.servlet.ServletException {
        DeleteUserSuccessfulPage = serverAddress + "DeleteUserSuccessfulPage.html";
        if (DeleteUserSuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'DeleteUserSuccessfulPage' not found");
        DeleteUserUnsuccessfulPage = serverAddress + "DeleteUserUnsuccessfulPage.html";
        if (DeleteUserUnsuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'DeleteUserUnsuccessfulPage' not found");
        EditUser = serverAddress + "EditUser.jsp";
        if (EditUser == null)
            throw new ServletException("web.xml error: init parameter 'EditUser' not found");
		CreateUserUnsuccessfulPage = serverAddress + "CreateUserUnsuccessfulPage.html";
        if (CreateUserUnsuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'CreateUserUnsuccessfulPage' not found");
		LockSuccessfulPage = serverAddress + "LockSuccessfulPage.html";
		if (LockSuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'LockSuccessfulPage' not found");
		LockUnsuccessfulPage = serverAddress + "LockUnsuccessfulPage.html";
		if (LockUnsuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'LockUnsuccessfulPage' not found");
		UnlockUnsuccessfulPage = serverAddress + "UnlockUnsuccessfulPage.html";
		if (UnlockUnsuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'UnlockUnsuccessfulPage' not found");
    }	
	
	protected int generateId(){
		private int i=1;
		while(!checkvalidID(i) && i<99999){
			i++;
		}
		return i;
	}
	
	protected boolean checkvalidID(int ID){
		String query="SELCET USER_ID FROM STAT_USER WHERE USER_ID="+ID.toString();
		DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		con=DriverManager.getConnection(oracleurl, oracleusername, oraclepassword);
		stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery(query);
		if(rs.next()){
			stmt.close();
			con.close();
			return true;
			}else{
			stmt.close();
			con.close();
				return false;
				}
	}
	
    protected void doPost(javax.servlet.http.HttpServletRequest request, 
                          javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException,IOException{
		String sql="";
		String userSelected=request.getParameter("UserSelected");
		String action=request.getParameter("Action");
		boolean deleted=false;
		boolean created=false;
		boolean lock=false;
		
		try{
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
			con1=DriverManager.getConnection(oracleurl, oracleusername, oraclepassword);
			con1.setAutoCommit(false);
			stmt1=con1.createStatement();
			stmt2=con1.createStatement();
			if("Create".equals(action)){
				int userID=generateID();
				String userName="";
				String realName="";
				sql="INSERT INTO STAT_USER VALUES("+userID.toString()+",'','','',0,0,0)";
				stmt1.executeUpdate(sql);
				con1.commit();
				created=true;
				if(created){
					request.setAttribute("UserID",userID);
					request.setAttribute("UserName",userName);
					request.setAttribute("RealName",realName);
					response.sendRedirect(EditUser);
					}else{
						reponse.sendRedirect(CreateUserUnsuccessfulPage);
						}
					stmt1.close();
					stmt2.close()
					con1.close();
			}else if("Modify".equals(aciton)){
				sql="SELECT REAL_NAME FROM STAT_USER WHERE USER_NAME="+userSelected;
				ResultSet rs=stmt1.executeQuery(sql);
				con1.commit();
				while(rs.Next()){
					realName=rs.getString();
					}
				request.setAttribute("RealName",realName);
				request.setAttribute("UserName",userSelected);
				response.sendRedirect(EditUser);
				stmt1.close();
				stmt2.close();
				con1.close();
			}else if("Delete".equals(aciton)){
				sql="DELETE FROM STAT_USER and STAT_FUNC_ASSOC and STAT_ADMIN_FUNC_ASSOC where USER_ID=(SELECT USER_ID FROM STAT_USER WHERE USER_NAME="+userName+")" 
				stmt1.executeUpdate(sql);
				con1.commit();
				deleted=true;
				if(deleted){
					response.sendRedirect(DeleteUserSuccessfulPage);
					}else{
						response.sendRedirect(DeleteUserUnsuccessfulPage)
						}
				stmt1.close();
				stmt2.close();
				con1.close();
			}else if("Lock".equals(action)){
				sql="SELECT STATUS FROM STAT_USER WHERE USER_NAME="+userName;
				ResultSet rs1=stmt1.executeQuery(sql);
				while(rs1.next()){
					int status=getInt(rs1);
					}
				if(status==0){
					sql="UPDATE STAT_USER SET STATUS=1 WHERE USER_NAE="+userName;
					stmt2.executeUpdate(sql);
					con1.commit();
					lock=true;
					if(lock){
						response.sendRedirect(LockSuccessfulPage);
						}else{
							response.sendRedirect(LockUnsuccessfulPage);
							}
				}else if(status==1){
				sql="UPDATE STAT_USER SET STATUS=0 WHERE USER_NAME="+userName;
					stmt2.executeUpdate(sql);
					con1.commit();
					lock=true;
					if(lock){
						response.sendRedirect(UnlockSuccessfulPage);
						}else{
							response.sendRedirect(UnlockUnsuccessfulPage);
							}
				}
			}
		}catch(Exception e){
		out.println("Exception:"+e.getMessage()+"sql="+sql);
		e.printStackTrace();
		}
	}	 
}		 
