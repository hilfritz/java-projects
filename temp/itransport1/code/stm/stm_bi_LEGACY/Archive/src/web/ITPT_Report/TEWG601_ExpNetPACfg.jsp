
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-018", rptType, true))
      return;
%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Management - ERP Reduction Report </title>
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../webaddress.jsp"%>
    </head>

    <script language="javascript">

    function validateForm(form)
    {
            if (!validateDate(form.datebox1.value))
            {
                    alert("Start date error: Please select a date in dd/mm/yyyy format");
                    form.datebox1.focus();
                    return false;
            }

            form.submit();

            return true;	
    }

    function popDisable(){
            alert('Please use the date icon to select a date');
            //document.location = "TEWG601_ExpNetPACfg.jsp";
    }

    </script>

    <script language="javascript">

    /*
    Auto center window script- Eric King (http://redrival.com/eak/index.shtml)
    Permission granted to Dynamic Drive to feature script in archive
    For full source, usage terms, and 100's more DHTML scripts, visit http://dynamicdrive.com
    */

    var win = null;
    function NewWindow(mypage,myname,w,h,scroll){
    LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
    TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
    settings =
    'height='+h+',width='+w+',top='+TopPosition+',left='+LeftPosition+',scrollbars='+scroll+',resizable'
    win = window.open(mypage,myname,settings)
    }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

    <body>
    <%	
        String accLevel = (sessionUtil.getUser() != null && sessionUtil.getUser().getAccessLevel() != null) ? sessionUtil.getUser().getAccessLevel().toString() : "";
    %>

    <div align="center">
        <br>
        <p><b><font color="#000000" size="3" face="Arial">TRAFFIC ENGINEERING WORK GROUP - Expressway Network Performance Analysis</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select an expressway with direction</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select data source</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select start date/time and end date/time of the report to be generated.</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Specify starting KM mark and ending KM mark</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>
    
    <div align="center">

    <form name="ExpNetPARepCfgFrm" method="POST" action="DispatchTEL2.jsp?Sel=1" target="_blank">
        
    <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

        <tr>
        <td width="70%" align="center" height="60">
                    <b><font face="Bookman Old Style" size="2" color="#2e4057">Expressway & Direction</font></b><br>	  
            <select size="1" name="SelExpWay">

            <%	
                            String vcode="";
                            MYdboBean.setSQLQuery("SELECT * FROM IR_DIR order by EWAY_NAME");	// prepare sql
                            try{
                                    MYdboBean.makeConnection();												// connect
                                    if(MYdboBean.checkStatement()){											// create stmt
                                            if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                    while(MYdboBean.getNextRec()){									// while get net rec
                                                            vcode = MYdboBean.getStrColumn("EWAY_CODE");
                                                            vcode = vcode.concat(MYdboBean.getStrColumn("DIR_ID"));%>
                                                            <option value="<%=vcode%>"><%=MYdboBean.getStrColumn("EWAY_NAME")%> - <%=MYdboBean.getStrColumn("DIR_DESC")%></option>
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
                    </select></td>
        <td width="30%" align="center" height="60" bgcolor="#F2F2F2">
            <b><font face="Bookman Old Style" size="2" color="#2e4057">Data Source</font></b><br>
            <select size="1" name="SelDataSource">
        <option value="EMAS">EMAS</option>
            <option value="ERP">ERP</option>

                    </select></td>
        </tr>
        <tr>
        <td width="100%" align="center" colspan="2" height="30" bgcolor="#F2F2F2">
        <b>
            <font face="Bookman Old Style" size="2" color="#2e4057">Date</font></b> <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Time&nbsp;
        </b><select size="1" name="SelStartTime">
                <% 
                    for(int i = 0; i<24; i++){
                        if((i == 0) || (i <= 9)){
                %>
                            <option>0<%=i%></option>
                <%       
                        }else if(i > 9){
                %>
                            <option><%=i%></option>
                <%   
                        }
                    }
                %>
        </select>&nbsp;Hour&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <b>End Time&nbsp;</b>
        <select size="1" name="SelEndTime">
                <% 
                    for(int i = 0; i<24; i++){
                        if((i == 0) || (i <= 9)){
                %>
                            <option>0<%=i%></option>
                <%       
                        }else if(i > 9){
                %>
                            <option><%=i%></option>
                <%   
                        }
                    }
                %>
        </select>&nbsp;Hour</font></td>
        </tr>
        <tr>
        <td width="100%" align="center" colspan="2" height="30" bgcolor="#F2F2F2">
            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Starting Point</b>
            <input type="text" name="SelStartKM" size="10" value="1">&nbsp;KM Mark
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
            <b>Ending Point</b>
            <input type="text" name="SelEndKM" size="10" value="2">&nbsp;KM Mark&nbsp;&nbsp;</font></td>
        </tr>
        <tr>
        <td width="100%" align="center" colspan="2" height="30" bgcolor="#F2F2F2">
            <b><font face="Bookman Old Style" size="2" color="#2e4057">Curve
            Version <select size="1" name="SelCurveVer">

            <%
                    String filever="";
                    MYdboBean.setSQLQuery("SELECT DISTINCT VERSION FROM dbo.TEWG_CURVE where SYSTEM='EWAY'");	
                    try{
                            MYdboBean.makeConnection();												// connect
                            if(MYdboBean.checkStatement()){											// create stmt
                                    if(MYdboBean.RunQuery()){											// exe. query, get rs
                                            while(MYdboBean.getNextRec()){									// while get net rec
                                                    filever = MYdboBean.getStrColumn("VERSION");
                                                    if(!filever.equals("0"))%>
                                                            <option value="<%=filever%>"><%=filever%></option>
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
            </select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

            <%
            if((accLevel.equals(AccessLevelCode.NORMAL_USER.getKey())) || (accLevel.equals(AccessLevelCode.ADMINISTRATOR.getKey()))){
            %>
                <a href="<%=ITPTReport%>CurveVer.jsp?Type=Eway" color="#2e4057" onclick="NewWindow(this.href,'name','1000','400','auto');return false">Configure Curve Points</a></font></b>
            <%
                    }
            %>

            </td>
        </tr>
    </table>
    </form>

    </div>
            
    <p align="center">
        <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(ExpNetPARepCfgFrm);">
    </p>
    
    </body>

</html>

