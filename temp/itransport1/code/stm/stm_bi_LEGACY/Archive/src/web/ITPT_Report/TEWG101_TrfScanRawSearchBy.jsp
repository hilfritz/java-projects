
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "ITPT-004", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>i-Transport - Traffic Scan Raw Data Report</title>
<link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
<%@ include file="../webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=ITPTReport%>Template.jsp";
}
</script>

</head>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body>

    <div align="center">
        <br>
        <p><b><font color="#000000" size="3" face="Arial">Traffic Scan Raw Data Report</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Enter road name</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>


<div align="center">
<form name="TrfScanSearchBy" method="POST" action="<%=ITPTReport%>TEWG101_TrfScanRawCfg.jsp<%= paramStr %>" target="_self">
     <table border="1" cellpadding="0" cellspacing="0" width="850" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">
      <tr>
        <td colspan="3" align="center" width="850"><b><font face="Bookman Old Style" size="2"  color="#2e4057">Select
          by</font></b></td>
      </tr>
      <tr>
	   
        <td width="80%" align="center">
          <font face="Bookman Old Style" size="2" color="#2e4057"><b>Road Name</b></font>
			&nbsp;&nbsp;&nbsp;   
          <input type="text" name="SelLoc" size="80"></td>
	
      </tr>
    </table>
    <p align="center">
        <input type="submit" value="Submit" name="B3">
    </p>
</form>
</div>


</body>

</html>

