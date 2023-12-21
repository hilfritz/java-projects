
<!--   begin jsp\app\assignqu\main.jsp.    -->

<%--  
*********************************************************************************************************
Name: main.jsp

Labor Groups main form.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
 --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.assignqu.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="WOASSIGNMNTQUEUE" actionclass="psdi.jsp.app.assignqu.Actions" apprestrictions="SITEID = 'GLIDE'"/>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Labor Groups - Labor Group</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="155,100,360,175,190"	 form="mainForm"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Labor Group:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="woassignmntqueueid"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Labor Group Description"/>
            <psdi:textinput 	 label="Default Workflow Assignee:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="defaultassignee"	 displaytype="DEFAULT"	 applink="labor"	 lookup="laboronly"	 menutype="normal"/>
         </psdi:grid>
         <psdi:table	 form="mainForm"	 id="leadcraft_table"	 mbosetid="LeadCraft"	 parentmbo="rec"	 relationship="WOASSIGNMNTPARTY"	 rowsperpage="6"	 scope="sacontext"	 tabletype="editable"	 title="Labor Code" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No Labor Code found." >
               <psdi:columndefinition 	 dataattribute="resppartygroup"	 description="Code"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="laborparty.name"	 description="Description"	 showfilterfield="true"	 sortable="false"	 width="30%"/>
               <psdi:columndefinition 	 dataattribute="laborparty.phonenum"	 description="Direct Line"	 showfilterfield="true"	 sortable="false"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="laborparty.mobilephone"	 description="Mobile Phone"	 showfilterfield="true"	 sortable="false"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="laborparty.fax"	 description="Fax"	 showfilterfield="true"	 sortable="false"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="laborparty.pagepin"	 description="Email"	 showfilterfield="true"	 sortable="false"	 width="25%"/>
               <psdi:columndefinition 	 dataattribute="resppartygroupseq"	 description="Sequence"	 width="5%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons3"	 buttons="1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid4"	 border="true"	 colwidths="100,110,300,110,110,110,140"	 form="mainForm"	 gridpadding="15" >
                  <psdi:textinput 	 label="Labor Code:"	 gridrow="1"	 gridcol="2"	 mbosetid="LeadCraft"	 mboattribute="resppartygroup"	 displaytype="DEFAULT"	 applink="labor"	 defaultfocus="true"	 lookup="labor"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="LeadCraft"	 mboattribute="laborparty.name"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 title="Description:"/>
                  <psdi:textinput 	 label="Sequence:"	 gridrow="1"	 gridcol="7"	 mbosetid="LeadCraft"	 mboattribute="resppartygroupseq"	 displaytype="STATE"/>
                  <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm"	 top="40" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm2" >
         <psdi:table	 form="mainForm2"	 id="alternates_table"	 mbosetid="Alternates"	 parentemptytitle="Alternates"	 parentmbo="LeadCraft"	 relationship="ALTERNATES"	 rowsperpage="6"	 scope="sacontext"	 tabletype="editable"	 title="Alternates For {0}"	 titleattributes="resppartygroup"	 vspacing="-10" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No alternates found." >
               <psdi:columndefinition 	 dataattribute="respparty"	 description="Code"/>
               <psdi:columndefinition 	 dataattribute="laboralternate.name"	 description="Description"	 showfilterfield="true"	 sortable="false"/>
               <psdi:columndefinition 	 dataattribute="laboralternate.calnum"	 description="Calendar"	 showfilterfield="true"	 sortable="false"/>
               <psdi:columndefinition 	 dataattribute="resppartyseq"	 description="Sequence"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons5"	 buttons="1"	 form="mainForm2" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid5"	 border="true"	 colwidths="100,110,300,110,110,110,140"	 form="mainForm2"	 gridpadding="15" >
                  <psdi:textinput 	 label="Code:"	 gridrow="1"	 gridcol="2"	 mbosetid="Alternates"	 mboattribute="respparty"	 displaytype="DEFAULT"	 applink="labor"	 defaultfocus="true"	 lookup="labor"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="Alternates"	 mboattribute="laboralternate.name"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 title="Description:"/>
                  <psdi:textinput 	 label="Calendar:"	 gridrow="1"	 gridcol="5"	 mbosetid="Alternates"	 mboattribute="laboralternate.calnum"	 displaytype="DEFAULT"	 readonly="true"/>
                  <psdi:textinput 	 label="Sequence:"	 gridrow="1"	 gridcol="7"	 mbosetid="Alternates"	 mboattribute="resppartyseq"	 displaytype="DEFAULT"/>
                  <psdi:grid 	 id="TblButtons6"	 buttons="3"	 form="mainForm2"	 top="40" >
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

<!--   end jsp\app\assignqu\main.jsp.    -->
