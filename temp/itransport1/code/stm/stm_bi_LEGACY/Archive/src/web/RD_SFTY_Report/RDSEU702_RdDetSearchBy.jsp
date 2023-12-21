<%@ page language="java" import="java.util.Calendar, java.sql.*,itransport.stm.*,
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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-004", rptType, true))
     return;
%>

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety Eng - Road Detector Report</title>
<link type="text/css" href="../css/jspPages.css" rel="Stylesheet"/>
<%@ include file="../webaddress.jsp"%>

</head>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}

function popDisable(){
	alert('Please use the date icon to select a date');
}

function validateForm(){

    if((document.RdDetSearchFrm1.junctiontxt.value == "")||(document.RdDetSearchFrm1.junctiontxt.value == null)){
        document.RdDetSearchFrm2.submit();
    }else{
        document.RdDetSearchFrm1.submit();
    }
    return true;
}
</script>

<body>

<div align="center">
    <br>
    <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY ENG - Road Detector Report</b></font></b></p>
    <br>
    <table>
        <tr>
            <td align="center">
                <ul style="list-style-type: none">
                    <li><font face="Bookman Old Style" size="2" color="#000000">Enter junction name or click submit for selection by junction name.</font></li>
                </ul>
            </td>
        </tr>
        <br><br>
       <tr>
	  <form name="RdDetSearchFrm1" method="POST" action="<%=D00003rs%>RDSEU702_RdDetCfg.jsp<%= paramStr %>&SearchBy=Name" target="_self">
        <td width="90%" align="center"  height="30">
            <b><font face="Bookman Old Style" size="2" color="#2e4057">Junction name</font></b> &nbsp;
            <input type="text" name="junctiontxt" size="100" />
        </td>

	</form>
        <form name="RdDetSearchFrm2" method="POST" action="<%=D00003rs%>RDSEU702_RdDetCfg.jsp<%= paramStr %>&SearchBy=All" target="_self">
	</form>
      </tr>
    </table>
    <br>
</div>
    
  <p align="center">
      <input type="submit" value="Submit" id="jButton" tabindex="3" onClick="return validateForm();">
  </p>
        
</body>

</html>

