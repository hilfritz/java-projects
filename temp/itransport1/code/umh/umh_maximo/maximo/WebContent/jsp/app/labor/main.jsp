<!-- begin jsp\app\labor\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Labor Main Form.
This page is used to create a new laborcode, view an existing laborcodes, and edit a laborcode.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.labor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="LABOR" actionclass="psdi.jsp.app.labor.Actions" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>

<head>
<title>MAXIMO - Labor - Labor</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>


<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

<!--Main Labor Section-->
<!-- Search Grid 1 -->
<psdi:grid id="grid1" border="true" height="450" left="15" vspacing="-10">


		<psdi:grid id="grid2" colwidths="120,100,348,100,300" form="mainForm">
			<psdi:textinput label="Labor:" 				gridrow="1" gridcol="2" mboattribute="laborcode"	mbosetid="rec"	 />
			<psdi:textinput title="Labor Description"		gridrow="1" gridcol="3" mboattribute="name" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	/>
			<psdi:textinput label="Home Phone:"			gridrow="1" gridcol="5" mboattribute="phonenum" 	mbosetid="rec"	displaytype="PHONE" />
			<psdi:textinput label="Street:" 			gridrow="2" gridcol="2" mboattribute="address1" 	mbosetid="rec"	displaytype="ADDRESS"	 />
			<psdi:textinput label="Work Phone:"			gridrow="2" gridcol="5" mboattribute="callid"    	mbosetid="rec"	displaytype="PHONE"  />
		</psdi:grid>

		<psdi:grid id="grid3" colwidths="120,100,60,60,70,157,100,300" form="mainForm" >
			<psdi:textinput label="City:"				gridrow="1" gridcol="2" mboattribute="address2" 		mbosetid="rec"	displaytype="ZIP" />
			<psdi:textinput label="State:"				gridrow="1" gridcol="4" mboattribute="address3"		mbosetid="rec"	displaytype="STATE" 	/>
			<psdi:textinput label="Zip:"				gridrow="1" gridcol="6" mboattribute="address4" 		mbosetid="rec"	displaytype="ZIP" />
            		<psdi:checkbox  label="Is Craft?"					gridrow="1" gridcol="8" mboattribute="iscraft"	mbosetid="rec" />
		</psdi:grid>


		<psdi:grid id="grid4" colwidths="160,110,200,140,240,130" form="mainForm"  title="Details"  border="true"	top="89" height="220">
			<psdi:textinput label="Craft:"	    			gridrow="1" gridcol="2" mboattribute="craft"   			mbosetid="rec"	 lookup="craft" menutype="normal" applink="craft" applinkkey="LABORCODE"/>
			<psdi:textinput label="Type:"				gridrow="1" gridcol="4" mboattribute="type"    			mbosetid="rec"	 lookup="valuelist" />
			<psdi:textinput label="Primary Site:" 			gridrow="1" gridcol="6" mboattribute="primarysiteid"		mbosetid="rec"	 lookup="site" />
			
			
			<psdi:textinput label="Calendar:"			gridrow="2" gridcol="2" mboattribute="calnum"    		mbosetid="rec"	 lookup="calendar" />
		<psdi:textinput label="Shift:"				gridrow="2" gridcol="4" mboattribute="shiftnum"    		mbosetid="rec"	 lookup="shift" />
			<psdi:textinput label="Crew:"				gridrow="2" gridcol="6" mboattribute="crewid" 			mbosetid="rec"	 lookup="valuelist"/>
			
			
			
			
			<psdi:textinput label="Vendor:"				gridrow="3" gridcol="2" mboattribute="vendor"			mbosetid="rec"	  lookup="companies" menutype="normal" applink="company"/>
			<psdi:textinput title="Vendor Description"		gridrow="3" gridcol="3" mboattribute="vendor.name"    		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc" longdescreadonly="true" readonly="true" />
  			<psdi:textinput label="Primary Storeroom:" 		gridrow="2" gridcol="6" mboattribute="defaultstoreloc"		mbosetid="rec"	 lookup="locations" menutype="normal" applink="storeroom"/>
			
			
			<psdi:textinput label="Primary Work Location:" 					gridrow="4" gridcol="2" 		mboattribute="worklocation"				mbosetid="rec"			lookup="locations" menutype="EQLOC" applink="location"/>
			<psdi:textinput title="Work Location Description" 				gridrow="4" gridcol="3" 		mboattribute="worklocation.description" 	mbosetid="rec"	displaytype="DESCRIPTION"  lookup="longdesc"		longdescreadonly="true" readonly="true" />
    						<psdi:textinput label="Default WO Priority:"					gridrow="4" gridcol="6" mboattribute="wopriority"		mbosetid="rec"	displaytype="PRIORITYOP"	 />
			
			
			<psdi:textinput label="Ship To Location:" 					gridrow="5" gridcol="2" 		mboattribute="shiptolocation"				mbosetid="rec"	lookup="address"/>
			<psdi:textinput title="Ship To Location Description"				gridrow="5" gridcol="3" 		mboattribute="address.description"    		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
      									<psdi:textinput label="Drop Point:"						gridrow="5" gridcol="6" mboattribute="droppoint" 	    	mbosetid="rec"	 />
			
			
			
			<psdi:textinput label="Special Skills:"						gridrow="6" gridcol="2" 		mboattribute="skill" 	        			mbosetid="rec" lookup="longdesc"	 />
			<psdi:checkbox 	label="Outside?"						gridrow="6" gridcol="4" 		mboattribute="outside"					mbosetid="rec"	 value="outside" />
              			<psdi:textinput label="Workflow e-mail notification:"				gridrow="6" gridcol="6" 		mboattribute="wfmailelection"   			mbosetid="rec" lookup="valuelist" 	 />
			
			
			<psdi:textinput label="E-mail:"							gridrow="7" gridcol="2" 		mboattribute="pagepin" 	         		 	mbosetid="rec"	displaytype="DESCRIPTION" />
          	   			<psdi:textinput label="Transaction e-mail notification:"			gridrow="7" gridcol="6"			mboattribute="transemailelection" 			mbosetid="rec"	lookup="valuelist"  />
                  
            	   						<psdi:textinput	label="Workflow Delegate:"	    				gridrow="8" gridcol="6" 		mboattribute="delegate"   				mbosetid="rec"	 displaytype="DEFAULT"	lookup="laboronly"/>
			
			<psdi:textinput	label="Supervisor:"	    					gridrow="8" gridcol="2" 		mboattribute="supervisor"   				mbosetid="rec"	 displaytype="DEFAULT"	lookup="laboronly"/>
		</psdi:grid>


		<psdi:grid id="grid10" colwidths="120,110,107,115" form="mainForm"  title="Procurement Card" top="308" border="true" height="115">
			<psdi:textinput label="Number:"				gridrow="1" gridcol="2" 		mboattribute="pcardnum"			mbosetid="rec" displaytype="CARDNUM"/>
			<psdi:textinput label="Type:"					gridrow="2" gridcol="2" 		mboattribute="pcardtype"    		mbosetid="rec"	lookup="valuelist"  />
			<psdi:textinput label="Expiration Date:"		gridrow="2" gridcol="4" 		mboattribute="pcardexpdate"		mbosetid="rec"/>
			<psdi:textinput label="Verification Value:"		gridrow="3" gridcol="2" 		mboattribute="pcardverification" 	mbosetid="rec"	  />
		</psdi:grid>


		<psdi:grid id="grid12"	colwidths="110,111" form="mainForm"  title="Pay" 	top="308" left="430" border="true" height="115">
			<psdi:textinput label="Pay Rate:"				gridrow="1" gridcol="2" 		mboattribute="payrate" 	     mbosetid="rec"	 />
			<psdi:textinput label="Overtime Scale:"			gridrow="2" gridcol="2" 		mboattribute="otscale"		mbosetid="rec"	lookup="valuelist"  />
		</psdi:grid>


		<psdi:grid id="grid14" colwidths="170,160" form="mainForm"  title="YTD Hours" top="308" left="650" border="true" height="115">
			<psdi:textinput label="Regular:"				gridrow="1" gridcol="2" 		mboattribute="reportedhrs" 	    	mbosetid="rec"	 />
			<psdi:textinput label="Overtime Worked:"		gridrow="2" gridcol="2" 		mboattribute="ytdothrs"			mbosetid="rec"	  />
			<psdi:textinput label="Overtime Refused:"		gridrow="3" gridcol="2" 		mboattribute="ytdhrsrefused"	    	mbosetid="rec"	  />
		</psdi:grid>


		<psdi:grid id="grid16" colwidths="120,105,85,125,130,105,145,165" form="mainForm"  title="Employment History" top="412"  border="true"  height="70">
			<psdi:textinput label="Birthdate:"				gridrow="1" gridcol="2" 		mboattribute="birthdate"		mbosetid="rec"	displaytype="DATE"	lookup="datelookup"	/>
			<psdi:textinput label="Hire Date:"				gridrow="1" gridcol="4" 		mboattribute="hiredate" 		mbosetid="rec"	displaytype="DATE"	lookup="datelookup"	/>
			<psdi:textinput label="Last Evaluation Date:"	gridrow="1" gridcol="6" 		mboattribute="lastevaldate" 	mbosetid="rec"	displaytype="DATE"	lookup="datelookup"	/>
			<psdi:textinput label="Next Evaluation Date:"	gridrow="1" gridcol="8" 		mboattribute="nextevaldate" 	mbosetid="rec"	displaytype="DATE"	lookup="datelookup"	/>
		</psdi:grid>



	</psdi:grid>
</form>


</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\labor\main.jsp  -->

