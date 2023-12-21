
<!--                                               begin jsp\app\tstpm\main.jsp.                          -->

<%--                                              
*********************************************************************************************************
Name: main.jsp

PM's Main Form.
This page is used to create a new pm, view an existing pm, and edit a pm.

author : adji
*********************************************************************************************************
                       --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.text.*,java.util.*,psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                                set, rec, query, bookmarks, tempforkey, & prefs beans                        --%>
<psdi:standardappsets mboname="PM" actionclass="psdi.jsp.app.pm.Actions" orderby="pmnum" apprestrictions="SITEID = 'TLS'">
<psdi:appdefault mboattribute="ROUTE_TO_MTEAM" defaultvalue="N"/>
<psdi:appdefault mboattribute="disabled" defaultvalue="N"/>
<psdi:appdefault mboattribute="ismasterpm" defaultvalue="N"/>
<psdi:appdefault mboattribute="is_ssdy" defaultvalue="Y"/>
<psdi:appdefault mboattribute="is_hldy" defaultvalue="Y"/>
<psdi:appdefault mboattribute="is_loc" defaultvalue="N"/>
<psdi:appdefault mboattribute="is_leadtime" defaultvalue="N"/>
<psdi:appdefault mboattribute="wostatus" defaultvalue="WAPPR"/>
<psdi:appdefault mboattribute="worktype" defaultvalue="PM"/>
<psdi:appdefault mboattribute="adjnext_due" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_CNTRTOR_SCHD" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<%--  
<%

    MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
    int checkInt = 0;
    String checkString = "";
    java.util.Date lastCompDate = new java.util.Date(); 
    java.util.Date nextDate = new java.util.Date(); 
   	Calendar thecalendar = Calendar.getInstance();
    Format formatter = new SimpleDateFormat("dd/MM/yyyy");
	
    if(msBean.isEmpty() == false){
	    if (!rec.isNewRow())
		{
 		checkInt = msBean.getMbo().getInt("pmcounter");
 		checkString = msBean.getMbo().getString("firstdate");
 		if(checkInt == 0 && checkString.length() > 0){
 		
    	 	
    		checkString = msBean.getMbo().getString("frequnit");
    		
    	 	lastCompDate =  msBean.getMbo().getDate("firstdate");
	    	thecalendar.setTime(lastCompDate);		
	    	thecalendar.add(thecalendar.MONTH, 1);	
			thecalendar.set(Calendar.DAY_OF_MONTH, 1);
	    	thecalendar.add(thecalendar.DATE, -1);
			lastCompDate = thecalendar.getTime();
			
			nextDate = msBean.getMbo().getDate("firstdate");
			thecalendar.setTime(nextDate);
			    	
			if(checkString.equalsIgnoreCase("DAYS")){
				//Days Case					
	    	 	checkInt = msBean.getMbo().getInt("frequency") ;
	    	 	thecalendar.add(thecalendar.DATE, checkInt);
			}else if(checkString.equalsIgnoreCase("WEEKS")){
				//Week Case
	    	 	checkInt = msBean.getMbo().getInt("frequency") * 7 ;
	    	 	thecalendar.add(thecalendar.DATE, checkInt);
			}
			else if(checkString.equalsIgnoreCase("MONTHS")){
				//Months Case
	    	 	checkInt = msBean.getMbo().getInt("frequency") ;
	    	 	thecalendar.add(thecalendar.MONTH, checkInt);
			}
			else{
				//Year Case
	    	 	checkInt = msBean.getMbo().getInt("frequency") ;
	    	 	thecalendar.add(thecalendar.YEAR, checkInt);
			}
			
			thecalendar.set(Calendar.DAY_OF_MONTH, 1);
			nextDate = thecalendar.getTime();
			
			
			
			
			
			
			}
			
			
			
			
 			
 		}
    
    }


%>
  --%>



<html>
   <head>
