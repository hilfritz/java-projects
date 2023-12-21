<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety Eng - Expressway Configuration</title>

<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>
</head>

<%	
	String p_selroad="";
	String p_datebox1="";
	String p_datebox2="";
			
	p_selroad=request.getParameter("SelRoad");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	
	if (p_selroad==null)
		p_selroad="dd/mm/yyyy";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";
	
	if (p_datebox2==null)
		p_datebox2="dd/mm/yyyy";
			
%>	

<%@ include file="../webaddress.jsp"%> <%@ page language="java" import="java.sql.*,itransport.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>
<script language="javascript">

function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}

function popDisable(){
	//alert('Please use the date icon to select a date');
	//document.location = "<%=D00003rs%>RDSEU701_ExWayCfg.jsp";
}

function reloadForm(SelRoad,datebox1,datebox2){
         //self.reload();
         //alert(SelRoad);
         document.location = "<%=D00003rs%>RDSEU701_ExWayCfg.jsp?SelRoad="+SelRoad+"&datebox1="+datebox1+"&datebox2="+datebox2;
}        

function assignValue(){

         document.CtStnCfgFrm.SelRoad.value="<%=p_selroad%>";

         document.CtStnCfgFrm.datebox1.value="<%=p_datebox1%>";

         document.CtStnCfgFrm.datebox2.value="<%=p_datebox2%>";
   
         //self.reload();
         //alert(SelRoad);
         //document.location = "<%=D00003rs%>RDSEU701_ExWayCfg.jsp?SelRoad="+SelRoad+"&datebox1="+datebox1+"&datebox2="+datebox2;
}

</script>


<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">

<%
       
	
	String deptId = (String) session.getAttribute("deptId"); 
	String hr="", mi="", temp="";
	int	i=0;
	
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("RDSEU")||deptId.equals("STAT")){
%>

<p><b><font color="#6600CC" size="3" face="Arial">ROAD SAFETY ENG - Expressway Counting Station 
Report</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select a Road.
  </font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Date.
  <!--, and
    time for the starting and ending period.--></font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button 
  to confirm.</font> </li>
</ul>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"></font>&nbsp;
<font face="Bookman Old Style" size="2" color="#000000"></font></p>
<div align="center">
  <center>
  <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU2.jsp?Sel=1" target="_blank">
    <table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#800000">
      
      <tr>
      
        <td width="100%" height="30" valign="middle" bgcolor="#FFFFCC" align="center" colspan=6> <b>
        <font face="Bookman Old Style" size="2" color="#6600CC">Select Road and Direction &nbsp; </font></b>
        
        <select size="1" width="40%" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value);">
        
         <%	
			String vcode="";
			String vname="";
			MYdboBean.setSQLQuery("SELECT * FROM IR_DIR order by EWAY_NAME");	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							vcode = MYdboBean.getStrColumn("EWAY_CODE");
							vcode = vcode.concat(MYdboBean.getStrColumn("DIR_ID"));
							
							vname = MYdboBean.getStrColumn("EWAY_NAME");
							vname = vcode.concat(MYdboBean.getStrColumn("DIR_DESC"));
														
							%>
							 <option value="<%=vcode%>"><%=vcode%> &nbsp <%=MYdboBean.getStrColumn("EWAY_NAME")%> - <%=MYdboBean.getStrColumn("DIR_DESC")%></option>
							<%
						
						
						}
					
					}
				}
				
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popMsg('Access database error!!')</script>
				<%
			}
			MYdboBean.takeDown();		
			
		%>       
      
      </select> </td>
      </tr>
      
      <tr>
        <td width="30%" height="25" align="center" bgcolor="#FFFFCC" colspan=2>
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">Camera Id </font> &nbsp;</b>
        <select size="1" width="15%" name="SelDetId" >
        
        <%	
			String eqtId="";
			String str="";
			String ewayDir="";
		        String locDesc="";	
			ewayDir=request.getParameter("SelRoad");
			
			str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAPPING A, GIS_FELS_TRAFFIC_ATTR B, IR_DIR D ";
			str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE || D.DIR_ID = "+ewayDir;
			str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE AND B.EQT_TYPE = 'wcs' order by A.EQUIP_ID ";
					
						
			MYdboBean.setSQLQuery(str);

			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							eqtId = MYdboBean.getStrColumn("EQUIP_ID");
                                                        locDesc=MYdboBean.getStrColumn("LOC_DESC");
							%>
							 <option value="<%=eqtId%>"><%=eqtId%>-<%=locDesc%></option>
							<%
						
						}
					
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popMsg(%=ewayDir%)</script> 
				<%
			}
			MYdboBean.takeDown();		
			
	 %>       
      	
      </select> </td>
      
      
      	
        
        <td width="35%" height="25" align="center" bgcolor="#FFFFCC" colspan=2>
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">From </font> &nbsp;</b>
        <input type="text" name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()" ;>
        <a href="javascript:show_calendar('CtStnCfgFrm.datebox1');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>
        </td>
        
                
        <td width="35%" height="25" align="center" bgcolor="#FFFFCC" colspan=2>
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">To </font> &nbsp;</b>
        <input type="text" name="datebox2" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()" ;>
        <a href="javascript:show_calendar('CtStnCfgFrm.datebox2');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>
        </td>
        
      </tr>
      
      
    </center>
    
    <center>
      <tr>
        <td width="100%" height="30" align="center" colspan="6" bgcolor="#C0C0C0">
        <p align="center"><font face="Arial Black">
        <input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></font></p>
        </td>
      </tr>
    </table>
    <input type="hidden" name="SelRoadType" value="1">
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000">
<a href="<%=D00003rs%>RDSEU701_CtStnCfg.jsp">Back to Road Safety Counting Station Configuration</a></font></u></b></p>

<script>assignValue()</script>

<%
	}
	else{
%>
<script>popMsg('Request denied!!')</script>
<%
	}
%>


</body>

</html>
