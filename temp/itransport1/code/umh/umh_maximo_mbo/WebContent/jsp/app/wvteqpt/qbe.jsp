
<!--           begin jsp\app\equipmnt\qbe.jsp.      -->

<%--          
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for an equipment.  It is the main page of the Equipment search.

Copyright MRO.com, Inc.
*********************************************************************************************************
      --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 height="450"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 border="true"	 colwidths="960"	 left="8"	 vspacing="-3" >
         <psdi:grid 	 id="grid3"	 colwidths="115,118,290,152,140,135"	 form="mainForm" >
         	<psdi:textinput 	 label="Equipment:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="EQNUM"	 displaytype="DEFAULT"	 query="true"	 title="Equipment"/>
            
            <psdi:textinput 	 label="Equipment Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="set"	 mboattribute="EQCode"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="set"	 mboattribute="description"	 displaytype="DESCRIPTION"	 query="true"	 title="Equipment Description"/>
            <psdi:label 	 align="center"	 gridcol="5"	 gridrow="1"	 style="bold"	 text="From"/>
            <psdi:label 	 align="center"	 gridcol="6"	 gridrow="1"	 style="bold"	 text="To"/>
            <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="location"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="set"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 query="true"	 title="Location Description"/>
            <psdi:textinput 	 label="Installation Date:"	 gridrow="2"	 gridcol="5"	 mbosetid="set"	 mboattribute="installdate"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
            <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="set"	 mboattribute="installdate"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
            <psdi:textinput 	 label="Commissioning Date:"	 gridrow="3"	 gridcol="5"	 mbosetid="set"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
            <psdi:textinput 	 gridrow="3"	 gridcol="6"	 mbosetid="set"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
            <psdi:textinput 	 label="Equipment Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="set"	 mboattribute="eqpt_typ"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Decommissioning Date:"	 gridrow="4"	 gridcol="5"	 mbosetid="set"	 mboattribute="DECOMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
            <psdi:textinput 	 gridrow="4"	 gridcol="6"	 mbosetid="set"	 mboattribute="DECOMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"	 title="Modified Date"/>
            <psdi:textinput 	 label="Failure Class:"	 gridrow="5"	 gridcol="2"	 mbosetid="set"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 displaytype="DEFAULT"	 applink="failure"	 lookup="failureclass"	 menutype="normal"	 query="true"	 title="Failure Class"/>
            <psdi:textinput 	 label="Modified Date:"	 gridrow="5"	 gridcol="5"	 mbosetid="set"	 mboattribute="changedate"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
            <psdi:textinput 	 gridrow="5"	 gridcol="6"	 mbosetid="set"	 mboattribute="changedate"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
            <psdi:textinput 	 label="Contract Route:"	 gridrow="6"	 gridcol="2"	 mbosetid="set"	 mboattribute="CNTRT_ROUTE_FLG"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Serial No:"	 gridrow="7"	 gridcol="2"	 mbosetid="set"	 mboattribute="serialnum"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Installation System ID:"	 gridrow="7"	 gridcol="4"	 mbosetid="set"	 mboattribute="INSTL_CTRT"	 displaytype="DEFAULT"	 	 query="true"/>
            <psdi:textinput 	 label="Subcontractor:"	 gridrow="8"	 gridcol="2"	 mbosetid="set"	 mboattribute="SUBCONTRACTOR"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Maintenance System ID:"	 gridrow="8"	 gridcol="4"	 mbosetid="set"	 mboattribute="MAINT_CTRT"	 displaytype="DEFAULT"	 	 query="true"/>
            <psdi:textinput 	 label="MT Code:"	 gridrow="8"	 gridcol="6"	 mbosetid="set"	 mboattribute="MT_CODE"	 displaytype="DEFAULT" query="true"/>
            
            <psdi:textinput 	 label="Asset Cost:"	 gridrow="9"	 gridcol="2"	 mbosetid="set"	 mboattribute="ASSET_COST"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Telco Number:"	 gridrow="9"	 gridcol="4"	 mbosetid="set"	 mboattribute="TELCO_NO"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Modified By:"	 gridrow="9"	 gridcol="6"	 mbosetid="set"	 mboattribute="changeby"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="PUB Acc no:"	 gridrow="10"	 gridcol="2"	 mbosetid="set"	 mboattribute="PUB_ACC_NUM"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="NPark Number:"	 gridrow="10"	 gridcol="4"	 mbosetid="set"	 mboattribute="NPARKNUMBER"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Meter Marking:"	 gridrow="10"	 gridcol="6"	 mbosetid="set"	 mboattribute="KM_MARKING"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Power Grid Number:"	 gridrow="11"	 gridcol="2"	 mbosetid="set"	 mboattribute="PUB_ACC_NUM"	 displaytype="DEFAULT"	 query="true"/>
            <!--psdi:textinput 	 label="Lamp Post No:"	 gridrow="11"	 gridcol="4"	 mbosetid="set"	 mboattribute="LAMP_POST_NUM"	 displaytype="DEFAULT"	 query="true"/-->
            <!--psdi:textinput 	 label="Expressway"	 gridrow="11"	 gridcol="6"	 mbosetid="set"	 mboattribute="EXPRESSWAYCODE"	 displaytype="DEFAULT"	 query="true"/-->
         </psdi:grid>
         <psdi:grid 	 id="grid5"	 buttons="2"	 colwidths="960"	 form="mainForm" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--           end jsp\app\equipmnt\qbe.jsp.      -->
