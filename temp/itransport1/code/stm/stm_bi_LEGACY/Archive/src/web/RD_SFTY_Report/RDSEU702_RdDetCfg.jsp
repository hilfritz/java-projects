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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-004", rptType, true))
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety Eng - Road Detector Report</title>
<link type="text/css" href="../css/jspPages.css" rel="Stylesheet"/>
<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
function popDisable(){
	alert('Please use the date icon to select a date');
	//document.location = "<%=D00003rs%>RDSEU702_RdDetCfg.jsp";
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
function validateForm(form)
{
	if (!validateDate(form.datebox1.value))
	{
		alert("Date error: Please select a date in dd/mm/yyyy format");
		form.datebox1.focus();
		return false;
	}

	form.submit();

	return true;	
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>

<body>
<%
		String searchby = request.getParameter("SearchBy");	
		searchby = searchby == null ? "" : searchby;
		String junction=request.getParameter("junctiontxt");
		String locname="";		
		String sql="";
		if(junction==null){locname="";}
		else{locname=junction.toUpperCase();}

		if(searchby.equals("Name")){
		  sql="SELECT distinct a.SITE_ID, substr(b.LOC_DESC,1,70) LOC_DESC  FROM GIS_GLIDE_SITE a, GIS_INTERSECTION b WHERE a.node_id = b.node_id ";
		  sql=sql+" and upper(a.SITE_ID||b.loc_desc) like '%"; 
		  sql=sql+locname+"%' order by LOC_DESC";	
		}
		else if(searchby.equals("All")){ 
			sql=" SELECT a.SITE_ID, substr(b.LOC_DESC,1,70) LOC_DESC  FROM GIS_GLIDE_SITE a, GIS_INTERSECTION b WHERE a.node_id = b.node_id order by LOC_DESC";	
		}
%>

<div align="center">
    <br>
    <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY ENG - Road Detector Report</b></font></b></p>
    <br>
    <table>
        <tr>
            <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a Junction.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Choose date by clicking in the textbox.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                </ol>
            </td>
        </tr>
    </table>
    <br>
    <b><font face="Bookman Old Style" size="2" color="#000000">
    <%
            if(searchby.equals("Name"))			out.println("Searched Location: " + locname);
            else if(searchby.equals("All"))		{out.println("Searched All Location");}
    %>
    </font></b>
</div>
    
<br><br>
<div align="center">
  <center>
  <form name="RdDetCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU2.jsp?Sel=2" target="_self">

<table border="1" cellpadding="0" cellspacing="0" width="950" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

<tr>
      <td width="80%" height="20" align="center" >
        <b>
        <font face="Bookman Old Style" size="2" color="#2e4057">Select Junction</font></b>
      </td>
      <td width="20%" height="20" align="center">
        <b><font face="Bookman Old Style" size="2" color="#2e4057">Select Date </font> </b>
	  </td>
</tr>

 
<tr>
    <td width="80%" height="30" valign="middle" align="center" >

      <select size="1" name="SelJuncID">
      
		  <%	
			int i;
			String temp = "";
			String hr="", mi="";			
			String loc="";
			String locdec="";
			String siteid="";

			MYdboBean.setSQLQuery(sql);
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){	
							siteid = MYdboBean.getStrColumn("SITE_ID");
							loc = MYdboBean.getStrColumn("LOC_DESC");
								locdec = loc;
						%>									
							<option value="<%=siteid%>"><%=siteid%> - <%=locdec%></option>
						<%
						}
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
				<script>popMsg("error in access database")</script>
				<%
			}
			MYdboBean.takeDown();		
		%>
		
      </select>
 
    </td>
	<td width="20%" height="30" valign="middle" align="center">
      <input type="text" name="datebox1" id="jDatepicker" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''" >
      </td>
    </tr>

  </table>
                
    <p align="center">
    <input type="button" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(RdDetCfgFrm);">
    <input type="button" value="Return" id="jButton4" tabindex="3" name="B1" onClick="javascript:history.back()">
    </p>
    
  </form>
                
  </center>
</div>

<br>

</body>

</html>
