
<!--                 begin jsp\app\emloc\qbe.jsp.         -->

<%--                
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a location.  It is the main page of the locations search.

author : adji
*********************************************************************************************************
        --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 height="450"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 border="true"	 vspacing="-3" >
         <psdi:grid 	 id="grid3"	 colwidths="232,115,209,233,161"	 form="mainForm" >
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="location"	 displaytype="DEFAULT"	 query="true"	 title="Location"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="set"	 mboattribute="description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 query="true"	 title="Location Description"/>
         </psdi:grid>
         <psdi:grid 	 id="grid4"	 colwidths="233,115,155,125,137,185"	 form="mainForm" >
            <psdi:textinput 	 label="Installation System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="INSTL_CTRT"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Intersection No:"	 gridrow="1"	 gridcol="4"	 mbosetid="set"	 mboattribute="INTERSEC_NUM"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Region:"	 gridrow="1"	 gridcol="6"	 mbosetid="set"	 mboattribute="parent"	 displaytype="DEFAULT"	 query="true"	 size="13"	 title="Location Parent"/>
            <psdi:textinput 	 label="Maintenance System ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="MAINT_CTRT"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Lease Line No:"	 gridrow="2"	 gridcol="4"	 mbosetid="set"	 mboattribute="LEASE_LINE_NUM"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Asset Code:"	 gridrow="2"	 gridcol="6"	 mbosetid="set"	 mboattribute="ASSET_NUM"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Junction Type:"	 gridrow="3"	 gridcol="2"	 mbosetid="set"	 mboattribute="JUNC_TYP"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Power Supply Acct No:"	 gridrow="3"	 gridcol="4"	 mbosetid="set"	 mboattribute="PUB_ACC_NUM"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Pavement Type:"	 gridrow="3"	 gridcol="6"	 mbosetid="set"	 mboattribute="PAVE_TYP"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Re-cabling Contractor:"	 gridrow="4"	 gridcol="2"	 mbosetid="set"	 mboattribute="RECABLING_CTRTR"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Feeder Cable Laid:"	 gridrow="4"	 gridcol="4"	 mbosetid="set"	 mboattribute="FEEDER_CABLE"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="% of R Pavement"	 gridrow="4"	 gridcol="6"	 mbosetid="set"	 mboattribute="PCT_R_PAVE"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Monitoring Level:"	 gridrow="5"	 gridcol="2"	 mbosetid="set"	 mboattribute="JUNC_MON_LVL"	 displaytype="DEFAULT"	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid5"	 colwidths="233,130,20,135"	 form="mainForm" >
            <psdi:label 	 align="center"	 gridcol="2"	 gridrow="1"	 style="bold"	 text="From"/>
            <psdi:label 	 align="center"	 gridcol="4"	 gridrow="1"	 style="bold"	 text="To"/>
            <psdi:textinput 	 label="Installation Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
            <psdi:textinput 	 gridrow="2"	 gridcol="4"	 mbosetid="set"	 mboattribute="INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
            <psdi:textinput 	 label="Commissioning Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="set"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
            <psdi:textinput 	 gridrow="3"	 gridcol="4"	 mbosetid="set"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
            <psdi:textinput 	 label="Decommissioning Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="set"	 mboattribute="DECOMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
            <psdi:textinput 	 gridrow="4"	 gridcol="4"	 mbosetid="set"	 mboattribute="DECOMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid6"	 buttons="2"	 colwidths="960"	 form="mainForm" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--                 end jsp\app\emloc\qbe.jsp.         -->
