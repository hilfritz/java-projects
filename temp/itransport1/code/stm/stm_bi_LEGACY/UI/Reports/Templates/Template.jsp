<%-- 
    Document    : Template.jsp
    Created     : 
    Author      : 
    Description : 
    History     : 
    
    Date           User (initials only)        Comments
                                            Initialization
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        
        <meta name="ProgId" content="FrontPage.Editor.Document">
        
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        
        <!-- Insert Page Title -->
        <title></title>
    </head>

    <%@ include file="../../webspecifics.jsp"%>
    
    <script language="javascript">
        /* Standard template for validating the form */
        function validateForm(form)
        {
            /* Insert code here */

            setDBConn(formName, dateBox);

            form.submit();

            return true;	
        }

        /* This function will set to which DB it will connect */
        function setDBConn(formName, dateBox){

            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();

            splitDt1 = dateBox.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            formName.SetKey.value = setKeyDB(getNewDate, getSetDate);
        }
    </script>

    <body>

        <div align="center">

            <br>
            
            <p>
                <b><font color="#000000" size="3" face="Arial">(Page Title)</font></b>
            </p>
            
            <br>
            
            <table>
                <tr>
                    <!-- Instructions for the user -->
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Instruction 1</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Instruction 2</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Instruction 3</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            
            <br>

            <!-- Insert action page -->
            <form name="tmpCnfgForm" method="POST" action="<%=OtherDir%>TestPage.jsp?" target="_self">
                
                <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">

                    <tr>
                        <td width="100%" height="30" >
                            <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Report Date:&nbsp;</font></b>
                            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" readonly="readonly"
                                value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"
                                onclick="this.value = ''">

                            </p>
                        </td>
                    </tr>

                    <tr>
                        <td width="100%" height="30">
                            <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">
                                &nbsp;<b>Report Format:&nbsp;</b>&nbsp;
                                <input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
                            </p>
                        </td>
                    </tr>

                </table>

                <input type="hidden" name="SetKey" value="">

            </form>

        </div>

        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(tmpCnfgForm);">
        </p>

    </body>

</html>
