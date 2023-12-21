<%-- 
    Document    : Arterial_Road_Counting_Station_Location.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    History     : 

    Date           User             Comments
    23.05.2012      HT          <UI-DB> Modified. Added for DB TIDM Switching
    29.05.2012      HT          <UI>  Added Note for the Average Data

--%>

<%@ include file="../../websession.jsp"%>


<%!
    String setPageType = "";

    SimpleDateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");

    String startDate="", endDate="", getLocation="", getSite="";
    
    String strMessage = "Select SiteID, Survey Location and Start Record Time";
    
    /* Formulate the database query */
    String getQueryCommand(String getLoc, String getStartDate, String getEndDate, String getQueryType){
        
        String strQuery = "";
        
        if ((getStartDate.equals("") || getStartDate.equals(null) || getStartDate.equals("dd/mm/yyyy")) && (getEndDate.equals("") || getEndDate.equals(null) || getEndDate.equals("dd/mm/yyyy") )){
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

%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety Eng - Arterial Road Counting Station Report</title>
        <link type="text/css" href="../../css/../jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics2.jsp"%>
    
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
        
        function checkLocationOptions()
        {
            var selRecord = document.getElementById('SelRecord');

            if( selRecord.options[0] == null )
            {
                alert('Select another location and date, no surveys conducted on selected location and date');
		  document.location="<%=RoadSafetyDir%>Arterial_Road_Counting_Station.jsp<%= paramStr %>";
            }
        }

        function checkSiteOptions()
        {
            var selRecord = document.getElementById('SelRecord');
            
            if( selRecord.options[0] == null)
            {
                document.location="<%=RoadSafetyDir%>Arterial_Road_Counting_Station_Location.jsp";
                alert('Select another site and date, no surveys conducted on selected site and date');
	         document.location="<%=RoadSafetyDir%>Arterial_Road_Counting_Station.jsp<%= paramStr %>";
            }
        }

        function validateForm(form,button){
        
            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();
            
            if ((form.SelRecord.value == null)||(form.SelRecord.value == "")){
                    alert('Cannot generate data. No record found. Try again.');
                    form.SelRecord.focus();
                    return false;
            }

            if (form.RSelDate[1].checked == true){

                if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
                {
                    alert('Start date error: Please select a date in dd/mm/yyyy format.\n');
                    form.datebox1.focus();
                    return false;
                }

                if (form.datebox2.value == "" || form.datebox2.value == "dd/mm/yyyy")
                {
                    alert('End date error: Please select a date in dd/mm/yyyy format.\n');
                    form.datebox2.focus();
                    return false;
                }
                
            }
			disableButtonForDownload(button);

            splitDt1 = form.datebox1.value.split("/");
            
            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.CtStnCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();
            
            return true;

        } 
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">

            <%

                String searchby = request.getParameter("SearchBy");	// Date, AssNo, Loc
                String sql="";

                if(searchby != null && searchby.equals("Loc")){

                    try{
                        startDate = request.getParameter("datebox2");
                        endDate = request.getParameter("datebox3");       
                    }catch(Exception ex){
                        startDate = "";
                        endDate = "";
                    }

                    getLocation = request.getParameter("SelLoc");

                    setPageType = "Query By Site Location";

                }else if(searchby != null && searchby.equals("Site")){

                    try{
                        startDate = request.getParameter("datebox4");
                        endDate = request.getParameter("datebox5");       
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
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font><br>
                        <ul>
                            <font face="Arial" size="2" color="#000000"><li><b>NOTE: </b>Average Data is based on the selected date range.</li></font>
                        </ul>
                    </ol>
                </td>

            </tr>

            </table>

            <br>

            <b><font size = "2" face="Arial" color="#2e4057">Searched 
            <%
                    if(searchby != null && searchby.equals("Loc")){
			out.println("Location : " + getLocation);
		       sql = getQueryCommand(getLocation, startDate, endDate, "LOCATION");

		      }else if(searchby != null && searchby.equals("Site")){
			out.println("Sites : " + getSite);
			sql = getQueryCommand(getSite, startDate, endDate, "SITE_ID");

		      }
				//out.println(sql);
            %>
            </font></b><br><br>

            <form name="CtStnCfgFrm" method="POST" action="<%=RoadSafetyDir%>RepGenRoadSafety.jsp?Sel=1" target="__self">

                <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">
                    
                    <tr>
                        <td width="100%" colspan="2" align="center"  height="20"><b>
                            <font color="#2e4057" face="Bookman Old Style" size="2"><%=strMessage%></font></b>&nbsp;
                        </td>
                    </tr>
                    
                    <tr>

                        <td width="100%" align="center" colspan="2"  height="30">

                        <select size="1" name="SelRecord">
                        <%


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
                                    e.printStackTrace();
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

                            <input type="text" name="datebox1" id="jDatepicker" size="10" maxlength="10" value="<%=startDate%>"  readonly="readonly" onclick="this.value=''" disabled>

                        <b> <font face="Bookman Old Style" size="2" color="#2e4057"> &nbsp;&nbsp;To </font>&nbsp;</b>              
                            <input type="text" name="datebox2" id="jDatepicker2" size="10" maxlength="10" value="<%=endDate%>"  readonly="readonly" onclick="this.value=''" disabled>

                        </td>

                    </tr>

                </table>

            <input type="hidden" name="SelRoadType" value="2">
            <input type="hidden" name="SetKey" value="">
			<input type="hidden" name="token" value="">
            
            <p align="center">
                <input type="button" value="Submit" name="B1" id="jButton" tabindex="3" onClick="return validateForm(document.CtStnCfgFrm,this.id);" style="font-size: 8pt">
                <input type="button" value="Return" id="jButton4" tabindex="3" name="B1" onClick="javascript:history.back()" style="font-size: 8pt">
            </p>

            </form>
                                
            </div>
                            
        </div>

    </body>

</html>
