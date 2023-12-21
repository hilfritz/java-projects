
<!--                                                                   begin jsp\app\location\main.jsp.                                    -->

<%--                                                                  
*********************************************************************************************************
Name: main.jsp

Location Main Form.
This page is used to create a new piece of location, view existing location information, and edit also to edit a location.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
                                 --%>
<%@ page buffer="1024kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.text.SimpleDateFormat,psdi.server.*,java.sql.*,psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<% String maximoDirectory;
	maximoDirectory = MXServer.getMXServer().getConfig().getProperty("mxe.home");
       				

%>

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


<script language="javascript">

	function checkMyType(){
	var i = document.getElementById("mycron_type").value;
		if(	 i == 1){
			document.getElementById("fix_1").style.display = "none";
			document.getElementById("fix_2").style.display = "none";
			document.getElementById("int_1").style.display = "";
			document.getElementById("int_2").style.display = "";
			document.getElementById("int_3").style.display = "";
		}
		else{
		
			document.getElementById("fix_1").style.display = "";
			document.getElementById("fix_2").style.display = "";
			document.getElementById("int_1").style.display = "none";
			document.getElementById("int_2").style.display = "none";
			document.getElementById("int_3").style.display = "none";
		}
	
	}
	
	
	
			var Current_Date = new Date();
			var Current_Month = Current_Date.getMonth();
			var Current_Year = Current_Date.getYear();
			var Today = Current_Date.getDate();
			var Month_Label = new Array('January', 'February', 'March', 'April', 'May', 'June', 'July', 'August', 'September', 'October', 'November', 'December');
			var day_calendar = "";
			var day_time = "";

			function docalendar(i){
			day_calendar = i;
			NewWindow('mycalendar.jsp?day='+Today+'&month='+Current_Month+'&year='+Current_Year,'calendar_page','320','210','no');
			
			return false; 
			
			}
			
			function dotime(i){
			day_time = i;
			
			if(i==1){			
			NewWindow("myclock.jsp",'calendar_page','320','135','no');
			}
			else{
			NewWindow("myclock.jsp",'calendar_page','320','135','no');			
			}
			
			return false; 
			
			}
			
			var win = null;
			function NewWindow(mainPage,newPage,w,h,scroll){

			LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
			TopPosition = (screen.height) ? (screen.height-h)/2 : 0;

			settings = 
			'height='+h+',width='+w+',top='+TopPosition+',left='+LeftPosition+',scrollbars='+scroll+',';

			win = window.open(mainPage,newPage,settings);

			if (newPage.opener == null) newPage.opener = self;

			}

			function updateDataCalendar(day,year,month){
			
				if (day < 10)
				document.getElementById("display_"+day_calendar).value = "0" + day + " " + Month_Label[month] + " " + year;
				else
				document.getElementById("display_"+day_calendar).value = day + " " + Month_Label[month] + " " + year;
				
				
				document.getElementById(day_calendar).value = year + "," + month + "," + day;
			

			}
			
			function updateDataTime(hour,minute){			
				
				document.getElementById("display_"+day_time).value = hour + ":" + minute;
				document.getElementById(day_time).value = hour + "," + minute;
			
			}
			
			function validateMyForm(){
			
			
			var msg = "Please Fill in the following fields: \n";
			var flag = 0;
			var i = document.getElementById("classname").value;
			if(i.length < 2){
				msg += "Class Name\n";
				flag = 1;
			}
			
			
				i = document.getElementById("mycron_type").value;
				if(	i == 1){
				
						i = document.getElementById("start_date").value;
						if(	i == "1970,0,1"){
							msg += "Start Date\n";flag = 1;
						}
						
						i = document.getElementById("start_time").value;
						if(	i == "0,0"){
							msg += "Start Time\n";flag = 1;
						}
						
				
				}
				else{
				
				
				
						i = document.getElementById("x_date").value;
						if(	i == "1970,0,1"){
							msg += "Execution Date\n";flag = 1;
						}
						
						i = document.getElementById("x_time").value;
						if(	i == "0,0"){
							msg += "Execution Time\n";flag = 1;
						}
				
				
				
				}
		
			if(flag == 1)
				alert(msg);
			else
				submissionForm.submit();
				
				
			
			
			}
			
		function Check_Nums() {
		
			if ((event.keyCode < 48) || (event.keyCode > 57)) {
				return false;
			}
			var i = document.getElementById("mycron_type").value;
			
			if(i <=0){
				alert("The interval value can not be set to less than 1");
			}
			
		}

	
</script>
<html>
   <head>
