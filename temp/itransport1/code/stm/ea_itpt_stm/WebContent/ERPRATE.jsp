<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="ERPRATE" DTDVersion="9.0.2.0.0">
  <xmlSettings xmlTag="ERPRATE" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <dataSource name="Q_1">
      <select>
      <![CDATA[select * from AYE;]]>
      </select>
      <displayInfo x="0.25012" y="0.17712" width="0.69995" height="0.19995"/>
      <group name="G_TIME">
        <displayInfo x="0.06055" y="0.85620" width="1.09998" height="0.60156"
        />
        <dataItem name="TIME" datatype="vchar2" columnOrder="11"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="AYE.TIME" descriptiveExpression="TIME"
           order="1" width="10"/>
        </dataItem>
		<dataItem name="RATE" oracleDatatype="number" columnOrder="12"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="AYE.RATE" descriptiveExpression="RATE"
           order="2" width="22" scale="2" precision="4"/>
        </dataItem>
	  </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[select * from CTE;]]>
      </select>
      <displayInfo x="2.06262" y="0.00000" width="0.69995" height="0.19995"/>
      <group name="G_TIME1">
        <displayInfo x="1.88342" y="0.69995" width="1.09998" height="0.77246"
        />
        <dataItem name="TIME1" datatype="vchar2" columnOrder="13"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="CTE.TIME" descriptiveExpression="TIME"
           order="1" width="10"/>
        </dataItem>
        <dataItem name="RATE1" oracleDatatype="number" columnOrder="14"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="CTE.RATE1" descriptiveExpression="RATE1"
           order="2" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="RATE2" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="CTE.RATE2" descriptiveExpression="RATE2"
           order="3" width="22" scale="2" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[select * from PIEKALLANG;]]>
      </select>
      <displayInfo x="3.34375" y="0.00000" width="0.69995" height="0.19995"/>
      <group name="G_TIME2">
        <displayInfo x="3.14380" y="0.69995" width="1.09998" height="0.60156"
        />
        <dataItem name="TIME2" datatype="vchar2" columnOrder="16"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PIEKALLANG.TIME"
           descriptiveExpression="TIME" order="1" width="10"/>
        </dataItem>
        <dataItem name="RATE3" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="PIEKALLANG.RATE"
           descriptiveExpression="RATE" order="2" width="22" scale="2"
           precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[select * from PIE;]]>
      </select>
      <displayInfo x="2.26038" y="0.00000" width="0.69995" height="0.19995"/>
      <group name="G_TIME3">
        <displayInfo x="2.06042" y="0.69995" width="1.09998" height="0.60156"
        />
        <dataItem name="TIME3" datatype="vchar2" columnOrder="18"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PIE.TIME" descriptiveExpression="TIME"
           order="1" width="10"/>
        </dataItem>
        <dataItem name="RATE4" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="PIE.RATE" descriptiveExpression="RATE"
           order="2" width="22" scale="2" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select>
      <![CDATA[select * from PIEADAM;]]>
      </select>
      <displayInfo x="1.59375" y="1.86462" width="0.69995" height="0.19995"/>
      <group name="G_TIME4">
        <displayInfo x="1.39380" y="2.56458" width="1.09998" height="0.60156"
        />
        <dataItem name="TIME4" datatype="vchar2" columnOrder="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PIEADAM.TIME"
           descriptiveExpression="TIME" order="1" width="10"/>
        </dataItem>
        <dataItem name="RATE5" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="PIEADAM.RATE"
           descriptiveExpression="RATE" order="2" width="22" scale="2"
           precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_6">
      <select>
      <![CDATA[select * from ECP;]]>
      </select>
      <displayInfo x="3.26038" y="2.02087" width="0.69995" height="0.19995"/>
      <group name="G_TIME5">
        <displayInfo x="3.06042" y="2.72083" width="1.09998" height="0.77246"
        />
        <dataItem name="TIME5" datatype="vchar2" columnOrder="22"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="ECP.TIME" descriptiveExpression="TIME"
           order="1" width="10"/>
        </dataItem>
        <dataItem name="RATE6" oracleDatatype="number" columnOrder="23"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="ECP.RATE1" descriptiveExpression="RATE1"
           order="2" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="RATE7" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="ECP.RATE2" descriptiveExpression="RATE2"
           order="3" width="22" scale="2" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_7">
      <select>
      <![CDATA[select * from KALLANG;]]>
      </select>
      <displayInfo x="4.78125" y="0.00000" width="0.69995" height="0.19995"/>
      <group name="G_TIME6">
        <displayInfo x="4.58130" y="0.69995" width="1.09998" height="0.60156"
        />
        <dataItem name="TIME6" datatype="vchar2" columnOrder="25"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="KALLANG.TIME"
           descriptiveExpression="TIME" order="1" width="10"/>
        </dataItem>
        <dataItem name="RATE8" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="KALLANG.RATE"
           descriptiveExpression="RATE" order="2" width="22" scale="2"
           precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_8">
      <select>
      <![CDATA[select * from THOMSON;]]>
      </select>
      <displayInfo x="5.13538" y="0.00000" width="0.69995" height="0.19995"/>
      <group name="G_TIME7">
        <displayInfo x="4.93542" y="0.69995" width="1.09998" height="0.60156"
        />
        <dataItem name="TIME7" datatype="vchar2" columnOrder="27"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="THOMSON.TIME"
           descriptiveExpression="TIME" order="1" width="10"/>
        </dataItem>
        <dataItem name="RATE9" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="THOMSON.RATE"
           descriptiveExpression="RATE" order="2" width="22" scale="2"
           precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_9">
      <select>
      <![CDATA[select * from BENDEMEER;]]>
      </select>
      <displayInfo x="4.71875" y="0.00000" width="0.69995" height="0.19995"/>
      <group name="G_TIME8">
        <displayInfo x="4.51880" y="0.69995" width="1.09998" height="0.60156"
        />
        <dataItem name="TIME8" datatype="vchar2" columnOrder="29"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="BENDEMEER.TIME"
           descriptiveExpression="TIME" order="1" width="10"/>
        </dataItem>
        <dataItem name="RATE10" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="BENDEMEER.RATE"
           descriptiveExpression="RATE" order="2" width="22" scale="2"
           precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_10">
      <select>
      <![CDATA[select * from WEEKDAY;]]>
      </select>
      <displayInfo x="4.35413" y="0.00000" width="0.69995" height="0.19995"/>
      <group name="G_TIME9">
        <displayInfo x="4.15417" y="0.69995" width="1.09998" height="0.60156"
        />
        <dataItem name="TIME9" datatype="vchar2" columnOrder="31"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="WEEKDAY.TIME"
           descriptiveExpression="TIME" order="1" width="10"/>
        </dataItem>
        <dataItem name="RATE11" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="WEEKDAY.RATE"
           descriptiveExpression="RATE" order="2" width="22" scale="2"
           precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_11">
      <select>
      <![CDATA[select * from SATURDAY;]]>
      </select>
      <displayInfo x="5.03125" y="0.00000" width="0.69995" height="0.19995"/>
      <group name="G_TIME10">
        <displayInfo x="4.83130" y="0.69995" width="1.09998" height="0.60156"
        />
        <dataItem name="TIME10" datatype="vchar2" columnOrder="33"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="SATURDAY.TIME"
           descriptiveExpression="TIME" order="1" width="10"/>
        </dataItem>
        <dataItem name="RATE12" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="SATURDAY.RATE"
           descriptiveExpression="RATE" order="2" width="22" scale="2"
           precision="4"/>
        </dataItem>
      </group>
    </dataSource>
  </data>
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
<link rel=File-List href="./ERPRATE_files/filelist.xml">
<link rel=Edit-Time-Data href="./ERPRATE_files/editdata.mso">
<link rel=OLE-Object-Data href="./ERPRATE_files/oledata.mso">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>wangdy</o:Author>
  <o:LastAuthor>wangdy</o:LastAuthor>
  <o:LastPrinted>2002-10-03T12:01:09Z</o:LastPrinted>
  <o:Created>2002-10-03T11:32:45Z</o:Created>
  <o:LastSaved>2002-10-03T12:03:58Z</o:LastSaved>
  <o:Company>CET</o:Company>
  <o:Version>9.2720</o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents HRef="file:E:\temp\Office2000_Disk\msowc.cab"/>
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
	mso-font-charset:0;}
