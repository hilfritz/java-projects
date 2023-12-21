<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM_LOSMajorExway" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="PAGE" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_EWAY" datatype="character" width="10" precision="10"
     initialValue="AYE" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ds" datatype="character" width="20" precision="20"
     initialValue="EMAS" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_configdate" datatype="character" width="19" precision="19"
      defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_sdate" datatype="date" precision="10"
     initialValue="01/06/2011" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_edate" datatype="date" precision="10"
     initialValue="01/06/2011" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="day" datatype="character" width="7" precision="7"
     initialValue="1111111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_stime" datatype="character" width="5"
     precision="5" initialValue="0000" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime" datatype="character" width="5"
     precision="5" initialValue="2300" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_inv" datatype="number" width="2" precision="2"
     initialValue="30" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="holiday" datatype="number" width="1" precision="1"
     initialValue="0" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="username" datatype="character" width="50"
     precision="50" initialValue="statadmin" defaultWidth="0"
     defaultHeight="0"/>
    <dataSource name="Q_4">
      <select>
      <![CDATA[select distinct dir_desc dir_desc1
from tm55 
where dir_id=1
]]>
      </select>
      <displayInfo x="7.53113" y="0.49988" width="0.69995" height="0.19995"/>
      <group name="G_dir_desc1">
        <displayInfo x="7.27930" y="0.88770" width="1.09998" height="0.77246"
        />
        <dataItem name="dir_desc1" datatype="vchar2" columnOrder="22"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Dir Desc1">
          <xmlSettings xmlTag="DIR_DESC"/>
          <dataDescriptor expression="dir_desc"
           descriptiveExpression="DIR_DESC1" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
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
      <displayInfo x="5.69824" y="0.46838" width="0.69995" height="0.19995"/>
      <group name="G_dir_desc2">
        <displayInfo x="5.48328" y="0.92896" width="1.15051" height="0.77246"
        />
        <dataItem name="dir_desc2" datatype="vchar2" columnOrder="23"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Dir Desc2">
          <xmlSettings xmlTag="DIR_DESC1"/>
          <dataDescriptor expression="dir_desc"
           descriptiveExpression="DIR_DESC2" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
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
      <displayInfo x="5.71863" y="1.97937" width="0.69995" height="0.19995"/>
      <group name="G_STRETCH11">
        <displayInfo x="5.36670" y="2.54395" width="1.24548" height="0.60156"
        />
        <dataItem name="SEQ_NO2" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Seq No2">
          <dataDescriptor expression="TM55.SEQ_NO"
           descriptiveExpression="SEQ_NO" order="1" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="STRETCH3" datatype="vchar2" columnOrder="24"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Stretch3">
          <dataDescriptor expression="TM55.STRETCH"
           descriptiveExpression="STRETCH" order="2" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT 
 TM55.time_period,
 TM55.DIR_ID,
 TM55.STRETCH, 
 TM55.SPEED, 
 TM55.LOS,
 TM55.CLASS_NO,
 TM55.SEQ_NO, 
  1 as DUMMY_NO        
 FROM TM55 
 where TM55.DIR_ID=1
 order by TM55.SEQ_NO]]>
      </select>
      <displayInfo x="0.73962" y="0.57288" width="0.69995" height="0.19995"/>
      <group name="G_1">
        <displayInfo x="0.21655" y="1.12708" width="2.21301" height="0.60156"
        />
        <dataItem name="time_period" datatype="vchar2" columnOrder="26"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Time Period">
          <dataDescriptor expression="TM55.time_period"
           descriptiveExpression="TIME_PERIOD" order="1" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="MaxDUMMY_NOPertime_period" source="DUMMY_NO"
         function="maximum" width="2" precision="38" reset="G_1"
         compute="report" defaultWidth="90000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Maximum:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_3">
        <displayInfo x="0.29468" y="1.90564" width="2.07751" height="1.45605"
        />
        <dataItem name="SEQ_NO" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="50000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Seq No">
          <dataDescriptor expression="TM55.SEQ_NO"
           descriptiveExpression="SEQ_NO" order="7" oracleDatatype="number"
           width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR_ID" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="30000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Dir Id">
          <dataDescriptor expression="TM55.DIR_ID"
           descriptiveExpression="DIR_ID" order="2" oracleDatatype="number"
           width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="STRETCH" datatype="vchar2" columnOrder="28"
         width="100" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Stretch">
          <dataDescriptor expression="TM55.STRETCH"
           descriptiveExpression="STRETCH" order="3" width="100"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SPEED" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Speed">
          <dataDescriptor expression="TM55.SPEED"
           descriptiveExpression="SPEED" order="4" oracleDatatype="number"
           width="22" scale="1" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LOS" datatype="vchar2" columnOrder="30" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Los">
          <dataDescriptor expression="TM55.LOS" descriptiveExpression="LOS"
           order="5" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLASS_NO" datatype="vchar2" columnOrder="31" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Class No">
          <dataDescriptor expression="TM55.CLASS_NO"
           descriptiveExpression="CLASS_NO" order="6" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="MaxDUMMY_NOPerSEQ_NO" source="DUMMY_NO"
         function="maximum" width="2" precision="38" reset="G_3"
         compute="report" defaultWidth="90000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Maximum:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_2">
        <displayInfo x="0.66956" y="3.51794" width="1.26501" height="0.43066"
        />
        <dataItem name="DUMMY_NO" oracleDatatype="number" columnOrder="40"
         width="2" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dummy No">
          <dataDescriptor expression="1" descriptiveExpression="DUMMY_NO"
           order="8" width="2" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT 
 TM55.time_period,
 TM55.DIR_ID,
 TM55.STRETCH,  
 TM55.SPEED, 
 TM55.LOS,
 TM55.CLASS_NO,
 TM55.SEQ_NO, 
 1 as DUMMY_NO  
 FROM TM55  
 where TM55.DIR_ID=2
 order by TM55.SEQ_NO]]>
      </select>
      <displayInfo x="3.01050" y="0.67712" width="0.69995" height="0.19995"/>
      <group name="G_4">
        <displayInfo x="2.78955" y="1.06458" width="2.33801" height="0.60156"
        />
        <dataItem name="time_period1" datatype="vchar2" columnOrder="33"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Time Period1">
          <dataDescriptor expression="TM55.time_period"
           descriptiveExpression="TIME_PERIOD" order="1" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="MaxDUMMY_NO1Pertime_period1" source="DUMMY_NO1"
         function="maximum" width="2" precision="38" reset="G_4"
         compute="report" defaultWidth="90000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Maximum:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_5">
        <displayInfo x="2.77917" y="1.78052" width="2.08801" height="1.45605"
        />
        <dataItem name="SEQ_NO1" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="50000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Seq No1">
          <dataDescriptor expression="TM55.SEQ_NO"
           descriptiveExpression="SEQ_NO" order="7" oracleDatatype="number"
           width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR_ID1" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="30000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Dir Id1">
          <dataDescriptor expression="TM55.DIR_ID"
           descriptiveExpression="DIR_ID" order="2" oracleDatatype="number"
           width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="STRETCH1" datatype="vchar2" columnOrder="35"
         width="100" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Stretch1">
          <dataDescriptor expression="TM55.STRETCH"
           descriptiveExpression="STRETCH" order="3" width="100"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SPEED1" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Speed1">
          <dataDescriptor expression="TM55.SPEED"
           descriptiveExpression="SPEED" order="4" oracleDatatype="number"
           width="22" scale="1" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LOS1" datatype="vchar2" columnOrder="37" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Los1">
          <dataDescriptor expression="TM55.LOS" descriptiveExpression="LOS"
           order="5" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLASS_NO1" datatype="vchar2" columnOrder="38"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Class No1">
          <dataDescriptor expression="TM55.CLASS_NO"
           descriptiveExpression="CLASS_NO" order="6" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="MaxDUMMY_NO1PerSEQ_NO1" source="DUMMY_NO1"
         function="maximum" width="2" precision="38" reset="G_5"
         compute="report" defaultWidth="90000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Maximum:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_time_period1">
        <displayInfo x="2.75317" y="3.40344" width="1.32751" height="0.43066"
        />
        <dataItem name="DUMMY_NO1" oracleDatatype="number" columnOrder="44"
         width="2" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dummy No1">
          <dataDescriptor expression="1" descriptiveExpression="DUMMY_NO"
           order="8" width="2" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="MaxDUMMY_NOPerReport" source="DUMMY_NO" function="maximum"
     width="2" precision="38" reset="report" compute="report"
     defaultWidth="90000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Maximum:">
      <displayInfo x="0.60425" y="0.05212" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_ewaydesc" source="cf_ewaydescformula" datatype="character"
     width="100" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="0.88538" y="0.45837" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="MaxDUMMY_NO1PerReport" source="DUMMY_NO1"
     function="maximum" width="2" precision="38" reset="report"
     compute="report" defaultWidth="90000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Maximum:">
      <displayInfo x="2.77905" y="0.05212" width="0.79993" height="0.19995"/>
    </summary>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  erp.los_5_5(:P_ds,:p_eway,:p_sdate,:p_edate,:day,:holiday,:p_stime,
	:P_etime,:p_inv,:username);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_ewaydescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_ewaydescFormula return Char is
