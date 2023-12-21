

<jsp:useBean id="ste_discrepancy" class="ste.emasart.app.equipment.ste_discrepancy_list" scope="page" />


<% ste_discrepancy.setAsset_code_list(request.getParameter("asset_list")); %>

<% ste_discrepancy.setMT_code_list(request.getParameter("mt_code_list")); %>

List to be updated : <%= ste_discrepancy.getAsset_code_list() %><br><hr>

<%
String errorMsg = "";

errorMsg = ste_discrepancy.updateMaximoEquipment() ;
%>

Successfull updated items :<%= errorMsg %>


<body onload="returnForm.submit();">


<form action="ste_discrepancy_list.jsp" method="post" name="returnForm" target="_parent"> 
<input type="hidden" name="errorMsg" value="<%= errorMsg %>">
</form>


</body>
		
		
			