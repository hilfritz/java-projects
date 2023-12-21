
<!--       Begin jsp/common/workflow/completeassignment.jsp    -->

<%--      
*************************************************************************************

Name: completeassignment.jsp

This page displays the assignment date and description and a list of action radio
buttons from which the user may select.

*************************************************************************************
Copyright 2001 MRO Software, Inc. and MRO.com, Inc.
*************************************************************************************
   --%>
<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:handlerequest classname="psdi.jsp.common.workflow.Workflow" />
<psdi:usembosetbean id="completewf" parentmbo="rec" relationship="COMPLETEWF" actionset="true" classname="psdi.jsp.beans.CompleteWFMboSetBean"/>
<html>
   <head>
 <title>MAXIMO - Workflow - Complete Assignment</title>
 <link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <psdi:dialogtitle title="Complete Assignment" />
      <%@ include file="../../common/system/menubar.jsp" %>
      <br>
      <psdi:helpgrid id="help" cssclass="helpgrid">
      <table class="help" width="100%">
    <tr>
     <td width="3%" valign="top">
                                            <IMG border="0" SRC="../../images/icon_details.gif">
                                        </td>
     <td class="help">
                        Use this screen to perform your workflow assignment.
                        <li>Select the appropriate action and click the <b>OK</b> button to complete the assignment.</li>
     </td>
    </tr>
  </table>
      </psdi:helpgrid>
      <br>
      <form	 action="../../common/workflow/completeassignment.jsp"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="980"	 height="285" >
            <br>
            <br>
            <span style="position:absolute;left=27">
            <table>
   <TR>
    <TD nowrap class="prompt">Task Description:</td>
    <td nowrap width=500 align="left"><psdi:wfactiondisplay /></td>
    <TD width=10>&nbsp;</TD>
    <TD nowrap class="prompt"></td>
    <td nowrap align="left"></td>
   </TR>
  </table>
            </span>
            <psdi:radiobuttongroup 	 id="actionid"	 border="true"	 colwidths="800"	 form="mainForm"	 height="90"	 left="30"	 mboattribute="actionid"	 mbosetid="completewf"	 vspacing="20" >
               <psdi:wfactionradiobuttons gridrow="1" gridcol="1" />
            </psdi:radiobuttongroup>
            <br>
            <br>
            <psdi:grid 	 id="wfgrid1"	 colwidths="78,300"	 form="mainForm"	 vspacing="20" >
               <psdi:textinput 	 label="Memo:"	 gridrow="1"	 gridcol="2"	 mbosetid="completewf"	 mboattribute="MEMO"	 displaytype="DESCRIPTION"/>
            </psdi:grid>
            <br>
            <br>
            <br>
            <psdi:grid 	 id="wfgrid2"	 buttons="2"	 colwidths="980"	 form="mainForm" >
               <psdi:button 	 default="true"	 name="complete"	 text="OK"/>
               <psdi:button 	 name="cancel"	 text="Cancel"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--       End jsp/common/workflow/completeassignment.jsp    -->
