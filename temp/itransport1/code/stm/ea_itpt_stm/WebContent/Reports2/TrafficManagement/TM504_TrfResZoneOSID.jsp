
<%@ include file="../../websession.jsp"%>

<%
   String SelZone = request.getParameter("SelZone");
   String selmpsh = request.getParameter("MPStartHr");
   String selmpsm = request.getParameter("MPStartMi");
   String selmpeh = request.getParameter("MPEndHr");
   String selmpem = request.getParameter("MPEndMi");  
   String selopsh = request.getParameter("OPStartHr");
   String selopsm = request.getParameter("OPStartMi");
   String selopeh = request.getParameter("OPEndHr");
   String selopem = request.getParameter("OPEndMi");
   String selepsh = request.getParameter("EPStartHr");
   String selepsm = request.getParameter("EPStartMi");
   String selepeh = request.getParameter("EPEndHr");
   String selepem = request.getParameter("EPEndMi");
   String selzone1 = request.getParameter("txtzone1");
   String selzone2 = request.getParameter("txtzone2");
   String selzone3 = request.getParameter("txtzone3");
   String selzone4 = request.getParameter("txtzone4");
   String selzone5 = request.getParameter("txtzone5");
%>
<html>
    <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
    <meta name="ProgId" content="FrontPage.Editor.Document">
    <title>Traffic Management - Traffic Restricted Zone Report </title>
    <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>

    <%@ include file = "../../webspecifics2.jsp"%>

    <script language="javascript">
    function addOption(theSel, theText, theValue)
    {
            var newOpt = new Option(theText, theValue);
            var selLength = theSel.length;
            theSel.options[selLength] = newOpt;
    }

    function deleteOption(theSel, theIndex)
    {	
            var selLength = theSel.length;
            if(selLength>0)
            {
                    theSel.options[theIndex] = null;
            }
    }

    function onSubmitAdd(form){
            var selLength = form.avlosid.length;
            var selectedText = new Array();
            var selectedValues = new Array();
            var selectedCount = 0;

            var i;

            // Find the selected Options in reverse order
            // and delete them from the 'from' Select.
            for(i=selLength-1; i>=0; i--)
            {
                    if(form.avlosid.options[i].selected)
                    {
                        selectedText[selectedCount] = form.avlosid.options[i].text;
                        selectedValues[selectedCount] = form.avlosid.options[i].value;
                        deleteOption(form.avlosid, i);
                        selectedCount++;
                    }
            }

            // Add the selected text/values in reverse order.
            // This will add the Options to the 'to' Select
            // in the same order as they were in the 'from' Select.
            for(i=selectedCount-1; i>=0; i--)
            {
                    addOption(form.selosid, selectedText[i], selectedValues[i]);
            }
    }

    function onSubmitRemove(form){
            var selLength = form.selosid.length;
            var selectedText = new Array();
            var selectedValues = new Array();
            var selectedCount = 0;

            var i;

            // Find the selected Options in reverse order
            // and delete them from the 'from' Select.
            for(i=selLength-1; i>=0; i--)
            {
                    if(form.selosid.options[i].selected)
                    {
                            selectedText[selectedCount] = form.selosid.options[i].text;
                            selectedValues[selectedCount] = form.selosid.options[i].value;
                            deleteOption(form.selosid, i);
                            selectedCount++;
                    }
            }

            // Add the selected text/values in reverse order.
            // This will add the Options to the 'to' Select
            // in the same order as they were in the 'from' Select.
            for(i=selectedCount-1; i>=0; i--)
            {
                    addOption(form.avlosid, selectedText[i], selectedValues[i]);
            }
    }

    function selectAll(form) {
            var result=true;	
            var totlen = form.selosid.length;

            for(i=totlen-1; i>=0; i--)
            {
                    form.selosid.options[i].selected=true;
            }
            if (result)
            {
                    form.submit();
            }	
            return result;

    }
    </script>

    </head>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">

                <br>
                <p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Traffic Conditions in the Restricted Zone Report</font></b></p>
                <br>
                <table>
                    <tr>
                        <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select OSID from List of all OSIDs and click &gt;&gt; button to add.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select OSID from List of current zone's OSIDs and click &lt;&lt; button to remove.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                        </ol>
                        </td>
                    </tr>
                </table>
                <br>

                <form name="TrfCondOSIDFrm" method="POST" action="<%=TrafficManagementDir%>TM504_TrfResZoneOSID_Insert.jsp<%= paramStr %>">
                    <table border="1" width="95%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" height="30">
                    <tr>
                            <td width="100%" align="center" height="20">
                            <font size="2" face="Bookman Old Style" color="#2e4057"><b>OSID list Configuration</b></font>
                            </td>
                            </tr>
                            <tr>
                            <td width="100%" align="center" >
                                <table border="0" width="100%">
                                    <tr>
                                        <td width= "40%" align="center">
                                            <font size="2" face="Bookman Old Style" color="#2e4057"><b>List of all OSIDs</b><br>
                                            <select name="avlosid" multiple style="width:450px;height:200px" ondblclick="javascript: return onSubmitAdd(document.TrfCondOSIDFrm);"> 
                                            <%	
                                            MYdboBean.setSQLQuery("SELECT OSTN_ID, OSTN_LOC from ERP_OSTN ORDER BY OSTN_ID");
                                            try{
                                                    MYdboBean.makeConnection();												
                                                    if(MYdboBean.checkStatement()){											
                                                            if(MYdboBean.RunQuery()){											
                                                                    while(MYdboBean.getNextRec()){	
                                                                    %>									
                                                                            <option value="<%=MYdboBean.getStrColumn("OSTN_ID")%>|<%=MYdboBean.getStrColumn("OSTN_LOC")%>"><%=MYdboBean.getStrColumn("OSTN_ID")%> - <%=MYdboBean.getStrColumn("OSTN_LOC")%></option>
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
                                        <td width= "10%" align="center">
                                                <input type="button" id="jButton" style="font-size: 8pt" value="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;>>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" 
                                                name="selb1" onClick="javascript: return onSubmitAdd(document.TrfCondOSIDFrm);"><br><br>
                                                <input type="button" id="jButton2" style="font-size: 8pt" value="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<<&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" 
                                                name="selb2" onClick="javascript: return onSubmitRemove(document.TrfCondOSIDFrm);">
                                        </td>
                                        <td width="40%" align="center">
                                            <font size="2" face="Bookman Old Style" color="#2e4057"><b>List of current zone's OSIDs</b><br>
                                            <select name="selosid" multiple style="width:450px;height:200px" ondblclick="javascript: return onSubmitRemove(document.TrfCondOSIDFrm);"> 
                                            </select>
                                        </td>
                                    </tr>
                                </table>
                            </td>
                        </tr>
                    </table>

                    <p align="center">
                        <input type="button" value="Submit" id="jButton3" tabindex="3" name="B1" onClick="javascript: return selectAll(document.TrfCondOSIDFrm);">
                        <input type="button" value="Return" id="jButton4" tabindex="3" name="B1" onClick="javascript:history.back()">
                    </p>

                <input type="hidden" name="SelZone" value="<%= SelZone %>">
                <input type="hidden" name="selmpsh" value="<%= selmpsh %>">
                <input type="hidden" name="selmpsm" value="<%= selmpsm %>">
                <input type="hidden" name="selmpeh" value="<%= selmpeh %>">
                <input type="hidden" name="selmpem" value="<%= selmpem %>">
                <input type="hidden" name="selopsh" value="<%= selopsh %>">
                <input type="hidden" name="selopsm" value="<%= selopsm %>">
                <input type="hidden" name="selopeh" value="<%= selopeh %>">
                <input type="hidden" name="selopem" value="<%= selopem %>">
                <input type="hidden" name="selepsh" value="<%= selepsh %>">
                <input type="hidden" name="selepsm" value="<%= selepsm %>">
                <input type="hidden" name="selepeh" value="<%= selepeh %>">
                <input type="hidden" name="selepem" value="<%= selepem %>">
                <input type="hidden" name="selzone1" value="<%= selzone1 %>"> 
                <input type="hidden" name="selzone2" value="<%= selzone2 %>"> 
                <input type="hidden" name="selzone3" value="<%= selzone3 %>"> 
                <input type="hidden" name="selzone4" value="<%= selzone4 %>"> 
                <input type="hidden" name="selzone5" value="<%= selzone5 %>"> 
            </form>

        </div>

        </div>

    </body>

</html>

