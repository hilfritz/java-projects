<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<!--
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM5_11_MIN_MAX_SPEED_CAT" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TM5_11_MIN_MAX_SPEED_CAT" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="p_selecteddate" datatype="date" precision="10"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="RDversion" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[select category,rec_date,am_avg_speed,am_min_speed,am_max_speed,
op_avg_speed,op_min_speed,op_max_speed,
pm_avg_speed,pm_min_speed,pm_max_speed
from tm5_11_min_max_speed_cat
order by rec_date,category]]>
      </select>
      <displayInfo x="2.41675" y="0.51050" width="0.69995" height="0.19995"/>
      <group name="G_rec_date">
        <displayInfo x="2.99341" y="1.28857" width="2.08118" height="0.43066"
        />
        <dataItem name="rec_date" datatype="date" oracleDatatype="date"
         columnOrder="14" width="9" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="rec_date"
           descriptiveExpression="REC_DATE" order="2" oracleDatatype="date"
           width="9"/>
        </dataItem>
      </group>
      <group name="G_category">
        <displayInfo x="3.61865" y="2.08545" width="2.04822" height="2.31055"
        />
        <dataItem name="op_avg_speed" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="op_avg_speed"
           descriptiveExpression="OP_AVG_SPEED" order="6"
           oracleDatatype="number" width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="op_min_speed" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="op_min_speed"
           descriptiveExpression="OP_MIN_SPEED" order="7"
           oracleDatatype="number" width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="op_max_speed" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="op_max_speed"
           descriptiveExpression="OP_MAX_SPEED" order="8"
           oracleDatatype="number" width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="pm_avg_speed" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="pm_avg_speed"
           descriptiveExpression="PM_AVG_SPEED" order="9"
           oracleDatatype="number" width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="pm_min_speed" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="pm_min_speed"
           descriptiveExpression="PM_MIN_SPEED" order="10"
           oracleDatatype="number" width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="pm_max_speed" oracleDatatype="number" columnOrder="23"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="pm_max_speed"
           descriptiveExpression="PM_MAX_SPEED" order="11"
           oracleDatatype="number" width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="category" datatype="vchar2" columnOrder="13"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="category"
           descriptiveExpression="CATEGORY" order="1" width="20"/>
        </dataItem>
        <dataItem name="am_avg_speed2" oracleDatatype="number"
         columnOrder="15" width="22" defaultWidth="60000"
         defaultHeight="10000">
          <dataDescriptor expression="am_avg_speed"
           descriptiveExpression="AM_AVG_SPEED" order="3"
           oracleDatatype="number" width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="am_min_speed2" oracleDatatype="number"
         columnOrder="16" width="22" defaultWidth="60000"
         defaultHeight="10000">
          <dataDescriptor expression="am_min_speed"
           descriptiveExpression="AM_MIN_SPEED" order="4"
           oracleDatatype="number" width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="am_max_speed2" oracleDatatype="number"
         columnOrder="17" width="22" defaultWidth="60000"
         defaultHeight="10000">
          <dataDescriptor expression="am_max_speed"
           descriptiveExpression="AM_MAX_SPEED" order="5"
           oracleDatatype="number" width="22" scale="1" precision="4"/>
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
  <o:Created>2003-10-23T02:46:29Z</o:Created>
  <o:LastSaved>2003-10-28T06:49:50Z</o:LastSaved>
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
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;}
.xl25
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;}
.xl26
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;}
.xl27
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl28
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl29
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border:.5pt solid windowtext;}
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
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;}
.xl33
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;}
.xl34
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:right;
	vertical-align:middle;
	border:.5pt solid windowtext;}
.xl35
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
.xl36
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
.xl37
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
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
       <x:ActiveRow>10</x:ActiveRow>
       <x:ActiveCol>1</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>9030</x:WindowHeight>
  <x:WindowWidth>14670</x:WindowWidth>
  <x:WindowTopX>360</x:WindowTopX>
  <x:WindowTopY>60</x:WindowTopY>
  <x:AcceptLabelsInFormulas/>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple class=xl24>

<table x:str border=0 cellpadding=0 cellspacing=0 width=792 style='border-collapse:
 collapse;table-layout:fixed;width:594pt'>
 <col class=xl24 width=64 style='width:48pt'>
 <col class=xl25 width=320 style='mso-width-source:userset;mso-width-alt:11702;
 width:240pt'>
 <col class=xl24 width=75 span=3 style='mso-width-source:userset;mso-width-alt:
 2742;width:56pt'>
 <col class=xl24 width=61 span=3 style='mso-width-source:userset;mso-width-alt:
 2230;width:46pt'>
 <col class=xl24 width=68 span=248 style='mso-width-source:userset;mso-width-alt:
 2486;width:51pt'>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 width=64 style='height:12.75pt;width:48pt'></td>
  <td colspan=7 class=xl27 width=728 style='width:546pt'>Min/Max Average Speed
  Report</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 style='height:12.75pt'></td>
  <td colspan=7 class=xl28>Report Printed Date: <rw:field id="CurrentDate" src="CurrentDate" />
