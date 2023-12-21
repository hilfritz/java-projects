<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel"%>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="glide32_zcha" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="GLIDE32_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SELECTEDDATE" datatype="date"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_2">
      <select>
      <![CDATA[select trunc(sum(substr(duration,1,instr(duration,':')-1)*60+substr(duration,instr(duration,':')+1))/60) hour
,sum(substr(duration,1,instr(duration,':')-1)*60+substr(duration,instr(duration,':')+1))
-trunc(sum(substr(duration,1,instr(duration,':')-1)*60+substr(duration,instr(duration,':')+1))/60)*60 min
from glide32

]]>
      </select>
      <displayInfo x="4.14587" y="0.59375" width="0.69995" height="0.19995"/>
      <group name="G_sum_seconds">
        <displayInfo x="3.81677" y="1.21033" width="1.35876" height="0.77246"
        />
        <dataItem name="hour" oracleDatatype="number" columnOrder="12"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor
           expression="trunc ( sum ( substr ( duration , 1 , instr ( duration , &apos;:&apos; ) - 1 ) * 60 + substr ( duration , instr ( duration , &apos;:&apos; ) + 1 ) ) / 60 )"
           descriptiveExpression="HOUR" order="1" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
        <dataItem name="min" oracleDatatype="number" columnOrder="13"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor
           expression="sum ( substr ( duration , 1 , instr ( duration , &apos;:&apos; ) - 1 ) * 60 + substr ( duration , instr ( duration , &apos;:&apos; ) + 1 ) ) - trunc ( sum ( substr ( duration , 1 , instr ( duration , &apos;:&apos; ) - 1 ) * 60 + substr ( duration , instr ( duration , &apos;:&apos; ) + 1 ) ) / 60 ) * 60"
           descriptiveExpression="MIN" order="2" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[

SELECT ROWNUM,INT_NO,BOX_NO,FAULT_TYPE,LOC_DESC,TIME_REP, START_TIME,END_TIME,DURATION
FROM 
(SELECT INT_NO,BOX_NO,FAULT_TYPE,LOC_DESC,TIME_REP, START_TIME,END_TIME,DURATION
FROM 
GLIDE32
ORDER BY INT_NO,BOX_NO)]]>
      </select>
      <displayInfo x="1.18750" y="1.48962" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM">
        <displayInfo x="0.87378" y="2.18958" width="1.32751" height="2.13965"
        />
        <dataItem name="ROWNUM" oracleDatatype="number" columnOrder="14"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
        </dataItem>
        <dataItem name="INT_NO" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="INT_NO" descriptiveExpression="INT_NO"
           order="2" oracleDatatype="number" width="22" precision="10"/>
        </dataItem>
        <dataItem name="BOX_NO" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="BOX_NO" descriptiveExpression="BOX_NO"
           order="3" oracleDatatype="number" width="22" precision="10"/>
        </dataItem>
        <dataItem name="FAULT_TYPE" datatype="vchar2" columnOrder="17"
         defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="FAULT_TYPE"
           descriptiveExpression="FAULT_TYPE" order="4" width="10"/>
        </dataItem>
        <dataItem name="LOC_DESC" datatype="vchar2" columnOrder="18"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="LOC_DESC"
           descriptiveExpression="LOC_DESC" order="5" width="100"/>
        </dataItem>
        <dataItem name="TIME_REP" datatype="vchar2" columnOrder="19" width="5"
         defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="TIME_REP"
           descriptiveExpression="TIME_REP" order="6" width="5"/>
        </dataItem>
        <dataItem name="START_TIME" datatype="vchar2" columnOrder="20"
         width="5" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="START_TIME"
           descriptiveExpression="START_TIME" order="7" width="5"/>
        </dataItem>
        <dataItem name="END_TIME" datatype="vchar2" columnOrder="21" width="5"
         defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="END_TIME"
           descriptiveExpression="END_TIME" order="8" width="5"/>
        </dataItem>
        <dataItem name="DURATION" datatype="vchar2" columnOrder="22" width="7"
         defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="DURATION"
           descriptiveExpression="DURATION" order="9" width="7"/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="Total_fault_type" source="FAULT_TYPE" function="count"
     width="20" precision="10" reset="report" compute="report">
      <displayInfo x="2.43738" y="0.57300" width="0.93762" height="0.19995"/>
    </summary>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  
  glide.sp_glide32(:p_selecteddate);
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
<link rel=File-List href="./glide%203.2_zchahtm_files/filelist.xml">
<link rel=Edit-Time-Data href="./glide%203.2_zchahtm_files/editdata.mso">
<link rel=OLE-Object-Data href="./glide%203.2_zchahtm_files/oledata.mso">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>LTA</o:Author>
  <o:LastAuthor>Zhang ChunHua</o:LastAuthor>
  <o:LastPrinted>2003-08-28T03:58:44Z</o:LastPrinted>
  <o:Created>2003-08-15T02:57:30Z</o:Created>
  <o:LastSaved>2003-12-03T08:44:28Z</o:LastSaved>
  <o:Company>Land Transport Authority</o:Company>
  <o:Version>9.2720</o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents HRef="file:\\Printer%20server\BACKUP\Tools\Office2000_Disk\msowc.cab"/>
 </o:OfficeDocumentSettings>
