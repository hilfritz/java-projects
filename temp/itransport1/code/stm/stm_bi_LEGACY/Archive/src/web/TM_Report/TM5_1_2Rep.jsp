<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - ERP Trigger</title>

</head>
<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}

/*
Auto center window script- Eric King (http://redrival.com/eak/index.shtml)
Permission granted to Dynamic Drive to feature script in archive
For full source, usage terms, and 100's more DHTML scripts, visit http://dynamicdrive.com
*/

var win = null;
function NewWindow(mypage,myname,w,h,scroll){
LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
settings =
'height='+h+',width='+w+',top='+TopPosition+',left='+LeftPosition+',scrollbars='+scroll+',resizable'
win = window.open(mypage,myname,settings)
}

function show512Rep(){
	
	//window.open("<%=REPJSPweb%>TM5.1.2_zcha.jsp?userid=<%=DBuserid%>&destype=cache");
	
	//redstr = redstr.concat("emas2.1_zcha.jsp?");
	//redstr = redstr.concat(dbid);
	
	NewWindow('<%=REPJSPweb%>TM5.1.2_zcha.jsp?dbconn1&destype=cache','TM5_1_2Rep','1024','768','auto');
}

</script>

<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080" onload="show512Rep();">
<%	
	String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TM")||deptId.equals("STAT")){
%>
<p><b><font color="#6600CC" size="3" face="Arial">TRAFFIC MANAGEMENT - ERP Trigger</font></b></p>
<p>&nbsp;</p>
 <form name="ERPTriggerCfgFrm" method="POST" action="<%=STATweb%>DispatchTML2.jsp?Sel=1" target="main">
<table border="1" width="100%" bordercolor="#990000" cellspacing="0" cellpadding="0">
  <tr>
    <td width="100%" height="20" colspan="3" align="center" bgcolor="#FFCCFF"><b><font face="Bookman Old Style" color="#6600CC" size="2">Select</font></b></td>
    
  </tr>
  <tr>
    <td width="30%" height="30" bgcolor="#FFCCCC" align="center"><font face="Bookman Old Style" size="2" color="#6600CC">
    <b><input type="radio" value="1" name="R1">Average Speed Report</b></font> </td>
    
    <td width="35%" height="30" bgcolor="#FFCCCC" align="center"><font face="Bookman Old Style" size="2" color="#6600CC">
    <b><input type="radio" value="2" name="R1" checked>ERP Rate with grace period</b></font></td>
    
    <td width="35%" height="30" bgcolor="#FFCCCC" align="center"><font face="Bookman Old Style" size="2" color="#6600CC">
    <b><input type="radio" value="3" name="R1">ERP Rate without grace period</b></font></td>
    
  </tr>
  <tr>
    <td colspan="3" width="100%" height="30" bgcolor="#C0C0C0">
      <p align="center"><font face="Arial Black"><input type="submit" value="OK" tabindex="3" style="font-family: Arial"></font></td>
  </tr>
</table>
</form>


<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>TrfManageRepList.jsp">Back
to Traffic Management Report List</a></font></u></b></p>
<%
	}
	else{
%>
	<script>popMsg('Request denied!!')</script>
<%
	}
%>
</body>

</html>
