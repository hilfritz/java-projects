<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="emas214_zcha" DTDVersion="9.0.2.0.0">
  <xmlSettings xmlTag="EMAS214_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="p_selectedmonth" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_selectedroad" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TIME1" datatype="date" inputMask="DD/MM/RRRR"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TIME2" datatype="date" precision="10"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[/*
SELECT ROWNUM,str_date,eway_name,ir_id,els_id,veh_cat,ch,str_dir,str_tc_called_time,str_tc_arrived_time,str_tc_cleared_time,tc_response_time,
tc_clearance_time,tc_recovery_time,cause,action,str_otc_arrived_time,str_otc_cleared_time,otc_response_time,otc_clearance_time,otc_recovery_time,
veh_no,company_name,remarks,source_desc
FROM (SELECT TO_CHAR(date_time,'DD/MM/YYYY') str_date,a.eway_name,ir_id,els_id,veh_cat,ch,SUBSTR(dir_desc,9) str_dir,
TO_CHAR(tc_called_time,'HH24:MI') str_tc_called_time,TO_CHAR(tc_arrived_time,'HH24:MI') str_tc_arrived_time,
TO_CHAR(tc_cleared_time,'HH24:MI') str_tc_cleared_time,(TRUNC(tc_arrived_time,'MI')-TRUNC(tc_called_time,'MI'))*24*60 tc_response_time,
(TRUNC(tc_cleared_time,'MI')-TRUNC(tc_arrived_time,'MI'))*24*60 tc_clearance_time,(TRUNC(tc_cleared_time,'MI')-TRUNC(tc_called_time,'MI'))*24*60 tc_recovery_time,
cause,DECODE(action,0,'Tow',1,'Assist',2,'OTC/OTM',3,'Move Off','Others') action,TO_CHAR(otc_arrived_time,'HH24:MI') str_otc_arrived_time,TO_CHAR(otc_cleared_time,'HH24:MI') str_otc_cleared_time,
(TRUNC(otc_arrived_time,'MI')-TRUNC(tc_called_time,'MI'))*24*60 otc_response_time,(TRUNC(otc_cleared_time,'MI')-TRUNC(otc_arrived_time,'MI'))*24*60 otc_clearance_time,
(TRUNC(otc_cleared_time,'MI')-TRUNC(tc_called_time,'MI'))*24*60 otc_recovery_time,veh_no,company_name,remarks,source_desc 
FROM dbo.EMAS_ACC_BKDW_MONTHLY a,dbo.IR_SOURCE b,dbo.IR_DIR c 
--WHERE TO_CHAR(date_time,'YYYYMM')=:p_selectedmonth  
WHERE date_time > :TIME1 AND date_time < :TIME2+1
AND a.eway_name=:p_selectedroad 
AND a.eway_name=c.eway_name 
AND a.dir=c.dir_id 
AND a.source=b.source_id
AND b.disp_seq <> -1
ORDER BY date_time,ir_id
)
*/
SELECT ROWNUM,str_date,eway_name,ir_id,els_id,veh_cat,ch,towed_veh_no,str_dir,str_tc_called_time,str_tc_arrived_time,str_tc_cleared_time,
tc_response_time,
tc_clearance_time,tc_recovery_time,cause,action,str_otc_arrived_time,str_otc_cleared_time,otc_response_time,
otc_clearance_time,otc_recovery_time,
veh_no,company_name,remarks,source_desc
FROM (SELECT TO_CHAR(date_time,'DD/MM/YYYY') str_date,a.eway_name,ir_id,els_id,veh_cat,ch,towed_veh_no,SUBSTR(dir_desc,9) str_dir,
TO_CHAR(tc_called_time,'HH24:MI') str_tc_called_time,
DECODE(TO_CHAR(tc_arrived_time,'yyyy'),'1970',NULL,TO_CHAR(tc_arrived_time,'HH24:MI')) str_tc_arrived_time,
DECODE(TO_CHAR(tc_cleared_time,'YYYY'),'1970',NULL,TO_CHAR(tc_cleared_time,'HH24:MI')) str_tc_cleared_time,
DECODE(TO_CHAR(tc_arrived_time,'yyyy'),'1970',NULL,(TRUNC(tc_arrived_time,'MI')-TRUNC(tc_called_time,'MI'))*24*60) tc_response_time,
DECODE(TO_CHAR(tc_cleared_time,'yyyy'),'1970',NULL,(TRUNC(tc_cleared_time,'MI')-TRUNC(tc_arrived_time,'MI'))*24*60) tc_clearance_time,
DECODE(TO_CHAR(tc_cleared_time,'yyyy'),'1970',NULL,(TRUNC(tc_cleared_time,'MI')-TRUNC(tc_called_time,'MI'))*24*60) tc_recovery_time,
cause,DECODE(action,0,'Tow',1,'Assist',2,'OTC/OTM',3,'Move Off','Others') action,
DECODE(TO_CHAR(otc_arrived_time,'yyyy'),'1970',NULL,TO_CHAR(otc_arrived_time,'HH24:MI')) str_otc_arrived_time,
DECODE(TO_CHAR(otc_cleared_time,'yyyy'),'1970',NULL,TO_CHAR(otc_cleared_time,'HH24:MI')) str_otc_cleared_time,
DECODE(TO_CHAR(otc_arrived_time,'yyyy'),'1970',NULL,(TRUNC(otc_arrived_time,'MI')-TRUNC(tc_called_time,'MI'))*24*60) otc_response_time,
DECODE(TO_CHAR(otc_cleared_time,'yyyy'),'1970',NULL,(TRUNC(otc_cleared_time,'MI')-TRUNC(otc_arrived_time,'MI'))*24*60) otc_clearance_time,	  
DECODE(TO_CHAR(otc_cleared_time,'yyyy'),'1970',NULL,(TRUNC(otc_cleared_time,'MI')-TRUNC(tc_called_time,'MI'))*24*60) otc_recovery_time,veh_no,company_name,remarks,source_desc 
FROM EMAS_ACC_BKDW_MONTHLY a,IR_SOURCE b,IR_DIR c
--WHERE TO_CHAR(date_time,'YYYYMM')=:p_selectedmonth  
WHERE date_time > :TIME1 AND date_time < :TIME2+1
AND a.eway_name=:p_selectedroad 
AND a.eway_name=c.eway_name 
AND a.dir=c.dir_id 
AND a.source=b.source_id
AND b.disp_seq <> -1
ORDER BY date_time,ir_id)]]>
      </select>
      <displayInfo x="3.45215" y="0.30200" width="0.69995" height="0.19995"/>
      <group name="G_rownum">
        <displayInfo x="2.71362" y="0.68945" width="2.21448" height="4.53223"
        />
        <dataItem name="REMARKS" datatype="vchar2" columnOrder="40"
         width="2000" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="REMARKS" descriptiveExpression="REMARKS"
           order="25" width="2000"/>
        </dataItem>
        <dataItem name="TOWED_VEH_NO" datatype="vchar2" columnOrder="39"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TOWED_VEH_NO"
           descriptiveExpression="TOWED_VEH_NO" order="8" width="10"/>
        </dataItem>
        <dataItem name="action" datatype="vchar2" columnOrder="38" width="8"
         defaultWidth="80000" defaultHeight="10000">
          <xmlSettings xmlTag="DECODE_ACTION_0_TOW_1_ASSIST_2"/>
          <dataDescriptor expression="ACTION" descriptiveExpression="ACTION"
           order="17" width="8"/>
        </dataItem>
        <dataItem name="str_tc_called_time" datatype="vchar2" columnOrder="33"
         width="5" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="STR_TC_CALLED_TIME"
           descriptiveExpression="STR_TC_CALLED_TIME" order="10" width="5"/>
        </dataItem>
        <dataItem name="str_tc_arrived_time" datatype="vchar2"
         columnOrder="34" width="5" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="STR_TC_ARRIVED_TIME"
           descriptiveExpression="STR_TC_ARRIVED_TIME" order="11" width="5"/>
        </dataItem>
        <dataItem name="str_tc_cleared_time" datatype="vchar2"
         columnOrder="35" width="5" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="STR_TC_CLEARED_TIME"
           descriptiveExpression="STR_TC_CLEARED_TIME" order="12" width="5"/>
        </dataItem>
        <dataItem name="str_otc_arrived_time" datatype="vchar2"
         columnOrder="36" width="5" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="STR_OTC_ARRIVED_TIME"
           descriptiveExpression="STR_OTC_ARRIVED_TIME" order="18" width="5"/>
        </dataItem>
        <dataItem name="str_otc_cleared_time" datatype="vchar2"
         columnOrder="37" width="5" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="STR_OTC_CLEARED_TIME"
           descriptiveExpression="STR_OTC_CLEARED_TIME" order="19" width="5"/>
        </dataItem>
        <dataItem name="str_dir" datatype="vchar2" columnOrder="32" width="12"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="STR_DIR" descriptiveExpression="STR_DIR"
           order="9" width="12"/>
        </dataItem>
        <dataItem name="str_date" datatype="vchar2" columnOrder="15"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="STR_DATE"
           descriptiveExpression="STR_DATE" order="2" width="10"/>
        </dataItem>
        <dataItem name="eway_name1" datatype="vchar2" columnOrder="16"
         width="5" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="3" width="5"/>
        </dataItem>
        <dataItem name="ir_id" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="4" oracleDatatype="number" width="22" precision="8"/>
        </dataItem>
        <dataItem name="els_id" datatype="vchar2" columnOrder="18" width="19"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="5" width="19"/>
        </dataItem>
        <dataItem name="veh_cat" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="VEH_CAT" descriptiveExpression="VEH_CAT"
           order="6" oracleDatatype="number" width="22" precision="2"/>
        </dataItem>
        <dataItem name="ch" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="CH" descriptiveExpression="CH" order="7"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="tc_response_time" datatype="vchar2" columnOrder="21"
         width="40" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="TC_RESPONSE_TIME"
           descriptiveExpression="TC_RESPONSE_TIME" order="13" width="40"/>
        </dataItem>
        <dataItem name="tc_clearance_time" datatype="vchar2" columnOrder="22"
         width="40" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="TC_CLEARANCE_TIME"
           descriptiveExpression="TC_CLEARANCE_TIME" order="14" width="40"/>
        </dataItem>
        <dataItem name="tc_recovery_time" datatype="vchar2" columnOrder="23"
         width="40" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="TC_RECOVERY_TIME"
           descriptiveExpression="TC_RECOVERY_TIME" order="15" width="40"/>
        </dataItem>
        <dataItem name="cause" datatype="vchar2" columnOrder="24" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="CAUSE" descriptiveExpression="CAUSE"
           order="16" width="50"/>
        </dataItem>
        <dataItem name="otc_response_time" datatype="vchar2" columnOrder="25"
         width="40" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="OTC_RESPONSE_TIME"
           descriptiveExpression="OTC_RESPONSE_TIME" order="20" width="40"/>
        </dataItem>
        <dataItem name="otc_clearance_time" datatype="vchar2" columnOrder="26"
         width="40" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="OTC_CLEARANCE_TIME"
           descriptiveExpression="OTC_CLEARANCE_TIME" order="21" width="40"/>
        </dataItem>
        <dataItem name="otc_recovery_time" datatype="vchar2" columnOrder="27"
         width="40" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="OTC_RECOVERY_TIME"
           descriptiveExpression="OTC_RECOVERY_TIME" order="22" width="40"/>
        </dataItem>
        <dataItem name="veh_no" datatype="vchar2" columnOrder="28"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="VEH_NO" descriptiveExpression="VEH_NO"
           order="23" width="10"/>
        </dataItem>
        <dataItem name="company_name" datatype="vchar2" columnOrder="29"
         width="50" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="COMPANY_NAME"
           descriptiveExpression="COMPANY_NAME" order="24" width="50"/>
        </dataItem>
        <dataItem name="source_desc" datatype="vchar2" columnOrder="30"
         width="50" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="SOURCE_DESC"
           descriptiveExpression="SOURCE_DESC" order="26" width="50"/>
        </dataItem>
        <dataItem name="rownum1" oracleDatatype="number" columnOrder="31"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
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
<link rel=File-List href="./emas214_files/filelist.xml">
<link rel=Edit-Time-Data href="./emas214_files/editdata.mso">
<link rel=OLE-Object-Data href="./emas214_files/oledata.mso">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>wangdy</o:Author>
  <o:LastAuthor>wangdy</o:LastAuthor>
  <o:Created>2003-09-09T02:27:56Z</o:Created>
  <o:LastSaved>2003-09-09T04:00:45Z</o:LastSaved>
  <o:Company>CET</o:Company>
  <o:Version>9.2720</o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents HRef="file:///E:/temp/Office2000_Disk/msowc.cab"/>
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
	{mso-height-source:auto;
    border:1;}
