<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>

<!--
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM5_11_SPEED_CAT" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TM5_11_SPEED_CAT" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="p_selecteddate" datatype="date" precision="10"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="RDversion" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[select rec_date,category,am_speed,op_speed,pm_speed 
from tm5_11_speed_cat order by category]]>
      </select>
      <displayInfo x="2.31250" y="0.66663" width="0.69995" height="0.19995"/>
      <group name="G_1">
        <displayInfo x="3.44165" y="1.11768" width="1.20422" height="0.43066"
        />
        <dataItem name="rec_date" datatype="date" oracleDatatype="date"
         columnOrder="13" width="9" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="rec_date"
           descriptiveExpression="REC_DATE" order="1" oracleDatatype="date"
           width="9"/>
        </dataItem>
      </group>
      <group name="G_rec_date">
        <displayInfo x="2.51416" y="2.35608" width="1.17126" height="1.11426"
        />
        <dataItem name="category" datatype="vchar2" columnOrder="14"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="category"
           descriptiveExpression="CATEGORY" order="2" width="20"/>
        </dataItem>
        <dataItem name="am_speed" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="am_speed"
           descriptiveExpression="AM_SPEED" order="3" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="op_speed" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="op_speed"
           descriptiveExpression="OP_SPEED" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="pm_speed" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="pm_speed"
           descriptiveExpression="PM_SPEED" order="5" oracleDatatype="number"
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
  ERP.travel_time_5_11(:P_selecteddate,:RDversion);
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate templateName="rwbeige"/>
</report>
</rw:objects>
-->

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
  <o:Created>2003-10-23T02:49:00Z</o:Created>
  <o:LastSaved>2003-10-28T06:23:17Z</o:LastSaved>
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
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;}
.xl26
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;}
.xl27
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;}
.xl28
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl29
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl30
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border:.5pt solid windowtext;}
.xl31
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;
	border:.5pt solid windowtext;}
.xl32
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#FFFF99;
	mso-pattern:auto none;}
.xl33
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#FFFF99;
	mso-pattern:auto none;}
.xl34
	{mso-style-parent:style0;
	color:black;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#33CCCC;
	mso-pattern:auto none;}
.xl35
	{mso-style-parent:style0;
	color:black;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#33CCCC;
	mso-pattern:auto none;}
.xl36
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#33CCCC;
	mso-pattern:auto none;}
.xl37
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#33CCCC;
	mso-pattern:auto none;}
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
       <x:ActiveRow>12</x:ActiveRow>
       <x:ActiveCol>4</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>9030</x:WindowHeight>
  <x:WindowWidth>12810</x:WindowWidth>
  <x:WindowTopX>360</x:WindowTopX>
  <x:WindowTopY>60</x:WindowTopY>
  <x:AcceptLabelsInFormulas/>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple class=xl25>

<table x:str border=0 cellpadding=0 cellspacing=0 width=580 style='border-collapse:
 collapse;table-layout:fixed;width:435pt'>
 <col class=xl25 width=64 style='width:48pt'>
 <col class=xl26 width=191 style='mso-width-source:userset;mso-width-alt:6985;
 width:143pt'>
 <col class=xl25 width=121 style='mso-width-source:userset;mso-width-alt:4425;
 width:91pt'>
 <col class=xl25 width=68 span=253 style='mso-width-source:userset;mso-width-alt:
 2486;width:51pt'>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 width=64 style='height:12.75pt;width:48pt'></td>
  <td colspan=2 class=xl28 width=312 style='width:234pt'>Trends of Car's Travel
  Speed Report</td>
  <td class=xl24 width=68 style='width:51pt'></td>
  <td class=xl24 width=68 style='width:51pt'></td>
  <td class=xl24 width=68 style='width:51pt'></td>
 </tr>


<tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt'></td>
  <td colspan=2 class=xl29>Report Printed Date: <rw:field id="CurrentDate" src="CurrentDate" />
  </td>
  <td colspan=3 class=xl26 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="foreach" src="g_1">

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt'></td>
  <td class=xl26></td>
  <td colspan=4 class=xl25 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt'></td>
  <td class=xl26></td>
  <td colspan=4 class=xl25 style='mso-ignore:colspan'></td>
 </tr>
 <tr class=xl27 height=21 style='height:15.75pt'>
  <td height=21 class=xl27 style='height:15.75pt'></td>
  <td colspan=2 class=xl36 style='border-right:.5pt solid black'>Average Speeds
  (km/hr) on <rw:field id="field" src="rec_date"> &Field </rw:field></td>
  <td colspan=3 class=xl27 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="foreach1" src="g_rec_date">

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt'></td>
  <td colspan=2 class=xl32 style='border-right:.5pt solid black'><rw:field id="field1" src="category"> &Field </rw:field></td>
  <td colspan=3 class=xl25 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt'></td>
  <td class=xl30 style='border-top:none'>Morning Peak</td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field2" src="am_speed"> &Field </rw:field></td>
  <td colspan=3 class=xl25 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt'></td>
  <td class=xl30 style='border-top:none'>Evening Peak</td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field3" src="pm_speed"> &Field </rw:field></td>
  <td colspan=3 class=xl25 style='mso-ignore:colspan'></td>
 </tr>

</rw:foreach>


 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt'></td>
  <td class=xl26></td>
  <td colspan=4 class=xl25 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt'></td>
  <td class=xl26></td>
  <td colspan=4 class=xl25 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt'></td>
  <td class=xl26></td>
  <td colspan=4 class=xl25 style='mso-ignore:colspan'></td>
 </tr>
 <tr class=xl27 height=21 style='height:15.75pt'>
  <td height=21 class=xl27 style='height:15.75pt'></td>
  <td colspan=2 class=xl34 style='border-right:.5pt solid black'>(Off-Peak :
  2:00pm-3:00pm)</td>
  <td colspan=3 class=xl27 style='mso-ignore:colspan'></td>
 </tr>
 <tr class=xl27 height=21 style='height:15.75pt'>
  <td height=21 class=xl27 style='height:15.75pt'></td>
  <td colspan=2 class=xl34 style='border-right:.5pt solid black'>Average Speeds
  (km/hr) on <rw:field id="field4" src="rec_date"> &Field </rw:field></td>
  <td colspan=3 class=xl27 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="foreach2" src="g_rec_date">

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt'></td>
  <td class=xl30 style='border-top:none'><rw:field id="field5" src="category"> &Field </rw:field></td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field6" src="op_speed"> &Field </rw:field></td>
  <td colspan=3 class=xl25 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach> 

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=191 style='width:143pt'></td>
  <td width=121 style='width:91pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
 </tr>
 <![endif]>

</rw:foreach> 

</table>

</body>

</html>

<!--
</rw:report> 
-->
