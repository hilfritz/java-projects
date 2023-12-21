<!-- begin jsp\app\labor\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a Labor.  It is the main page of the Labor search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1"  vspacing="-19" height="450" border="true"	left="17">
	<psdi:grid id="grid2"   border="true" vspacing="-3">

	<psdi:grid id="grid3" colwidths="160,100,309,222,158" form="mainForm" >
		<psdi:textinput label="Labor:" 					gridrow="1" gridcol="2" 		mboattribute="laborcode"			mbosetid="set"			query="true"  defaultfocus="true"/>
		<psdi:textinput							gridrow="1" gridcol="3" 		mboattribute="name" 			mbosetid="set"			displaytype="DESCRIPTION"  	    query="true" />
		<psdi:textinput label="Outside?"				gridrow="1" gridcol="5" 		mboattribute="outside"			mbosetid="set"			query="true"  displaytype="PRIORITYOP"/>
		<psdi:textinput label="Street:" 				gridrow="2" gridcol="2" 		mboattribute="address1" 			mbosetid="set"			displaytype="ADDRESS"	    query="true"  />
		<psdi:textinput label="Default Storeroom:" 			gridrow="2" gridcol="5" 		mboattribute="defaultstoreloc"	mbosetid="set"	  		lookup="locations"  menutype="normal" applink="storeroom"  query="true" />
	</psdi:grid>
	<psdi:grid id="grid4" colwidths="160,90,85,90,25,188,153,157" form="mainForm" >
		<psdi:textinput label="City:"					gridrow="1" gridcol="2" 		mboattribute="address2" 			mbosetid="set"			displaytype="ZIP"	    	query="true" />
		<psdi:textinput label="State:"					gridrow="1" gridcol="4" 		mboattribute="address3"			mbosetid="set"			displaytype="STATE"		query="true" />
		<psdi:textinput label="Zip:"					gridrow="1" gridcol="6" 		mboattribute="address4" 			mbosetid="set"			displaytype="ZIP"	    	query="true" />
		<psdi:textinput label="Default WO Priority:"			gridrow="1" gridcol="8" 		mboattribute="wopriority"		mbosetid="set"			displaytype="PRIORITYOP"	query="true" />
	</psdi:grid>
	<psdi:grid id="grid5" colwidths="160,120,180,188,143,157" form="mainForm" >
		<psdi:textinput label="Home Phone:"				gridrow="1" gridcol="2" 		mboattribute="phonenum" 			mbosetid="set"			displaytype="PHONE"			query="true" />
		<psdi:textinput label="Drop Point:"				gridrow="1" gridcol="4" 		mboattribute="droppoint" 	   	mbosetid="set"	    								query="true" />
		<psdi:textinput label="Overtime Scale:"				gridrow="1" gridcol="6" 		mboattribute="otscale"			mbosetid="set"			lookup="valuelist"     		query="true" />
		<!-- Row four -->
		<psdi:textinput label="Work Phone:"				gridrow="2" gridcol="2" 		mboattribute="callid"    		mbosetid="set"			displaytype="PHONE"		    query="true" />
		<psdi:textinput label="Calendar:"				gridrow="2" gridcol="4" 		mboattribute="calnum"    		mbosetid="set"			lookup="calendar"     		query="true" />
		<psdi:textinput label="Pay Rate:"				gridrow="2" gridcol="6" 		mboattribute="payrate" 	       	mbosetid="set"	    		query="true" />
		<!-- Row five -->
		<psdi:textinput	label="Craft:"					gridrow="3" gridcol="2" 		mboattribute="craft"   			mbosetid="set"		     query="true" 	menutype="normal"  applink="craft"  lookup="craft"/>
		<psdi:textinput label="Type:"					gridrow="3" gridcol="4" 		mboattribute="type"    			mbosetid="set"	 		lookup="valuelist"    query="true"  />
		<psdi:textinput label="Crew:"					gridrow="3" gridcol="6" 		mboattribute="crewid" 			mbosetid="set"	 		lookup="valuelist"    query="true" />

	</psdi:grid>
	<psdi:grid id="grid6" colwidths="160,100,299,232,158" form="mainForm">
		<!-- Row One -->
		<psdi:textinput label="Vendor:"					gridrow="1" gridcol="2" 		mboattribute="vendor"			mbosetid="set"		 	lookup="companies" menutype="normal" applink="company"     query="true" />
		<psdi:textinput							gridrow="1" gridcol="3" 		mboattribute="vendor.name"    	mbosetid="set"			displaytype="DESCRIPTION"	 	    query="true" 		/>
		<psdi:textinput	label="Supervisor:"	    			gridrow="1" gridcol="5" 		mboattribute="supervisor"   		mbosetid="set"	 		displaytype="DEFAULT"		lookup="laboronly"	query="true"/>
		<!-- Row Two -->
		<psdi:textinput label="Work Location:" 				gridrow="2" gridcol="2" 		mboattribute="worklocation"		mbosetid="set"			lookup="locations" menutype="EQLOC" applink="location"    query="true" />
		<psdi:textinput							gridrow="2" gridcol="3" 		mboattribute="worklocation.description"		mbosetid="set" 			displaytype="DESCRIPTION"	 query="true" 	/>
		<psdi:textinput	label="Birth Date:"				gridrow="2" gridcol="5" 		mboattribute="birthdate"			mbosetid="set"			displaytype="DATE"		 lookup="datelookup"    query="true" />
		<!-- Row Three -->
		<psdi:textinput label="Ship To Location:" 			gridrow="3" gridcol="2" 		mboattribute="findshiptolocation"	mbosetid="set"		 	mboattribute="shiptolocation" lookup="address"    query="true" />
		<psdi:textinput							gridrow="3" gridcol="3" 		mboattribute="companies.name"    	mbosetid="set"			displaytype="DESCRIPTION"	 	    query="true" 		/>
		<psdi:textinput label="Hire Date:"				gridrow="3" gridcol="5" 		mboattribute="hiredate" 			mbosetid="set"			displaytype="DATE"		 lookup="datelookup"	    query="true" />
            <psdi:textinput label="Is Craft?"				        gridrow="4" gridcol="5" 		mboattribute="iscraft"               mbosetid="set"	displaytype="YORN"	query="true"/>
 	</psdi:grid>

	<psdi:grid id="grid7" buttons="2" form="mainForm">
		<psdi:button text="Find" name="commonqueryfind" default="true"/>
	 	<psdi:button text="Clear" name="commonqueryclear"/>
	</psdi:grid>

</psdi:grid>

<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>

<!-- end jsp\app\labor\qbe.jsp. -->