col
	{mso-width-source:auto;
     border:1;}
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
	border:1;
	mso-background-source:auto;
	mso-pattern:auto;
	mso-protection:locked visible;
	white-space:nowrap;
	mso-rotate:0;}
.xl24
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
    border:1;}
.xl25
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
    border:1;}
.xl26
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"\#\,\#\#0";
	text-align:center;}
.xl27
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"Short Time";
	text-align:center;}
.xl28
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"mmm\\-yy";
	text-align:left;}
.xl29
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
.xl30
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
    border:1}
.xl31
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;}
.xl32
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
    border:1;
    white-space:normal;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>Sheet1</x:Name>
    <x:WorksheetOptions>
     <x:DefaultRowHeight>204</x:DefaultRowHeight>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>9</x:ActiveRow>
       <x:ActiveCol>3</x:ActiveCol>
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
     <x:DefaultRowHeight>264</x:DefaultRowHeight>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
   <x:ExcelWorksheet>
    <x:Name>Sheet3</x:Name>
    <x:WorksheetOptions>
     <x:DefaultRowHeight>264</x:DefaultRowHeight>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>7512</x:WindowHeight>
  <x:WindowWidth>11328</x:WindowWidth>
  <x:WindowTopX>480</x:WindowTopX>
  <x:WindowTopY>72</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple class=xl24>

