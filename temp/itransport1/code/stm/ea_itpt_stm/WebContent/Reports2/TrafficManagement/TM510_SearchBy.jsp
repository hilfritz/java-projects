
<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>TRAFFIC MANAGEMENT - Automatic Traffic Data Collection Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics2.jsp"%>
    </head>

    <script language="javascript">
 	function validateForm(form,button)        {
           
	     disableButtonForDownload(button);
            form.submit();

            return true;	
        }
        function checkLocationOptions()
        {
                var selRecord = document.getElementById('SelRecord');

                if( selRecord.options[0] == null)
                {
                        document.location="<%=TrafficManagementDir%>TM510_AutoCountCfg.jsp<%= paramStr %>";
                        alert('No data found, please enter another query');
                }
        }
    </script>

<% 
SimpleDateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
java.sql.Date date1=null;
java.sql.Date date2=null;
%> 
<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

<body>
<%
    String searchby = request.getParameter("SearchBy");	// Date, AssNo, Loc
    String svdate="", svloc="", siteid="";
    String svdate2="";
    String upperLoc="", startRec="";
    String sql="", strsel="";

    if(searchby.equals("Date")){
            svdate = request.getParameter("datebox1");
            strsel = "Select Start Record Time ** Site_ID ** Survey Location";

    }
    else if(searchby.equals("Loc")){ 
            svdate = request.getParameter("datebox2");
            svdate2 = request.getParameter("datebox3");
if("dd/mm/yyyy".equals(svdate)) svdate ="";
if("dd/mm/yyyy".equals(svdate2)) svdate2 ="";

            svloc = request.getParameter("SelLoc");
            upperLoc = svloc.toUpperCase();
            strsel = "Select SiteID ** Survey Location ** Start Record Time";

    }
%>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Automatic Traffic Data Collection</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select the Survey Date - Time / Survey Location.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
                <p><b><font size = "2" face="Arial" color="#FF0000">By
                <%
                        if(searchby.equals("Date"))			out.println("Date : " + svdate);
                        else if(searchby.equals("Loc"))		{out.println("Location : " + svloc +"<br>");} //out.println("From "+svdate+" To "+svdate2);}
                %>
                </font></b>
            <br>

        <form name="AutoCountCfgFrm" method="POST" action="<%=TrafficManagementDir%>RepGenTrafficManagement.jsp?Sel=10" target="_self">

        <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">
            <tr>
            <td width="70%" align="center"  height="20"><b><font color="#2e4057" face="Bookman Old Style" size="2"><%=strsel%></font></b></td>
            <td width="30%" align="center"  height="20"><b><font color="#2e4057" face="Bookman Old Style" size="2">Report
                Type</font></b></td>
            </tr>
            <tr>
            <td width="70%" align="center"><select size="1" name="SelRecord">
                <%
                        sql = "SELECT Distinct STARTREC, LOCATION, SITE_ID FROM dbo.TM_SURVEY_CLASS where ";
                        if(searchby.equals("Date")){
                                sql = sql.concat("to_date(STARTREC,'hh24:mi dd/mm/yy') like to_date('"); //Fixes
                                sql = sql.concat(svdate);
                                sql = sql.concat("','dd/mm/yyyy')");
                        }
                        else if(searchby.equals("Loc")){
                                if ((svdate == null || ("").equals(svdate)) && 
                                        (svdate2== null || ("").equals(svdate2)) ){
                                    sql = sql.concat(" upper(LOCATION) like upper('%");
                                    if(svloc != null)
                                        sql = sql.concat(upperLoc);
                                    sql = sql.concat("%')");
                                }else{

                                    sql = sql.concat("to_date(STARTREC,'hh24:mi dd/mm/yy') >= to_date('");
                                    sql = sql.concat(svdate);	 
                                    sql = sql.concat("','dd/mm/yyyy') and to_date(STARTREC,'hh24:mi dd/mm/yy') < to_date('");
                                    sql = sql.concat(svdate2);
                                    sql = sql.concat("','dd/mm/yyyy') + 1 and upper(LOCATION) like upper('%");	 
                                    if(svloc != null)
                                            sql = sql.concat(upperLoc);
                                    sql = sql.concat("%')");
                                }
                        }

                        MYdboBean.setSQLQuery(sql);
                        try{
                                MYdboBean.makeConnection();												
                                if(MYdboBean.checkStatement()){											
                                        if(MYdboBean.RunQuery()){											
                                                while(MYdboBean.getNextRec()){	
                                                        startRec	= MYdboBean.getStrColumn("STARTREC");
                                                        svloc		= MYdboBean.getStrColumn("LOCATION");
                                                        siteid		= MYdboBean.getStrColumn("SITE_ID");
                                                        if(searchby.equals("Date")){
                                                                %>
                                                                <option value="<%=startRec%>-<%=siteid%>"><%=startRec%>**<%=siteid%>**<%=svloc%></option>
                                                                <%
                                                        }
                                                        else if(searchby.equals("Loc")){
                                                                %>
                                                                <option value="<%=startRec%>-<%=siteid%>"><%=siteid%>**<%=svloc%>**<%=startRec%></option>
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
                        %>
                     <script>checkLocationOptions()</script>    		
                </select></td>
            <td width="30%" align="center"  height="30"><input type="radio" value="Class" name="RepType" checked>
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Class</b></font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <input type="radio" value="Speed" name="RepType">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Speed</b></font></td>
            </tr>
		<input type="hidden" name="token" value="">
        </table>

            <p align="center">
                <input type="submit" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(AutoCountCfgFrm,this.id);">
                <input type="button" value="Return" id="jButton2" tabindex="3" name="B1" onClick="javascript:history.back()">
            </p>

        </form>
                
        </div>
                        
    </div>

</body>

</html>

