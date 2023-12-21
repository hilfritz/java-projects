<!-- begin jsp\app\wotrack\showplan.jsp-->
<%--
*************************************************************************************
Name:	Show Plan.jsp

Display a  all plan for main workorder and its children.

Copyright 2001 MRO Software, Inc.
*************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%--  showallplanlabor bean --%>
<psdi:usembosetbean scope="sacontext" id="showallplanlabor" parentmbo="rec" relationship="SHOWALLPLANLABOR" actionset="true" />

<%--   showallplanmaterial bean --%>
<psdi:usembosetbean scope="sacontext" id="showallplanmaterial" parentmbo="rec" relationship="SHOWALLPLANMATERIAL"   actionset="true" />

<%--   showallplantool bean --%>
<psdi:usembosetbean scope="sacontext"  id="showallplantool" parentmbo="rec" relationship="SHOWALLPLANTOOL"   actionset="true"/>


<%-- Handler --%>	

<psdi:handlerequest classname="psdi.jsp.app.wotrack.ShowPlanHandler" />   

<html>
<head>
<title>MAXIMO - Work Order Tracking - View Entire Plan</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">    
</head>
   
<body>
<psdi:dialogtitle title="View Entire Plan" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<br>	

	<psdi:tabgroup id="showplan" tabcount="3" type="table" param="tabletab" left="15" > 
		   <psdi:tab
			default="true"
			tabid="showallplanlabor"
			text="Labor"
			href="showplan.jsp?tabletab=showallplanlabor" />  

		<psdi:tab
			tabid="showallplanmaterial"
			text="Materials"
			href="showplan.jsp?tabletab=showallplanmaterial" />
			
		<psdi:tab
			tabid="showallplantool"
			text="Tools"
			href="showplan.jsp?tabletab=showallplantool" />

	</psdi:tabgroup> 
 
	<psdi:tabbody tabgroup="showplan" tabid="showallplanlabor" include="showallplanlabor.jsp"/>
	<psdi:tabbody tabgroup="showplan" tabid="showallplanmaterial" include="showallplanmaterial.jsp" /> 
	<psdi:tabbody tabgroup="showplan" tabid="showallplantool" include="showallplantool.jsp" /> 
	
</body>
</html>
 
<%@ include file="../../common/system/footer.jsp" %>	

<!-- end jsp\app\wotrack\showplan.jsp. -->