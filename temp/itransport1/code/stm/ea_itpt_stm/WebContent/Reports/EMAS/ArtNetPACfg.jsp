
<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Create New Route</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics.jsp"%>
    </head>

    <style type="text/css">
        body{
            overflow: visible;
        }
    </style>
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

        function validateForm(form)
        {
                if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
                {
                        alert("Start date error: Please select a date in dd/mm/yyyy format");
                        form.datebox1.focus();
                        return false;
                }

                submitlinks()
                //form.submit();

                return true;	
        }

        function submitlinks(){
                document.RouteLinkFrm.action = "<%=EMASDir%>RepGenEMASPlanning.jsp?Sel=2";
                document.RouteLinkFrm.target = "_blank";
                document.RouteLinkFrm.submit();
        }

    function sendlinks(){
            var selLink="";
            var chkcomm='';
            var tempstr="";
            var tempstr1="";
            var myLink="";
            var i=0;
            var isvalue=0;
            var starti=0;
            var vflag=0;
            var errFlag=0;
            var linkerrFlag=0;
            var writeback="";

            selLink = document.RouteLinkFrm.RouteLinkID.value;
            //document.write(selLink+"<br>");
            document.RouteLinkFrm.action = "http://stmmap.itransport/servlets-examples/stmgis/highlightLinks.jsp";
            document.RouteLinkFrm.target = "STMFrame";

            if(selLink.length > 8){
                    for(i=0; i<selLink.length; i++){
                            //chkcomm = selLink.substring(i, i+1);	// looking for comma
                            chkcomm = selLink.charAt(i);
                            //if(chkcomm.equals(",")){
                            if(chkcomm == ','){
                                    tempstr = selLink.substring(starti, i);
                                    isvalue = parseInt(tempstr);
                                    //document.write("isvalue1:" + isvalue + "<br>");
                                    if((isvalue > 100000000)&&(699999999)){
                                            vflag = 0;
                                    }
                                    else{
                                            vflag = 1;
                                    }
                                    if((vflag == 1)||(tempstr.length > 9)){
                                            if (tempstr.length == 11)
                                                    tempstr1 = tempstr.substring(2, tempstr.length);
                                            else
                                                    tempstr1 = tempstr.substring(1, tempstr.length);

                                            isvalue = parseInt(tempstr1);
                                            //document.write("isvalue2: " + isvalue + "<br>");
                                            if((isvalue > 100000000)&&(999999999)){
                                                    errFlag = 0;
                                            }
                                            else{
                                                    errFlag = 1;
                                                    //document.write(isvalue+"<br>");
                                            }
                                            myLink = tempstr1;
                                    }
                                    else{
                                            myLink = tempstr;
                                    }
                                    if(myLink.length != 9){
                                            linkerrFlag = 1;
                                            //document.write("length error! link: " + myLink + "length: " + myLink.length  + "<br>");
                                    }
                                    else{
                                            writeback = writeback.concat(myLink);
                                            writeback = writeback.concat(",");
                                    }
                                    starti = i+1;
                                    //document.write(myLink+"<br>");
                            }
                            else if((i+1) >= selLink.length){
                                    vflag = 0;
                                    tempstr = selLink.substring(starti, i+1);
                                    if((isvalue > 100000000)&&(699999999)){
                                            vflag = 0;
                                    }
                                    else{
                                            vflag = 1;
                                    }
                                    if((vflag == 1)||(tempstr.length > 9)){
                                            if (tempstr.length == 11){
                                                    tempstr1 = tempstr.substring(2, tempstr.length);
                                            }
                                            else{
                                                    tempstr1 = tempstr.substring(1, tempstr.length);
                                            }
                                            isvalue = parseInt(tempstr1);
                                            if((isvalue > 100000000)&&(699999999)){
                                                    //document.write(isvalue+"<br>");
                                                    errFlag = 0;
                                            }
                                            else{
                                                    errFlag = 1;
                                            }
                                            myLink = tempstr1;
                                    }
                                    else{
                                            myLink = tempstr;
                                    }
                                    if(myLink.length != 9){
                                            linkerrFlag = 1;
                                    }
                                    else{
                                            writeback = writeback.concat(myLink);
                                    }
                                    //out.println("link: "+ myLink + "<br>");
                            }// else if((i+1) >= selLink.length)
                    }// for(i=0; i<selLink.length; i++)
            }// if(selLink.length > 8)
            if((linkerrFlag == 1)||(errFlag == 1)){
                    alert('Link ID error');
            }
            else{
                    document.RouteLinkFrm.RouteLinkID.value = writeback;			
                    //document.RouteLinkFrm.action = "http://10.66.8.168/stmgis/highlightLinks.jsp";
                    //document.RouteLinkFrm.target = "STMFrame";
                    document.RouteLinkFrm.submit();
                    //document.write("writeback: " + writeback + "<br>");
            }
    }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        <%
            String accLevel = (sessionUtil.getUser() != null && sessionUtil.getUser().getAccessLevel() != null) ? sessionUtil.getUser().getAccessLevel().toString() : "";

        %>


        <div align="center">

            <div align="center" style="width: 300; margin-top: 2%">
            
                <p><b><font face="Bookman Old Style" size="2" color="#000000">TEWG REPORT LIST<br><br>Arterial Road Network Performance Analysis</font></b></p><br>

                <form name="RouteLinkFrm" method="POST" action="<%=EMASDir%>RepGenEMASPlanning.jsp?Sel=2">
                <table>
                <tr>
                    <td height="30" width="40%"><b><font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;Start
                    Date</font></b></td>
                        <td height="30" width="60%">&nbsp;
                            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''"
                                onFocus="if(this.value == this.defaultValue) this.value = ''">
                    </td>
                </tr>
                <tr>
                    <td height="30" width="40%"><b><font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;End
                    Date</font></b></td>
                        <td height="30" width="60%">&nbsp;
                            <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''"
                                onFocus="if(this.value == this.defaultValue) this.value = ''">

                    </td>
                </tr>
                <tr>
                    <td height="30" width="40%"><b><font face="Bookman Old Style" color="#2e4057" size="2">&nbsp;Capacity
                    </font></b></td>
                        <td height="30" width="60%">&nbsp;&nbsp;<input type="text" name="SelCapacity" size="10" ></td>
                </tr>
                <tr>
                    <td height="30" width="40%" >
                        <font face="Bookman Old Style" color="#2e4057" size="2">&nbsp;<b>Interval</b></font>
                    </td>
                    <td height="30" width="60%">&nbsp;
                                <input type="radio" value="15" name="Interval"><font face="Bookman Old Style" color="#2e4057" size="2">15min&nbsp;</font>
                                <input type="radio" value="30" checked name="Interval"><font face="Bookman Old Style" color="#2e4057" size="2">30min</font>
                    </td>
                </tr>

                <tr>
                    <td width="300" height="30"><b><font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;LOS
                        Level</font></b>&nbsp;
                    </td>
                    <td align="left">
                        &nbsp;&nbsp;<select size="1" name="SelLOSVer">
                            <%
                                    String filever="";
                                    MYdboBean.setSQLQuery("SELECT DISTINCT VERSION FROM dbo.TEWG_CURVE where SYSTEM='ARTERIAL'");	
                                    try{
                                        MYdboBean.makeConnection();											
                                        if(MYdboBean.checkStatement()){											
                                            if(MYdboBean.RunQuery()){											
                                                while(MYdboBean.getNextRec()){									
                                                    filever = MYdboBean.getStrColumn("VERSION");
                                                    if(!filever.equals("0"))%>
                                                            <option value="<%=filever%>"><%=filever%></option>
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
                    </tr>

                </table>

                <br><b><font face="Bookman Old Style" color="#2e4057" size="2" >Links</font></b><br>
                        <%
                            out.println("<textarea rows=10 name=RouteLinkID cols=30>");
                            out.println("</textarea>");
                        %>

                        <br><br>
                        <input type="button" id="jButton" value="View Link" name="B1" onclick="javascript:sendlinks()" ;>&nbsp;&nbsp;
                        <input type="button" id="jButton2" value="Submit" name="B1" onClick="javascript: return validateForm(RouteLinkFrm);">
                </form>

            </div>
                    
        </div>
                    
    </body>

</html>

