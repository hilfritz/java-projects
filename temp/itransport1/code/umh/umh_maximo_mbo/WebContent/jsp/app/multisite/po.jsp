<!-- begin jsp\app\multisite\po.jsp. -->
<%--
*********************************************************************************************************
Name: po.jsp

Page to display pooptions  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<%--   maxvars bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="MAXVARINPUT"   actionset="true"  />
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />
<html>
<head>
<title>MAXIMO - Multisite Setup - PO Options</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="PO Options" />

<%@ include file="../../common/system/menubar.jsp" %>



<form name="mainForm" method="post" action="po.jsp">

	<psdi:grid id="grid1"  border="true"  vspacing="-10">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"   	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
		</psdi:grid>
		<BR>
		<psdi:grid id="grid3"  colwidths="650,310" form="mainForm"    border = "true" >
			<psdi:checkbox label="Require Approval to Convert PR to PO?" 								gridrow="1" gridcol="2"  				mboattribute="PRAPPROVAL" 		mbosetid="virtualset"/>
			<psdi:checkbox label="Automatically Change PR/RFQ Status to Close When All PR/RFQ Lines Have Been Copied to POs?" 		gridrow="2" gridcol="2"  mboattribute="PRCHANGE" 			mbosetid="virtualset"/>
			<psdi:checkbox label="Add Standard Service Costs to Direct Issue Lines Only?" 					gridrow="3" gridcol="2"  				mboattribute="PRSPECIALDIRECT" 	mbosetid="virtualset"/>
			<psdi:checkbox label="Automatically Create Approved PO  from Agreement Type PO on PR Approval?" 	gridrow="4" gridcol="2"  				mboattribute="AUTOBLANKETPOREL" 	mbosetid="virtualset"/>
		</psdi:grid>
		<psdi:grid id="okbuttongrid" left="0" buttons="2"  form="mainForm" >
			<psdi:button text="OK" name="ok" default="true" clickmessage="PO Options have been saved." />
			<psdi:button text="Cancel" name="cancel"   />
		</psdi:grid>
	</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\po.jsp. -->
