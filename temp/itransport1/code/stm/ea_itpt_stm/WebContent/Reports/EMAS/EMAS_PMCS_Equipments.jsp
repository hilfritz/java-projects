<%-- 
    Document    : EMAS_PMCS_Equipments.jsp
    Created     : Nov 5, 2012, 10:09 AM

    History     : 

    Date           User        Comments
    05.11.2012      HT          Initialization
    02.01.2013      HT          Changes:
                                    * Change the equipment type 
                                        query from GIS DB to OPE DB
                                    * Change word Lightning to Lighting
                                    * Change the equipment id query
                                    * Change the title to "CTE Tunnel PMCS Equipments"
--%>

<%@ include file="../../websession.jsp"%>

<%!
    String[] lstSystem = {"Air Conditioning System", "Communication System", 
                            "Door and Staircase System", "Drainage System",
                            "Lighting System", "PLC System", 
                            "Power Control System", "Ventilation System"};
                            /* Removed "Fire Protection System" and "Network Management System"*/
    
    String[] lstAbSystem = {"ACS", "CS", "DSS", "DS", "LS", "PLCS", 
                            "PCS", "VS"};
                           /* Removed "FPS" and "NMS" */
    
    String[] dbSystem = {"V_PMCS_EQUIP_ACS",
                         "V_PMCS_EQUIP_CS", "V_PMCS_EQUIP_DSS", "V_PMCS_EQUIP_DS",
                         "V_PMCS_EQUIP_LS", "V_PMCS_EQUIP_PLCS", "V_PMCS_EQUIP_PCS",
                         "V_PMCS_EQUIP_VS"};
                         /* Removed "V_PMCS_EQUIP_FIRE" and "V_PMCS_EQUIP_NMS" */
    
%>
<%
    int cntEquip = 0, cntEquipType = 0;
    boolean isSameEquipName = false, isSameEquipType = false;
    String[] lstEquipment = new String[300];
    String[] lstEquipmentType = new String[20];
    String Attrib = "", getDB = "", sqlString = "", getInitEquipID = "";

    String getSysType = request.getParameter("SysType");
    String equipType = request.getParameter("EquipName");
    String dateboxA = request.getParameter("datebox1");
    String dateboxB = request.getParameter("datebox2");
    String HrA = request.getParameter("StartHr");
    String HrB = request.getParameter("EndHr");
    String MiA = request.getParameter("StartMi");
    String MiB = request.getParameter("EndMi");
