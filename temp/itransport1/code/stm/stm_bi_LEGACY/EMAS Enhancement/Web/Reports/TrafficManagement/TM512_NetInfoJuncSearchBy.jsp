
<%@ include file="../../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-005", rptType, true))
      return;

%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Plan - Network Information Junction </title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics.jsp"%>
    </head>
        
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>


<body><br>
    
    <div align="center">
        
        <br><p><b><font color="#000000" size="3" face="Arial">Network Information Link</font></b></p><br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Enter junction name.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to query record.</li></font>
                </ol>
                </td>
            </tr>
        </table>
        <br>

        <form name="NetInfoJuncSelFrm" method="POST" action="<%=TrafficManagementDir%>TM512_NetInfoJuncCfg.jsp<%= paramStr %>" >
            <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">
                <tr>
                <td colspan="4" align="center" width="100%"  height="20">
                        <b><font size="2" face="Bookman Old Style" color="#2e4057">Select
                    by</font></b></td>
                </tr>
                <tr>
                    <td width="100%" align="center"  height="30"><font size="2" face="Bookman Old Style" color="#2e4057">
                        <b>Junction name</b></font>
                    <input type="text" name="txtjunction" size="70" value="">
                    </td>
                </tr>
            </table>

            <p align="center">
                <input type="submit" value="Submit" id="jButton" name="B1">
            </p>
        </form>
    </div>
        
</body>

</html>

