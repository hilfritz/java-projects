<%-- 
    Document    : EMAS_FELS_Configuration_TT187.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    24.05.2012      HT         Modified 
	05.06.2014		HT		   Changes to include TT87
--%>

<%@ include file="../../websession.jsp"%>

<%	
	String p_selroad="";
	String p_datebox1="";
	String p_datebox2=""; 			
	String p_interval="";	
	String p_sellane="";
	String p_SelIntervalType="";
	String p_measuretype1="";  
	String p_measuretype2="";  
	String p_measuretype3="";  
	String p_measuretype4="";  
	String p_measuretype5="";  
	String p_measuretype6="";  
	String p_measuretype7="";  
	String p_measuretype8="";  
	String p_measuretype9="";  
	String p_measuretype10="";  
	String p_measuretype11="";  	
	String p_camId1="";
	String p_dir1Desc="";
	String p_ewayname="";
	String p_setroad="";
	String p_setdir="";

	int mIndex = 0;

	boolean isTT187 = false;
	
	String sql = "";
	String str="";
	String camId="";
	String locDesc="";
	String ewayCode="";
	String dirid = "";
	String ewaylab="";
	String ewaydesc = "";
		        		
	p_selroad=request.getParameter("SelRoad");
	p_dir1Desc=request.getParameter("SelDir");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_interval=request.getParameter("SelInterval");
	p_measuretype1=request.getParameter("PMCODE1");
	p_measuretype2=request.getParameter("PMCODE2");
	p_measuretype3=request.getParameter("PMCODE3");
	p_measuretype4=request.getParameter("PMCODE4");
	p_measuretype5=request.getParameter("PMCODE5");
	p_measuretype6=request.getParameter("PMCODE6");
	p_measuretype7=request.getParameter("PMCODE7");
	p_measuretype8=request.getParameter("PMCODE8");
	p_measuretype9=request.getParameter("PMCODE9");
	p_measuretype10=request.getParameter("PMCODE10");
	p_measuretype11=request.getParameter("PMCODE11");
	p_SelIntervalType=request.getParameter("SelIntervalType");
	p_sellane=request.getParameter("SelLane");
	p_camId1=request.getParameter("SelEqt");	
	
	if (p_selroad==null)
		p_selroad="";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";	
	if (p_datebox2==null)
		p_datebox2="dd/mm/yyyy";
	if (p_dir1Desc==null)
		p_dir1Desc="";
	if (p_interval==null)
		p_interval="60";
	if (p_camId1==null)
		p_camId1="";	 
	if (p_SelIntervalType==null)
		p_SelIntervalType="1";	
			
