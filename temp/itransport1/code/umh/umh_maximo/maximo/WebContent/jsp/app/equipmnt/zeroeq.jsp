<!-- begin jsp\app\equipmnt\zeroeqcosts.jsp.   -->
<%--
*********************************************************************************************************
Name: zeroyrtodate.jsp

Zero Equipment Costs.
This page is used to

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="EQZEROCOSTS" actionset="true"/>
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>

<head>
<title>MAXIMO - Equipment - Zero Equipment Costs</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Zero Equipment Costs" />
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="zeroeq.jsp">
      <psdi:grid id="grid1" colwidths="415,20,210,335" form="mainForm" gridpadding="1" border="true" title="Zero Equipment Costs" titlealign="center" vspacing="-10">
	    <psdi:checkbox label="Zero Year To Date Costs?"  	gridrow="2" gridcol="2" value="ytdcost" 	mboattribute="ytdcost" 		mbosetid="virtualset"	align="left"/>
	    <psdi:checkbox label="Zero Total Costs?" 			gridrow="3" gridcol="2" value="totalcost" 	mboattribute="totalcost" 	mbosetid="virtualset"	align="left"/>

		<psdi:grid id="grid2" buttons="2" form="mainForm" colwidths="980" top="50">
			<psdi:button text="OK" name="ok" default="true" />
		 	<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>

      </psdi:grid>
</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\equipmnt\zeroeqcosts.jsp.   -->