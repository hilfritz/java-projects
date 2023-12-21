<%@ page language="java" import="java.util.Calendar,  java.sql.*,itransport.stm.*,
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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-005", rptType, true))
     return;
%>
<%	
	String p_datebox1="";
	String p_datebox2="";			
	String selroadtype="";
	String RoadDesc="";
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
		
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";
	
	if (p_datebox2==null)
		p_datebox2="dd/mm/yyyy";
			
%>	

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety Eng - Expressway & Arterial Configuration</title>
<link rel="stylesheet" href="../css/jspPages.css" type="text/css" />

<%@ include file="../webaddress.jsp"%> 
<script language="javascript">
function checkEndHour(){

    var add = 5;

    if(document.CtStnCfgFrm.CBDEndHr.value == 24){
        document.CtStnCfgFrm.CBDEndMi.options.length = 0;
        document.CtStnCfgFrm.CBDEndMi.options.value = 0;
        document.CtStnCfgFrm.CBDEndMi.value = '00';
        document.CtStnCfgFrm.CBDEndMi.options[document.CtStnCfgFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
    }else if(document.CtStnCfgFrm.CBDEndHr.value == 00){
        document.CtStnCfgFrm.CBDEndMi.options.length = 0;
        var x = 0;
        for(x = 10; x<60; x=x+add){
            if (x < 10){
                document.CtStnCfgFrm.CBDEndMi.options[document.CtStnCfgFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
            }else{
                document.CtStnCfgFrm.CBDEndMi.options[document.CtStnCfgFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
            }
        }
    }else{
        document.CtStnCfgFrm.CBDEndMi.options.length = 0;
        var x = 0;
        for(x = 0; x<60; x=x+add){
            if (x < 10){
                document.CtStnCfgFrm.CBDEndMi.options[document.CtStnCfgFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
            }else{
                document.CtStnCfgFrm.CBDEndMi.options[document.CtStnCfgFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
            }
        }
    }
}
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	//alert('Please use the date icon to select a date');
	//document.location = "<%=D00003rs%>RDSEU703_AccRecord.jsp";
}

function reloadForm(rad,datebox1,datebox2){
	 //self.reload();
	 //alert(rad.value);
	 var SelRoadType = rad.value;
	 document.location = "<%=D00003rs%>RDSEU703_AccRecord.jsp<%= paramStr %>&SelRoadType="+SelRoadType+"&datebox1="+datebox1+"&datebox2="+datebox2;
}        

function assignValue(){         
	 document.CtStnCfgFrm.datebox1.value="<%=p_datebox1%>";
	 document.CtStnCfgFrm.datebox2.value="<%=p_datebox2%>";

	 //self.reload();
	 //alert(SelRoad);
	 //document.location = "<%=D00003rs%>RDSEU703_AccRecord.jsp?datebox1="+datebox1+"&datebox2="+datebox2;
}

function checkLocOptions()
{
	var selRecord = document.getElementById('SelRoad');

	if( selRecord.options[0] == null)
	{
	document.location="<%=D00003rs%>RDSEU703_AccRecordSearchBy.jsp<%= paramStr %>";
	alert('Select another road, no record like selected road name');
	}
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

function validateForm(form)
{
	if (!validateDate(form.datebox1.value))
	{
		alert("Start date error: Please select a date in dd/mm/yyyy format");
		form.datebox1.focus();
		return false;
	}

	if (!validateDate(form.datebox2.value))
	{
		alert("End date error: Please select a date in dd/mm/yyyy format");
		form.datebox2.focus();
		return false;
	}
	form.submit();

	return true;	
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>

<body>

<%       
	selroadtype = request.getParameter("SelRoadType");
	RoadDesc = request.getParameter("selRoadDesc");
	String hr="", mi="", temp="";
	int	i=0;
	if(selroadtype==null){
		selroadtype="";
	}
	if(RoadDesc==null)
	{
		RoadDesc="";
	}
	RoadDesc = RoadDesc.toUpperCase();
%>

<div align="center">

    <br>
    <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Accident Records on Expressway and Arterial Road Report</font></b></p>
    <br>
    <table border="0" cellpadding="0" cellspacing="0" >

    <tr>

        <td align="left">
            <ol>
                <font face="Bookman Old Style" size="2" color="#000000"><li>Select Road</li></font>
                <font face="Bookman Old Style" size="2" color="#000000"><li>Enter Start and End Date</li></font>
                <font face="Bookman Old Style" size="2" color="#000000"><li>Enter Start and End Time</li></font>
                <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to generate report.</li></font>
            </ol>
        </td>

    </tr>

    </table>

</div>

<div align="center">
  <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU2.jsp?Sel=4" target="_blank">
    <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">
      <tr>
      <td width="100%" align="center" colspan="2" height="30"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Selected Road Type&nbsp;</b>
      <% if(selroadtype==null || selroadtype.equals("") || selroadtype.equals("0")){ %>
	  	<input type="radio" value="0" name="RoadType" checked disabled>Expressway&nbsp;
	  <%} else {%>
		<input type="radio" value="0" name="RoadType" disabled>Expressway&nbsp;  
	  <%}
	  if(selroadtype.equals("2")){%>
	  	<input type="radio" value="2" name="RoadType" checked disabled>Arterial Road&nbsp;
	  <%}else { %>
	  	<input type="radio" value="2" name="RoadType" disabled>Arterial Road&nbsp;
	  <%}
	  if(selroadtype.equals("4")){%>	
	  	<input type="radio" value="4" name="RoadType" checked disabled>All
	  <%}else{ %>
	  	<input type="radio" value="4" name="RoadType" disabled>All
	  <%} %>		           
      </font></td></tr> 
      <tr>      
        <td width="100%" height="30" valign="middle" align="center" colspan=2> <b>
        <font face="Bookman Old Style" size="2" color="#2e4057">Select Road &nbsp; </font></b>        
        <select size="1" width="40%" name="SelRoad">        
         <%	
			String vcode="";String vdesc="";
			String vname="";
			String str="";
			if(selroadtype==null || selroadtype.equals("") || selroadtype.equals("0") || selroadtype.equals("4")){
				str="SELECT EWAY_CODE, EWAY_LAB, DECODE(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG where decode(eway_lab,'TUN','CTE TUNNEL',eway_lab) like '%";
				str=str+RoadDesc;
				str=str+"%' order by 3";
			MYdboBean.setSQLQuery(str);	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							vcode = MYdboBean.getStrColumn("EWAY_CODE");												
							vname = MYdboBean.getStrColumn("EWAY_LAB");	
							vdesc = MYdboBean.getStrColumn("EWAYNAME");	
							%>
							 <option value="<%=vname%>"><%=vdesc%></option>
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
			}
			if(selroadtype.equals("2") || selroadtype.equals("4")){
				str="SELECT DISTINCT ROADCODE, ROADNAME FROM GIS_CARRIAGEWAY where (CAT='CATB' or CAT='CATC' or CAT='CATD' or CAT='CATE') and upper(roadname) like '%";
				str=str+RoadDesc;
				str=str+"%' order by ROADNAME";
				MYdboBean.setSQLQuery(str);	// prepare sql
				try{
					MYdboBean.makeConnection();												// connect
					if(MYdboBean.checkStatement()){											// create stmt
						if(MYdboBean.RunQuery()){											// exe. query, get rs
							while(MYdboBean.getNextRec()){									// while get net rec
								vcode = MYdboBean.getStrColumn("ROADCODE");												
								vname = MYdboBean.getStrColumn("ROADNAME");																				
								%>
								 <option value="<%=vname%>"><%=vname%></option>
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
			}			
			MYdboBean.takeDown();					
		%>       
      <script> checkLocOptions()</script>
      </select> </td>
      </tr>
      
      <tr>                         	    
        <td width="50%"  height="30" align="center" bgcolor="#F2F2F2">
        <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font>&nbsp;</b>
        <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

         &nbsp;&nbsp;
        <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
        <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

        </td>
        
        <td width="50%" bgcolor="#F2F2F2"  height="30">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">
        Start&nbsp;<select size="1" name="CBDStartHr">
                <% 
                    for(int x = 0; x<24; x++){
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
      </select>&nbsp;Hr&nbsp;<select size="1" name="CBDStartMi">
                <% 
                    for(int x = 5; x<60; x=x+5){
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
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;
      End&nbsp;<select size="1" name="CBDEndHr" onchange="checkEndHour()">
                <% 
                    for(int x = 0; x<25; x++){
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
        </select>&nbsp;Hr&nbsp;<select size="1" name="CBDEndMi">
               <% 
                    for(int x = 10; x<=60; x=x+5){
                        if((x == 0) || (x <= 9)){
                %>
                            <option value="0<%=x%>">0<%=x%></option>
                <%       
                        }else if(x == 60){
                %>
                            <option value="00">00</option>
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
    </table>
        
    <p align="center">
        <input type="button" value="Submit" id="jButton" name="B1" tabindex="3" onClick="javascript: return validateForm(CtStnCfgFrm);">
        <input type="button" value="Return" id="jButton4" tabindex="3" name="B1" onClick="javascript:history.back()">
    </p>
        
	<input type="hidden" value="<%=selroadtype%>" name="SelRoadType"> 
  </form>

</div>

</body>

</html>
