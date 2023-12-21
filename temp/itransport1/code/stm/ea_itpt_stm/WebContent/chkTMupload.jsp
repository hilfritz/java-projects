<%@ page language="java" import="TrafManage.*"%>
<jsp:useBean id="mySmartUpload" scope="page" class="com.jspsmart.upload.SmartUpload"></jsp:useBean>

<HTML>

<BODY BGCOLOR="white">

<script language="JavaScript">
var queryString="";
queryString = location.search;

//document.write ("query: " + queryString + "<br>");

</script>
<H1>jspSmartUpload : Sample 1</H1>
<HR>

<%
	int i, j;
	int errTypeFlag=0;
	String str="";
	String temp="";
	String File1Type="";
	String File2Type="";
	String File3Type="";
	String File4Type="";
	String strFile1=request.getParameter("FILE1");
	String strFile2=request.getParameter("FILE2");
	String strFile3=request.getParameter("FILE3");
	String strFile4=request.getParameter("FILE4");

	out.println("File1: " + strFile1 + "<br>");
	out.println("File2: " + strFile2 + "<br>");
	out.println("File3: " + strFile3 + "<br>");
	out.println("File4: " + strFile4 + "<br>");

	if(strFile1 != null){
		for(i=0; i<strFile1.length(); i++){
			if(strFile1.charAt(i) == '.'){
				File1Type = strFile1.substring(i+1, strFile1.length());
				out.println("file type: " + File1Type + "<br>");			
			}
		}
		if((!(File1Type.equals("txt")))||!(File1Type.equals("tif"))||!(File1Type.equals("xls"))||!(File1Type.equals("shp"))||!(File1Type.equals("dbf"))||!(File1Type.equals("shx"))){
			errTypeFlag = 1;
		}
	}
	if(strFile2 != null){
		for(i=0; i<strFile2.length(); i++){
			if(strFile2.charAt(i) == '.'){
				File2Type = strFile2.substring(i+1, strFile2.length());
				out.println("file type: " + File2Type + "<br>");
			}
		}
		if((!(File2Type.equals("txt")))||!(File2Type.equals("tif"))||!(File2Type.equals("xls"))||!(File2Type.equals("shp"))||!(File2Type.equals("dbf"))||!(File2Type.equals("shx"))){
			errTypeFlag = 1;
		}
	}
	if(strFile3 != null){
		for(i=0; i<strFile3.length(); i++){
			if(strFile3.charAt(i) == '.'){
				File3Type = strFile3.substring(i+1, strFile3.length());
				out.println("file type: " + File3Type + "<br>");
			}
		}
		if((!(File3Type.equals("txt")))||!(File3Type.equals("tif"))||!(File3Type.equals("xls"))||!(File3Type.equals("shp"))||!(File3Type.equals("dbf"))||!(File3Type.equals("shx"))){
			errTypeFlag = 1;
		}
	}
	if(strFile4 != null){
		for(i=0; i<strFile4.length(); i++){
			if(strFile4.charAt(i) == '.'){
				File4Type = strFile4.substring(i+1, strFile4.length());
				out.println("file type: " + File4Type + "<br>");
			}
		}
		if((!(File4Type.equals("txt")))||!(File4Type.equals("tif"))||!(File4Type.equals("xls"))||!(File4Type.equals("shp"))||!(File4Type.equals("dbf"))||!(File4Type.equals("shx"))){
			errTypeFlag = 1;
		}
	}

	if(errTypeFlag == 1){
		out.println("Invalid uploading file type!!");
	%>
		<meta http-equiv=refresh content=1;url="uploadconfig.jsp">
	<%
	}

	
	

	// Variables
	int count=0;        

	// Initialization
	mySmartUpload.initialize(pageContext);

	mySmartUpload.setTotalMaxFileSize(100000);

	// Upload	
	mySmartUpload.upload();
	out.println("count: " + count + "<br>");

	try {

		// Save the files with their original names in the virtual path "/upload"
		// if it doesn't exist try to save in the physical path "/upload"
		count = mySmartUpload.save("e:/upload/tm/");
		
		// Save the files with their original names in the virtual path "/upload"
		// count = mySmartUpload.save("/upload", mySmartUpload.SAVE_VIRTUAL);

		// Display the number of files uploaded 
		out.println(count + " file(s) uploaded.");

	} catch (Exception e) { 
		out.println(e.toString());
	}

	
%>

</BODY>
</HTML>
