<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM5.5_zcha" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="PAGE" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_EWAY" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_PEAK" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ds" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_configdate" datatype="date" precision="10"
     inputMask=" dd/mm/yyyy hh24:mi:ss" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_sdate" datatype="date" precision="10"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_edate" datatype="date" precision="10"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_d_selected" datatype="character" width="100"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT 
to_date(TM55.YYYYMM,'yyyymm') yyyymm_date,
to_char(to_date(TM55.YYYYMM,'yyyymm'),'Month yyyy') yyyymm,
TM55.DIR_ID,
TM55.STRETCH, 
TM55.SPEED, 
TM55.LOS,
TM55.CLASS_NO,
TM55.SEQ_NO
FROM TM55 
where TM55.DIR_ID=1
order by TM55.SEQ_NO]]>
      </select>
      <displayInfo x="0.92700" y="0.03125" width="0.69995" height="0.19995"/>
      <group name="G_YYYYMM_01">
        <displayInfo x="0.57117" y="0.56250" width="1.40796" height="0.77246"
        />
        <dataItem name="dir_id" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="TM55.DIR_ID"
           descriptiveExpression="DIR_ID" order="3" oracleDatatype="number"
           width="22" precision="1"/>
        </dataItem>
        <dataItem name="yyyymm_date" datatype="date" oracleDatatype="date"
         columnOrder="25" width="9" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor
           expression="to_date ( TM55.YYYYMM , &apos;yyyymm&apos; )"
           descriptiveExpression="YYYYMM_DATE" order="1" width="9"/>
        </dataItem>
        <dataItem name="YYYYMM" datatype="vchar2" columnOrder="21" width="14"
         defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor
           expression="to_char ( to_date ( TM55.YYYYMM , &apos;yyyymm&apos; ) , &apos;Month yyyy&apos; )"
           descriptiveExpression="YYYYMM" order="2" width="14"/>
        </dataItem>
      </group>
      <group name="G_SPEED_01">
        <displayInfo x="0.56104" y="1.54126" width="1.44092" height="1.11426"
        />
        <dataItem name="SEQ_NO" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM55.SEQ_NO"
           descriptiveExpression="SEQ_NO" order="8" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="STRETCH" datatype="vchar2" columnOrder="18"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM55.STRETCH"
           descriptiveExpression="STRETCH" order="4" width="100"/>
        </dataItem>
        <dataItem name="SPEED" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM55.SPEED"
           descriptiveExpression="SPEED" order="5" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="LOS" datatype="vchar2" columnOrder="20" width="3"
         defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="TM55.LOS" descriptiveExpression="LOS"
           order="6" width="3"/>
        </dataItem>
        <dataItem name="CLASS_NO" datatype="vchar2" columnOrder="23" width="5"
         defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM55.CLASS_NO"
           descriptiveExpression="CLASS_NO" order="7" width="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT 
to_date(TM55.YYYYMM,'yyyymm') yyyymm1_date,
to_char(to_date(TM55.YYYYMM,'yyyymm'),'Month yyyy') yyyymm1,
TM55.DIR_ID,
TM55.STRETCH, 
TM55.SPEED, 
TM55.LOS,
TM55.CLASS_NO,
TM55.SEQ_NO
FROM TM55 
where TM55.DIR_ID=2
order by TM55.SEQ_NO]]>
      </select>
      <displayInfo x="3.00989" y="0.05200" width="0.69995" height="0.19995"/>
      <group name="G_YYYYMM_02">
        <displayInfo x="2.74878" y="0.56226" width="1.22339" height="0.77246"
        />
        <dataItem name="DIR_ID1" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="TM55.DIR_ID"
           descriptiveExpression="DIR_ID" order="3" oracleDatatype="number"
           width="22" precision="1"/>
        </dataItem>
        <dataItem name="yyyymm1_date" datatype="date" oracleDatatype="date"
         columnOrder="32" width="9" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor
           expression="to_date ( TM55.YYYYMM , &apos;yyyymm&apos; )"
           descriptiveExpression="YYYYMM1_DATE" order="1" width="9"/>
        </dataItem>
        <dataItem name="yyyymm1" datatype="vchar2" columnOrder="33" width="14"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor
           expression="to_char ( to_date ( TM55.YYYYMM , &apos;yyyymm&apos; ) , &apos;Month yyyy&apos; )"
           descriptiveExpression="YYYYMM1" order="2" width="14"/>
        </dataItem>
      </group>
      <group name="G_SPEED_02">
        <displayInfo x="2.56226" y="1.62646" width="1.55212" height="1.11426"
        />
        <dataItem name="SEQ_NO1" oracleDatatype="number" columnOrder="31"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM55.SEQ_NO"
           descriptiveExpression="SEQ_NO" order="8" oracleDatatype="number"
           width="22" precision="3"/>
        </dataItem>
        <dataItem name="STRETCH1" datatype="vchar2" columnOrder="27"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM55.STRETCH"
           descriptiveExpression="STRETCH" order="4" width="100"/>
        </dataItem>
        <dataItem name="SPEED1" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM55.SPEED"
           descriptiveExpression="SPEED" order="5" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="LOS1" datatype="vchar2" columnOrder="29" width="3"
         defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="TM55.LOS" descriptiveExpression="LOS"
           order="6" width="3"/>
        </dataItem>
        <dataItem name="CLASS_NO1" datatype="vchar2" columnOrder="30"
         width="5" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM55.CLASS_NO"
           descriptiveExpression="CLASS_NO" order="7" width="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[select distinct dir_desc dir_desc1
