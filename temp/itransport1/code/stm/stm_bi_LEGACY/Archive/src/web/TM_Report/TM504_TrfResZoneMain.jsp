
<%@ include file="websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-001", rptType, true))
      return;
%>
<%
	String src=request.getParameter("src");
	String mpsh=request.getParameter("mpsh");
	String mpsm=request.getParameter("mpsm");
	String mpeh=request.getParameter("mpeh");
	String mpem=request.getParameter("mpem");
	String opsh=request.getParameter("opsh");
	String opsm=request.getParameter("opsm");
	String opeh=request.getParameter("opeh");
	String opem=request.getParameter("opem");
	String epsh=request.getParameter("epsh");
	String epsm=request.getParameter("epsm");
	String epeh=request.getParameter("epeh");
	String epem=request.getParameter("epem");
	String name1=request.getParameter("name1");
	String name2=request.getParameter("name2");
	String name3=request.getParameter("name3");
	String name4=request.getParameter("name4");
	String name5=request.getParameter("name5");
	if (name1==null)	name1="";
	if (name2==null)	name2="";	
	if (name3==null)	name3="";
	if (name4==null)	name4="";
	if (name5==null)	name5="";
	if (mpsh==null)		mpsh="00";
	if (mpsm==null)		mpsm="00";
	if (mpeh==null)		mpeh="00";
	if (mpem==null)		mpem="00";
	if (opsh==null)		opsh="00";
	if (opsm==null)		opsm="00";
	if (opeh==null)		opeh="00";
	if (opem==null)		opem="00";
	if (epsh==null)		epsh="00";
	if (epsm==null)		epsm="00";
	if (epeh==null)		epeh="00";
	if (epem==null)		epem="00";	
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - Traffic Restricted Zone Report </title>
<link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
<%@ include file = "webaddress.jsp"%>

