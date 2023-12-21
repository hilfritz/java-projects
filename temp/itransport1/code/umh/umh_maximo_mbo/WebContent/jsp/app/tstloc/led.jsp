
<!--                                                       begin jsp\app\tstloc\led.jsp.                              -->

<%--                                                      
*********************************************************************************************************
Name: led.jsp

LED page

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
<title>MAXIMO - TLS Traffic Signal - LED</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <% 
       MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
  String locationID = "";
  String checkingString = "";
  MboSetRemote mbosetremote;
  MboRemote mboremote; 
  String lastLEDCleanService = "",lastLEDReplaceService= "",LEDReplaceServiceFrequency="",LEDCleanServiceFrequency="",sPM="";      
         
  int ledNum  = 0,VEHnum=0,PEDnum=0,JALnum=0,tempIntValue=0;
        
        if(msBean.isEmpty() == false){
   locationID = msBean.getMbo().getString("location");
           //ste.tls.app.location.Locledattr.setKeyValue(locationID);
          ste.tls.app.location.Locpoleattr.setKeyValue(locationID);
          ste.tls.app.location.Locpoleattr.setKeyValue1("LED");
         
   mbosetremote = msBean.getMbo().getMboSet("LOCLEDATTR");
     
     
    //counting number of specific LED
          
         int s7int = mbosetremote.count();
           
            
          for(int i = 0;i<s7int;i++){
                
                mboremote = mbosetremote.getMbo(i);
                checkingString = mboremote.getString("COMPNT_TYP");
                if(checkingString.equalsIgnoreCase("VEHICULAR ASPECT")){
                  tempIntValue = mboremote.getInt("COMPNT_QTY") ;
                  VEHnum = tempIntValue + VEHnum;
                }
                if(checkingString.equalsIgnoreCase("PEDESTRIAN ASPECT")){
                 tempIntValue = mboremote.getInt("COMPNT_QTY") ;
                 PEDnum = tempIntValue + PEDnum;
                }
                if(checkingString.equalsIgnoreCase("JAL ASPECT")){
                 tempIntValue = mboremote.getInt("COMPNT_QTY") ;
                 JALnum = tempIntValue + JALnum;
                }
               
                
                
          }  
            
            
            
            
            ledNum  = VEHnum+PEDnum+JALnum;
     
     
   //getting the LED Cleaning Service
   mbosetremote = msBean.getMbo().getMboSet("LOC_WO");   
   mbosetremote.setWhere("istask = 'Y' and act_pm_dt is not null and PMNUM in (select PMNUM from PM where PM_TYP = 'LED-CLEAN' and siteid = 'TLS')");
   mbosetremote.setOrderBy(" act_pm_dt DESC");
   mbosetremote.reset();
   mboremote = mbosetremote.getMbo(0);
   if(mboremote!=null){
   lastLEDCleanService = mboremote.getString("act_pm_dt");
   sPM = mboremote.getString("PMNUM");
   
   //getting the frequency
   mbosetremote = msBean.getMbo().getMboSet("LOC_PM");   
   mbosetremote.setWhere("PMNUM = '"+ sPM +"'");
   mbosetremote.reset();
   mboremote = mbosetremote.getMbo(0);
    if(mboremote!=null){
    LEDCleanServiceFrequency = mboremote.getString("FREQUENCY");
    LEDCleanServiceFrequency = LEDCleanServiceFrequency + "  " + mboremote.getString("FREQUNIT");
    }
   }
   
   
   //getting the LED Replacement Service
   mbosetremote = msBean.getMbo().getMboSet("LOC_WO");   
   mbosetremote.setWhere("istask = 'Y' and act_pm_dt is not null and PMNUM in (select PMNUM from PM where PM_TYP = 'LED-REPLACE' and siteid = 'TLS')");
   mbosetremote.setOrderBy(" act_pm_dt DESC");
   mbosetremote.reset();
   mboremote = mbosetremote.getMbo(0);
   if(mboremote!=null){
   lastLEDReplaceService = mboremote.getString("act_pm_dt");
      sPM = mboremote.getString("PMNUM");
   
   //getting the frequency
   mbosetremote = msBean.getMbo().getMboSet("LOC_PM");   
   mbosetremote.setWhere("PMNUM = '"+ sPM +"'");
   mbosetremote.reset();
   mboremote = mbosetremote.getMbo(0);
    if(mboremote!=null){
    LEDReplaceServiceFrequency = mboremote.getString("FREQUENCY");
    LEDReplaceServiceFrequency = LEDReplaceServiceFrequency + "  " + mboremote.getString("FREQUNIT");
    }



   }
   
			if(lastLEDReplaceService == ""){
				lastLEDReplaceService = msBean.getMbo().getString("LED_LAST_REPL_DT");
			}
			
			
			
        }
    %>
   
      <form	 action="led.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                                      Main Location Section                           -->
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="162,109,325,112,134,109,29"	 form="mainForm"	 height="428"	 left="15"	 vspacing="-10" >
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
            



            <psdi:grid 	 id="grid6"	 border="true"	 colwidths="218,202,61"	 form="mainForm"	 height="132"	 left="0"	 title="Summary of LED"	 top="194"	 vspacing="0" >
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="1"	 text="No of Vehicle LED:"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="1"	 text="<%=Integer.toString(VEHnum)%>"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="2"	 text="No of Pedestrian LED:"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="2"	 text="<%=Integer.toString(PEDnum)%>"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="3"	 text="No of JAL LED:"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="3"	 text="<%=Integer.toString(JALnum)%>"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="4"	 text="Total No of LED Signal:"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="4"	 text="<%=Integer.toString(ledNum)%>"/>
            </psdi:grid>
            <psdi:grid 	 id="grid7"	 border="true"	 colwidths="165,218,117"	 form="mainForm"	 height="365"	 left="480"	 title="Maintenance Details"	 top="63"	 vspacing="0" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LED_MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_LMAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_LMAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
               
               
               




		        <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="LOC_SERV_LMAINT.END_DT" 	 displaytype="DATETIME"	 lookup="datelookup"	 
             title="Contract End Date"/>






       			
       			
               
               <psdi:grid 	 id="grid7"	 colwidths="220,165"	 form="mainForm"	 left="12"	 top="158"	 vspacing="0" >
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="1"	 text="Latest LED Cleaning Date:"/>
                  <psdi:label 	 align="left"	 gridcol="2"	 gridrow="1"	 text="<%=lastLEDCleanService%>"/>
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="2"	 text="LED Cleaning Frequency:"/>
                  <psdi:label 	 align="left"	 gridcol="2"	 gridrow="2"	 text="<%=LEDCleanServiceFrequency%>"/>
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="3"	 text="Latest LED Replacement Date:"/>
                  <psdi:label 	 align="left"	 gridcol="2"	 gridrow="3"	 text="<%=lastLEDReplaceService%>"/>
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="4"	 text="LED Replacement Frequency:"/>
                  <psdi:label 	 align="left"	 gridcol="2"	 gridrow="4"	 text="<%=LEDReplaceServiceFrequency%>"/>
               </psdi:grid>
            </psdi:grid>
            <psdi:grid 	 id="grid5"	 border="true"	 colwidths="230,150,101"	 form="mainForm"	 left="0"	 title="Installation Details"	 top="63"	 vspacing="0" >
               <psdi:textinput 	 label="Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LED_INSTL_CTRTR"	 displaytype="NAME"	 lookup="companies"/>
               <psdi:textinput 	 label="Installation Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LED_INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Retrofitted Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LED_RETRO_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="DLP End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LED_DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	/>
            </psdi:grid>
            <psdi:grid 	 id="grid6"	 border="true"	 colwidths="165,214,102"	 form="mainForm"	 height="106"	 left="0"	 title="Warranty Details"	 top="322"	 vspacing="0" >
               <psdi:textinput 	 label="Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LED_WRTY_CTRTR"	 displaytype="NAME"	 lookup="companies"/>
               <psdi:textinput 	 label="Warranty Start Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LED_WRTY_STR_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Warranty End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LED_WRTY_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
         </psdi:grid>
         <br>
         <psdi:table	 form="mainForm"	 id="led_table"	 mbosetid="LOCLEDATTR"	 parentmbo="rec"	 relationship="LOCLEDATTR"	 rowsperpage="6"	 tabletype="editable"	 title="LED Data" >
            <psdi:appdefault mboattribute="pole_compnt_typ" defaultvalue="LED"/>
            <psdi:tablebody	 norowmsg="No LED found." >
               <psdi:columndefinition 	 dataattribute="COMPNT_TYP"	 description="LED Type"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="COMPNT_CODE"	 description="LED"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="LOC_LED_DYNA.description"	 description="Description"	 width="30%" sortable="false" showfilterfield="false"/>
               <psdi:columndefinition 	 dataattribute="COMPNT_QTY"	 description="No of LED"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New LED"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="134,149,96,290,107,173"	 form="mainForm" >
                     <psdi:textinput 	 label="LED Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="LOCLEDATTR"	 mboattribute="COMPNT_TYP"	 displaytype="CARDNUM"	 lookup="leddescriptions"/>
                     <psdi:grid 	 id="grid13"	 colwidths="106,143"	 form="mainForm"	 left="699"	 title="Data Modified"	 top="-7" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOCLEDATTR"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOCLEDATTR"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
                     </psdi:grid>
                     <psdi:textinput 	 label="LED:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOCLEDATTR"	 mboattribute="COMPNT_CODE"	 displaytype="DEFAULT"	 lookup="leddescriptions"/>
                     <psdi:textinput 	 label="Description:"	 gridrow="2"	 gridcol="4"	 mbosetid="LOCLEDATTR"	 mboattribute="LOC_LED_DYNA.description"	 displaytype="DESCRIPTION"	 readonly="true"/>
                     <psdi:textinput 	 label="No of LED:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOCLEDATTR"	 mboattribute="COMPNT_QTY"/>
                     <psdi:textinput 	 gridrow="3"	 gridcol="4"	 mbosetid="LOCLEDATTR"	 mboattribute="location"	 style="display:none;"/>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="3"	 buttonwidth="120"	 form="mainForm"	 top="40" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New LED"/>
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                      end jsp\app\tstloc\led.jsp                             -->
