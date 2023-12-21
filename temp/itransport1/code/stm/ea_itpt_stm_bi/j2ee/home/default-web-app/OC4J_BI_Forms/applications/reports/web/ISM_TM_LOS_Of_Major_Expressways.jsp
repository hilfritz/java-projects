<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<%
String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");
javax.servlet.http.Cookie cookie = new javax.servlet.http.Cookie("fileDownloadToken", token);
cookie.setPath("/");
response.addCookie(cookie);
%>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM_LOSMajorExway" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="PAGE" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_EWAY" datatype="character" width="10"
     precision="10" initialValue="AYE" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ds" datatype="character" precision="20"
     initialValue="EMAS" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_configdate" datatype="character" width="19"
     precision="19" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_sdate" datatype="date" precision="10"
     initialValue="01/06/2011" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_edate" datatype="date" precision="10"
     initialValue="01/06/2011" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="day" datatype="character" width="7" precision="7"
     initialValue="1111111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_stime" datatype="character" width="5" precision="5"
     initialValue="0000" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime" datatype="character" width="5" precision="5"
     initialValue="2300" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_inv" datatype="number" width="2" precision="2"
     initialValue="30" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="holiday" datatype="number" width="1" precision="1"
     initialValue="0" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="username" datatype="character" width="50"
     precision="50" initialValue="statadmin" defaultWidth="0"
     defaultHeight="0"/>
    <dataSource name="Get_Dir_1_Desc">
      <select>
      <![CDATA[select distinct dir_desc as stretch4
from ir_dir
where dir_id=1
and eway_name=:p_eway
]]>
      </select>
      <displayInfo x="7.22913" y="0.43762" width="1.20825" height="0.19995"/>
      <group name="G_stretch4">
        <displayInfo x="7.27930" y="0.88770" width="1.09998" height="0.77246"
        />
        <dataItem name="stretch4" datatype="vchar2" columnOrder="22"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Stretch4">
          <dataDescriptor expression="stretch" descriptiveExpression="STRETCH"
           order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Get_Dir_2_Desc">
      <select>
      <![CDATA[select distinct dir_desc as stretch2
from ir_dir
where dir_id=2
and eway_name=:p_eway
]]>
      </select>
      <displayInfo x="5.33337" y="0.46838" width="1.44788" height="0.19995"/>
      <group name="G_stretch2">
        <displayInfo x="5.48328" y="0.92896" width="1.15051" height="0.77246"
        />
        <dataItem name="stretch2" datatype="vchar2" columnOrder="23"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Stretch2">
          <dataDescriptor expression="stretch" descriptiveExpression="STRETCH"
           order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Get_StretchData">
      <select>
      <![CDATA[SELECT distinct SEQ_NO, STRETCH
 FROM TM55_EWAY_STRETCH
where DIR_ID=1
and eway_name=:p_eway
ORDER BY 1 ASC]]>
      </select>
      <displayInfo x="5.48950" y="1.97937" width="1.16675" height="0.19995"/>
      <group name="G_SEQ_NO2">
        <displayInfo x="5.44971" y="2.54395" width="1.24548" height="0.60156"
        />
        <dataItem name="SEQ_NO2" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Seq No2">
          <dataDescriptor expression="SEQ_NO" descriptiveExpression="SEQ_NO"
           order="1" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="STRETCH3" datatype="vchar2" columnOrder="24"
         width="100" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Stretch3">
          <dataDescriptor expression="STRETCH" descriptiveExpression="STRETCH"
           order="2" width="100"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT 
 truncdate,
 to_char(intervaltime,'hh24mi')||' - '||to_char(intervaltime+15/1440,'hh24mi') as getTiming,
 DIR,
 STRETCH, 
 SPEED, 
 LOS,
 SEQ_NO, 
 class_type
 FROM TM_DATA_BUFFER_LOS