<script language="javascript"> 
    function popDisable(){
            alert('Please use the date icon to select a date');
    }

    function ConfigureZone(p_zone,txtzone1,txtzone2,txtzone3,txtzone4,txtzone5,MPStartHr,MPStartMi,MPEndHr,MPEndMi,OPStartHr,OPStartMi,OPEndHr,OPEndMi,EPStartHr,EPStartMi,EPEndHr,EPEndMi){
            var lnkstr='';
            lnkstr=lnkstr+'&txtzone1='+txtzone1+'&txtzone2='+txtzone2+'&txtzone3='+txtzone3+'&txtzone4='+txtzone4+'&txtzone5='+txtzone5;
            lnkstr=lnkstr+'&MPStartHr='+MPStartHr+'&MPStartMi='+MPStartMi+'&MPEndHr='+MPEndHr+'&MPEndMi='+MPEndMi;
            lnkstr=lnkstr+'&OPStartHr='+OPStartHr+'&OPStartMi='+OPStartMi+'&OPEndHr='+OPEndHr+'&OPEndMi='+OPEndMi;
            lnkstr=lnkstr+'&EPStartHr='+EPStartHr+'&EPStartMi='+EPStartMi+'&EPEndHr='+EPEndHr+'&EPEndMi='+EPEndMi;
            document.location = "<%=STATweb%>TM504_TrfResZoneOSID.jsp<%= paramStr %>&SelZone="+p_zone+lnkstr;
    }

    function validateForm(form){
            var result = true;
            var msg ='';
            var chkmpsh = ((parseInt(form.MPStartHr.value,10))*60)+(parseInt(form.MPStartMi.value,10));
            var chkmpeh = ((parseInt(form.MPEndHr.value,10))*60)+(parseInt(form.MPEndMi.value,10));	
            var chkopsh = ((parseInt(form.OPStartHr.value,10))*60)+(parseInt(form.OPStartMi.value,10));
            var chkopeh = ((parseInt(form.OPEndHr.value,10))*60)+(parseInt(form.OPEndMi.value,10));
            var chkepsh = ((parseInt(form.EPStartHr.value,10))*60)+(parseInt(form.EPStartMi.value,10));
            var chkepeh = ((parseInt(form.EPEndHr.value,10))*60)+(parseInt(form.EPEndMi.value,10));

            var id1len = form.osidlst1.length;
            var id2len = form.osidlst2.length;
            var id3len = form.osidlst3.length;
            var id4len = form.osidlst4.length;
            var id5len = form.osidlst5.length;
            var zone1name = form.txtzone1.value;
            var zone2name = form.txtzone2.value;
            var zone3name = form.txtzone3.value;
            var zone4name = form.txtzone4.value;
            var zone5name = form.txtzone5.value;

            if(zone1name == null){zone1name = '';}
            if(zone2name == null){zone2name = '';}
            if(zone3name == null){zone3name = '';}
            if(zone4name == null){zone4name = '';}
            if(zone5name == null){zone5name = '';}

            if (id1len <= 0 && id2len <= 0 && id3len <= 0 && id4len <= 0 && id5len <=0) 
            {
                    msg = 'Please select OSIDs for required zone.\n';
                    result=false;
            }
            if (id1len > 0 && zone1name =='')
            {
                    msg = msg + 'Zone 1: Please enter name.\n';
                    result=false;
            }
            if (id2len > 0 && zone2name =='')
            {
                    msg = msg + 'Please enter name for Zone 2.\n';
                    result=false;
            }
            if (id3len > 0 && zone3name =='')
            {
                    msg = msg + 'Please enter name for Zone 3.\n';
                    result=false;
            }
            if (id4len > 0 && zone4name =='')
            {
                    msg = msg + 'Please enter name for Zone 4.\n';
                    result=false;
            }
            if (id5len > 0 && zone5name =='')
            {
                    msg = msg + 'Please enter name for Zone 5.\n';
                    result=false;
            }
            if ((zone1name == zone2name && zone1name != '' && zone2name != '') || (zone1name == zone3name && zone1name != '' && zone3name != '') 
            || (zone1name == zone4name && zone1name != '' && zone4name != '') || (zone1name == zone5name && zone1name != '' && zone5name != '')  
            || (zone2name == zone3name && zone2name != '' && zone3name != '') || (zone2name == zone4name && zone2name != '' && zone4name != '') 
            || (zone2name == zone5name && zone2name != '' && zone5name != '') || (zone3name == zone4name && zone3name != '' && zone4name != '') 
            || (zone3name == zone5name && zone3name != '' && zone5name != '')  || (zone4name == zone5name && zone4name != '' && zone5name != ''))
            {
                    msg = msg + 'Zone names must be unique.\n';
                    result=false;
            }

            if((chkmpsh == 0 && chkmpeh == 0) || (chkopsh == 0 && chkopeh == 0) || (chkepsh == 0 && chkepeh == 0))
            {
                    msg=msg+'Please select valid time range for morning peak, off peak and evening peak.\n';
                    result=false;		
            }

            if(chkmpsh > chkmpeh)  
            {
                    msg=msg+'Morning Peak: start time is greater than end time.\n';
                    result=false;
            }
            if(chkopsh > chkopeh) 
            {
                    msg=msg+'Off Peak: start time is greater than end time.\n';
                    result=false;
            }
            if(chkepsh > chkepeh)
            {
                    msg=msg+'Evening Peak: start time is greater than end time.\n';
                    result=false;
            }
            if(chkmpeh > chkopsh)  
            {
                    msg=msg+'Peak range error: Morning Peak and Off Peak cannot be overlapped.\n';
                    result=false;
            }
            if(chkopeh > chkepsh)  
            {
                    msg=msg+'Peak range error: Off Peak and Evening Peak cannot be overlapped.\n';
                    result=false;
            }
            if(chkmpeh > chkepsh)  
            {
                    msg=msg+'Peak range error: Morning Peak and Evening Peak cannot be overlapped.\n';
                    result=false;
            }
            if (result)
            {
                    form.submit();
            }
            else
            {
                    alert(msg);
            }
            return result;
    }

    function assignValue(form){
            form.MPStartHr.value="<%=mpsh%>";
            form.MPStartMi.value="<%=mpsm%>";
            form.MPEndHr.value="<%=mpeh%>";
            form.MPEndMi.value="<%=mpem%>";
            form.OPStartHr.value="<%=opsh%>";
            form.OPStartMi.value="<%=opsm%>";
            form.OPEndHr.value="<%=opeh%>";
            form.OPEndMi.value="<%=opem%>";
            form.EPStartHr.value="<%=epsh%>";
            form.EPStartMi.value="<%=epsm%>";
            form.EPEndHr.value="<%=epeh%>";
            form.EPEndMi.value="<%=epem%>";
            form.txtzone1.value="<%=name1%>";
            form.txtzone2.value="<%=name2%>";
            form.txtzone3.value="<%=name3%>";
            form.txtzone4.value="<%=name4%>";
            form.txtzone5.value="<%=name5%>";
    }
