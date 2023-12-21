<!-- begin jsp\app\kpi\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp - main page for KPI application 

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="512kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.util.*, psdi.jsp.beans.*, psdi.jsp.common.*, java.text.*,psdi.mbo.MboRemote,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
         
<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="KPIMAIN" actionclass="psdi.jsp.app.kpi.Actions" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/> 
<psdi:handlerequest classname="psdi.jsp.app.kpi.MyKPIsHandler"/>

<html>

<head>
	<title>MAXIMO - KPI Manager - KPI </title>
	<link rel=stylesheet type="text/css" href="../../css/power.css"> 
	<link rel=stylesheet type="text/css" href="../../css/portlet.css">
</head>

<SCRIPT language="JavaScript">
	
	//opens the actuate screen
	function gotoReport(reportName,sFolder) {
		document.location = "../../common/reports/reportlaunch.jsp?mroRepName="+reportName+"&mroApp="+sFolder+"&mroReport=overview"; 
	}	

</script>

<body>
	<%@ include file="../../common/system/navbar.jsp" %>
	<%@ include file="tabbar.jsp" %>

<%	
	SAContext sac = SAContext.get(request);
	MboSetBean kpi = null;
	MboRemote mbo = null;
	
	boolean  bShowTrend = false;
	
	//Variables to store KPI related data
	double dKPIValue 	= 0;			
	double dLastValue 	= 0;
	double dCautionMin 	= 0;
	double dCautionMax 	= 0;
	double dVariance 	= 0;
	double dTarget 		= 0;	
	String sReportName 	= "";
	String sKPIId 		= "";				
	String sImage 		= "";
	String sDate 		= "";				
	String sClass   	= "";
	String sLastValue 	= "";
	String sFolderName  = "";
	
	String sAction 		= (String)Util.getRequestParameter(pageContext,"actions");	
			
	if(sAction == null)
		sAction = "";

