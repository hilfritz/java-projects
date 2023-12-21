<!-- begin getbeans.jsp -->

<%-- 
*********************************************************************************************************
Name: getbeans.jsp
		
This page initialize all beans for the application

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%--  set, rec, query, bookmarks, tempforkey beans --%>

<psdi:standardappsets mboname="KPI" />

<%-- MaxApps bean to look up App Description for DetailMenu --%>
<psdi:usembosetbean scope="sacontext" id="maxapps" mboname="MAXAPPS" classname="psdi.jsp.beans.MboSetBean" />

<psdi:usembosetbean scope="sacontext" id="system" mboname="LOCSYSTEM" classname="psdi.jsp.beans.MboSetBean" />

<!-- end getbeans.jsp -->