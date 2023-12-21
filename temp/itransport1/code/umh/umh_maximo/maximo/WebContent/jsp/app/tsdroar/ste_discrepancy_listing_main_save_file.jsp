

<jsp:useBean id="ste_discrepancy" class="ste.tls.app.location.ste_discrepancy_list_location"  scope="page" />



<body onload="downloadForm.submit();">



<% String ste_file_type =  request.getParameter("file_type");
	if(ste_file_type.equals("1")){
%>


<%= ste_discrepancy.generateRoarExcelOutput("CENTRAL") %>



<% 
	}
	else if(ste_file_type.equals("2")){
%>

<%= ste_discrepancy.generateRoarExcelOutput("EAST") %>

<% 
	}
	else if(ste_file_type.equals("3")){
%>

<%= ste_discrepancy.generateRoarExcelOutput("NORTH") %>

<% 
	}
	else if(ste_file_type.equals("4")){
%>

<%= ste_discrepancy.generateRoarExcelOutput("WEST") %>

<% 
	}
%>



</body>
		


    

    
    