try
{	
   //Get current record	
   kpi = (MboSetBean)sac.getValue("rec");
   mbo = kpi.getMbo();		
	
	//If current record is saved, then prepare the data to display its graph
	if(!mbo.toBeSaved())
	{				
			Vector vecData 	= new Vector();
			Hashtable htKPI = new Hashtable();
			dKPIValue = formatDouble(checkNull(mbo.getString("kpivalue")));
			//System.out.println(MXFormat.doubleToString(mbo.getDouble("lastkpivalue"),0));
			
			dLastValue = formatDouble(checkNull(mbo.getString("lastkpivalue")));		
			dCautionMin = formatDouble(checkNull(mbo.getString("cautionmin")));		
			dCautionMax = formatDouble(checkNull(mbo.getString("cautionmax")));		
			sLastValue  = mbo.getString("lastkpivalue");	 		
			dLastValue = formatDouble(checkNull(sLastValue));		
	 		dTarget =    formatDouble(mbo.getString("target")); 						
			sKPIId = mbo.getString("kpiname");
	 		sImage	= getImageOrClass(dKPIValue,dCautionMin,dCautionMax,true);
	 		sClass   = getImageOrClass(dKPIValue,dCautionMin,dCautionMax,false);
			dVariance =  getVariance(dKPIValue,dTarget);	 						
			
	 		htKPI.put("kpiid",sKPIId);
			htKPI.put("kpiname",mbo.getString("description"));
			htKPI.put("cautionmin",new Double(dCautionMin));
			htKPI.put("cautionmax",new Double(dCautionMax));
			htKPI.put("target",new Double(dTarget));
			htKPI.put("kpivalue",new Double(dKPIValue));
			htKPI.put("format",mbo.getString("format"));
			sReportName =  mbo.getString("reportname") ;
			
			if(sReportName.indexOf("/") != -1)
			{
				sFolderName = sReportName.substring(0,sReportName.indexOf("/"));   
				sReportName = sReportName.substring(sReportName.indexOf("/")+1,sReportName.length()); 
			}  			
				
			sDate = mbo.getString("kpidate");
			vecData.addElement(htKPI);
			
			//put data in session so that graphing servlet can access it.
			session.setAttribute("kpidata",vecData);								
	}	

%>

	<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">  

	<psdi:grid id="grid1" left="15" border="true" height="430" vspacing="-10" >
	
		<psdi:grid id="grid2" colwidths="150,120,200,70,200,220"  border="true" height="40" left="10" top="10" form="mainForm">	
			<psdi:textinput label="KPI Name:" 		gridrow="1" gridcol="2" mboattribute="KPINAME" mbosetid="rec"/>
			<psdi:textinput 				 		gridrow="1" gridcol="3" mboattribute="DESCRIPTION" mbosetid="rec" displaytype="DESCRIPTION" lookup="longdesc"/>					
			<psdi:combobox label="Calculation Type:" 	gridrow="1" gridcol="6" mboattribute="FORMAT" mbosetid="rec" width="130"/>
			
		</psdi:grid>		
			
	<psdi:grid id="grid3" colwidths="150,120,120,170,400" top="60" left="10" border="true" height="115" form="mainForm" >		
			<psdi:label	text="Select:" 			gridrow="1" gridcol="1"       />
				<psdi:textarea  				gridrow="1" gridcol="2"    	mbosetid="rec"	mboattribute="SELECTSTMT" numrows="6" numcols="50" />
			<psdi:label	text="Where:" 			gridrow="1" gridcol="4"       />
				<psdi:textarea  				gridrow="1" gridcol="5"    	mbosetid="rec"	mboattribute="CLAUSE" numrows="6" numcols="50" />
	</psdi:grid>
	
	<psdi:grid id="grid4" colwidths="150,120,130,210" top="185" left="10" border="true" height="235" form="mainForm" >		
			<psdi:textinput label="Caution At:" gridrow="1" gridcol="2" mboattribute="CAUTIONMIN" mbosetid="rec"/>
			<psdi:textinput label="Alert At:" gridrow="2" gridcol="2" mboattribute="CAUTIONMAX" mbosetid="rec"/>
			<psdi:textinput label="Target:" 		gridrow="3"  gridcol="2" mboattribute="TARGET" mbosetid="rec"/>
			<psdi:checkbox	label="Real Time:"		gridrow="4" gridcol="2" mbosetid="rec"	mboattribute="REALTIME"	/>						
			
			<psdi:textinput label="Created By:" 	gridrow="1" gridcol="4" mboattribute="OWNER" mbosetid="rec" displaytype="DATETIME" />
			<psdi:textinput label="Created On:" 	gridrow="2" gridcol="4" mboattribute="KPIDATE" mbosetid="rec" displaytype="DATETIME" lookup="datelookup" readonly="true"/>			
			<psdi:checkbox	label="Make Public?"	gridrow="3" gridcol="4" mbosetid="rec"	mboattribute="ISPUBLIC"	/>			
			<psdi:textinput label="Link Id:"         gridrow="4" gridcol="4" mboattribute="REPORTNAME" mbosetid="rec" displaytype="DATETIME" />			
			
	</psdi:grid>			
		
	<div id="grid5" style="background-color: #EDEEED; border:1 solid #9C9C98; padding: 0" style="position:absolute; top:185; left:630;width:340; margin:-1; height:230; z-index:-1  ">
		<% if(mbo.toBeSaved()) { %>
			<table width="100%" height="100%" cellspacing="0" cellpadding="0" border=0 align="center"> 
	      		<td width="100%" nowrap align="center" valign="middle">KPI has not been run.</td>			
	        </table>		 	

		<% } else {%>
			<table width="100%" cellspacing="0" cellpadding="0" align="center">
			<tr> 
			<% 
				if(!sReportName.equals("") && !sFolderName.equals("")) 
					{ %>
					<td width="10%" nowrap valign="bottom">&nbsp;
						<a href="javascript:gotoReport('<%= sReportName %>','<%= sFolderName.toUpperCase() %>')"><img  alt="Click here to drill into report" src="../../images/btn_kpi_link.gif" border=0></a>
				   </td>
				<% } %>
				      <td width="45%" nowrap valign="middle" class="hdrkpilastupdate">            
				      Last run: <%= sDate %>
            		     &nbsp;<% if(!sLastValue.equals("")) { %><img alt='<%= "Last Run:"+sDate %>' src='<%= getTrendImage(dKPIValue,dLastValue) %>' border=0> <% } %>
			          </td>
        	  <td width="45%" align="right" valign="middle" class="hdrkpilastupdate"><a href="main.jsp?update=true" class="hdrkpilastupdate">update</a></td>            
	       	  </tr> 
	       	  <tr>
		       	  		<table border="0" bgcolor="white" width="100%" cellpadding="0" cellspacing="0"> 
							  <tr>
							    <td width="20%" class="hdrtablecolumn2" nowrap>Status</td>
							    <td width="20%" class="hdrtablecolumnNum2"nowrap>Actual</td>
							    <td width="20%" class="hdrtablecolumnNum2" nowrap>Last Reading</td>
							    <td width="20%" class="hdrtablecolumnNum2" nowrap>Target</td>
							    <td width="20%" class="hdrtablecolumnNum2" nowrap>Variance&nbsp;</td>
							  </tr>
							  <tr>
							    <td width="20%" class="<%= sClass %>"><img src="<%= sImage %>" border=0></td>
							    <td width="20%" class="<%= sClass %>" ><%= formatNumber(dKPIValue) %></td>
							    <td width="20%" class="<%= sClass %>"><%= formatNumber(dLastValue) %></td>
							    <td width="20%" class="<%= sClass %>"><%= formatNumber(dTarget) %></td>
							    <td width="20%" class="<%= sClass %>"><%= formatNumber(dVariance) %>&nbsp;</td>
							  </tr>
							</table>
	       	  </tr>
			
	        </table>
			<iframe height='180' width='337' src='../../common/portlets/showkpigraph.jsp?kpidata=true' scrolling='no' frameborder='0'></iframe>	
		<% } 
		%>
	</div>	
</psdi:grid>

		<br>
		<br>
	</form>
</body>

</html>
<%
}catch(Throwable t){t.printStackTrace(); }		
%>

