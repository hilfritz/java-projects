package itransport.stm;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class ConfigGroup extends HttpServlet
{
	private String CreateGroupUnsuccessfulPage;
	private String DeleteGroupSuccessfulPage;
	private String DeleteGroupUnsuccessfulPage;
	private String EditGroup;
	private String serverAddress = SMconstant.WEBSERVER_IPADDRESS;
    private String oracledriver = SMconstant.ORACLE_DRIVER;
    private String oracleurl = SMconstant.ORACLE_URL;
    private String oracleusername = SMconstant.ORACLE_DBO_USERNAME;
    private String oraclepassword = SMconstant.ORACLE_DBO_PASSWORD;	
	
    public void init() throws javax.servlet.ServletException {
        DeleteGroupSuccessfulPage = serverAddress + "DeleteGroupSuccessfulPage.html";
        if (DeleteGroupSuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'DeleteGroupSuccessfulPage' not found");
        DeleteGroupUnsuccessfulPage = serverAddress + "DeleteGroupUnsuccessfulPage.html";
        if (DeleteGroupUnsuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'DeleteGroupUnsuccessfulPage' not found");
        EditGroup = serverAddress + "EditGroup.jsp";
        if (EditGroup == null)
            throw new ServletException("web.xml error: init parameter 'EditGroup' not found");
		CreateGroupUnsuccessfulPage = serverAddress + "CreateGroupUnsuccessfulPage.html";
        if (CreateGroupUnsuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'CreateGroupUnsuccessfulPage' not found");
    }
	
	private int generateID(){
		int i=1;
		while(!checkvalidID(i) && i<99999){
			i++;
		}
		return i;
	}
	
	protected boolean checkvalidID(int ID){
		String query="SELCET GROUP_ID FROM STAT_GROUP WHERE GROUP_ID="+ID;
		DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
		Connection con=DriverManager.getConnection(oracleurl, oracleusername, oraclepassword);
		Statement stmt=con.createStatement();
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
		String groupSelected=request.getParameter("GroupSelected");  
		String action=request.getParameter("Action");
		boolean deleted=false;
		boolean created=false;
		try{
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
			Connection con1=DriverManager.getConnection(oracleurl, oracleusername, oraclepassword);
			con1.setAutoCommit(false);
			Statement stmt1=con1.createStatement();
			if("Create".equals(action)){
				int groupID=generateID();
				sql="INSERT INTO STAT_GROUP VALUES("+groupID+",'')";
				stmt1.executeUpdate(sql);
				con1.commit();
				created=true;
				if(created){
				request.setAttribute("GroupName", " ");
				request.setAttribute("GroupID",groupID);
				response.sendRedirect(EditGroup);
				}else{
					response.sendRedirect(CreateGroupUnsuccessfulPage);
					}
				stmt1.close();
				con1.close();
			}
			else if("Modify".equals(action)){
				request.setAttribute("GroupName",groupSelected);
				response.sendRedirect(EditGroup);
				stmt1.close();
				con1.close();
			}
			else if("Delete".equals(action)){
				sql="DELETE FROM STAT_GROUP,STAT_GROUP_USER_ASSOC where GROUP_NAME="+groupSelected;
				stmt1.executeUpdate(sql);
				con1.commit();
				deleted=true;
				if(deleted){
					response.sendRedirect(DeleteGroupSuccessfulPage);
					}else{
						response.sendRedirect(DeleteGroupUnsuccessfulPage);
						}
				stmt1.close();
				con1.close();
			}
		}catch(Exception e){
		System.out.println("Exception:"+e.getMessage()+"sql="+sql);
		e.printStackTrace();
		}
	}//end doPost	
}//end class