from tm55 
where dir_id=1
]]>
      </select>
      <displayInfo x="0.93726" y="2.87488" width="0.69995" height="0.19995"/>
      <group name="G_dir_desc1">
        <displayInfo x="0.68542" y="3.26270" width="1.09998" height="0.77246"
        />
        <dataItem name="dir_desc1" datatype="vchar2" columnOrder="34"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="DIR_DESC"/>
          <dataDescriptor expression="dir_desc"
           descriptiveExpression="DIR_DESC1" order="1" width="20"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select>
      <![CDATA[select distinct dir_desc dir_desc2
from tm55 
where dir_id=2
]]>
      </select>
      <displayInfo x="3.06274" y="2.88513" width="0.69995" height="0.19995"/>
      <group name="G_dir_desc2">
        <displayInfo x="2.84778" y="3.34570" width="1.15051" height="0.77246"
        />
        <dataItem name="dir_desc2" datatype="vchar2" columnOrder="35"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="DIR_DESC1"/>
          <dataDescriptor expression="dir_desc"
           descriptiveExpression="DIR_DESC2" order="1" width="20"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_6">
      <select>
      <![CDATA[SELECT distinct TM55.SEQ_NO,TM55.STRETCH
FROM TM55 
where TM55.DIR_ID=1
ORDER BY TM55.SEQ_NO]]>
      </select>
      <displayInfo x="5.30212" y="0.89587" width="0.69995" height="0.19995"/>
      <group name="G_STRETCH11">
        <displayInfo x="4.95020" y="1.46045" width="1.24548" height="0.60156"
        />
        <dataItem name="SEQ_NO2" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TM55.SEQ_NO"
           descriptiveExpression="SEQ_NO" order="1" width="22" precision="3"/>
        </dataItem>
        <dataItem name="STRETCH3" datatype="vchar2" columnOrder="36"
         width="50" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM55.STRETCH"
           descriptiveExpression="STRETCH" order="2" width="50"/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  erp.los_5_5(:p_configdate,:P_ds,:p_eway,:p_peak,:p_sdate,:p_edate,:p_d_selected);
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate templateName="rwbeige"/>
</report>
</rw:objects>


<html xmlns:v="urn:schemas-microsoft-com:vml"
xmlns:o="urn:schemas-microsoft-com:office:office"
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
	padding:0px;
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
	font-family:"Times New Roman", serif;
	mso-font-charset:0;}
.xl25
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
.xl26
	{mso-style-parent:style0;
	font-weight:700;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;}
.xl27
	{mso-style-parent:style0;
	text-decoration:underline;
	text-underline-style:single;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;}
.xl28
	{mso-style-parent:style0;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	border:.5pt solid windowtext;
	background:#339966;
	mso-pattern:auto none;}
.xl29
	{mso-style-parent:style0;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:left;
	border:.5pt solid windowtext;
	background:yellow;
	mso-pattern:auto none;}
	