</xml><![endif]-->
<style>
<!--table
	{mso-displayed-decimal-separator:"\.";
	mso-displayed-thousand-separator:"\,";}
@page
	{mso-footer-data:"&CPage &P of &N";
	margin:.75in .5in .75in .5in;
	mso-header-margin:.5in;
	mso-footer-margin:.5in;
	mso-page-orientation:landscape;
	mso-horizontal-page-align:center;}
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
	font-size:16.0pt;
	text-decoration:underline;
	text-underline-style:double;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	vertical-align:top;}
.xl25
	{mso-style-parent:style0;
	font-size:16.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	vertical-align:top;}
.xl26
	{mso-style-parent:style0;
	font-size:16.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.xl27
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"\@";
	text-align:center-across;
	vertical-align:middle;}
.xl28
	{mso-style-parent:style0;
	text-align:center;}
.xl29
	{mso-style-parent:style0;
	text-align:left;}
.xl30
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl31
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl32
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl33
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;}
.xl34
	{mso-style-parent:style0;
	mso-number-format:"\@";
	text-align:center;
	border:.5pt solid windowtext;}
.xl35
	{mso-style-parent:style0;
	text-align:center;
	border:.5pt solid windowtext;}
.xl36
	{mso-style-parent:style0;
	mso-number-format:"\@";
	text-align:center;
	border:.5pt solid windowtext;
	white-space:normal;}
.xl37
	{mso-style-parent:style0;
	mso-number-format:"Short Time";
	text-align:center;
	border:.5pt solid windowtext;}
.xl38
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"Short Time";
	text-align:center;
	border:.5pt solid windowtext;}
.xl39
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.xl40
	{mso-style-parent:style0;
	mso-number-format:"\@";
	border:.5pt solid windowtext;
    text-align:center;}
.xl41
	{mso-style-parent:style0;
	mso-number-format:"Short Time";
	text-align:center;
	border:.5pt solid windowtext;}
.xl42
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"Short Time";
	text-align:center;
	border:.5pt solid windowtext;}
.xl43
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"\@";
	text-align:left;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl44
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"\@";
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl45
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"\@";
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl46
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"Short Time";
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl47
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"Short Time";
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl48
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"Short Time";
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl49
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
	white-space:normal;}
.xl50
	{mso-style-parent:style0;
	text-align:center;
	border:.5pt solid windowtext;
	white-space:normal;}
