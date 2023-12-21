<%-- 
    Document    : EditGroup.jsp
    History     : 

    Date           User        Comments
    17/05/2012      HT         Modified the page
--%>

<%@ include file="websession.jsp"%>

<%
   StatGroupVO statGroupVO = (StatGroupVO) request.getAttribute(StaticConstant.RESULT);

   if (!sessionUtil.checkIsAdministrator(true))
	 return;

   //if (!sessionUtil.hasFunctionAccess(null, "modify group", null, true))
   //	 return;

   List functionTypeList = FunctionTypeCode.sortedList(); 
%>

<html>
    
    <head>
        <meta http-equiv="Pragma" content="No-cache">
        <meta http-equiv="Cache-Control" content="no-cache">
        <meta http-equiv="Expires" content="-1">
        <title>Modify Group</title>
        <link rel="stylesheet" href="css/stat.css" type="text/css">
    </head>

    <%@ include file="webspecifics.jsp"%>
    
    <script type="text/javascript" src="js/selectoption.js"></script> 
    
    <script language="javascript">
        var isModified = false;
        $().ready(function() { 
        $( "select[name='functype']" ).change( listFuncType );
        
        $('#add').button();
        $('#add').click(function() {
            $('#allfunctions option:selected').remove().appendTo('#currentfunctions'); 
                var currentgroups_options = $("#currentfunctions option");

                $("#currentfunctions").empty().append( currentgroups_options );
                isModified = true;
            return true; 
        });  
        
        $('#remove').button();
        $('#remove').click(function() {  
                $('#currentfunctions option:selected').remove().appendTo('#allfunctions');

            var allgroups_options = $("#allfunctions option");

                allgroups_options.sort(function(a,b) {
                if (a.text > b.text) return 1;
                else if (a.text < b.text) return -1;
                else return 0
                })

                $("#allfunctions").empty().append( allgroups_options );
                isModified = true;
                return true;
        }); 
        
        $('#up').button();
        $('#up').click(function() {
            var selectedOptions =  $('#currentfunctions option:selected');
            var prev = $(selectedOptions).first().prev();
            $(selectedOptions).insertBefore(prev);
                return true;
        });
        
        $('#down').button();
        $('#down').click(function() {
            var selectedOptions =  $('#currentfunctions option:selected');
            var next = $(selectedOptions).last().next();
            $(selectedOptions).insertAfter(next);
                return true;
        });
        }); 

        function listFuncType()
        {
                var cancel = false;
                if (isModified)
                {
                        if (confirm('Currently you are assigning function(s) to the group, do you want to cancel the changes ?'))
                        {
                    cancel = true;
                        }
                }

                if (cancel == true || !isModified)
                {
                        location.href='<%=STATweb%>modifygroup?id='+form.groupid.value+'&groupname='+form.groupname.value+'&functype='+form.functype.options[form.functype.selectedIndex].value+'&counter='+form.counter.value;
                        return true;
                }

                return false;
        }

        function validateForm(form)
        {
            if (form.groupname.value == '')
            {
                        alert("Group Name must be entered.");
                        form.groupname.focus();
                        return false;
            }

            for(i=0; i < form.currentfunctions.length; i++)
                {
                        form.currentfunctions.options[i].selected = true;
                }

                return true;
        }
    </script>
    
    <body onload="document.form.groupname.focus();">
         
        <div align="center">

            <div align="center" style="width: 1024px;">

            <%
            //display error messages
            List errorMessages = (List) request.getAttribute(StaticConstant.ERROR_MESSAGE);
            if (errorMessages != null && errorMessages.size() > 0)
            {
                    out.println("<br><font color='#FF0000'><ol>");
                    for(Iterator itr = errorMessages.iterator(); itr.hasNext(); )
                    {
                            String errorMessage = (String) itr.next();
                            out.println("<li>"+errorMessage+"</li>");
                    }
                out.println("</ol></font><br>");
            }
            %>
            
            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;Modify Group</font></b>
            <br><br>
            
            <form name="form" action="<%=STATweb%>modifygroup" method="POST" onsubmit="return validateForm(document.form);">
            
                <table border="1" width="90%" cellpadding="0" cellspacing="0" style="border-style:1px ridge #2e4057">

                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Group Name :</b></font></p>
                            </td>
                        <td>
                            <input name="groupname" size="20" maxlength="50" value="<%= statGroupVO.getGroupName() %>"> &nbsp;<font color="#ff0000">*</font>
                            </td>
                    </tr>

                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Function Type :</b>&nbsp;</font></p>
                            </td>
                        <td>
                                <select size="1" name="functype" id="functype" onchange="listFuncType()">
                                    <option value="none">-Please Select-</option>
                            <option value="<%= StaticConstant.ADMINISTRATION_FUNCTION_TYPE %>" <%= StaticConstant.ADMINISTRATION_FUNCTION_TYPE.equalsIgnoreCase(statGroupVO.getFuncType()) ? "selected" : "" %>>Administration Functions</option>
                                    <% 
                                    for(Iterator itr = functionTypeList.iterator(); itr.hasNext();)
                                    {
                                            FunctionTypeCode functionTypeCode = (FunctionTypeCode) itr.next();
                                    %>
                            <option value="<%= functionTypeCode.getKey() %>" <%= (statGroupVO.getFuncType() != null && functionTypeCode.getKey().equalsIgnoreCase(statGroupVO.getFuncType())) ? "selected" : "" %>><%= functionTypeCode.getKey() %> - <%= functionTypeCode.getDescription() %></option>
                                    <% } %>
                                    </select>
                                    &nbsp;<font color="#ff0000">*</font>
                            </td>
                    </tr>
                    <tr height="30">
                        <td valign="top">
                        <p align="right"><font color="#2e4057"><b>Functions:</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <table border="0" cellspacing="0" cellpadding="0" width="60%">
                            <tr>
                                <td width="25%">
                                    <font size="2">All functions</font><br>
                            <select multiple size="10" name="allfunctions" id="allfunctions" style="width:300px;">
                                    <% 
                                            ResultList resultList = statGroupVO.getResultList();
                                        if (resultList != null && resultList.getResults() != null)
                                            {
                                            for(Iterator itr = resultList.getResults().iterator(); itr.hasNext();)
                                                {
                                            %>
                                            <%
                                                            if (StaticConstant.ADMINISTRATION_FUNCTION_TYPE.equalsIgnoreCase(statGroupVO.getFuncType()))
                                                            {
                                                                StatAdminFuncVO statAdminFuncVO = (StatAdminFuncVO) itr.next();
                                                                    if (statGroupVO.getFunctionsHTML() != null && statGroupVO.getFunctionsHTML().contains(statAdminFuncVO.getFuncId()+"|"+statAdminFuncVO.getFuncName()+"|"+statAdminFuncVO.getFuncDetail()))
                                                        {
                                                                    continue;
                                                                }
                                    %>
                                                <option value="<%= statAdminFuncVO.getFuncId() %>|<%= statAdminFuncVO.getFuncName() %>"><%= statAdminFuncVO.getFuncName() %> - <%= statAdminFuncVO.getFuncDetail() %></option>
                                            <%      }
                                                else 
                                                            {
                                            StatFuncVO statFuncVO = (StatFuncVO) itr.next();
                                                                    if (statGroupVO.getFunctionsHTML() != null && statGroupVO.getFunctionsHTML().contains(statFuncVO.getFuncId()+"|"+statFuncVO.getFuncName()+"|"+statFuncVO.getFuncDetail()))
                                                        {
                                                                    continue;
                                                                }
                                            %>
                                                <option value="<%= statFuncVO.getFuncId() %>|<%= statFuncVO.getFuncName() %>"><%= statFuncVO.getFuncName() %> - <%= statFuncVO.getFuncDetail() %></option>
                                        <%
                                                            }
                                                }
                                            }
                                            %>
                                            </select>  

                        </td>
                            <td width="5%" align="center">
                                &nbsp;<input type="button" name="add" style="font-size: 8pt;" id="add" value=" &gt;&gt; " onClick="moveSelectedOptions(this.form['allfunctions'],this.form['currentfunctions'],true,'')"></a>&nbsp;<br><br> 
                            &nbsp;<input type="button" name="remove" style="font-size: 8pt;" id="remove" value=" &lt;&lt; " onClick="moveSelectedOptions(this.form['currentfunctions'],this.form['allfunctions'],true,'')"></a>&nbsp;
                            </td>
                            <td width="25%">
                                <font size="2">Current functions</font><br>
                                    <script language="javascript">
                                    $().ready(function() {  
                                $("#currentfunctions").empty();
                                            <% 
                                            if (statGroupVO.getFunctionsHTML() != null && statGroupVO.getFunctionsHTML().size()>0)
                                            {
                                                    for(Iterator itr=statGroupVO.getFunctionsHTML().iterator(); itr.hasNext(); )
                                                    {
                                                            String functionStr = (String) itr.next();
                                                            StringTokenizer st = new StringTokenizer(functionStr, "|");
                                                            String functionId = st.nextToken();
                                                            String functionName = st.nextToken();
                                                            String functionDetail = st.nextToken();
                                            %>
                                            $("#currentfunctions").append($("<option></option>").attr("value", "<%= functionId %>|<%= functionName %>").text("<%= functionName %> - <%= functionDetail %>")); 
                                            <%   }
                                            }
                                            %>
                                    });  
                            </script>
                                    <select name="currentfunctions"  multiple size="10" id="currentfunctions" style="width:300px;">
                                    </select> 
                        </td> 
                            <td width="5%" align="center">
                                &nbsp;<input type="button" name="up" style="font-size: 8pt;" id="up" value=" Up "></a>&nbsp;<br><br> 
                            &nbsp;<input type="button" name="down" style="font-size: 8pt;" id="down" value=" Down "></a>&nbsp;
                            </td>
                            </tr>
                            </table>
                            </td>
                    </tr>
                    
                </table>

                <p align="center">
                    <input type="hidden" name="groupid" value="<%= statGroupVO.getGroupId() %>">
                    <input type="hidden" name="checksum" value="<%= statGroupVO.getChecksum() %>">
                    <input type="hidden" name="counter" value="<%= statGroupVO.getCounter() %>">
                    <input type="hidden" name="pg" value="<%= request.getAttribute(StaticConstant.CURRENT_PAGE) %>">
                    <input type="hidden" name="ordBy" value="<%= request.getAttribute(StaticConstant.ORDER_BY) %>">
                    <input type="submit" id="jButton" value="Save" name="Submit" onclick="return validateForm(document.form);" style="font-size: 8pt;">
                    <input type="button" id="jButton2" value="Return" name="Cancel" onclick="javascript:window.history.go(-<%= statGroupVO.getCounter()+1 %>);" style="font-size: 8pt;">
                </p>            
                
            </form>
            
        </div>
        </div>
        
    </body>
    
</html>
