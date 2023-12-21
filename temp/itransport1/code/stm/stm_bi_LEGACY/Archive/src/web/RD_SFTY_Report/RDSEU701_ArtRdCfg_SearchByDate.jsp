<%@ page language="java" import="java.util.Calendar, 
                                 java.text.DateFormat,
								 java.text.SimpleDateFormat,
								 java.util.Date,
								 java.text.ParseException,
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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), null, rptType, true))
     return;
%>
<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety Eng - Arterial Road Counting Station Report</title>
        <%@ include file="../webaddress.jsp"%>
        <link type="text/css" href="../css/jspPages.css" rel="Stylesheet"/>
    </head>

    <script language="javascript">
    function popErrMsg(msg)
    {
            alert(msg);	
            document.location="<%=D00003rs%>RDSEU701_ArtRdCfg.jsp<%= paramStr %>";	

    }

    function checkDateOptions()
    {
            var selRecord = document.getElementById('SelRecord');
            if( selRecord.options[0] == null)
            {
            document.location="<%=D00003rs%>RDSEU701_ArtRdCfg.jsp<%= paramStr %>";
            popErrMsg('Select another date, no surveys conducted on selected date');
            }
    }

    function validateForm(form){
        if ((form.SelRecord.value == null)||(form.SelRecord.value == "")){
            alert('Cannot generate data. No record found. Try again.');
            form.SelRecord.focus();
            return false;
        }
        return true;
    }
    </script>


<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>


<body>
<%
		String searchby = request.getParameter("SearchBy");	// Date, AssNo, Loc
		String svdate="", svloc="", svSite="", siteid="";
		String upperLoc="", upperSite="", startRec="";
		String sql="", strsel="";
		String temp="";
		int dataErr = 0;
		DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
		Date date1;
		
		temp = request.getParameter("datebox1");		
		
		try {
			date1 = (Date)formatter.parse(temp );
			} catch (ParseException e) {
				dataErr = 1;
			%>
				<script>popErrMsg('Date error: Please select a date')</script>
			<%
			}
			
		svdate = temp.substring(0, 6);
		svdate = svdate.concat(temp.substring(8,10));
		strsel = "Select Start Record Time, Site_ID and Survey Location";
%>

    <div id="head1" align="center">
        <br>
        <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Arterial Road Counting Station Report (Query By Site Date)</font></b></p>

        <br>
        <table border="0" cellpadding="0" cellspacing="0" >

        <tr>

            <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a survey record.</li></font>
                    <ul>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Note: Survey is according to Date and Time, Site ID and Survey Location.</li></font>
                    </ul>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                </ol>
            </td>

        </tr>

        </table>

        <br>

        <b><font size = "2" face="Arial" color="#2e4057">Searched 
        <%
                out.println("Date : " + svdate);
        %>
        </font></b><br><br>

    </div>


<div align="center">
  <center>
  <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU2.jsp?Sel=1" target="_self">
  
  <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">
  
    <tr>
      <td width="100%"align="center"  height="20"><b>
	  <font color="#2e4057" face="Bookman Old Style" size="2"><%=strsel%></font></b>&nbsp;</td>
    </tr>
    
    <tr>
      <td width="100%" align="center"  height="30"><select size="1" name="SelRecord">
	  <%
		sql = "SELECT Distinct STARTREC, LOCATION, SITE_ID FROM dbo.TM_SURVEY_CLASS where ";
		sql = sql.concat("STARTREC like '%");
		sql = sql.concat(svdate);
		sql = sql.concat("%'");
		
		MYdboBean.setSQLQuery(sql);
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){	
						startRec	= MYdboBean.getStrColumn("STARTREC");
						svloc		= MYdboBean.getStrColumn("LOCATION");
						siteid		= MYdboBean.getStrColumn("SITE_ID");
						%>
						<option value="<%=startRec%>-<%=siteid%>"><%=startRec%>&nbsp;|&nbsp;<%=siteid%>&nbsp;|&nbsp;<%=svloc%></option>
						<%							
					}
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
				%>
				<script>popMsg('Access database error!!')</script>
				<%
		}
		MYdboBean.takeDown();						
					
		%>
		<script> checkDateOptions()</script>	
        </select></td>   
    </tr>

  </table>
                
    <p align="center">
        <input type="submit" value="Submit" name="B1" id="jButton" tabindex="3" onClick="return validateForm(document.CtStnCfgFrm);">
        <input type="button" value="Return" id="jButton2" name="B2" onClick="javascript:history.back()">
    </p>
        
    <input type="hidden" name="SelRoadType" value="2">
    <input type="hidden" name="RSelDate" value="0">
    
  </form>
                
  </center>
</div>

</body>

</html>