%>
                            <html>

    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <title>Expressway - PMCS Equipment</title>
    </head>

    <%@ include file="../../webspecifics.jsp"%>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
    
    <script language="javascript">
        function validateForm(form,button)
        {
            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();
            var getEquipIds = form.selosid;
            var getEquipAttrib = form.attribid;
            
            var setEquipID = ""; 
            var setEquipAttribute = "";

            for(var x=0; x<getEquipIds.length; x++){
                if(setEquipID == ""){
                    setEquipID = getEquipIds[0].value;
                }else{
                    setEquipID = setEquipID + "," + getEquipIds[x].value;
                }
            }
            
            document.EmasPMCSEquipFrm.SetEquipID.value = "'"+setEquipID+"'";

            for(var x=0; x<getEquipAttrib.length; x++){
                if(setEquipAttribute == ""){
                    setEquipAttribute = getEquipAttrib[0].value;
                }else{
                    setEquipAttribute = setEquipAttribute + "," + getEquipAttrib[x].value;
                }
            }
            
            document.EmasPMCSEquipFrm.SetEquipAttributes.value = "'"+setEquipAttribute+"'";
            
            if(form.selosid.length < 1){
                alert("Please select equipment ID");
                return false;
            }
            
            if(form.attribid.length < 1){
                alert("Please select attributes");
                return false;
            }

            if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
            {
                alert("Start date error: Please select a date and time");
                form.datebox1.focus();
                return false;
            }
            
            if (form.datebox2.value == "" || form.datebox2.value == "dd/mm/yyyy")
            {
                alert("End date error: Please select a date and time");
                form.datebox2.focus();
                return false;
            }
            
            disableButtonForDownload(button);
            
            splitDt1 = form.datebox1.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.EmasPMCSEquipFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;
        }
        
        function reloadSysType(SystemType,EquipmentName,datebox1,StartHr,StartMi,datebox2,EndHr,EndMi){
            document.location = "<%=EMASDir%>EMAS_PMCS_Equipments.jsp<%= paramStr %>&SysType="+SystemType+"&EquipName="
                                +EquipmentName+"&datebox1="+datebox1+"&StartHr="+StartHr+"&StartMi="+StartMi+"&datebox2="+datebox2+"&EndHr="+EndHr+"&EndMi="+EndMi;
        }
        
        function reloadEquip(SystemType,EquipmentName,datebox1,StartHr,StartMi,datebox2,EndHr,EndMi){
            document.location = "<%=EMASDir%>EMAS_PMCS_Equipments.jsp<%= paramStr %>&SysType="+SystemType+"&EquipName="
                                +EquipmentName+"&datebox1="+datebox1+"&StartHr="+StartHr+"&StartMi="+StartMi+"&datebox2="+datebox2+"&EndHr="+EndHr+"&EndMi="+EndMi;
        }
        
        
        function assignSystemType(){
            if(("<%=getSysType%>"!="")&&("<%=getSysType%>"!=null )&&("<%=getSysType%>"!="null")){
                document.EmasPMCSEquipFrm.SysType.value = "<%=getSysType%>";
            }else{
                document.getElementById('SysType').selectedIndex = 0;
            }
        }
        
        function assignEquipmentType(){

            if(("<%=getSysType%>"!="")&&("<%=getSysType%>"!=null )&&("<%=getSysType%>"!="null")){
                document.EmasPMCSEquipFrm.SysType.value = "<%=getSysType%>";
            }else{
                document.getElementById('SysType').selectedIndex = 0;
            }

            if(("<%=equipType%>"!="")&&("<%=equipType%>"!=null )&&("<%=equipType%>"!="null")){
                for(var x=0; x<document.getElementById('EquipName').length; x++){
                    if (document.getElementById('EquipName')[x].value == "<%=equipType%>"){
                        document.getElementById('EquipName').selectedIndex = x;
                        break;
                    }else{
                        document.getElementById('EquipName').selectedIndex = 0;
                    }
                }
            }
        }
        
        function assignDateTime(){
            if(("<%=dateboxA%>"!="")&&("<%=dateboxA%>"!=null )&&("<%=dateboxA%>"!="null")){
                document.EmasPMCSEquipFrm.datebox1.value = "<%=dateboxA%>";
            }else{
                document.EmasPMCSEquipFrm.datebox1.value = "dd/mm/yyyy";
            }
            
            if(("<%=dateboxB%>"!="")&&("<%=dateboxB%>"!=null )&&("<%=dateboxB%>"!="null")){
                document.EmasPMCSEquipFrm.datebox2.value = "<%=dateboxB%>";
            }else{
                document.EmasPMCSEquipFrm.datebox2.value = "dd/mm/yyyy";
            }
            
            if(("<%=HrA%>"!="")&&("<%=HrA%>"!=null )&&("<%=HrA%>"!="null")){
                document.EmasPMCSEquipFrm.StartHr.value = "<%=HrA%>";
            }else{
                document.getElementById('StartHr').selectedIndex = 0;
            }
            
            if(("<%=HrB%>"!="")&&("<%=HrB%>"!=null )&&("<%=HrB%>"!="null")){
                document.EmasPMCSEquipFrm.EndHr.value = "<%=HrB%>";
            }else{
                document.getElementById('EndHr').selectedIndex = 0;
            }
            
            if(("<%=MiA%>"!="")&&("<%=MiA%>"!=null )&&("<%=MiA%>"!="null")){
                document.EmasPMCSEquipFrm.StartMi.value = "<%=MiA%>";
            }else{
                document.getElementById('StartMi').selectedIndex = 0;
            }
            
            if(("<%=MiB%>"!="")&&("<%=MiB%>"!=null )&&("<%=MiB%>"!="null")){
                document.EmasPMCSEquipFrm.EndMi.value = "<%=MiB%>";
            }else{
                document.getElementById('EndMi').selectedIndex = 0;
            }
            
        }
        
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

        function onSubmitAdd(formA, formB){
                var selLength = formA.length;
                var selectedText = new Array();
                var selectedValues = new Array();
                var selectedCount = 0;

                var i;

                // Find the selected Options in reverse order
                // and delete them from the 'from' Select.
                for(i=selLength-1; i>=0; i--)
                {
                        if(formA.options[i].selected)
                        {
                            selectedText[selectedCount] = formA.options[i].text;
                            selectedValues[selectedCount] = formA.options[i].value;
                            deleteOption(formA, i);
                            selectedCount++;
                        }
                }

                // Add the selected text/values in reverse order.
                // This will add the Options to the 'to' Select
                // in the same order as they were in the 'from' Select.
                for(i=selectedCount-1; i>=0; i--)
                {
                        addOption(formB, selectedText[i], selectedValues[i]);
                }
        }

        function onSubmitRemove(formA, formB){
                var selLength = formB.length;
                var selectedText = new Array();
                var selectedValues = new Array();
                var selectedCount = 0;

                var i;

                // Find the selected Options in reverse order
                // and delete them from the 'from' Select.
                for(i=selLength-1; i>=0; i--)
                {
                        if(formB.options[i].selected)
                        {
                                selectedText[selectedCount] = formB.options[i].text;
                                selectedValues[selectedCount] = formB.options[i].value;
                                deleteOption(formB, i);
                                selectedCount++;
                        }
                }

                // Add the selected text/values in reverse order.
                // This will add the Options to the 'to' Select
                // in the same order as they were in the 'from' Select.
                for(i=selectedCount-1; i>=0; i--)
                {
                        addOption(formA, selectedText[i], selectedValues[i]);
                }
        }

        function selectAll(formA, formB) {
                var result=true;	
                var totlen = formB.length;

                for(i=totlen-1; i>=0; i--)
                {
                        formB.options[i].selected=true;
                }
                if (result)
                {
                        document.EmasPMCSEquipFrm.submit();
                }	
                return result;

        }
    </script>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            <p><b><font color="#000000" size="3" face="Arial">CTE Tunnel PMCS Equipments</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a System.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select an Equipment Type.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select an Equipment ID/Equipment ID's.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select an Attribute/Attribute's.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select start and end date.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select start and end time.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            
            <form name="EmasPMCSEquipFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=28" onsubmit="return validateForm()" target="_self">

                <table border="1" cellpadding="0" cellspacing="0" width="55%" style="border-style:1px GRAY">
                    <tr>
                        <td width="100%" height="30" colspan="3">
                            <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>System&nbsp;</b>&nbsp;
                                <select size="1" id="SysType" name="SysType" onchange="javascript:reloadSysType(SysType.value,EquipName.value,datebox1.value,StartHr.value,StartMi.value,datebox2.value,EndHr.value,EndMi.value);"> 
                                    <%
                                        for (int x=0; x < lstAbSystem.length; x++){
                                            if(x==0){
                                    %>
                                                <option value="<%=lstSystem[x]%>" selected><%=lstSystem[x]%></option>
                                    <%      }else{%>    
                                                <option value="<%=lstSystem[x]%>"><%=lstSystem[x]%></option>
                                    <%}}%>
                                </select>
                            </p>
                        </td>
                    </tr>
                                
                    <script>assignSystemType()</script>
            
                    <tr>
                        <td align="center" colspan="3"><b><font face="Bookman Old Style" size="2" color="#2e4057">Equipment Type</font></b>
                            <select size="1" id="EquipName" name="EquipName" onchange="javascript:reloadEquip(SysType.value,EquipName.value,datebox1.value,StartHr.value,StartMi.value,datebox2.value,EndHr.value,EndMi.value);">
                            <%
                                getDB = request.getParameter("SysType");
                                
                                if (getDB == null || getDB == ""){
                                    sqlString = "SELECT CLASS_ID AS EQT_TYPE, DESCRIPTION AS EQT_DESC FROM EMAS_PMCS_CLASS_DESC WHERE CLASS_ID IN ('air', 'rtp')";
                                }else if (getDB.equals("Air Conditioning System")){
                                    sqlString = "SELECT CLASS_ID AS EQT_TYPE, DESCRIPTION AS EQT_DESC FROM EMAS_PMCS_CLASS_DESC WHERE CLASS_ID IN ('air', 'rtp')";
                                }else if (getDB.equals("Communication System")){
                                    sqlString = "SELECT CLASS_ID AS EQT_TYPE, DESCRIPTION AS EQT_DESC FROM EMAS_PMCS_CLASS_DESC WHERE CLASS_ID IN ('pav', 'com', 'pet', 'pew', 'cup', 'lsc')";
                                }else if (getDB.equals("Door and Staircase System")){
                                    sqlString = "SELECT CLASS_ID AS EQT_TYPE, DESCRIPTION AS EQT_DESC FROM EMAS_PMCS_CLASS_DESC WHERE CLASS_ID IN ('fct', 'pfa', 'sta', 'pdo', 'bre', 'nfa', 'vdo')";
                                }else if (getDB.equals("Drainage System")){
                                    sqlString = "SELECT CLASS_ID AS EQT_TYPE, DESCRIPTION AS EQT_DESC FROM EMAS_PMCS_CLASS_DESC WHERE CLASS_ID IN ('dwp', 'dws', 'tmp', 'tms', 'clp', 'cls')";
                                }else if (getDB.equals("Lighting System")){
                                    sqlString = "SELECT CLASS_ID AS EQT_TYPE, DESCRIPTION AS EQT_DESC FROM EMAS_PMCS_CLASS_DESC WHERE CLASS_ID IN ('lsw', 'pho', 'lln', 'blg', 'lls', 'lpa')";
                                }else if (getDB.equals("PLC System")){
                                    sqlString = "SELECT CLASS_ID AS EQT_TYPE, DESCRIPTION AS EQT_DESC FROM EMAS_PMCS_CLASS_DESC WHERE CLASS_ID IN ('nio', 'bio', 'tio', 'pcc')";
                                }else if (getDB.equals("Power Control System")){
                                    sqlString = "SELECT CLASS_ID AS EQT_TYPE, DESCRIPTION AS EQT_DESC FROM EMAS_PMCS_CLASS_DESC WHERE CLASS_ID IN ('ann','ats','bcp','cas','dcp','epi','epo','epu','gen','hic','hio','hip','hiv','hvb','hvf','hvo','hvp','ilf','lmi','lmo','mts','umb','unb','ups','upv')";
                                }else if (getDB.equals("Ventilation System")){
                                    sqlString = "SELECT CLASS_ID AS EQT_TYPE, DESCRIPTION AS EQT_DESC FROM EMAS_PMCS_CLASS_DESC WHERE CLASS_ID IN ('ane','coe','cot','vis', 'fpp', 'fpe', 'jfa', 'tsf')";
                                }
                                
                                
                                MYdboBean.setSQLQuery(sqlString);

                                try{
                                    MYdboBean.makeConnection();	// connect

                                    if(MYdboBean.checkStatement()){	// create stmt

                                        if(MYdboBean.RunQuery()){ // exe. query, get rs

                                            while(MYdboBean.getNextRec()){	 // while get net rec
                                                lstEquipmentType[cntEquipType] = MYdboBean.getStrColumn("EQT_TYPE");
                                                cntEquipType++;
                            %>
                                                    <option value="<%=MYdboBean.getStrColumn("EQT_TYPE")%>" >
                                                        <%=MYdboBean.getStrColumn("EQT_TYPE")%> - <%=MYdboBean.getStrColumn("EQT_DESC")%>
                                                    </option>                                        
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
                    
                    <script>assignEquipmentType()</script>
                    
                    <tr>
                        <td width= "20%" align="right" style="border-right: none">
                            <font size="2" face="Bookman Old Style" color="#2e4057"><b>PMCS Equipments</b><br>
                            <select name="EquipId" id="EquipId" multiple style="width:150px;height:60px" ondblclick="javascript: return onSubmitAdd(document.EmasPMCSEquipFrm.EquipId,document.EmasPMCSEquipFrm.selosid);"> 
                            <%
                                
                                if (equipType == null || equipType == "" || equipType == "null"){
                                    sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('air')";
                                }else {
                                    
                                    for(int a=0; a<lstEquipmentType.length; a++){
                                        if(equipType.equals(lstEquipmentType[a])){

                                            if (getDB.equals("Air Conditioning System")){
                                                sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ equipType +"')";
                                            }else if (getDB.equals("Communication System")){
                                                sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ equipType +"')";
                                            }else if (getDB.equals("Door and Staircase System")){
                                                sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ equipType +"')";
                                            }else if (getDB.equals("Drainage System")){
                                                sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ equipType +"')";
                                            }else if (getDB.equals("Lighting System")){
                                                sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ equipType +"')";
                                            }else if (getDB.equals("PLC System")){
                                                sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ equipType +"')";
                                            }else if (getDB.equals("Power Control System")){
                                                sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ equipType +"')";
                                            }else if (getDB.equals("Ventilation System")){
                                                sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ equipType +"')";
                                            }
                                            
                                            isSameEquipType = true;
                                            break;
                                        }
                                    }
                                    
                                    if (isSameEquipType == false){

                                        if (getDB.equals("Air Conditioning System")){
                                            sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ lstEquipmentType[0] +"')";
                                        }else if (getDB.equals("Communication System")){
                                            sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ lstEquipmentType[0] +"')";
                                        }else if (getDB.equals("Door and Staircase System")){
                                            sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ lstEquipmentType[0] +"')";
                                        }else if (getDB.equals("Drainage System")){
                                            sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ lstEquipmentType[0] +"')";
                                        }else if (getDB.equals("Lighting System")){
                                            sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ lstEquipmentType[0] +"')";
                                        }else if (getDB.equals("PLC System")){
                                            sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ lstEquipmentType[0] +"')";
                                        }else if (getDB.equals("Power Control System")){
                                            sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ lstEquipmentType[0] +"')";
                                        }else if (getDB.equals("Ventilation System")){
                                            sqlString = "SELECT EQUIP_ID AS EQT_ID FROM EMAS_PMCS_CLASS_EQUIP WHERE CLASS_ID IN ('"+ lstEquipmentType[0] +"')";
                                        }
                                        
                                    }else{
                                        isSameEquipType = false;
                                    }
                                    


                                }

                                MYdboBean.setSQLQuery(sqlString);

                                try{
                                    MYdboBean.makeConnection();	// connect

                                    if(MYdboBean.checkStatement()){	// create stmt

                                        if(MYdboBean.RunQuery()){ // exe. query, get rs

                                            while(MYdboBean.getNextRec()){	 // while get net rec
                                                lstEquipment[cntEquip] = MYdboBean.getStrColumn("EQT_ID");
                                                cntEquip++;
                            %>
                                                    <option value="<%=MYdboBean.getStrColumn("EQT_ID")%>" >
                                                        <%=MYdboBean.getStrColumn("EQT_ID")%>
                                                    </option>                                        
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

                        <td width= "3%" align="center" style="border-left: none; border-right: none">
                                <input type="button" id="jButton" style="font-size: 6pt" value=">>" 
                                name="selb1" onClick="javascript: return onSubmitAdd(document.EmasPMCSEquipFrm.EquipId,document.EmasPMCSEquipFrm.selosid);"><br>
                                <input type="button" id="jButton2" style="font-size: 6pt" value="<<" 
                                name="selb2" onClick="javascript: return onSubmitRemove(document.EmasPMCSEquipFrm.EquipId,document.EmasPMCSEquipFrm.selosid);">
                        </td>
                        <td width="20%" align="left" style="border-left: none">
                            <font size="2" face="Bookman Old Style" color="#2e4057"><b>Selected Equipments</b><br>
                            <select name="selosid" multiple style="width:150px;height:60px" ondblclick="javascript: return onSubmitRemove(document.EmasPMCSEquipFrm.EquipId,document.EmasPMCSEquipFrm.selosid);"> 
                            </select>
                        </td>
                    </tr>

                    <tr>
                        <td width= "20%" align="right" style="border-right: none">
                            <font size="2" face="Bookman Old Style" color="#2e4057"><b>Equipment Attributes</b><br>
                                <select name="Attributes" id="Attributes" multiple style="width:150px;height:60px" ondblclick="javascript: return onSubmitAdd(document.EmasPMCSEquipFrm.Attributes,document.EmasPMCSEquipFrm.attribid);"> 
                            <%

   
                                if (equipType == null || equipType == "" || equipType == "null"){
                                    sqlString = "SELECT DISTINCT ATTR FROM EMAS_PMCS_CLASS_ATTR WHERE CLASS_ID IN ('air') ORDER BY ATTR ASC";
                                }else {
                                    for(int a=0; a<lstEquipment.length; a++){
                                        if(equipType.equals(lstEquipment[a])){
                                            sqlString = "SELECT DISTINCT ATTR FROM EMAS_PMCS_CLASS_ATTR_ST WHERE CLASS_ID IN ('"+ equipType.substring(2,5) +"') ORDER BY ATTR ASC";
                                            isSameEquipName = true;
                                            break;
                                        }
                                    }
                                    
                                    if (isSameEquipName == false){
                                        sqlString = "SELECT DISTINCT ATTR FROM EMAS_PMCS_CLASS_ATTR_ST WHERE CLASS_ID IN ('"+ lstEquipment[0].substring(2,5) +"') ORDER BY ATTR ASC";
                                    }else{
                                        isSameEquipName = false;
                                    }
                                        
                                }
                                
                                MYdboBean.setSQLQuery(sqlString);

                                try{
                                    MYdboBean.makeConnection();	// connect

                                    if(MYdboBean.checkStatement()){	// create stmt

                                        if(MYdboBean.RunQuery()){ // exe. query, get rs

                                            while(MYdboBean.getNextRec()){	 // while get net rec
                            %>
                                                <option value="<%=MYdboBean.getStrColumn("ATTR")%>" >
                                                    <%=MYdboBean.getStrColumn("ATTR")%>
                                                </option>                                        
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
                        <td width= "3%" align="center" style="border-left: none; border-right: none">
                                <input type="button" id="jButton3" style="font-size: 6pt" value=">>" 
                                name="selb1" onClick="javascript: return onSubmitAdd(document.EmasPMCSEquipFrm.Attributes,document.EmasPMCSEquipFrm.attribid);"><br>
                                <input type="button" id="jButton4" style="font-size: 6pt" value="<<" 
                                name="selb2" onClick="javascript: return onSubmitRemove(document.EmasPMCSEquipFrm.Attributes,document.EmasPMCSEquipFrm.attribid);">
                        </td>
                        <td width="20%" align="left" style="border-left: none">
                            <font size="2" face="Bookman Old Style" color="#2e4057"><b>Selected Attributes</b><br>
                            <select name="attribid" multiple style="width:150px;height:60px" ondblclick="javascript: return onSubmitRemove(document.EmasPMCSEquipFrm.Attributes,document.EmasPMCSEquipFrm.attribid);"> 
                            </select>
                        </td>
                    </tr>
                    
                    <tr>
                        <td width="100%" height="30" colspan="3" align="center" >                          
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Date&nbsp;</b></font><input type="text" 
                            name="datebox1" size="10" maxlength="10" id="jDatepicker" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"><b>
                        <font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;Hour&nbsp;</font></b><select size="1" name="StartHr">
                        <%
                            int i;
                            String hr="", mi="";
                            
                            for(i=0; i<24; i++){
                                hr = "";
                                if(i < 10)	hr = "0";
                                hr = hr.concat("" + i);

                                if(i==0){
                        %>
                                    <option value="<%=hr%>" selected><%=hr%></option>
                        <%	
                                } else {

                        %>
                                    <option value="<%=hr%>"><%=hr%></option>
                        <%			
                                }
                            }
                        %>
                            </select><font face="Bookman Old Style" size="2" color="#2e4057"><b>&nbsp;&nbsp;&nbsp;Minute&nbsp;&nbsp;</b></font><select size="1" name="StartMi">
                        <%
                            for(i=0; i<60; i++){
                                mi = "";
                                if(i < 10)mi = "0";
                                mi = mi.concat("" + i);
                                if(i==0){
                        %>
                                    <option value="<%=mi%>" selected><%=mi%></option>
                        <%	
                                } else {
                        %>
                                    <option value="<%=mi%>"><%=mi%></option>
                        <%	
                                }
                            }
                        %>
                            </select>
                        </td>
                    </tr>
                    <tr>
                        <td width="100%" height="30" colspan="3" align="center">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date&nbsp;&nbsp;</b></font>&nbsp;<input type="text" 
                        name="datebox2" size="10" maxlength="10" id="jDatepicker2" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>&nbsp;Hour&nbsp;</b></font><select size="1" name="EndHr">
                        <%
                            for(i=0; i<24; i++){
                            hr = "";
                            if(i < 10)	hr = "0";
                            hr = hr.concat("" + i);
                                if(i==0){
                        %>
                                    <option value="<%=hr%>" selected><%=hr%></option>
                        <%	
                                } else {
                        %>
                                    <option value="<%=hr%>"><%=hr%></option>
                        <%			
                                }
                            }
                        %>
                            </select> <font face="Bookman Old Style" size="2" color="#2e4057"><b>&nbsp;&nbsp;Minute&nbsp;</b></font><select size="1" name="EndMi">
                        <%
                            for(i=1; i<60; i++){
                                mi = "";
                                if(i < 10)mi = "0";
                                mi = mi.concat("" + i);
                                if(i==0){
                        %>
                                    <option value="<%=mi%>" selected><%=mi%></option>
                        <%	
                                } else {
                        %>
                                    <option value="<%=mi%>"><%=mi%></option>
                        <%	
                                }
                            }
                        %>
                            </select>
                        </td>
                    </tr>
                    <script>assignDateTime()</script>
                    <tr>
                        <td width="100%" height="30" colspan="3">
                            <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Format:&nbsp;</b>
                                &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
                                </p>
                        </td>
                    </tr>
                </table>
				<input type="hidden" name="token" value="">
                <input type="hidden" name="SetKey" value="">
                <input type="hidden" name="SetEquipID" value="">
                <input type="hidden" name="SetEquipAttributes" value="">
                <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">
                

            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton5" tabindex="3" onClick="javascript: return validateForm(EmasPMCSEquipFrm,this.id);">
            </p>
            
            </div>

        </div>

    </body>

</html>                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                