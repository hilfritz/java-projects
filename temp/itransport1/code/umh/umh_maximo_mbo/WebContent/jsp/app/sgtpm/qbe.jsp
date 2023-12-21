
<!--           begin jsp\app\sgtpm\qbe.jsp.      -->

<%--          
*********************************************************************************************************
Name: find.jsp

This page is used to search by example for a pm.  It is the main page of the pm tracking search.

author : adji
*********************************************************************************************************
     --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 height="450"	 left="17"	 vspacing="-19" >

      <!--          Main PM Section     -->
      <psdi:grid 	 id="grid3"	 border="true"	 colwidths="125,110,134,147,141,128,174"	 form="mainForm"	 vspacing="-3" >
         <psdi:textinput 	 label="PM:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="pmnum"	 query="true"/>
         <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="set"	 mboattribute="description"	 displaytype="DESCRIPTION"	 query="true"/>
         <psdi:textinput 	 label="System ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="contract"	 query="true"/>
         <psdi:label 	 align="center"	 gridcol="6"	 gridrow="2"	 style="bold"	 text="From"/>
         <psdi:label 	 align="center"	 gridcol="7"	 gridrow="2"	 style="bold"	 text="To"/>
         <psdi:textinput 	 label="Frequency:"	 gridrow="3"	 gridcol="2"	 mbosetid="set"	 mboattribute="frequency"	 displaytype="DEFAULT"	 query="true"/>
         <psdi:textinput 	 label="Frequency Units:"	 gridrow="3"	 gridcol="4"	 mbosetid="set"	 mboattribute="frequnit"	 displaytype="DEFAULT"	 lookup="valuelist"	 query="true"/>
         <psdi:textinput 	 label="Next Due Date:"	 gridrow="3"	 gridcol="6"	 mbosetid="set"	 mboattribute="nextdate"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
         <psdi:textinput 	 gridrow="3"	 gridcol="7"	 mbosetid="set"	 mboattribute="nextdate"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"	 title="Next Due Date"/>
         <psdi:textinput 	 label="PM Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="set"	 mboattribute="PM_TYP"	 query="true"/>
         <psdi:textinput 	 label="Expiry Date:"	 gridrow="4"	 gridcol="6"	 mbosetid="set"	 mboattribute="exp_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
         <psdi:textinput 	 gridrow="4"	 gridcol="7"	 mbosetid="set"	 mboattribute="exp_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"	 title="Next Due Date"/>
      </psdi:grid>

      <!--          Details Section     -->
      <psdi:grid 	 id="grid6"	 border="true"	 colwidths="142,141,137,139,164,123,113"	 form="mainForm"	 vspacing="-4" >
         <psdi:textinput 	 label="Work Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="worktype"	 lookup="worktype"	 query="true"/>
         <psdi:textinput 	 label="Supervisor:"	 gridrow="1"	 gridcol="5"	 mbosetid="set"	 mboattribute="PM10"	 query="true"/>
         <psdi:textinput 	 label="Work Order Status:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="wostatus"	 lookup="valuelist"	 query="true"/>
         <psdi:textinput 	 label="Lead Time (days):"	 gridrow="2"	 gridcol="5"	 mbosetid="set"	 mboattribute="leadtime"	 query="true"/>
         <psdi:grid 	 id="grid11"	 buttons="2"	 form="mainForm"	 top="62" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--           end jsp\app\sgtpm\qbe.jsp.      -->
