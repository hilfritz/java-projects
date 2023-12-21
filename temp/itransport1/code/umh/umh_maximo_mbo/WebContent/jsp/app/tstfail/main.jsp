
<!--                 begin jsp\app\tstfail\main.jsp.           -->

<%--                
*********************************************************************************************************
Name: main.jsp

Failure Codes Main Form.


author : adji
*********************************************************************************************************
        --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.failure.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="FAILURELIST" actionclass="psdi.jsp.app.failure.Actions" apprestrictions="SITEID = 'TLS'">
<psdi:appdefault mboattribute="IS_DISABLED" defaultvalue="N"/>
<psdi:appdefault mboattribute="TO_ITPT" defaultvalue="N"/>
<psdi:appdefault mboattribute="EQPT_FAULT" defaultvalue="N" />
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
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="155,100,100,125,100,100,300"	 form="mainForm"	 height="89"	 vspacing="-10" >
            <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="failurecode"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="failurecode.description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Failure Class Description"/>
            <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="To i-Transport?"	 mboattribute="TO_ITPT"	 mbosetid="rec"	 title="To i-Transport?"/>
            <psdi:grid 	 id="grid5"	 border="true"	 colwidths="106,156"	 form="mainForm"	 height="89"	 left="718"	 title="Data Modified"	 top="0"	 vspacing="25" >
               <psdi:textinput 	 label="Modified By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="modified_by"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="modified_dt"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm"	 id="problem_table"	 mbosetid="problem"	 parentmbo="rec"	 relationship="CHILDREN"	 rowsperpage="10"	 tabletype="editable"	 title="Problems" >
            <psdi:appdefault mboattribute="type" defaultvalue="PROBLEM" /><psdi:appdefault mboattribute="IS_DISABLED" defaultvalue="N"/>
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No problems found." >
               <psdi:columndefinition 	 dataattribute="IS_DISABLED"	 description="Disabled"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Problem Code"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="failurecode.description"	 description="Description"	 showfilterfield="true"	 sortable="false"	 width="70%"/>
               <psdi:columndefinition 	 dataattribute="PRIORITY"	 description="Priority"	 width="10%"    />
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="125,113,99,318,115,210"	 form="mainForm"	 gridpadding="15" >
                  <psdi:textinput 	 label="Problem:"	 gridrow="1"	 gridcol="2"	 mbosetid="problem"	 mboattribute="failurecode"	 displaytype="DEFAULT"	 defaultfocus="true"	 lookup="failurecode"/>
                  <psdi:textinput 	 label="Description:"	 gridrow="1"	 gridcol="4"	 mbosetid="problem"	 mboattribute="failurecode.description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
                  <psdi:textinput 	 label="Priority:"	lookup="work_priority_tls"  gridrow="1"	 gridcol="6"	 mbosetid="problem"	 mboattribute="PRIORITY"	 displaytype="DEFAULT"	 defaultfocus="true"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Disabled"	 mboattribute="IS_DISABLED"	 mbosetid="problem"	 title="Disabled?"/>
                  <psdi:grid 	 id="TblButtons2"	 buttons="3"	 form="mainForm"	 top="50" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
      <br>
      <form	 action="main.jsp?delayedValidation=mainForm2"	 method="post"	 name="mainForm2" >
         <psdi:table	 form="mainForm2"	 id="cause_table"	 mbosetid="cause"	 parentemptytitle="Causes"	 parentmbo="problem"	 relationship="CHILDREN"	 rowsperpage="10"	 tabletype="editable"	 title="Causes for {0}"	 titleattributes="failurecode"	 vspacing="-10" >
            <psdi:appdefault mboattribute="type" defaultvalue="CAUSE" />
            <psdi:appdefault mboattribute="EQPT_FAULT" defaultvalue="N" />
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No causes found." >
               <psdi:columndefinition 	 dataattribute="EQPT_FAULT"	 description="Equipment Fault"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Cause"	 width="25%"/>
               <psdi:columndefinition 	 dataattribute="failurecode.description"	 description="Description"	 showfilterfield="true"	 sortable="false"	 width="50%"/>
			   <psdi:columndefinition 	 dataattribute="IS_DISABLED"	 description="Check to Disable"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm2" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <!--psdi:grid 	 id="grid3"	 border="true"	 colwidths="125,130,100,300,150,175"	 form="mainForm2"	 gridpadding="15" -->
			   <psdi:grid 	 id="grid3"	 border="true"	 colwidths="125,113,99,318,115,210"	 form="mainForm2"	 gridpadding="15" >
                  <psdi:textinput 	 label="Cause:"	 gridrow="1"	 gridcol="2"	 mbosetid="cause"	 mboattribute="failurecode"	 displaytype="DEFAULT"	 defaultfocus="true"	 />
                  <psdi:textinput 	 label="Description:"	 gridrow="1"	 gridcol="4"	 mbosetid="cause"	 mboattribute="failurecode.description"	 displaytype="DESCRIPTION"	 lookup="longdesc"  />
                  <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Equipment Fault:"	 mboattribute="EQPT_FAULT"	 mbosetid="cause"	 />
				   <psdi:checkbox 	 gridcol="6"	 gridrow="1"	 label="Check to Disable:"	 mboattribute="IS_DISABLED"	 mbosetid="cause"	 />
                  <psdi:grid 	 id="TblButtons2"	 buttons="3"	 form="mainForm2"	 top="50" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row" />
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
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm3" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="125,130,100,300,150,175"	 form="mainForm3"	 gridpadding="15" >
                  <psdi:textinput 	 label="Remedy:"	 gridrow="1"	 gridcol="2"	 mbosetid="remedy"	 mboattribute="failurecode"	 displaytype="DEFAULT"	 defaultfocus="true"	 />
                  <psdi:textinput 	 label="Description:"	 gridrow="1"	 gridcol="4"	 mbosetid="remedy"	 mboattribute="failurecode.description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
                  <psdi:grid 	 id="TblButtons2"	 buttons="3"	 form="mainForm3"	 top="30" >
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

<!--                 end jsp\app\tstfail\main.jsp.           -->