<title>TLS Road Opening Restriction</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
<link rel=stylesheet type="text/css" href="../../css/power.css">
<%@ include file="ste_table.jsp" %>
      
      
<psdi:grid id="grid1" left="15" border="true" height="50" colwidths="980" vspacing="20">

   <h3 align="center" >Monthly Faulty Loops</h3>
   
   
   	<table width="100%" border="0" cellspacing="2" cellpadding="2" >
	  <tr>
	    <td valign="middle" valign="top"  width="*" align="center">
	    
	    <div id="tableContainer" class="tableContainer">
	    <table align="center" width="100%" class="scrollTable" class="MFParentTableBgColor" border="0" cellpadding="0" cellspacing="0"         	 >
	    	<tr>
	    		<td width="100%">
				<table width="100%" border="0" cellspacing="1" cellpadding="5">
				<thead class="fixedHeader">
					<tr>
					    <td align="center" width="250" class="MFTableHeader">DATE</td>
					    <td align="center" width="75" class="MFTableHeader">REGION</td>
					    <td align="center" width="150" class="MFTableHeader">INTERSECTION NO</td>
					    <td align="center" width="175" class="MFTableHeader">DETECTOR ALARM</td>
					    <td align="center" width="100" class="MFTableHeader">NEW FAULT</td>
					    <td align="center" width="200" class="MFTableHeader">WOID</td>
					    <td align="center" width="200" class="MFTableHeader">Follow Up<br>Parent WOID</td>
					    <td align="center" width="100" class="MFTableHeader">Status</td>
					    <td align="center" width="150" class="MFTableHeader">Dept/Agency</td>
			 		</tr>
			 	</thead>
			 	
