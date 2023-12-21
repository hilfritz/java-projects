<%@ page language="java" import="java.util.Calendar, 
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-001", rptType, true))
     return;
	 
    String selRoad = (request.getParameter("SelRoad") != null) ? request.getParameter("SelRoad") : "";
	boolean isTUN = (selRoad.indexOf("TUN") != -1);
	boolean isWVT = (selRoad.indexOf("WVT") != -1);
	boolean isFCT = (selRoad.indexOf("FCT") != -1);
	boolean isKPE = (selRoad.indexOf("KPE") != -1);
%>
<%	
	String p_selroad="";
	String p_SelExitA="";
	String p_SelExitB="";
	String p_datebox1="";
	String p_datebox2="";
	String ewayDir="";
	String ewayCode="";
	String vfirst="";
	String afirst="";
	String bfirst="";
	String XA="";
	String XB="";
	double ptA= 0.0;
	double ptB= 0.0;
	double ptsetA= 0.0;
	double ptsetB= 0.0;
	String AB = "";
			
	p_selroad=request.getParameter("SelRoad");
	p_SelExitA=request.getParameter("SelExitA");
	p_SelExitB=request.getParameter("SelExitB");
	//afirst=request.getParameter("SelfirstexA");
	//bfirst=request.getParameter("SelfirstexB");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	
	if (p_datebox1==null||p_datebox1=="")
		p_datebox1="dd/mm/yyyy";
	if (p_datebox2==null||p_datebox2=="")
		p_datebox2="dd/mm/yyyy";
	if (p_selroad==null) 
		p_selroad="";
	if (p_SelExitA==null) 
		p_SelExitA="";
	if (p_SelExitB==null) 
		p_SelExitB="";
				  
	if (p_SelExitA!=null && !p_SelExitA.equals("")){
	  int Idx1 = p_SelExitA.indexOf("-");
	  XA = p_SelExitA.substring(0,Idx1);	
	  ptA = Double.parseDouble(XA);	
	}
	if (p_SelExitB!=null && !p_SelExitB.equals("")){
	  int Idx2 = p_SelExitB.indexOf("-");
	  XB = p_SelExitB.substring(0,Idx2);	
	  ptB = Double.parseDouble(XB);
	}	
	if (ptA > ptB){AB="N";} else {AB="Y";}
%>	
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety Eng - Expressway Configuration</title>
<%@ include file="../webaddress.jsp"%> 
<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	alert('Please use the date icon to select a date');
}

function validateDate(input){
	var validformat=/^\d{2}\/\d{2}\/\d{4}$/ 
	var returnval=false;
	var dateval = input;

	if (!validformat.test(dateval))
	   returnval = false;
	else
	{ 
	  //Detailed check for valid date ranges
	  var dayfield=dateval.split("/")[0];
	  var monthfield=dateval.split("/")[1];
	  var yearfield=dateval.split("/")[2];
	  var dayobj = new Date(yearfield, monthfield-1, dayfield)
	  if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield))
	     returnval=false;
	   else
	   returnval=true;
	}

	return returnval;
}

function reloadForm(SelRoad,datebox1,datebox2,SelExitA,SelExitB){
         //self.reload();
         document.location = "<%=D00003rs%>RDSEU701_ExWayCfg.jsp<%= paramStr %>&SelRoad="+SelRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&SelExitA="+SelExitA+"&SelExitB="+SelExitB;
}       

function validateForm(form)
{
   var result = true;
   var msg1='';
   var equip = '';
   var exit1 = '';
   var exit2 = '';
   var dash = -1;
   var setAB = form.SelAB.value;

   equip = form.SelDetId.value;
   dash = exit1.indexOf("-");
  
	if (setAB=="N"){
		msg1='Exit A ref point is larger than Exit B.\n';
		result = false;
	} 
		
   if (equip == null || equip == "")
   {
		msg1=msg1+'Camera Id cannot be null or blank.\n';
		result = false;
   }

	if (!validateDate(form.datebox1.value))
	{
		msg1=msg1+'Start date error: Please select a date in dd/mm/yyyy format.\n';
		form.datebox1.focus();
		result = false;
	}

	if (!validateDate(form.datebox2.value))
	{
		msg1=msg1+'End date error: Please select a date in dd/mm/yyyy format.\n';
		form.datebox2.focus();
		result = false;
	}
   
   if (result)
   { 
	  form.submit();
   }
   else 
   {
	  alert(msg1);
   }
   return result;
}

