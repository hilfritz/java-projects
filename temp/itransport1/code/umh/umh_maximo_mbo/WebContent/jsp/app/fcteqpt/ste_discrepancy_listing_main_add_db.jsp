

<jsp:useBean id="ste_discrepancy" class="ste.tunfort.app.equipment.ste_discrepancy_list" scope="page" />


<% ste_discrepancy.setAsset_code_list(request.getParameter("asset_list")); %>

List to be updated : <%= ste_discrepancy.getAsset_code_list() %><br><hr>

Successfull updated items :<%= ste_discrepancy.updateMaximoEquipment() %>


<body onload="returnForm.submit();">


<form action="ste_discrepancy_list.jsp" method="post" name="returnForm" target="_parent"> 	
</form>


</body>
		
		
			