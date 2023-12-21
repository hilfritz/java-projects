<%@ page language="java" import="java.util.Calendar, 
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-005", rptType, true))
     return;
%>
<%	
	String p_datebox1="";
	String p_datebox2="";			
	String selroadtype="";
			
%>	

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety Eng - Expressway & Arterial Configuration</title>

<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>

<%@ include file="../webaddress.jsp"%> 
<script language="javascript">

function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	//alert('Please use the date icon to select a date');
	//document.location = "<%=D00003rs%>RDSEU703_AccRecord.jsp";
}      

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>


<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<%       
	selroadtype = request.getParameter("SelRoadType");
	String hr="", mi="", temp="";
	int	i=0;
	if(selroadtype==null){
		selroadtype="";
	}
%>

<p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Accident Records on Expressway  
and Arterial Road Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Road Type.
  </font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Enter Road Name.
   </font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button 
  to confirm.</font> </li>
</ul>
<br>
<div align="center">
  <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>RDSEU703_AccRecord.jsp<%= paramStr %>">
    <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY">
	  <tr>
			<td bgcolor="#527acc" align="center" width="100%"  height="20"><font color="#FFFFFF" size="2" face="Bookman Old Style"><b>Select by</b>
			</td>
	  </tr>
	  
      <tr>
      <td width="100%" align="center" bgcolor="#F2F2F2" height="30">
	  <font color="#6600CC" size="2" face="Bookman Old Style"><b>Select&nbsp;</b>
      <% if(selroadtype==null || selroadtype.equals("") || selroadtype.equals("0")){ %>
	  	<input type="radio" value="0" name="SelRoadType" checked >Expressway&nbsp;
	  <%} else {%>
		<input type="radio" value="0" name="SelRoadType" >Expressway&nbsp;  
	  <%}
	  if(selroadtype.equals("2")){%>
	  	<input type="radio" value="2" name="SelRoadType" >Arterial Road&nbsp;
	  <%}else { %>
	  	<input type="radio" value="2" name="SelRoadType" >Arterial Road&nbsp;
	  <%}
	  if(selroadtype.equals("4")){%>	
	  	<input type="radio" value="4" name="SelRoadType" >All
	  <%}else{ %>
	  	<input type="radio" value="4" name="SelRoadType" >All
	  <%} %>		           
      </font></td></tr> 
    <center>
      <tr>
		
        <td width="100%" height="30" align="center"  bgcolor="#F2F2F2" >
        <p align="center"><font size="2" face="Bookman Old Style" color="#6600CC"><b> Road Name </b></font> 
		<input type ="text" value="" name="selRoadDesc" size="70">
        <input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></p>
        </td>
      </tr>
    </table>
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000">
<a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back to Road Safety Report List</a></font></u></b></p>

</body>

</html>