<table x:str border=1 >
 <col class=xl25 width=38 style='mso-width-source:userset;mso-width-alt:1365;
 width:29pt'>
 <col class=xl25 width=80 style='mso-width-source:userset;mso-width-alt:2721;
 width:60pt'>
 <col class=xl25 width=56 style='mso-width-source:userset;mso-width-alt:1991;
 width:42pt'>
 <col class=xl25 width=133 style='mso-width-source:userset;mso-width-alt:4721;
 width:100pt'>
 <col class=xl25 width=43 style='mso-width-source:userset;mso-width-alt:1536;
 width:32pt'>
 <col class=xl25 width=34 style='mso-width-source:userset;mso-width-alt:1194;
 width:25pt'>
 <col class=xl25 width=58 style='mso-width-source:userset;mso-width-alt:2048;
 width:43pt'>
 <col class=xl25 width=34 style='mso-width-source:userset;mso-width-alt:1223;
 width:26pt'>
 <col class=xl25 width=37 style='mso-width-source:userset;mso-width-alt:1308;
 width:28pt'>
 <col class=xl25 width=41 style='mso-width-source:userset;mso-width-alt:1450;
 width:31pt'>
 <col class=xl25 width=52 span=2 style='mso-width-source:userset;mso-width-alt:
 1848;width:39pt'>
 <col class=xl25 width=48 style='mso-width-source:userset;mso-width-alt:1706;
 width:36pt'>
 <col class=xl25 width=133 style='mso-width-source:userset;mso-width-alt:4721;
 width:100pt'>
 <col class=xl25 width=100 style='mso-width-source:userset;mso-width-alt:4021;
 width:80pt'>
 <col class=xl25 width=60 style='mso-width-source:userset;mso-width-alt:2008;
 width:60pt'>
 <col class=xl25 width=41 style='mso-width-source:userset;mso-width-alt:1450;
 width:31pt'>
 <col class=xl25 width=52 style='mso-width-source:userset;mso-width-alt:1848;
 width:39pt'>
 <col class=xl24 width=52 style='mso-width-source:userset;mso-width-alt:1848;
 width:39pt'>
 <col class=xl24 width=48 style='mso-width-source:userset;mso-width-alt:1706;
 width:36pt'>
 <col class=xl25 width=100 style='mso-width-source:userset;mso-width-alt:4021;
 width:80pt'>
 <col class=xl25 width=100 style='mso-width-source:userset;mso-width-alt:4021;
 width:80pt'>
 <col class=xl25 width=600 style='mso-width-source:userset;mso-width-alt:11066;
 width:400pt'>
 <col class=xl25 width=69 style='mso-width-source:userset;mso-width-alt:2446;
 width:52pt'>
 <col class=xl25 width=100 style='mso-width-source:userset;mso-width-alt:4000;
 width:100pt'>
 <col class=xl25 width=23 style='mso-width-source:userset;mso-width-alt:824;
 width:17pt'>

 <tr height=14 style='height:10.2pt'>
  <td colspan=26 height=14 class=xl28>
   <rw:field id="time1" src="TIME1"></rw:field> To <rw:field id="time2" src="TIME2"></rw:field></td>
 </tr>
 <tr height=14 style='height:10.2pt'>
  <td colspan=26 height=14 class=xl29><rw:field id="eway_nameId" src="P_SELECTEDROAD"></rw:field></td>
 </tr>
 <tr height=14 style='height:10.2pt' border=1>
  <td rowspan=3 height=42 class=xl30 style='height:30.6pt'>S/N</td>
  <td rowspan=3 class=xl30>Date</td>
  <td rowspan=3 class=xl30>IR_ID</td>
  <td rowspan=3 class=xl30>ELS</td>
  <td rowspan=3 class=xl30>Veh Cat</td>
  <td colspan=2 rowspan=2 class=xl31>Location</td>
  <td colspan=6 rowspan=2 class=xl31>Time EMAS TC</td>
  <td rowspan=3 class=xl30>Cause</td>
  <td rowspan=3 class=xl30>Action</td>
  <td colspan=5 rowspan=2 class=xl31>Time OTC</td>
  <td colspan=2 rowspan=2 class=xl31>OTC</td>
  <td rowspan=3 class=xl30>Remarks</td>
  <td rowspan=3 class=xl30>Source of Info</td>
  <td rowspan=3 class=xl30>Towed Vehicle No</td>
  <td rowspan=3 class=xl30>S/N</td>
 
 </tr>
 <tr height=14 style='height:10.2pt'> </tr>
 <tr height=14 style='height:10.2pt' border=1>
  <td height=14 class=xl25 style='height:10.2pt'>CH</td>
  <td class=xl25>DIR</td>
  <td class=xl25>Called</td>
  <td class=xl25>Arrived</td>
  <td class=xl25>Cleared</td>
  <td class=xl25>Response</td>
  <td class=xl25>Clearance</td>
  <td class=xl25>Recovery</td>
  <td class=xl25>Arrived</td>
  <td class=xl25>Cleared</td>
  <td class=xl25>Response</td>
  <td class=xl24>Clearance</td>
  <td class=xl24>Recovery</td>
  <td class=xl25>Veh No</td>
  <td class=xl25>Company name</td>
 </tr>