<%
 
     
     
              
         try{
    
  
		    
		    java.sql.Connection  con = null;
		    ResultSet rs;
		    Statement stmt; 
		    
		    
		    con = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
            
		    
		    stmt = con.createStatement();
    

    
    
%>

<%
			int checkInt = 0;
			
			
			rs = stmt.executeQuery(" select DADATE ,DAREGION ,DAINTERSECNO ,DETECTORALARM,NEWFAULT  ,WOID ,FOLLOWUPWOID ,DEPTAGENCY ,DIVISION ,STATUS  from umhinterface.detloopdeptagency where DEPTAGENCY IS NULL order by DAREGION ,DAINTERSECNO ,DETECTORALARM  ");
			 
			
			while (rs.next()) {
			
			
				checkInt++;
			
				if(checkInt%2==1){
				
				
				%>			
		
		
		    		<tr>		    		
					    <td align="center" width="250" class="MFTableContentRowEven"><%=rs.getString("DADATE")%></td>
					    <td align="center" width="75" class="MFTableContentRowEven"><%=rs.getString("DAREGION")%></td>
					    <td align="center" width="150" class="MFTableContentRowEven"><%=rs.getString("DAINTERSECNO")%></td>
					    <td align="center" width="175" class="MFTableContentRowEven"><%=rs.getString("DETECTORALARM")%></td>
					    <td align="center" width="100" class="MFTableContentRowEven"><%=rs.getString("NEWFAULT")%></td>
					    
					    <%
					    if(rs.getString("WOID")==null){
					    %>
					    <td align="center" width="200" class="MFTableContentRowEven">&nbsp;</td>
					    <% }else{ %>
					    <td align="center" width="200" class="MFTableContentRowEven"><%=rs.getString("WOID")%></td>
					    
					    <%}
					    					    
					    if(rs.getString("FOLLOWUPWOID")==null){
					    %>
					    <td align="center" width="200" class="MFTableContentRowEven">&nbsp;</td>
					    <%} else{
					    %>
					    <td align="center" width="200" class="MFTableContentRowEven"><%=rs.getString("FOLLOWUPWOID")%></td>
					    
					    <%}
					    if(rs.getString("STATUS")==null){
					    %>
					    <td align="center" width="100" class="MFTableContentRowEven">&nbsp;</td>
					    <%
					    }
					    else
					    {
					    %>
					    <td align="center" width="100" class="MFTableContentRowEven"><%=rs.getString("STATUS")%></td>
					    
					    <%}
					    if(rs.getString("DEPTAGENCY")==null){
					    %>
					    <td align="center" width="150" class="MFTableContentRowEven">&nbsp;</td>
					    <%
					    }
					    else
					    {
					    %>
					    <td align="center" width="150" class="MFTableContentRowEven"><%=rs.getString("DEPTAGENCY")%></td>
					    
					    <%
					    }
					    %>
					    
					    
		     		</tr>
		
					
<%
						}
						else{
						%>			
		
		
		     		<tr>
					    <td align="center"  class="MFTableContentRowOdd"><%=rs.getString("DADATE")%></td>
					    <td align="center" width="75" class="MFTableContentRowOdd"><%=rs.getString("DAREGION")%></td>
					    <td align="center" width="150" class="MFTableContentRowOdd"><%=rs.getString("DAINTERSECNO")%></td>
					    <td align="center" width="175" class="MFTableContentRowOdd"><%=rs.getString("DETECTORALARM")%></td>
					    <td align="center" width="100" class="MFTableContentRowOdd"><%=rs.getString("NEWFAULT")%></td>
					    
					    <%
					    if(rs.getString("WOID")==null){
					    %>
					    <td align="center" width="200" class="MFTableContentRowOdd">&nbsp;</td>
					    <% }else{ %>
					    <td align="center" width="200" class="MFTableContentRowOdd"><%=rs.getString("WOID")%></td>
					    
					    <%}
					    					    
					    if(rs.getString("FOLLOWUPWOID")==null){
					    %>
					    <td align="center" width="200" class="MFTableContentRowOdd">&nbsp;</td>
					    <%} else{
					    %>
					    <td align="center" width="200" class="MFTableContentRowOdd"><%=rs.getString("FOLLOWUPWOID")%></td>
					    
					    <%}
					    if(rs.getString("STATUS")==null){
					    %>
					    <td align="center" width="100" class="MFTableContentRowOdd">&nbsp;</td>
					    <%
					    }
					    else
					    {
					    %>
					    <td align="center" width="100" class="MFTableContentRowOdd"><%=rs.getString("STATUS")%></td>
					    
					    <%}
					    if(rs.getString("DEPTAGENCY")==null){
					    %>
					    <td align="center" width="150" class="MFTableContentRowOdd">&nbsp;</td>
					    <%
					    }
					    else
					    {
					    %>
					    <td align="center" width="150" class="MFTableContentRowOdd"><%=rs.getString("DEPTAGENCY")%></td>
					    
					    <%
					    }
					    %>
					    
		     		</tr>
		
					
<%
						}
					
					}
						
					rs.close();
					rs = null;
					
%>

<%
			
			
			
			rs = stmt.executeQuery(" select DADATE ,DAREGION ,DAINTERSECNO ,DETECTORALARM,NEWFAULT  ,WOID ,FOLLOWUPWOID ,DEPTAGENCY ,DIVISION ,STATUS  from umhinterface.detloopdeptagency where DEPTAGENCY IS NOT NULL order by DAREGION ,DAINTERSECNO ,DETECTORALARM  ");
			 
			
			while (rs.next()) {
			
			
				checkInt++;
			
				if(checkInt%2==1){
				
				
				%>			
		
		
		    		
		
		    		<tr>		    		
					    <td align="center" width="250" class="MFTableContentRowEven"><%=rs.getString("DADATE")%></td>
					    <td align="center" width="75" class="MFTableContentRowEven"><%=rs.getString("DAREGION")%></td>
					    <td align="center" width="150" class="MFTableContentRowEven"><%=rs.getString("DAINTERSECNO")%></td>
					    <td align="center" width="175" class="MFTableContentRowEven"><%=rs.getString("DETECTORALARM")%></td>
					    <td align="center" width="100" class="MFTableContentRowEven"><%=rs.getString("NEWFAULT")%></td>
					    
					    <%
					    if(rs.getString("WOID")==null){
					    %>
					    <td align="center" width="200" class="MFTableContentRowEven">&nbsp;</td>
					    <% }else{ %>
					    <td align="center" width="200" class="MFTableContentRowEven"><%=rs.getString("WOID")%></td>
					    
					    <%}
					    					    
					    if(rs.getString("FOLLOWUPWOID")==null){
					    %>
					    <td align="center" width="200" class="MFTableContentRowEven">&nbsp;</td>
					    <%} else{
					    %>
					    <td align="center" width="200" class="MFTableContentRowEven"><%=rs.getString("FOLLOWUPWOID")%></td>
					    
					    <%}
					    if(rs.getString("STATUS")==null){
					    %>
					    <td align="center" width="100" class="MFTableContentRowEven">&nbsp;</td>
					    <%
					    }
					    else
					    {
					    %>
					    <td align="center" width="100" class="MFTableContentRowEven"><%=rs.getString("STATUS")%></td>
					    
					    <%}
					    if(rs.getString("DEPTAGENCY")==null){
					    %>
					    <td align="center" width="150" class="MFTableContentRowEven">&nbsp;</td>
					    <%
					    }
					    else
					    {
					    %>
					    <td align="center" width="150" class="MFTableContentRowEven"><%=rs.getString("DEPTAGENCY")%></td>
					    
					    <%
					    }
					    %>
					    
					    
		     		</tr>
		
					
<%
						}
						else{
						%>			
		
		
		     		<tr>
					    <td align="center"  class="MFTableContentRowOdd"><%=rs.getString("DADATE")%></td>
					    <td align="center" width="75" class="MFTableContentRowOdd"><%=rs.getString("DAREGION")%></td>
					    <td align="center" width="150" class="MFTableContentRowOdd"><%=rs.getString("DAINTERSECNO")%></td>
					    <td align="center" width="175" class="MFTableContentRowOdd"><%=rs.getString("DETECTORALARM")%></td>
					    <td align="center" width="100" class="MFTableContentRowOdd"><%=rs.getString("NEWFAULT")%></td>
					    
					    <%
					    if(rs.getString("WOID")==null){
					    %>
					    <td align="center" width="200" class="MFTableContentRowOdd">&nbsp;</td>
					    <% }else{ %>
					    <td align="center" width="200" class="MFTableContentRowOdd"><%=rs.getString("WOID")%></td>
					    
					    <%}
					    					    
					    if(rs.getString("FOLLOWUPWOID")==null){
					    %>
					    <td align="center" width="200" class="MFTableContentRowOdd">&nbsp;</td>
					    <%} else{
					    %>
					    <td align="center" width="200" class="MFTableContentRowOdd"><%=rs.getString("FOLLOWUPWOID")%></td>
					    
					    <%}
					    if(rs.getString("STATUS")==null){
					    %>
					    <td align="center" width="100" class="MFTableContentRowOdd">&nbsp;</td>
					    <%
					    }
					    else
					    {
					    %>
					    <td align="center" width="100" class="MFTableContentRowOdd"><%=rs.getString("STATUS")%></td>
					    
					    <%}
					    if(rs.getString("DEPTAGENCY")==null){
					    %>
					    <td align="center" width="150" class="MFTableContentRowOdd">&nbsp;</td>
					    <%
					    }
					    else
					    {
					    %>
					    <td align="center" width="150" class="MFTableContentRowOdd"><%=rs.getString("DEPTAGENCY")%></td>
					    
					    <%
					    }
					    %>
					    
		     		</tr>
		
					
<%
						}
					
					}
						
					rs.close();
					rs = null;
					
%>


<%

	    if(con!=null)con.close();
	    con=null;
	   }    
	   catch(Exception e){
	    System.out.println(e.toString());
	   }
	        
        
  
