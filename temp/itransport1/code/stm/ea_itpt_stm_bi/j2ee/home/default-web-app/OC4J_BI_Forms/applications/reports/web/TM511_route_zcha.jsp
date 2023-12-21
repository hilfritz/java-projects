<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM_5_11_SPEED_ROUTE" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TM_5_11_SPEED_ROUTE" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="p_selecteddate" datatype="date" precision="10"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="RDversion" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL TM5_11_SPEED_ROUTE.ROUTE_NO, 
TM5_11_SPEED_ROUTE.ROUTE_DESC, TM5_11_SPEED_ROUTE.AM_SPEED, TM5_11_SPEED_ROUTE.PM_SPEED, 
TM5_11_SPEED_ROUTE.OP_SPEED, TM5_11_SPEED_ROUTE.REC_DATE
FROM TM5_11_SPEED_ROUTE
]]>
      </select>
      <displayInfo x="2.72913" y="0.86462" width="0.69995" height="0.19995"/>
      <group name="G_rec_date">
        <displayInfo x="2.56104" y="1.51160" width="1.25635" height="0.43066"
        />
        <dataItem name="rec_date" datatype="date" oracleDatatype="date"
         columnOrder="15" width="9" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="TM5_11_SPEED_ROUTE.REC_DATE"
           descriptiveExpression="REC_DATE" order="6" oracleDatatype="date"
           width="9"/>
        </dataItem>
      </group>
      <group name="G_route_no">
        <displayInfo x="2.34241" y="2.47083" width="1.22339" height="1.28516"
        />
        <dataItem name="route_no" datatype="vchar2" columnOrder="13" width="3"
         defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="TM5_11_SPEED_ROUTE.ROUTE_NO"
           descriptiveExpression="ROUTE_NO" order="1" width="3"/>
        </dataItem>
        <dataItem name="route_desc" datatype="vchar2" columnOrder="14"
         width="200" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM5_11_SPEED_ROUTE.ROUTE_DESC"
           descriptiveExpression="ROUTE_DESC" order="2" width="200"/>
        </dataItem>
        <dataItem name="am_speed" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="TM5_11_SPEED_ROUTE.AM_SPEED"
           descriptiveExpression="AM_SPEED" order="3" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="op_speed" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="TM5_11_SPEED_ROUTE.OP_SPEED"
           descriptiveExpression="OP_SPEED" order="5" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="pm_speed" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="TM5_11_SPEED_ROUTE.PM_SPEED"
           descriptiveExpression="PM_SPEED" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  erp.travel_time_5_11(:p_selecteddate,:RDversion);
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate templateName="rwbeige"/>
</report>
</rw:objects>


<html xmlns:o="urn:schemas-microsoft-com:office:office"
xmlns:x="urn:schemas-microsoft-com:office:excel"
xmlns="http://www.w3.org/TR/REC-html40">

<head>
<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>
<meta name=Generator content="Microsoft Excel 9">
<link rel=File-List href="./Page_files/filelist.xml">
<link rel=Edit-Time-Data href="./Page_files/editdata.mso">
<link rel=OLE-Object-Data href="./Page_files/oledata.mso">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>LTA</o:Author>
  <o:LastAuthor>CET</o:LastAuthor>
  <o:Created>2003-10-23T02:44:53Z</o:Created>
  <o:LastSaved>2003-10-28T03:46:56Z</o:LastSaved>
  <o:Version>9.2720</o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents HRef="file:F:\msowc.cab"/>
 </o:OfficeDocumentSettings>
</xml><![endif]-->
<style>
<!--table
	{mso-displayed-decimal-separator:"\.";
	mso-displayed-thousand-separator:"\,";}
@page
	{margin:1.0in .75in 1.0in .75in;
	mso-header-margin:.5in;
	mso-footer-margin:.5in;}
tr
	{mso-height-source:auto;}
col
	{mso-width-source:auto;}
br
	{mso-data-placement:same-cell;}
.style0
	{mso-number-format:General;
	text-align:general;
	vertical-align:bottom;
	white-space:nowrap;
	mso-rotate:0;
	mso-background-source:auto;
	mso-pattern:auto;
	color:windowtext;
	font-size:10.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:Arial;
	mso-generic-font-family:auto;
	mso-font-charset:0;
	border:none;
	mso-protection:locked visible;
	mso-style-name:Normal;
	mso-style-id:0;}
td
	{mso-style-parent:style0;
	padding-top:1px;
	padding-right:1px;
	padding-left:1px;
	mso-ignore:padding;
	color:windowtext;
	font-size:10.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:Arial;
	mso-generic-font-family:auto;
	mso-font-charset:0;
	mso-number-format:General;
	text-align:general;
	vertical-align:bottom;
	border:none;
	mso-background-source:auto;
	mso-pattern:auto;
	mso-protection:locked visible;
	white-space:nowrap;
	mso-rotate:0;}
