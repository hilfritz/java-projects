
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-005", rptType, true))
     return;
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety - Arterial Road Counting Station Report</title>
        <%@ include file="../webaddress.jsp"%> 
        <link type="text/css" href="../css/jspPages.css" rel="Stylesheet"/>
    </head>

        <script language="javascript">
        function popDisable(){
                alert('Please use the date icon to select a date');
                //document.location = "<%=D00003rs%>RDSEU701_ArtRdCfg.jsp";
        }
       
        
        function validateForm()
        {
            if (document.getElementById('rdBtn1').checked == true){
                
                if (!validateDate(document.CtStnArdRdFrm1.datebox1.value))
                {
                    alert("Error: Please select a date in dd/mm/yyyy format");
                    document.CtStnArdRdFrm1.datebox1.focus();
                    return false;
                }

                document.CtStnArdRdFrm1.submit();

            }else if (document.getElementById('rdBtn2').checked == true){
                
                if (((document.CtStnArdRdFrm2.datebox2.value == "dd/mm/yyyy") && (document.CtStnArdRdFrm2.datebox3.value == "dd/mm/yyyy")) 
                    || ((document.CtStnArdRdFrm2.datebox2.value == "") && (document.CtStnArdRdFrm2.datebox3.value == ""))){
                    
                }else{
                    if (validateDate(document.CtStnArdRdFrm2.datebox2.value) == false){
                        alert('Error: Please select a start date in dd/mm/yyyy format.');
                        return false;
                    }else if (validateDate(document.CtStnArdRdFrm2.datebox3.value) == false){
                        alert('Error: Please select a end date in dd/mm/yyyy format.');
                        return false;
                    }
                }
                
               document.CtStnArdRdFrm2.submit();

            }else if (document.getElementById('rdBtn3').checked == true){

                if (((document.CtStnArdRdFrm3.datebox4.value == "dd/mm/yyyy") && (document.CtStnArdRdFrm3.datebox5.value == "dd/mm/yyyy")) 
                    || ((document.CtStnArdRdFrm3.datebox4.value == "") && (document.CtStnArdRdFrm3.datebox5.value == ""))){
                    
                }else{
                    if (validateDate(document.CtStnArdRdFrm3.datebox4.value) == false){
                        alert('Error: Please select a start date in dd/mm/yyyy format.');
                        document.CtStnArdRdFrm2.datebox4.focus();
                        return false;
                    }else if (validateDate(document.CtStnArdRdFrm3.datebox5.value) == false){
                        alert('Error: Please select a end date in dd/mm/yyyy format.');
                        document.CtStnArdRdFrm2.datebox5.focus();
                        return false;
                    }
                }

                document.CtStnArdRdFrm3.submit();

            }

            return true;
        }

        </script>


    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
    </jsp:useBean>


    <body>
        <div id="head1" align="center">
            <br>
            <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Arterial Road Counting Station Report</font></b></p>

            <br>
            <table border="0" cellpadding="0" cellspacing="0" >

            <tr>

                <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Choose any of the 3 option: Date / Location / Site Id.</li></font>
                        <ul>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Note: For option 2 and 3, insert Site Id / Location or choose from the dates.</li></font>
                        </ul>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to query record.</li></font>
                    </ol>
                </td>

            </tr>

            </table>

            <br>
        </div>

        <div>
        <center>
        <table border="1" cellpadding="0" cellspacing="0" width="1000" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">
        <tr>
            <td width="100%" height="20" align="center" colspan="4">
            <b><font face="Bookman Old Style" size="2" color="#2e4057">Select Option</font></b>
            </td>
        </tr>

        <tr>
            <td width="13%" bgcolor="#F2F2F2"  height="30"><b>
            <font face="Bookman Old Style" size="2" color="#2e4057">
            <input type="radio" value="1" name="rdBtn" id="rdBtn1" checked="checked">&nbsp;Site Date</font>
            </b></td>
            <form name="CtStnArdRdFrm1" method="POST" action="<%=D00003rs%>RDSEU701_ArtRdCfg_SearchByDate.jsp<%= paramStr %>&SearchBy=Date" target="_self">
            <td width="79%" bgcolor="#F2F2F2" colspan="2"  height="30">&nbsp;
            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
            </td>
            </form>
        </tr>

        <tr>
            <td width="13%" bgcolor="#F2F2F2"  height="30"><b>
            <font face="Bookman Old Style" size="2" color="#2e4057">
            <input type="radio" value="2" name="rdBtn" id="rdBtn2" >&nbsp;Site Location</font>
            </b></td>
            <form name="CtStnArdRdFrm2" method="POST" action="<%=D00003rs%>RDSEU701_ArtRdCfg_SearchByLocSite.jsp<%= paramStr %>&SearchBy=Loc" target="_self">
            <td width="45%" bgcolor="#F2F2F2"  height="30">&nbsp;
            <input type="text" name="SelLoc" size="65"></td>
            <td width="34%" bgcolor="#F2F2F2"  height="30">&nbsp;<b><font face="Bookman Old Style" size="2" color="#2e4057">From</font></b>

            <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                &nbsp;<b><font face="Bookman Old Style" size="2" color="#2e4057">To</font></b>

            <input type="text" id="jDatepicker3" name="datebox3" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                </td>

            </form>
        </tr>

        <tr>
            <td width="13%" bgcolor="#F2F2F2"  height="30"><b>
            <font face="Bookman Old Style" size="2" color="#2e4057">
            <input type="radio" value="3" name="rdBtn" id="rdBtn3" >&nbsp;Site Id</font>
            </b></td>
            <form name="CtStnArdRdFrm3" method="POST" target="_self" action="<%=D00003rs%>RDSEU701_ArtRdCfg_SearchByLocSite.jsp<%= paramStr %>&SearchBy=Site">
            <td width="45%" bgcolor="#F2F2F2"  height="30">&nbsp;
            <input type="text" name="SelSite" size="20"></td>
            <td width="34%" bgcolor="#F2F2F2"  height="30">&nbsp;<b><font face="Bookman Old Style" size="2" color="#2e4057">From</font></b>

            <input type="text" id="jDatepicker4" name="datebox4" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                &nbsp;<b><font face="Bookman Old Style" size="2" color="#2e4057">To</font></b>

            <input type="text" id="jDatepicker5"  name="datebox5" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                </td>

            </form>
        </tr>

        </table>

        <p align="center">
            <input type="button" value="Submit" name="btnSubmit" id="jButton" tabindex="3" onClick="return validateForm();" >
        </p>

    </body>

</html>
