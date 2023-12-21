
<!--                         begin jsp\app\emloc\qbe.jsp.             -->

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
         <psdi:grid 	 id="grid3"	 colwidths="247,158,321,63,161"	 form="mainForm" >
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="location"	 displaytype="DEFAULT"	 query="true"	 title="Location"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="set"	 mboattribute="description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 query="true"	 title="Location Description"/>
         </psdi:grid>
         <psdi:grid 	 id="grid4"	 colwidths="248,157,282,214,29,20"	 form="mainForm" >
            <psdi:textinput 	 label="Intersection No:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="INTERSEC_NUM"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Jn Monitoring Level:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="JUNC_MON_LVL"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="VIP:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="IS_VIP"	 displaytype="DEFAULT"	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid5"	 colwidths="249,126,30,146"	 form="mainForm" >
            <psdi:label 	 align="center"	 gridcol="2"	 gridrow="1"	 style="bold"	 text="From"/>
            <psdi:label 	 align="center"	 gridcol="4"	 gridrow="1"	 style="bold"	 text="To"/>
            <psdi:textinput 	 label="YES Last Entered Start Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="Y_Start_last"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
            <psdi:textinput 	 gridrow="2"	 gridcol="4"	 mbosetid="set"	 mboattribute="Y_Start_last"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
            <psdi:textinput 	 label="YES Last Entered End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="set"	 mboattribute="Y_End_last"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
            <psdi:textinput 	 gridrow="3"	 gridcol="4"	 mbosetid="set"	 mboattribute="Y_End_last"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
            <psdi:textinput 	 label="NO Last Entered Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="set"	 mboattribute="N_Date_last"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
            <psdi:textinput 	 gridrow="4"	 gridcol="4"	 mbosetid="set"	 mboattribute="N_Date_last"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
            <psdi:textinput 	 label="Last Entered Loops Reinstatement Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="set"	 mboattribute="LST_REINST_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"/>
            <psdi:textinput 	 gridrow="5"	 gridcol="4"	 mbosetid="set"	 mboattribute="LST_REINST_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid6"	 buttons="2"	 colwidths="960"	 form="mainForm" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--                         end jsp\app\emloc\qbe.jsp.             -->
