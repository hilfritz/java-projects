<!-- begin jsp\app\routeusr\userdetails.jsp.   -->
<%--
*********************************************************************************************************
Name: userdetails.jsp

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.routeusr.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="MAXUSERGROUPS" recordclass="psdi.jsp.beans.WFMboSetBean"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<psdi:grid id="maingrid" border="true" left="17" vspacing="0">

<psdi:grid id="grid1" vspacing="0" border="true">

	<table class="help" width="100%">
				<tr>
					<td class="helpspace">&nbsp;</td>
					<td class="help"><IMG border="0" SRC="../../images/icon_details.gif">
						&nbsp;Use this screen to review/modify a new user registration and route your workflow assignment.<hr>
						These are the details of the user's status. Click Workflow History to see all the completed transactions for this process. Click View Workflow to see a graphical representation of your current position in the workflow process.
					</td>
				</tr>
	</table>
</psdi:grid>
<br>
<psdi:grid id="grid10" colwidths="220,740" form="mainForm" border="true">
	<psdi:label  text="Routing Information for New User :"    gridcol="1" 	gridrow="1" />
	<psdi:label  style="promptleft" text='<%=rec.getString("labor.name")%>'    gridcol="2" 	gridrow="1" />
</psdi:grid>

<br>

<psdi:grid id="grid11" border="true" >

	<psdi:grid id="grid12" colwidths="100,860" form="mainForm" title="Administrative Details">
		<psdi:label style="promptleft" text='Enter the supervisor and select the group you want the user assigned to and click the Route button to save your changes and route the assignment.'  gridrow="2" gridcol="2" />
	</psdi:grid>
	<psdi:grid id="grid13" colwidths="202,300,178,250" form="mainForm">

		<psdi:textinput	label="Supervisor:"    gridcol="2" gridrow="2"  mboattribute="labor.supervisor"  mbosetid="rec"	 displaytype="DEFAULT"	lookup="laboronly"/>
		<psdi:textinput label="Group:"         gridcol="4" gridrow="2"  mboattribute="grpname" 	   	 mbosetid="rec" 	 displaytype="DEFAULT"  lookup="usergroups"/>
	</psdi:grid>
	<psdi:grid id="wfgrid14" buttons="2" form="mainForm" >
		<psdi:button 		text="Route"			name="workflow"	default="true"/>
		<psdi:button 		text="Cancel" 			name="cancelrouteusr"/>
	</psdi:grid>

</psdi:grid>


<br>

<%
	String laborname=rec.getString("labor.name");
	String laborcallid=rec.getString("labor.callid");
	String laboraddress1=rec.getString("labor.address1");
	String laboraddress2=rec.getString("labor.address2");
	String laboraddress3=rec.getString("labor.address3");
	String laboraddress4=rec.getString("labor.address4");
	String laborphonenum=rec.getString("labor.phonenum");
	String laborbirthdate=rec.getString("labor.birthdate");
	String pagepin=rec.getString("pagepin");
	String wfmailelection=rec.getString("wfmailelection");
	String textAreaDesc="<TEXTAREA  class=\"default\"	rows=5 readonly style=\"background-color:ECEDEA\" cols=30 wrap=virtual>"+rec.getString("labor.name_longdescription")+"</TEXTAREA>";
	String laborshiptolocation=rec.getString("labor.shiptolocation");
	String laborglaccount=rec.getString("labor.glaccount");
	String laborcompaniesaddress1=rec.getString("labor.companies.address1");
	String laborcompaniesaddress2=rec.getString("labor.companies.address2");
	String laborcompaniesaddress3=rec.getString("labor.companies.address3");
	String laborcompaniesaddress4=rec.getString("labor.companies.address4");

	String labordefaultstoreloc=rec.getString("labor.defaultstoreloc");
	String laborpcardnum=rec.getString("labor.pcardnum");
	String laborpcardtype=rec.getString("labor.pcardtype");
	String laborpcardexpdate=rec.getString("labor.pcardexpdate");
	String labordroppoint=rec.getString("labor.droppoint");
	String laborpcardverification=rec.getString("labor.pcardverification");
