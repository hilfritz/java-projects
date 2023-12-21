<%@ page language="java" import="java.util.Calendar, 
                                 java.util.Date,
								 java.text.SimpleDateFormat,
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
    function popMsg(Msg){
            alert(Msg);
    }
    function checkLocationOptions()
    {
            var selRecord = document.getElementById('SelRecord');

            if( selRecord.options[0] == null)
            {
                    document.location="<%=STATweb%>TM510_AutoCountCfg.jsp<%= paramStr %>";
                    alert('No data found, please enter another query');
            }
    }
    </script>

<% 
SimpleDateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
Date date1=null;
Date date2=null;
%> 
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body>
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TM")||deptId.equals("RDSEU")||deptId.equals("STAT")){*/
		String searchby = request.getParameter("SearchBy");	// Date, AssNo, Loc
		String svdate="", svloc="", siteid="";
		String svdate2="";
		String upperLoc="", startRec="";
		String sql="", strsel="";
		String temp="";
		String temp2="";

		if(searchby.equals("Date")){
			temp = request.getParameter("datebox1");
			try{
				date1 = (Date)formatter.parse(temp);
			}
			catch(Exception e)
			{
			 out.println(e.getMessage());
			}			
			formatter = new SimpleDateFormat("dd/mm/yy");
			svdate = formatter.format(date1);
			strsel = "Select Start Record Time ** Site_ID ** Survey Location";
			
		}
		else if(searchby.equals("Loc")){ 
			temp = request.getParameter("datebox2");
			temp2 = request.getParameter("datebox3");
			try{
				date1 = (Date)formatter.parse(temp);
				date2 = (Date)formatter.parse(temp2);
                                formatter = new SimpleDateFormat("dd/mm/yyyy");
                                svdate = formatter.format(date1);
                                svdate2 = formatter.format(date2);
			}
			catch(Exception e)
			{
			 //out.println(e.getMessage());
                            svdate = "";
                            svdate2 = "";
			}
			
			svloc = request.getParameter("SelLoc");
			upperLoc = svloc.toUpperCase();
			strsel = "Select SiteID ** Survey Location ** Start Record Time";
			
		}
%>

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
            <p><b><font size = "2" face="Arial" color="#FF0000">By
            <%
                    if(searchby.equals("Date"))			out.println("Date : " + svdate);
                    else if(searchby.equals("Loc"))		{out.println("Location : " + svloc +"<br>");} //out.println("From "+svdate+" To "+svdate2);}
            %>
            </font></b>
        <br>
    </div>

<div align="center">
  <form name="AutoCountCfgFrm" method="POST" action="<%=STATweb%>DispatchTML2.jsp?Sel=10" target="_self">
      
  <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY">
    <tr>
      <td width="80%" bgcolor="#2e4057" align="center"  height="20"><b><font color="#FFFFFF" face="Bookman Old Style" size="2"><%=strsel%></font></b></td>
      <td width="20%" bgcolor="#2e4057" align="center"  height="20"><b><font color="#FFFFFF" face="Bookman Old Style" size="2">Report
        Type</font></b></td>
    </tr>
    <tr>
      <td width="80%" align="center" bgcolor="#F2F2F2"><select size="1" name="SelRecord">
	  <%
		sql = "SELECT Distinct STARTREC, LOCATION, SITE_ID FROM dbo.TM_SURVEY_CLASS where ";
		if(searchby.equals("Date")){
			sql = sql.concat("STARTREC like '%");
			sql = sql.concat(svdate);
			sql = sql.concat("%'");
		}
		else if(searchby.equals("Loc")){
                        if ((svdate.toString().equals(null) || svdate.toString().equals("")) && 
                                (svdate2.toString().equals(null) || svdate2.toString().equals("")) ){
                            sql = sql.concat(" upper(LOCATION) like upper('%");
                            if(svloc != null)
				sql = sql.concat(upperLoc);
                            sql = sql.concat("%')");
                        }else{
                            sql = sql.concat("to_date(STARTREC,'hh24:mi dd/mm/yy') >= to_date('");
                            sql = sql.concat(svdate);	 
                            sql = sql.concat("','dd/mm/yyyy') and to_date(STARTREC,'hh24:mi dd/mm/yy') < to_date('");
                            sql = sql.concat(svdate2);
                            sql = sql.concat("','dd/mm/yyyy') + 1 and upper(LOCATION) like '%");	 
                            if(svloc != null)
                                    sql = sql.concat(upperLoc);
                            sql = sql.concat("%'");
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
				%>
				<script>popMsg('Access database error!!')</script>
				<%
		}
		MYdboBean.takeDown();
		%>
		<script>checkLocationOptions()</script>		
        </select></td>
      <td width="20%" align="center" bgcolor="#F2F2F2"  height="30"><input type="radio" value="Class" name="RepType" checked>
		<font face="Bookman Old Style" size="2" color="#2e4057"><b>Class</b></font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <input type="radio" value="Speed" name="RepType">
		<font face="Bookman Old Style" size="2" color="#2e4057"><b>Speed</b></font></td>
    </tr>

  </table>
                
    <p align="center">
        <input type="submit" value="Submit" id="jButton" tabindex="3" name="B1">
        <input type="button" value="Return" id="jButton2" tabindex="3" name="B1" onClick="javascript:history.back()">
    </p>
    
  </form>
                
</div>

</body>

</html>

