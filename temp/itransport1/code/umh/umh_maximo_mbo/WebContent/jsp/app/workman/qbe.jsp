<!-- begin jsp\app\workman\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">
 <psdi:grid id="grid1"  vspacing="-19" height="470" border="true"  left="17">

	<psdi:grid id="grid2"  border="true" vspacing="-3">

		<psdi:grid id="grid3" colwidths="165,110,290,195,170"	 form="mainForm">
			<psdi:textinput label="Work Order:"   		gridrow="1" gridcol="2"  mbosetid="set"  mboattribute="displaywonum"	   	query="true"  />
			<psdi:textinput	title="Work Order Description:" gridrow="1" gridcol="3"  mbosetid="set"  mboattribute="description"	query="true"  	displaytype="DESCRIPTION"  />
			<psdi:textinput label="Reported By:"  		gridrow="1" gridcol="5"  mbosetid="set"  mboattribute="reportedby" 	query="true"	lookup="laboronly"  menutype="normal"  applink="labor" />

			<psdi:textinput label="Location:"     		gridrow="2" gridcol="2"  mbosetid="set"  mboattribute="location"	   	query="true"	lookup="locations"  menutype="eqloc"  applink="location"  />
			<psdi:textinput	title="Location Description:" 	gridrow="2" gridcol="3"  mbosetid="set"  mboattribute="location.description"	query="true"  	displaytype="DESCRIPTION"  />
			<psdi:textinput label="Work Order Status:"	gridrow="2" gridcol="5"  mbosetid="set"  mboattribute="status"	   	    	query="true"	lookup="valuelist"  />

			<psdi:textinput label="Equipment:"    		gridrow="3" gridcol="2"  mbosetid="set"  mboattribute="eqnum" 	   	    	query="true"	lookup="equipment"  menutype="eqloc"  applink="equipmnt" />
			<psdi:textinput title="Equipment Description:" 	gridrow="3" gridcol="3"  mbosetid="set"  mboattribute="equipment.description" 	query="true"  	displaytype="DESCRIPTION"  />
			<psdi:textinput label="History?"      		gridrow="3" gridcol="5"  mbosetid="set"  mboattribute="historyflag"  	    	query="true"  	displaytype="YORN"  />
		</psdi:grid>

		<psdi:grid id="grid4" colwidths="165,110,200,105,180,170" form="mainForm" >
			<psdi:textinput label="Work Order Priority:" 	gridrow="1" gridcol="2"  mbosetid="set"	mboattribute="wopriority"	 query="true"  />
			<psdi:textinput label="PM:"			gridrow="1" gridcol="4"  mbosetid="set"	mboattribute="pmnum"		 query="true"	lookup="pm"  	       menutype="normal" applink="pm" />
			<psdi:textinput label="Originating Work Order:" gridrow="1" gridcol="6"  mbosetid="set"	mboattribute="followupfromwonum" query="true"	lookup="workorder" />

			<psdi:textinput label="Problem Code:"		gridrow="2" gridcol="2"  mbosetid="set"	mboattribute="problemcode"	 query="true"	lookup="problemcode" />
			<psdi:textinput label="Failure Class:"		gridrow="2" gridcol="4"  mbosetid="set"	mboattribute="failurecode"	 query="true"	lookup="failureclass"  menutype="normal"  applink="failure"  applinkreturn="failurecode"  />
			<psdi:textinput label="Supervisor:"		gridrow="2" gridcol="6"  mbosetid="set"	mboattribute="supervisor"	 query="true"	lookup="labor" 	       menutype="normal"  applink="labor"  />

			<psdi:textinput label="Craft Required:"		gridrow="3" gridcol="2"  mbosetid="set"	mboattribute="craft"  		  query="true"	lookup="craft"	       menutype="normal"  applink="craft"  />
			<psdi:textinput label="Labor Code:"		gridrow="3" gridcol="4"	 mbosetid="set"	mboattribute="laborcode"	  query="true"	lookup="labor"         menutype="normal" applink="labor"  /> 
			<psdi:textinput label="Assignment Status:"	gridrow="3" gridcol="6"  mbosetid="set"	mboattribute="assignstatus"	  query="true"	lookup="valuelist"    />

			<psdi:textinput label="Work Order Type:"	gridrow="4" gridcol="2"  mbosetid="set"	mboattribute="worktype" 	  query="true"	lookup="worktype"  />
			<psdi:textinput label="Job Plan:"		gridrow="4" gridcol="4"	 mbosetid="set"	mboattribute="jpnum"		  query="true"	lookup="jobplan"       menutype="normal" applink="jobplan"	/>
			<psdi:textinput label="Safety Plan:"		gridrow="4" gridcol="6"  mbosetid="set" mboattribute="wosafetyplan.safetyplanid" query="true" lookup="safetyplan" menutype="normal" applink="safeplan" />

			<psdi:textinput label="Crew:"			gridrow="5" gridcol="4"	 mbosetid="set"	mboattribute="crewid"		  query="true"	lookup="valuelist"   />
			<psdi:textinput label="Work Location:"		gridrow="5" gridcol="6"  mbosetid="set" mboattribute="worklocation" 	  query="true"  lookup="locations" menutype="EQLOC" applink="location" />
		</psdi:grid>

		<psdi:grid id="grid5" colwidths="165,120,20,120,165,100,40,130" form="mainForm" >
			<psdi:label text="From"			 	gridrow="1" gridcol="2"   align="center"   style="bold"   adjleft="-10" />
			<psdi:label text="To"			 	gridrow="1" gridcol="4"   align="center"   style="bold"   adjleft="-10" />

			<psdi:textinput label="Reported Date:"  title="From Reported Date:" 	gridrow="2" gridcol="2"  mbosetid="set"	 mboattribute="reportdate"	prepend=">="	displaytype="DATETIME"  query="true"	lookup="datelookup"  />
			<psdi:textinput 			title="To Reported Date:"	gridrow="2" gridcol="4"  mbosetid="set"	 mboattribute="reportdate"	prepend="<="	displaytype="DATETIME"  query="true"	lookup="datelookup"  />
			<psdi:label text="From"			 	gridrow="2"  gridcol="6"   align="center"   style="bold"  />
			<psdi:label text="To"			 	gridrow="2"  gridcol="8"   align="center"   style="bold"   adjleft="-10"  />
			<psdi:textinput label="Target Start:" 	title="From Target Start:" 	gridrow="3" gridcol="2"  mbosetid="set"	 mboattribute="targstartdate"	prepend=">="	displaytype="DATETIME"	query="true"	lookup="datelookup"  />
			<psdi:textinput 			title="To Target Start:"	gridrow="3" gridcol="4"	 mbosetid="set"	 mboattribute="targstartdate"	prepend="<="	displaytype="DATETIME"	query="true"	lookup="datelookup"  />
			<psdi:textinput label="Target Completion:" title="From Target Completion:" gridrow="3" gridcol="6" mbosetid="set" mboattribute="targcompdate"	prepend=">="	displaytype="DATETIME"	query="true"	lookup="datelookup"  />
			<psdi:textinput 			title="To Target Completion:"	gridrow="3" gridcol="8"  mbosetid="set"	 mboattribute="targcompdate"	prepend="<="	displaytype="DATETIME"	query="true"	lookup="datelookup"  />

			<psdi:textinput label="Scheduled Start:" title="From Scheduled Start:"  gridrow="4" gridcol="2"  mbosetid="set"	 mboattribute="schedstart"	prepend=">="	displaytype="DATETIME"	query="true"	lookup="datelookup"  />
			<psdi:textinput 			 title="To Scheduled Start:"	gridrow="4" gridcol="4"  mbosetid="set"	 mboattribute="schedstart"	prepend="<="	displaytype="DATETIME"	query="true"	lookup="datelookup"  />
			<psdi:textinput label="Scheduled Completion:" title="From Scheduled Completion:" gridrow="4" gridcol="6" mbosetid="set"	mboattribute="schedfinish" prepend=">="	displaytype="DATETIME"	query="true"	lookup="datelookup"  />
			<psdi:textinput 			 title="To Scheduled Completion:" gridrow="4" gridcol="8" mbosetid="set" mboattribute="schedfinish"	prepend="<="	displaytype="DATETIME"	query="true"	lookup="datelookup"  />

			<psdi:textinput label="Search Location Hierarchy:" 			gridrow="5" gridcol="2"  mbosetid="set"  mboattribute="primarysyslocwo.ancestor"				query="true"	menutype="CUSTOM:DRILLDOWN,ASSETCAT,HYPERLINK" 	applink="location" />
			<psdi:textinput label="Is Task?"					gridrow="5" gridcol="6"  mbosetid="set"	 mboattribute="istask" 				displaytype="YORN"	query="true"  />
		</psdi:grid>

		<psdi:grid id="grid6" buttons="2" form="mainForm">
			<psdi:button text="Find"  name="commonqueryfind"	default="true"  />
		 	<psdi:button text="Clear" name="commonqueryclear"  />
		</psdi:grid>

	</psdi:grid>

	<%@ include file="../../common/system/querysave.jsp" %>
</psdi:grid>

<!-- end jsp\app\workman\qbe.jsp. -->