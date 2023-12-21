<!--     begin jsp\app\wotrack\alreadyreported.jsp.    -->

<%--    
*************************************************************************************
Name:alreadyreported.jsp

This page will display a set of similar workorders that have been reported, and allow
the user to continue submitting the current request, or cancel it

Copyright 2000 MRO Software, Inc.
*************************************************************************************
  --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:usembosetbean scope="sacontext" id="dupWo" mboname="WORKORDER" classname="psdi.jsp.beans.MboSetBean" />
<psdi:handlerequest classname="ste.tls.jsp.app.wotrack.STEAlreadyRepHandler" />
<html>
   <head>
 <title>Work Orders -  Problem Already Reported</title>
 <link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <psdi:dialogtitle title="Problem Already Reported" />
      <%@ include file="../../common/system/menubar.jsp" %>
      <form	 action="alreadyreported.jsp"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 left="15" >
            <br>
            <br>
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="660,290"	 form="mainForm"	 gridpadding="1"	 left="15" >
               <psdi:label 	 adjleft="15"	 adjtop="-5"	 gridcol="1"	 gridrow="1"	 style="promptleft"	 text="The following are duplicate work orders!"/>
               <psdi:label 	 adjleft="15"	 adjtop="-5"	 gridcol="1"	 gridrow="2"	 style="promptleft"	 text="If you would like to approve your current work order, click Continue."/>
               <psdi:label 	 adjleft="15"	 adjtop="-5"	 gridcol="1"	 gridrow="3"	 style="promptleft"	 text=" Click Cancel to return; your work order will not be approved."/>
            </psdi:grid>
            <br>
            <br>
            <psdi:table	 form="mainForm"	 id="duplicates"	 mbosetid="dupWo"	 rowsperpage="15"	 scope="sacontext"	 title="Similar Work Requests Found" >
               <psdi:tablebody	 enablefilter="true"	 norowmsg="No similar work requests found." >
					<psdi:columndefinition description="Parent WO"     		dataattribute="parent"  />
					<psdi:columndefinition description="Work Order" 		dataattribute="wonum" width="9%"/>
					<psdi:columndefinition description="TS ID" 			dataattribute="location" />
					<psdi:columndefinition description="Intersection No" 			dataattribute="intersec_num" />
					<psdi:columndefinition description="Faulty DL Status" 		dataattribute="parent.description" />
			   		<psdi:columndefinition description="Det No" 		dataattribute="eqnum" />
					<psdi:columndefinition description="WO Status" 			dataattribute="status" />
					<psdi:columndefinition description="Priority"     		dataattribute="wopriority"  />
					<psdi:columndefinition description="Failure Class" 			dataattribute="rept_failurecode" />
					<psdi:columndefinition description="Notify Date" 			dataattribute="parent.notify_dt" />
			   		<psdi:columndefinition description="Created By" 		dataattribute="reportedby" />
			   		<psdi:columndefinition description="Created On" 		dataattribute="reportdate" />
					<psdi:columndefinition description="Originating WO"     dataattribute="parent.origin_wo"  />
               </psdi:tablebody>
            </psdi:table>
            <br>
            <br>
            <psdi:grid 	 id="grid6"	 buttons="2"	 form="mainForm"	 left="0" >
               <psdi:button 	 default="true"	 name="continue"	 text="Continue"/>
               <psdi:button 	 name="cancel"	 text="Cancel"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--     end jsp\app\wotrack\alreadyreported.jsp.    -->