.xl30
	{mso-style-parent:style0;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	border:.5pt solid windowtext;
	background:#FF6600;
	mso-pattern:#FF9900 none;}
.xl31
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	background:silver;
	mso-pattern:auto none;}
.xl32
	{mso-style-parent:style0;
	font-weight:700;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl33
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl34
	{mso-style-parent:style0;
	font-weight:700;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:none;}
.xl35
	{mso-style-parent:style0;
	font-weight:700;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl36
	{mso-style-parent:style0;
	font-weight:700;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;}
.xl37
	{mso-style-parent:style0;
	font-weight:700;
	text-decoration:underline;
	text-underline-style:single;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl38
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl39
	{mso-style-parent:style0;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	white-space:normal;
    mso-rotate:90;}

.xl40
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl41
	{mso-style-parent:style0;
	font-size:7.0pt;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;}
.xl42
	{mso-style-parent:style0;
	font-size:7.0pt;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>Sheet1</x:Name>
    <x:WorksheetOptions>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>16</x:ActiveRow>
       <x:ActiveCol>9</x:ActiveCol>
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
  <x:WindowHeight>9345</x:WindowHeight>
  <x:WindowWidth>15180</x:WindowWidth>
  <x:WindowTopX>120</x:WindowTopX>
  <x:WindowTopY>60</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]--><!--[if gte mso 9]><xml>
 <o:shapedefaults v:ext="edit" spidmax="2049"/>
</xml><![endif]--><!--[if gte mso 9]><xml>
 <o:shapelayout v:ext="edit">
  <o:idmap v:ext="edit" data="1"/>
 </o:shapelayout></xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=1400 style='border-collapse:
 collapse;table-layout:fixed;width:11200pt'>
 <col width=64 style='width:48pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:4000;width:80pt'>
 <col width=75 span=20 style='mso-width-source:userset;mso-width-alt:2742;width:56pt'>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=6 class=xl37>LOS on <rw:field id="P_EWAY" src="P_EWAY"> &Field </rw:field> during the peak period (<rw:field id="P_PEAK" src="P_PEAK"> &Field </rw:field>)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=9 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl25></td>
  <rw:foreach id="g_dir_desc1" src="g_dir_desc1">
    <td colspan=4 class=xl33><rw:field id="dir_desc1" src="dir_desc1"> &Field </rw:field> </td>
  </rw:foreach>
  <td height=17 class=xl25 width=75 style='height:12.75pt;width:56pt'><!--[if gte vml 1]><v:line
   id="_x0000_s1025" style='position:absolute;z-index:1' from="3pt,6pt" to="42.75pt,6pt"
   strokecolor="windowText [64]" o:insetmode="auto">
   <v:stroke endarrow="block"/>
   <x:ClientData ObjectType="Line">
    <x:AutoFill>False</x:AutoFill>
   </x:ClientData>
  </v:line><![endif]--><![if !vml]><span style='mso-ignore:vglayout'>
  <table cellpadding=0 cellspacing=0>
   <tr>
    <td width=3 height=2></td>
   </tr>
   <tr>
    <td></td>
    <td><img width=57 height=14 src="./Page_files/image001.gif" v:shapes="_x0000_s1025"></td>
    <td width=15></td>
   </tr>
   <tr>
    <td height=1></td>
   </tr>
  </table>
  </span><![endif]><!--[if !mso & vml]><span style='width:56.25pt;height:12.75pt'></span><![endif]--></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="g_yyyymm_01" src="g_yyyymm_01">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl35></td>

 <rw:foreach id="g_speed_011" src="g_speed_01">
  <td class=xl38 x:num><rw:field id="SPEED" src="SPEED"> &Field </rw:field></td>
 </rw:foreach>

  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl32><rw:field id="yyyymm" src="yyyymm"> &Field </rw:field></td>

 <rw:foreach id="g_speed_012" src="g_speed_01">
<td class=<rw:field id="class_no" src="class_no"> &Field </rw:field> style='text-align:center'>
<rw:field id="LOS" src="LOS"> &Field </rw:field></td>
 
 </rw:foreach>
 
 <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=68 style='height:51.0pt'>
  <td height=68 style='height:51.0pt'></td>
  <td class=xl40></td>

<rw:foreach id="G_STRETCH11" src="G_STRETCH11">

  <td class=xl39 width=75 style='width:56pt'><rw:field id="STRETCH3" src="STRETCH3"> &Field </rw:field></td>

</rw:foreach>

 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_YYYYMM_02" src="G_YYYYMM_02">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl35></td>

<rw:foreach id="G_SPEED_021" src="G_SPEED_02">
  <td class=xl38 x:num><rw:field id="SPEED1" src="SPEED1"> &Field </rw:field></td>
</rw:foreach>

  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl32><rw:field id="YYYYMM1" src="YYYYMM1"> &Field </rw:field></td>

<rw:foreach id="G_SPEED_022" src="G_SPEED_02">
<td class=<rw:field id="class_no1" src="class_no1"> &Field </rw:field> style='text-align:center'>
<rw:field id="LOS1" src="LOS1"> &Field </rw:field></td>

</rw:foreach>

 <td colspan=2 style='mso-ignore:colspan'></td>
</tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24></td>
  <td class=xl34 style='border-top:none'>&nbsp;</td>
  <td class=xl34 style='border-top:none'>&nbsp;</td>
  <td class=xl34 style='border-top:none'>&nbsp;</td>
  <td class=xl34 style='border-top:none'>&nbsp;</td>
  <td class=xl34 style='border-top:none'>&nbsp;</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 style='height:12.75pt;mso-ignore:colspan'></td>
 <rw:foreach id="g_dir_desc2" src="g_dir_desc2">
  <td colspan=4 class=xl35><rw:field id="dir_desc2" src="dir_desc2"> &Field </rw:field></td>
 </rw:foreach> 
 <td height=17 class=xl36 width=75 style='height:12.75pt;width:56pt'><!--[if gte vml 1]><v:line
   id="_x0000_s1030" style='position:absolute;flip:x;z-index:2' from="6pt,6pt"
   to="41.25pt,6pt" strokecolor="windowText [64]" o:insetmode="auto">
   <v:stroke endarrow="block"/>
   <x:ClientData ObjectType="Line">
    <x:AutoFill>False</x:AutoFill>
   </x:ClientData>
  </v:line><![endif]--><![if !vml]><span style='mso-ignore:vglayout'>
  <table cellpadding=0 cellspacing=0>
   <tr>
    <td width=7 height=2></td>
   </tr>
   <tr>
    <td></td>
    <td><img width=50 height=14 src="./Page_files/image002.gif" v:shapes="_x0000_s1030"></td>
    <td width=18></td>
   </tr>
   <tr>
    <td height=1></td>
   </tr>
  </table>
  </span><![endif]><!--[if !mso & vml]><span style='width:56.25pt;height:12.75pt'></span><![endif]--></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26>Legend</td>
  <td colspan=7 class=xl24 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl27>Speed</td>
  <td class=xl27></td>
  <td class=xl27 colspan=2 style='mso-ignore:colspan'>Level of Service (LOS)</td>
  <td class=xl27 colspan=2 style='mso-ignore:colspan'>Interpretation</td>
  <td class=xl27>Colour</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=6 class=xl27 style='mso-ignore:colspan'></td>
  <td class=xl24></td>
  <td class=xl27></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>&gt; 65 kph</td>
  <td class=xl24></td>
  <td class=xl24>A-C</td>
  <td class=xl24></td>
  <td class=xl24 colspan=2 style='mso-ignore:colspan'>Free &amp; Stable Flow</td>
  <td class=xl28>&nbsp;</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>45-65 kph</td>
  <td class=xl24></td>
  <td class=xl24>D-E</td>
  <td class=xl24></td>
  <td class=xl24 colspan=2 style='mso-ignore:colspan'>Saturated Flow</td>
  <td class=xl29 style='border-top:none'>&nbsp;</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>&lt;45 kph</td>
  <td class=xl24></td>
  <td class=xl24>F</td>
  <td class=xl24></td>
  <td class=xl24 colspan=2 style='mso-ignore:colspan'>Stop-Start Conditions</td>
  <td class=xl30 style='border-top:none'>&nbsp;</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=4 class=xl24 style='mso-ignore:colspan'></td>
  <td class=xl24 colspan=2 style='mso-ignore:colspan'>No data collected</td>
  <td class=xl31 style='border-top:none'>&nbsp;</td>
 </tr>
 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=100 style='width:80pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
