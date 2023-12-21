
<!--                                                                       begin jsp\app\tstloc\poles.jsp.                                      -->

<%--                                                                      
*********************************************************************************************************
Name: poles.jsp

Poles page

author : adji
*********************************************************************************************************
                                   --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location" apprestrictions="LOC_TYP = 'JUNCTION' AND TYPE='OPERATING'">
<psdi:appdefault mboattribute="IS_VIP" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PRIORITY" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="DISABLED" defaultvalue="N"/>
<psdi:appdefault mboattribute="SYS_DISABLED" defaultvalue="N"/>
<psdi:appdefault mboattribute="USR_DISABLED" defaultvalue="N"/>
<psdi:appdefault mboattribute="GLIDE_IND" defaultvalue="N"/>
<psdi:appdefault mboattribute="HAS_DL" defaultvalue="N"/>
<psdi:appdefault mboattribute="type" defaultvalue="OPERATING"/>
<psdi:appdefault mboattribute="loc_typ" defaultvalue="JUNCTION"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - TLS Traffic Signal - Poles</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <%  
 
   MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
   MboSetRemote mbosetremote;
   MboRemote mboremote;         
   String locationID = "";
   String sPM = "";
   String lastPaintService = "",PaintServiceFrequency = "";
   String checkingString = "";
   int tempInt = 0;
   int groundPoleNumGI,groundPoleNumMS,highPoleNumGI,highPoleNumMS ;
   
   groundPoleNumGI = 0;
   groundPoleNumMS = 0;
   highPoleNumGI = 0;
   highPoleNumMS = 0;
 
 
   if(msBean.isEmpty() == false){
   
    locationID = msBean.getMbo().getString("location");
          ste.tls.app.location.Locpoleattr.setKeyValue(locationID);
          ste.tls.app.location.Locpoleattr.setKeyValue1("POLES");
    
    //counting number of ground pole and high pole
    
     
   mbosetremote = msBean.getMbo().getMboSet("LOCPOLEATTR"); 
          
   int s7int = mbosetremote.count();
         
         for(int i = 0;i<s7int;i++){
               
               mboremote = mbosetremote.getMbo(i);
               tempInt = 0;
               checkingString = mboremote.getString("COMPNT_CODE") ;
               if(checkingString.indexOf("GPGI") > -1){
                tempInt = mboremote.getInt("COMPNT_QTY") ;
                groundPoleNumGI = groundPoleNumGI + tempInt;               
               }else if(checkingString.indexOf("GPMS") > -1){
                tempInt = mboremote.getInt("COMPNT_QTY") ; 
                groundPoleNumMS = groundPoleNumMS + tempInt;                
               }else if(checkingString.indexOf("HPGI") > -1){
                tempInt = mboremote.getInt("COMPNT_QTY") ; 
                highPoleNumGI = highPoleNumGI + tempInt;                
               }else if(checkingString.indexOf("HPMS") > -1){
                tempInt = mboremote.getInt("COMPNT_QTY") ; 
                highPoleNumMS = highPoleNumMS + tempInt;                
               }
               
               
               
         }    
          
            
     
     
     //getting the Pole Painting Service
     mbosetremote = msBean.getMbo().getMboSet("LOC_WO");   
     mbosetremote.setWhere("istask = 'Y' and act_pm_dt is not null and PMNUM in (select PMNUM from PM where PM_TYP = 'POLE-PAINT' and siteid = 'TLS')");
     mbosetremote.setOrderBy(" act_pm_dt DESC");
     mbosetremote.reset();
     mboremote = mbosetremote.getMbo(0);
     if(mboremote!=null){
     
     lastPaintService = mboremote.getString("act_pm_dt");
     sPM = mboremote.getString("PMNUM");
     
     //getting the frequency
     mbosetremote = msBean.getMbo().getMboSet("LOC_PM");   
     mbosetremote.setWhere("PMNUM = '"+ sPM +"'");
     mbosetremote.reset();
     mboremote = mbosetremote.getMbo(0);
      if(mboremote!=null){
      PaintServiceFrequency = mboremote.getString("FREQUENCY");
      PaintServiceFrequency = PaintServiceFrequency + "  " + mboremote.getString("FREQUNIT");
      }
      
    
    }
   
   
   
   if(lastPaintService == ""){
    lastPaintService = msBean.getMbo().getString("LAST_POLE_PAINT_DT");
   }
   
   
   }
    %>
      <form	 action="poles.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                                                      Main Location Section                                   -->
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="130,100,303,132,315"	 form="mainForm"	 height="652"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 size="62"/>
            <psdi:textinput 	 label="Intersection No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INTERSEC_NUM"	 displaytype="DEFAULT"/>
            
                        
                              
         <%	if (!rec.isNewRow())
	{
%>
              <psdi:textinput 	 label="Region:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="tlslocations"/>
               
                <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="loc_region.parent"	 displaytype="DEFAULT"	 readonly="true"/>
             
<%
	}else{
%>
     
     		<psdi:textinput 	 label="Region:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="lo3"	 displaytype="DEFAULT"	 lookup="tlslocations"/>
               
     
     <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="loc_region1.parent"	 displaytype="DEFAULT"	 readonly="true"/>
            
<%
	}
