
<!--         begin jsp\app\tstjp\main.jsp.       -->

<%--        
*********************************************************************************************************
Name: main.jsp

Job Plans Main Form.
This page is used to provide a list of the Tasks, materials, labor, and tools required for a job.

author : adji
*********************************************************************************************************
    --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.jobplan.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
<%@ include file="../../common/system/header.jsp" %>

<%--          set, rec, query, bookmarks, tempforkey, & prefs beans     --%>
<psdi:standardappsets mboname="JOBPLAN" actionclass="psdi.jsp.app.jobplan.Actions"/>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Job Plans - Job Plan</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="outergrid1"	 border="true"	 colwidths="980"	 form="mainForm"	 height="100"	 left="15"	 vspacing="-10" >
            <psdi:grid 	 id="grid1"	 colwidths="100,110,300,165,140,150"	 form="mainForm" >
               <psdi:textinput 	 label="Job Plan:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="jpnum"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Job Plan Description"/>
            </psdi:grid>
            <psdi:grid 	 id="grid2"	 colwidths="100,110,140,120,125,370"	 form="mainForm" >
               <psdi:textinput 	 label="Supervisor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="supervisor"	 applink="labor"	 lookup="labor"	 menutype="normal"/>
               <psdi:textinput 	 label="WO Priority:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="priority"/>
               <psdi:textinput 	 label="Duration:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="jpduration"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm"	 id="jpop_table"	 mbosetid="JPTask"	 orderby="tasksequence"	 parentmbo="rec"	 relationship="JOBTASK"	 rowsperpage="6"	 tabletype="editable"	 title="Job Plan Tasks" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No job plan tasks found." >
               <psdi:columndefinition 	 dataattribute="tasksequence"	 description="Sequence"	 width="75"/>
               <psdi:columndefinition 	 dataattribute="jptask"	 description="Task ID"	 width="75"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Description"/>
               <psdi:columndefinition 	 dataattribute="taskduration"	 description="Duration"/>
            </psdi:tablebody>
            <psdi:grid 	 id="buttongrid1"	 buttons="1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="outergrid2"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="grid4"	 colwidths="90,100,300,90,100,100,110,80"	 form="mainForm" >
                     <psdi:textinput 	 label="Task ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="JPTask"	 mboattribute="jptask"/>
                     <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="JPTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 lookup="longdesc"	 title="Description:"/>
                     <psdi:textinput 	 label="Sequence:"	 gridrow="1"	 gridcol="6"	 mbosetid="JPTask"	 mboattribute="tasksequence"/>
                  </psdi:grid>
                  <psdi:grid 	 id="grid4"	 colwidths="90,100,90,100,100,100,360"	 form="mainForm" >
                     <psdi:textinput 	 label="Duration:"	 gridrow="1"	 gridcol="2"	 mbosetid="JPTask"	 mboattribute="taskduration"	 displaytype="TIMEDURATION"/>
                  </psdi:grid>
                  <psdi:grid 	 id="buttongrid2"	 buttons="3"	 form="mainForm" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>

      <%--        

      <form  action="main.jsp"  method="post"  name="mainForm2" >
         <psdi:tabgroup id="jobplan" tabcount="3" type="table" param="tabletab" width ="341" left="15" >
     <psdi:tab
   default="true"
   tabid="labor"
   text="Labor"
   href="main.jsp?tabletab=labor" />

  <psdi:tab
   default="true"
   tabid="materials"
   text="Materials"
   href="main.jsp?tabletab=materials" />

  <psdi:tab
   default="true"
   tabid="tools"
   text="Tools"
   href="main.jsp?tabletab=tools" />
 </psdi:tabgroup>
         <psdi:tabbody tabgroup="jobplan" tabid="labor" include="mainlabor.jsp"/>
         <psdi:tabbody tabgroup="jobplan" tabid="materials" include="mainmaterials.jsp" />
         <psdi:tabbody tabgroup="jobplan" tabid="tools" include="maintools.jsp" />
      </form>
      
      
    --%>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--         end jsp\app\tstjp\main.jsp.       -->
