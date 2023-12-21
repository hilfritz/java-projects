
<!--   begin showlist.jsp.  -->

<%--   
*********************************************************************************************************
Name: showlist.jsp
  
Display current result set in a table format

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
 --%>
<%@ include file="../../common/system/header.jsp" %>
<br>
<form	 action="search.jsp?tabletab=results"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 vspacing="-20" >
      <br>
      <br>
      <psdi:table	 form="mainForm"	 headertitle="Records"	 id="showlist"	 mbosetid="set"	 rowsperpage="20"	 scope="sacontext"	 startrow="0"	 tabletype="results" >
         <psdi:tablebody	 norowmsg="No Work Orders Found." >
            <psdi:columndefinition 	 columntype="results"	 dataattribute="WONUM"	 description="Work Order"	 width="100"/>
            <psdi:columndefinition 	 dataattribute="ccs_wonum"	 description="CCS Work Order"	 width="100"/>
            <psdi:columndefinition 	 dataattribute="jms_appr"	 description="JMS Status"	 width="100"/>
            <psdi:columndefinition 	 dataattribute="rmk_jms"	 description="JMS Remarks"	 width="200"/>
            <psdi:columndefinition 	 dataattribute="claim_status"	 description="Payment Status"	 width="100"/>
            <psdi:columndefinition 	 dataattribute="description"	 description="Payment Remarks"/>
         </psdi:tablebody>
         <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="100"	 form="mainForm" >
            <psdi:tablebutton 	 buttontype="refine"	 default="true"	 text="Refine Results"/>
         </psdi:grid>
      </psdi:table>
      <br>
      <br>
      <br>
   </psdi:grid>
</form>

<!--   end showlist.jsp.  -->
