
<!--                                                 begin jsp\app\emeqpt\main.jsp.                           -->

<%--                                                
*********************************************************************************************************
Name: main.jsp

Equipment Main Form.
This page is used to create a new piece of equipment, view an existing equipment, and edit also to edit an equipment.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
                        --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                                 Main App Beans                         --%>

<%--                                                  set, rec, query, bookmarks, tempforkey, & prefs beans                         --%>
<psdi:standardappsets mboname="EQUIPMENT" actionclass="psdi.jsp.app.equipmnt.Actions" orderby="eqnum"  apprestrictions="SITEID = 'TCS'" >
<psdi:appdefault mboattribute="EML_NTFY_USER" defaultvalue="N"/>
<psdi:appdefault mboattribute="EML_NTFY_SYSADM" defaultvalue="N"/>
<psdi:appdefault mboattribute="disabled" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - TCS Equipment - Equipment</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <% 
  
  MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
       
  String checkingString;  
  
  MboSetRemote mbosetremote;
  MboRemote mboremote;
  
         
         
  %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="980"	 height="770"	 left="15"	 vspacing="-10" >

            <!--                                                  Main Equipment Section                         -->
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="180,800"	 form="mainForm"	 height="760"	 left="0"	 title="Equipment Details"	 top="0"	 vspacing="10" >

               <!--                                                 Downtime Section                        -->
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="128,93,192,141"	 form="mainForm"	 height="220"	 top="37"	 vspacing="10" >
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"	/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Equipment Description"/>
                  <%--psdi:textinput 	 label="FELS Code:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="FELCODE"	 displaytype="DEFAULT"/>--%>
                  <psdi:textinput 	 label="Weightage:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="weightage"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQPT_TYP"	 lookup="equipmentypes"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 applinkquery="FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 displaytype="DEFAULT"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <%--psdi:textinput 	 label="Equipment Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqcode"	 displaytype="DEFAULT"/>--%>
                  <psdi:textinput 	 label="Structure Design:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="struct_design"	 displaytype="DEFAULT"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="3"	 label="Disabled"	 mboattribute="disabled"	 mbosetid="rec"/>
               	  <psdi:checkbox 	 gridcol="2"	 gridrow="4"	 label="In PM Schedule?"	 mboattribute="IS_PM_SCHED"	 mbosetid="rec"/>
				  <psdi:textinput 	 label="VMS Type:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="VMS_TYPE"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="VMS Position:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="VMS_POSITION"	 displaytype="DEFAULT"/>
               </psdi:grid>
               <psdi:grid 	 id="grid4"	 border="true"	 colwidths="166,261"	 form="mainForm" height="220"	 left="553"	 top="37" >
                  <psdi:textinput 	 label="Phase:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phase"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Priority:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="priority"	 displaytype="CARDNUM"	 lookup="work_priority_tcs"/>
                  <psdi:textinput 	 label="Asset No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="assetnum"	 displaytype="NAME"/>
                  <psdi:textinput 	 label="Asset Cost:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASSET_COST"	 displaytype="NAME"/>
                  <psdi:textinput 	 label="Serial No:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="serialnum"	 displaytype="NAME"/>
                  <psdi:textinput 	 label="Model:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MODELNUM"	 displaytype="NAME"/>
                  <psdi:textinput 	 label="Brand:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="BRND_NAM"	 displaytype="NAME"/>
               </psdi:grid>
               <psdi:grid 	 id="grid9"	 border="true"	 colwidths="166,129,90,42"	 form="mainForm"	 left="553"	 title="Maintenance Information"	 top="306" >
                  <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
               
               