where dir=1
 order by 1, 2 asc]]>
      </select>
      <displayInfo x="0.97913" y="0.47913" width="0.69995" height="0.19995"/>
      <group name="G_DIR">
        <displayInfo x="0.42993" y="1.16870" width="1.80676" height="0.43066"
        />
        <dataItem name="DIR" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir">
          <dataDescriptor expression="DIR" descriptiveExpression="DIR"
           order="3" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_getTiming">
        <displayInfo x="0.10693" y="1.94714" width="2.45251" height="0.60156"
        />
        <dataItem name="getTiming" datatype="vchar2" columnOrder="31"
         width="11" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="To Char Intervaltime 1 1440 Hh">
          <xmlSettings xmlTag="TO_CHAR_INTERVALTIME_1_1440_HH"/>
          <dataDescriptor
           expression="to_char ( intervaltime , &apos;hh24mi&apos; ) || &apos; - &apos; || to_char ( intervaltime + 15 / 1440 , &apos;hh24mi&apos; )"
           descriptiveExpression="GETTIMING" order="2" width="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_SEQ_NO">
        <displayInfo x="0.29456" y="2.91345" width="2.07751" height="0.60156"
        />
        <dataItem name="SEQ_NO" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="50000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Seq No">
          <dataDescriptor expression="SEQ_NO" descriptiveExpression="SEQ_NO"
           order="7" oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_truncdate">
        <displayInfo x="0.70093" y="3.93994" width="1.26501" height="1.11426"
        />
        <dataItem name="truncdate" datatype="date" oracleDatatype="date"
         columnOrder="30" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Truncdate">
          <dataDescriptor expression="truncdate"
           descriptiveExpression="TRUNCDATE" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LOS" datatype="vchar2" columnOrder="28" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Los">
          <dataDescriptor expression="LOS" descriptiveExpression="LOS"
           order="6" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="class_type" datatype="vchar2" columnOrder="33"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Class Type">
          <dataDescriptor expression="class_type"
           descriptiveExpression="CLASS_TYPE" order="8" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="STRETCH" datatype="vchar2" columnOrder="26" width="50"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Stretch">
          <dataDescriptor expression="STRETCH" descriptiveExpression="STRETCH"
           order="4" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SPEED" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Speed">
          <dataDescriptor expression="SPEED" descriptiveExpression="SPEED"
           order="5" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT 
 truncdate,
 to_char(intervaltime,'hh24mi')||' - '||to_char(intervaltime+15/1440,'hh24mi') as getTiming,
 DIR,
 STRETCH, 
 SPEED, 
 LOS,
 SEQ_NO, 
 class_type
 FROM TM_DATA_BUFFER_LOS
