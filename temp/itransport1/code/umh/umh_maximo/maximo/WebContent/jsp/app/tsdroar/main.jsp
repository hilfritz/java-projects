
<!--                                                                   begin jsp\app\location\main.jsp.                                    -->

<%--                                                                  
*********************************************************************************************************
Name: main.jsp

Location Main Form.
This page is used to create a new piece of location, view existing location information, and edit also to edit a location.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
                                 --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.text.SimpleDateFormat,psdi.server.*,java.sql.*,psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                           
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="132,121,136,108,121,354"	 form="mainForm"	 height="120" >
                     <psdi:textinput 	 label="Loop No:"	 gridrow="1"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="EQ21"/>
                     <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Loop Disabled?"	 mboattribute="DISABLED"	 mbosetid="LOC_EQ"/>
                     <psdi:textinput 	 label="Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="LOOP_TYP"	 lookup="looptypes"/>
                     <psdi:textinput 	 label="Function:"	 gridrow="2"	 gridcol="4"	 mbosetid="LOC_EQ"	 mboattribute="FUNC"	 displaytype="DEFAULT"	 readonly="true"/>
                     <psdi:textinput 	 label="Monitoring Level:"	 gridrow="2"	 gridcol="6"	 mbosetid="LOC_EQ"	 mboattribute="MON_LVL"	 lookup="monlevels"/>
                     <psdi:textinput 	 label="Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="rmk"	 displaytype="DESCRIPTION"/>
                     <psdi:grid 	 id="grid13"	 colwidths="106,119"	 form="mainForm"	 left="738"	 title="Data Modified"	 top="3" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="CHANGEBY"	 displaytype="DEFAULT"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="CHANGEDATE"	 displaytype="DATETIME"/>
                     </psdi:grid>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="1"	 buttonwidth="120"	 form="mainForm"	 top="20" >
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>                                         set, rec, query, bookmarks, tempforkey, & prefs beans                                  --%>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location"  apprestrictions="LOC_TYP = 'JUNCTION' AND TYPE='OPERATING' ">
</psdi:standardappsets>
<psdi:actionpopupslist actionslist="LOCSTATUS"/>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />


<%
	int tempInt = 0;
	java.util.Date lastestReinstatementDate = null;
	
	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
				
				
				
				

			try{
			
				Connection connection = null;
				ResultSet rs;   
				String sLocation = rec.getString("location");
				String sSiteid = rec.getString("siteid");
				String sSQL = "";
				
				connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
	            
				Statement stmt = connection.createStatement();
				
				
				/*
				 *	Query to find at least 1 workoder which is not in status CLOSE or CAN and wo19 is null
				 */
				 
				sSQL = " select count(*) as outstandingWO from maximo.workorder where " +
				" wojp1 in ('TSDWO','TSDWOCON') and " +
				" wonum in ( " +
				" select distinct parent from maximo.workorder where " +
				" location='"+sLocation+"' and siteid='"+sSiteid+"' and eqnum like '"+sLocation+"_%' and wo19 is null and status not in ('CLOSE','CAN') and problemcode='FAULTY' " +
				" and wojp1 in ('TSDWO','TSDWOCON') " +
				" ) and siteid='"+sSiteid+"' and status not in ('CLOSE','CAN','ACK','FLTFOUND','INPRG','PENDING') and origin_wo is not null and wo19 is null " ;
				
				rs = stmt.executeQuery(sSQL);
		    	if(rs.next()){			    			
					tempInt = rs.getInt("outstandingWO");					
				}
				
				rs.close();
				rs = null;
				
				//System.out.println("outstandingWO = "+tempInt);
				
				
				if(tempInt<1){
					/*
					 *	Query the latest end date
					 */
					 
					sSQL = " select max(reinst_dt) as LatestDate from maximo.workorder where " +
					" wojp1 in ('TSDWO','TSDWOCON') and " +
					" location='"+sLocation+"' and siteid='"+sSiteid+"' and status  in ('CLOSE') and eqnum like '"+sLocation+"_%'  and wo19 is null  and problemcode='FAULTY' " +
					" and parent in (select distinct wonum from workorder where siteid='"+sSiteid+"' " +
					" and wojp1 in ('TSDWO','TSDWOCON') and origin_wo is not null and wo19 is null  and status  in ('CLOSE')) " ;
				
					rs = stmt.executeQuery(sSQL);
			    	if(rs.next()){	
			    	
			    		lastestReinstatementDate = rs.getDate("LatestDate");					
						
					}
					
					rs.close();
					rs = null;
				}
				
				if(connection!=null){
					connection.close();
					connection=null;
				}
				
			

%>



<%

			}				
			catch(Exception e){
				System.out.println(e.toString());
			}
