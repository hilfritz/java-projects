<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<html><head>  
  <meta content="text/html; charset=ISO-8859-1" http-equiv="content-type"><title>Users</title></head>
<style type="text/css">
#ver-zebra
{
	font-family: "Lucida Sans Unicode", "Lucida Grande", Sans-Serif;
	font-size: 12px;
	margin: 20px;
	text-align: left;
	border-collapse: collapse;
}
#ver-zebra th
{
	font-size: 14px;
	font-weight: normal;
	padding: 12px 15px;
	border-right: 1px solid #fff;
	border-left: 1px solid #fff;
	color: #039;
}
#ver-zebra td
{
	padding: 8px 30px;
	border-right: 1px solid #fff;
	border-left: 1px solid #fff;
	border-top: 1px solid #fff;
	border-bottom: 1px solid #fff;
	color: #669;
	text-align:center;
}
.vzebra-radio
{
	background: #eff2ff;
	text-align:center;
	padding: 8px 8px;
}
.vzebra-odd
{
	background: #eff2ff;
}
.vzebra-even
{
	background: #e8edff;
}
#ver-zebra #vzebra-radio, #ver-zebra #vzebra-user, #ver-zebra #vzebra-group, #ver-zebra #vzebra-lock
{
	text-align:center;
	background: #d0dafd;
	border-bottom: 1px solid #c8d4fd;
}
</style> 
<%@page language="java" import="java.sql.*,itransport.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean> 
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>
<body>
<div style="text-align: center;"><span style="font-weight: bold;">User management</span><br><br>
<center>
<form action="ConfigUser.java" method="post">
<table id="ver-zebra" summary="Most Favorite Movies">
    <colgroup>
    	<col class="vzebra-odd" />
    	<col class="vzebra-even" />
		<col class="vzebra-odd" />
		<col class="vzebra-even" />
    </colgroup>
    <thead>
    	<tr>
        	<th scope="col" id="vzebra-radio"></th>
			<th scope="col" id="vzebra-user">Users</th>
            <th scope="col" id="vzebra-group">Groups</th>
			<th scope="col" id="vzebra-lock">Locked</th>
        </tr>
    </thead>
    <tbody>
		<%
		String userName,groupName;
		int lockStatus;
		String squl="SELECT STAT_USER.USERNAME,STAT_GROUP.GROUP_NAME,STAT_USER.STATUS FROM STAT_USER,STAT_GROUP,STAT_GROUP_USER_ASSOC WHERE STAT_USER.USER_ID=STAT_GROUP_USER_ASSOC.USER_ID,STAT_GROUP.GROUP_ID=STAT_GROUP_USER_ASSOC.GROUP_ID";
		MYdboBean.setSQLQuery(sql);
		try{
			MYdboBean.makeConnection();
			if(MYdboBean.checkStatement()){
				if(MYdboBean.RunQuery()){
					while(MYdboBean.getNextRec()){
						userName=MYdboBean.getStrColumn("USER_NAME");
						groupName=MYdboBean.getStrColumn("GROUP_NAME");
						lockStatus=MYdboBean.getIntColumn("	STATUS");
		%>
		<tr>
			<td class="vzebra-radio"><input name="UserSelected" value=<%=userName%> type="radio" /></td>
			<td>
				<%=userName%>;
			</td>
			<td>
				<%%=groupName%>;
			</td>
			<td>
				<%
				if(lockStatus==1){
					out.println("YES");
					}else{
						out.println("NO");
						}
				%>		
			</td>
			<%
					}
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
			<script>popAlert('Access database error!!');
			<%
		}
		MYdboBean.takeDown();
	%>
    </tbody>
</table>
</center>
<div style="text-align: center; margin-top: 14px; height: 8px;">
<input name="Action" value="Create" type="button">
<input name="Action" value="Modify" type="button">
<input name="Action" value="Delete" type="button">
<input name="Action" value="Lock" type="button">

<br>
</div>
</div>
</form>
</body></html>