%>       
         
            
            <psdi:grid 	 id="grid5"	 border="true"	 colwidths="99,367,144"	 form="mainForm"	 height="399"	 title="Pole Details"	 top="64" >
               <psdi:grid 	 id="grid10"	 border="true"	 colwidths="144,160"	 form="mainForm"	 height="142"	 title="Installation Details"	 top="38"	 vspacing="0" >
                  <psdi:textinput 	 label="Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="POLE_INSTL_CTRTR"	 displaytype="DEFAULT"	 lookup="companies"/>
                  <psdi:textinput 	 label="Commissioning Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="POLE_COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="DLP End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="POLE_DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid11"	 border="true"	 colwidths="123,155"	 form="mainForm"	 height="152"	 left="0"	 title="Maintenance Details"	 top="179"	 vspacing="0" >
                  <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="POLE_MAINT_CTRT"	 displaytype="DEFAULT"	 lookup="servicecontracts"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_PMAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_PMAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_PMAINT.END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"	 title="Contract End Date"/>
               </psdi:grid>
               <psdi:grid 	 id="grid12"	 border="true"	 colwidths="183,150"	 form="mainForm"	 height="293"	 left="277"	 title="Painting Details"	 top="38" >
                  <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PAINT_CTRT_AFT"	 displaytype="DEFAULT"	 lookup="servicecontracts"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_PPMAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_PPMAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_PPMAINT.END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"	 title="Contract End Date"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="5"	 label="Painting Disabled (System):"	 mboattribute="SYS_DISABLED"	 mbosetid="rec" readonly="true"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Painting Disabled (User):"	 mboattribute="USR_DISABLED"	 mbosetid="rec"/>
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="7"	 text="Latest Pole Painting Date:"/>
                  <psdi:label 	 align="left"	 gridcol="2"	 gridrow="7"	 text="<%=lastPaintService%>"/>
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="8"	 text="Pole Painting Frequency:"/>
                  <psdi:label 	 align="left"	 gridcol="2"	 gridrow="8"	 text="<%=PaintServiceFrequency%>"/>
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="9"	 text="No of High Pole GI:"/>
                  <psdi:label 	 align="left"	 gridcol="2"	 gridrow="9"	 text="<%=Integer.toString(highPoleNumGI)%>"/>
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="10"	 text="No of High Pole MS:"/>
                  <psdi:label 	 align="left"	 gridcol="2"	 gridrow="10"	 text="<%=Integer.toString(highPoleNumMS)%>"/>
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="11"	 text="No of Ground Pole GI:"/>
                  <psdi:label 	 align="left"	 gridcol="2"	 gridrow="11"	 text="<%=Integer.toString(groundPoleNumGI)%>"/>
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="12"	 text="No of Ground Pole MS:"/>
                  <psdi:label 	 align="left"	 gridcol="2"	 gridrow="12"	 text="<%=Integer.toString(groundPoleNumMS)%>"/>
               </psdi:grid>
               <psdi:textarea 	 gridcol="2"	 gridrow="15"	 label="Remarks:"	 mboattribute="pole_rmk"	 mbosetid="rec"	 numcols="80"	 numrows="3"/>
            </psdi:grid>
            <psdi:grid 	 id="grid6"	 border="true"	 colwidths="152,219"	 form="mainForm"	 height="309"	 left="609"	 title="Push Button Details"	 top="64" >
               <psdi:textinput 	 label="Installation Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PB_INSTL_CTRTR"	 displaytype="CARDNUM"	 lookup="companies"/>
               <psdi:textinput 	 label="Installation Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PB_INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="DLP End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PB_DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PB_TYP"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="No of Big PB:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="num_pb_big"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="No of Small PB:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="num_pb_small"	 displaytype="DEFAULT"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="7"	 label="Remarks:"	 mboattribute="pb_rmk"	 mbosetid="rec"	 numcols="35"	 numrows="9"/>
            </psdi:grid>
            <psdi:grid 	 id="grid8"	 border="true"	 colwidths="152,219"	 form="mainForm"	 height="292"	 left="609"	 title="CountDown Details"	 top="360"	 vspacing="0" >
               <psdi:textinput 	 label="Installation Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CD_INSTL_CTRTR"	 displaytype="CARDNUM"	 lookup="companies"/>
               <psdi:textinput 	 label="Installation Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CD_INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="DLP End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CD_DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CD_TYP"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="No of CountDown:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="NUM_CD"	 displaytype="DEFAULT"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="6"	 label="Remarks:"	 mboattribute="cd_rmk"	 mbosetid="rec"	 numcols="35"	 numrows="9"/>
            </psdi:grid>
            <psdi:grid 	 id="grid7"	 border="true"	 colwidths="152,170,123,165"	 form="mainForm"	 height="190"	 left="0"	 title="Buzzer Details"	 top="462" >
               <psdi:textinput 	 label="Installation Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="BZ_INSTL_CTRTR"	 displaytype="CARDNUM"	 lookup="companies"/>
               <psdi:textinput 	 label="Installation Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="BZ_INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="No of Audible Alarm:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="num_bz_aual"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="DLP End Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="BZ_DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="No of Audio Tactile:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="num_bz_atcu"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Type:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="BZ_TYP"	 displaytype="DEFAULT"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="4"	 label="Remarks:"	 mboattribute="bz_rmk"	 mbosetid="rec"	 numcols="70"	 numrows="5"/>
            </psdi:grid>
			
			   <psdi:grid 	 id="grid8"	 border="true"	 colwidths="152,170,123,165"	 form="mainForm"	 height="220"	 left="0"	 title="IPC Details"	 top="650" >
               <psdi:textinput 	 label="Installation Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="IPC_INSTL_CTRTR"	 displaytype="CARDNUM"	 lookup="companies"/>
               <psdi:textinput 	 label="Installation Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="IPC_INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="DLP End Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="IPC_DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Type:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="IPC_TYP"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="No of IPC:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="NUM_IPC"	 displaytype="DEFAULT"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="4"	 label="Remarks:"	 mboattribute="IPC_RMK"	 mbosetid="rec"	 numcols="70"	 numrows="4"/>
            </psdi:grid>

			 <psdi:grid 	 id="grid8"	 border="true"	 colwidths="152,219"	 form="mainForm"	 height="220"	 left="609"	 title="Green Man Plus Details"	 top="650"	 vspacing="0" >
				
				<psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="GMP_INSTL_CTRTR"	 displaytype="DEFAULT"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Installation Contractor:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MMAINT.vendor"	 displaytype="CARDNUM"	readonly="true" />
               <psdi:textinput 	 label="Installation Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="GMP_INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="DLP End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="GMP_DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
			    <psdi:textinput 	 label="Commissioning Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="GMP_COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Type:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="GMP_TYP"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="No of GMP:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="NUM_GMP"	 displaytype="DEFAULT"/>
               <psdi:textarea 	 label="Remarks:"  gridrow="8"	gridcol="2"		 mboattribute="GMP_RMK"	 mbosetid="rec"	 numcols="35"	 numrows="2"/>
            </psdi:grid>

         </psdi:grid>
         <br>

		 <psdi:grid 	 id="grid1"	 top='970' left='13' vspacing="-10" >
         <psdi:table	 form="mainForm"	 id="pole_table"	 mbosetid="LOCPOLEATTR"	 parentmbo="rec"	 relationship="LOCPOLEATTR"	 rowsperpage="6"	 tabletype="editable"	 title="Poles Data" >
            <psdi:appdefault mboattribute="pole_compnt_typ" defaultvalue="POLES"/>
            <psdi:tablebody	 norowmsg="No Poles found." >
               <psdi:columndefinition 	 dataattribute="COMPNT_CODE"	 description="Pole"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="LOC_POLE_DYNA.description"	 description="Description"	 showfilterfield="false"	 sortable="false"	 width="50%"/>
               <psdi:columndefinition 	 dataattribute="COMPNT_QTY"	 description="No of Pole"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Pole"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="149,308,155,366"	 form="mainForm" >
                     <psdi:textinput 	 label="Pole:"	 gridrow="1"	 gridcol="2"	 mbosetid="LOCPOLEATTR"	 mboattribute="COMPNT_CODE"	 displaytype="DEFAULT"	 lookup="poledescriptions"/>
                     <psdi:textinput 	 label="Description:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOCPOLEATTR"	 mboattribute="LOC_POLE_DYNA.description"	 displaytype="DESCRIPTION"	 readonly="true"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="LOCPOLEATTR"	 mboattribute="location"	 style="display:none;"/>
                     <psdi:textinput 	 label="No of Pole:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOCPOLEATTR"	 mboattribute="COMPNT_QTY"/>
                     <psdi:grid 	 id="grid13"	 colwidths="106,143"	 form="mainForm"	 left="699"	 title="Data Modified"	 top="-7" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOCPOLEATTR"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOCPOLEATTR"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
                     </psdi:grid>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="3"	 buttonwidth="120"	 form="mainForm"	 top="40" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Pole"/>
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
		 </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                      end jsp\app\tstloc\poles.jsp                                     -->
