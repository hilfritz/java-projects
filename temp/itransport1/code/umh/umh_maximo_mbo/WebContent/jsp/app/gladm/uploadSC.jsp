
<%@ page import="java.io.*" %>

<%@ page import="jxl.*,jxl.common.*,
jxl.Workbook,
jxl.read.biff.BiffException,
jxl.write.*,
psdi.server.*,psdi.jsp.beans.*, psdi.jsp.common.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%
	String maximoDirectory = "",sSiteID="";
	MXServer mxServer =  MXServer.getMXServer();
	maximoDirectory = mxServer.getConfig().getProperty("mxe.home") + "/";
	sSiteID = "GLIDE";
	String contentType = request.getContentType();
	String inputFileName = "";
	
	//	out.println("maximoDirectory = " + maximoDirectory);
	//	read UMH properties
	
	String dbServerName,dbPortNumber,dbDatabaseName,dbUserName,dbPassword,tempPath,usrlogname,usrlogpassword;  
	
	Properties pt = new Properties();
	
	
	InputStream configStream = new FileInputStream(maximoDirectory + "masterCron.properties");
	pt.load(configStream);
	
	dbServerName = pt.getProperty("MAX_WEBSERVERNAME").trim();
	dbPortNumber = pt.getProperty("MAX_PORTNUMBER").trim();
	dbDatabaseName = pt.getProperty("MAX_SID").trim();
	dbUserName = pt.getProperty("MAX_USERNAME_SCHEMA").trim();
	dbPassword=pt.getProperty("MAX_PASSWORD_SCHEMA").trim();
	tempPath=pt.getProperty("MAX_TEMP_PATH").trim();
	usrlogname = pt.getProperty("MAX_USERNAME").trim();
	usrlogpassword = pt.getProperty("MAX_PASSWORD").trim();

%>

<jsp:useBean id="ServiceContractLoadData" class="ste.umh.app.servicecontract.loadServiceContractData" scope="page">


</jsp:useBean>


<%


//	System.out.println("Content type is :: " +contentType);
if ((contentType != null) && (contentType.indexOf("multipart/form-data") >= 0)) {
DataInputStream in = new DataInputStream(request.getInputStream());
int formDataLength = request.getContentLength();

byte dataBytes[] = new byte[formDataLength];
int byteRead = 0;
int totalBytesRead = 0;
while (totalBytesRead < formDataLength) {
byteRead = in.read(dataBytes, totalBytesRead, formDataLength);
totalBytesRead += byteRead;
}

String file = new String(dataBytes);
String saveFile = file.substring(file.indexOf("filename=\"") + 10);
saveFile = saveFile.substring(0, saveFile.indexOf("\n"));
saveFile = saveFile.substring(saveFile.lastIndexOf("/") + 1,saveFile.indexOf("\""));

//out.print(dataBytes);

int lastIndex = contentType.lastIndexOf("=");
String boundary = contentType.substring(lastIndex + 1,contentType.length());
//out.println(boundary);
int pos;
pos = file.indexOf("filename=\"");

pos = file.indexOf("\n", pos) + 1;

pos = file.indexOf("\n", pos) + 1;

pos = file.indexOf("\n", pos) + 1;


int boundaryLocation = file.indexOf(boundary, pos) - 4;
int startPos = ((file.substring(0, pos)).getBytes()).length;
int endPos = ((file.substring(0, boundaryLocation)).getBytes()).length;

inputFileName = tempPath + saveFile;

ServiceContractLoadData.setKeyData(inputFileName,tempPath,usrlogname,usrlogpassword,dbServerName,sSiteID);


FileOutputStream fileOut = new FileOutputStream(inputFileName);

fileOut.write(dataBytes, startPos, (endPos - startPos));
fileOut.flush();
fileOut.close();

//	out.println("File saved as " +saveFile);

}
%>

<!-- uploadPM.jsp --><%--
*********************************************************************************************************
Name: uploadSC.jsp

Service Contract Upload Form for batchUpload processing

author: adji
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="DYNA_MASTER" />
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>
<html>
   <head>
 <title>MAXIMO - GLIDE Administration - Service Contract Batch Upload</title>
 <link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="../../app/tstadm/tabbar.jsp" %>


<br>
<br>
<%

//
//	Begin Transfering the data for  Service Contract Batch upload
//

	try{
%>
	
		

<body style="background-color: #EDEEED;">

    	
<h3 align="center">
Result of Service Contract Batch Upload Utility Processing
</h3>    
<textarea name="resultArea" id="resultArea" style="width:100%;" rows="21"><%=ServiceContractLoadData.loadServiceContractDataExcel()%>
<%=ServiceContractLoadData.loadServiceContractCoverageDataExcel()%></textarea>



<%		
	}	
	catch(Exception ex)
    {
        out.println(ex.toString());
    }   
	
	
		
%>

<br>

<table width="800" border="0" cellspacing="2"  cellpadding="2" align="center" >
  <tr>
    <td  width="100%" align="right"><form action="batchUploadSC.jsp" method="post" name="returnForm" target="_self"> 
	<input type="submit" value="Return"></form>
	</td>
  </tr>
</table>


</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\tstadm\uploadPM.jsp  -->