</script>

</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body>
<%	
/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TM")||deptId.equals("STAT")){*/
		String sql="";
		//String userName = (String) session.getAttribute("userId");
		String userName = (sessionUtil.getUser() != null) ? sessionUtil.getUser().getUsername() : "";
		if (src.equals("init"))
		{
            sql = "DELETE FROM TMZONE_LIST WHERE USER_NAME='"+userName+"'";

			MYdboBean.setSQLQuery(sql);
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunUpdate()){											
						src="";
					}	
				}
			}
			catch(Exception e){
				MYdboBean.takeDown();
				%>
				<script>popMsg("error in delete process")</script>
				<%
			}
			MYdboBean.takeDown();	
		}
%>

    <div align="center">
        <br>
        <p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Traffic Conditions in the Restricted Zone Report</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click configure button to generate OSID list for the selected zone.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select start time and end time for each peak.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>

<%
		  	String  osid="",loc="";
%>

<div align="center">

   <form name="TrfCondMainFrm" method="POST" action="<%=STATweb%>TM504_TrfResZoneCfg.jsp<%= paramStr %>">
   <table border="1" width="95%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" height="30"  bgcolor="#F2F2F2">
    <tr>
	  <td width="100%"  align="center" height="20">
	  <font size="2" face="Bookman Old Style" color="#2e4057"><b>Zones Configuration</b></font>
	  </td>
	</tr>
	<tr>
	  <td width="100%"  align="center" height="30">
		<table width="100%" ><tr><td width="10%" height="30">
		<font size="2" face="Bookman Old Style" color="#2e4057"><b>&nbsp;&nbsp;Zone 1:</b></font></td>
		<td width="35%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>Name</b></font>
		&nbsp;<input type="text" name="txtzone1" size="60" maxlength="30" value=""></td>
		<td width="45%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>OSID list</b></font>
		&nbsp;<select size="1" name="osidlst1" style="width:325px;">
	  <%	
            sql = "SELECT OSTN_ID, OSTN_LOC from TMZONE_LIST WHERE SEGMENT=1 ORDER BY OSTN_ID";

			MYdboBean.setSQLQuery(sql);
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){	
							osid = MYdboBean.getStrColumn("OSTN_ID");
							loc = MYdboBean.getStrColumn("OSTN_LOC");
						%>									
							<option value="<%=osid%>"><%=osid%> - <%=loc%></option>
						<%
						}
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
				<script>popMsg("error in access database 1")</script>
				<%
			}
			MYdboBean.takeDown();		
		%>  
		</select>
		</td>
		<td width="10%" align="center" height="30"><input type="button" value="Configure" name="confB1" id="jButton" style="font-size: 8pt;"
		onClick="javascript:return ConfigureZone(1,txtzone1.value,txtzone2.value,txtzone3.value,txtzone4.value,txtzone5.value,MPStartHr.value,MPStartMi.value,MPEndHr.value,MPEndMi.value,OPStartHr.value,OPStartMi.value,OPEndHr.value,OPEndMi.value,EPStartHr.value,EPStartMi.value,EPEndHr.value,EPEndMi.value);"> </td>
		</tr>
		
		<tr>
		<td width="10%" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>&nbsp;&nbsp;Zone 2:</b></font></td>
		<td width="35%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>Name</b></font>
		&nbsp;<input type="text" name="txtzone2" size="60" maxlength="30" value=""></td>
		<td width="45%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>OSID list</b></font>
		&nbsp;<select size="1" name="osidlst2" style="width:325px;">
	  <%	
            sql = "SELECT OSTN_ID, OSTN_LOC from TMZONE_LIST WHERE SEGMENT=2 ORDER BY OSTN_ID";

			MYdboBean.setSQLQuery(sql);
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){	
							osid = MYdboBean.getStrColumn("OSTN_ID");
							loc = MYdboBean.getStrColumn("OSTN_LOC");
						%>									
							<option value="<%=osid%>"><%=osid%> - <%=loc%></option>
						<%
						}
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
				<script>popMsg("error in access database 2")</script>
				<%
			}
			MYdboBean.takeDown();		
		%>  
		</select>
		</td>
		<td width="10%" align="center" height="30"><input type="button" id="jButton2" value="Configure" name="confB2" style="font-size: 8pt;" 
                    onClick="javascript:return ConfigureZone(2,txtzone1.value,txtzone2.value,txtzone3.value,txtzone4.value,txtzone5.value,MPStartHr.value,MPStartMi.value,MPEndHr.value,MPEndMi.value,OPStartHr.value,OPStartMi.value,OPEndHr.value,OPEndMi.value,EPStartHr.value,EPStartMi.value,EPEndHr.value,EPEndMi.value);"> </td>
		</tr>
		
		<tr>
		<td width="10%" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>&nbsp;&nbsp;Zone 3:</b></font></td>
		<td width="35%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>Name</b></font>
		&nbsp;<input type="text" name="txtzone3" size="60" maxlength="30" value=""></td>
		<td width="45%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>OSID list</b></font>
		&nbsp;<select size="1" name="osidlst3" style="width:325px;">
	  <%	
            sql = "SELECT OSTN_ID, OSTN_LOC from TMZONE_LIST WHERE SEGMENT=3 ORDER BY OSTN_ID";

			MYdboBean.setSQLQuery(sql);
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){	
							osid = MYdboBean.getStrColumn("OSTN_ID");
							loc = MYdboBean.getStrColumn("OSTN_LOC");
						%>									
							<option value="<%=osid%>"><%=osid%> - <%=loc%></option>
						<%
						}
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
				<script>popMsg("error in access database 3")</script>
				<%
			}
			MYdboBean.takeDown();		
		%>  
		</select>
		</td>
		<td width="10%" align="center" height="30"><input type="button" value="Configure" name="confB3" id="jButton3" style="font-size: 8pt;"
                        onClick="javascript:return ConfigureZone(3,txtzone1.value,txtzone2.value,txtzone3.value,txtzone4.value,txtzone5.value,MPStartHr.value,MPStartMi.value,MPEndHr.value,MPEndMi.value,OPStartHr.value,OPStartMi.value,OPEndHr.value,OPEndMi.value,EPStartHr.value,EPStartMi.value,EPEndHr.value,EPEndMi.value);"></td>
		</tr>
		
		<tr>
		<td width="10%" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>&nbsp;&nbsp;Zone 4:</b></font></td>
		<td width="35%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>Name</b></font>
		&nbsp;<input type="text" name="txtzone4" size="60" maxlength="30" value=""></td>
		<td width="45%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>OSID list</b></font>
		&nbsp;<select size="1" name="osidlst4" style="width:325px;">
	  <%	
            sql = "SELECT OSTN_ID, OSTN_LOC from TMZONE_LIST WHERE SEGMENT=4 ORDER BY OSTN_ID";

			MYdboBean.setSQLQuery(sql);
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){	
							osid = MYdboBean.getStrColumn("OSTN_ID");
							loc = MYdboBean.getStrColumn("OSTN_LOC");
						%>									
							<option value="<%=osid%>"><%=osid%> - <%=loc%></option>
						<%
						}
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
				<script>popMsg("error in access database 4")</script>
				<%
			}
			MYdboBean.takeDown();		
		%>  
		</select>
		</td>
		<td width="10%" align="center" height="30"><input type="button" value="Configure" name="confB4" id="jButton4" style="font-size: 8pt;"
                    onClick="javascript:return ConfigureZone(4,txtzone1.value,txtzone2.value,txtzone3.value,txtzone4.value,txtzone5.value,MPStartHr.value,MPStartMi.value,MPEndHr.value,MPEndMi.value,OPStartHr.value,OPStartMi.value,OPEndHr.value,OPEndMi.value,EPStartHr.value,EPStartMi.value,EPEndHr.value,EPEndMi.value);"></td>
		</tr>
		
		<td width="10%" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>&nbsp;&nbsp;Zone 5:</b></font></td>
		<td width="35%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>Name</b></font>
		&nbsp;<input type="text" name="txtzone5" size="60" maxlength="30" value=""></td>
		<td width="45%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>OSID list</b></font>
		&nbsp;<select size="1" name="osidlst5" style="width:325px;">
	  <%	
            sql = "SELECT OSTN_ID, OSTN_LOC from TMZONE_LIST WHERE SEGMENT=5 ORDER BY OSTN_ID";

			MYdboBean.setSQLQuery(sql);
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){	
							osid = MYdboBean.getStrColumn("OSTN_ID");
							loc = MYdboBean.getStrColumn("OSTN_LOC");
						%>									
							<option value="<%=osid%>"><%=osid%> - <%=loc%></option>
						<%
						}
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
				<script>popMsg("error in access database 5")</script>
				<%
			}
			MYdboBean.takeDown();		
		%>  
		</select>
		</td>
		<td width="10%" align="center" height="30"><input type="button" value="Configure" name="confB5" id="jButton5" style="font-size: 8pt;" 
                    onClick="javascript:return ConfigureZone(5,txtzone1.value,txtzone2.value,txtzone3.value,txtzone4.value,txtzone5.value,MPStartHr.value,MPStartMi.value,MPEndHr.value,MPEndMi.value,OPStartHr.value,OPStartMi.value,OPEndHr.value,OPEndMi.value,EPStartHr.value,EPStartMi.value,EPEndHr.value,EPEndMi.value);"></td>
		</tr></table>
	  </td>
    </tr>
	<tr><td width="100%" bgcolor="#F2F2F2" height="30"><table width="100%">
    <tr>
	  <td width="13%" height="30">
		<font size="2" face="Bookman Old Style" color="#2e4057">&nbsp;<b>Morning Peak:</b></font>
	  </td>
      <td width="87%" height="30">
        <p align="center"><b><font color="#2e4057" face="Bookman Old Style" size="2">
        Start&nbsp;<select size="1" name="MPStartHr">
            <% 
                for(int i = 0; i<24; i++){
                    if((i == 0) || (i <= 9)){

                        if(i == 8){
            %>
                            <option selected="selected" value="0<%=i%>" >0<%=i%></option>
            <%
                        }else{
            %>
                           <option value="0<%=i%>">0<%=i%></option>
            <%       
                        }
                    }else if(i > 9){
            %>
                        <option value="<%=i%>"><%=i%></option>
            <%   
                    }
                }
            %>
      </select>&nbsp;Hour&nbsp;<select size="1" name="MPStartMi">
                <% 
                    for(int i = 0; i<60; i=i+5){
                        if((i == 0) || (i <= 9)){
                %>
                            <option value="0<%=i%>">0<%=i%></option>
                <%       
                        }else if(i > 9){
                %>
                            <option value="<%=i%>"><%=i%></option>
                <%   
                        }
                    }
                %>
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        End&nbsp;<select size="1" name="MPEndHr">
                <% 
                    for(int i = 0; i<25; i++){
                        if((i == 0) || (i <= 9)){
                %>
                            <option value="0<%=i%>">0<%=i%></option>
                <%       
                        }else if(i > 9){
 
                            if(i == 10){
                %>
                            <option value="<%=i%>" selected><%=i%></option>
                <%
                            }else{
                %>
                            <option value="<%=i%>"><%=i%></option>
                <%  
                            }
                        }
                    }
                %>        
        </select>&nbsp;Hour&nbsp;<select size="1" name="MPEndMi">
             <% 
                for(int x = 0; x<60; x=x+5){
                    if((x == 0) || (x <= 9)){
            %>
                        <option value="0<%=x%>">0<%=x%></option>
            <%       
                    }else if(x > 9){
            %>
                        <option value="<%=x%>"><%=x%></option>
            <%   
                    }
                }
            %>
      </select>&nbsp;Minute</font></b>

      </td>
    </tr>
    <tr>
	  <td width="13%" height="30">
		<font size="2" face="Bookman Old Style" color="#2e4057">&nbsp;<b>Off Peak:</b></font>
	  </td>
      <td width="87%" height="30">
        <p align="center"><b><font color="#2e4057" face="Bookman Old Style" size="2">
        Start&nbsp;<select size="1" name="OPStartHr">
               <% 
                    for(int i = 0; i<24; i++){
                        if((i == 0) || (i <= 9)){
                %>
                            <option value="0<%=i%>">0<%=i%></option>
                <%       
                        }else if(i > 9){

                            if(i == 10){
                %>
                            <option value="<%=i%>" selected><%=i%></option>
                <%
                            }else{
                %>
                            <option value="<%=i%>"><%=i%></option>
                <%   
                            }
                        }
                    }
                %>
      </select>&nbsp;Hour&nbsp;<select size="1" name="OPStartMi">
                <% 
                    for(int i = 0; i<60; i=i+5){
                        if((i == 0) || (i <= 9)){
                %>
                            <option value="0<%=i%>">0<%=i%></option>
                <%       
                        }else if(i > 9){
                %>
                            <option value="<%=i%>"><%=i%></option>
                <%   
                        }
                    }
                %>
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        End&nbsp;<select size="1" name="OPEndHr">
                <% 
                    for(int i = 0; i<25; i++){
                        if((i == 0) || (i <= 9)){
                %>
                            <option value="0<%=i%>">0<%=i%></option>
                <%       
                        }else if(i > 9){

                            if(i == 17){
                %>
                            <option value="<%=i%>" selected><%=i%></option>
                <%
                            }else{
                %>
                            <option value="<%=i%>"><%=i%></option>
                <%   
                            }
                        }
                    }
                %>        
        </select>&nbsp;Hour&nbsp;<select size="1" name="OPEndMi">
             <% 
                for(int x = 0; x<60; x=x+5){
                    if((x == 0) || (x <= 9)){
            %>
                        <option value="0<%=x%>">0<%=x%></option>
            <%       
                    }else if(x > 9){
            %>
                        <option value="<%=x%>"><%=x%></option>
            <%   
                    }
                }
            %>
      </select>&nbsp;Minute</font></b>

      </td>
    </tr>
    <tr>
	  <td width="13%" height="30">
		<font size="2" face="Bookman Old Style" color="#2e4057">&nbsp;<b>Evening Peak:</b></font>
	  </td>
      <td width="87%" height="30">
        <p align="center"><b><font color="#2e4057" size="2" face="Bookman Old Style">
        Start&nbsp;<select size="1" name="EPStartHr">
            <% 
                for(int i = 0; i<24; i++){
                    if((i == 0) || (i <= 9)){
            %>
                        <option value="0<%=i%>">0<%=i%></option>
            <%       
                    }else if(i > 9){

                        if(i == 17){
            %>
                        <option value="<%=i%>" selected><%=i%></option>
            <%
                        }else{
            %>
                        <option value="<%=i%>"><%=i%></option>
            <%   
                        }
                    }
                }
            %>
      </select>&nbsp;Hour&nbsp;<select size="1" name="EPStartMi">
                <% 
                    for(int i = 0; i<60; i=i+5){
                        if((i == 0) || (i <= 9)){
                %>
                            <option value="0<%=i%>">0<%=i%></option>
                <%       
                        }else if(i > 9){
                %>
                            <option value="<%=i%>"><%=i%></option>
                <%   
                        }
                    }
                %>
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        End&nbsp;<select size="1" name="EPEndHr" >
                <% 
                    for(int i = 0; i<25; i++){
                        if((i == 0) || (i <= 9)){
                %>
                            <option value="0<%=i%>">0<%=i%></option>
                <%       
                        }else if(i > 9){

                            if(i == 20){
                %>
                            <option value="<%=i%>" selected><%=i%></option>
                <%
                            }else{
                %>
                            <option value="<%=i%>"><%=i%></option>
                <%   
                            }
                        }
                    }
                %>      
        </select>&nbsp;Hour&nbsp;<select size="1" name="EPEndMi">
             <% 
                for(int x = 0; x<60; x=x+5){
                    if((x == 0) || (x <= 9)){
            %>
                        <option value="0<%=x%>">0<%=x%></option>
            <%       
                    }else if(x > 9){
            %>
                        <option value="<%=x%>"><%=x%></option>
            <%   
                    }
                }
            %>
      </select>&nbsp;Minute</font></b>

      </td></tr></table></td>
    </tr>
  </table>
      
    <p align="center">
        <input type="button" value="Submit" id="jButton6" tabindex="3" name="B1" onClick="javascript: return validateForm(document.TrfCondMainFrm);">
    </p>
    
  </form>

</div>

<script>assignValue(document.TrfCondMainFrm)</script>

</body>

</html>

