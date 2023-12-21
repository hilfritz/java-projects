
<!--                     begin jsp\app\emlab\main.jsp.             -->

<%--                    
*********************************************************************************************************
Name: main.jsp

Labor Main Form.
This page is used to create a new laborcode, view an existing laborcodes, and edit a laborcode.

author : adji
*********************************************************************************************************
          --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.labor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                      set, rec, query, bookmarks, tempforkey, & prefs beans           --%>
<psdi:standardappsets mboname="LABOR" actionclass="psdi.jsp.app.labor.Actions"  apprestrictions="PRIMARYSITEID = 'EMAS'" >
<psdi:appdefault mboattribute="IS_CONTRACTOR" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>
<html>
   <head>
<title>MAXIMO - Labor - Labor</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                    Main Labor Section          -->

         <!--                     Search Grid 1           -->
         <psdi:grid 	 id="grid1"	 border="true"	 height="200"	 left="15"	 vspacing="-10" >
            <psdi:grid 	 id="grid2"	 colwidths="150,114,334,200,150"	 form="mainForm" >
               <psdi:textinput 	 label="Labor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="laborcode"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="name"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Labor Description"/>
               <psdi:textinput 	 label="Type:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="type"	 lookup="positions"/>
               <psdi:textinput 	 label="Company:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="lab_company.company"/>
               <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="lab_company.name"	 displaytype="DESCRIPTION"	 readonly="true"	 title="Company Description"/>
               <psdi:textinput 	 label="Primary Site:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="primarysiteid"	 lookup="site"/>
               <psdi:textinput 	 label="Address:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address1"	 displaytype="ADDRESS"/>
               <psdi:textinput 	 label="Workflow e-mail notification:"	 gridrow="3"	 gridcol="5"	 mbosetid="rec"	 mboattribute="wfmailelection"	 lookup="valuelist"/>
               <psdi:textinput 	 label="Postal Code:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address4"	 displaytype="ZIP"/>
               <psdi:textinput 	 label="Workflow Delegate:"	 gridrow="4"	 gridcol="5"	 mbosetid="rec"	 mboattribute="delegate"	 displaytype="DEFAULT"	 lookup="laboronly"/>
               <psdi:textinput 	 label="Direct Line:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phonenum"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Mobile Phone:"	 gridrow="5"	 gridcol="5"	 mbosetid="rec"	 mboattribute="mobilephone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Fax:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fax"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Pager:"	 gridrow="6"	 gridcol="5"	 mbosetid="rec"	 mboattribute="pagerphone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="E-mail:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pagepin"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 label="Calendar:"	 gridrow="7"	 gridcol="5"	 mbosetid="rec"	 mboattribute="calnum"	 lookup="calendar"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="8"	 label="Contractor"	 mboattribute="IS_CONTRACTOR"	 mbosetid="rec"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                    end jsp\app\emlab\main.jsp            -->
