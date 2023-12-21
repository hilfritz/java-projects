<%@page import="java.util.Collections,
                java.util.List, 
                java.util.Iterator,
				java.util.ArrayList,
				itransport.stm.dao.entity.StatFunc,
				itransport.stm.dao.vo.StatUserVO,
				itransport.stm.constants.basecode.FunctionTypeCode,
				itransport.stm.utils.SessionUtil,
				org.apache.commons.lang.StringUtils" %>

<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
	 return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String reportTypeDesc = "";
%>
<html>
<head>
<title>Report Listing</title>
<link rel="stylesheet" href="css/stat.css" type="text/css">
<%@ include file="webaddress.jsp"%>

<script language="javascript">
function listReport()
{
	location.href='<%=STATweb%>ReportListing.jsp?rptType='+form.reportType.value;
	return true;
}
</script>
</head>

<body>
<div style="text-align: center;"><span style="font-family: Calibri;"></span>
<table border="0" cellspacing="0" cellpadding="0" width="100%" align="center">
<form name="form">
<tr>
  <td width="50%" align="right" valign="middle">
     Report type:&nbsp;&nbsp;
  </td>
  <td align="left" valign="middle">
   <select name="reportType" onChange="return listReport()">
   <option value="none">-- Please select --</option>
   <%
      List arrList = new ArrayList();
	  List reportList = sessionUtil.getFunctionType(FunctionTypeCode.REPORT.getKey());
	  if (!sessionUtil.checkIsSpecialUser()) 
      {
		  if (reportList != null && reportList.size() > 0)
		  {
			 for (Iterator itr = reportList.iterator(); itr.hasNext(); )
			 {
				StatFunc statFunc = (StatFunc) itr.next();

				if (statFunc.getFuncSubType() == null)
					continue;

				if (!arrList.contains(statFunc.getFuncSubType()))
				{
				   arrList.add(statFunc.getFuncSubType());

				   if (rptType != null && rptType.equalsIgnoreCase(statFunc.getFuncSubType().toString()) && statFunc.getStatReportType() != null) 
				   {
					   reportTypeDesc = statFunc.getStatReportType().getReportTypeDesc();
				   }
				   
				   if (statFunc.getStatReportType() == null)
				     continue;
	%>
	<option value="<%= statFunc.getFuncSubType() %>" <%= (rptType != null && rptType.equalsIgnoreCase(statFunc.getFuncSubType().toString())) ? "selected" : "" %>><%= (statFunc.getStatReportType()!=null)?statFunc.getStatReportType().getReportTypeDesc():"" %></option>
	<%      
				 }
			  }
		  }
	   } else {

          if (rptType.equals("0"))
             reportTypeDesc = "ITSC-EMAS";
		  else if (rptType.equals("1"))
			 reportTypeDesc = "ITSC-EMAS Arterial";
		  else if (rptType.equals("2"))
			 reportTypeDesc = "ITSC-Glide";
		  else if (rptType.equals("3"))
			 reportTypeDesc = "ITransport";
		  else if (rptType.equals("4"))
			 reportTypeDesc = "Transport Planning";
		  else if (rptType.equals("5"))
			 reportTypeDesc = "Traffic Management";
		  else if (rptType.equals("6"))
			 reportTypeDesc = "Road Safety";
	      else if (rptType.equals("7"))
			 reportTypeDesc = "Admin";
	%> 
    <option value="0" <%= (rptType.equals("0")) ? "selected" : "" %>>ITSC-EMAS</option>
	<option value="1" <%= (rptType.equals("1")) ? "selected" : "" %>>ITSC-EMAS Arterial</option>
	<option value="2" <%= (rptType.equals("2")) ? "selected" : "" %>>ITSC-Glide</option>
	<option value="3" <%= (rptType.equals("3")) ? "selected" : "" %>>ITransport</option>
	<option value="4" <%= (rptType.equals("4")) ? "selected" : "" %>>Transport Planning</option>
	<option value="5" <%= (rptType.equals("5")) ? "selected" : "" %>>Traffic Management</option>
	<option value="6" <%= (rptType.equals("6")) ? "selected" : "" %>>Road Safety</option>
	<option value="7" <%= (rptType.equals("7")) ? "selected" : "" %>>Admin</option>
	<% } %>
   </select>
  </td>
</tr>
</table>

