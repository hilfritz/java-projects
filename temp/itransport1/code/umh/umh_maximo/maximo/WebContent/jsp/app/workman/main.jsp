<!-- begin jsp\app\workman\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Assignment Manager Main Form.
This page is used to match specific Labor Codes with specific Work Order Assignments.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<%-- ****
     WmAssignment, the result set, is for the top table, the Work List; labor and calendarview 
     are for the second table, the Labor List; the actionpopupslist, SELWRKDATE, is for the 
     calendar popup used in the Select Work Date action.
--%>
<psdi:standardappsets mboname="WMASSIGNMENT"  actionclass="psdi.jsp.app.workman.Actions"   orderby="displaywonum,istask,taskid asc"  /> 

<psdi:usembosetbean scope="sacontext"  mboname="calendarview"   id="calendarview"  classname="psdi.jsp.app.workman.CalendarViewMboSetBean"  />
<psdi:usembosetbean scope="sacontext"  mboname="labor"   id="labor"  orderby="craft"  classname="psdi.jsp.app.workman.LaborMboSetBean"  />

<psdi:actionpopupslist actionslist="SELWRKDATE"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />


<html>

<%--  **** Note that ampower.css, not power.css, is used here.  This allows row coloring.  --%>
<head>
<title>MAXIMO - Assignment Manager - Assignment Manager</title>
<link rel=stylesheet type="text/css" href="../../css/ampower.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">


<%-- ****
     What follows places in icon, the simulated table title "Work List", two action buttons, 
     and a divider just above the Work List table.  The buttons are for filtering the Labor 
     List to match (the crafts of) the selected assignments and refreshing the Work List 
     table, respectively.
--%>
<psdi:grid id="grid1" border="false" height="15" style="background-color:white" left="2" vspacing="-13" >
	<div class="tabletitle" >
		<img     border="0"  style="border:none"  src="../../images/icon_worklisthdr.gif" alt="">
		&nbsp; 
   		Work List &nbsp; 
		<a  href="main.jsp?actions=matlablist"> 
			<img    src="../../images/btnicon_matchworktolabor.gif"   alt="Filter Labor to Match Work"  style="border:none" border="0"></a>
		&nbsp; 
		<img     border="0"  style="border:none"  src="../../images/divider_tableheader.gif" alt="">
		&nbsp; 
		<a   href="main.jsp?actions=amworefresh"> 
			<img name="amworefresh"   src="../../images/iconbtn_refresh.gif"   alt="Refresh Work List"  style="border:none" border="0"></a>
	</div>
</psdi:grid>


<%-- ****
     An AmTable is used here instead of a regular table so that the attributes valueattribute, 
     valueset, and colorset may be used, which allow individual rows to be colored based on 
     the contents of the column specified as the valueattribute.
--%>

<psdi:amtable id="assignments_table"
	mbosetid="set"
	tabletype="multiselect"
	rowsperpage="10"
	vspacing="-13"  
	valueattribute="calcpriority"
	valueset="0,2,4,6,8,9"
	colorset="amworklistrange1,amworklistrange2,amworklistrange3,amworklistrange4,amworklistrange5"
	form="mainForm" >
 
	<psdi:tablebody norowmsg="No assignments found." enablefilter="true">
		<psdi:columndefinition description="Work Order"  width="80"	dataattribute="displaywonum"     />
		<psdi:columndefinition description="Task ID"  	 width="40"	dataattribute="taskid"       />
		<psdi:columndefinition 	    columntype="returnrow"   width="20"  parameters="actions,row"  returnvalues="{gotowotrack}" image="../../images/btn_moveto.gif"  imagealttextkey="tooltip_gotowotrack"  /> 
		<psdi:columndefinition description="Description" width="280"	dataattribute="description"  />
		<psdi:columndefinition description="Craft" 	 width="60"	dataattribute="craft" 	     />
 		<psdi:columndefinition description="Labor Code"  width="100"	dataattribute="laborcode"    />
		<psdi:columndefinition description="Scheduled Date" width="100"	dataattribute="scheduledate" />
		<psdi:columndefinition description="Hours" 	 width="60"	dataattribute="laborhrs"     />
		<psdi:columndefinition description="Equipment" 	 width="60"	dataattribute="eqnum" 	     />
		<psdi:columndefinition description="Location" 	 width="80"	dataattribute="location"     />
 		<psdi:columndefinition description="Priority" 	 width="60" 	dataattribute="calcpriority"   />
 		<psdi:columndefinition description="Status" 	 width="80" 	dataattribute="assignstatus" />
	</psdi:tablebody>
</psdi:amtable>


<br>


<%-- ****
     This is an invisible grid and textinput field.  They're required for the Select 
     Workdate functionality.  
--%>
<psdi:grid id="grid2" style="position:absolute; top:40; left:20" colwidths="10,10"  form="mainForm" 	left="8">
      <psdi:textinput gridrow="1" gridcol="2"	   mboattribute="workdate"	mbosetid="calendarview" />
</psdi:grid>


