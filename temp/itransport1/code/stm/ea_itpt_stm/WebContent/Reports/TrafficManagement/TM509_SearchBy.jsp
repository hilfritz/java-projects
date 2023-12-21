
<%@ include file="../../websession.jsp"%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <%@ include file="../../webspecifics.jsp"%>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <title>TRAFFIC MANAGEMENT - Adhoc Survey Manual Count</title>
    </head>

    <script language="javascript">
    function checkLocOptions()
    {
            var selRecord = document.getElementById('Filename');

            if( selRecord.options[0] == null)
            {
            document.location="<%=TrafficManagementDir%>TM509_ManualCountCfg.jsp<%= paramStr %>";
            alert('Select another location, no surveys conducted at selected location');
            }
    }

    function checkAssnoOptions()
    {
            var selRecord = document.getElementById('Filename');
            if( selRecord.options[0] == null)
            {
            document.location="<%=TrafficManagementDir%>TM509_ManualCountCfg.jsp<%= paramStr %>";
            alert('Select another assignment, no surveys conducted for selected assignment');
            }
    }

    function checkDateOptions()
    {
            var selRecord = document.getElementById('Filename');

            if( selRecord.options[0] == null)
            {
            document.location="<%=TrafficManagementDir%>TM509_ManualCountCfg.jsp<%= paramStr %>";
            alert('Select another date, no surveys conducted on selected date');
            }
    }
    function validateForm(form,button)
        {
	    disableButtonForDownload(button);      

            form.submit();
            return true;	
        }
    </script>


<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

<body>
<%
		String searchby = request.getParameter("SearchBy");	// Date, AssNo, Loc
		String assNo="", svdate="", svloc="";
		String fname="";
		String upperLoc="";
		String sql="";
		String strsel="";

		if(searchby.equals("Date")){
			svdate = request.getParameter("datebox1");
			if(svdate == null || svdate.equals("dd/mm/yyyy")){
			%>
				<script>alert('Date error: Please select a date')</script>
			<%		
			}
			strsel = "Select Assignment No. ** Survey Location";
		}
		else if(searchby.equals("AssNo")){
			assNo = request.getParameter("SelAssNo");
                        
			strsel = "Select Survey Date ** Survey Location";
		}
		else if(searchby.equals("Loc")){
			svloc = request.getParameter("SelLoc");
			upperLoc = svloc.toUpperCase();
			strsel = "Select Survey Location ** Assignment No. ** Survey Date";
		}
%>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Adhoc Survey Manual Count</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select the Survey Date / Assignment Number / Survey Location</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
                <p><b><font size = "2" face="Arial" color="#FF0000">By
                <%
                        if(searchby.equals("Date"))			out.println("Date : " + svdate);
                        else if(searchby.equals("AssNo"))	out.println("Assign. No. : " + assNo);
                        else if(searchby.equals("Loc"))		out.println("Location : " + svloc);
                %>
                </font></b>
            <br>

            <form name="ManCountCfgFrm" method="POST" action="<%=TrafficManagementDir%>RepGenTrafficManagement.jsp?Sel=9" target="_self">
            <table border="1" style="border-style:1px ridge GRAY" cellpadding="0" cellspacing="0" width="80%" >
                <tr>
                <td width="100%" align="center" height="20"><b>
                    <font size="2" face="Bookman Old Style" color="#2e4057"><%=strsel%></font></b></td>
                </tr>
                <tr>
                <td width="100%" align="center" height="30"><select size="1" name="Filename">
                    <%
                            sql = "SELECT FILE_NAME, ASSIGN_NO, SURVEY_LOC,  to_char(SURVEY_DATE, 'DD/MM/YYYY') SURVEY_DATE1 FROM dbo.TM_MANUAL_COUNT where ";
                            if(searchby.equals("Date")){

                                    sql = sql.concat("to_char(SURVEY_DATE, 'DD/MM/YYYY') = '");
                                    sql = sql.concat(svdate);
                                    sql = sql.concat("'");
                            }
                            else if(searchby.equals("AssNo")){
                                    sql = sql.concat("ASSIGN_NO like '%");
                                    sql = sql.concat(assNo);
                                    sql = sql.concat("%'");
                            }
                            else if(searchby.equals("Loc")){

                                    sql = sql.concat("upper(SURVEY_LOC) like '%");	//where SURVEY_LOC like '%Eunos%'
                                    if(svloc != null)
                                            sql = sql.concat(upperLoc);
                                    sql = sql.concat("%'");
                            }

                            MYdboBean.setSQLQuery(sql);
                            try{
                                    MYdboBean.makeConnection();												
                                    if(MYdboBean.checkStatement()){											
                                            if(MYdboBean.RunQuery()){											
                                                    while(MYdboBean.getNextRec()){	
                                                            fname	= MYdboBean.getStrColumn("FILE_NAME");
                                                            if(searchby.equals("Date")){
                                                                    assNo	= MYdboBean.getStrColumn("ASSIGN_NO");
                                                                    svloc	= MYdboBean.getStrColumn("SURVEY_LOC");
                                                                    %>
                                                                    <option value="<%=fname%>"><%=assNo%>**<%=svloc%></option>
                                                                    <%
                                                            }
                                                            else if(searchby.equals("AssNo")){
                                                                    svdate	= MYdboBean.getStrColumn("SURVEY_DATE1");
                                                                    svloc	= MYdboBean.getStrColumn("SURVEY_LOC");
                                                                    %>
                                                                    <option value="<%=fname%>"><%=svdate%>**<%=svloc%></option>
                                                                    <%
                                                            }
                                                            else if(searchby.equals("Loc")){
                                                                    assNo	= MYdboBean.getStrColumn("ASSIGN_NO");
                                                                    svdate	= MYdboBean.getStrColumn("SURVEY_DATE1");
                                                                    svloc	= MYdboBean.getStrColumn("SURVEY_LOC");	
                                                                    %>
                                                                    <option value="<%=fname%>"><%=svloc%>**<%=assNo%>**<%=svdate%></option>
                                                                    <%
                                                            }						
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
                            if(searchby != null && searchby.equals("Date")){ %>
                            <script> checkDateOptions()</script>
                        <%} else if(searchby != null && searchby.equals("Loc")){ %>
                            <script> checkLocOptions()</script>
                        <%} else if(searchby != null && searchby.equals("AssNo")){ %>
                            <script> checkAssnoOptions()</script>
                        <%}%>	
                    </select></td>
                </tr>

            </table>

                <p align="center">
                    <input type="submit" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(ManCountCfgFrm,this.id);">
                    <input type="button" value="Return" id="jButton2" tabindex="3" name="B1" onClick="javascript:history.back()">
                </p>
		<input type="hidden" name="token" value="">
            </form>

        </div>
                
    </div>
</body>

</html>

