<!-- begin jsp\app\buyer\defaults.jsp -->

<%--
*************************************************************************************
Name	:	defaults.jsp

This page is used to view, create and maintain default buyer information for the user
when creating new requisitions. The information is obtained from the LABOR object.

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<psdi:usembosetbean scope="sacontext" mboname="LABOR" id="defaults" classname="psdi.jsp.app.buyer.DefaultsBean"/>


<psdi:handlerequest classname="psdi.jsp.app.buyer.DefaultsHandler"/>

<html>

<head>

	<!-- import the style sheets -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">

	<title>MAXIMO - Desktop Requisitions -  Defaults</title>

</head>

<body>

<%@ include file="../../common/system/ssnavbar.jsp"%>
<%@ include file="tabbar.jsp" %>

<psdi:grid id="help_grid" border="true" left="15" vspacing="10" >
	<table class="help">
		<tr>
			<td class="helpspace">&nbsp;</td>
   	 		<td class="help"><IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					Use the Defaults tab to review and/or modify your default requisition information.
				<ul>
					<li>MAXIMO uses these defaults when you create a requisition.
					&nbsp;&nbsp;To change the defaults, enter new values in the fields.</li>
					<li>To save your defaults, click <b>Save</b>. </li>
					
				</ul>
			</td>
		</tr>
	</table>
	
</psdi:grid>

<form name="mainForm" method="post" action="defaults.jsp?delayedValidation=mainForm&mboSetBeanId=defaults">


<table width="97%" cellspacing="0" cellpadding="0" border="0" align="center">
	<tr>
		<td class="title">Settings for: <%= defaults.getString("name")%>&nbsp;</td>
	</tr>
</table>

<psdi:grid id="grid2" border="true" colwidths="976" left="15">

	<psdi:grid id="grid10" colwidths="140,120,230,140,130" vspacing="10" form="mainForm" >
		<psdi:textinput label="Ship to Location:"	gridrow="1" gridcol="2" mboattribute="shiptolocation"		mbosetid="defaults"   	 lookup="address"/>
		<psdi:textinput title="Ship to Name"		gridrow="1" gridcol="3" mboattribute="address.description"	mbosetid="defaults"   	readonly="true" displaytype="DESCRIPTION"/>
		<psdi:textinput label="Ship to Address:"	gridrow="2" gridcol="2" mboattribute="address.address1"		mbosetid="defaults"   	readonly="true" 	displaytype="DESCRIPTION"/>
		<psdi:textinput 				gridrow="3" gridcol="2" mboattribute="address.address2"		mbosetid="defaults"   	readonly="true" 	displaytype="DESCRIPTION"/>
		<psdi:textinput 				gridrow="4" gridcol="2" mboattribute="address.address3"		mbosetid="defaults"   	readonly="true"		displaytype="DESCRIPTION"/>
		<psdi:textinput 				gridrow="5" gridcol="2" mboattribute="address.address4"		mbosetid="defaults"   	readonly="true" 	displaytype="DESCRIPTION"/>

		<psdi:textinput label="Default Storeroom:" 	gridrow="2" gridcol="5" mboattribute="defaultstoreloc"		mbosetid="defaults"	lookup="locations" menutype="normal"	applink="storeroom" />
		<psdi:textinput label="PCard #:"		gridrow="3" gridcol="5" mboattribute="pcardnum"			mbosetid="defaults"	displaytype="DESCRIPTION"/>
		<psdi:combobox	label="PCard Type:"		gridrow="4" gridcol="5"	mboattribute="pcardtype" 		mbosetid="defaults" width="155" />
		<psdi:textinput label="PCard Expiration Date:"	gridrow="5" gridcol="5" mboattribute="pcardexpdate"		mbosetid="defaults"	displaytype="datetime"/>
		<psdi:textinput label="PCard Verification:"	gridrow="6" gridcol="5" mboattribute="pcardverification" 	mbosetid="defaults" />
	</psdi:grid>

	<psdi:grid id="buttongrid" buttons="1" form="mainForm" colwidths="980">
		<psdi:button text="Save"  name="save" default="true" />
	</psdi:grid>


</psdi:grid>




</form>

</body>

</html>



<%

    // display message if password has expired or is about to expire
    String pwdExpiryText = (String)session.getValue("MXPasswordMessage");
    if(pwdExpiryText != null)
    {
	out.println("<SCRIPT language=javascript>");
	out.println("alert(\"" + pwdExpiryText + "\");");
	out.println("</SCRIPT>");

	session.removeValue("MXPasswordMessage");
    }

%>



<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\buyer\defaults.jsp-->

