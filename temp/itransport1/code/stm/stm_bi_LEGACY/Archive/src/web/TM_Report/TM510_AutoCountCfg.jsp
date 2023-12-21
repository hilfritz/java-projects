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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-004", rptType, true))
      return;
%>
<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>TRAFFIC MANAGEMENT - Automatic Traffic Data Collection Report</title>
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
            if (!validateDate(document.AutoCountFrm1.datebox1.value))
            {
                    alert("Date error: Please select a date in dd/mm/yyyy format");
                    form.datebox1.focus();
                    return false;
            }
            
           document.AutoCountFrm1.submit();
            
        }if (document.getElementById('rdBtn2').checked == true){
            
            if (!(document.AutoCountFrm12.datebox2.value == "" || document.AutoCountFrm12.datebox2.value == "dd/mm/yyyy")){
                if (!validateDate(document.AutoCountFrm12.datebox2.value))
                {
                        alert("Start date error: Please select a date in dd/mm/yyyy format");
                        document.AutoCountFrm12.datebox2.focus();
                        return false;
                }
            }

            if (!(document.AutoCountFrm12.datebox3.value == "" || document.AutoCountFrm12.datebox3.value == "dd/mm/yyyy")){
                if (!validateDate(document.AutoCountFrm12.datebox3.value))
                {
                        alert("End date error: Please select a date in dd/mm/yyyy format");
                        document.AutoCountFrm12.datebox3.focus();
                        return false;
                }  
            }
            
            document.AutoCountFrm12.submit();
        }
            
        return true;
    }

    </script>


<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>


<body>

    <div align="center">

        <br>
        <p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Automatic Traffic Data Collection</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select the Survey Date - Time / Survey Location.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>

    <div align="center">
        <table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

        <tr>
            <td width="120" align="left"  height="30">
                <b><font size="2" face="Bookman Old Style" color="#2e4057">
                    <input type="radio" id="rdBtn1" value="1" name="SelOpt" checked>Survey Date
                </font></b>
            </td>
            <form name="AutoCountFrm1" method="POST" action="<%=STATweb%>TM510_SearchBy.jsp<%= paramStr %>&SearchBy=Date" target="_self">
                <td width="650" bgcolor="#F2F2F2" colspan="2"  height="30">&nbsp;&nbsp;&nbsp;
                    <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" 
                        onFocus="if(this.value == this.defaultValue) this.value = ''">
                </td>
            </form>
        </tr>
        <tr>
            <td width="120" align="left"  height="30">
                <b><font size="2" face="Bookman Old Style" color="#2e4057">
                    <input type="radio" id="rdBtn2"  value="2" name="SelOpt">Survey Location
                </font></b>
            </td>
            <form name="AutoCountFrm12" method="POST" action="<%=STATweb%>TM510_SearchBy.jsp<%= paramStr %>&SearchBy=Loc" target="_self">

                <td width="300" bgcolor="#F2F2F2"  height="30">&nbsp;&nbsp;&nbsp;   <input type="text" name="SelLoc" size="40"></td>

                <td width="350" bgcolor="#F2F2F2"  height="30">&nbsp;&nbsp;&nbsp;<b><font size="2" face="Bookman Old Style" color="#2e4057">From</font></b>

                <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" 
                    onFocus="if(this.value == this.defaultValue) this.value = ''"> 

                        &nbsp;&nbsp;&nbsp;<b><font size="2" face="Bookman Old Style" color="#2e4057">To</font></b>
                <input type="text" id="jDatepicker3" name="datebox3" size="10" maxlength="10" value="dd/mm/yyyy" 
                    onFocus="if(this.value == this.defaultValue) this.value = ''">

                </td>
    
            </form>
        </tr>
        </table>
            
        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="validateForm();">
        </p>
        
    </div>

        
</body>

</html>