<%-- ****
     This code retrieves the dates that make up the current 7-day range from the calendarview 
     object.  The dates are then used as column titles in the Labor List below.  (It's the 
     AmTable with id="select_table"
--%>
<% HttpServletRequest requesttmp = (HttpServletRequest)pageContext.getRequest();
		SAContext sactmp = SAContext.get(requesttmp);
		MboSetBean calendarviewtmp = (MboSetBean) sactmp.getValue("calendarview");
		String date1 = (String) calendarviewtmp.getString("day1");
            	String date2 = (String) calendarviewtmp.getString("day2");
            	String date3 = (String) calendarviewtmp.getString("day3");
            	String date4 = (String) calendarviewtmp.getString("day4");
            	String date5 = (String) calendarviewtmp.getString("day5");
            	String date6 = (String) calendarviewtmp.getString("day6");
            	String date7 = (String) calendarviewtmp.getString("day7");
%>


<%-- ****
     What follows places in icon, the simulated table title "Labor List", two action buttons, 
     and a divider just above the Labor List table.  The buttons are for filtering the Work 
     List to match (the crafts of) the selected Labor Codes and refreshing the Labor List 
     table, respectively.
--%>
<psdi:grid id="grid1" border="false" height="15" style="background-color:white" left="2" vspacing="-22" >
	<div class="tabletitle" >
		<img     border="0"  style="border:none"  src="../../images/icon_laborlisthdr.gif" alt="">
		&nbsp; 
   		Labor List &nbsp; 
		<a   href="main.jsp?actions=matwolist"  > 
			<img    src="../../images/btnicon_matchlabortowork.gif"   alt="Filter Work to Match Labor"  style="border:none"  border="0"  ></a>

		&nbsp; 
		<img     border="0"  style="border:none"  src="../../images/divider_tableheader.gif" alt="">
		&nbsp; 
		<a   href="main.jsp?actions=amlabrefresh"> 
			<img  name="amlabrefresh"  src="../../images/iconbtn_refresh.gif"   alt="Refresh Labor List"  style="border:none" border="0"></a>
	</div>
</psdi:grid>


<%-- ****
     An AmTable is used here instead of a regular table so that the attributes valueattribute, 
     valueset, and colorset may be used, which allow individual rows to be colored based on 
     the contents of the column specified as the valueattribute.
--%>

<psdi:amtable id="select_table"
	mbosetid="labor"
	rowsperpage="10"
	vspacing="-22"
	tabletype="multiselect"
	orderby = "laborcode"
	valueattribute="percentalloc"
	valueset="0,50,80,100"
	colorset="amlaborlistrange1,amlaborlistrange2,amlaborlistrange3"
	form="mainForm"> 

	<psdi:tablebody norowmsg="No labor found." enablefilter="true" >
		<psdi:columndefinition description="Craft" 	 width="83"	dataattribute="craft" />
		<psdi:columndefinition description="Labor Code"  width="113"	dataattribute="laborcode"  />
		<psdi:columndefinition description="Name" 	 width="140" 	dataattribute="name"  />
		<psdi:columndefinition description="Work Location" width="100" 	dataattribute="worklocation"  />
		<psdi:columndefinition description="Shift" 	 width="90"	dataattribute="shiftnum"  />
		<psdi:columndefinition  columntype="returnrow"   	dataattribute="laborcode"  width="17"	parameters="actions,row"  returnvalues="{showassigns}" image="../../images/btn_showassignments.gif"  imagealttextkey="tooptip_showassigns"  /> 
		<psdi:columndefinition 	columntype="returnrow"   description="<%=date1%>"  dataattribute="day1"  width="50"   showfilterfield="false"  sortable="false"    parameters="actions,dayNum,row"  returnvalues="{assignlab},{day1}"  styledata="text-decoration:none;text-align:right;background-color:#EDEDED"  /> 
		<psdi:columndefinition 	columntype="returnrow"   description="<%=date2%>"  dataattribute="day2"  width="50"   showfilterfield="false"  sortable="false"    parameters="actions,dayNum,row"  returnvalues="{assignlab},{day2}"  styledata="text-decoration:none;text-align:right;background-color:#EDEDED"  />
		<psdi:columndefinition 	columntype="returnrow"   description="<%=date3%>"  dataattribute="day3"  width="50"   showfilterfield="false"  sortable="false"    parameters="actions,dayNum,row"  returnvalues="{assignlab},{day3}"  styledata="text-decoration:none;text-align:right;background-color:#EDEDED"  />
		<psdi:columndefinition 	columntype="returnrow"   description="<%=date4%>"  dataattribute="day4"  width="50"   showfilterfield="false"  sortable="false"    parameters="actions,dayNum,row"  returnvalues="{assignlab},{day4}"  styledata="text-decoration:none;text-align:right;background-color:#EDEDED"  />
		<psdi:columndefinition 	columntype="returnrow"   description="<%=date5%>"  dataattribute="day5"  width="50"   showfilterfield="false"  sortable="false"    parameters="actions,dayNum,row"  returnvalues="{assignlab},{day5}"  styledata="text-decoration:none;text-align:right;background-color:#EDEDED"  />
		<psdi:columndefinition 	columntype="returnrow"   description="<%=date6%>"  dataattribute="day6"  width="50"   showfilterfield="false"  sortable="false"    parameters="actions,dayNum,row"  returnvalues="{assignlab},{day6}"  styledata="text-decoration:none;text-align:right;background-color:#EDEDED"  />
		<psdi:columndefinition 	columntype="returnrow"   description="<%=date7%>"  dataattribute="day7"  width="50"   showfilterfield="false"  sortable="false"    parameters="actions,dayNum,row"  returnvalues="{assignlab},{day7}"  styledata="text-decoration:none;text-align:right;background-color:#EDEDED"  />
		<psdi:columndefinition 	description="% Allocated"  width="70"   dataattribute="percentalloc"   		      showfilterfield="false"  sortable="false"    	styledata="text-align:right" /> 
		<psdi:columndefinition  columntype="returnrow"   	dataattribute="laborcode"  width="17"	parameters="actions,row"  returnvalues="{modavail}" image="../../images/btn_modifylaboravail.gif"  imagealttextkey="tooltip_modavail"  /> 
	</psdi:tablebody>
</psdi:amtable>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\workman\main.jsp  -->