%>

<html>
   <head>
<title>TLS Road Opening Restriction</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="150,830"	 form="mainForm"	 height="389"	 left="15"	 title="Traffic Signal Details"	 vspacing="-10" >

            <!--                                                                                      Main Location Section                                           -->
            <psdi:grid 	 id="grid2"	 colwidths="150,110,158,144,260,131,21"	 form="mainForm"	 height="124"	 left="3"	 top="30"	 vspacing="10" >
               <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="loc_region.parent"	 displaytype="DEFAULT" readonly="true"/>
               
               
               <psdi:label 	 align="right"	 gridcol="5"	 gridrow="1"	 text="Latest Loop Reinstatement Date:"/>
               <%if(lastestReinstatementDate!=null){%>
               <psdi:label 	 align="left"	 gridcol="6"	 gridrow="1"	 text="<%=sdf.format(lastestReinstatementDate)%>"/>
               <%}%>
               
               
               
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Disabled:"	 mboattribute="disabled"	 mbosetid="rec" readonly="true"/>
               <psdi:textinput 	 label="Region:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="parent"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="2"	 label="VIP:"	 mboattribute="IS_VIP"	 mbosetid="rec" readonly="true"/>
               <psdi:textinput 	 label="Last Entered Loop Reinstatement Date:"	 gridrow="2"	 gridcol="6"	 mbosetid="rec"	 mboattribute="LST_REINST_DT"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT" readonly="true"/>
               <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 readonly="true"/>
               <psdi:textinput 	 label="Jn Monitoring Level:"	 gridrow="3"	 gridcol="6"	 mbosetid="rec"	 mboattribute="JUNC_MON_LVL"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Intersection No:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INTERSEC_NUM"	 displaytype="DEFAULT" readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid3"	 border="true"	 colwidths="152,48,300,80,80,80,80,80,80"	 form="mainForm"	 height="243"	 left="0"	 title="Restriction Details"	 top="136" >
            
             	<psdi:label 	 align="left"	 gridcol="3"	 gridrow="1"	 text="(Please enter Y/N and then Saved)"/>
            
		      <%if(lastestReinstatementDate!=null && tempInt<1){
		      
		      %>
                <psdi:textinput 	 gridcol="2"	 gridrow="1"	 label="To Impose Restriction:"		 mbosetid="rec"	 mboattribute="IMP_RSTC"	 displaytype="DEFAULT"  size="1"/>
               
               <% } else{ %>
               
               <psdi:textinput 	 gridcol="2"	 gridrow="1"	 label="To Impose Restriction:"		 mbosetid="rec"	 mboattribute="IMP_RSTC"	 displaytype="DEFAULT"	 	readonly="true"  size="1"/>
               
               
               <% }  %>
               <psdi:grid 	 id="grid4"	 border="true"	 colwidths="152"	 form="mainForm"	 height="184"	 left="152"	 title="To Impose"	 top="59" >
               </psdi:grid>
               <psdi:grid 	 id="grid5"	 border="true"	 colwidths="200"	 form="mainForm"	 height="184"	 left="303"	 title="Input Date"	 top="59" >
                  <psdi:grid 	 id="grid6"	 border="false"	 colwidths="37,155"	 form="mainForm"	 gridpadding="6"	 height="40"	 left="3"	 top="130" >
                     
                  
		      <%if(lastestReinstatementDate!=null && tempInt<1 && rec.getString("IMP_RSTC").equalsIgnoreCase("N")){
		      
		      %>
                 <psdi:textinput 	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="N_Date"	 displaytype="DATETIME"	 lookup="datelookup"/>
                     
               <% } else{ %>
               
                <psdi:textinput 	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="N_Date"	 displaytype="DATETIME"	 readonly="true"/>
                      
               
               <% }  %>
               
                  
                  </psdi:grid>
               </psdi:grid>
               <psdi:grid 	 id="grid7"	 border="true"	 colwidths="200"	 form="mainForm"	 height="184"	 left="502"	 title="Last Entered Date"	 top="59" >
                  <psdi:grid 	 id="grid8"	 border="true"	 colwidths="200"	 form="mainForm"	 height="80"	 left="0"	 top="34" >
                     <psdi:grid 	 id="grid9"	 border="false"	 colwidths="37,155"	 form="mainForm"	 gridpadding="6"	 height="35"	 left="3"	 top="2" >
                        <psdi:textinput 	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Y_Start_last"	 displaytype="DATETIME"	 readonly="true"/>
                     </psdi:grid>
                     <psdi:grid 	 id="grid10"	 border="false"	 colwidths="37,155"	 form="mainForm"	 gridpadding="6"	 height="35"	 left="3"	 top="41" >
                        <psdi:textinput 	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Y_End_last"	 displaytype="DATETIME"	 readonly="true"/>
                     </psdi:grid>
                  </psdi:grid>
                  <psdi:grid 	 id="grid11"	 border="false"	 colwidths="37,155"	 form="mainForm"	 gridpadding="6"	 height="40"	 left="3"	 top="130" >
                     <psdi:textinput 	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="N_Date_last"	 displaytype="DATETIME"	 readonly="true"/>
                  </psdi:grid>
               </psdi:grid>
               <psdi:grid 	 id="grid12"	 border="true"	 colwidths="234"	 form="mainForm"	 height="184"  gridpadding="0"	 left="701"	 title="LAST REPAIRED RECORDS"	 top="59" >
                  <psdi:grid 	 id="grid30"	 border="false"	 colwidths="228"	 form="mainForm"	 gridpadding="0"	 height="135"	 left="2"	 top="34" >
                     <psdi:textarea 	 gridcol="1"	 gridrow="1"	 mboattribute="IMP_RMK_Y"	 mbosetid="rec"	 numcols="40"	 numrows="3"/>
                  </psdi:grid>
                  <psdi:grid 	 id="grid30"	 border="false"	 colwidths="228"	 form="mainForm"	 gridpadding="10"	title="Remarks" height="65"	 left="2"	 top="88" >
                     <psdi:textarea 	 gridcol="1"	 gridrow="1"	 mboattribute="IMP_RMK"	 mbosetid="rec"	 numcols="40"	 numrows="4"/>
                  </psdi:grid>
                  
               </psdi:grid>
               <psdi:grid 	 id="grid13"	 border="true"	 colwidths="152"	 form="mainForm"	 height="41"	 left="152"	 title="YES Start"	 top="93" >
               </psdi:grid>
               <psdi:grid 	 id="grid14"	 border="true"	 colwidths="200"	 form="mainForm"	 height="80"	 left="303"	 top="93" >
                  <psdi:grid 	 id="grid15"	 border="false"	 colwidths="37,155"	 form="mainForm"	 gridpadding="6"	 height="35"	 left="3"	 top="3" >
                    
                    
                    
		      <%if(lastestReinstatementDate!=null && tempInt<1 && rec.getString("IMP_RSTC").equalsIgnoreCase("Y")){
		      
		      %>
                 <psdi:textinput 	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Y_Start"	 displaytype="DATETIME"	 lookup="datelookup"/>
                    
               <% } else{ %>
               
                <psdi:textinput 	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Y_Start"	 displaytype="DATETIME"	 readonly="true"/>
                    
               
               <% }  %>
               
                     
                  </psdi:grid>
                  <psdi:grid 	 id="grid16"	 border="false"	 colwidths="37,155"	 form="mainForm"	 gridpadding="6"	 height="35"	 left="3"	 top="40" >
                     <psdi:textinput 	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Y_End"	 displaytype="DATETIME"	 readonly="true"/>
                  </psdi:grid>
               </psdi:grid>
               <psdi:grid 	 id="grid17"	 border="true"	 colwidths="152"	 form="mainForm"	 height="40"	 left="152"	 title="YES End"	 top="133" >
               </psdi:grid>
               
               <psdi:grid 	 id="grid18"	 border="false"	 colwidths="145"	 form="mainForm"	 height="40"	 left="156"	 title="NO Date"	 top="188" >
               
               
               
               </psdi:grid>
               <br>
            </psdi:grid>
         </psdi:grid>
         <b>
         <font style="color:red;" align="left">
         	&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;To Impose Restriction, WO Status must be CLOSE before selecting Y/N and 
         </font><br>
         <font style="color:red;" align="left">
         	&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; All WO with duplicated Loop No must be Cancel. 
         </font><br>
         </b>
         
         
         <psdi:table	 form="mainForm"	 id="Workorder_table"	 mbosetid="ROAR_WO_LOC"	 orderby="EQNUM"
         	 parentmbo="rec"	 relationship="ROAR_WO_LOC"	 rowsperpage="20"	 tabletype="dataonly"	 
         	 title="Task Workorder Details" >
            <psdi:tablebody	 norowmsg="No Workorder found." >
            
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Loop No"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="WO_EQPT.FUNC"	 description="Function"	 />
               
               <psdi:columndefinition 	 dataattribute="tsk_causecode"	 description="Cause Code"	 />
               <psdi:columndefinition 	 dataattribute="rmk_ct"	 description="CT Remarks"	 />
               <psdi:columndefinition 	 dataattribute="department"	 description="Dept/Agency"	/>
             
               <psdi:columndefinition 	 dataattribute="REINST_DT"	 description="Reinstatement Date"	/>
               
               
               <psdi:columndefinition 	 dataattribute="status"	 description="WO Status"	 />
               <psdi:columndefinition 	 dataattribute="parent"	 description="Parent WO"	/>
               <psdi:columndefinition 	 dataattribute="parent.origin_wo"	 description="Origin WO"	/>
               
               <psdi:columndefinition 	 dataattribute="fault_detect_dt"	 description="Fault Detected On"	 />  
                
               <psdi:columndefinition 	 dataattribute="parent.wfactive"	 description="In Workflow"	 />   
                    
                    
                     
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="0"	 buttonwidth="120"	 form="mainForm" >
            </psdi:grid>
         </psdi:table>
         
         
