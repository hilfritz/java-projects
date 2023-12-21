<!-- begin jsp\app\equipmnt\movehist.jsp. -->
<%--
*********************************************************************************************************
Name: movehist.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.equipmnt.MoveHistHandler" />

<html>

<head>
	<title>MAXIMO - Equipment - View Equipment Move History</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="View Equipment Move History" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<li>To refine your list, enter filter criteria for the column(s) and press <b>Enter</b>
				 or click <IMG border="0" SRC="../../images/qf_find.gif">.</li>
				<li>To view the details of an Equipment Move transaction, click 			 
					<img border="0" SRC="../../images/img_row_unselect.gif"> next to the row. 
				</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="movehist.jsp">
<psdi:grid id="grid4"  border="true" >
<br>
	<psdi:table id="move_hist"
	mbosetid="eqtrans"
	parentmbo="rec"
	relationship="EQTRANSMOVEHIST"
	rowsperpage="20"
	tabletype="editable"
	form="mainForm"
	actionset="true"
	>

		<psdi:tablebody norowmsg="No equipment move history to display."		noactioncolumn="true"	alwaysselected="false"		enablefilter="open">
			<psdi:columndefinition description="Move Date" 					dataattribute="datemoved"	/>
			<psdi:columndefinition description="From Location"				dataattribute="fromloc" 		/>
			<psdi:columndefinition description="From Parent" 				dataattribute="fromparent" 		 />
			<psdi:columndefinition description="To Location"				dataattribute="toloc" 		/>
			<psdi:columndefinition description="To Parent" 					dataattribute="toparent" 		/>
			<psdi:columndefinition description="WO" 						dataattribute="wonum" 		 />
			<psdi:columndefinition description="PO" 						dataattribute="ponum" 		/>
		</psdi:tablebody>

		<psdi:tabledetails>
			<psdi:grid id="grid3" colwidths="152,250,150,135,100,173" form="mainForm" border="true">
				<psdi:textinput label="Move Date:"							gridrow="1" gridcol="2" 		title="Move Date"				mbosetid="eqtrans"		mboattribute="datemoved"				displaytype="DATETIME"				readonly="true"/>
				<psdi:textinput label="Transaction Date:"					gridrow="1" gridcol="4" 		title="Transaction Date"		mbosetid="eqtrans"		mboattribute="transdate"				displaytype="DATETIME"				readonly="true"/>
				<psdi:textinput label="From Location:"						gridrow="2" gridcol="2" 		title="From Location"			mbosetid="eqtrans"  	mboattribute="fromloc"					displaytype="DEFAULT"				readonly="true"/>
				<psdi:textinput label="From Parent:"						gridrow="2" gridcol="4" 		title="From Parent"				mbosetid="eqtrans"  	mboattribute="fromparent"				displaytype="DEFAULT"				readonly="true"/>
				<psdi:textinput label="From Site:" 							gridrow="2" gridcol="6" 		title="From Site"				mbosetid="eqtrans"		mboattribute="siteid"		   			displaytype="DEFAULT"				readonly="true"/>
				<psdi:textinput label="To Location:"						gridrow="3" gridcol="2" 		title="To Location"				mbosetid="eqtrans"  	mboattribute="toloc"					displaytype="DEFAULT"				readonly="true"/>
				<psdi:textinput label="To Site:" 							gridrow="3" gridcol="6" 		title="To Site"					mbosetid="eqtrans"		mboattribute="tositeid"			   		displaytype="DEFAULT"				readonly="true"/>
				<psdi:textinput label="To Parent:"							gridrow="3" gridcol="4" 		title="To Parent"				mbosetid="eqtrans"  	mboattribute="toparent"					displaytype="DEFAULT"				readonly="true"/>
				<psdi:textinput label="WO:"									gridrow="4" gridcol="2"  		title="WO"						mbosetid="eqtrans"		mboattribute="wonum"					displaytype="DEFAULT"				readonly="true"/>
				<psdi:textinput label="PO:"									gridrow="4" gridcol="4"  		title="PO"						mbosetid="eqtrans"		mboattribute="ponum"					displaytype="DEFAULT"				readonly="true"/>
				<psdi:textinput label="GL Debit Account:"					gridrow="5" gridcol="2" 		title="GL Debit Account"		mbosetid="eqtrans"		mboattribute="gldebitacct"				displaytype="GLACCOUNT"				readonly="true"/>
				<psdi:textinput label="GL Credit Account:"					gridrow="5" gridcol="4" 		title="GL Credit Account"		mbosetid="eqtrans"		mboattribute="glcreditacct"				displaytype="GLACCOUNT"				readonly="true"/>
				<psdi:textinput label="Entered By:"							gridrow="6" gridcol="2" 		title="Entered By"				mbosetid="eqtrans"		mboattribute="enterby"					displaytype="DEFAULT"				readonly="true"/>
				<psdi:textinput label="Memo:"								gridrow="6" gridcol="4" 		title="Memo"					mbosetid="eqtrans"  	mboattribute="memo"						displaytype="DESCRIPTION"			readonly="true"/>
			
			<psdi:grid id="TblButtons2"  buttons="1" form="mainForm" top="140">
				<psdi:tablebutton text="Done" buttontype="close"/>
			</psdi:grid>
		</psdi:grid>
		</psdi:tabledetails>
	</psdi:table>

	<psdi:grid id="grid4" buttons="1"  form="mainForm">
		 <psdi:button text="OK" name="ok" gridcol="1"/>
	</psdi:grid>

		
</psdi:grid>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\equipmnt\movehist.jsp. -->