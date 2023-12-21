<%--
*********************************************************************************************************
Name: sqrlist.jsp

This page lists and launches SQR reports.
Copy this page and sqr.jsp into any app directory to view a list of reports for that app.

Setting up SQR Reports to Run in MAXIMO 5.1

Important Note: This setup is NOT thin client.  SQR must be setup either locally or on a server which workstations have drives mapped to it.

Requirements:
1.	Your database client must be installed locally on machine(s) which will be running SQR reports.
2.	SQR runtime and viewer from MAXIMO 4.1.1 must be used.  Copy the SQR6 and SQR6\reports directories from the MAXIMO 4.1.1 install and paste it onto the machine(s) which will be running SQR reports. Copy the SqrRunner.class file from your MAXIMO 5.1 install directory and paste it into the SQR6 directory.

Setup
	Associating File Type on Windows 2000:
1.	On any workstation that needs to launch SQR reports from the browser, open Windows Explorer and select Tools / Folder Options.  Select the File Types tab and click the New button.
2.	In the File Extension field type sqw, then select OK.
3.	From the Registered File Types box, highlight the sqw extension and click the Advanced button.
4.	Click the New button.  Under Action type open.
5.	In the Application used to perform action field type:
"<javaw.exe>" -cp  <sqr6>;%classpath% SqrRunner –f<sqr.ini> "%1"
<javaw.exe> is the path of the javaw.exe on the local workstation. You don’t need to specify the complete path if javaw.exe is in your path environment variable.
<sqr6> is the directory of the SQR runtime files
<sqr.ini> is the path of the sqr.ini file. Note: this file does not need to be on the local workstation.
6.	Select  OK when complete.
7.	Back in the Registered File Types box deselect the Confirm Open after download checkbox, then select OK.

Associating File Type on Windows NT
1.	On any workstation that needs to launch SQR reports from the browser, open Windows Explorer and select Tools / Folder Options.  Select the File Types tab and click the New Type button.
2.	In the Associated extension field type sqw.
3.	In the Content Type(MIME) field type x-sqrexe.
4.	Click New button underneath Actions text box.
5.	In the New Action dialog box, type open in the Action field.
6.	In the Application used to perform action field type:
"<javaw.exe>" -cp  <sqr6>;%classpath% SqrRunner –f<sqr.ini> "%1"
<javaw.exe> is the path of the javaw.exe on the local workstation. You don’t need to specify the complete path if javaw.exe is in your path environment variable.
<sqr6> is the directory of the SQR runtime files
<sqr.ini> is the path of the sqr.ini file. Note: this file does not need to be on the local workstation.
7.	Select  OK to close New Action dialog.
8.	Back in the Add New File Type dialog and then select OK.


Configuring the sqr.ini file:
1.	Configuration of the sqr.ini file is performed as documented for MAXIMO 4.1.1, however, an extra section must be added to the file.
2.	Add the following lines to the bottom of the sqr.ini file:

[MRO]
SQRDIR=X:\sqr6
REPORTDIR=X:\sq6\reports
<MXServerName>=<database connect string>
FLAGS=<sqr flags>

Set SQRDIR = the directory of your SQR runtime files
Set REPORTDIR = the directory of your sqt files
Add a connection string for each MXServer you will be running SQR reports against.
<MXServerName> is the value of the mxe.name property from the mxserver.properties file.
<database connect string> for Oracle: username/password/@tnsname
for SQLServer: DSN/username/password
<sqr flags> are the sqr flags documented by BRIO such as –ziv,    -keep, etc…

	Adding SQR Reports List to MAXIMO 5.1:
1.	The file <MXServer>\jsp\app\wotrack\sqrlist.jsp is the sample file we have provided to show how to list and launch your SQR reports in MAXIMO 5.1.
2.	The code which displays and launches an SQR report looks like the following:
<a target='_blank'  href='sqr.jsp?WhereType=current&ReportName=wotrack'>Work Order List - Current Record</a>
To specify whether to run the report against current or selected records, set the WhereType parameter in the href equal to current for current records, selected for selected records, or all to run against all records.  To specify which sqt to launch set the ReportName parameter equal to the file name excluding the file extension (.sqt).
By default we only pass the where clause and schema name to the report.  Any additional prompts are defaulted as empty values.  If you need to pass any additional prompts you can add the parameters: param1, param2, param3, and param4 and their associated values to the href.
3.	To add your own reports to the list, copy one of the anchor tags and paste it into a new table row (<tr>).  Modify the parameters discussed in point 2 of this section as needed.
4.	To add a list of reports to a different app, copy <MXServer>\jsp\app\wotrack\sqrlist.jsp and sqr.jsp and paste them into the preferred app directory.
5.	To add a new Toolbar Button to access the SQR List  Page execute the following SQL Script in SQLTalk:

insert into sigoption (app, optionname, optiontype, description, menugroup, menuposition,toolbargroup, toolbarposition, image, accessokwhenappro,esigenabled)
Values ( :1,:2,:3,:4,:5,:6, :7, :8, :9, :10, :11)
\
WOTRACK,SQRLIST,MENUOPTION,Run SQR Reports,,,4,1,nav_icon_sqr.gif,Y,N
/

insert into maxuserauth (app, optionname, optionvalue, name)
select :1,:2,:3,grpname from maxgroups
\
WOTRACK,SQRLIST,1,
/


Commit;



Copyright 2000-2002 MRO Software, Inc.
*********************************************************************************************************
--%>



<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>
<html>
<head>
<title>MAXIMO - Work Order Tracking - SQR Reports List</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>
<psdi:dialogtitle title="SQR Reports List" />


<%@ include file="../../common/system/menubar.jsp" %>

<form name="SQRForm" action="main.jsp" method="POST">
<psdi:grid id="reportlist" border="true">
	<table border=0 width=100%>

		<tr><td>
<!-- Hyperlink to launch the Work Order List report against the current record -->
			<a target='_blank'  href='sqr.jsp?WhereType=current&ReportName=wotrack'>Work Order List - Current Record</a>
		</tr></td>

		<tr><td>
<!-- Hyperlink to launch the Work Order List report against selected records -->
			<a target='_blank' href='sqr.jsp?WhereType=selected&ReportName=wotrack'>Work Order List - Selected Records</a>
		</tr></td>

	</table>

	<psdi:grid id="buttons1" buttons="1">
		<psdi:button text="Close" name="closereports" />
	</psdi:grid>

</psdi:grid>
</form>


</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\wotrack\sqrlist.jsp-->