<%--                  Checking for Expiry Date      
                  <psdi:textinput 	 label="Maintenance Frequency:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_PM.FREQUENCY"	 displaytype="DATETIME"	 readonly="true"	 title="Maintenance Frequency"/>
                  <psdi:textinput 	 gridrow="5"	 gridcol="3"	 mbosetid="rec"	 mboattribute="EQ_PM.FREQUNIT"	 displaytype="DEFAULT"	 readonly="true"	 title="Frequency Unit"/>
                  <psdi:textinput 	 label="Last Maintenance Date:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_PM.LASTCOMPDATE"	 displaytype="datetime"	 title="Last Maint Date"/>
                  <psdi:textinput 	 label="Next Maintenance Date:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_PM.NEXTDATE"	 displaytype="datetime"	 title="Next Maint Date"/>  --%>
                <%
                
                
				      if(msBean.isEmpty() == false){
				      
				       	mbosetremote = msBean.getMbo().getMboSet("EQ_SERV_MAINT");        
				        if(mbosetremote.count() > 0){
				        mboremote = mbosetremote.getMbo(0);
				        
		        	checkingString = mboremote.getString("EXT_EXP_DT"); 
		        	if(checkingString.length() > 0){
		        		%>
		        
		        
		        
		        <psdi:textinput 	 label="Expiry Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="EQ_SERV_MAINT.EXT_EXP_DT" 	 displaytype="DATETIME"	
             title="Expiry Date"/>
		        
		        <%
		        	}
		        	else{
		        	
		        		checkingString = mboremote.getString("EXT_DT"); 
			        	if(checkingString.length() > 0){
			        		%>
		        
		        
		        
		        <psdi:textinput 	 label="Expiry Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="EQ_SERV_MAINT.EXT_DT" 	 displaytype="DATETIME"		 
             title="Expiry Date"/>
		        
		        <%
			        	}
			        	else{
			        	
			        	
				        	checkingString = mboremote.getString("EXP_DT"); 
				        	if(checkingString.length() > 0){
				        		%>
		        
		        
		        
		        <psdi:textinput 	 label="Expiry Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="EQ_SERV_MAINT.EXP_DT" 	 displaytype="DATETIME"
             title="Expiry Date"/>
		        
		        <%
				        	}
				        	else{
				        	
					        	checkingString = mboremote.getString("END_DT"); 
					        	if(checkingString.length() > 0){
					        		%>
		        
		        
		        
		        <psdi:textinput 	 label="Expiry Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="EQ_SERV_MAINT.END_DT" 	 displaytype="DATETIME"	 	 
             title="Expiry Date"/>
		        
		        <%
					        	}
					        	else{
					        	
					        	
					        	
					        	}
				        	
				        	}
				        	
			        	
			        	}
		        
		        	
		        	
		        	}
		        

   		        
		        }
		        else{
		        %>
		        
             <psdi:textinput 	 label="Expiry Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="EQ20"	  displaytype="DATETIME"	 
             title="Expiry Date"/>
              
		        
		        <%
		        }
		        }
		        else{
		        %>
		        
             <psdi:textinput 	 label="Expiry Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="EQ20"	  displaytype="DATETIME"		 
             title="Expiry Date"/>
              
		        
		        <%
		        
		        
		        
		        
		        }	               	
       			%>
       			




               
               </psdi:grid>
               <psdi:grid 	 id="grid15"	 border="true"	 colwidths="130,138,140,146"	 form="mainForm"	height="260" left="0"	 title="Location Information"	 top="188" >
                  <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="PHONE"	 lookup="locations" required="true"/>
				   
                  <psdi:textinput 	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"/>
                  <psdi:textinput 	 label="Expressway Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EXPRESSWAYCODE"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Direction Code:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="DIRECTION"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Km Marking:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="KM_MARKING"/>
                  <psdi:textinput 	 label="Leased Line No:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="LEASED_LINE_NUM"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Lamp Post No:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LAMP_POST_NUM"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="PUB Account No:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="PUB_ACC_NUM"	 displaytype="DEFAULT"/>
				  <psdi:textinput 	 label="Building Name:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="BUILDING_NAM"	 displaytype="DEFAULT"  />
				  <%--<psdi:textinput 	 label="GPS Coordinate:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="gpscoordinate"	 displaytype="DEFAULT"  />--%>
				  <%--<psdi:textinput 	 label="MDB:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="mdb"	 displaytype="DEFAULT"  />
				  <psdi:textinput 	 label="DBA/C:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="dbac"	 displaytype="DEFAULT"  />--%>
               </psdi:grid>
               <psdi:grid 	 id="grid10"	 border="true"	 colwidths="181,177,84,112"	 form="mainForm"	 height="210"	 left="0"	 title="Installation Information"	 top="385" >
                  <psdi:textinput 	 label="Installation Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTALLDATE"	 displaytype="date"	 lookup="datelookup"	 size="10"/>
                  <psdi:textinput 	 label="System ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Commissioning Date:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMM_DT"	 displaytype="date"	 lookup="datelookup"	 size="10"/>
                  <psdi:textinput 	 label="Decommissioning Date:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="DECOMM_DT"	 displaytype="date"	 lookup="datelookup"	 size="10"/>
				
				<psdi:textinput 	 label="Replacement Date:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="REPLACE_DT"	 displaytype="date"	 lookup="datelookup"	 size="10"/>
              
		        <psdi:textinput 	 label="DLP End Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	
              		mboattribute="DLP_END_DT" 	 displaytype="DATETIME"	 	 lookup="datelookup"
             		title="DLP End Date"/>
             
             
               </psdi:grid>
               <%-- 
               <psdi:grid 	 id="grid5"	 border="true"	 colwidths="110,108"	 form="mainForm"	 left="553"	 title="Downtime"	 top="445"	 vspacing="0" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Running"	 mboattribute="isrunning"	 mbosetid="rec"/>
                  <psdi:textinput 	 label="Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Total Downtime:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="totdowntime"	 displaytype="DEFAULT"/>
               </psdi:grid>
                --%>
               <psdi:grid 	 id="grid6"	 border="true"	 colwidths="167,144,53,63"	 form="mainForm"	 left="553"	 title="Warranty Dates"	 top="220"	 vspacing="0" >
                  <psdi:textinput 	 label="Start Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="WARR_START_DT"	 displaytype="datetime"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="End Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="WARR_END_DT"	 displaytype="datetime"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid11"	 border="true"	 colwidths="200,227"	 form="mainForm"	 height="113"   left="553"	 	 title="Data Modified"	 top="438"	 vspacing="0" >

                  <%--                                  
                  <psdi:textinput   label="Equipment :"  gridrow="3"  gridcol="2"  mbosetid="rec"  mboattribute="eqnum"  displaytype="DEFAULT"/>
                     --%>
                  <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 displaytype="default"	 readonly="true"/>
                  <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 readonly="true"/>
               </psdi:grid>
               <psdi:textarea 	 gridcol="2"	 gridrow="27"	 label="Details (from EQTI files):"	 mboattribute="loc_desc"	  mbosetid="rec"	 numcols="114"	 numrows="3"/>
			    <psdi:textarea 	 gridcol="2"	 gridrow="30"	 label="Remarks:"	 mboattribute="RMK"	 mbosetid="rec"	 numcols="114"	 numrows="3"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                end jsp\app\emeqpt\main.jsp                          -->
