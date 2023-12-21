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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-003", rptType, true))
      return;
%>
<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>TRAFFIC MANAGEMENT - Adhoc Survey Manual Count</title>
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="webaddress.jsp"%>
    </head>

    <script language="javascript">
    function popDisable(){
            alert('Please use the date icon to select a date');
    }
    function validateDate(input){
            var validformat=/^\d{2}\/\d{2}\/\d{4}$/ 
            var returnval=false;
            var dateval = input;

            if (!validformat.test(dateval))
            returnval = false;
            else
            { 
            //Detailed check for valid date ranges
            var dayfield=dateval.split("/")[0];
            var monthfield=dateval.split("/")[1];
            var yearfield=dateval.split("/")[2];
            var dayobj = new Date(yearfield, monthfield-1, dayfield)
            if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield))
                returnval=false;
            else
            returnval=true;
            }

            return returnval;
    }

    function validateForm()
    {
        if (document.getElementById('rdBtn1').checked == true){
            if (!validateDate(document.ManCountFrm1.datebox1.value))
            {
                    alert("Start date error: Please select a date in dd/mm/yyyy format");
                    document.ManCountFrm1.datebox1.focus();
                    return false;
            }

            document.ManCountFrm1.submit();
        }else if (document.getElementById('rdBtn2').checked == true){
            document.ManCountFrm2.submit();
        }else if (document.getElementById('rdBtn3').checked == true){
            document.ManCountFrm3.submit();
        }
            
        return true;	
    }
    </script>


<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body>
    <div align="center">

        <br>
        <p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Adhoc Survey Manual Count</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select the Survey Date / Assignment Number / Survey Location.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>


    <div align="center">
  <table border="1" width="60%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" height="30" bgcolor="#F2F2F2">

      <tr>
            <td width="120" align="left"  height="30">
                <b><font size="2" face="Bookman Old Style" color="#2e4057">
                    <input type="radio" id="rdBtn1" value="1" name="SelOpt" checked>Survey Date
                </font></b>
            </td>
            <form name="ManCountFrm1" method="POST" action="<%=STATweb%>TM509_SearchBy.jsp<%= paramStr %>&SearchBy=Date" target="_self">
                <td width="70%" height="30">
                &nbsp;<input type="text" id="jDatepicker" name="datebox1" size="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"> </td>
            </form>
      </tr>
      <tr>
            <td width="120" align="left"  height="30">
                <b><font size="2" face="Bookman Old Style" color="#2e4057">
                    <input type="radio" id="rdBtn2" value="2" name="SelOpt">Assign. No.
                </font></b>
            </td>
	    <form name="ManCountFrm2" method="POST" action="<%=STATweb%>TM509_SearchBy.jsp<%= paramStr %>&SearchBy=AssNo" target="_self">
                <td width="70%" bgcolor="#F2F2F2" height="30">
                &nbsp;<input type="text" name="SelAssNo" size="10"></td>
            </form>
      </tr>
      <tr>
            <td width="140" align="left"  height="30">
                <b><font size="2" face="Bookman Old Style" color="#2e4057">
                    <input type="radio" id="rdBtn3" value="3" name="SelOpt" width="60">Survey Location
                </font></b>
            </td>
            <form name="ManCountFrm3" method="POST" action="<%=STATweb%>TM509_SearchBy.jsp<%= paramStr %>&SearchBy=Loc" target="_self">
                <td width="70%" bgcolor="#F2F2F2" height="30">   
                    &nbsp;<input type="text" name="SelLoc" size="70"></td>
            </form>
      </tr>
    </table>
        
        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="validateForm();">
        </p>
        
  </div>
        
</body>

</html>