where dir=2
 order by 1, 2 asc]]>
      </select>
      <displayInfo x="3.19165" y="0.46875" width="0.69995" height="0.19995"/>
      <group name="G_DIR1">
        <displayInfo x="2.99072" y="1.16870" width="1.09998" height="0.43066"
        />
        <dataItem name="DIR1" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir1">
          <dataDescriptor expression="DIR" descriptiveExpression="DIR"
           order="3" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_getTiming1">
        <displayInfo x="2.94995" y="2.16187" width="1.18176" height="0.43066"
        />
        <dataItem name="getTiming1" datatype="vchar2" columnOrder="35"
         width="11" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Gettiming1">
          <dataDescriptor
           expression="to_char ( intervaltime , &apos;hh24mi&apos; ) || &apos; - &apos; || to_char ( intervaltime + 15 / 1440 , &apos;hh24mi&apos; )"
           descriptiveExpression="GETTIMING" order="2" width="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_SEQ_NO1">
        <displayInfo x="2.96619" y="2.90491" width="1.15051" height="0.43066"
        />
        <dataItem name="SEQ_NO1" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="50000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Seq No1">
          <dataDescriptor expression="SEQ_NO" descriptiveExpression="SEQ_NO"
           order="7" oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_truncdate1">
        <displayInfo x="2.90881" y="3.89722" width="1.26501" height="1.11426"
        />
        <dataItem name="truncdate1" datatype="date" oracleDatatype="date"
         columnOrder="34" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Truncdate1">
          <dataDescriptor expression="truncdate"
           descriptiveExpression="TRUNCDATE" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="STRETCH1" datatype="vchar2" columnOrder="37"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Stretch1">
          <dataDescriptor expression="STRETCH" descriptiveExpression="STRETCH"
           order="4" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SPEED1" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Speed1">
          <dataDescriptor expression="SPEED" descriptiveExpression="SPEED"
           order="5" oracleDatatype="number" width="22" scale="1"
           precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LOS1" datatype="vchar2" columnOrder="39" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Los1">
          <dataDescriptor expression="LOS" descriptiveExpression="LOS"
           order="6" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="class_type1" datatype="vchar2" columnOrder="41"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Class Type1">
          <dataDescriptor expression="class_type"
           descriptiveExpression="CLASS_TYPE" order="8" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_ewaydesc" source="cf_ewaydescformula"
     datatype="character" width="100" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="4.28125" y="0.05212" width="1.31250" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  sp_tm_los(:P_ds,:p_eway,:p_sdate,:p_edate,:day,:holiday,:p_stime,	:P_etime,:p_inv,:username);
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
        
.xl43
	{mso-style-parent:style0;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	white-space:normal;
    mso-rotate:0;}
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
  <rw:foreach id="g_dir_desc1" src="G_stretch4">
    <td colspan=4 class=xl33><rw:field id="dir_desc1" src="stretch4"> &Field </rw:field> </td>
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
    <rw:foreach id="loop_G_1" src="G_DIR">
            <rw:foreach id="loop_G_4_1" src="G_getTiming">
                
                <tr height=17 style='height:12.75pt'>
                    <td height=17 style='height:12.75pt'></td>
                    <td class=xl35></td>

                    <rw:foreach id="loop_speed_G_3_1" src="G_SEQ_NO">
                        <rw:foreach id="loop_speed_G_2_1" src="G_truncdate">
                            <% if((request.getParameter("p_eway")).equals("WVT")) {%>
                                <td colspan="4" class=xl38 x:num><rw:field id="f_SPEED_wvt" src="SPEED"> &Field </rw:field></td>
                            <%} else{ %>
                                <td class=xl38 x:num><rw:field id="f_SPEED_1" src="SPEED"> &Field </rw:field></td>
                            <%} %>
                        </rw:foreach>
                    </rw:foreach>

                    <td colspan=2 style='mso-ignore:colspan'></td>
                </tr>       

                <tr height=17 style='height:12.75pt'>
                    <td height=17 style='height:12.75pt'></td>
                    <td class=xl32><rw:field id="f_getTiming_1" src="getTiming"> &Field </rw:field></td>

                    <rw:foreach id="loop_G_3_1" src="G_SEQ_NO">
                        <rw:foreach id="loop_G_2_1" src="G_truncdate">
                            <% if((request.getParameter("p_eway")).equals("WVT")) {%>
                                <td colspan="4" class=<rw:field id="class_no_wvt" src="class_type"> &Field </rw:field> style='text-align:center'>
                                <rw:field id="f_LOS_wvt" src="LOS"> &Field </rw:field></td>
                            <%} else{ %>
                                <td class=<rw:field id="class_no_1" src="class_type"> &Field </rw:field> style='text-align:center'>
                                <rw:field id="f_LOS_1" src="LOS"> &Field </rw:field></td>
                            <%} %>
                        </rw:foreach>
                    </rw:foreach>

                    <td colspan=2 style='mso-ignore:colspan'></td>
                </tr>
                <tr><td>&nbsp;</td></tr>
            </rw:foreach>

    </rw:foreach>
</table>

