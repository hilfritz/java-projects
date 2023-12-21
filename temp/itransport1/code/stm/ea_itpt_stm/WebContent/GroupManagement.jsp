<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<html><head><meta content="text/html; charset=ISO-8859-1" http-equiv="content-type"><title>Group Management</title></head>
<style type="text/css">
#ver-zebra
{
	font-family: "Lucida Sans Unicode", "Lucida Grande", Sans-Serif;
	font-size: 12px;
	margin: 25px;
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
	padding: 8px 15px;
	border-right: 1px solid #fff;
	border-left: 1px solid #fff;
	border-top: 1px solid #fff;
	border-bottom: 1px solid #fff;
	color: #669;
}
.vzebra-radio
{
	background: #eff2ff;
	text-align:center;
}
.vzebra-odd
{
	background: #eff2ff;
}
.vzebra-even
{
	background: #e8edff;
}
#ver-zebra #vzebra-radio, #ver-zebra #vzebra-group
{
	text-align:center;
	background: #d0dafd;
	border-bottom: 1px solid #c8d4fd;
}
</style>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<script language="javascript">

function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>
<body>
	<div style="text-align: center;"><span style="font-weight: bold;">Group Management</span><br>
	<center>
<form action="/ConfigGroup" method="post">
<table id="ver-zebra" summary="Most Favorite Movies">
    <colgroup>
    	<col class="vzebra-odd" />
    	<col class="vzebra-even" />
	</colgroup>
    <thead>
    	<tr>
        	<th scope="col" id="vzebra-radio"></th>
			<th scope="col" id="vzebra-group">Groups</th>        
            
        </tr>
    </thead>
    <tbody>
	<%	
		String groupName;
		String sql="SELECT GROUP_NAME FROM STAT_GROUP";
		MYdboBean.setSQLQuery(sql);
		try{
			MYdboBean.makeConnection();
			if(MYdboBean.checkStatement()){
				if(MYdboBean.RunQuery()){
					while(MYdboBean.getNextRec()){
						groupName=MYdboBean.getStrColumn("GROUP_NAME");
		%>
		<tr>
			<td class="vzebra-radio"><input name="GroupSelected" value=<%=groupName%> type="radio" /></td>
			<td>
				<%=groupName%>
			</td>
		</tr>
	<%
		            }
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
			<script>popAlert('Access database error!!')
			<%
		}
		MYdboBean.takeDown();
		%>
    </tbody>
</table></center>
<div style="text-align: center; margin-top: 14px; height: 8px;">
<input name="Action" value="Create" type="button">
<input name="Action" value="Modify" type="button">
<input name="Action" value="Delete" type="button"><br>
</form>
</div>
<br>
</div>
</body></html>
