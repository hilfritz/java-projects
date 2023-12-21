

<br>
<br>
 



<%@ page import="java.text.SimpleDateFormat,java.text.*;"%>





<%

	
	
	SimpleDateFormat sdf2 = new SimpleDateFormat("DD-MMM-yyyy HH:mm:ss");



	try{
	
		Runtime ste_run = Runtime.getRuntime();
		Process ste_process;
	    
	    
		ste_process = ste_run.exec("java  ste.tls.app.location.UpdateDLDeptAgencyCount " + request.getParameter("maximoDirectory") + "/ "  );
		
		System.out.println("java  ste.tls.app.location.UpdateDLDeptAgencyCount    " + request.getParameter("maximoDirectory") + "/ "  );
		
	}
	catch(Exception e){
		
		System.out.println(e.toString());
		
	}


	Calendar thecalendar = new GregorianCalendar();

	thecalendar.add(Calendar.MINUTE, 5); 
%>

<h3 align="center">Working File will be finished approximately at <%=sdf2.format(thecalendar.getTime())%></h3>



<%--  

		
		
-------%>

    

    
    