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

<%!
    String setPageType = "";

    SimpleDateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");

    String startDate="", endDate="", getLocation="", getSite="";
    
    String strMessage = "Select SiteID, Survey Location and Start Record Time";
    
    /* Formulate the database query */
    String getQueryCommand(String getLoc, String getStartDate, String getEndDate, String getQueryType){
        
        String strQuery = "";
        
        if ((getStartDate.equals("") || getStartDate.equals(null)) && (getEndDate.equals("") || getEndDate.equals(null) )){
            strQuery = getQueryCommand(getLoc, getQueryType);
        }else if(getLoc.equals("") || getLoc.equals(null)){
            strQuery = getDateQueryCommand(getStartDate, getEndDate);
        }else{        
            strQuery = "SELECT Distinct STARTREC, LOCATION, SITE_ID FROM dbo.TM_SURVEY_CLASS where " +
                            "to_date(STARTREC,'hh24:mi dd/mm/yy') >= to_date('" + getStartDate + 
                            "','dd/mm/yyyy') and to_date(STARTREC,'hh24:mi dd/mm/yy') < to_date('" + getEndDate +
                            "','dd/mm/yyyy') + 1 and upper(" + getQueryType + ") like '%" + getLoc.toUpperCase() + 
                            "%' order by site_id,to_date(startrec,'hh24:mi dd/mm/yy'),location ";
        }
        
        return strQuery;
    }
    
    String getQueryCommand(String getLoc, String getQueryType){
        
        String strQuery = "SELECT Distinct STARTREC, LOCATION, SITE_ID FROM dbo.TM_SURVEY_CLASS where " +
                          " upper(" + getQueryType + ") like '%" + getLoc.toUpperCase() + 
                          "%' order by site_id,to_date(startrec,'hh24:mi dd/mm/yy'),location ";

        return strQuery;
        
    }
    
    String getDateQueryCommand(String getStartDate, String getEndDate){
        
        String strQuery = "SELECT Distinct STARTREC, LOCATION, SITE_ID FROM dbo.TM_SURVEY_CLASS where " +
                            "to_date(STARTREC,'hh24:mi dd/mm/yy') >= to_date('" + getStartDate + 
                           "','dd/mm/yyyy') and to_date(STARTREC,'hh24:mi dd/mm/yy') < to_date('" + getEndDate +
                           "','dd/mm/yyyy') + 1 order by site_id,to_date(startrec,'hh24:mi dd/mm/yy'),location ";

        return strQuery;
        
    }
    
    
    /* Convert Date to String */
    String convertToDate(Date setDateFormat){
        try{
            SimpleDateFormat tmpFormatStyle = new SimpleDateFormat("dd/mm/yyyy");
            return (tmpFormatStyle.format(setDateFormat));
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return "";
    }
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
        function checkRadioSelected(){
            if (document.CtStnCfgFrm.RSelDate[1].checked == true){
                document.CtStnCfgFrm.datebox1.disabled = false;
                document.CtStnCfgFrm.datebox2.disabled = false;
            }else{
                document.CtStnCfgFrm.datebox1.disabled = true;
                document.CtStnCfgFrm.datebox2.disabled = true;
            }
        }
            
        function popMsg(Msg){
                alert(Msg);
                top.document.location = "<%=STATweb%>Template.html";
        }

        function popDisable(){
                alert('Please use the date icon to select a date');
        }

        function popErrMsg(msg)
        {
                alert(msg);	
        }

        function checkLocationOptions()
        {
            var selRecord = document.getElementById('SelRecord');

            if( selRecord.options[0] == null)
            {
                document.location="<%=D00003rs%>RDSEU701_ArtRdCfg.jsp";
                popErrMsg('Select another location and date, no surveys conducted on selected location and date');
            }
        }

        function checkSiteOptions()
        {
            var selRecord = document.getElementById('SelRecord');
            
            if( selRecord.options[0] == null)
            {
                document.location="<%=D00003rs%>RDSEU701_ArtRdCfg.jsp";
                popErrMsg('Select another site and date, no surveys conducted on selected site and date');
            }
        }


        function validateDate(input){

            var validformat=/^\d{2}\/\d{2}\/\d{4}$/; 

            var dateval = input;

            if (!validformat.test(dateval))
                return false;
            else
            { 
                //Detailed check for valid date ranges
                var dayfield=dateval.split("/")[0];
                var monthfield=dateval.split("/")[1];
                var yearfield=dateval.split("/")[2];
                var dayobj = new Date(yearfield, monthfield-1, dayfield);

                if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield)){
                    return false;
                }else{
                    return true;
                }
            }

            return false;
        }


        function validateForm(form){

            if ((form.SelRecord.value == null)||(form.SelRecord.value == "")){
                    alert('Cannot generate data. No record found. Try again.');
                    form.SelRecord.focus();
                    return false;
            }

            if (form.RSelDate[1].checked == true){

                if (!validateDate(form.datebox1.value))
                {
                    alert('Start date error: Please select a date in dd/mm/yyyy format.\n');
                    form.datebox1.focus();
                    return false;
                }

                if (!validateDate(form.datebox2.value))
                {
                    alert('End date error: Please select a date in dd/mm/yyyy format.\n');
                    form.datebox2.focus();
                    return false;
                }
            }

            //form.submit();
            return true;

        } 

        </script>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>

