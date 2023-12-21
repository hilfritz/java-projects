<!-- begin jsp\app\po\viewblk.jsp. -->
<%--
*********************************************************************************************************
Name: viewblk.jsp


This page is used to the info on a blanket po - View Blanket PO. This is an action item in the po app.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.po.*, psdi.app.po.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>


<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.po.ViewBlkHandler" />

<html>

<head>
<title>MAXIMO - Purchase Orders - View Blanket PO </title>


<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="View Blanket PO" />
<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="viewblk.jsp">
<%
	POBean rec = (POBean)Util.getRecordBean(pageContext);
	PORemote po = (PORemote)rec.getMbo();
	MXSession ms = (MXSession)session.getValue("MXSession");
%>

<!-- Search Grid 1 -->

    <psdi:grid id="grid3" colwidths="150,220,150,220,240" form="mainForm"   gridpadding="20" title="This page displays the costs that have been allocated against the current blanket agreement." border="true">

          <psdi:label text="Active From:" gridrow="1" gridcol="1" />
          <psdi:label text="<%=rec.getStartDate()%>"  adjleft="-66"  gridrow="1" gridcol="2" />

          <psdi:label text="To:" gridrow="1" gridcol="3" />
          <psdi:label text="<%=rec.getEndDate()%>"  adjleft="-114"   gridrow="1" gridcol="4"  />

          <psdi:label text="Total Cost:" gridrow="2" gridcol="1" />
          <psdi:label text="<%= rec.getTotalCost()%>"  adjleft="-66"  gridrow="2" gridcol="2" />

          <psdi:label text="Committed Cost:" gridrow="3" gridcol="1" />
          <psdi:label text="<%= \"\" + (MXFormat.doubleToString(po.getCommitedCost(),2, ms.getLocale()))%>"  adjleft="-66"  gridrow="3" gridcol="2" />

           <psdi:label text="Committed Releases:" gridrow="3" gridcol="3" />
          <psdi:label text="<%= po.getCommitedReleases()%>"  adjleft="-114"  gridrow="3" gridcol="4" />

           <psdi:label text="Uncommitted Cost:" gridrow="4" gridcol="1" />
           <psdi:label text="<%=  \"\" + (MXFormat.doubleToString(po.getUnCommitedCost(),2, ms.getLocale()))%>"  adjleft="-66"  gridrow="4" gridcol="2" />

           <psdi:label text="Uncommitted Releases:" gridrow="4" gridcol="3" />
          <psdi:label text="<%= po.getUnCommitedReleases()%>"  adjleft="-114"  gridrow="4" gridcol="4" />

          <psdi:label text="Amount Remaining:" gridrow="5" gridcol="1" />
          <psdi:label text="<%=  \"\" + (MXFormat.doubleToString(po.getAmountRemaining(),2, ms.getLocale()))%>"  adjleft="-66" gridrow="5" gridcol="2"  />


    <psdi:grid id="grid5" buttons="1" top="130" form="mainForm">
          <psdi:button text="OK" 		name="cancel" default="true" />
    </psdi:grid>
</psdi:grid>

</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\po\viewblk.jsp -->