.xl24
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;}
.xl25
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;}
.xl26
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;}
.xl27
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;}
.xl28
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;}
.xl29
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;
	white-space:normal;}
.xl30
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border:.5pt solid windowtext;
	background:#33CCCC;
	mso-pattern:auto none;}
.xl31
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:right;
	vertical-align:middle;
	border:.5pt solid windowtext;
	background:#33CCCC;
	mso-pattern:auto none;}
.xl32
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;
	white-space:normal;}
.xl33
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;
	border:.5pt solid windowtext;
	background:#33CCCC;
	mso-pattern:auto none;
	white-space:normal;}
.xl34
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border:.5pt solid windowtext;}
.xl35
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;
	border:.5pt solid windowtext;
	white-space:normal;}
.xl36
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;
	border:.5pt solid windowtext;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>Report</x:Name>
    <x:WorksheetOptions>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:CodeName>Sheet1</x:CodeName>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>13</x:ActiveRow>
       <x:ActiveCol>1</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>6030</x:WindowHeight>
  <x:WindowWidth>11340</x:WindowWidth>
  <x:WindowTopX>360</x:WindowTopX>
  <x:WindowTopY>60</x:WindowTopY>
  <x:AcceptLabelsInFormulas/>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple class=xl26>

<table x:str border=0 cellpadding=0 cellspacing=0 width=744 style='border-collapse:
 collapse;table-layout:fixed;width:559pt'>
 <col class=xl27 width=122 style='mso-width-source:userset;mso-width-alt:4461;
 width:92pt'>
 <col class=xl29 width=355 style='mso-width-source:userset;mso-width-alt:12982;
 width:266pt'>
 <col class=xl26 width=89 span=3 style='mso-width-source:userset;mso-width-alt:
 3254;width:67pt'>
 <col class=xl26 width=68 span=251 style='mso-width-source:userset;mso-width-alt:
 2486;width:51pt'>

<rw:foreach id="foreach" src="g_rec_date">

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 width=122 style='height:12.75pt;width:92pt'></td>
  <td class=xl32 width=355 style='width:266pt'></td>
  <td class=xl25 colspan=3 width=267 style='mso-ignore:colspan;width:201pt'>Average
  Speeds (km/hr) on <rw:field id="field" src="rec_date"> &Field </rw:field></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl27 style='height:12.75pt'></td>
  <td class=xl29></td>
  <td class=xl26 colspan=3 style='mso-ignore:colspan'>Report Printed Date:
  <rw:field id="CurrentDate" src="CurrentDate" />
</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl27 style='height:12.75pt'></td>
  <td class=xl29></td>
  <td colspan=3 class=xl26 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl27 style='height:12.75pt'></td>
  <td class=xl29></td>
  <td colspan=3 class=xl26 style='mso-ignore:colspan'></td>
 </tr>
 <tr class=xl28 height=21 style='height:15.75pt'>
  <td height=21 class=xl30 style='height:15.75pt'>Route No.</td>
  <td class=xl33 width=355 style='border-left:none;width:266pt'>Description</td>
  <td class=xl31 style='border-left:none'>AM</td>
  <td class=xl31 style='border-left:none'>OP2</td>
  <td class=xl31 style='border-left:none'>PM</td>
 </tr>

<rw:foreach id="foreach1" src="g_route_no">

 <tr height=34 style='height:25.5pt'>
  <td height=34 class=xl34 style='height:25.5pt;border-top:none'><rw:field id="field1" src="route_no"> &Field </rw:field></td>
  <td class=xl35 width=355 style='border-top:none;border-left:none;width:266pt'><rw:field id="field2" src="route_desc"> &Field </rw:field></td>
  <td class=xl36 align=right style='border-top:none;border-left:none' x:num><rw:field id="field3" src="am_speed"> &Field </rw:field></td>
  <td class=xl36 align=right style='border-top:none;border-left:none' x:num><rw:field id="field4" src="op_speed"> &Field </rw:field></td>
  <td class=xl36 align=right style='border-top:none;border-left:none' x:num><rw:field id="field5" src="pm_speed"> &Field </rw:field></td>
 </tr>
 
<![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=122 style='width:92pt'></td>
  <td width=355 style='width:266pt'></td>
  <td width=89 style='width:67pt'></td>
  <td width=89 style='width:67pt'></td>
  <td width=89 style='width:67pt'></td>
 </tr>
 <![endif]>
</rw:foreach>

</rw:foreach>

</table>

</body>

</html>

</rw:report> 