%>
<psdi:grid id="grid21" colwidths="202,300,178,280" form="mainForm" border="true" title="User Profile">
	<psdi:label text='Name:'  gridrow="2" gridcol="1" />
	<psdi:label style="promptleft" text="<%=laborname%>"  gridrow="2" gridcol="2" />
	<psdi:label text='Work Phone #:'  gridrow="2" gridcol="3" />
	<psdi:label style="promptleft" text="<%=laborcallid%>"  gridrow="2" gridcol="4" />
	<psdi:label text='Address:'  gridrow="3" gridcol="1" />
	<psdi:label style="promptleft" text="<%=laboraddress1%>"  gridrow="3" gridcol="2" />
	<psdi:label style="promptleft" text="<%=laboraddress2%>"  gridrow="4" gridcol="2" />
	<psdi:label style="promptleft" text="<%=laboraddress3%>"  gridrow="5" gridcol="2" />
	<psdi:label style="promptleft" text="<%=laboraddress4%>"  gridrow="6" gridcol="2" />
	<psdi:label text='Home Phone #:'  gridrow="3" gridcol="3" />
	<psdi:label style="promptleft" text="<%=laborphonenum%>"  gridrow="3" gridcol="4" />
	<psdi:label text='Brith Date:'  gridrow="4" gridcol="3" />
	<psdi:label style="promptleft" text="<%=laborbirthdate%>"  gridrow="4" gridcol="4" />
	<psdi:label text='E-mail Address:'  gridrow="5" gridcol="3" />
	<psdi:label style="promptleft" text="<%=pagepin%>"  gridrow="5" gridcol="4" />
	<psdi:label text='E-mail Frequency:'  gridrow="6" gridcol="3" />
	<psdi:label style="promptleft" text="<%=wfmailelection%>"  gridrow="6" gridcol="4" />
	<psdi:label text='Additional Comments:'  gridrow="7" gridcol="3" />

	<psdi:label style="promptleft" text="<%=textAreaDesc%>"  gridrow="7" gridcol="4" />
	<psdi:label text="Ship To Location:"  gridrow="12" gridcol="1" />
	<psdi:label style="promptleft" text="<%=laborshiptolocation%>"  gridrow="12" gridcol="2" />
	<psdi:label text="GL Account:"  gridrow="12" gridcol="3" />
	<psdi:label style="promptleft" text="<%=laborglaccount%>"  gridrow="12" gridcol="4" />
	<psdi:label text='Ship To Address:'  gridrow="13" gridcol="1" />
	<psdi:label style="promptleft" text="<%=laborcompaniesaddress1%>"  gridrow="13" gridcol="2" />
	<psdi:label style="promptleft" text="<%=laborcompaniesaddress2%>"  gridrow="14" gridcol="2" />
	<psdi:label style="promptleft" text="<%=laborcompaniesaddress3%>"  gridrow="15" gridcol="2" />
	<psdi:label style="promptleft" text="<%=laborcompaniesaddress4%>"  gridrow="16" gridcol="2" />
	<psdi:label text="Default Storeroom:"  gridrow="13" gridcol="3" />
	<psdi:label style="promptleft" text="<%=labordefaultstoreloc%>"  gridrow="13" gridcol="4" />
	<psdi:label text='PCard #:'  gridrow="14" gridcol="3" />
	<psdi:label style="promptleft" text="<%=laborpcardnum%>"  gridrow="14" gridcol="4" />
	<psdi:label text='PCard Type:'  gridrow="15" gridcol="3" />
	<psdi:label style="promptleft" text="<%=laborpcardtype%>"  gridrow="15" gridcol="4" />
	<psdi:label text='PCard Expiration Date:'  gridrow="16" gridcol="3" />
	<psdi:label style="promptleft" text="<%=laborpcardexpdate%>"  gridrow="16" gridcol="4" />
	<psdi:label text='Delivery Point:'  gridrow="17" gridcol="1" />
	<psdi:label style="promptleft" text="<%=labordroppoint%>"  gridrow="17" gridcol="2" />
	<psdi:label text='PCard Verification:'  gridrow="17" gridcol="3" />
	<psdi:label style="promptleft" text="<%=laborpcardverification%>"  gridrow="17" gridcol="4" />

</psdi:grid>
<br><br>
</psdi:grid>

<!--end jsp\app\routeusr\userdetails.jsp  -->

