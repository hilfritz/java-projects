

<jsp:useBean id="ste_discrepancy" class="ste.tls.app.location.ste_discrepancy_list_location"  scope="page" />


<% ste_discrepancy.setLocation_code_list(request.getParameter("location_list")); %>
<% ste_discrepancy.setLocation_location_list(request.getParameter("loc_desc")); %>

List to be updated : <%= ste_discrepancy.getLocation_code_list() %><br><hr>


Successfull updated items :<%= ste_discrepancy.updateMaximoLocation() %>

<body onload="returnForm.submit();">


<form action="ste_discrepancy_list.jsp" method="post" name="returnForm" target="_parent"> 	
</form>


</body>
		
		
			