<%--                           
         <psdi:table	 form="mainForm"	 id="Loop_table"	 mbosetid="LOC_EQ"	 orderby="EQ21"	 parentmbo="rec"	 relationship="LOC_EQ_ROAR"	 rowsperpage="24"	 tabletype="dataonly"	 title="Loops Details" >
            <psdi:tablebody	 norowmsg="No Loop found." >
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Loop No"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="FUNC"	 description="Function"	 />
               
             
               <psdi:columndefinition 	 dataattribute="ROAR_WO.REINST_DT"	 description="Reinstatement Date"	/>
               
               <psdi:columndefinition 	 dataattribute="ROAR_WO.rmk_ct"	 description="CT Remarks"	 />
               
               <psdi:columndefinition 	 dataattribute="ROAR_WO.status"	 description="WO Status"	 />
               <psdi:columndefinition 	 dataattribute="ROAR_WO.department"	 description="Department"	/>
               <psdi:columndefinition 	 dataattribute="ROAR_WO.parent"	 description="Parent WO"	/>
               <psdi:columndefinition 	 dataattribute="ROAR_WO.parent.origin_wo"	 description="Origin WO"	/>
                   
                    
               <psdi:columndefinition 	 dataattribute="ROAR_WO.tsk_remedycode"	 description="Remedy Code"	 />
               <psdi:columndefinition 	 dataattribute="tsk_remedycode"	 description="Remedy Code"	 />
               <psdi:columndefinition 	 dataattribute="REINST_DT"	 description="Reinstatement Date"	/>
               <psdi:columndefinition 	 dataattribute="wo_status"	 description="WO Status"	 />
               <psdi:columndefinition 	 dataattribute="department"	 description="Department"	/>
                    
                     
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="0"	 buttonwidth="120"	 form="mainForm" >
            </psdi:grid>
         </psdi:table>
         
 --%>
         
         
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                  end jsp\app\location\main.jsp                                   -->
