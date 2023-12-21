<!-- begin jsp\common\wopms\viewwoandpms.jsp. -->

<%--
*********************************************************************************************************
Name: viewWOandPMs.jsp

Display a list of all Workorders and PMs.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256k" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="WO_mboSet" mboname="WORKORDER" classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="Routes_mboSet" mboname="ROUTE_STOP" classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="EQ_mboSet" mboname="EQUIPMENT" classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="LOC_mboSet" mboname="LOCATIONS" classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="pmviaroute_eq" parentmbo="EQ_mboSet" relationship="pmviaroute"  classname="psdi.jsp.beans.MboSetBean" actionset="true"/>
<psdi:usembosetbean scope="sacontext" id="pmviaroute_loc" parentmbo="LOC_mboSet" relationship="pmviaroute"  classname="psdi.jsp.beans.MboSetBean" actionset="true"/>
<psdi:usembosetbean scope="sacontext" id="serv_contract" parentmbo="EQ_mboSet" relationship="SERVICECONTRACT"  classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.common.wopms.viewWOandPMsHandler" />

<html>
<head>
	<!-- import the style sheet -->
	<title>MAXIMO - View Work Orders and PMs</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>
<psdi:dialogtitle title="View Work Orders and PMs" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="viewwoandpms.jsp?">

<%
      String keyattr = null;
      if(Util.isParam(request,"init"))
      {
            keyattr = request.getParameter("key");
      }

      if(keyattr==null)
      {
            keyattr=(String)saContext.getValue("WOPMtype");
      }
      else
      {
            saContext.putValue("WOPMtype", keyattr);
	  }
%>

<psdi:grid id="ViewWOandPMsFieldGrid" left="15" border="true" colwidths="100,100,100,680"  form="mainForm" vspacing="-10">

<%	if(keyattr.equalsIgnoreCase("equipment"))
	{ 	%>
		<psdi:textinput label="Equipment:"		gridrow="1" gridcol="2"	mbosetid="EQ_mboSet"	title="Equipment"				mboattribute="eqnum"		readonly="true" />
		<psdi:textinput 						gridrow="1" gridcol="3"	mbosetid="EQ_mboSet"	title="Equipment Description"	mboattribute="description"	displaytype="DESCRIPTION" lookup="longdesc"	readonly="true" />
<%	}
	else
	{	%>
		<psdi:textinput label="Location:"		gridrow="1" gridcol="2"	mbosetid="LOC_mboSet"	title="Location"				mboattribute="location"		readonly="true" />
		<psdi:textinput 						gridrow="1" gridcol="3"	mbosetid="LOC_mboSet"	title="Location Description"	mboattribute="description"	displaytype="DESCRIPTION" lookup="longdesc"	readonly="true" />
<%	}	%>
</psdi:grid>


 <%	if(keyattr.equalsIgnoreCase("equipment"))
	{ 	%>
			<psdi:tabgroup id="viewWOandPMsEq" tabcount="4" type="table" param="tabletab" left="15">

				<psdi:tab
					default="true"
					tabid="workorders"
					text="Work Orders"
					href="viewwoandpms.jsp?tabletab=workorders"/>

				<psdi:tab
					tabid="pmeq"
					text="Preventive Maintenance"
					href="viewwoandpms.jsp?tabletab=pmeq"/>

				<psdi:tab
					tabid="routes"
					text="Routes"
					href="viewwoandpms.jsp?tabletab=routes"/>

				<psdi:tab
					tabid="servcont"
					text="Service Contracts"
					href="viewwoandpms.jsp?tabletab=servcont"/>

			</psdi:tabgroup>
			
			<psdi:tabbody tabgroup="viewWOandPMsEq" tabid="workorders" include="workorders.jsp"/>
			<psdi:tabbody tabgroup="viewWOandPMsEq" tabid="pmeq" include="pmeq.jsp" />
			<psdi:tabbody tabgroup="viewWOandPMsEq" tabid="routes" include="routes.jsp" />
			<psdi:tabbody tabgroup="viewWOandPMsEq" tabid="servcont" include="servcontracts.jsp"/>


 <%
	} else
	{%>
			<psdi:tabgroup id="viewWOandPMsLoc" tabcount="3" type="table" param="tabletabLoc" left="15">

				<psdi:tab
					default="true"
					tabid="workorders"
					text="Work Orders"
					href="viewwoandpms.jsp?tabletabLoc=workorders"/>

				<psdi:tab
					tabid="pmloc"
					text="Preventive Maintenance"
					href="viewwoandpms.jsp?tabletabLoc=pmloc"/>

				<psdi:tab
					tabid="routes"
					text="Routes"
					href="viewwoandpms.jsp?tabletabLoc=routes"/>
				  
			</psdi:tabgroup>
			
			<psdi:tabbody tabgroup="viewWOandPMsLoc" tabid="workorders" include="workorders.jsp"/>
			<psdi:tabbody tabgroup="viewWOandPMsLoc" tabid="pmloc" include="pmloc.jsp" />
			<psdi:tabbody tabgroup="viewWOandPMsLoc" tabid="routes" include="routes.jsp" />

 <%
	}%>

</form>
	
	
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\common\wopms\viewwoandpms.jsp. -->