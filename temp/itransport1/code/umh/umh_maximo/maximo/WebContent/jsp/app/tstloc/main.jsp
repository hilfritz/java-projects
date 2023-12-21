
<!--                                               begin jsp\app\tstloc\main.jsp.                          -->

<%--                                              
*********************************************************************************************************
Name: main.jsp

Location Main Form.
This page is used to create a new piece of location, view existing location information, and edit also to edit a location.

author : adji
*********************************************************************************************************
                       --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                                set, rec, query, bookmarks, tempforkey, & prefs beans                        --%>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location" apprestrictions="LOC_TYP = 'JUNCTION' AND TYPE='OPERATING'">
<psdi:appdefault mboattribute="IS_VIP" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PRIORITY" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="DISABLED" defaultvalue="N"/>
<psdi:appdefault mboattribute="GLIDE_IND" defaultvalue="N"/>
<psdi:appdefault mboattribute="is_ctlr" defaultvalue="N"/>
<psdi:appdefault mboattribute="HAS_DL" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_FEATURE" defaultvalue="N"/>
<psdi:appdefault mboattribute="type" defaultvalue="OPERATING"/>
<psdi:appdefault mboattribute="loc_typ" defaultvalue="JUNCTION"/>
<psdi:appdefault mboattribute="SYS_DISABLED" defaultvalue="N"/>
<psdi:appdefault mboattribute="USR_DISABLED" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:actionpopupslist actionslist="LOCSTATUS"/>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - TLS Traffic Signal</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <%@ page import="java.text.*" %>
      <% 
       
        MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
        String locationID = "";
        String checkingString = "",yearDiffString= "",yearDiff1String="",costAssetString="";
        MboSetRemote mbosetremote; 
        MboRemote mboremote;
        int JALnum,VEHnum,PEDnum,tempIntValue;
        NumberFormat dollarFormat = NumberFormat.getCurrencyInstance();
        NumberFormat nf = NumberFormat.getInstance();
        double totalcost,tempFloatValue,yearDiff,yearDiff1;
        totalcost = 0.00;
        yearDiff = 0.00;
        yearDiff1 = 0.00;
        tempIntValue = 0;
        JALnum = 0;
        VEHnum = 0;
        PEDnum = 0;

        Date checkDate = new Date(); 
  nf.setMaximumFractionDigits(2);
        
        if(msBean.isEmpty() == false){
         
         //msBean.getMbo().setValue("LO1","REGION");
         locationID = msBean.getMbo().getString("location");
         
         checkDate = msBean.getMbo().getDate("RECABLING_DT");
         if(checkDate == null){
          checkDate = msBean.getMbo().getDate("COMM_DT");
          if(checkDate!=null){
          java.util.Calendar cal1 = java.util.Calendar.getInstance(); 
          java.util.Calendar cal2 = java.util.Calendar.getInstance();   
          cal1.setTime(checkDate);          
          cal2.setTime(new Date());
          yearDiff  = ((cal2.get(Calendar.YEAR) - cal1.get(Calendar.YEAR))* 12 + (cal2.get(Calendar.MONTH) - cal1.get(Calendar.MONTH))); 
          yearDiff = yearDiff/12;
          yearDiff1 = yearDiff;

          }
         }else{
          java.util.Calendar cal1 = java.util.Calendar.getInstance(); 
          java.util.Calendar cal2 = java.util.Calendar.getInstance();   
          cal1.setTime(checkDate);          
          cal2.setTime(new Date());
          yearDiff  = ((cal2.get(Calendar.YEAR) - cal1.get(Calendar.YEAR))* 12 + (cal2.get(Calendar.MONTH) - cal1.get(Calendar.MONTH))); 
          yearDiff = yearDiff/12;
          
          checkDate = msBean.getMbo().getDate("COMM_DT");
          if(checkDate!=null){
          cal1.setTime(checkDate);          
          cal2.setTime(new Date());
          yearDiff1  = ((cal2.get(Calendar.YEAR) - cal1.get(Calendar.YEAR))* 12 + (cal2.get(Calendar.MONTH) - cal1.get(Calendar.MONTH))); 
          yearDiff1 = yearDiff1/12;
          }
         
         }
         
         
          mbosetremote = msBean.getMbo().getMboSet("LOCASPATTR"); 
          
         int s7int = mbosetremote.count();
           
            
          for(int i = 0;i<s7int;i++){
                
                mboremote = mbosetremote.getMbo(i);
                checkingString = mboremote.getString("COMPNT_TYP");
                if(checkingString.equalsIgnoreCase("VEHICULAR ASPECT")){
                  tempIntValue = mboremote.getInt("TOTAL") ;
                  VEHnum = tempIntValue + VEHnum;
                }
                if(checkingString.equalsIgnoreCase("PEDESTRIAN ASPECT")){
                 tempIntValue = mboremote.getInt("TOTAL") ;
                 PEDnum = tempIntValue + PEDnum;
                }
                if(checkingString.equalsIgnoreCase("JAL ASPECT")){
                 tempIntValue = mboremote.getInt("TOTAL") ;
                 JALnum = tempIntValue + JALnum;
                }
               
                
                
          }
          
          
          mbosetremote = msBean.getMbo().getMboSet("LOCASCOSTATTR"); 
          
      s7int = mbosetremote.count();
          
            
          for(int i = 0;i<s7int;i++){
                
                mboremote = mbosetremote.getMbo(i);
                tempFloatValue = mboremote.getDouble("COST_WO_GST") ;
                totalcost = tempFloatValue + totalcost;
                
          }  
            
            
           yearDiffString = nf.format(yearDiff) + " Year(s)" ;
           yearDiff1String = nf.format(yearDiff1) + " Year(s)" ;
           costAssetString = "$" + Double.toString(totalcost); 
          
        }
        
       
       
     %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="154,826"	 form="mainForm"	 height="785"	 left="15"	 title="Traffic Signal Details"	 vspacing="-10" >

            <!--                                                                  Main Location Section                                 -->
            <psdi:grid 	 id="grid2"	 colwidths="160,121,141,133,72,229,118"	 form="mainForm"	 height="500"	 left="3"	 top="30"	 vspacing="10" >

               <%--                            
               
               <psdi:textinput   label="Total Vehicular Aspect:"  gridrow="9"  gridcol="6"  mbosetid="rec"  mboattribute="NUM_VEH_ASP"  displaytype="DEFAULT" />
               <psdi:textinput   label="Total JAL Aspect:"  gridrow="10"  gridcol="6"  mbosetid="rec"  mboattribute="NUM_JAL_ASP"  displaytype="DEFAULT" />
               <psdi:textinput   label="Total Pedestrian Crossing:"  gridrow="11"  gridcol="6"  mbosetid="rec"  mboattribute="NUM_PED_ASP"  displaytype="DEFAULT" />
               <psdi:textinput   label="Type:"  gridrow="1"  gridcol="6"  mbosetid="rec"  mboattribute="loc_typ"  displaytype="DEFAULT"  lookup="locationtypes"/>
               
                          --%>
               <%--                   
               <psdi:textinput   label="Total Asset Cost:"  gridrow="9"  gridcol="2"  mbosetid="rec"  mboattribute="ASSET_COST"  displaytype="DEFAULT"/>
                        --%>
                                                
         <%	if (!rec.isNewRow())
	{
%>
              <psdi:textinput 	 label="Region:"	 gridrow="8"	gridcol="4"	 mbosetid="rec"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="tlslocations"/>   
               <psdi:textinput 	 label="Division:"	 gridrow="8"	gridcol="2"	 mbosetid="rec"	 mboattribute="loc_region.parent"	 displaytype="DEFAULT"	 readonly="true"/>
             
<%
	}else{
	msBean.getMbo().setValue("LO1","REGION");
%>
     
     		<psdi:textinput 	label="Region:"	  gridrow="8"	 gridcol="4"	 mbosetid="rec"	 mboattribute="lo3"	 displaytype="DEFAULT"	 lookup="tlslocations"/>  
            <psdi:textinput 	label="Division:" gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="loc_region1.parent"	 displaytype="DEFAULT"	 readonly="true"/>
            
<%
	}
