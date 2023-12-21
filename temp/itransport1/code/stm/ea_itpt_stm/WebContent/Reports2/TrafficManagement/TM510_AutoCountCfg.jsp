<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>TRAFFIC MANAGEMENT - Automatic Traffic Data Collection Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics2.jsp"%>
    </head>
    

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <%	
        ArrayList getAllName  = new ArrayList();

        MYdboBean.setSQLQuery("SELECT DISTINCT SURVEY_LOC FROM TM_MANUAL_COUNT");
        try{
            MYdboBean.makeConnection();												
            if(MYdboBean.checkStatement()){											
                if(MYdboBean.RunQuery()){											
                    while(MYdboBean.getNextRec()){	
                        getAllName.add(MYdboBean.getStrColumn("SURVEY_LOC"));
                    }
                }
            }
        }catch(Exception e){
            MYdboBean.takeDown();
            e.printStackTrace();
        }
        MYdboBean.takeDown();	
    %>
    
    <script language="javascript">
        $(function() {
           var getAllData = new Array(<%
                for(int x=0; x < getAllName.size(); x++){
                    out.print("\""+getAllName.get(x) +"\"");
                    if(x+1 < getAllName.size()){
                        out.print(",");
                    }
                }
            %>);
           $("#tags").autocomplete({
               minLength : 2,
               source: getAllData
           });
        });
        

    function validateForm()
    {
        if (document.getElementById('rdBtn1').checked == true){
            if (document.AutoCountFrm1.datebox1.value == "" || document.AutoCountFrm1.datebox1.value == "dd/mm/yyyy")
            {
                    alert("Date error: Please select a date in dd/mm/yyyy format");
                    form.datebox1.focus();
                    return false;
            }
            
           document.AutoCountFrm1.submit();
            
        }if (document.getElementById('rdBtn2').checked == true){
            
            if (!(document.AutoCountFrm12.datebox2.value == "" || document.AutoCountFrm12.datebox2.value == "dd/mm/yyyy")){
                if (document.AutoCountFrm12.datebox2.value == "" || document.AutoCountFrm12.datebox2.value == "dd/mm/yyyy")
                {
                    alert("Start date error: Please select a date in dd/mm/yyyy format");
                    document.AutoCountFrm12.datebox2.focus();
                    return false;
                }
            }

            if (!(document.AutoCountFrm12.datebox3.value == "" || document.AutoCountFrm12.datebox3.value == "dd/mm/yyyy")){
                if (document.AutoCountFrm12.datebox3.value == "" || document.AutoCountFrm12.datebox3.value == "dd/mm/yyyy")
                {
                    alert("End date error: Please select a date in dd/mm/yyyy format");
                    document.AutoCountFrm12.datebox3.focus();
                    return false;
                }  
            }
            
            document.AutoCountFrm12.submit();
        }
            
        return true;
    }

    </script>

<body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Automatic Traffic Data Collection</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select the Survey Date - Time / Survey Location.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge #2e4057">

            <tr>
                <td width="120" align="left"  height="30">
                    <b><font size="2" face="Bookman Old Style" color="#2e4057">
                        <input type="radio" id="rdBtn1" value="1" name="SelOpt" checked>Survey Date
                    </font></b>
                </td>
                <form name="AutoCountFrm1" method="POST" action="<%=TrafficManagementDir%>TM510_SearchBy.jsp<%= paramStr %>&SearchBy=Date" target="_self">
                    <td width="650" colspan="2"  height="30">&nbsp;&nbsp;&nbsp;
                        <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" 
                            onFocus="if(this.value == this.defaultValue) this.value = ''">
                    </td>
                </form>
            </tr>
            <tr>
                <td width="150" align="left"  height="30">
                    <b><font size="2" face="Bookman Old Style" color="#2e4057">
                        <input type="radio" id="rdBtn2"  value="2" name="SelOpt">Survey Location
                    </font></b>
                </td>
                <form name="AutoCountFrm12" method="POST" action="<%=TrafficManagementDir%>TM510_SearchBy.jsp<%= paramStr %>&SearchBy=Loc" target="_self">

                    <td width="300"  height="30">&nbsp;&nbsp;&nbsp;   <input type="text" name="SelLoc" size="40" id="tags"></td>

                    <td width="350"  height="30">&nbsp;&nbsp;&nbsp;<b><font size="2" face="Bookman Old Style" color="#2e4057">From</font></b>

                    <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" 
                        onFocus="if(this.value == this.defaultValue) this.value = ''"> 

                            &nbsp;&nbsp;&nbsp;<b><font size="2" face="Bookman Old Style" color="#2e4057">To</font></b>
                    <input type="text" id="jDatepicker3" name="datebox3" size="10" maxlength="10" value="dd/mm/yyyy" 
                        onFocus="if(this.value == this.defaultValue) this.value = ''">

                    </td>

                </form>
            </tr>
            </table>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="validateForm();">
            </p>

        </div>
                
    </div>  
                
</body>

</html>

