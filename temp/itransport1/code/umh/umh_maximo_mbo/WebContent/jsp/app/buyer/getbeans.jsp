<!-- begin jsp\app\buyer\getbeans.jsp -->
<%-- 
*********************************************************************************************************
Name: getbeans.jsp
		
This page initialize all beans for buyer module

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="MR"  actionclass="psdi.jsp.app.buyer.Actions"/>

<psdi:usembosetbean scope="sacontext" id="req" 		mboname="MR" 	 classname="psdi.jsp.app.buyer.MRBean" />
<psdi:usembosetbean scope="sacontext" id="reqLine" 	parentmbo="req"  relationship="MRLINE" classname="psdi.jsp.app.buyer.MRLineBean" />


<%-- Set up the Beans for the table Queries --%>

<psdi:usembosetbean scope="sacontext" id="openReqs" 	mboname="MR" 	classname="psdi.jsp.app.buyer.MRBean"/>
<psdi:usembosetbean scope="sacontext" id="draftReqs"	mboname="MR" 	classname="psdi.jsp.app.buyer.MRBean"/>
<psdi:usembosetbean scope="sacontext" id="favReqs" 	mboname="MR" 	classname="psdi.jsp.app.buyer.MRBean"/>


<psdi:usembosetbean scope="sacontext" id="item" 	classname="psdi.jsp.app.buyer.ResultsBean"/>


<!-- end jsp\app\buyer\getbeans.jsp -->