%>
		    	</table>
		    	</td>
		    </tr>
		</table>
	    </div>
			
		</td>	
	  </tr>
	</table>
    
    
    <br>
    
    
    
	<table width="100%" border="0" cellspacing="2" cellpadding="2" >
	
	
		
		<tr >
			<td width="200" align="right" >Last Day of the Month: </td>
			<td width="150" colspan="4">
			<form action="umhinterface_listing_main_save_file.jsp" method="post" name="addFileForm" target="_blank">  
			
				<input type="text" id="display_x_date" name="display_x_date" value="" readonly size="20">
				<input type="hidden" id="x_date" name="x_date" value="" >
				<img style="cursor:hand;" onclick="docalendar('x_date');" src="../../images/img_calendar.gif" border="0" alt="calendar"  align="bottom">
			
						
			</td>
		</tr>
				
		<tr >
			<td width="200" align="right" >&nbsp;</td>
			<td width="150" >&nbsp;</td>
			<td  align="left"  valign="middle" width="100">
			<input type="submit" value="Generate Working File" onClick="window.location.reload();">
			<input type="hidden" name="maximoDirectory" value="<%=maximoDirectory%>">
			<input type="hidden" name="file_type" value="1"></form> </td>
			
			<td  align="left"  valign="middle" width="100" >
			<form action="umhinterface_listing_main_save_file1.jsp" method="post" name="addFileForm1" target="_blank">  
			<input type="submit" value="Save to Excel" onClick="window.location.reload();">
			<input type="hidden" name="maximoDirectory" value="<%=maximoDirectory%>">
			<input type="hidden" name="file_type" value="1"></form> </td>
			
			<td  align="left"  valign="middle" width="100">
			<form action="umhinterface_listing_main_save_file2.jsp" method="post" name="addFileForm2" target="_blank">  
			<input type="submit" value="Count" onClick="window.location.reload();">
			<input type="hidden" name="maximoDirectory" value="<%=maximoDirectory%>">
			<input type="hidden" name="file_type" value="1"></form> </td>
			
		</tr>
		
		
	</table>

	
</psdi:grid>
      
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>