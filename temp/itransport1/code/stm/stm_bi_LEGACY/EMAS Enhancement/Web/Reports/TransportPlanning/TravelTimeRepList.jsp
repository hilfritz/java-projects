<%-- 
    Document    : TravelTimeRepList.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    31.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<html>

    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Plan - Travel Time </title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics.jsp"%>
    </head>

    <script language="javascript">
        function submitlinks()
        {
            if (document.RouteLinkFrm.datebox1.value == "" || document.RouteLinkFrm.datebox1.value == "dd/mm/yyyy")
            {
                alert("Invalid Date. Please supply date.");
                document.RouteLinkFrm.datebox1.focus();
                return false;
            }

            document.RouteLinkFrm.action = "<%=TransportPlanningDir%>RepGenTransportPlan.jsp?Sel=4";
            document.RouteLinkFrm.target = "_blank";
            document.RouteLinkFrm.submit();
            return true;
        }

        function configLink()
        {
            document.location = "<%=TransportPlanningDir%>TP404_TravelTimeSearchBy.jsp";
        }

        function sendlinks()
        {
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

            if(selLink.length > 8)
            {
                    for(i=0; i<selLink.length; i++)
                    {
                            //chkcomm = selLink.substring(i, i+1);	// looking for comma
                            chkcomm = selLink.charAt(i);
                            //if(chkcomm.equals(",")){
                            if(chkcomm == ',')
                            {
                                    tempstr = selLink.substring(starti, i);
                                    isvalue = parseInt(tempstr);
                                    //document.write("isvalue1:" + isvalue + "<br>");
                                    if((isvalue > 100000000)&&(699999999))
                                    {
                                            vflag = 0;
                                    }
                                    else
                                    {
                                            vflag = 1;
                                    }
                                    if((vflag == 1)||(tempstr.length > 9))
                                    {
                                            if (tempstr.length == 11)
                                                    tempstr1 = tempstr.substring(2, tempstr.length);
                                            else
                                                    tempstr1 = tempstr.substring(1, tempstr.length);

                                            isvalue = parseInt(tempstr1);
                                            //document.write("isvalue2: " + isvalue + "<br>");
                                            if((isvalue > 100000000)&&(999999999))
                                            {
                                                    errFlag = 0;
                                            }
                                            else{
                                                    errFlag = 1;
                                                    //document.write(isvalue+"<br>");
                                            }
                                            myLink = tempstr1;
                                    }
                                    else
                                    {
                                            myLink = tempstr;
                                    }
                                    if(myLink.length != 9)
                                    {
                                            linkerrFlag = 1;
                                            //document.write("length error! link: " + myLink + "length: " + myLink.length  + "<br>");
                                    }
                                    else
                                    {
                                            writeback = writeback.concat(myLink);
                                            writeback = writeback.concat(",");
                                    }
                                    starti = i+1;
                                    //document.write(myLink+"<br>");
                            }
                            else if((i+1) >= selLink.length)
                            {
                                    vflag = 0;
                                    tempstr = selLink.substring(starti, i+1);
                                    if((isvalue > 100000000)&&(699999999))
                                    {
                                            vflag = 0;
                                    }
                                    else
                                    {
                                            vflag = 1;
                                    }
                                    if((vflag == 1)||(tempstr.length > 9))
                                    {
                                            if (tempstr.length == 11){
                                                    tempstr1 = tempstr.substring(2, tempstr.length);
                                            }
                                            else
                                            {
                                                    tempstr1 = tempstr.substring(1, tempstr.length);
                                            }
                                            isvalue = parseInt(tempstr1);
                                            if((isvalue > 100000000)&&(699999999))
                                            {
                                                    //document.write(isvalue+"<br>");
                                                    errFlag = 0;
                                            }
                                            else
                                            {
                                                    errFlag = 1;
                                            }
                                            myLink = tempstr1;
                                    }
                                    else
                                    {
                                            myLink = tempstr;
                                    }
                                    if(myLink.length != 9)
                                    {
                                            linkerrFlag = 1;
                                    }
                                    else
                                    {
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
    
    <body>
        
        <div align="center">

            <div align="center" style="width: 300px;">

            <br><b><font color="#000000" size="3" face="Arial">PLANNING - Travel Time</font></b>
            
            <table>
                <tr>
                    <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Derive desired&nbsp; link ids from GIS map.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Copy selected links id into text box below,&nbsp;<br> link ids are separated by comma.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000""><li>Select a date and time</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                        </ol>
                    </td>
                </tr>
            </table>
            
            <form name="RouteLinkFrm" method="POST" action="RepGenTransportPlan.jsp?Sel=4" target="main" style="margin-left:30px">
                
                <table border="1" width="300" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0">
                <tr>
                    <td height="30" width="100" align="center" ><b><font face="Bookman Old Style" size="2" color="#2e4057">Date</font></b></td>
                    <td height="30" width="200" align="left">
                    <p align="left"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b><input type="text"
                        name="datebox1" id="jDatepicker" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''"
                        onFocus="if(this.value == this.defaultValue) this.value = ''"></b></font></p>
                    </td>
                </tr>
                <tr>
                    <td height="30" width="100" align="center" ><b><font face="Bookman Old Style" size="2" color="#2e4057">Time</font></b></td>
                    <td height="30" width="200" align="left"><font face="Bookman Old Style" size="2" color="#2e4057">
                        <b>&nbsp;<select size="1" name="SelHour">
                        <% 
                            String hr = null;
                            for(int i=0; i<24; i++){
                                hr = "";
                                if(i < 10){
                                    hr = "0";
                                    hr = hr.concat("" + i);
                                    %>
                                        <option selected><%=hr%></option>
                                    <%
                                }else{
					 hr = hr.concat("" + i);
                                    %>
                                        <option><%=hr%></option>
                                    <%
                                }
                            }
                        %>
                    </select>&nbsp;Hr&nbsp;<select size="1" name="SelMinute">
                        <%
                            for(int  i=0; i<60; i=i+5){
                                hr = "";
                                if(i < 10){
                                    hr = "0";
                                    hr = hr.concat("" + i);
                                    %>
                                        <option selected><%=hr%></option>
                                    <%
                                }else{
					 hr = hr.concat("" + i);
                                    %>
                                        <option><%=hr%></option>
                                    <%
                                }
                            }
                        %>

                    </select>&nbsp;Min</b></font></td>
                    
                </tr>
                
                <tr>
                    <td width="300" colspan="2" align="center">
                        <font color="#2e4057" face="Bookman Old Style" size="2"><b>Link IDs: (separated by commas)<br>
                        <textarea rows=10 name=RouteLinkID cols=30></textarea></b></font>
                <br>
                        <!--<input type="button" id="jButton" name="conflink" value="configure" onClick="javascript:configLink();" style="font-family: Arial; font-size: 10pt">-->
                    </td>
                </tr>

                <tr>
                    <td width="300" colspan="2" height="30">
                        <p align="center"><font color="#2e4057"><b><font face="Bookman Old Style" size="2">&nbsp;Report
                        Format:&nbsp;</font></b><br><font face="Bookman Old Style" size="2">&nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; <input type="radio" value="CSV" name="DisplayType">CSV</font>

                        </font>
                        </td>
                    </tr>

                <tr>
                    <td colspan="2" height="30" width="300" align="center">
                    <p align="center"><font face="Arial Black">
                    <input type="button" id="jButton2" value="View" name="B1" onclick="javascript:sendlinks();" style="font-family: Arial; font-size: 8pt">
                    <input type="button" id="jButton3" value="Submit" name="B2" onclick="javascript:return submitlinks();" style="font-family: Arial; font-size: 8pt"></font></td>
                </tr>
                </table>

            </form>
                        
        </div>
                                
        </div>
        
    </body>
    
</html>


