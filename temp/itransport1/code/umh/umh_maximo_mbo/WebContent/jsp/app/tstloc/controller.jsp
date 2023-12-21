
<!--                                                       begin jsp\app\tstloc\aspect.jsp.                              -->

<%--                                                      
*********************************************************************************************************
Name: controller.jsp

controller page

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
<psdi:appdefault mboattribute="GLIDE_IND" defaultvalue="N"/>
<psdi:appdefault mboattribute="HAS_DL" defaultvalue="N"/>
<psdi:appdefault mboattribute="type" defaultvalue="OPERATING"/>
<psdi:appdefault mboattribute="loc_typ" defaultvalue="JUNCTION"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - TLS Traffic Signal - controller</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <% MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
  
        String checkingString = "";
  MboSetRemote mbosetremote;
  MboRemote mboremote;
  String lastControllerService = "",ControllerServiceFrequency = "";
  String lastPestService = "",PestServiceFrequency = "";
  String sPM = "";
  mboremote = null;
  if(msBean.isEmpty() == false){
  
   //getting the Controller Service
   mbosetremote = msBean.getMbo().getMboSet("LOC_WO");   
   mbosetremote.setWhere("istask = 'Y' and act_pm_dt is not null and PMNUM in (select PMNUM from PM where (PM_TYP = 'CTLR' OR PM_TYP='CTLR(JAL)') and siteid = 'TLS')");
   mbosetremote.setOrderBy(" act_pm_dt DESC");
   mbosetremote.reset();
   mboremote = mbosetremote.getMbo(0);
   if(mboremote!=null){
   
    lastControllerService = mboremote.getString("act_pm_dt");
    sPM = mboremote.getString("PMNUM");
    
    //getting the frequency
    mbosetremote = msBean.getMbo().getMboSet("LOC_PM");   
    mbosetremote.setWhere("PMNUM = '"+ sPM +"'");
    mbosetremote.reset();
    mboremote = mbosetremote.getMbo(0);
    if(mboremote!=null){
     ControllerServiceFrequency = mboremote.getString("FREQUENCY");
     ControllerServiceFrequency = ControllerServiceFrequency + "  " + mboremote.getString("FREQUNIT");
    }
    
    
    
    
   }
   
   //getting Pest Service 
   mbosetremote = msBean.getMbo().getMboSet("LOC_WO");   
   mbosetremote.setWhere("istask = 'Y' and act_pm_dt is not null and PMNUM in (select PMNUM from PM where (PM_TYP = 'PEST-CTLR' or PM_TYP = 'PEST-CTLR(JAL)') and siteid = 'TLS')");
   mbosetremote.setOrderBy(" act_pm_dt DESC");
   mbosetremote.reset();
   mboremote = mbosetremote.getMbo(0);
   if(mboremote!=null){
   
    lastPestService = mboremote.getString("act_pm_dt");
    sPM = mboremote.getString("PMNUM");
    
    //getting the frequency
    mbosetremote = msBean.getMbo().getMboSet("LOC_PM");   
    mbosetremote.setWhere("PMNUM = '"+ sPM +"'");
    mbosetremote.reset();
    mboremote = mbosetremote.getMbo(0);
    if(mboremote!=null){
     PestServiceFrequency = mboremote.getString("FREQUENCY");
     PestServiceFrequency = PestServiceFrequency + "  " + mboremote.getString("FREQUNIT");
    }
    
    
    
    
   }
   
   
   
			if(lastControllerService == ""){
				lastControllerService = msBean.getMbo().getString("LAST_CTLR_SVC_DT");
			}
			
			if(lastPestService == ""){
				lastPestService = msBean.getMbo().getString("LAST_PEST_SVC_DT");
			}
			
   
   
  //msBean.getMbo().setValue("LO1","REGION");
  }
  
       
      %>
      <form	 action="controller.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                                            Main Location Section                              -->
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="130,100,342,132,95,181"	 form="mainForm"	 height="500"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	size="62" 	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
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
         
            <psdi:grid 	 id="grid5"	 border="true"	 colwidths="230,176,62,236,193,28,29,26"	 form="mainForm"	 height="442"	 title="Controller Details"	 top="58"	 vspacing="21" >
               <psdi:grid 	 id="grid7"	 border="true"	 colwidths="178,153,96,94"	 form="mainForm"	 left="0"	 title="Installation Details"	 top="37" >
                  <psdi:grid 	 id="grid11"	 colwidths="178"	 form="mainForm"	 left="285"	 top="122" >
                     <psdi:textinput 	 gridrow="1"	 gridcol="1"	 mbosetid="rec"	 mboattribute="CNTLR_TYP.DESCRIPTION"	 displaytype="NAME"	 readonly="true"/>
                  </psdi:grid>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CTLR_INSTL_CTRTR"	 displaytype="CARDNUM"	 lookup="companies"/>
                  <psdi:textinput 	 label="Commissioning Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CTLR_COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="DLP End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CTLR_DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 />
                  <psdi:textinput 	 label="Decommissioning Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CTLR_DECOMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Controller Type:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CTLR_TYP"	 displaytype="DEFAULT"	 lookup="controllerType"/>
                  <psdi:textinput 	 label="No of Controller:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="NUM_CTLR"/>
                  <psdi:textinput 	 label="No of Meter Box:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="NUM_METER_BOX"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="No of Distribution Box:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="NUM_DISTBN_BOX"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Controller Parts:"	 gridrow="9"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CTLR_PARTS"	 displaytype="description"/>
               </psdi:grid>
               <psdi:grid 	 id="grid6"	 border="true"	 colwidths="148,250,62"	 form="mainForm"	 height="243"	 left="520"	 title="Maintenance Details"	 top="37" >
                  <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CTLR_MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_CMAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_CMAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
                  

		        <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="LOC_SERV_CMAINT.END_DT" 	 displaytype="DATETIME"	 lookup="datelookup"	 
             title="Contract End Date"/>
        		
       			
                  <psdi:grid 	 id="grid6"	 colwidths="224,174"	 form="mainForm"	 left="10"	 top="125" >
                     <psdi:label 	 align="right"	 gridcol="1"	 gridrow="1"	 text="Latest Controller Service Date:"/>
                     <psdi:label 	 align="left"	 gridcol="2"	 gridrow="1"	 text="<%=lastControllerService%>"/>
                     <psdi:label 	 align="right"	 gridcol="1"	 gridrow="2"	 text="Controller Service Frequency:"/>
                     <psdi:label 	 align="left"	 gridcol="2"	 gridrow="2"	 text="<%=ControllerServiceFrequency%>"/>
                     <psdi:label 	 align="right"	 gridcol="1"	 gridrow="3"	 text="Latest Pest Service Date:"/>
                     <psdi:label 	 align="left"	 gridcol="2"	 gridrow="3"	 text="<%=lastPestService%>"/>
                     <psdi:label 	 align="right"	 gridcol="1"	 gridrow="4"	 text="Pest Service Frequency:"/>
                     <psdi:label 	 align="left"	 gridcol="2"	 gridrow="4"	 text="<%=PestServiceFrequency%>"/>
                  </psdi:grid>
               </psdi:grid>
               <psdi:textarea 	 gridcol="2"	 gridrow="13"	 label="Remarks:"	 mboattribute="CTLR_RMK"	 mbosetid="rec"	 numcols="114"	 numrows="8"/>
				
				 <psdi:grid 	 id="grid7"	 border="true"	 colwidths="230,176,62,236,193,28,29,26" title="IRS Controller Details" form="mainForm"	vspacing="21"  top="450" >
                    <psdi:textinput 	 label="Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CTLR_IRS_CTRTR"	 displaytype="CARDNUM"	 lookup="companies"/>
					<psdi:textinput 	 label="Decommissioning Date:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="IRS_DECOMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
					<psdi:textinput 	 label="Commissioning Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="IRS_COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
					 <psdi:textinput 	 label="Type:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="IRS_TYPE"	 displaytype="DEFAULT"	/>
					  <psdi:grid 	 id="grid12"	 colwidths="178"	 form="mainForm"	 left="335"	 top="55" >
                     <!--psdi:textinput 	 gridrow="1"	 gridcol="1"	 mbosetid="rec"	 mboattribute="IRS_TYPE.DESCRIPTION"	 displaytype="NAME"	 readonly="true"/-->
						</psdi:grid>
					  <psdi:textinput 	 label="DLP End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="IRS_DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 />
					   <psdi:textinput 	 label="No Of IRS:"	 gridrow="3"	 gridcol="5"	 mbosetid="rec"	 mboattribute="IRS_NUM_CTLR"	 />
                  </psdi:grid>

            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--                                                      end jsp\app\tstloc\aspect.jsp                             -->
