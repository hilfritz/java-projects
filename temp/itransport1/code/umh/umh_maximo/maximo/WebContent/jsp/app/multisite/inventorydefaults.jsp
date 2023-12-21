<!-- begin jsp\app\multisite\inventorydefaults.jsp.   -->
<%--
*********************************************************************************************************
Name: inventorydefaults.jsp

Multisite inventorydefaults.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

	<form name="mainForm" method="post" action="inventory.jsp?tabletab=inventorydefaults">
		<psdi:grid id="grid1"  vspacing="-14" border="true" left="17">

			<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		border="true" >
				<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"   	mboattribute="orgid"			mbosetid="rec"	 />
				<psdi:textinput title="OrganizationDescription" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
			</psdi:grid>

			<psdi:grid id="grid3"  vspacing="0" height="300" border="true"  form="mainForm">

					<psdi:grid id="ABCBreakpoints" form="mainForm"   height="125" colwidths="250,150,200,335" left="15" top="15"  title="ABC Breakpoint Options" border = "true" >
						<psdi:textinput label="Type A Breakpoint:" 	gridrow="1" gridcol="2"  mboattribute="A_BREAKPOINT" 	 mbosetid="virtualset"/>
						<psdi:textinput label="Type B Breakpoint:" 	gridrow="2" gridcol="2" 	mboattribute="B_BREAKPOINT"    mbosetid="virtualset"/>
						<psdi:textinput label="Type C Breakpoint:" 	gridrow="3" gridcol="2" 	mboattribute="C_BREAKPOINT"    mbosetid="virtualset"/>
						<psdi:textinput label="Type A Cycle Count:" 	gridrow="1" gridcol="4"  mboattribute="A_CCF" 	 	 mbosetid="virtualset"/>
						<psdi:textinput label="Type B Cycle Count:" 	gridrow="2" gridcol="4" 	mboattribute="B_CCF"    	 	 mbosetid="virtualset"/>
						<psdi:textinput label="Type C Cycle Count:" 	gridrow="3" gridcol="4" 	mboattribute="C_CCF"         	 mbosetid="virtualset"/>
					</psdi:grid>

					<psdi:radiobuttongroup height="125" colwidths="440"  left="508" top="160" id="currentbalance" title="Negative Current Balance" border="true"  mbosetid="virtualset" form="mainForm"  mboattribute="NEGATIVECURBAL" >
						<psdi:radiobutton 		gridrow="1" gridcol="1" value="ALLOW" text="Allow Negative Balance"/>
						<psdi:radiobutton 		gridrow="2" gridcol="1" value="DISALLOW" text="Disallow Negative Balance"/>
					</psdi:radiobuttongroup>

					<psdi:radiobuttongroup height="125" colwidths="440" top="160" left="15" id="availability" title="Negative Available Balance" border="true"  mbosetid="virtualset" form="mainForm"  mboattribute="NEGATIVEAVAIL" >
						<psdi:radiobutton 	gridrow="1" gridcol="1" value="ALLOW" text="Allow Negative Available Balance"/>
						<psdi:radiobutton 	gridrow="2" gridcol="1" value="DISALLOW" text="Disallow Negative Available Balance"/>
					</psdi:radiobuttongroup>

			</psdi:grid>

			<psdi:grid id="okbuttongrid" buttons="2" top="0" form="mainForm"  >
				<psdi:button text="OK" name="ok" default="true" clickmessage="Inventory Options have been saved." />
				<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>
	</psdi:grid>

  </form>

<!--end jsp\app\multisite\inventorydefaults.jsp  -->

