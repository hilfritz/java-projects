<!-- begin jsp\app\multisite\reorder.jsp.   -->
<%--
*********************************************************************************************************
Name: reorder.jsp

Multisite reorder.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="inventory.jsp?tabletab=reorder">
	<psdi:grid id="grid1"  vspacing="-14" border="true" left="17">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"    border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"  	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="OrganizationDescription" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
  		</psdi:grid>

		<psdi:grid id="grid4"  vspacing="0" height="210"   border="true" form="mainForm">

			<psdi:radiobuttongroup height="125" colwidths="445" top="15" left="20" id="externalrequest" title="External Request Creation" border="true"  mbosetid="virtualset" form="mainForm"  mboattribute="AUTOPOEXT" >
				<psdi:radiobutton 	gridrow="1" gridcol="1" value="PRWAPPR"		text="Unapproved PRs"/>
				<psdi:radiobutton 	gridrow="2" gridcol="1" value="PRAPPR" 		text="Approved PRs"/>
				<psdi:radiobutton 	gridrow="3" gridcol="1" value="POWAPPR" 	text="Unapproved POs"/>
				<psdi:radiobutton 	gridrow="4" gridcol="1" value="POAPPR" 		text="Approved POs"/>
			</psdi:radiobuttongroup>


			<psdi:radiobuttongroup height="125" colwidths="445" top="15" left="500" id="internalrequest" title="Internal Request Creation" border="true"  mbosetid="virtualset" form="mainForm"  mboattribute="AUTOPOINT" >
				<psdi:radiobutton 	gridrow="1" gridcol="1" value="PRWAPPR"	text="Unapproved PRs"/>
				<psdi:radiobutton 	gridrow="2" gridcol="1" value="PRAPPR" 	text="Approved PRs"/>
				<psdi:radiobutton 	gridrow="3" gridcol="1" value="POWAPPR" text="Unapproved POs"/>
				<psdi:radiobutton 	gridrow="4" gridcol="1" value="POAPPR" 	text="Approved POs"/>
			</psdi:radiobuttongroup>

			<psdi:grid id="maxprlines" form="mainForm"   top="155" gridpadding="10" colwidths="500,424" left="20"   border = "true" >
				<psdi:textinput label="Maximum number of reorder lines per PO/PR:" 	gridrow="1" gridcol="2"  mboattribute="MAXPRLINES" 	 mbosetid="virtualset"/>
			</psdi:grid>

		</psdi:grid>

		<psdi:grid id="okbuttongrid"  buttons="2" form="mainForm" >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Inventory Options have been saved."  />
			<psdi:button text="Cancel" name="cancel"   />
		</psdi:grid>
	</psdi:grid>

</form>

<!--end jsp\app\multisite\reorder.jsp  -->