<title>MAXIMO - Preventive Maintenance - PM</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                              Main PM Section                       -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="118,110,55,225,154,213,105"	 form="mainForm"	 height="109"	 left="15"	 vspacing="-10" >

            <%--                                              
			<psdi:checkbox   gridcol="6"  gridrow="1"  label="Rectify Status"  mboattribute="RECTIFY_STATUS"  mbosetid="rec"/>
            
                       --%>
            <psdi:textinput 	 label="PM:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmnum"/>
            <psdi:textinput 	 size="72" gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
            <psdi:textinput 	 label="System ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 lookup="servicecontracts"/>
            <psdi:textinput 	 label="Contract End Date:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="PM_SERV.end_dt"	 displaytype="DATETIME" readonly="true"/>
            <psdi:checkbox 	 gridcol="7"	 gridrow="2"	 label="Exclude Holiday"	 mboattribute="IS_HLDY"	 mbosetid="rec"/>
            <psdi:textinput 	 label="Contract No:"	 readonly="true"  gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PM_SERV.VENDORSCONTRACTNUM"/>
            <psdi:checkbox 	 gridcol="5"	 gridrow="3"	 label="Disabled"	 mboattribute="DISABLED"	 mbosetid="rec"/>
            <psdi:checkbox 	 gridcol="7"	 gridrow="3"	 label="Exclude Saturday and Sunday"	 mboattribute="IS_SSDY"	 mbosetid="rec"/>
            <psdi:textinput 	 label="PM Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PM_TYP"	 lookup="pmtypes"/>
         </psdi:grid>

         <psdi:grid 	 id="grid5"	 border="true"	 colwidths="118,239,623"	 form="mainForm"	 height="208"	 left="15"	 title="Job Details"	 vspacing="-10" >
            <psdi:grid 	 id="grid7"	 colwidths="330,153,238,162,42,43"	 form="mainForm"	 left="2"	 top="38" >
               <psdi:textinput 	 label="Work Order Status:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wostatus"	 readonly="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Lead Time Active"	 mboattribute="is_leadtime"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="worktype"	 readonly="true"/>
               <psdi:textinput 	 label="Lead Time (days):"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="leadtime"	 displaytype="PRIORITYOP"/>
            </psdi:grid>
            <psdi:grid 	 id="grid10"	 border="true"	 colwidths="980"	 height="112"	 left="0"	 top="96" >
               <psdi:grid 	 id="grid8"	 border="true"	 colwidths="326"	 form="mainForm"	 height="112"	 left="0"	 title="Work Order Generation Information"	 top="0" >
                 
                 <psdi:grid 	 id="grid9"	 colwidths="142,141"	 form="mainForm"	 left="24"	 top="35" >
                     <psdi:textinput 	 label="First Start Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="firstdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
                     
                    <psdi:textinput 	 label="Next Due Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="nextdate"	 displaytype="DATETIME"	readonly="true" />
                  
                  
                  
                  </psdi:grid>

                  
                  
               </psdi:grid>
               <psdi:grid 	 id="grid8"	 border="true"	 colwidths="326"	 form="mainForm"	 height="112"	 left="325"	 title="Time Details"	 top="0" >
                  <psdi:grid 	 id="grid9"	 colwidths="133,141"	 form="mainForm"	 left="24"	 top="35" >
                     <psdi:textinput 	 label="Counter:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmcounter"	 readonly="true"/>
                     <psdi:textinput 	 label="Frequency:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="frequency"/>
                     <psdi:textinput 	 label="Frequency Units:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="frequnit"	 lookup="valuelist"/>
                  </psdi:grid>
               </psdi:grid>
               <psdi:grid 	 id="grid13"	 border="true"	 colwidths="330"	 form="mainForm"	 height="112"	 left="650"	 title="Override Due Date"	 top="0" >
                  <psdi:grid 	 id="grid14"	 colwidths="161,136"	 form="mainForm"	 left="15"	 top="38" >
                     <psdi:textinput 	 label="Extended Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ext_date"	 displaytype="DATETIME"	 lookup="datelookup"/>
                     <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Adjust Next Due Date"	 mboattribute="adjnext_due"	 mbosetid="rec"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                              end jsp\app\tstpm\main.jsp                         -->