l_desc char(100);	  
begin
	select decode(:p_eway,'TUN','CTE Tunnel',:p_eway) into l_desc from dual;
	return l_desc;

end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate versionFlags2="0" templateName="rwbeige"/>
  <reportWebSettings>
  <![CDATA[]]>
  </reportWebSettings>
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
	mso-protection:unlocked visible;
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
</xml>
<![endif]-->

<!--[if gte mso 9]><xml>
 <o:shapedefaults v:ext="edit" spidmax="2049"/>
</xml>
<![endif]-->

<!--[if gte mso 9]><xml>
 <o:shapelayout v:ext="edit">
  <o:idmap v:ext="edit" data="1"/>
 </o:shapelayout></xml>
<![endif]-->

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
  <td colspan=6 class=xl37>LOS on <rw:field id="P_EWAY" src="CF_ewaydesc"> &Field </rw:field> from <rw:field id="P_sdate" src="P_sdate"> &Field </rw:field> to <rw:field id="P_edate" src="P_edate"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=9 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl25></td>
  <rw:foreach id="g_dir_desc1" src="G_dir_desc1">
    <td colspan=4 class=xl33><rw:field id="dir_desc1" src="dir_desc1"> &Field </rw:field> </td>
  </rw:foreach>
  <td height=17 class=xl25 width=75 style='height:12.75pt;width:56pt'>

  <!--[if gte vml 1]>
     <v:line
   id="_x0000_s1025" style='position:absolute;z-index:1' from="3pt,6pt" to="42.75pt,6pt"
   strokecolor="windowText [64]" o:insetmode="auto">

     <v:stroke endarrow="block"/>
     <x:ClientData ObjectType="Line">
       <x:AutoFill>False</x:AutoFill>
     </x:ClientData>
     </v:line>
  <![endif]-->

  <![if !vml]><span style='mso-ignore:vglayout'>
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
  </span>
  <![endif]>

 <!--[if !mso & vml]><span style='width:56.25pt;height:12.75pt'></span><![endif]--></td>

  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