</td>
 </tr>

<rw:foreach id="foreach3" src="g_rec_date">

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 style='height:12.75pt'></td>
  <td class=xl25></td>
  <td colspan=6 class=xl24 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 style='height:12.75pt'></td>
  <td class=xl25></td>
  <td colspan=6 class=xl24 style='mso-ignore:colspan'></td>
 </tr>
 <tr class=xl26 height=21 style='height:15.75pt'>
  <td height=21 class=xl26 style='height:15.75pt'></td>
  <td class=xl35>Average Speeds (km/hr) On <rw:field id="field12" src="rec_date"> &Field </rw:field></td>
  <td class=xl36 style='border-left:none'>AM</td>
  <td class=xl36 style='border-left:none'>OP</td>
  <td class=xl36 style='border-left:none'>PM</td>
  <td class=xl32 style='border-left:none'>&nbsp;</td>
  <td colspan=2 class=xl26 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="foreach4" src="g_category">

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 style='height:12.75pt'></td>
  <td class=xl30 style='border-top:none'><rw:field id="field13" src="category"> &Field </rw:field></td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field14" src="am_avg_speed2"> &Field </rw:field></td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field15" src="op_avg_speed"> &Field </rw:field></td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field16" src="pm_avg_speed"> &Field </rw:field></td>
  <td class=xl33 style='border-left:none'>&nbsp;</td>
  <td colspan=2 class=xl24 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 style='height:12.75pt'></td>
  <td class=xl25></td>
  <td colspan=6 class=xl24 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 style='height:12.75pt'></td>
  <td class=xl25></td>
  <td colspan=6 class=xl24 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 style='height:12.75pt'></td>
  <td class=xl25></td>
  <td colspan=6 class=xl24 style='mso-ignore:colspan'></td>
 </tr>
 <tr class=xl26 height=21 style='height:15.75pt'>
  <td height=21 class=xl26 style='height:15.75pt'></td>
  <td class=xl35>Min/Max Average Speed</td>
  <td colspan=2 class=xl37 style='border-left:none'>Morning</td>
  <td colspan=2 class=xl37 style='border-left:none'>Off-Peak</td>
  <td colspan=2 class=xl37 style='border-left:none'>Evening</td>
 </tr>

<tr class=xl26 height=21 style='height:15.75pt'>
  <td height=21 class=xl26 style='height:15.75pt'></td>
  <td class=xl29 style='border-top:none'>&nbsp;</td>
  <td class=xl34 style='border-top:none;border-left:none'>Min</td>
  <td class=xl34 style='border-top:none;border-left:none'>Max</td>
  <td class=xl34 style='border-top:none;border-left:none'>Min</td>
  <td class=xl34 style='border-top:none;border-left:none'>Max</td>
  <td class=xl34 style='border-top:none;border-left:none'>Min</td>
  <td class=xl34 style='border-top:none;border-left:none'>Max</td>
 </tr>

<rw:foreach id="foreach5" src="g_category">

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl24 style='height:12.75pt'></td>
  <td class=xl30 style='border-top:none'><rw:field id="field17" src="category"> &Field </rw:field></td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field18" src="am_min_speed2"> &Field </rw:field></td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field19" src="am_max_speed2"> &Field </rw:field></td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field20" src="op_min_speed"> &Field </rw:field></td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field21" src="op_max_speed"> &Field </rw:field></td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field22" src="pm_min_speed"> &Field </rw:field></td>
  <td class=xl31 align=right style='border-top:none;border-left:none' x:num><rw:field id="field23" src="pm_max_speed"> &Field </rw:field></td>
 </tr>
</rw:foreach> 

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=320 style='width:240pt'></td>
  <td width=75 style='width:56pt'></td>
  <td width=75 style='width:56pt'></td>
  <td width=75 style='width:56pt'></td>
  <td width=61 style='width:46pt'></td>
  <td width=61 style='width:46pt'></td>
  <td width=61 style='width:46pt'></td>
 </tr>
 <![endif]>

</rw:foreach>

</table>

</body>

</html>



<!--
</rw:report> 
-->
