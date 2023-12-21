
<!--             begin jsp\app\tscfail\main.jsp.                       -->

<%--                                        
*********************************************************************************************************
Name: main.jsp

Failure Codes Main Form.


author : florence
*********************************************************************************************************
                    --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.failure.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="FAILURELIST" actionclass="psdi.jsp.app.failure.Actions" apprestrictions="SITEID = 'TSCAN'">
<psdi:appdefault mboattribute="IS_DISABLED" defaultvalue="N"/>
<psdi:appdefault mboattribute="TO_ITPT" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Failure Codes - Failure Codes</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="155,100,68,157,100,100,300"	 form="mainForm"	 height="89"	 vspacing="-10" >
            <psdi:grid 	 id="grid5"	 border="true"	 colwidths="146,150"	 form="mainForm"	 height="89"	 left="684"	 title="Data Modified"	 top="0"	 vspacing="25" >
               <psdi:textinput 	 label="Modified By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="modified_by"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="modified_dt"	 displaytype="DATETIME" readonly="true"/>
            </psdi:grid>
            <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="failurecode"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="failurecode.description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Failure Class Description"/>
            <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="To i-Transport"	 mboattribute="TO_ITPT"	 mbosetid="rec"	 title="To i-Transport?"/>
            <psdi:checkbox 	 gridcol="4"	 gridrow="2"	 label="Disabled"	 mboattribute="IS_DISABLED"	 mbosetid="rec"	 title="Disabled?"/>
         </psdi:grid>
         <psdi:table	 form="mainForm"	 id="problem_table"	 mbosetid="problem"	 parentmbo="rec"	 relationship="CHILDREN"	 rowsperpage="10"	 tabletype="editable"	 title="Problems" >
            <psdi:appdefault mboattribute="type" defaultvalue="PROBLEM" />
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No problems found." >
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Problem"	 width="25%"/>
               <psdi:columndefinition 	 dataattribute="failurecode.description"	 description="Description"	 showfilterfield="true"	 sortable="false"/>
               <psdi:columndefinition 	 dataattribute="modified_by"	 description="Modified By"	 />
               <psdi:columndefinition 	 dataattribute="modified_dt"	 description="Modified Date/Time"	 />
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="125,130,150,250,150,175"	 form="mainForm"	 gridpadding="15" >
                  <psdi:textinput 	 label="Problem:"	 gridrow="1"	 gridcol="2"	 mbosetid="problem"	 mboattribute="failurecode"	 displaytype="DEFAULT"	 defaultfocus="true"	 lookup="failurecode"/>
                  <psdi:textinput 	 label="Description:"	 gridrow="1"	 gridcol="4"	 mbosetid="problem"	 mboattribute="failurecode.description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="modified_by"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="modified_dt"	 displaytype="DATETIME" readonly="true"/>
                  <psdi:grid 	 id="TblButtons2"	 buttons="3"	 form="mainForm"	 top="50" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
      <form	 action="main.jsp?delayedValidation=mainForm2"	 method="post"	 name="mainForm2" >
         <psdi:table	 form="mainForm2"	 id="cause_table"	 mbosetid="cause"	 parentemptytitle="Causes"	 parentmbo="problem"	 relationship="CHILDREN"	 rowsperpage="10"	 tabletype="editable"	 title="Causes for {0}"	 titleattributes="failurecode"	 vspacing="-10" >
            <psdi:appdefault mboattribute="type" defaultvalue="CAUSE" />
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No causes found." >
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Cause"	 width="25%"/>
               <psdi:columndefinition 	 dataattribute="failurecode.description"	 description="Description"	 showfilterfield="true"	 sortable="false"/>
               <psdi:columndefinition 	 dataattribute="modified_by"	 description="Modified By"	 />
               <psdi:columndefinition 	 dataattribute="modified_dt"	 description="Modified Date/Time"	 />
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm2" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="125,130,150,250,150,175"	 form="mainForm2"	 gridpadding="15" >
                  <psdi:textinput 	 label="Cause:"	 gridrow="1"	 gridcol="2"	 mbosetid="cause"	 mboattribute="failurecode"	 displaytype="DEFAULT"	 defaultfocus="true"/>
                  <psdi:textinput 	 label="Description:"	 gridrow="1"	 gridcol="4"	 mbosetid="cause"	 mboattribute="failurecode.description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="modified_by"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="modified_dt"	 displaytype="DATETIME" readonly="true"/>
                  <psdi:grid 	 id="TblButtons2"	 buttons="3"	 form="mainForm2"	 top="50" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
      <form	 action="main.jsp?delayedValidation=mainForm3"	 method="post"	 name="mainForm3" >
         <psdi:table	 form="mainForm3"	 id="remedy_table"	 mbosetid="remedy"	 parentemptytitle="Remedies"	 parentmbo="cause"	 relationship="CHILDREN"	 rowsperpage="10"	 tabletype="editable"	 title="Remedies for {0}"	 titleattributes="failurecode"	 vspacing="-20" >
            <psdi:appdefault mboattribute="type" defaultvalue="REMEDY" />
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No remedies found." >
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Remedy"	 width="25%"/>
               <psdi:columndefinition 	 dataattribute="failurecode.description"	 description="Description"	 showfilterfield="true"	 sortable="false"/>
               <psdi:columndefinition 	 dataattribute="modified_by"	 description="Modified By"	 />
               <psdi:columndefinition 	 dataattribute="modified_dt"	 description="Modified Date/Time"	 />
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm3" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="125,130,150,250,150,175"	 form="mainForm3"	 gridpadding="15" >
                  <psdi:textinput 	 label="Remedy:"	 gridrow="1"	 gridcol="2"	 mbosetid="remedy"	 mboattribute="failurecode"	 displaytype="DEFAULT"	 defaultfocus="true"/>
                  <psdi:textinput 	 label="Description:"	 gridrow="1"	 gridcol="4"	 mbosetid="remedy"	 mboattribute="failurecode.description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="modified_by"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="modified_dt"	 displaytype="DATETIME" readonly="true"/>
                  <psdi:grid 	 id="TblButtons2"	 buttons="3"	 form="mainForm3"	 top="50" >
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

<!--          end jsp\app\tscfail\main.jsp.                       -->