.xl25
	{mso-style-parent:style0;
	text-align:center;
	border:.5pt solid windowtext;}
.xl26
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;}
.xl27
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl28
	{mso-style-parent:style0;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl29
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl30
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;}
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
       <x:ActiveRow>69</x:ActiveRow>
       <x:ActiveCol>5</x:ActiveCol>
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
  <x:WindowHeight>6795</x:WindowHeight>
  <x:WindowWidth>11340</x:WindowWidth>
  <x:WindowTopX>360</x:WindowTopX>
  <x:WindowTopY>75</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=767 style='border-collapse:
 collapse;table-layout:fixed;width:576pt'>
 <col width=64 span=3 style='width:48pt'>
 <col width=94 style='mso-width-source:userset;mso-width-alt:3437;width:71pt'>
 <col width=196 style='mso-width-source:userset;mso-width-alt:7168;width:147pt'>
 <col width=221 style='mso-width-source:userset;mso-width-alt:8082;width:166pt'>
 <col width=64 style='width:48pt'>
 <tr height=17 style='height:12.75pt'>
  <td height=17 width=64 style='height:12.75pt;width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=94 style='width:71pt'></td>
  <td width=196 style='width:147pt'></td>
  <td width=221 style='width:166pt'></td>
  <td width=64 style='width:48pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl24 colspan=2 style='mso-ignore:colspan'>EXPRESSWAY</td>
  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
  <td>TABLE 1 - AYE</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl26>Time Period</td>
  <td class=xl26 style='border-left:none'>Current ERP Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_AYE" src="G_TIME">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25 style='border-top:none'><rw:field id="id_ayetime" src="TIME"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_ayerate" src="RATE"></rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=7 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
  <td>TABLE 2 - CTE RATES</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl30>Time Period</td>
  <td class=xl29>Gantry north of Braddell Rd</td>
  <td class=xl26 style='border-left:none'>3 gantries south of Braddell Rd</td>
  <td class=xl27></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl28>&nbsp;</td>
  <td class=xl29 style='border-top:none'>Current ERP Rates (per PCU)</td>
  <td class=xl26 style='border-top:none;border-left:none'>Current ERP Rates
  (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="G_CTE" src="G_TIME1">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25 style='border-top:none'><rw:field id="id_ctetime" src="TIME1"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_cterate1" src="RATE1"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_cterate2" src="RATE2"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=7 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
  <td>TABLE 3 - PIE (KALLANG)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl26>Time Period</td>
  <td class=xl26 style='border-left:none'>Current ERP Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_PIEKALLANG" src="G_TIME2">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25 style='border-top:none'><rw:field id="id_piekallangtime" src="TIME2"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_piekallangrate" src="RATE3"></rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=7 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
  <td>TABLE 4 - PIE SLIP INTO CTE</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl26>Time Period</td>
  <td class=xl26 style='border-left:none'>Current ERP Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_PIE" src="G_TIME3">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25 style='border-top:none'><rw:field id="id_pietime" src="TIME3"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_pierate" src="RATE4"></rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=7 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
  <td>TABLE 5 - PIE (ADAM)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl26>Time Period</td>
  <td class=xl26 style='border-left:none'>Current ERP Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_PIEADAM" src="G_TIME4">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25 style='border-top:none'><rw:field id="id_pieadamtime" src="TIME4"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_pieadamrate" src="RATE5"></rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=7 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
  <td>TABLE 6 - ECP RATES</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl30>Time Period</td>
  <td class=xl26 style='border-left:none'>ECP (Fort Rd)</td>
  <td class=xl26 style='border-left:none'>ECP (Ophir Rd)</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl28>&nbsp;</td>
  <td class=xl26 style='border-top:none;border-left:none'>Current ERP Rates
  (per PCU)</td>
  <td class=xl26 style='border-top:none;border-left:none'>Current ERP Rates
  (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="G_ECP" src="G_TIME5">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25 style='border-top:none'><rw:field id="id_ecptime" src="TIME5"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_ecprate1" src="RATE6"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_ecprate2" src="RATE7"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl24 colspan=2 style='mso-ignore:colspan'>OUTER RING ROAD</td>
  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
  <td>TABLE 7 - KALLANG ROAD</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl26>Time Period</td>
  <td class=xl26 style='border-left:none'>Current ERP Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_KALLANG" src="G_TIME6">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25 style='border-top:none'><rw:field id="id_kallangtime" src="TIME6"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_kallangrate" src="RATE8"></rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=7 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
  <td>TABLE 8 - THOMSON ROAD</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl26>Time Period</td>
  <td class=xl26 style='border-left:none'>Current ERP Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_THOMSON" src="G_TIME7">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25 style='border-top:none'><rw:field id="id_thomsontime" src="TIME7"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_thomsonrate" src="RATE9"></rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=7 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
  <td>TABLE 9 - BENDEMEER ROAD</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl26>Time Period</td>
  <td class=xl26 style='border-left:none'>Current ERP Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_BENDEMEER" src="G_TIME8">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25 style='border-top:none'><rw:field id="id_bendemeertime" src="TIME8"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_bendemeerrate" src="RATE10"></rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl24 colspan=2 style='mso-ignore:colspan'>RESTRICTED ZONE</td>
  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=2 style='mso-ignore:colspan'>TABLE 10 - RESTRICTED ZONE ON
  WEEKDAYS</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl26>Time Period</td>
  <td class=xl26 style='border-left:none'>Current ERP Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_WEEKDAY" src="G_TIME9">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25 style='border-top:none'><rw:field id="id_weekdaytime" src="TIME9"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_weekdayrate" src="RATE11"></rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=7 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=2 style='mso-ignore:colspan'>TABLE 11 - RESTRICTED ZONE ON
  SATURDAYS</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=7 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl26>Time Period</td>
  <td class=xl26 style='border-left:none'>Current ERP Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_SATURDAY" src="G_TIME10">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25 style='border-top:none'><rw:field id="id_saturdaytime" src="TIME10"></rw:field></td>
  <td class=xl25 style='border-top:none;border-left:none'><rw:field id="id_saturdayrate" src="RATE12"></rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=94 style='width:71pt'></td>
  <td width=196 style='width:147pt'></td>
  <td width=221 style='width:166pt'></td>
  <td width=64 style='width:48pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