<%@ include file="../../common/system/footer.jsp" %>		


<%!
	/*
	* Format the number to make it upto 2 decimal places in fraction and remove trailing zeros
	*
	* @param 		dNumber 			double to perform function on
	* @return 		sNumber		 		string representation of dNumber
	*/
/*	private String formatNumber(double dNumber)
	{			
		DecimalFormat nf = new DecimalFormat();
		nf.setGroupingSize(0);
		nf.setMaximumFractionDigits(2);					
		
		String sNumber = nf.format(dNumber);
		
		if(sNumber.indexOf(".") != -1)
		{
			if(sNumber.endsWith(".0"))
				sNumber = sNumber.substring(0,sNumber.indexOf("."));
			else if(sNumber.endsWith("0"))
				sNumber = sNumber.substring(0,sNumber.indexOf("0"));				
		}	
		
		if(sNumber.equals("0"))
			return "-";
		return sNumber;
	}*/
	
	private String formatNumber(double dNumber)
	{	
		DecimalFormat nf = new DecimalFormat();
		nf.setGroupingSize(0);
		nf.setMaximumFractionDigits(2);								
							
		String sNumber = nf.format(dNumber);
		DecimalFormatSymbols symb = new DecimalFormatSymbols(Locale.getDefault());
		char separator = symb.getDecimalSeparator();
		
		if(sNumber.indexOf(separator) != -1)
		{
			if(sNumber.endsWith(separator+"0"))
				sNumber = sNumber.substring(0,sNumber.indexOf(separator));
			else if(sNumber.endsWith("0"))
				sNumber = sNumber.substring(0,sNumber.indexOf("0"));
		}	
		return sNumber;
	}
%>

