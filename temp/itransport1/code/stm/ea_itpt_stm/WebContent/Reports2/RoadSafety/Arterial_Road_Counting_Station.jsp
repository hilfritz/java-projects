<%-- 
    Document    : Arterial_Road_Counting_Station.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    History     : 

    Date           User             Comments
    23.05.2012      HT          <UI> Modified.
    29.05.2012      HT          <UI> Refactor code for date checking. 
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety - Arterial Road Counting Station Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>

    <%@ include file="../../webspecifics2.jsp"%> 
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <%	
        ArrayList getAllName  = new ArrayList();
        ArrayList getAllNumber  = new ArrayList();

        MYdboBean.setSQLQuery("SELECT Distinct LOCATION FROM TM_SURVEY_CLASS");
        try{
            MYdboBean.makeConnection();												
            if(MYdboBean.checkStatement()){											
                if(MYdboBean.RunQuery()){											
                    while(MYdboBean.getNextRec()){	
                        getAllName.add(MYdboBean.getStrColumn("LOCATION"));
                    }
                }
            }
        }catch(Exception e){
            MYdboBean.takeDown();
            e.printStackTrace();
        }
        MYdboBean.takeDown();	
        
        MYdboBean.setSQLQuery("SELECT Distinct SITE_ID FROM TM_SURVEY_CLASS");
        try{
            MYdboBean.makeConnection();												
            if(MYdboBean.checkStatement()){											
                if(MYdboBean.RunQuery()){											
                    while(MYdboBean.getNextRec()){	
                        getAllNumber.add(MYdboBean.getStrColumn("SITE_ID"));
                    }
                }
            }
        }catch(Exception e){
            MYdboBean.takeDown();
            e.printStackTrace();
        }
        MYdboBean.takeDown();	
    %>
    
    <script type="text/javascript">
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


        $(function() {
            var getAllData = new Array(<%
                for(int x=0; x < getAllNumber.size(); x++){
                    out.print("\""+getAllNumber.get(x) +"\"");
                    if(x+1 < getAllNumber.size()){
                        out.print(",");
                    }
                }
            %>);
            $("#notags").autocomplete({
                minLength : 2,
                source: getAllData
            });
        });


        function validateForm(){
            if (document.getElementById('rdBtn1').checked == true){
                
                if (document.CtStnArdRdFrm1.datebox1.value == "" || document.CtStnArdRdFrm1.datebox1.value == "dd/mm/yyyy"){
                    alert('Invalid Site Date. Please select Date')
                    return false;
                }

                document.CtStnArdRdFrm1.submit();
                
            }else if (document.getElementById('rdBtn2').checked == true){
                                
                if (document.CtStnArdRdFrm2.datebox2.value == "dd/mm/yyyy" && document.CtStnArdRdFrm2.datebox3.value == "dd/mm/yyyy"){
                    document.CtStnArdRdFrm2.submit();  
                    return true;
                }
                
                if ((document.CtStnArdRdFrm2.datebox2.value != "" && document.CtStnArdRdFrm2.datebox3.value == "") 
                    || (document.CtStnArdRdFrm2.datebox2.value == "" && document.CtStnArdRdFrm2.datebox3.value != "")){
                    alert('Invalid Site Location Dates. Please complete the Start and End Date')
                    return false;
                }
                
                if (((document.CtStnArdRdFrm2.datebox2.value != "" || document.CtStnArdRdFrm2.datebox2.value != "dd/mm/yyyy") && document.CtStnArdRdFrm2.datebox3.value == "dd/mm/yyyy") 
                    || (document.CtStnArdRdFrm2.datebox2.value == "dd/mm/yyyy" && (document.CtStnArdRdFrm2.datebox3.value != "" || document.CtStnArdRdFrm2.datebox3.value != "dd/mm/yyyy"))){
                    alert('Invalid Site Location Dates. Please complete the Start and End Date')
                    return false;
                }
                
                document.CtStnArdRdFrm2.submit();
                
            }else if (document.getElementById('rdBtn3').checked == true){
                
                if (document.CtStnArdRdFrm3.datebox4.value == "dd/mm/yyyy" && document.CtStnArdRdFrm3.datebox5.value == "dd/mm/yyyy"){
                    document.CtStnArdRdFrm3.submit();  
                    return true;
                }
                
                if ((document.CtStnArdRdFrm3.datebox4.value != "" && document.CtStnArdRdFrm3.datebox5.value == "") 
                    || (document.CtStnArdRdFrm3.datebox4.value == "" && document.CtStnArdRdFrm3.datebox5.value != "")){
                    alert('Invalid Site ID Dates. Please complete the Start and End Date')
                    return false;
                }
                
                if (((document.CtStnArdRdFrm3.datebox4.value != "" || document.CtStnArdRdFrm3.datebox4.value != "dd/mm/yyyy") && document.CtStnArdRdFrm3.datebox5.value == "dd/mm/yyyy") 
                    || (document.CtStnArdRdFrm3.datebox4.value == "dd/mm/yyyy" && (document.CtStnArdRdFrm3.datebox5.value != "" || document.CtStnArdRdFrm3.datebox5.value != "dd/mm/yyyy"))){
                    alert('Invalid Site Location Dates. Please complete the Start and End Date')
                    return false;
                }
                
                document.CtStnArdRdFrm3.submit();                

            }
        }
    </script>
    
    <body>
        
        <div id="head1" align="center">
            
            <br><p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Arterial Road Counting Station Report</font></b></p><br>

            <table border="0" cellpadding="0" cellspacing="0" >

                <tr>

                    <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Choose any of the 3 option: Date / Location / Site Id.</li></font>
                            <br><ul>
                                <font face="Arial" size="2" color="#000000"><li><b>NOTE: </b> For option 2 and 3, insert Site Id / Location or choose from the dates.</li></font>
                            <br></ul>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to query record.</li></font>
                        </ol>
                    </td>

                </tr>

            </table><br>

            <table border="1" cellpadding="0" cellspacing="0" width="1000" style="border-style:1px ridge #2e4057">
                
                <tr>
                    <td width="100%" height="20" align="center" colspan="4">
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">Select Option</font></b>
                    </td>
                </tr>

                <tr>
                    <td width="13%"  height="30"><b>
                        <font face="Bookman Old Style" size="2" color="#2e4057">
                        <input type="radio" value="1" name="rdBtn" id="rdBtn1" checked="checked">&nbsp;Site Date</font></b>
                    </td>
                    
                    <form name="CtStnArdRdFrm1" method="POST" action="<%=RoadSafetyDir%>Arterial_Road_Counting_Station_Date.jsp?&SearchBy=Date" target="_self">
                        <td width="79%" colspan="2"  height="30">&nbsp;
                            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" 
                                   readonly="readonly" onclick="this.value=''" onFocus="if(this.value == this.defaultValue) this.value = ''">
                        </td>
                    </form>
                </tr>

                <tr> 
                    <td width="13%"  height="30"><b>
                        <font face="Bookman Old Style" size="2" color="#2e4057">
                        <input type="radio" value="2" name="rdBtn" id="rdBtn2" >&nbsp;Site Location</font></b>
                    </td>
                    
                    <form name="CtStnArdRdFrm2" method="POST" action="<%=RoadSafetyDir%>Arterial_Road_Counting_Station_Location.jsp?&SearchBy=Loc" target="_self">
                    
                        <td width="45%"  height="30">&nbsp;
                            <input type="text" name="SelLoc" size="65" id="tags">
                        </td>

                        <td width="34%"  height="30">&nbsp;<b><font face="Bookman Old Style" size="2" color="#2e4057">From</font></b>

                            <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" 
                                   readonly="readonly" onclick="this.value=''" onFocus="if(this.value == this.defaultValue) this.value = ''">

                                &nbsp;<b><font face="Bookman Old Style" size="2" color="#2e4057">To</font></b>

                            <input type="text" id="jDatepicker3" name="datebox3" size="10" maxlength="10" value="dd/mm/yyyy" 
                                   readonly="readonly" onclick="this.value=''" onFocus="if(this.value == this.defaultValue) this.value = ''">

                        </td>

                    </form>
                </tr>

                <tr>
                    <td width="13%"  height="30"><b>
                        <font face="Bookman Old Style" size="2" color="#2e4057">
                        <input type="radio" value="3" name="rdBtn" id="rdBtn3" >&nbsp;Site Id</font></b>
                    </td>
                    
                    <form name="CtStnArdRdFrm3" method="POST" target="_self" action="<%=RoadSafetyDir%>Arterial_Road_Counting_Station_Location.jsp?&SearchBy=Site">
                        
                        <td width="45%"  height="30">&nbsp;
                            <input type="text" name="SelSite" size="20" id="notags">
                        </td>
                        
                        <td width="34%"  height="30">&nbsp;<b><font face="Bookman Old Style" size="2" color="#2e4057">From</font></b>
                            <input type="text" id="jDatepicker4" name="datebox4" size="10" maxlength="10" value="dd/mm/yyyy" 
                                   readonly="readonly" onclick="this.value=''" onFocus="if(this.value == this.defaultValue) this.value = ''">
                                &nbsp;<b><font face="Bookman Old Style" size="2" color="#2e4057">To</font></b>
                            <input type="text" id="jDatepicker5"  name="datebox5" size="10" maxlength="10" value="dd/mm/yyyy" 
                                   readonly="readonly" onclick="this.value=''" onFocus="if(this.value == this.defaultValue) this.value = ''">
                        </td>

                    </form>
                </tr>

            </table>
        
        </div>
                
        <p align="center">
            <input type="button" value="Submit" name="btnSubmit" id="jButton" tabindex="3" onClick="return validateForm();" >
        </p>

    </body>

</html>