<body>
    
    <div id="head1" align="center">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("RDSEU")||deptId.equals("STAT")){*/
		String searchby = request.getParameter("SearchBy");	// Date, AssNo, Loc
		String sql="";
		
		if(searchby != null && searchby.equals("Loc")){
                    
                    try{
                        startDate = convertToDate((Date)formatter.parse(request.getParameter("datebox2")));
                        endDate = convertToDate((Date)formatter.parse(request.getParameter("datebox3")));       
                    }catch(Exception ex){
                        startDate = "";
                        endDate = "";
                    }
                    
                    getLocation = request.getParameter("SelLoc");
                    
                    setPageType = "Query By Site Location";
                            
		}else if(searchby != null && searchby.equals("Site")){
                    
                    try{
                        startDate = convertToDate((Date)formatter.parse(request.getParameter("datebox4")));
                        endDate = convertToDate((Date)formatter.parse(request.getParameter("datebox5")));       
                    }catch(Exception ex){
                        startDate = "";
                        endDate = "";
                    }
                    
                    getSite = request.getParameter("SelSite");
                    
                    setPageType = "Query By Site ID";
                    
		}

%>

        <br>
        <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Arterial Road Counting Station Report (<%=setPageType%>)</font></b></p>

        <br>
        <table border="0" cellpadding="0" cellspacing="0" >

        <tr>

            <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a survey record.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Choose either Single Date (Default) or set starting date and end date (Maximum of 1 month). </li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                </ol>
            </td>

        </tr>

        </table>

        <br>

        <b><font size = "2" face="Arial" color="#2e4057">Searched 
        <%
                if(searchby != null && searchby.equals("Loc"))			out.println("Location : " + getLocation);
                else if(searchby != null && searchby.equals("Site"))		out.println("Site : " + getSite);

        %>
        </font></b><br><br>

    </div>
  
<div align="center">
  <center>
  <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU2.jsp?Sel=1" target="_self">
  
  <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">
      <tr>
      <td width="100%" colspan="2" align="center"  height="20"><b>
	  <font color="#2e4057" face="Bookman Old Style" size="2"><%=strMessage%></font></b>&nbsp;</td>
    </tr>
    <tr>
    
      <td width="100%" align="center" colspan="2"  height="30">

       <select size="1" name="SelRecord">
	  <%

        if(searchby != null && searchby.equals("Loc")){
            sql = getQueryCommand(getLocation, startDate, endDate, "LOCATION");
        }
        else if(searchby != null && searchby.equals("Site")){
            sql = getQueryCommand(getSite, startDate, endDate, "SITE_ID");
        }
		
        MYdboBean.setSQLQuery(sql);
        try{
            MYdboBean.makeConnection();												
            if(MYdboBean.checkStatement()){											
                if(MYdboBean.RunQuery()){											
                    while(MYdboBean.getNextRec()){	
                        if(searchby != null && (searchby.equals("Loc") || searchby.equals("Site"))){
                                %>
                                <option value="<%=MYdboBean.getStrColumn("STARTREC")%>-<%=MYdboBean.getStrColumn("SITE_ID")%>">
                                    <%=MYdboBean.getStrColumn("SITE_ID")%>&nbsp;|&nbsp;
                                    <%=MYdboBean.getStrColumn("LOCATION")%>&nbsp;|&nbsp;
                                    <%=MYdboBean.getStrColumn("STARTREC")%>
                                </option>
                                <%
                        }											
                    }
                }
            }
        }catch(Exception e){
                MYdboBean.takeDown();
				%>
				<script>popMsg('Error 10101: DB TM_SURVEY_CLASS Query Error')</script>
				<%
		}
		MYdboBean.takeDown();						
					
		if(searchby != null && searchby.equals("Loc")){ 
        %>
<script> checkLocationOptions()</script>
<%} else if(searchby != null && searchby.equals("Site")){ %>
<script> checkSiteOptions()</script>
<%}%>
        </select></td>
        
    </tr>
  
    <tr>
      <td width="50%" align="center"  height="30"><font face="Bookman Old Style" size="2" color="#2e4057"><b>
      <input type="radio" value="0" checked name="RSelDate" onclick="checkRadioSelected()">Single Date Selection</b></font> </td>
   
      <td width="50%"  height="30" align="center">
      <b><font face="Bookman Old Style" size="2" color="#2e4057">
      <input width="10" type="radio" value="1" name="RSelDate" onclick="checkRadioSelected()"></font> &nbsp;&nbsp;&nbsp; </b>       
      <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>

        <input type="text" name="datebox1" id="jDatepicker" size="10" maxlength="10" value="<%=startDate%>" 
               onchange="diffStartDate(dateStartInMonths(datebox1.value),datebox1.value,datebox2.value, document.CtStnCfgFrm.datebox1,'a month')" disabled>
                                     
      <b> <font face="Bookman Old Style" size="2" color="#2e4057"> &nbsp;&nbsp;To </font>&nbsp;</b>              
        <input type="text" name="datebox2" id="jDatepicker2" size="10" maxlength="10" value="<%=endDate%>" 
               onchange="diffEndDate(dateEndInMonths(datebox1.value),datebox1.value,datebox2.value, document.CtStnCfgFrm.datebox2,'a month')" disabled>
                        
      </td>
  
    </tr>
    
  </table>
  <input type="hidden" name="SelRoadType" value="2">
  
    <p align="center">
        <input type="submit" value="Submit" name="B1" id="jButton" tabindex="3" onClick="return validateForm(document.CtStnCfgFrm);">
        <input type="button" value="Return" id="jButton4" tabindex="3" name="B1" onClick="javascript:history.back()">
    </p>

  </form>
  </center>
</div>

</body>

</html>