function assignValue()
{
	var setroad = document.CtStnCfgFrm.Selfirstrec.value;
	var extA = document.CtStnCfgFrm.SelfirstexA.value;
	var extB = document.CtStnCfgFrm.SelfirstexB.value;
	var setAB = document.CtStnCfgFrm.SelAB.value;
	
		if ("<%=p_selroad%>" == "")
		{
           document.CtStnCfgFrm.SelRoad.value=setroad;
		}
		else 
		{
		   document.CtStnCfgFrm.SelRoad.value="<%=p_selroad%>";
		}		
		if("<%=p_SelExitA%>" == "")
		{
           document.CtStnCfgFrm.SelExitA.value=extA;
		}
		else
		{
		  document.CtStnCfgFrm.SelExitA.value="<%=p_SelExitA%>";
		}
		if ("<%=p_SelExitB%>" == "")
		{
          document.CtStnCfgFrm.SelExitB.value=extB;
		}
		else 
		{
		  document.CtStnCfgFrm.SelExitB.value="<%=p_SelExitB%>";
		}		
        document.CtStnCfgFrm.datebox1.value="<%=p_datebox1%>";
        document.CtStnCfgFrm.datebox2.value="<%=p_datebox2%>";
		
		if (setAB=="N"){
			alert('Exit A ref point is larger than Exit B.');
		} 
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<%
	String hr="", mi="", temp="";
	int	i=0;
%>

<p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY ENG - Expressway Counting Station 
Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select a Road.
  </font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Date.
  <!--, and
    time for the starting and ending period.--></font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button 
  to confirm.</font> </li>
</ul>
<br>
<div align="center">
  <center>
  <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU2.jsp?Sel=1" target="_blank">
    <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY">
      
      <tr>
      
        <td width="100%" height="30" valign="middle" bgcolor="#F2F2F2" align="center" colspan="6"> <b>
        <font face="Bookman Old Style" size="2" color="#6600CC">Select Road and Direction &nbsp; </font></b>
        
        <select size="1" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value,'','');">
        
         <%	
			String vcode="";
			String vname="";
			String str="";
			String eqtId="";
			String locDesc="";	
			String ewaystr ="";
			String exitA="";
			String exitB="";
			String refptA="";
			String refptB="";
			int cnt=0;
			MYdboBean.setSQLQuery("SELECT ir_dir.dir_id,ir_dir.dir_desc,eway_config.eway_code,eway_config.eway_lab, decode(eway_config.eway_lab,'TUN','CTE TUNNEL',eway_config.eway_lab) eway_name FROM IR_DIR, eway_config where ir_dir.eway_code=eway_config.eway_code order by 5,1");	
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							vcode = MYdboBean.getStrColumn("EWAY_CODE");
							vcode = vcode.concat(MYdboBean.getStrColumn("DIR_ID"));
							vcode = vcode.concat("-");
							vcode = vcode.concat(MYdboBean.getStrColumn("EWAY_LAB"));
							vcode = vcode.concat(MYdboBean.getStrColumn("DIR_ID"));
														
							%>
							 <option value="<%=vcode%>"><%=MYdboBean.getStrColumn("EWAY_NAME")%> - <%=MYdboBean.getStrColumn("DIR_DESC")%></option>
							<%
						
							if(cnt==0){ cnt = cnt+1;
								vfirst=vcode;
							}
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
	  <% 
		p_selroad=request.getParameter("SelRoad");
		if (p_selroad==null || p_selroad=="") {ewaystr=vfirst;}
		else {
		ewaystr=p_selroad;}
		if (ewaystr!=null && !ewaystr.equals("")){
		int mIndex = ewaystr.indexOf("-");
		ewayDir = ewaystr.substring(mIndex+1,ewaystr.length()).trim();		
		ewayCode = ewaystr.substring(0,mIndex).trim();	
		}
		else{ ewayDir = "";}
			
		if (!isTUN && !isFCT && !isWVT) { %>
	  <tr>
	  <td width="100%"  height="30" colspan="6" align="center" bgcolor="#F2F2F2">
	  <b><font face="Bookman Old Style" size="2" color="#6600CC">From (Exit A)</font>&nbsp;</b> 
	  <select size="1" name="SelExitA" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value,SelExitA.value,SelExitB.value);">
	  <%
			cnt=0;
					
			str="select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME||DIR = '"+ewayDir;
			str=str+"' and OBJ_ID LIKE '%exi\\_%' escape '\\' order by REF_POINT";
		
			MYdboBean.setSQLQuery(str);

			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							exitA = MYdboBean.getStrColumn("REF_POINT");
							exitA = exitA.concat("-");
							exitA = exitA.concat(MYdboBean.getStrColumn("OBJ_ID"));
							%>
							 <option value="<%=exitA%>"> <%=exitA%></option>
							<%
							if(cnt==0){ cnt = cnt+1;
								afirst=exitA;
								if (afirst!=null && !afirst.equals("")){
								int IdxA = afirst.indexOf("-");
								XA = afirst.substring(0,IdxA);	
								ptsetA = Double.parseDouble(XA);	
								}
							}
						}
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popMsg('Access Database Error 2 !!')</script> 
				<%
			}
			MYdboBean.takeDown();		
	  %> </select>
	  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
	  <b><font face="Bookman Old Style" size="2" color="#6600CC">To (Exit B)</font>&nbsp;</b> 
	  <select size="1" name="SelExitB" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value,SelExitA.value,SelExitB.value);">
	  <%	
			cnt=0;	  
			str="select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME||DIR = '"+ewayDir;
			str=str+"' and OBJ_ID LIKE '%exi\\_%' escape '\\' order by REF_POINT";
			
			MYdboBean.setSQLQuery(str);

			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							exitB = MYdboBean.getStrColumn("REF_POINT");
							exitB = exitB.concat("-");
							exitB = exitB.concat(MYdboBean.getStrColumn("OBJ_ID"));
							%>
							 <option value="<%=exitB%>"> <%=exitB%></option>
							<%
							if(cnt<=1){ 
								if(cnt==1){
									bfirst=exitB;
									if (bfirst!=null && !bfirst.equals("")){
									int IdxB = bfirst.indexOf("-");
									XB = bfirst.substring(0,IdxB);	
									ptsetB = Double.parseDouble(XB);	
								}
							}
							cnt = cnt+1;						
						}
					}
				}
			}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popMsg('Access Database Error 2 !!')</script> 
				<%
			}
			MYdboBean.takeDown();		
	  %> </select>
	  </td>
      </tr>
	  <% } else { %>
	     <input type="hidden" name="SelExitA">
		 <input type="hidden" name="SelExitB">
	  <% } %>
      <tr>
        <td width="55%"  height="30" align="center" bgcolor="#F2F2F2" colspan="2">
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">Camera Id </font> &nbsp;</b>
        <select size="1"  name="SelDetId" >
        
        <%			
			//if (p_selroad==null || p_selroad=="") {}
			ptB=ptsetB;ptA=ptsetA;
			
		
			if (isFCT){
			str="SELECT distinct A.EQUIP_ID,B.LOC_DESC FROM ST_EQUIP_MAPPING A, ";
			str=str+"(select eqt_id, loc_desc from gis_st_camera where EWAY_CODE||DIR='"+ewayCode; 
			str=str+"' and upper(eqt_type) = 'DET' ) B  ";
			str=str+" WHERE A.EQUIP_ID = B.EQT_ID order by A.EQUIP_ID "; 
			}
			else if (isWVT){
			str="SELECT distinct A.EQUIP_ID,B.LOC_DESC FROM ST_EQUIP_MAPPING A, ";
			str=str+"(select eqt_id, loc_desc from gis_st_camera where EWAY_CODE||DIR='"+ewayCode; 
			str=str+"' and upper(eqt_type) = 'DET' ) B  ";
			str=str+" WHERE A.EQUIP_ID = B.EQT_ID order by A.EQUIP_ID ";
			}
			else if(isKPE){
			str="SELECT distinct A.EQUIP_ID,B.LOC_DESC FROM KPE_EQUIP_MAPPING A, ";
			str=str+"(select eqt_id, loc_desc from GIS_KPE_OPEN_AIDC where EWAY_CODE||DIR='"+ewayCode; 
			str=str+"' AND (ROUND(DST_METERS/1000,2) BETWEEN "+ptA+" AND "+ptB;	
			str=str+") and EQT_TYPE = 'AIDC' ) B WHERE A.EQUIP_ID = B.EQT_ID order by A.EQUIP_ID";
			}
			else if(isTUN){
			str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAPPING A, GIS_FELS_TRAFFIC_ATTR B";
			str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND B.EWAY_CODE||B.DIR = '"+ewayCode;
			str=str+"' AND B.EQT_TYPE = 'wcs' order by A.EQUIP_ID"; 
			}
			else {
			str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAPPING A, GIS_FELS_TRAFFIC_ATTR B";
			str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND B.EWAY_CODE||B.DIR = '"+ewayCode;
			str=str+"' AND B.EQT_TYPE = 'wcs' "; 
			str=str+" AND (B.DST_KM BETWEEN "+ptA+" AND "+ptB+") order by A.EQUIP_ID";			
			}
										
			MYdboBean.setSQLQuery(str);

			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							eqtId = MYdboBean.getStrColumn("EQUIP_ID");
                            locDesc=MYdboBean.getStrColumn("LOC_DESC");
							%>
							 <option value="<%=eqtId%>-<%=locDesc%>"><%=eqtId%>-<%=locDesc%></option>
							<%
						
						}
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popMsg('Access Database Error 3 !!')</script> 
				<%
			}
			MYdboBean.takeDown();		
			
	 %>       	
      </select> </td>
           
        <td width="45%"  height="30" align="center" bgcolor="#F2F2F2" colspan="4">
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">From </font> &nbsp;</b>
        <input type="text" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
        <a href="javascript:show_calendar('CtStnCfgFrm.datebox1');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="../images/show-calendar.gif" width="24" height="22" border="0"></a>
		&nbsp;&nbsp;&nbsp;&nbsp;
                
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">To </font> &nbsp;</b>
        <input type="text" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
        <a href="javascript:show_calendar('CtStnCfgFrm.datebox2');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="../images/show-calendar.gif" width="24" height="22" border="0"></a>
        </td>
      </tr>
      <tr>
        <td width="100%" height="30" align="center" colspan="6" bgcolor="#e8e8e8">
        <p align="center"><font face="Arial Black">
        <input type="button" value="Submit" tabindex="3" style="font-family: Arial" onClick="return validateForm(document.CtStnCfgFrm);"></font></p>
        </td>
      </tr>
    </table>
    <input type="hidden" name="SelRoadType" value="1">
	<input type="hidden" name="Selfirstrec" value="<%=vfirst%>">
	<input type="hidden" name="SelfirstexA" value="<%=afirst%>">
	<input type="hidden" name="SelfirstexB" value="<%=bfirst%>">
	<input type="hidden" name="SelAB" value="<%=AB%>">
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000">
<a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back to Road Safety Report List</a></font></u></b></p>

<script>assignValue()</script>

</body>

</html>
