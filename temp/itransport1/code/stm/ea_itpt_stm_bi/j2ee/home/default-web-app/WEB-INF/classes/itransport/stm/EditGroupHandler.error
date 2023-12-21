package itransport.stm;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.ArrayList;

public class EditGroupHandler extends HttpServlet{
	private String EditGroupSuccessfulPage;
	private String EditGroupUnsuccessfulPage;
	private String EditGroupCancelPage;
	private String GroupnameInvalidPage;
	private String serverAddress = SMconstant.WEBSERVER_IPADDRESS;
    private String oracledriver = SMconstant.ORACLE_DRIVER;
    private String oracleurl = SMconstant.ORACLE_URL;
    private String oracleusername = SMconstant.ORACLE_DBO_USERNAME;
    private String oraclepassword = SMconstant.ORACLE_DBO_PASSWORD;

	public void init() throws javax.servlet.ServletException {
        EditGroupSuccessfulPage = serverAddress + "EditGroupSuccessfulPage.html";
        if (EditGroupSuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'EditGroupSuccessfulPage' not found");
        EditGroupUnsuccessfulPage = serverAddress + "EditGroupUnsuccessfulPage.html";
        if (EditGroupUnsuccessfulPage == null)
            throw new ServletException("web.xml error: init parameter 'EditGroupUnsuccessfulPage' not found");
		EditGroupCancelPage = serverAddress + "EditGroupCancelPage.html";
		if (EditGroupCancelPage == null)
            throw new ServletException("web.xml error: init parameter 'EditGroupCancelPage' not found");
		GroupnameInvalidPage = serverAddress + "GroupnameInvalidPage.html";
        if (GroupnameInvalidPage == null)
            throw new ServletException("web.xml error: init parameter 'GroupnameInvalidPage' not found");
	}
	
    protected void doPost(javax.servlet.http.HttpServletRequest request, 
                          javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException,IOException{  
		String sql="";
		String action=request.getParameter("Aciton");
		String groupName=request.getParameter("GroupName");
		String[] listFunction=request.getParameter("list_func");
		String typeFunction=request.getParameter("selectName");
		int groupID=request.getParameter("Group_ID");
		int arrayIndex=0;
		boolean updated=false;
		boolean groupnamevalid=groupname_check(groupName);
		if(!groupnamevalid){
			response.sendRedirect(GroupnameInvalidPage);
			}else{
		if("Submit".equals(action)){
			try{
					DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
					con1=DriverManager.getConnection(oracleurl,oracleusername,oraclepassword);
					con1.setAutoCommit(false);
					stmt1=con1.createStatement();
					stmt2=con1.createStatement();
					stmt3=con1.createStatement();
					stmt4=con1.createStatement();
					sql="UPDATE STAT_GROUP SET GROUP_NAME="+groupName+" WHERE GROUP_ID="+groupID.toString();
					stmt1.executeUpdate(sql);
				if(typeFunction=="admin"){
					sql="SELECT FUNC_ID,FUNC_NAME FROM STAT_ADMIN_FUNC";
					ResultSet rs=stmt2.executeQuery(sql);
					while(rs.next()){
					int functionID=rs.getInt(2);
						if(String[arrayIndex]=="checked"){
							sql="INSERT INTO STAT_ADMIN_FUNC_ASSOC VALUES("+groupID.toString()+","+functionID.toString()+")";
							stmt3.executeUpdate(sql);
							}else{
								sql="DELETE FROM STAT_ADMIN_FUNC_ASSOC WHERE GROUP_ID="+gourpID.toString+"AND FUNC_ID="+functionID.toString()+")";
								stmt4.executeUpdate(sql);
								}
							arrayIndex++;
					}
				}else if(typeFunction=="report"){
					sql="SELECT FUNC_ID,FUNC_NAME FROM STAT_FUNC WHERE FUNC_TYPE=2,FUNC_TYPE=0"
					ResultSet rs=stmt2.executeQuery(sql);
					while(rs.next()){
					int functionID=rs.getInt(2);
						if(String[arrayIndex]=="checked"){
							sql="INSERT INTO STAT_FUNC_ASSOC VALUES("+groupID.toString()+","functionID.toString()+")";
							stmt3.executeUpdate();
							}else{
								sql="DELETE FROM STAT_FUNC_ASSOC WHERE GROUP_ID="+groupID.toString()+"AND FUNC_ID"+functionID.toString()+")";
								stmt4.executeUpdate();
							}
						arrayIndex++;
						}
				}else{}
				con1.commit();
				updated=true;
				if(updated){
						request.sendRedirect(EditGroupSuccessfulPage);
						stmt1.close();
						stmt2.close();
						stmt3.close();
						stmt4.close();
						con1.close();
						}else{
							request.sendRedirect(EditGroupUnsuccessfulPage);
							stmt1.close();
							stmt2.close();
							stmt3.close();
							stmt4.close();
							con1.close();
							}
				}catch(Exception e){
					out.println("Exception:"+e.getMessage()+"sql="+sql);
					e.printStackTrace();
					}
		}else if("cancel".equals(action)){
			response.sendRedirect(EditGroupCancelPage);
		}
		}
	}//end doPost
}//end class