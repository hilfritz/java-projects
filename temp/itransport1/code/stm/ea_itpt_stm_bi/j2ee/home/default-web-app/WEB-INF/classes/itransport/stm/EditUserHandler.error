package itransport.stm;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.ArrayList;

public class EditUserHandler extend HttpServlet{
	private String EditUserSuccessfulPage;
	private String EditUserUnsuccessfulPage;
	private String EditUserCancelPage;
	private String UsernameInvalidPage;
	private String PasswordInvalidPage;
	private String oracledriver = SMconstant.ORACLE_DRIVER;
    private String oracleurl = SMconstant.ORACLE_URL;
    private String oracleusername = SMconstant.ORACLE_DBO_USERNAME;
    private String oraclepassword = SMconstant.ORACLE_DBO_PASSWORD;

	public void init() throws javax.servlet.ServletException {
        EditUserSuccessfulPage = serverAddress + "EditUserSuccessfulPage.html";
        if (EditUserSuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'EditUserSuccessfulPage' not found");
        EditUserUnsuccessfulPage = serverAddress + "EditUserUnsuccessfulPage.html";
        if (EditUserUnsuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'EditUserUnsuccessfulPage' not found");
		EditUserCancelPage = serverAddress + "EditUserCancelPage.html";
		if (EditUserCancelPage == null)
            throw new ServletException("web.xml error: init parameter 'EditUserCancelPage' not found");
		UsernameInvalidPage = serverAddress + "UsernameInvalidPage.html";
		if (UsernameInvalidPage == null)
            throw new ServletException("web.xml error: init parameter 'UsernameInvalidPage' not found");
		PasswordInvalidPage = serverAddress + "PasswordInvalidPage.html";
		if (PasswordInvalidPage == null)
            throw new ServletException("web.xml error: init parameter 'PasswordInvalidPage' not found");
	}
	
	protected boolean password_check(String pass1,String pass2){
		if(pass1==pass2){
			return true;
			}else{
				return false;
				}
	}
	
	protected boolean username_check(String username){
		DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		con=DriverManager.getConnection(oracleurl,oracleusername,oraclepassword);
		stmt=con.createStatement();
		sql="SELECT USERNAME FROM STAT_USER WHERE USERNAME="+username;
		ResultSet rs=stmt.executeQuery(sql);
		if(rs.next()){
			return false;
			}else{
			return true
			}
		stmt.close();
		con.close();
	}
	
    protected void doPost(javax.servlet.http.HttpServletRequest request, 
                          javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException,IOException{
		String sql="";
		String[] list_selected_group=request.getParameter("sel2");
		String UserID=request.getParameter("user_id");
		String UserName=request.getParameter("user_name");
		String RealName=request.getParameter("real_name");
		String NewPassword=request.getParameter("new_password");
		String ConfirmPassword=request.getParameter("confirm_password");
		String action=request.getParameter("Action");
		int numGroup=sel2.length();
		String GroupID;
		boolean updated=false;
		boolean usernamevalid=username_check(UserName);
		boolean passwordvalid=password_check(NewPassword,ConfirmPassword);
		if(!usernamevalid){
			response.sendRedirect(UsernameInvalidPage);
			}else if(!passwordvalid){
			response.sendRedirect(PasswordInvalidPage);		
			}else{
		if("submit".equals(action)){
			try{
				DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
				con=DriverManager.getConnection(oracleurl,oracleusername,oraclepassword);
				con.setAutoCommit(false);
				stmt1=con.createStatement();
				stmt2=con.createStatement();
				stmt3=con.createStatement();
				sql="UPDATE STAT_USER VALUES("+UserID+","+UserName+","+NewPassword+","+RealName+",0,0,0) WHERE USER_ID="+UserID;
				stmt3.executeUpdate(sql);
				con.commit();
				for(int i=0;i<numGroup;i++){
				sql="SELECT GROUP_ID FROM STAT_GROUP WHERE GROUP_NAME="+sel2[i];
				ResultSet rs=stmt1.executeQuery(sql);
				while(rs.next()){
					GroupID=rs.getString();
				}
				sql="REPLACE INTO STAT_GROUP_USER_ASSOC VALUES("+GroupID+","+UserID.toString()+")";
				stmt2.executeUpdate(sql);
				}
				con.commit();
				updated=true;
				if(updated){
					request.sendRedirect(EditUserSuccessfulPage);
					stmt1.close();
					stmt2.close();
					con.close();
					}else{
						request.sendRedirect(EditUserUnsuccessfulPage);
							stmt1.close();
							stmt2.close();
							con.close();
						}	
				}catch(Exception e){
					out.println("Exception:"+e.getMessage()+"sql="+sql);
					e.printStackTrace();
			}
		
		else if("cancel".equals(action)){
			response.sendRedirect(EditUserCancelPage);
		}
		}
	}
}