.xl51
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;}
.xl52
	{mso-style-parent:style0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>1st</x:Name>
    <x:WorksheetOptions>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:PaperSizeIndex>9</x:PaperSizeIndex>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:CodeName>Sheet1322211101</x:CodeName>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>1</x:ActiveRow>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
    <x:Sorting>
     <x:Sort>Column D</x:Sort>
    </x:Sorting>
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
  <x:Formula>={&quot;'1st'!$A$4:$I$6&quot;}</x:Formula>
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
  <x:Formula>=&quot;Z:\Shirleen\excel\glide3.2.htm&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Title</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;glide 3&quot;</x:Formula>
 </x:ExcelName>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=699 style='border-collapse:
 collapse;table-layout:fixed;width:525pt'>
 <col class=xl28 width=29 style='mso-width-source:userset;mso-width-alt:1060;
 width:22pt'>
 <col class=xl29 width=48 style='mso-width-source:userset;mso-width-alt:1755;
 width:36pt'>
 <col class=xl29 width=57 style='mso-width-source:userset;mso-width-alt:2084;
 width:43pt'>
 <col class=xl29 width=107 style='mso-width-source:userset;mso-width-alt:3913;
 width:80pt'>
 <col class=xl29 width=182 style='mso-width-source:userset;mso-width-alt:6656;
 width:137pt'>
 <col class=xl28 width=111 style='mso-width-source:userset;mso-width-alt:4059;
 width:83pt'>
 <col class=xl28 width=40 span=2 style='mso-width-source:userset;mso-width-alt:
 1462;width:30pt'>
 <col class=xl28 width=85 style='mso-width-source:userset;mso-width-alt:3108;
 width:64pt'>
 <tr class=xl26 height=28 style='mso-height-source:userset;height:21.0pt'>
  <td height=28 colspan=9 class=xl24 align=center width=699 style='height:21.0pt;
  mso-ignore:colspan;width:525pt'>Daily Fault Report for Traffic Lights' BO
  &amp; FY</td>
 </tr>
 <tr class=xl26 height=28 style='mso-height-source:userset;height:21.0pt'>
  <td height=28 colspan=9 class=xl27 align=center style='height:21.0pt;
  mso-ignore:colspan'><rw:field id="field" src="P_selecteddate"> &Field </rw:field></td>
 </tr>
 <tr height=26 style='mso-height-source:userset;height:20.1pt'>
  <td height=26 class=xl28 style='height:20.1pt'></td>
  <td colspan=4 class=xl29 style='mso-ignore:colspan'></td>
  <td colspan=4 class=xl28 style='mso-ignore:colspan'></td>
 </tr>
 <tr class=xl28 height=17 style='mso-height-source:userset;height:12.75pt'>
  <td rowspan=2 height=34 class=xl51 style='border-bottom:.5pt solid black;
  height:25.5pt'>S/N</td>
  <td rowspan=2 class=xl51 style='border-bottom:.5pt solid black'>Int No.</td>
  <td rowspan=2 class=xl51 style='border-bottom:.5pt solid black'>Box No.</td>
  <td rowspan=2 class=xl51 style='border-bottom:.5pt solid black'>Location</td>
  <td rowspan=2 class=xl49 width=182 style='width:137pt'>Type of Fault</td>
  <td rowspan=2 class=xl49 width=111 style='width:83pt'>Time Reported</td>
  <td colspan=3 class=xl30 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>GLIDE's Data</td>
 </tr>
 <tr class=xl28 height=17 style='height:12.75pt'>
  <td height=17 class=xl33 style='height:12.75pt;border-top:none;border-left:
  none'>Start</td>
  <td class=xl33 style='border-top:none;border-left:none'>End</td>
  <td class=xl33 style='border-top:none;border-left:none'>Duration</td>
 </tr>

<rw:foreach id="RownumID" src="G_Rownum">
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl34 style='height:12.75pt;border-top:none'><rw:field id="S/N" src="Rownum"> &Field </rw:field></td>
  <td class=xl35 style='border-top:none;border-left:none'><rw:field id="IntNo" src="Int_No"> &Field </rw:field></td>
  <td class=xl36 style='border-top:none;border-left:none'><rw:field id="BoxNo" src="Box_No"> &Field </rw:field></td>
  <td class=xl36 style='border-top:none;border-left:none'><rw:field id="Loc_desc" src="LOC_DESC"> &Field </rw:field></td>
  <td class=xl40 style='border-top:none;border-left:none'><rw:field id="TypeofFault" src="Fault_type"> &Field </rw:field></td>
  <td class=xl41 style='border-top:none;border-left:none'><rw:field id="Timereported" src="Time_rep"> &Field </rw:field></td>
  <td class=xl42 style='border-top:none;border-left:none'><rw:field id="Start" src="start_time"> &Field </rw:field></td>
  <td class=xl42 style='border-top:none;border-left:none'><rw:field id="end" src="end_time"> &Field </rw:field></rw:field></td>
  <td class=xl42 style='border-top:none;border-left:none'><rw:field id="duration" src="duration"> &Field </rw:field></td>
 </tr>
</rw:foreach>

<rw:foreach id="g_sum_seconds" src="g_sum_seconds">
 <tr class=xl39 height=17 style='height:12.75pt'>
  <td colspan=4 height=17 class=xl44 style='height:12.75pt'>Total number of BO
  / FY :</td>
  <td class=xl43 style='border-top:none'><rw:field id="TotalBOFY" src="Total_fault_type"> &Field </rw:field></td>
  <td colspan=2 class=xl46 style='border-left:none'>Total hours :</td>
  <td colspan=2 class=xl47 style='border-right:.5pt solid black'><rw:field id="total_hour" src="hour"> &Field </rw:field> Hrs <rw:field id="total_min" src="min"> &Field </rw:field> Mins </td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=5 class=xl29 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl28 style='mso-ignore:colspan'></td>
 </tr>
 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=29 style='width:22pt'></td>
  <td width=48 style='width:36pt'></td>
  <td width=57 style='width:43pt'></td>
  <td width=107 style='width:80pt'></td>
  <td width=182 style='width:137pt'></td>
  <td width=111 style='width:83pt'></td>
  <td width=40 style='width:30pt'></td>
  <td width=40 style='width:30pt'></td>
  <td width=85 style='width:64pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