%>       





               <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 displaytype="DESCRIPTION"   gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	size="62" 	 lookup="longdesc"/>
               <psdi:textinput 	 label="Intersection No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INTERSEC_NUM"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Leased Line No:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="LEASE_LINE_NUM"	 displaytype="CARDNUM"	 size="13"/>
               <psdi:textinput 	 label="Power Supply Acct No:"	 gridrow="3" gridcol="2"	 mbosetid="rec"	 mboattribute="PUB_ACC_NUM"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Asset Code:"	         gridrow="3" gridcol="4" mbosetid="rec"	 mboattribute="ASSET_NUM"	 displaytype="DEFAULT"	 size="13"/>
               <psdi:label 	      align="right"	 gridcol="3"	 gridrow="9"	 text="Junction Age:"/>
               <psdi:label 	      align="left"	 gridcol="4"	 gridrow="9"	 text="<%=yearDiff1String%>"/>
               <psdi:textinput 	 label="Commisioning Date:"	     gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Junction Type:"	         gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="JUNC_TYP"	 displaytype="DEFAULT"	 lookup="junctiontypes"	 size="13"/>
               <psdi:label 	 align="right"	 gridcol="3"	 gridrow="10"	 text="Equipment Age:"/>
               <psdi:label 	 align="left"	 gridcol="4"	 gridrow="10"	 text="<%=yearDiffString%>"/>


			   
				 <psdi:radiobuttongroup id="orrirr"  colwidths="210,160" form="mainForm"  mboattribute="orrirr" mbosetid="rec" >
                 <psdi:radiobutton 	gridrow="1" gridcol="6"  value="O"	text="ORR"/>
                 <psdi:radiobutton  gridrow="1" gridcol="7"  value="I"	text="IRR"/>
				  <psdi:textinput 	 label="GRC:"			 gridrow="2"	 gridcol="6"	 mbosetid="rec"	 mboattribute="grc"	 displaytype="DEFAULT" size="36" />
			 <psdi:textinput 	 label="CDC:"			 gridrow="3"	 gridcol="6"	 mbosetid="rec"	 mboattribute="cdc"	 displaytype="DEFAULT" size="36" />
			 <psdi:textinput 	 label="Constituency:"	 gridrow="4"	 gridcol="6"	 mbosetid="rec"	 mboattribute="constituency"	 displaytype="DEFAULT" size="36"/>
                 </psdi:radiobuttongroup>        
           
			
               
               
               
               <psdi:textinput 	 label="Decommisioning Date:" gridrow="5"	 gridcol="2"  mbosetid="rec"  mboattribute="DECOMM_DT"  displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Controller Type:"	 gridrow="5"	 gridcol="4"  mbosetid="rec"	 mboattribute="CTLR_TYP"	 readonly="true"	 size="13"/>
               <psdi:textinput 	                             gridrow="5"	 gridcol="5"	 mbosetid="rec"	 mboattribute="CNTLR_TYP.DESCRIPTION"	 displaytype="NAME"	  readonly="true"/>
                
               
               <psdi:label 	 align="right"	 gridcol="2"	 gridrow="9"	 text="Total Asset Cost:"/>
               <psdi:label 	 align="left"	 gridcol="3"	 gridrow="9"	 text="<%=costAssetString%>"/>
               <psdi:checkbox 	 label="Disabled"	 gridcol="2"	 gridrow="6"	  mboattribute="DISABLED"	 mbosetid="rec"/>
               <psdi:checkbox 	 label="Controller"	 gridcol="3"	 gridrow="6"	 mboattribute="is_ctlr"	 mbosetid="rec"/>
               <psdi:checkbox 	 label="Add. Features"	 gridcol="3" gridrow="7"	  mboattribute="is_feature"	 mbosetid="rec"/>
               <psdi:checkbox 	 label="GLIDE"	     gridcol="4"	 gridrow="6"	 mboattribute="GLIDE_IND"	 mbosetid="rec"/>
               <psdi:checkbox 	 label="Priority"	 gridcol="5"	 gridrow="6"	 mboattribute="IS_PRIORITY"	 mbosetid="rec"/>
               <psdi:label 	 text="Total JAL Aspect:" gridcol="2"	 gridrow="10"	align="right" />
               <psdi:label 	 align="left"	 gridcol="3"	 gridrow="10"	 text="<%=Integer.toString(JALnum)%>"/>
               <psdi:checkbox 	 label="Part time"	 gridcol="2"	 gridrow="7"	 mboattribute="IS_PART_TM"	 mbosetid="rec"/>
               <psdi:checkbox 	 label="VIP"	 gridcol="4"	 gridrow="7"	 mboattribute="IS_VIP"	 mbosetid="rec"/>
               <psdi:checkbox 	 label="Detector Loop"	 gridcol="5"	 gridrow="7"	 mboattribute="HAS_DL"	 mbosetid="rec"/>
               <psdi:label 	 align="right"	 gridcol="3"	 gridrow="11"	 text="Total Vehicular Aspect:"/>
               <psdi:label 	 align="left"	 gridcol="4"	 gridrow="11"	 text="<%=Integer.toString(VEHnum)%>"/>
               <psdi:textarea 	 label="Part time Operation Remarks:"	 gridcol="2"	 gridrow="13"	 mboattribute="PART_TM_OP"	 mbosetid="rec"	 numcols="75"	 numrows="11"/>
               <psdi:label 	 align="right"	 gridcol="2"	 gridrow="11"	 text="Total Pedestrian Crossing Aspect:"/>
               <psdi:label 	 align="left"	 gridcol="3"	 gridrow="11"	 text="<%=Integer.toString(PEDnum)%>"/>
               <psdi:textarea 	 label="Commisioning Remarks:"	 gridcol="2"	 gridrow="21"	 mboattribute="COMM_RMK"	 mbosetid="rec"	 numcols="75"	 numrows="11"/>
            </psdi:grid>
            <psdi:grid 	 id="grid4"	 border="true"	 colwidths="190,190"	 form="mainForm"	 left="600"	 title="Initial Installation Details"	 top="207" >
               <psdi:textinput 	 label="Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_CTRTR"	 displaytype="CARDNUM"	 lookup="companies"/>
               <psdi:textinput 	 label="Installation Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid6"	 border="true"	 colwidths="183,197"	 form="mainForm"	 left="600"	 title="Maintenance Details"	 top="359" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Re-cabling Contractor:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="RECABLING_CTRTR"	 displaytype="CARDNUM"/>
               <psdi:textinput 	 label="Last Re-cabling Date:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="RECABLING_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
           
		        <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="LOC_SERV_MAINT.END_DT" 	 displaytype="DATETIME"	 lookup="datelookup"	 
             title="Contract End Date"/>


            
       			
       			
       			
       			
           
            </psdi:grid>
            <psdi:grid 	 id="grid7"	 border="true"	 colwidths="190,190"	 form="mainForm"	 left="600"	 title="DLP End Date"	 top="294" >
               <psdi:textinput 	 label="DLP End Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="DLP_END_DT"	 displaytype="DATETIME" lookup="datelookup"/>
            </psdi:grid>
            <psdi:textarea 	 gridcol="2"	 gridrow="29"	 label="Junction Remarks:"	 mboattribute="rmk"	 mbosetid="rec"	 numcols="100"	 numrows="9"/>
            <psdi:grid 	 id="grid5"	 colwidths="106,143"	 form="mainForm"	 left="726"	 title="Data Modified"	 top="556"	 vspacing="10" >
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEBY"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEDATE"	 displaytype="DATETIME"		 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                              end jsp\app\tstloc\main.jsp                         -->
