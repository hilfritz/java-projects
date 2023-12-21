
<!--                                               begin jsp\app\location\main.jsp.                          -->

<%--                                              
*********************************************************************************************************
Name: main.jsp

Location Main Form.
This page is used to create a new piece of location, view existing location information, and edit also to edit a location.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
                       --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                                set, rec, query, bookmarks, tempforkey, & prefs beans                        --%>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location"  apprestrictions="LOC_TYP = 'JUNCTION' AND TYPE='OPERATING' ">
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_VIP" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PRIORITY" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="is_ctlr" defaultvalue="N"/>
<psdi:appdefault mboattribute="type" defaultvalue="OPERATING"/>
<psdi:appdefault mboattribute="FEEDER_CABLE" defaultvalue="S"/>
<psdi:appdefault mboattribute="HAS_DL" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:actionpopupslist actionslist="LOCSTATUS"/>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - TLS Detector Loop - Intersection No</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <% MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
         String checkingString = "";
        MboSetRemote mbosetremote;
        MboRemote mboremote;
        
         int strategicLoop,tacticalLoop,countingLoop,bsl1Loop,bsl2Loop,totalLoop;
         strategicLoop = 0;
         tacticalLoop = 0;
         countingLoop = 0;
         bsl1Loop = 0;
         bsl2Loop = 0;
         totalLoop = 0;
         
        if(msBean.isEmpty() == false){
        
    
        mbosetremote = msBean.getMbo().getMboSet("LOC_EQ");   
     mbosetremote.setWhere("LOOP_TYP = 'T' AND DISABLED = 'N'");
     //mbosetremote.setOrderBy(" EQNUM DESC");
      mbosetremote.reset();       
        tacticalLoop = mbosetremote.count();
      
        mbosetremote.setWhere("LOOP_TYP = 'S' AND DISABLED = 'N'");
        mbosetremote.reset();       
        strategicLoop = mbosetremote.count();
          
        mbosetremote.setWhere("LOOP_TYP = 'C' AND DISABLED = 'N'");
        mbosetremote.reset();       
        countingLoop = mbosetremote.count();
          
          
        mbosetremote.setWhere("LOOP_TYP = 'B1' AND DISABLED = 'N'");
        mbosetremote.reset();       
        bsl1Loop = mbosetremote.count();
          
          
        mbosetremote.setWhere("LOOP_TYP = 'B2' AND DISABLED = 'N'");
        mbosetremote.reset();       
        bsl2Loop = mbosetremote.count();
          
          
        totalLoop = tacticalLoop + strategicLoop + countingLoop + bsl2Loop + bsl1Loop;
        mbosetremote.setWhere("");
        mbosetremote.reset(); 
        
        //msBean.getMbo().setValue("LO1","REGION");
       }
        
       
      %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="150,830"	 form="mainForm"	 height="510"	 left="15"	 title="Traffic Signal Details"	 vspacing="-10" >

            <!--                                                                  Main Location Section                                 -->
            <psdi:grid 	 id="grid2"	 colwidths="150,110,158,144,112,205,95"	 form="mainForm"	 height="174"	 left="3"	 top="30"	 vspacing="10" >

               <%--                           <psdi:textinput   label="Type:"  gridrow="1"  gridcol="6"  mbosetid="rec"  mboattribute="loc_typ"  displaytype="DEFAULT" readonly="true"  />
                                     --%>
               <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 displaytype="DESCRIPTION"   gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 	 lookup="longdesc"	 readonly="true"/>
               <psdi:checkbox 	 label="Detector Loop"       gridcol="4"	 gridrow="4"	 	 mboattribute="HAS_DL"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Intersection No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INTERSEC_NUM"	 displaytype="DEFAULT"/>
               <psdi:checkbox 	 label="GLIDE"               gridcol="4"	 gridrow="2"	 	 mboattribute="GLIDE_IND"	 mbosetid="rec"/>
               <psdi:checkbox 	 label="Disabled"            gridcol="4"	 gridrow="5"	 	 mboattribute="DISABLED"	 mbosetid="rec"/>
               <psdi:checkbox 	 label="VIP"                 gridcol="3"	 gridrow="3"	 	 mboattribute="IS_VIP"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Monitoring Level:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="JUNC_MON_LVL"	 displaytype="DEFAULT"	 lookup="monlevels"/>
               <psdi:checkbox 	 label="Priority"            gridcol="2"	 gridrow="3"	 	 mboattribute="IS_PRIORITY"	 mbosetid="rec"	 readonly="true"/>

				 <psdi:grid id="grid8"  colwidths="240,130" form="mainForm"   >
                <psdi:checkbox label="ORR:"	gridrow="1" gridcol="6"  value="O"	mbosetid="rec"	 mboattribute="orr"  readonly="true" />
                 <psdi:checkbox  label="IRR:" gridrow="1" gridcol="7"  value="I"	mbosetid="rec"	 mboattribute="irr"  readonly="true" />
                 </psdi:grid>        
            
			 <psdi:textinput 	 label="GRC:"		 gridrow="2"	 gridcol="6" mbosetid="rec"	 mboattribute="grc"	 displaytype="DEFAULT" size="36" readonly="true" />
			 <psdi:textinput 	 label="CDC:"		 gridrow="3"	 gridcol="6"	 mbosetid="rec"	 mboattribute="cdc"	 displaytype="DEFAULT" size="36" readonly="true" />
			 <psdi:textinput 	 label="Constituency:"	gridrow="4"	 gridcol="6"	 mbosetid="rec"	 mboattribute="constituency"	 displaytype="DEFAULT" size="36" readonly="true" />
                   
         <%	if (!rec.isNewRow())
	{
%>
              <psdi:textinput 	 label="Region:"	gridrow="5"	 gridcol="2"	mbosetid="rec"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="tlslocations"/>      
              <psdi:textinput    label="Division:"	gridrow="4"	 gridcol="2"	mbosetid="rec"	 mboattribute="loc_region.parent"	 displaytype="DEFAULT"	 readonly="true"/>
             
<%
	}else{
%>
     
     		<psdi:textinput 	 label="Region:"	 gridrow="5"	 gridcol="2"  mbosetid="rec"  mboattribute="lo3"	 displaytype="DEFAULT"	 lookup="tlslocations"/>     
            <psdi:textinput 	 label="Division:"	 gridrow="4"	 gridcol="2"  mbosetid="rec"  mboattribute="loc_region1.parent"	 displaytype="DEFAULT"	 readonly="true"/>
            
<%
	}
