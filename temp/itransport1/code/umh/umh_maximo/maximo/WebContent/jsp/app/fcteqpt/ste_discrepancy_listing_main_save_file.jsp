

<jsp:useBean id="ste_discrepancy" class="ste.tunfort.app.equipment.ste_discrepancy_list" scope="page" />



<body onload="downloadForm.submit();">



<% String ste_file_type =  request.getParameter("file_type");
	if(ste_file_type.equals("1")){
%>


<%= ste_discrepancy.generateFileOutput() %>



<% 
	}
	else if(ste_file_type.equals("2")){
%>

<%= ste_discrepancy.generateExcelOutput() %>

<% 
	}
%>



</body>
		


    

    
    