%>	

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>EXPRESSWAY - Traffic Measure Curves - FELS</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        
    </head>
    
    <%@ include file="../../webspecifics.jsp"%> 
    
    <script language="javascript">
        function validateForm(form,button)
        {
            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();

            if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
            {
				alert("Start date error: Please select a date in dd/mm/yyyy format");
				form.datebox1.focus();
				return false;
            }

            if (form.datebox2.value == "" || form.datebox2.value == "dd/mm/yyyy")
            {
				alert("End date error: Please select a date in dd/mm/yyyy format");
				form.datebox2.focus();
				return false;
            }

			if(document.FELSRepCfgFrm.PMCODE1.checked==false && document.FELSRepCfgFrm.PMCODE2.checked==false && document.FELSRepCfgFrm.PMCODE3.checked==false 
				&& document.FELSRepCfgFrm.PMCODE4.checked==false && document.FELSRepCfgFrm.PMCODE5.checked==false && document.FELSRepCfgFrm.PMCODE6.checked==false 
				&& document.FELSRepCfgFrm.PMCODE7.checked==false && document.FELSRepCfgFrm.PMCODE8.checked==false && document.FELSRepCfgFrm.PMCODE9.checked==false 
				&& document.FELSRepCfgFrm.PMCODE10.checked==false && document.FELSRepCfgFrm.PMCODE11.checked==false){
				 alert("Please select at least 1 measure type.");
				 return false;
			 }
			disableButtonForDownload(button);

            splitDt1 = form.datebox1.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.FELSRepCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;	
        }

        function reloadForm(SelDir,selRoad,SelInterval,PMCODE1,PMCODE2,PMCODE3,PMCODE4,PMCODE5,PMCODE6,PMCODE7,PMCODE8,PMCODE9,PMCODE10,PMCODE11,datebox1,datebox2){

			var inv;
			var cd1;var cd2;var cd3;var cd4;var cd5;var cd6;var cd7;var cd8;var cd9;var cd10;var cd11;
			
			if (document.FELSRepCfgFrm.SelInterval[0].checked==true)
				inv="5";
			else if (document.FELSRepCfgFrm.SelInterval[1].checked==true)
				inv="15"; 	
			else if (document.FELSRepCfgFrm.SelInterval[2].checked==true) 
				inv="30"; 	
			else 
				inv="60";	

			if (document.FELSRepCfgFrm.PMCODE1.checked==true)  
				cd1="1";
			else 
				cd1="0";

			if (document.FELSRepCfgFrm.PMCODE2.checked==true)  
				cd2="1";
			else 
				cd2="0";

			if (document.FELSRepCfgFrm.PMCODE3.checked==true)  
				cd3="1";
			else 
				cd3="0";

			if (document.FELSRepCfgFrm.PMCODE4.checked==true)  
				cd4="1";
			else 
				cd4="0";

			if (document.FELSRepCfgFrm.PMCODE5.checked==true)  
				cd5="1";
			else 
				cd5="0";

			if (document.FELSRepCfgFrm.PMCODE6.checked==true)  
				cd6="1";
			else 
				cd6="0";

			if (document.FELSRepCfgFrm.PMCODE7.checked==true)  
				cd7="1";
			else 
				cd7="0";

			if (document.FELSRepCfgFrm.PMCODE8.checked==true)  
				cd8="1";
			else 
				cd8="0";

			if (document.FELSRepCfgFrm.PMCODE9.checked==true)  
				cd9="1";
			else 
				cd9="0";

			if (document.FELSRepCfgFrm.PMCODE10.checked==true)  
				cd10="1";
			else 
				cd10="0";

			if (document.FELSRepCfgFrm.PMCODE11.checked==true)  
				cd11="1";
			else 
				cd11="0";

			document.location = "EMAS_FELS_Configuration_TT187.jsp?SelRoad="+selRoad+"&SelDir="+SelDir+"&SelInterval="+inv+"&PMCODE1="+cd1+"&PMCODE2="+cd2+"&PMCODE3="+cd3+"&PMCODE4="+cd4+"&PMCODE5="+cd5+"&PMCODE6="+cd6+"&PMCODE7="+cd7+"&PMCODE8="+cd8+"&PMCODE9="+cd9+"&PMCODE10="+cd10+"&PMCODE11="+cd11+"&datebox1="+datebox1+"&datebox2="+datebox2+'&rptType=<%=rptType%>';
        }        

		function updateSelection(){
			
			var selEqt = document.FELSRepCfgFrm.SelEqt.value;
			
			if (selEqt.indexOf("dadtt")==-1){
				document.FELSRepCfgFrm.SelIntervalType[1].checked = true;
				//document.FELSRepCfgFrm.SelIntervalType[0].style.display = "none";				
				document.FELSRepCfgFrm.SelIntervalType[0].disabled = true;
				
				document.FELSRepCfgFrm.SelLane[0].checked = true;
				//document.FELSRepCfgFrm.SelLane[1].style.display = "none";								
				document.FELSRepCfgFrm.SelLane[1].disabled = true;	
			}else{
				document.FELSRepCfgFrm.SelIntervalType[1].checked = true;
				//document.FELSRepCfgFrm.SelIntervalType[0].style.display = "inline";				
				document.FELSRepCfgFrm.SelIntervalType[0].disabled = true;
				
				document.FELSRepCfgFrm.SelLane[0].checked = true;
				//document.FELSRepCfgFrm.SelLane[1].style.display = "inline";	
				document.FELSRepCfgFrm.SelLane[1].disabled = false;	
			}
			
		}
		
		function updateLaneByLane(){
			document.FELSRepCfgFrm.SelIntervalType[0].disabled = false;
		}
		
		function updateAllLane(){
			document.FELSRepCfgFrm.SelIntervalType[0].disabled = true;
			document.FELSRepCfgFrm.SelIntervalType[1].checked = true;
		}

        function reloadForm2(selRoad,SelDir,SelInterval,PMCODE1,PMCODE2,PMCODE3,PMCODE4,PMCODE5,PMCODE6,PMCODE7,PMCODE8,PMCODE9,PMCODE10,PMCODE11,datebox1,datebox2){

			var inv; 
			var cd1;var cd2;var cd3;var cd4;var cd5;var cd6;var cd7;var cd8;var cd9;var cd10;var cd11;
			
			if (document.FELSRepCfgFrm.SelInterval[0].checked==true) 
				inv="5";
			else if (document.FELSRepCfgFrm.SelInterval[1].checked==true) 
				inv="15"; 	
			else if (document.FELSRepCfgFrm.SelInterval[2].checked==true)  
				inv="30"; 	
			else 
				inv="60";	

			if (document.FELSRepCfgFrm.PMCODE1.checked==true)  
				cd1="1";
			else 
				cd1="0";

			if (document.FELSRepCfgFrm.PMCODE2.checked==true)  
				cd2="1";
			else 
				cd2="0";

			if (document.FELSRepCfgFrm.PMCODE3.checked==true)  
				cd3="1";
			else 
				cd3="0";

			if (document.FELSRepCfgFrm.PMCODE4.checked==true)  
				cd4="1";
			else 
				cd4="0";

			if (document.FELSRepCfgFrm.PMCODE5.checked==true)  
				cd5="1";
			else 
				cd5="0";

			if (document.FELSRepCfgFrm.PMCODE6.checked==true)  
				cd6="1";
			else 
				cd6="0";

			if (document.FELSRepCfgFrm.PMCODE7.checked==true)  
				cd7="1";
			else 
				cd7="0";

			if (document.FELSRepCfgFrm.PMCODE8.checked==true)  
				cd8="1";
			else 
				cd8="0";

			if (document.FELSRepCfgFrm.PMCODE9.checked==true)  
				cd9="1";
			else 
				cd9="0";

			if (document.FELSRepCfgFrm.PMCODE10.checked==true)  
				cd10="1";
			else 
				cd10="0";

			if (document.FELSRepCfgFrm.PMCODE11.checked==true)  
				cd11="1";
			else 
				cd11="0";

			document.location = "EMAS_FELS_Configuration_TT187.jsp?SelRoad="+selRoad+"&SelDir="+SelDir+"&SelInterval="+inv+"&PMCODE1="+cd1+"&PMCODE2="+cd2+"&PMCODE3="+cd3+"&PMCODE4="+cd4+"&PMCODE5="+cd5+"&PMCODE6="+cd6+"&PMCODE7="+cd7+"&PMCODE8="+cd8+"&PMCODE9="+cd9+"&PMCODE10="+cd10+"&PMCODE11="+cd11+"&datebox1="+datebox1+"&datebox2="+datebox2+'&rptType=<%=rptType%>';
        }

        function assignValue(){
			var setroad = document.FELSRepCfgFrm.Selsetroad.value;
			var setdir = document.FELSRepCfgFrm.Selsetdir.value;
			if("<%=p_selroad%>"=="")
			{
					document.FELSRepCfgFrm.SelRoad.value=setroad;
			}
			else
			{
			document.FELSRepCfgFrm.SelRoad.value="<%=p_selroad%>";
			}

			document.FELSRepCfgFrm.datebox1.value="<%=p_datebox1%>";
			document.FELSRepCfgFrm.datebox2.value="<%=p_datebox2%>";

			if("<%=p_dir1Desc%>"=="")
			{
					document.FELSRepCfgFrm.SelDir.value=setdir;
			}
			else
			{
			document.FELSRepCfgFrm.SelDir.value="<%=p_dir1Desc%>";
			}

			if ("<%=p_interval%>"=="5")    
					document.FELSRepCfgFrm.SelInterval[0].checked=true; 
			else if ("<%=p_interval%>"=="15") 
					document.FELSRepCfgFrm.SelInterval[1].checked=true;  
			else if ("<%=p_interval%>"=="30") 
					document.FELSRepCfgFrm.SelInterval[2].checked=true; 
			else 
					document.FELSRepCfgFrm.SelInterval[3].checked=true; 		
		
			document.FELSRepCfgFrm.PMCODE1.checked=true;
			document.FELSRepCfgFrm.PMCODE2.checked=true;
			document.FELSRepCfgFrm.PMCODE3.checked=true;
			document.FELSRepCfgFrm.PMCODE4.checked=true;
			document.FELSRepCfgFrm.PMCODE5.checked=true;
			document.FELSRepCfgFrm.PMCODE6.checked=true;
			document.FELSRepCfgFrm.PMCODE7.checked=true;
			document.FELSRepCfgFrm.PMCODE8.checked=true;
			document.FELSRepCfgFrm.PMCODE9.checked=true;
			document.FELSRepCfgFrm.PMCODE10.checked=true;
			document.FELSRepCfgFrm.PMCODE11.checked=true;

			updateSelection();
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            <p><b><font color="#000000" size="3" face="Arial">TT187 Expressway - Traffic Measure Curves - FELS</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select expressway and direction for equipment list.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a equipment to be measured.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a measure date. [Maximum of 7 days]</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="FELSRepCfgFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=29" target="_blank">
                <table border="1"  cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">
                <tr>
					<td width="50%" align="center" height="30">
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">Expressway</font> </b>&nbsp;
                        <select size="1" name="SelRoad" 
                                onchange="javascript:reloadForm('',SelRoad.value,SelInterval.value,PMCODE1.value,PMCODE2.value,PMCODE3.value,PMCODE4.value,PMCODE5.value,PMCODE6.value,PMCODE7.value,PMCODE8.value,PMCODE9.value,PMCODE10.value,PMCODE11.value,datebox1.value,datebox2.value);">

                        <%	
							String vcode="";
							String vname=""; int lncnt = 0;
							MYdboBean.setSQLQuery("SELECT DISTINCT EWAY_CODE, EWAY_LAB, decode(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG order by 3");	
							try{
								MYdboBean.makeConnection();												// connect
								if(MYdboBean.checkStatement()){											// create stmt
									if(MYdboBean.RunQuery()){											// exe. query, get rs
										while(MYdboBean.getNextRec()){									// while get net rec
											vcode = MYdboBean.getStrColumn("EWAY_CODE");							
											vname = MYdboBean.getStrColumn("EWAY_LAB");		
											vcode = vcode + "-" + vname;
											if(lncnt==0){p_setroad=vcode;lncnt=lncnt+1;}
											%>
											<option value="<%=vcode%>"> &nbsp <%=MYdboBean.getStrColumn("EWAYNAME")%></option>
											<%						
										}					
									}
								}

							}catch(Exception e){
								MYdboBean.takeDown();
								e.printStackTrace();
							}

							MYdboBean.takeDown();		

						%>       
						</select>
					</td>

					<td width="50%" align="center" height="30">
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">Direction</font> </b>&nbsp;
                        <select size="1" name="SelDir" onchange="javascript:reloadForm2(SelRoad.value,SelDir.value,SelInterval.value,PMCODE1.value,PMCODE2.value,PMCODE3.value,PMCODE4.value,PMCODE5.value,PMCODE6.value,PMCODE7.value,PMCODE8.value,PMCODE9.value,PMCODE10.value,PMCODE11.value,datebox1.value,datebox2.value);">
						<%		
							String vDesc="";
							String vDir="";int lncnt2=0;

							ewayCode=request.getParameter("SelRoad");

							if (ewayCode== null) {ewayCode=p_setroad;ewaydesc=p_setroad;}
							else {ewaydesc=ewayCode;}
							mIndex = ewayCode.indexOf("-");
							if (mIndex==-1) {ewayCode = "''"; } 
							else {
							ewayCode=ewayCode.substring(0,mIndex).trim();
							ewaylab=ewaydesc.substring(mIndex+1,ewaydesc.length()).trim();
							}

							MYdboBean.setSQLQuery("SELECT DIR_ID,DIR_DESC,EWAY_NAME FROM IR_DIR where EWAY_CODE="+ewayCode);	// prepare sql
							try{
								MYdboBean.makeConnection();												// connect
								if(MYdboBean.checkStatement()){											// create stmt
									if(MYdboBean.RunQuery()){											// exe. query, get rs
										while(MYdboBean.getNextRec()){									// while get net rec  
											vDir = MYdboBean.getStrColumn("DIR_ID");
											vDesc =MYdboBean.getStrColumn("DIR_DESC"); 
											if(lncnt2==0){p_setdir=vDir;lncnt2=lncnt2+1;}
											%>
											<option value="<%=vDir%>"> &nbsp <%=vDesc%></option>
											<%						
										}					
									}
								}

							}catch(Exception e)
							{
								MYdboBean.takeDown();
								e.printStackTrace();
							}
							MYdboBean.takeDown();		

						%>  
						</select>
					</td>
				</tr>
				
				<tr>
                    <td width="50%" align="center" height="30">
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">Equipment</font> </b><br>
                        <select size="1" name="SelEqt" onchange="javascript:updateSelection()">
                        <%							
							dirid=request.getParameter("SelDir");

							if (dirid==null||dirid.equals("")){dirid=p_setdir;}

							try {
								Class.forName("oracle.jdbc.driver.OracleDriver");
							} catch (ClassNotFoundException e) {
								System.out.println("ERROR: exception loading driver class");
							} 

							String eqt="";
							String desc="";

							if  (ewaylab.equals("FCT"))   {
								sql="SELECT A.EQUIP_ID EQT_ID,B.LOC_DESC LOC_DESC FROM ST_EQUIP_MAPPING A, ";
								sql=sql+"(select eqt_id, dir, loc_desc, eway_code from gis_st_camera ) B, IR_DIR D ";
								sql=sql+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID ="+dirid; 
								sql=sql+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE  order by A.EQUIP_ID ";
							} else if (ewaylab.equals("WVT")) {
								sql="SELECT A.EQUIP_ID EQT_ID,B.LOC_DESC LOC_DESC FROM TM_ST_EQUIP_CONFIG A, ";
								sql=sql+"(select eqt_id, loc_desc, eway_code from gis_st_camera ) B, IR_DIR D ";
								sql=sql+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID ="+dirid; 
								sql=sql+" AND A.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE  order by A.EQUIP_ID ";						
							} else if (ewaylab.equals("KPE")) {
								sql="SELECT A.EQUIP_ID EQT_ID,B.LOC_DESC LOC_DESC FROM V_KPE_MCE_EQUIP_MAPPING A, ";
								sql=sql+"(select eqt_id, dir, loc_desc,eway_code from gis_kpe_open_aidc ) B, IR_DIR D ";
								sql=sql+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID ="+dirid;
								sql=sql+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE  order by A.EQUIP_ID ";	
							} else if (ewaylab.equals("MCE")) {
								sql="SELECT A.EQUIP_ID EQT_ID,B.LOC_DESC LOC_DESC FROM V_KPE_MCE_EQUIP_MAPPING A, ";
								sql=sql+"(select eqt_id, dir, loc_desc,eway_code from gis_kpe_open_aidc ) B, IR_DIR D ";
								sql=sql+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID ="+dirid;
								sql=sql+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE  order by A.EQUIP_ID ";	
							} else  {
								sql="SELECT * FROM ((SELECT A.EQUIP_ID EQT_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAP A, GIS_FELS_TRAFFIC_ATTR B, IR_DIR D ";
								sql=sql+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID ="+dirid;
								//sql=sql+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE AND B.EQT_TYPE = 'wcs') UNION ALL ";
								sql=sql+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE AND B.EQT_TYPE = 'dtt') UNION ALL ";
								sql=sql+" (SELECT EQT_ID, LOC_DESC FROM GIS_FELS_TRAFFIC_ATTR WHERE EQT_ID LIKE 'dadtt_716035' AND EWAY_CODE="+ewayCode+" AND DIR ="+dirid+" )) order by EQT_ID ";
							}			

							MYdboBean.setSQLQuery(sql);
							try{
									MYdboBean.makeConnection();												// connect
									if(MYdboBean.checkStatement()){											// create stmt
										if(MYdboBean.RunQuery()){											// exe. query, get rs
											while(MYdboBean.getNextRec()){
												eqt = MYdboBean.getStrColumn("EQT_ID");
												desc = MYdboBean.getStrColumn("LOC_DESC");
												%>
												<option value="<%=eqt%>"><%=eqt%> - <%=desc%></option>;
												<%
											}
										}
									}
							}catch(Exception e){
								MYdboBean.takeDown();
								e.printStackTrace();
							}
							MYdboBean.takeDown();
							%>
                        </select>
                    </td>

					<td width="50%" align="center" height="60"><font face="Bookman Old Style" size="2" color="#2e4057">
						<b>Measure Date</b><br>
							Start &nbsp;
						<input type="text" name="datebox1" size="10" id="from7" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''">&nbsp;&nbsp;
							End </font> &nbsp;
						<input type="text" name="datebox2" size="10" id="to7" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''">
					</td>
					
				</tr>
                <tr>
                    <td width="50%" height="30" align="center" colspan="1">
						<font face="Bookman Old Style" size="2" color="#2e4057"><b>Measure Type</b>&nbsp;
							<input type="radio" value="1" name="SelIntervalType" >1 mins&nbsp;
							<input type="radio" value="2" name="SelIntervalType" checked>5 mins&nbsp;</font>
						</font>
                    </td>

                    <td width="29%" height="30" align="center">
						<font face="Bookman Old Style" size="2" color="#2e4057"><b>Lanes</b>
						<input type="radio" value="9" name="SelLane" checked onclick="updateAllLane()">All &nbsp; 
						<input type="radio" value="1" name="SelLane" onclick="updateLaneByLane()">Lane by lane</font>
                    </td>
                </tr>
				<tr>
                    <td width="100%" align="center" height="30" colspan="2">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval</b>&nbsp;
						<input type="radio" value="5" name="SelInterval">5 mins 
                        <input type="radio" value="15" name="SelInterval">15 mins 
						<input type="radio" value="30" name="SelInterval">30 mins
						<input type="radio" value="60" checked  name="SelInterval">1 hour</font>
					</td>
				</tr>
				<tr>
                    <td width="100%" align="center" height="80" colspan="2" >
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Measure Type</b><br>
                        <input type="checkbox" name="PMCODE1" value="1">Vol&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="checkbox" name="PMCODE2" value="1">Occ&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="checkbox" name="PMCODE3" value="1">Speed&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="checkbox" name="PMCODE4" value="1">Headway&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="checkbox" name="PMCODE5" value="1">Delay&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="checkbox" name="PMCODE6" value="1">Vehicle Length&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="checkbox" name="PMCODE7" value="1">Veh Class Flow 1<br>
                        <input type="checkbox" name="PMCODE8" value="1">Veh Class Flow 2&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="checkbox" name="PMCODE9" value="1">Veh Class Flow 3&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="checkbox" name="PMCODE10" value="1">Veh Class Flow 4&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="checkbox" name="PMCODE11" value="1">Veh Class Flow 5</font>
                    </td>
                    </tr>

                </table>
				<input type="hidden" name="token" value="">
                <input type="hidden" name="SelEwayName" value="<%=ewaylab%>">
                <input type="hidden" name="Selsetroad" value="<%=p_setroad%>">
                <input type="hidden" name="Selsetdir" value="<%=p_setdir%>">
                <input type="hidden" name="SetKey" value="">
                <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">

            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(FELSRepCfgFrm,this.id);">
            </p>

            <script>assignValue()</script>

            </div>

        </div>
                
    </body>

</html>                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      