%>       




            </psdi:grid>
            <psdi:grid 	 id="grid4"	 border="true"	 colwidths="179,103"	 form="mainForm"	 left="0"	 title="Loop Quantity"	 top="155" >
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="1"	 text="No of Tactical Loop:"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="1"	 text="<%=Integer.toString(tacticalLoop)%>"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="2"	 text="No of Strategic Loop:"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="2"	 text="<%=Integer.toString(strategicLoop)%>"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="3"	 text="No of Counting Loop:"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="3"	 text="<%=Integer.toString(countingLoop)%>"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="5"	 text="No of B-Signal Type 1:"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="5"	 text="<%=Integer.toString(bsl1Loop)%>"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="6"	 text="No of B-Signal Type 2:"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="6"	 text="<%=Integer.toString(bsl2Loop)%>"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="7"	 text="Total No of B-Signal Loop:"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="7"	 text="<%=Integer.toString(bsl1Loop+bsl2Loop)%>"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="9"	 text="Total No of All Loop:"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="9"	 text="<%=Integer.toString(totalLoop)%>"/>
            </psdi:grid>
            <psdi:grid 	 id="grid7"	 border="true"	 colwidths="127,156"	 form="mainForm"	 height="122"	 left="281"	 title="Loop Contract Maintenance Details"	 top="155" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOOP_MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_LOOPMAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_LOOPMAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
            
		        <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="LOC_SERV_LOOPMAINT.END_DT" 	 	   displaytype="DATETIME"	 
             title="Contract End Date"/>
            
            </psdi:grid>
            <psdi:grid 	 id="grid5"	 border="true"	 colwidths="149,268"	 form="mainForm"	 height="243"	 left="563"	 title="Approachs' Pavement Details"	top="155" >
               <psdi:textinput 	 label="Feeder Cable Laid:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="FEEDER_CABLE"	 displaytype="DEFAULT"	 lookup="feedercables"/>
               <psdi:textinput 	 label="Pavement Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PAVE_TYP"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="% of Rigid Pavement"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PCT_R_PAVE"	 displaytype="DEFAULT"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="4"	 label="Pavement Remarks:"	 mboattribute="pave_rmk"	 mbosetid="rec"	 numcols="43"	 numrows="9"/>
            </psdi:grid>
            <psdi:grid 	 id="grid8"	 border="true"	 colwidths="128,155"	 form="mainForm"	 height="122"	 left="281"	 title="Junction Contract Maintenance Details"	 top="276" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
            
            
		        <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="LOC_SERV_MAINT.END_DT" 	 	  displaytype="DATETIME"	 
             title="Contract End Date"/>
            

            
            </psdi:grid>
            <psdi:textarea 	 gridcol="2"	 gridrow="18"	 label="Junction Remarks:"	 mboattribute="rmk"	 mbosetid="rec"	 numcols="110"	 numrows="6"/>
            <psdi:grid 	 id="grid6"	 colwidths="106,143"	 form="mainForm"	 left="709"	 title="Data Modified"	 top="405"	 vspacing="10" >
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEBY"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEDATE"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                              end jsp\app\location\main.jsp                         -->