<%!
	/*
	* Returns image url for teh trend of the KPI
	*
	* @param   kpivalue 		Value of currnet KPI
	* @param   kpivalue			true for Image	
	*
	* @return  string of class or image path
	*/		
	private String getTrendImage(double kpivalue,double lastvalue)
	{	
		if (kpivalue < lastvalue)
			return "../../images/startcenters/kpi_trend_down.gif";
			
		if (kpivalue > lastvalue)
			return "../../images/startcenters/kpi_trend_up.gif";			
			
		if (kpivalue == lastvalue)
			return "../../images/startcenters/kpi_trend_stable.gif";
		
		return "../../images/startcenters/kpi_trend_stable.gif";
	}
%>

<%!
	/**
	* Returns the display parameter for the portlet depending upon its current size.
	*/
	private String checkNull(String sValue)		
	{	   
			
		if(sValue == null)
			return "0.0";
		
		if((sValue.trim()).equals(""))
			return "0.0";
		
		return sValue;	
	}
%>

<%!
	/**
	 *  Formats doubel value
	 */
	/*private double formatDouble(String sNumber)  throws Exception
	{
		
		if(!sNumber.equals("0.0"))
		{
			try
			{
				DecimalFormat fmt = new DecimalFormat();
				fmt.setGroupingSize(0);
				Number n = fmt.parse(sNumber);
				return n.doubleValue();
			}catch(Exception e){return 0.0;}
		}
		else
			return 0.0;
	}*/
	
	private double formatDouble(String sNumber)  throws Exception
	{
				
		if(!isZero(sNumber))
		{
			try
			{
				DecimalFormat fmt = new DecimalFormat();
				fmt.setGroupingSize(0);
				Number n = fmt.parse(sNumber);
				return n.doubleValue();
			}catch(Exception e){return 0;}
		}
		else
			return 0;
	}	
%>

<%!
	/*
	* Returns variance
	*
	* @param   kpivalue 		Value of currnet KPI
	* @param   target 		    Target of currnet KPI	
	*
	* @return  difference of kpivalue and target				 
	*/	
	private double getVariance(double kpivalue,double target)
	{										
			return kpivalue - target;			
	}
%>


<%!
	/*
	* Returns Css class or Image for KPI status depending on Min, max, value and direction of KPI
	*
	* @param   kpivalue 		Value of currnet KPI
	* @param   cautionmin	    Mininum threshhold for current KPI	
	* @param   cautionmax	    Maximum threshhold for current KPI	
	* @param   bImage 			true for Image	
	*
	* @return  string of class or image path
	*/		
	private String getImageOrClass(double kpivalue,double cautionmin,double cautionmax,boolean bImage)
	{	
		if(cautionmax < cautionmin)
		{
			if (kpivalue <= cautionmax)
				return bImage?"../../images/kpi_alert.gif":"txtportletdata1alert2";
			else if (kpivalue <= cautionmin)
				return bImage?"../../images/kpi_warn.gif":"txtportletdata9";			
			else
				return bImage?"../../images/kpi_good.gif":"txtportletdata9";
		}	
		else
		{
			if (kpivalue <= cautionmin)
				return bImage?"../../images/kpi_good.gif":"txtportletdata9";
			else if (kpivalue <= cautionmax)
				return bImage?"../../images/kpi_warn.gif":"txtportletdata9";
			else
				return bImage?"../../images/kpi_alert.gif":"txtportletdata1alert2";					
		}
		
	}
%>

<%!
	private static boolean isZero(String s)
	{
		DecimalFormatSymbols symb = new DecimalFormatSymbols(Locale.getDefault());

		for (int i=0;i<s.length();i++)
		{
			if (s.charAt(i) != symb.getDecimalSeparator() &&
				s.charAt(i) != symb.getGroupingSeparator() &&
				s.charAt(i) != '0' &&
				s.charAt(i) != symb.getMinusSign())
				return false;
		}

		return true;
	}	

%>
<!--end main.jsp  -->	