<rw:foreach id="G_ROWNUMID" src="G_ROWNUM">
 <tr height=14 style='height:10.2pt'>
  <td height=14 class=xl25 style='height:10.2pt' x:num><rw:field id="ROWNUMID" src="ROWNUM1"></rw:field></td>
  <td class=xl25><rw:field id="STR_DATEID" src="STR_DATE"></rw:field></td>
  <td class=xl25><rw:field id="IR_IDID" src="IR_ID"></rw:field></td>
  <td class=xl26><rw:field id="ELS_IDID" src="ELS_ID"></rw:field></td>
  <td class=xl25 x:num><rw:field id="VEH_CATID" src="VEH_CAT"></rw:field></td>
  <td class=xl25 x:num><rw:field id="CH_ID" src="CH"></rw:field></td>
  <td class=xl25><rw:field id="STR_DIRID" src="STR_DIR"></rw:field></td>
  <td class=xl27><rw:field id="STR_TC_CALLED_TIMEID" src="STR_TC_CALLED_TIME"></rw:field></td>
  <td class=xl27><rw:field id="STR_TC_ARRIVED_TIMEID" src="STR_TC_ARRIVED_TIME"></rw:field></td>
  <td class=xl27><rw:field id="STR_TC_CLEARED_TIMEID" src="STR_TC_CLEARED_TIME"></rw:field></td>
  <td class=xl25 x:num><rw:field id="TC_RESPONSE_TIMEID" src="TC_RESPONSE_TIME"></rw:field></td>
  <td class=xl25 x:num><rw:field id="TC_CLEARANCE_TIMEID" src="TC_CLEARANCE_TIME"></rw:field></td>
  <td class=xl25 x:num><rw:field id="TC_RECOVERY_TIMEID" src="TC_RECOVERY_TIME"></rw:field></td>
  <td class=xl25><rw:field id="CAUSEID" src="CAUSE"></rw:field></td>
  <td class=xl25><rw:field id="ACTIONID" src="ACTION"></rw:field></td>
  <td class=xl27><rw:field id="STR_OTC_ARRIVED_TIMEID" src="STR_OTC_ARRIVED_TIME"></rw:field></td>
  <td class=xl27><rw:field id="STR_OTC_CLEARED_TIMEID" src="STR_OTC_CLEARED_TIME"></rw:field></td>
  <td class=xl25 x:num><rw:field id="OTC_RESPONSE_TIMEID" src="OTC_RESPONSE_TIME"></rw:field></td>
  <td class=xl25 x:num><rw:field id="OTC_CLEARANCE_TIMEID" src="OTC_CLEARANCE_TIME"></rw:field></td>
  <td class=xl25 x:num><rw:field id="OTC_RECOVERY_TIMEID" src="OTC_RECOVERY_TIME"></rw:field></td>
  <td class=xl25><rw:field id="VEH_NOID" src="VEH_NO"></rw:field></td>
  <td class=xl25><rw:field id="COMPANY_NAMEID" src="COMPANY_NAME"></rw:field></td>

  <td class=xl32><rw:field id="REMARKSID" src="REMARKS"></rw:field></td>
  <td class=xl25><rw:field id="SOURCE_DESCID" src="SOURCE_DESC"></rw:field></td>
  <td class=xl25><rw:field id="TOWED_VEH_NO" src="TOWED_VEH_NO"></rw:field></td>
  <td class=xl25 x:num><rw:field id="ROWNUMID2" src="ROWNUM1"></rw:field></td>
 </tr>
</rw:foreach>

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=38 style='width:29pt'></td>
  <td width=61 style='width:50pt'></td>
  <td width=56 style='width:42pt'></td>
  <td width=133 style='width:100pt'></td>
  <td width=43 style='width:32pt'></td>
  <td width=34 style='width:25pt'></td>
  <td width=58 style='width:43pt'></td>
  <td width=34 style='width:26pt'></td>
  <td width=37 style='width:28pt'></td>
  <td width=41 style='width:31pt'></td>
  <td width=52 style='width:39pt'></td>
  <td width=60 style='width:50pt'></td>
  <td width=60 style='width:50pt'></td>
  <td width=85 style='width:74pt'></td>
  <td width=50 style='width:40pt'></td>
  <td width=37 style='width:28pt'></td>
  <td width=41 style='width:31pt'></td>
  <td width=52 style='width:39pt'></td>
  <td width=52 style='width:39pt'></td>
  <td width=48 style='width:36pt'></td>
  <td width=47 style='width:35pt'></td>
  <td width=78 style='width:59pt'></td>
  <td width=120 style='width:90pt'></td>
  <td width=69 style='width:52pt'></td>
  <td width=23 style='width:17pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
