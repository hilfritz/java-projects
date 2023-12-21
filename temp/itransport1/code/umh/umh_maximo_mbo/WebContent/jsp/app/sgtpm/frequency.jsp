
<!--         begin jsp\app\sgtpm\frequency.jsp.       -->

<%--        
*********************************************************************************************************
Name: main.jsp

PM's Frequency Tab.
This page is used to interact with frequency based columns for a pm.

author : adji
*********************************************************************************************************
    --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Preventive Maintenance - Frequency</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="frequency.jsp"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="118,110,752"	 form="mainForm"	 height="269"	 left="15" >
            <psdi:textinput 	 label="PM:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmnum"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="376"	 height="149"	 title="Time-based PMs"	 top="47" >
               <psdi:grid 	 id="grid3"	 colwidths="115,135"	 form="mainForm"	 left="47"	 top="35" >
                  <psdi:textinput 	 label="Frequency:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="frequency"/>
                  <psdi:textinput 	 label="Frequency Units:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="frequnit"	 lookup="valuelist"/>
                  <psdi:textinput 	 label="Next Due Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="nextdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
            </psdi:grid>
            <psdi:grid 	 id="grid4"	 border="true"	 colwidths="620"	 height="222"	 left="360"	 title="Work Order Generation Information"	 top="47" >
               <psdi:grid 	 id="grid5"	 colwidths="148,150,150,100"	 form="mainForm"	 left="10"	 vspacing="-30" >
                  <psdi:textinput 	 label="First Start Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="firstdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Sequenced?"	 mboattribute="jpseqinuse"	 mbosetid="rec"/>
                  <psdi:textinput 	 label="Last Target Start Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="laststartdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Counter:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="pmcounter"	 readonly="true"/>
                  <psdi:textinput 	 label="Last Completion Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="lastcompdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid5A"	 colwidths="148,100,200,100"	 form="mainForm"	 left="10"	 vspacing="-30" >
                  <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Use Frequency For Scheduling?"	 mboattribute="usefrequency"	 mbosetid="rec"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Use Target Start?"	 mboattribute="usetargetdate"	 mbosetid="rec"/>
               </psdi:grid>
            </psdi:grid>
            <psdi:grid 	 id="grid6"	 border="true"	 colwidths="361"	 height="113"	 left="0"	 title="Override Due Date"	 top="156" >
               <psdi:grid 	 id="grid8"	 colwidths="147,130"	 form="mainForm"	 left="15"	 top="39"	 vspacing="-25" >
                  <psdi:textinput 	 label="Extended Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="extdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Adjust Next Due Date?"	 mboattribute="adjnextdue"	 mbosetid="rec"/>
               </psdi:grid>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--        end jsp\app\sgtpm\frequency.jsp      -->
