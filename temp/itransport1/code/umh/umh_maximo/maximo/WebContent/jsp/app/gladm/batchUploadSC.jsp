
<!--   begin jsp\app\tstadm\batchUploadSC.jsp.    -->

<%--  
*********************************************************************************************************
Name: batchUploadSC.jsp

Service Contract Main Form for batchUpload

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
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="../../app/tstadm/tabbar.jsp" %>
<%@ page import="
psdi.server.*, psdi.mbo.* , psdi.util.*"%>

<%
	String maximoDirectory = "",sSiteID="",tempPath="";
	MXServer mxServer =  MXServer.getMXServer();
	maximoDirectory = mxServer.getConfig().getProperty("mxe.home") + "/";
	sSiteID = "GLIDE";
	
Properties pt = new Properties();


InputStream configStream = new FileInputStream(maximoDirectory + "masterCron.properties");
pt.load(configStream);

tempPath=pt.getProperty("MAX_DOCLINKS").trim();


%>
<script language="javascript">
	function test(){
		downloadForm.submit();
	}
</script>
      <br>
      <br>
      <form	 action="uploadSC.jsp"	 method="post"	 name="mainForm" ENCTYPE="multipart/form-data" >
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="150,120,422,140,140"	 form="mainForm"	
          gridpadding="1"	 	 left="16"	 title="Service Contract Batch Upload Utility"	 vspacing="10" >
            
<table align="center" width="800" class="MFParentTableBgColor" border="0" cellpadding="0" cellspacing="0" >
<tr>
	<td width="100%">
		<table width="100%" border="0" cellspacing="1" cellpadding="5">
		<tr>
			<td width="200" align="right" class="MFTableContentRowEven">Service Contract Template: </td>
			<td ><a href="#" onclick="test();">Download Template</a>	
			</td>
		</tr>
		<tr>
			<td width="200" align="right" class="MFTableContentRowEven">Excel File to be uploaded: </td>
			<td >
            <input type="file" name="uploadfile">	
			</td>
		</tr>
		<tr>
			<td width="200" align="right" class="MFTableContentRowEven"> </td>
			<td ><input type="submit" name="Submit" value="Submit">
 				<input type="reset" name="Reset" value="Reset">
			</td>
		</tr>
		
		
		
		
		</table> 
		<table width="100%" border="0" cellspacing="1" cellpadding="5">
		<tr>
			<td class="menutitle" colspan="2">&nbsp;&nbsp;</td>
		</tr>
		</table> 
 
 
         </psdi:grid>
      </form>
      
            
            
		<form action="ste_download.jsp" method="post" name="downloadForm" target="blank">
			<input type="hidden" name="filepath" value="<%=tempPath%>">     			  
			<input type="hidden" name="file" value="ServiceContractData.xls">
		</form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--  end jsp\app\tstadm\batchUploadSC.jsp   -->