<h3 align="center"><%= reportTypeDesc %> Report Listing</h3>
<center>
<table id="ver-zebra" width="900">
    <colgroup>
    	<col class="vzebra-odd" />
    	<col class="vzebra-even" />
		<col class="vzebra-odd" />
    </colgroup>
    <thead>
    	<tr>
        	<th scope="col" id="vzebra-sn">S/N</th>
			<th scope="col" id="vzebra-field">Links</th>
            <th scope="col" id="vzebra-field">Remarks</th>
        </tr>
    </thead>
    <tbody>
	<%
	  int i = 1;
	  if (!sessionUtil.checkIsSpecialUser()) 
      {
          String paramStr = "rptType="+rptType;
		  if (reportList != null && reportList.size() > 0)
		  {

			 for (Iterator itr = reportList.iterator(); itr.hasNext(); )
			 {
				StatFunc statFunc = (StatFunc) itr.next();

                String funcPath = statFunc.getFuncPath();
                boolean isParamNotExists = (StringUtils.countMatches(funcPath, "?") <=0) ? true : false;

				if (isParamNotExists)
				{
					paramStr =  "?" + paramStr;
				}
				else
				{
					paramStr = "&" + paramStr;
				}

				if (statFunc.getFuncSubType() == null)
					continue;
					
				if (!"Y".equalsIgnoreCase(statFunc.getIsMenuDisplayable()))
			         continue;

				if (StringUtils.isEmpty(rptType) || rptType != null && !rptType.equalsIgnoreCase(statFunc.getFuncSubType().toString())) 
					continue; 
    %>
    	<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%><%= statFunc.getFuncPath() %><%= paramStr %>"><%= statFunc.getFuncName() %></a></td>
            <td><%= statFunc.getFuncDetail() %></td>
        </tr>
	<% 
			  }
		   }
	   } 
	   else 
	   {
		   String paramStr = "&rptType="+rptType;
		  //ITSC-EMAS
		  if (rptType.equals("0")) 
		  {
	%>
	    <tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>DispatchEML1.jsp?Sel=1<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
            <td>Expressway ELS- Other Information</td>
        </tr>
		<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>DispatchEML1.jsp?Sel=2<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
            <td>Expressway Towing Services</td>
        </tr>
		<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>DispatchEML1.jsp?Sel=3<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
            <td>EMAS Operations Report</td>
        </tr>
		<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>DispatchEML1.jsp?Sel=4<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
            <td>Tunnel Operations Report</td>
        </tr>
		<tr>
		    <td class="vzebra-sn"><%= i++ %></td>
            <td><a href="<%=STATweb%>DispatchEML1.jsp?Sel=5<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
	        </td>
            <td>Expressway Late Response Cases </td>
        </tr>
        <!--<tr>
		  <td class="vzebra-sn">< i++ ></td>
          <td><a href="<%=STATweb%>DispatchEML1.jsp?Sel=6<%= paramStr %>">EMAS-</a></td>
          <td>Late response by EMAS recovery &gt; 10 mins for Accident / Vehicle Breakdown of CTE Tunnel only</td>
       </tr>-->
	   <tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			 <a href="<%=STATweb%>DispatchEML1.jsp?Sel=7<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>  Summary of EMAS Report </td>
		</tr>
		<!--<tr>
		  <td class="vzebra-sn">< i++ ></td>
		  <td>
			 <a href="<%=STATweb%>DispatchEML1.jsp?Sel=8<%= paramStr %>">Statistical Calculation</a>
		  </td>
		  <td>
			Statistical computations for all expressways </td>
		</tr>-->
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			<a href="<%=STATweb%>DispatchEML1.jsp?Sel=9<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>Expressway Status Change Log</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			<a href="<%=STATweb%>DispatchEML1.jsp?Sel=10<%= paramStr %>"> EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>Overall Performance of Recovery Crew (Open Expressways)</td>
		</tr>
		<!--<tr>
		  <td class="vzebra-sn">< i++ ></td>
		  <td>
			<a href="<%=STATweb%>DispatchEML1.jsp?Sel=11<%= paramStr %>"> Overall Performance of Recovery Crew (CTE Tunnel)</a>
		  </td>
		  <td>Overall performance of recovery crew for CTE Tunnel </td>
		</tr>-->
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			<a href="<%=STATweb%>DispatchEML1.jsp?Sel=12<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>No of Breakdown Vehicles (Expressways and Tunnels)</td>
		</tr>
		<tr>
		   <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			 <a href="<%=STATweb%>DispatchEML1.jsp?Sel=13<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		   </td>
		   <td>Accident along Expressways</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			<a href="<%=STATweb%>DispatchEML1.jsp?Sel=14<%= paramStr %>"> EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>All Accident and Breakdown Details for Expressway </td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			 <a href="<%=STATweb%>DispatchEML1.jsp?Sel=15<%= paramStr %>"> EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>Operator Command Log (Expressway and Tunnel) </td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			 <a href="<%=STATweb%>DispatchEML1.jsp?Sel=16<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>Technical Alarm Log & Reading Alarm Log</td>		
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			<a href="<%=STATweb%>DispatchEML1.jsp?Sel=17<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>Histories - ELS Log (Expressway and Tunnel)</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			 <a href="<%=STATweb%>DispatchEML1.jsp?Sel=18<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		   </td>
		   <td> Tunnel Equipment Measures Curves – PMCS </td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			<a href="<%=STATweb%>DispatchEML1.jsp?Sel=19<%= paramStr %>"> EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>Expressway Traffic Measures Curves</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			 <a href="<%=STATweb%>DispatchEML1.jsp?Sel=20<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>Expressway Traffic Alert Log</td>
		</tr>
		<!--<tr>
		  <td class="vzebra-sn"></td>
		  <td>
			<a href="<%=STATweb%>DispatchEML1.jsp?Sel=21<%= paramStr %>"> Maintenance Report For EMAS Equipment and Connection</a>
		  </td>
		  <td
			Provides the equipment fault information of EMAS and connection with EMAS 
		  </td>
		</tr>-->
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			<a href="<%=STATweb%>DispatchTEL1.jsp?Sel=1<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>Expressway Network Performance Analysis</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			<a href="<%=STATweb%>DispatchTEL1.jsp?Sel=2<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		  <td>Arterial Road Network Performance Analysis </td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td>
			<a href="<%=STATweb%>DispatchEML1.jsp?Sel=24<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a>
		  </td>
		   <td> Expressway Volume Calculation by Camera ID  </td>
		</tr>
		<!--<tr>
		  <td class="vzebra-sn"></td>
		  <td>
			<a href="<%=STATweb%>DispatchEML1.jsp?Sel=25<%= paramStr %>">FCT Operations Report</a>
		  </td>
		  <td>
			FCT operation report shows FCT traffic volume,vehicle breakdown details,usage of SOS,incident management performance, traffic congestion, etc
		   </td>
		</tr>-->
		<tr>
		   <td class="vzebra-sn"><%= i++ %></td>
           <td><a href="<%=STATweb%>DispatchEML1.jsp?Sel=26<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
           <td>LTM Expressway Response Performance Report</td>
        </tr>
        <tr>
		  <td class="vzebra-sn"><%= i++ %></td>
          <td><a href="<%=STATweb%>DispatchEML1.jsp?Sel=27<%= paramStr %>">EMAS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
          <td>LTM Overall Expressway Performance Report</td>
       </tr>
	<%    }
		  //ITSC-EMAS Arterial
		  else if (rptType.equals("1")) 
		  {
	%>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=1<%= paramStr %>">EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td>EMAS Arterial ELS- OTHER INFORMATION </td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=2<%= paramStr %>">EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
	      <td>EMAS Arterial Towing Services
 </td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=3<%= paramStr %>"> EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td>EMAS Arterial Operations Report</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=4<%= paramStr %>">EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td>EMAS Arterial Late Response Cases  </td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=5<%= paramStr %>">EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td> EMAS Arterial Status Change Log</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=6<%= paramStr %>">EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td>Overall Performance of Recovery Crew (EMAS Arterial)  </td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=7<%= paramStr %>"> EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td>No of Breakdown Vehicles (EMAS Arterial)</td>
		</tr>    
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=8<%= paramStr %>"> EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td>All Accident and Breakdown Details for EMAS Arterial</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=9<%= paramStr %>"> EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td>EMAS Arterial Operator Command Log </td>
		</tr>    
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=10<%= paramStr %>">EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td>EMAS Arterial Histories - ELS Log</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=11<%= paramStr %>">EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
	      <td>EMAS Arterial Traffic Measures Curves</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=12<%= paramStr %>">EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		<td>EMAS Arterial Volume Calculation by Camera ID</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=13<%= paramStr %>">EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td>LTM EMAS Arterial Response Performance Report</td>
		</tr>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=14<%= paramStr %>"> EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td>LTM Overall EMAS Arterial Performance Report </td>
		</tr>        
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
		  <td><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=15<%= paramStr %>"> EA-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
		  <td>PGS Report (EMAS Arterial) </td>
		</tr>
	<%
		  }
		  //GLIDE
		  else if (rptType.equals("2")) 
		  {
	%>
		<tr>
		  <td class="vzebra-sn"><%= i++ %></td>
          <td><a href="<%=STATweb%>DispatchGLL1.jsp?Sel=6<%= paramStr %>">GLIDE-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
          <td>GLIDE Inventory</td>
       </tr>
       <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchGLL1.jsp?Sel=7<%= paramStr %>">GLIDE-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>Fault Detector</td>
      </tr>
	<%
		  }
	      //Itransport
		  else if (rptType.equals("3")) 
		  {
	%>
	 <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchITP1.jsp?Sel=1<%= paramStr %>">ITPT-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>EMAS Raw Traffic Data Report</td>
       </tr>
	   <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchITP1.jsp?Sel=2<%= paramStr %>">ITPT-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>ERP Raw Traffic Data Report</td>
       </tr>
	   <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchITP1.jsp?Sel=3<%= paramStr %>">ITPT-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>GLIDE Raw Traffic Data Report</td>
       </tr>
	   <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchITP1.jsp?Sel=4<%= paramStr %>">ITPT-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>Traffic Scan Raw Traffic Data Report</td>
       </tr>
	   <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchITP1.jsp?Sel=5<%= paramStr %>">ITPT-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>EMAS Arterial Raw Traffic Data Report</td>
       </tr>
	   <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchITP1.jsp?Sel=6<%= paramStr %>">ITPT-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>KPE Raw Traffic Data Report</td>
       </tr>
	   <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchITP1.jsp?Sel=7<%= paramStr %>">ITPT-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>WVT Raw Traffic Data Report</td>
       </tr>
	   <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchITP1.jsp?Sel=8<%= paramStr %>">ITPT-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>CTE Raw Traffic Data Report</td>
       </tr>
	   <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchITP1.jsp?Sel=9<%= paramStr %>">ITPT-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>FCT Raw Traffic Data Report</td>
       </tr>
	<%
		  }
	      //Transport planning
		  else if (rptType.equals("4")) 
		  {
	%>
	  <!-- <tr>
	     <td class="vzebra-sn">< i++ ></td>
         <td><a href="D00002tp/DispatchTPL1.jsp?Sel=1<%= paramStr %>">Screenlines</a></td>
         <td>Shows PCU statistics for screen lines of Expressways and&nbsp; Arterial roads</a> </td>
      </tr>-->
      <tr>
	    <td class="vzebra-sn"><%= i++ %></td>
        <td><a href="D00002tp/DispatchTPL1.jsp?Sel=2<%= paramStr %>">TP-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
        <td>Traffic Count Information – link (mid-block) </a></td>
      </tr>
      <!--<tr>
	    <td class="vzebra-sn">< i++ ></td>
        <td>Traffic Count Information - Junction (KIV)</td>
        <td>Total traffic count (no vehicle classification) of selected junction</a> </td>
      </tr>-->
      <tr>
	    <td class="vzebra-sn"><%= i++ %></td>
        <td><a href="D00002tp/DispatchTPL1.jsp?Sel=4<%= paramStr %>">TP-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
        <td>Travel Time</td>
      </tr>
      <!--<tr>
	    <td class="vzebra-sn">< i++ ></td>
        <td><a href="D00002tp/DispatchTPL1.jsp?Sel=5<%= paramStr %>">Network Information - Link</a></td>
        <td>Static road information</td>
      </tr>-->
      <tr>
	    <td class="vzebra-sn"><%= i++ %></td>
        <td><a href="D00002tp/DispatchTPL1.jsp?Sel=8<%= paramStr %>">TP-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
        <td>Junction Count Data</td>
      </tr>
	<%
		   }
	      //Traffic Management
		  else if (rptType.equals("5")) 
		  {
	%>
      <tr>
	    <td class="vzebra-sn"><%= i++ %></td>
        <td><a href="DispatchTML1.jsp?Sel=4<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
        <td>Traffic Conditions in the Restricted Zone  </td>
      </tr>
      <tr>
	    <td class="vzebra-sn"><%= i++ %></td>
        <td><a href="DispatchTML1.jsp?Sel=5<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
        <td>Level Of Service (LOS) Of Major Expressways </td>
      </tr>
      <tr>
	    <td class="vzebra-sn"><%= i++ %></td>
        <td><a href="DispatchTML1.jsp?Sel=9<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
        <td>Manual Count Survey</td>
      </tr>
      <tr>
	    <td class="vzebra-sn"><%= i++ %></td>
        <td><a href="DispatchTML1.jsp?Sel=10<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
        <td>Automatic Traffic Data Collection </td>
     </tr>
	 <!--
     <tr>
	   <td class="vzebra-sn"> i++ </td>
       <td><a href="DispatchTML1.jsp?Sel=11">Travel Time (fixed route)</a></td>
       <td>Travel Time (fixed route)</td>
     </tr>
	-->
     <tr>
	   <td class="vzebra-sn"><%= i++ %></td>
       <td><a href="DispatchTML1.jsp?Sel=12<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
       <td>Network Information – Junction</td>
    </tr>
	 <tr>
	  <td class="vzebra-sn"><%= i++ %></td>
      <td><a href="DispatchTML1.jsp?Sel=13<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
      <td>EMAS Arterial Speed Report  </td>
    </tr>
    <tr>
	  <td class="vzebra-sn"><%= i++ %></td>
      <td><a href="DispatchTML1.jsp?Sel=14<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
      <td>EMAS Arterial Vehicle Count Report </td>
    </tr>
    <tr>
	  <td class="vzebra-sn"><%= i++ %></td>
      <td><a href="DispatchTML1.jsp?Sel=15<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
      <td>EMAS Arterial Average Occupancy Report</td>
    </tr>
    <tr>
	  <td class="vzebra-sn"><%= i++ %></td>
      <td><a href="DispatchTML1.jsp?Sel=16<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
      <td>EMAS Arterial Average Headway Report</td>
	 </tr>
    <tr>
	  <td class="vzebra-sn"><%= i++ %></td>
      <td><a href="DispatchTML1.jsp?Sel=17<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
      <td>WVT Speed Report </td>
    </tr>
    <tr>
	  <td class="vzebra-sn"><%= i++ %></td>
      <td><a href="DispatchTML1.jsp?Sel=18<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
      <td>WVT Vehicle Count Report</td>
    </tr>
    <tr>
	  <td class="vzebra-sn"><%= i++ %></td>
      <td><a href="DispatchTML1.jsp?Sel=19<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
      <td>WVT Average Occupancy Report</td>
    </tr>
    <tr>
	  <td class="vzebra-sn"><%= i++ %></td>
      <td><a href="DispatchTML1.jsp?Sel=20<%= paramStr %>">TM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
      <td>WVT Average Headway Report</td>
    </tr>
	<%
		  }
	      //Road Safety
		  else if (rptType.equals("6")) 
		  {
	%>
	 <tr>
	  <td class="vzebra-sn"><%= i++ %></td>
      <td><a href="<%=D00003rs%>DispatchRDSEU1.jsp?Sel=1<%= paramStr %>">RS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
      <td>Expressway Counting Station Report </td>
	</tr>
	<tr>
	  <td class="vzebra-sn"><%= i++ %></td>
      <td> <a href="<%=D00003rs%>DispatchRDSEU1.jsp?Sel=5<%= paramStr %>">RS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
      <td>Arterial Road Counting Station Report </td>
    </tr>
      <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=D00003rs%>DispatchRDSEU1.jsp?Sel=6<%= paramStr %>">RS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>EMAS Arterial Counting Station Report</td>
       </tr>
    <tr>
	  <td class="vzebra-sn"><%= i++ %></td>
      <td> <a href="<%=D00003rs%>DispatchRDSEU1.jsp?Sel=2<%= paramStr %>">RS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
      <td>Road Detector Report </td>
    </tr>
	   <tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=D00003rs%>DispatchRDSEU1.jsp?Sel=4<%= paramStr %>">RS-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>Accident Record on Expressway and Arterial Road</td>
       </tr>
	<%
		   }
		   //Admin
	       else if (rptType.equals("7")) 
	      {
	%>
		<tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchADM1.jsp?Sel=1<%= paramStr %>">ADM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>Inactive User Summary Report</td>
       </tr>
		<tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchADM1.jsp?Sel=2<%= paramStr %>">ADM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>Function Access Summary Report</td>
       </tr>
		<tr>
	     <td class="vzebra-sn"><%= i++ %></td>
         <td><a href="<%=STATweb%>DispatchADM1.jsp?Sel=3<%= paramStr %>">ADM-<%=StringUtils.leftPad(Integer.toString(i-1),3,"0")%></a></td>
         <td>Audit Trail Report</td>
       </tr>
	<%
		  }
	   } 
	   
	%>
		
    </tbody>
</form>
</table>
</center>

</body>
</html>
