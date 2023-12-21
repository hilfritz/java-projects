
<!--             begin qbe.jsp.       -->

<%--             
*********************************************************************************************************
Name: qbe.jsp
  
This page is used to search by example.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
      --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 vspacing="-19" >
      <br>
      <psdi:grid 	 id="grid2"	 border="true" >
         <psdi:grid 	 id="grid3"	 colwidths="245,122,158,300"	 form="mainForm" >
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="WONUM"	 applink="tstwo"	 lookup="workorder"	 menutype="normal"	 query="true" size="40"/>
            <psdi:textinput 	 label="CCS Work Order No:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="CCS_WONUM"	 query="true"/>
            <psdi:textinput 	 label="JMS Received"	 gridrow="4"	 gridcol="2"	 mbosetid="set"	 mboattribute="JMS_RECVD"	 displaytype="YORN"	 query="true"/>
            <psdi:textinput 	 label="JMS Received Date From:"	 gridrow="5"	 gridcol="2"	 mbosetid="set"	 mboattribute="JMS_RECVD_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"	 title="From JMS Received Date Date:"/>
            <psdi:textinput 	 label="JMS Received Date To:"	 gridrow="5"	 gridcol="4"	 mbosetid="set"	 mboattribute="JMS_RECVD_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"	 title="From JMS Received Date Date:"/>
            <psdi:textinput 	 label="JMS Revision No:"	 gridrow="6"	 gridcol="2"	 mbosetid="set"	 mboattribute="JMS_REV_NUM"	 query="true"/>
            <psdi:textinput 	 label="JMS Status:"	 gridrow="7"	 gridcol="2"	 mbosetid="set"	 mboattribute="JMS_APPR"	 query="true"/>
            <psdi:textinput 	 label="JMS Remarks:"	 gridrow="8"	 gridcol="2"	 mbosetid="set"	 mboattribute="rmk_jms"	 displaytype="DESCRIPTION"	 query="true"/>
            <psdi:textinput 	 label="Payment Status:"	 gridrow="10"	 gridcol="2"	 mbosetid="set"	 mboattribute="CLAIM_STATUS"	 query="true"/>
            <psdi:textinput 	 label="Progressive Certificate of Payment No:"	 gridrow="11"	 gridcol="2"	 mbosetid="set"	 mboattribute="cop_num_progress"	 query="true"/>
            <psdi:textinput 	 label="Final Certificate of Payment No:"	 gridrow="12"	 gridcol="2"	 mbosetid="set"	 mboattribute="cop_num_final"	 query="true"/>
            <psdi:textinput 	 label="Payment Remarks:"	 gridrow="13"	 gridcol="2"	 mbosetid="set"	 mboattribute="DESCRIPTION"	 displaytype="DESCRIPTION"	 query="true"/>
            <psdi:textinput 	 label="Verified By:"	 gridrow="15"	 gridcol="2"	 mbosetid="set"	 mboattribute="verify_by"	 query="true"/>
            <psdi:textinput 	 label="Verification Remarks:"	 gridrow="16"	 gridcol="2"	 mbosetid="set"	 mboattribute="rmk_verify"	 displaytype="DESCRIPTION"	 query="true"/>
            <psdi:textinput 	 label="Verified Date From:"	 gridrow="17"	 gridcol="2"	 mbosetid="set"	 mboattribute="verify_date"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"	 title="From Verify Date:"/>
            <psdi:textinput 	 label="Verified Date To:"	 gridrow="17"	 gridcol="4"	 mbosetid="set"	 mboattribute="verify_date"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"	 title="To Verify Date:"/>
         </psdi:grid>
         <psdi:grid 	 id="grid6"	 buttons="2"	 form="mainForm" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--             end qbe.jsp.       -->