<table>              
    <!-- stretch contents -->
    <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>
    <tr height=68 style='height:51.0pt'>
        <td height=68 style='height:51.0pt'></td>
        <td class=xl40></td>
        <% if((request.getParameter("p_eway")).equals("WVT")) {%>
            <td class=xl43 rowspan="2" colspan="4" width="25%" style='width:256px'>
                <table>
                    <tr><td class=xl43  colspan="4" width="25%" style='width:256px'> MCN </td></tr>
                    <tr><td class=xl43  colspan="4" width="25%" style='width:256px'> MCS </td></tr>
                </table>
            </td>
            <td colspan="2">&nbsp;</td>
            <td class=xl43 rowspan="2" colspan="4" width="25%" style='width:256px'>
                <table>
                    <tr><td colspan="4" width="25%" style='width:256px'> </td></tr>
                    <tr><td class=xl43  colspan="4" width="25%" style='width:256px'> MAC </td></tr>
                </table>
            </td>
            
        <%} else{ %>
            <rw:foreach id="G_STRETCH11" src="G_SEQ_NO2">
                <td class=xl39 width=75 style='width:56pt'><rw:field id="STRETCH3" src="STRETCH3"> &Field </rw:field></td>
            </rw:foreach>
        <%} %>

    </tr>
    <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>
    <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>
    <!-- end of stretch contents -->

</table>

<table>
    <rw:foreach id="loop_G_4_2" src="G_DIR1">

        <rw:foreach id="loop_G_4_22" src="G_getTiming1">
                
                <tr height=17 style='height:12.75pt'>
                    <td height=17 style='height:12.75pt'></td>
                    <td class=xl35></td>

                    <rw:foreach id="loop_speed_G_3_2" src="G_SEQ_NO1">
                        <rw:foreach id="loop_speed_G_2_2" src="G_truncdate1">
                            <% 
                                if((request.getParameter("p_eway")).equals("WVT")){
                            %>
                                        <td colspan="4" class=xl38 x:num><rw:field id="f_SPEED_2_wvt" src="SPEED1"> &Field </rw:field></td>
                                        <td colspan="2">&nbsp;</td>
                            <%} else{ %>
                                <td class=xl38 x:num><rw:field id="f_SPEED_2" src="SPEED1"> &Field </rw:field></td>
                            <%} %>
                        </rw:foreach>
                    </rw:foreach>

                    <td colspan=2 style='mso-ignore:colspan'></td>
                </tr>       

                <tr height=17 style='height:12.75pt'>
                    <td height=17 style='height:12.75pt'></td>
                    <td class=xl32><rw:field id="f_getTiming_2" src="getTiming1"> &Field </rw:field></td>

                    <rw:foreach id="loop_G_3_2" src="G_SEQ_NO1">
                        <rw:foreach id="loop_G_2_2" src="G_truncdate1">
                            <% 
                                if((request.getParameter("p_eway")).equals("WVT")) {
                            %>
                                        <td colspan="4" class=<rw:field id="class_no_2_wvt" src="class_type1"> &Field </rw:field> style='text-align:center'>
                                            <rw:field id="f_LOS_2_wvt" src="LOS1"> &Field </rw:field></td>
                                        <td colspan="2">&nbsp;</td>
                            <%} else{ %>
                                <td class=<rw:field id="class_no_2" src="class_type1"> &Field </rw:field> style='text-align:center'>
                                    <rw:field id="f_LOS_2" src="LOS1"> &Field </rw:field></td>
                            <%} %>
                        </rw:foreach>
                    </rw:foreach>

                    <td colspan=2 style='mso-ignore:colspan'></td>
                </tr>
                <tr><td>&nbsp;</td></tr>
        </rw:foreach>
    </rw:foreach>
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

 <rw:foreach id="g_dir_desc2" src="g_stretch2">
  <td colspan=4 class=xl33><rw:field id="dir_desc2" src="stretch2"> &Field </rw:field></td>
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
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        