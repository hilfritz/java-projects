
<%@ include file="../../websession.jsp"%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>TRAFFIC MANAGEMENT - Adhoc Survey Manual Count</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics2.jsp"%>
    </head>


    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <%	
        ArrayList getAllName  = new ArrayList();
        ArrayList getAllNumber  = new ArrayList();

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
        
        MYdboBean.setSQLQuery("SELECT DISTINCT ASSIGN_NO FROM TM_MANUAL_COUNT");
        try{
            MYdboBean.makeConnection();												
            if(MYdboBean.checkStatement()){											
                if(MYdboBean.RunQuery()){											
                    while(MYdboBean.getNextRec()){	
                        getAllNumber.add(MYdboBean.getStrColumn("ASSIGN_NO"));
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

        function validateForm()
        {
            if (document.getElementById('rdBtn1').checked == true){
                if (document.ManCountFrm1.datebox1.value == "" || document.ManCountFrm1.datebox1.value == "dd/mm/yyyy")
                {
                        alert("Start date error: Please select a date in dd/mm/yyyy format");
                        document.ManCountFrm1.datebox1.focus();
                        return false;
                }

                document.ManCountFrm1.submit();
            }else if (document.getElementById('rdBtn2').checked == true){
                document.ManCountFrm2.submit();
            }else if (document.getElementById('rdBtn3').checked == true){
                document.ManCountFrm3.submit();
            }

            return true;	
        }
    </script>

    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

                <br>
                <p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Adhoc Survey Manual Count</font></b></p>
                <br>
                <table>
                    <tr>
                        <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select the Survey Date / Assignment Number / Survey Location.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                        </ol>
                        </td>
                    </tr>
                </table>
                <br>


                <table border="1" width="60%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" height="30">

                    <tr>
                            <td width="120" align="left"  height="30">
                                <b><font size="2" face="Bookman Old Style" color="#2e4057">
                                    <input type="radio" id="rdBtn1" value="1" name="SelOpt" checked>Survey Date
                                </font></b>
                            </td>
                            <form name="ManCountFrm1" method="POST" action="<%=TrafficManagementDir%>TM509_SearchBy.jsp<%= paramStr %>&SearchBy=Date" target="_self">
                                <td width="70%" height="30">
                                &nbsp;<input type="text" id="jDatepicker" name="datebox1" size="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"> </td>
                            </form>
                    </tr>
                    <tr>
                            <td width="120" align="left"  height="30">
                                <b><font size="2" face="Bookman Old Style" color="#2e4057">
                                    <input type="radio" id="rdBtn2" value="2" name="SelOpt">Assign. No.
                                </font></b>
                            </td>
                            <form name="ManCountFrm2" method="POST" action="<%=TrafficManagementDir%>TM509_SearchBy.jsp<%= paramStr %>&SearchBy=AssNo" target="_self">
                                <td width="70%" height="30">
                                &nbsp;<input type="text" name="SelAssNo" size="10" id="notags"></td>
                            </form>
                    </tr>
                    <tr>
                            <td width="140" align="left"  height="30">
                                <b><font size="2" face="Bookman Old Style" color="#2e4057">
                                    <input type="radio" id="rdBtn3" value="3" name="SelOpt" width="60">Survey Location
                                </font></b>
                            </td>
                            <form name="ManCountFrm3" method="POST" action="<%=TrafficManagementDir%>TM509_SearchBy.jsp<%= paramStr %>&SearchBy=Loc" target="_self">
                                <td width="70%" height="30">   
                                    &nbsp;<input type="text" name="SelLoc" size="70" id="tags"></td>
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

