
<!--   begin jsp\app\tstpm\jobplanseq.jsp.    -->

<%--  
*********************************************************************************************************
Name: main.jsp

PM's Job Plan Sequence.
This page is used to work with pm sequences.

author : adji
*********************************************************************************************************
 --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Preventive Maintenance - Job Plan Sequence</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="jobplanseq.jsp"	 method="post"	 name="mainForm" >

         <!--  Main PM Section -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="118,110,752"	 form="mainForm"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="PM:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmnum"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
         </psdi:grid>
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="118,110,752"	 form="mainForm"	 left="15"	 vspacing="-15" >
            <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 applink="location"	 lookup="locations"	 menutype="eqloc"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="locations.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"/>
            <psdi:textinput 	 label="Next Job Plan:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="jpnum"	 applink="jobplan"	 lookup="jobplan"	 menutype="normal"/>
            <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="jobplan.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"/>
         </psdi:grid>
         <psdi:table	 form="mainForm"	 id="sequence_table1"	 mbosetid="PMSequence"	 parentmbo="rec"	 relationship="PMSEQUENCE"	 rowsperpage="7"	 tabletype="editable"	 title="Job Plan Sequence" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No job plan sequences found." >
               <psdi:columndefinition 	 dataattribute="jpnum"	 description="Job Plan"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="jobplan.description"	 description="Description"	 sortable="false"/>
               <psdi:columndefinition 	 dataattribute="interval"	 description="Seq"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="buttongrid1"	 buttons="1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid7"	 border="true"	 colwidths="120,110,300,120,330"	 form="mainForm"	 gridpadding="15" >
                  <psdi:textinput 	 label="Job Plan:"	 gridrow="1"	 gridcol="2"	 mbosetid="PMSequence"	 mboattribute="jpnum"	 displaytype="DEFAULT"	 applink="jobplan"	 defaultfocus="true"	 lookup="jobplan"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="PMSequence"	 mboattribute="jobplan.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 title="Description:"/>
                  <psdi:textinput 	 label="Sequence:"	 gridrow="1"	 gridcol="5"	 mbosetid="PMSequence"	 mboattribute="interval"	 displaytype="PRIORITYOP"/>
                  <psdi:grid 	 id="buttongrid2"	 buttons="3"	 form="mainForm"	 top="40" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--  end jsp\app\tstpm\jobplanseq.jsp   -->
