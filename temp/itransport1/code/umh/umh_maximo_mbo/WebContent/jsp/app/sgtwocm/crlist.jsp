<!-- begin jsp\app\sgtwocm\crlist.jsp-->
<%--
*********************************************************************************************************
Name: crlist.jsp

This page lists and launches Crystal reports.
Copy this page and crystal.jsp into any app directory to view a list of reports for that app.

Setting up Crystal Reports to Run in MAXIMO 5.1

Important Note: This setup is NOT thin client.  Crystal must be setup either locally or on a server which workstations have drives mapped to it.

Requirements:
1	This setup assumes your database client is installed locally on machine(s) that will run Crystal reports.
2	You must use Crystal Integration from MAXIMO 4.1.1.  Install MAXIMO 4.11 and Crystal Integration onto the machine(s) that will be running Crystal reports.

Setup
	Associating File Type on Windows 2000:
1.	On any workstation that needs to launch Crystal reports from the browser, open Windows Explorer and select Tools >> Folder Options.
2.	Select the File Types tab and click New.
3.	In the File Extension field type crw, then select OK.
4.	From the Registered File Types box, highlight the crw extension and click Advanced.
5.	Click New.  Under Action type choose Open.
6.	In the Application used to perform action field type:

"<CRRunner.exe> %1"
<CRRunner.exe> is the path of the CRRunner.exe on the local workstation. You don’t need to specify the complete path if CRRunner.exe is in your path environment variable.

7.	Click OK.
8.	Back in the Registered File Types box deselect the Confirm Open after download checkbox, then click OK.


    Associating File Type on Windows NT
1.	On any workstation that needs to launch Crystal reports from the browser, open Windows Explorer and select Tools >> Folder Options.
2.	Select the File Types tab and click New Type.
3.	In the Associated extension field type crw.
4.	In the Content Type(MIME) field type x-CRRunner.
5.	Under Actions click New.
6.	In the New Action dialog box, type Open in the Action field.
7.	In the Application used to perform action field type:

“<CRRunner.exe>”
<CRRunner.exe> is the path of the CRRunner.exe on the local workstation.

For example:

C:\MAXIMO\CRRunner\CRRunner.exe

8.	Click OK to close the New Action dialog.
9.	In the Add New File Type dialog and click OK.


     Adding Crystal Reports List to MAXIMO 5:

1. The file <MXServer>\jsp\app\sgtwocm\crystallist.jsp is the sample file that shows how to list and launch Crystal reports in MAXIMO 5.

2. To specify whether to run the report against current or selected records, set the WhereType parameter in the href equal to current for current records, selected for selected records, or all to run against all records.

3. To specify which rpt to launch set the ReportName parameter equal to the file name excluding the file extension (.rpt).

By default param1 and param2 will pass to the report the database username and password in respectively. Any additional prompts are empty by default.


4.	To add your own reports to the list, copy one of the anchor tags and paste it into a new table row (<tr>).  Modify the parameters in step 1 as needed.

5.	To add a list of reports to a different app, copy <MXServer>\jsp\app\sgtwocm\crystallist.jsp and crystal.jsp and paste them into the preferred app directory.

6.	To add a new Toolbar Button to access the Crystal List Page execute the following SQL Script in SQLTalk:

		insert into sigoption (app, optionname, optiontype, description, menugroup, menuposition,toolbargroup, toolbarposition, image, accessokwhenappro,esigenabled)
		Values ( :1,:2,:3,:4,:5,:6, :7, :8, :9, :10, :11)
		\
		sgtwocm,CRLIST,MENUOPTION,Run Crystal Reports,,,4,2,nav_icon_crw.gif,Y,N
		/

		insert into maxuserauth (app, optionname, optionvalue, name)
		select :1,:2,:3,grpname from maxgroups
		\
		sgtwocm,CRLIST,1,
		/


		Commit;



Copyright 2000-2002 MRO Software, Inc.
*********************************************************************************************************
--%>



<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>
<html>
<head>
<title>MAXIMO - Work Order Tracking - Crystal Reports List</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>
<psdi:dialogtitle title="Crystal Reports List" />


<%@ include file="../../common/system/menubar.jsp" %>

<form name="CRForm" action="main.jsp" method="POST">
<psdi:grid id="reportlist" border="true">
	<table border=0 width=100%>

		<tr><td>
<!-- Hyperlink to launch the Work Order List report against the current record -->
			<a target='_blank'  href='crystal.jsp?WhereType=current&ReportName=sgtwocm&param1=maximo&param2=maximo'>Work Order List - Current Record</a>
		</tr></td>

		<tr><td>
<!-- Hyperlink to launch the Work Order List report against selected records -->
			<a target='_blank' href='crystal.jsp?WhereType=selected&ReportName=sgtwocm&param1=maximo&param2=maximo'>Work Order List - Selected Records</a>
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


<!-- end jsp\app\sgtwocm\crlist.jsp-->