</table>

<table>
<!-- dir 1 contents -->
<rw:foreach id="g_yyyymm_01" src="G_1">

  <tr height=17 style='height:12.75pt'>
    <td height=17 style='height:12.75pt'></td>
    <td class=xl35></td>

    <rw:foreach id="g_speed_011" src="G_3">
     <td class=xl38 x:num><rw:field id="SPEED" src="SPEED"> &Field </rw:field></td>
    </rw:foreach>

    <td colspan=2 style='mso-ignore:colspan'></td>
  </tr>

  <tr height=17 style='height:12.75pt'>
    <td height=17 style='height:12.75pt'></td>
    <td class=xl32><rw:field id="f_time_period" src="time_period"> &Field </rw:field></td>

    <rw:foreach id="g_speed_012" src="G_3">
       <td class=<rw:field id="class_no" src="class_no"> &Field </rw:field> style='text-align:center'>
          <rw:field id="LOS" src="LOS"> &Field </rw:field></td>
    </rw:foreach>
 
    <td colspan=2 style='mso-ignore:colspan'></td>
  </tr>

</rw:foreach>
<!-- end of dir 1 contencts --> 

<!-- stretch contents -->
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
<!-- end of stretch contents -->

<!-- dir 2 contents --> 
<rw:foreach id="G_YYYYMM_02" src="G_4">
   <tr height=17 style='height:12.75pt'>
     <td height=17 style='height:12.75pt'></td>
     <td class=xl35></td>

     <rw:foreach id="G_SPEED_021" src="G_5">
        <td class=xl38 x:num><rw:field id="SPEED1" src="SPEED1"> &Field </rw:field></td>
     </rw:foreach>

     <td colspan=2 style='mso-ignore:colspan'></td>
   </tr>

   <tr height=17 style='height:12.75pt'>
     <td height=17 style='height:12.75pt'></td>
     <td class=xl32><rw:field id="f_time_period1" src="time_period1"> &Field </rw:field></td>

     <rw:foreach id="G_SPEED_022" src="G_5">
        <td class=<rw:field id="class_no1" src="class_no1"> &Field </rw:field> style='text-align:center'>
            <rw:field id="LOS1" src="LOS1"> &Field </rw:field>
        </td>
     </rw:foreach>

     <td colspan=2 style='mso-ignore:colspan'></td>
   </tr>
</rw:foreach>
<!-- end of dir 2 contents --> 
</table>

<table x:str border=0 cellpadding=0 cellspacing=0 width=1400 style='border-collapse:
 collapse;table-layout:fixed;width:11200pt'>
 <col width=64 style='width:48pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:4000;width:80pt'>
 <col width=75 span=20 style='mso-width-source:userset;mso-width-alt:2742;width:56pt'>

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
  <td colspan=4 class=xl33><rw:field id="dir_desc2" src="dir_desc2"> &Field </rw:field></td>
 </rw:foreach> 

 <td height=17 class=xl25 width=75 style='height:12.75pt;width:56pt'>

 <!--[if gte vml 1]>
 <v:line
   id="_x0000_s1030" style='position:absolute;flip:x;z-index:2' from="3pt,6pt" to="42.75pt,6pt"
    strokecolor="windowText [64]" o:insetmode="auto">
   <v:stroke endarrow="block"/>
   <x:ClientData ObjectType="Line">
    <x:AutoFill>False</x:AutoFill>
   </x:ClientData>
  </v:line>
 <![endif]-->

 <![if !vml]><span style='mso-ignore:vglayout'>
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
  </span>
 <![endif]>

 <!--[if !mso & vml]><span style='width:56.25pt;height:12.75pt'></span><![endif]--></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

</table>

<!-- legend --> 
<table x:str border=0 cellpadding=0 cellspacing=0 width=800 style='border-collapse:
 collapse;table-layout:fixed;'>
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
