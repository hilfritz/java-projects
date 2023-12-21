

<%@ page import="java.text.SimpleDateFormat,java.text.*;"%>





<%
	String tempString = request.getParameter("x_date");
	
	if(tempString.length()>0){
	
	SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy");
	SimpleDateFormat sdf2 = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
	StringTokenizer st = new StringTokenizer(request.getParameter("x_date"),",");
	int year = Integer.parseInt(st.nextToken());
	int month = Integer.parseInt(st.nextToken());
	int day = Integer.parseInt(st.nextToken());
	
	Calendar thecalendar = new GregorianCalendar();
	thecalendar.set(year,month,day);
	java.util.Date mydate = thecalendar.getTime();	
		
%>

<br>
<br>
 
<%




	try{
	
		Runtime ste_run = Runtime.getRuntime();
		Process ste_process;
	    
	    
		ste_process = ste_run.exec("java  ste.tls.app.location.UpdateDLDeptAgency " + request.getParameter("maximoDirectory") + "/ " + sdf1.format(mydate) );
		
		System.out.println("java  ste.tls.app.location.UpdateDLDeptAgency    " + request.getParameter("maximoDirectory") + "/ " + sdf1.format(mydate)  );
		
	}
	catch(Exception e){
		
		System.out.println(e.toString());
		
	}



	thecalendar = new GregorianCalendar();
	thecalendar.add(Calendar.MINUTE, 30);
	mydate = thecalendar.getTime();	
%>	


<h3 align="center">Working File will be finished approximately at <%=sdf2.format(mydate)%></h3>
<%	
	}else{
%>	


<h3 align="center">User must choose a date to continue</h3>
<%	
	}
%>





<%--  

		
		
-------%>

    

    
    