<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="tm5.7_zcha" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TM5.7_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_EDATE" datatype="date" precision="10"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SDATE" datatype="date" precision="10"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ETIME" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_STIME" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_configdate" datatype="date" precision="10"
     inputMask="dd/mm/yyyy hh24:mi:ss " defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ds" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[SELECT ROWNUM,  ALT_ROUTE_LOC,ROUTE_DESC, SPEED
FROM (SELECT ALT_ROUTE_LOC,ROUTE_DESC, SPEED 
FROM TM57 ORDER BY alt_route_loc,route_desc)]]>
      </select>
      <displayInfo x="1.85413" y="0.91663" width="0.69995" height="0.19995"/>
      <group name="G_ROUTE">
        <displayInfo x="1.42578" y="1.61658" width="1.55676" height="0.94336"
        />
        <dataItem name="ROWNUM" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
        </dataItem>
        <dataItem name="ALT_ROUTE_LOC" datatype="vchar2" columnOrder="18"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="ALT_ROUTE_LOC"
           descriptiveExpression="ALT_ROUTE_LOC" order="2" width="100"/>
        </dataItem>
        <dataItem name="ROUTE_DESC" datatype="vchar2" columnOrder="19"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="ROUTE_DESC"
           descriptiveExpression="ROUTE_DESC" order="3" width="100"/>
        </dataItem>
        <dataItem name="SPEED" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="SPEED" descriptiveExpression="SPEED"
           order="4" oracleDatatype="number" width="22" scale="1"
           precision="4"/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  erp.traffic_scan_5_7(:p_configdate,:p_ds,:p_sdate,:p_edate,:p_stime,:p_etime);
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
	mso-font-charset:0;}
.xl25
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl26
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl27
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl28
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl29
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl30
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl31
	{mso-style-parent:style0;
	white-space:normal;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>Sheet1</x:Name>
    <x:WorksheetOptions>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:PaperSizeIndex>9</x:PaperSizeIndex>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>14</x:ActiveRow>
       <x:ActiveCol>1</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
   <x:ExcelWorksheet>
    <x:Name>Sheet2</x:Name>
    <x:WorksheetOptions>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
   <x:ExcelWorksheet>
    <x:Name>Sheet3</x:Name>
    <x:WorksheetOptions>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>8085</x:WindowHeight>
  <x:WindowWidth>15180</x:WindowWidth>
  <x:WindowTopX>120</x:WindowTopX>
  <x:WindowTopY>90</x:WindowTopY>
  <x:AcceptLabelsInFormulas/>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
 <x:ExcelName>
  <x:Name>HTML_CodePage</x:Name>
  <x:Hidden/>
  <x:Formula>=1252</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Control</x:Name>
  <x:Hidden/>
  <x:Formula>={&quot;'Sheet1'!$B$1:$E$7&quot;}</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Description</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Email</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Header</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LastUpdate</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;28/08/2003&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LineAfter</x:Name>
  <x:Hidden/>
  <x:Formula>=FALSE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LineBefore</x:Name>
  <x:Hidden/>
  <x:Formula>=FALSE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Name</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;Land Transport Authority&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OBDlg2</x:Name>
  <x:Hidden/>
  <x:Formula>=TRUE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OBDlg4</x:Name>
  <x:Hidden/>
  <x:Formula>=TRUE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OS</x:Name>
  <x:Hidden/>
  <x:Formula>=0</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_PathFile</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;Z:\Shirleen\excel\TM5.7.htm&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Title</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;TM5&quot;</x:Formula>
 </x:ExcelName>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=560 style='border-collapse:
 collapse;width:500pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:4000;width:80pt'>
 <col width=260 style='mso-width-source:userset;mso-width-alt:8600;width:200pt'>
 <col width=160 style='mso-width-source:userset;mso-width-alt:6000;width:130pt'>
 <col width=52 style='mso-width-source:userset;mso-width-alt:1901;width:39pt'>
 <tr height=17 style='height:12.75pt'>
  <td colspan=3 height=17 class=xl29 width=420 style='height:12.75pt;
  width:400pt'>TRAFFIC SCAN ROUTES - PHASE 2B MONITORING POINTS</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td class=xl24>Time Period</td>
  <td class=xl24>From: <rw:field id="p_stime" src="p_stime"> &Field </rw:field></td>
  <td class=xl24>To:   <rw:field id="p_etime" src="p_etime"> &Field </rw:field></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td class=xl24>Date</td>
  <td class=xl24>From: <rw:field id="p_sdate" src="p_sdate"> &Field </rw:field></td>
  <td class=xl24>To:   <rw:field id="p_edate" src="p_edate"> &Field </rw:field></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl25 style='height:12.75pt'>S/No</td>
  <td class=xl26>Routes</td>
  <td class=xl26>Average Speed(kph)</td>
 </tr>
<rw:foreach id="g_route" src="g_route">

<tr style='mso-height-source:userset'>
  <td class=xl30 ><rw:field id="rownum" src="rownum"> &Field </rw:field></td>
  <td class=xl28 ><rw:field id="route_desc" src="route_desc"> &Field </rw:field></td>
  <td class=xl28 ><rw:field id="SPEED" src="SPEED"> &Field </rw:field></td>
  <td class=xl24></td>
 </tr>
</rw:foreach>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 class=xl31 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 class=xl31 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 class=xl31 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=208 style='width:156pt'></td>
  <td width=207 style='width:155pt'></td>
  <td width=120 style='width:90pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
