
<!--             begin jsp\app\emsc\qbe.jsp.       -->

<%--            
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a service contract.  It is the main page of the service contract search.

author : adji
*********************************************************************************************************
      --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 height="450"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 border="true"	 colwidths="180,111,52,242,129,121,127"	 form="mainForm"	 gridpadding="10"	 vspacing="-3" >

         <%--            
         <psdi:textinput   label="Equipment:"  gridrow="3"  gridcol="2"  mbosetid="set"  mboattribute="eqnum"  displaytype="DEFAULT"    query="true"/>
         <psdi:textinput   gridrow="3"  gridcol="3"  mbosetid="set"  mboattribute="equipment.description"  displaytype="DESCRIPTION"  query="true"/>
         <psdi:textinput   label="Equipment Type:"  gridrow="4"  gridcol="2"  mbosetid="set"  mboattribute="EQPT_TYP"  displaytype="DEFAULT"  query="true"/>
         <psdi:textinput   label="Location:"  gridrow="5"  gridcol="2"  mbosetid="set"  mboattribute="location"  displaytype="DEFAULT"  query="true"/>
         
         
      --%>
         <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="contract"	 displaytype="DEFAULT"	 query="true"/>
         <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="set"	 mboattribute="description"	 displaytype="DESCRIPTION"	 query="true"/>
         <psdi:textinput 	 label="Contractor:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="vendor"	 displaytype="DEFAULT"	 query="true"/>
         <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="set"	 mboattribute="companies.name"	 displaytype="DESCRIPTION"	 query="true"/>
         <psdi:textinput 	 label="Contract No:"	 gridrow="3"	 gridcol="2"	 mbosetid="set"	 mboattribute="VENDORSCONTRACTNUM"	 displaytype="DEFAULT"	 query="true"/>
         <psdi:textinput 	 label="Contract Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="set"	 mboattribute="CONTRACTTYPE"	 displaytype="DEFAULT"	 query="true"/>
         <psdi:label 	 align="center"	 gridcol="5"	 gridrow="4"	 style="bold"	 text="From"/>
         <psdi:label 	 align="center"	 gridcol="6"	 gridrow="4"	 style="bold"	 text="To"/>
         <psdi:textinput 	 label="Contract Start Date:"	 gridrow="5"	 gridcol="5"	 mbosetid="set"	 mboattribute="STR_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
         <psdi:textinput 	 gridrow="5"	 gridcol="6"	 mbosetid="set"	 mboattribute="STR_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
         <psdi:textinput 	 label="Contract End Date:"	 gridrow="6"	 gridcol="5"	 mbosetid="set"	 mboattribute="END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
         <psdi:textinput 	 gridrow="6"	 gridcol="6"	 mbosetid="set"	 mboattribute="END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
         <psdi:textinput 	 label="Contract DLP End Date:"	 gridrow="7"	 gridcol="5"	 mbosetid="set"	 mboattribute="EXP_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
         <psdi:textinput 	 gridrow="7"	 gridcol="6"	 mbosetid="set"	 mboattribute="EXP_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
         <psdi:textinput 	 label="Contract Extended Date:"	 gridrow="8"	 gridcol="5"	 mbosetid="set"	 mboattribute="EXT_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
         <psdi:textinput 	 gridrow="8"	 gridcol="6"	 mbosetid="set"	 mboattribute="EXT_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
         <psdi:textinput 	 label="Contract Extended DLP End Date:"	 gridrow="9"	 gridcol="5"	 mbosetid="set"	 mboattribute="EXT_EXP_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
         <psdi:textinput 	 gridrow="9"	 gridcol="6"	 mbosetid="set"	 mboattribute="EXT_EXP_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
         <psdi:textinput 	 label="Service Start Date:"	 gridrow="10"	 gridcol="5"	 mbosetid="set"	 mboattribute="SERV_STR_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
         <psdi:textinput 	 gridrow="10"	 gridcol="6"	 mbosetid="set"	 mboattribute="SERV_STR_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
         <psdi:textinput 	 label="Service End Date:"	 gridrow="11"	 gridcol="5"	 mbosetid="set"	 mboattribute="SERV_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
         <psdi:textinput 	 gridrow="11"	 gridcol="6"	 mbosetid="set"	 mboattribute="SERV_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
         <psdi:grid 	 id="grid3"	 buttons="2"	 form="mainForm"	 top="271" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--             end jsp\app\emsc\qbe.jsp.       -->
