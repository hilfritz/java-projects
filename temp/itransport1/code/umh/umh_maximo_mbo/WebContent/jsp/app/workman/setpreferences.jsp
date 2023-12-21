<!-- begin jsp\app\workman\setpreferences.jsp. -->
<%--
*********************************************************************************************************
Name: setpreferences.jsp

Assignment Manager Set Preferences Form.
Allows the user to set preferences relating to the calculation of work priority, the response 
time for given priority values, and the action to take re: how the status of the parent work 
order should be set upon completion of all that work order's assignments.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext"  mboname="pricalc"   	id="pricalc"     actionset="true"  />
<psdi:usembosetbean scope="sacontext"  mboname="workpriority"   id="woprior"     actionset="true"  />

<%-- ****
     We have intentionally left out the "class" attribute in the following tag.  There does 
     exist a class called MaxVarInputSetBean, but we must not use it here.  If it were used, 
     the framework would wind up calling the wrong setup method (a Site-level one rather than 
     an Org-level one).  The workaround is to leave this bean as a generic MboSetBean.  It 
     turns out that when this is done, the correct setup is called, thereby allowing this 
     functionality to work.
--%>
<psdi:usembosetbean   scope="sacontext"  id="virtualset"  parentmbo="rec"  relationship="MAXVARINPUT"  />

<psdi:handlerequest classname="psdi.jsp.app.workman.AMSetPrefsHandler" />


<html>
<head>
	<title>MAXIMO - Assignment Manager -  Set Preferences</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Set Preferences" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
      <table width="100%" align="center">
            <tr>
                  <td width="3%" valign="top">
                  <IMG border="0" SRC="../../images/icon_details.gif">
                  </td>
                  <td class="help" >
                     <li>To change the formula used to calculate priority, click a row to select it, then click the Selected check box. </li>
                     <li>To modify Work Priority Response Times, click a row to select it, then edit the field. </li>
                     <li>To finish click OK. </li>
                  </td>
            </tr>
      </table>
</psdi:helpgrid>


<form name="mainForm" method="post" action="setpreferences.jsp?delayedValidation=mainForm">


<psdi:grid id="grid1" left="15" border="true" >

	<psdi:table id="calcpriority_table"
		mbosetid="pricalc"
		tabletype="editablenodetails"  
		rowsperpage="6"
  		title = "Work Priority Calculation"  
		form="mainForm" >

		<psdi:tablebody norowmsg="No priority formulas found." >
			<psdi:columndefinition  description="Formula"  	 width="480"	dataattribute="formula"   sortable="false"  />
			<psdi:columncheckbox    description="Selected"   width="480"	mboattribute="selected"   sortable="false"  styledata="text-align:center"  />
		</psdi:tablebody>

	</psdi:table>


	<psdi:table id="workpriority_table"
		mbosetid="woprior"
		tabletype="editablenodetails"  
		rowsperpage="6"
  		title = "Work Priority Response Time" 
  		vspacing="10"
		form="mainForm" >

		<psdi:tablebody norowmsg="No work priority/response times found." >
			<psdi:columntextinput description="Work Priority"  	 width="480"	mboattribute="priority"        sortable="false"   />
			<psdi:columntextinput description="Minutes to Respond" 	 width="480"	mboattribute="responsetime"    sortable="false"   />
		</psdi:tablebody>

	</psdi:table>


	<psdi:radiobuttongroup height="100" colwidths="360,300,300" left="9"  vspacing="5" id="assigncomplete" title="On Finish Assignment" border="true" mbosetid="virtualset" form="mainForm"  mboattribute="WOSTATUSONASNTCOMP"  >
		<psdi:radiobutton 	gridrow="1" gridcol="2" value="COMPLETE" text="Complete Work Order"/>
		<psdi:radiobutton 	gridrow="2" gridcol="2" value="CLOSE" text="Close Work Order"/>
	</psdi:radiobuttongroup>


	<psdi:grid id="grid2" buttons="2" form="mainForm">
		<psdi:button text="OK" 	name="ok" default="true" />
		<psdi:button text="Cancel" name="cancel" default="true" />
	</psdi:grid>

</psdi:grid>



</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\workman\setpreferences.jsp -->
