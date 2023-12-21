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
<report name="EMAS_ACC_BKDW_MONTHLY" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EMAS_ACC_BKDW_MONTHLY" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="p_selectedroad" datatype="character" width="40"
     initialValue="AYE" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TIME1" datatype="date" initialValue="01/08/2004"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TIME2" datatype="date" precision="10"
     initialValue="20/08/2004" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="REQUESTOR" datatype="character" width="50"
     precision="10" validationTrigger="requestorvalidtrigger" defaultWidth="0"
     defaultHeight="0"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[SELECT ROWNUM, A.* FROM (
SELECT TO_CHAR(a.date_time,'DD/MM/YYYY') str_date,decode(a.eway_name,'TUN','CTE TUNNEL',a.eway_name) eway_name, 
case when a.IR_ID_SEQ > 1 then null else a.ir_id end as ir_id, 
case when a.IR_ID_SEQ > 1 then null else a.els_id end as els_id, 
(case when a.veh_cat=7 then null else a.veh_cat end) as veh_cat, a.ch, a.towed_veh_no, SUBSTR(c.dir_desc,9) str_dir, 
TO_CHAR(a.tc_called_time,'HH24:MI') str_tc_called_time,

DECODE(TO_CHAR(a.tc_arrived_time,'yyyy'),'1970',NULL,TO_CHAR(a.tc_arrived_time,'HH24:MI')) str_tc_arrived_time,
DECODE(TO_CHAR(a.tc_cleared_time,'YYYY'),'1970',NULL,TO_CHAR(a.tc_cleared_time,'HH24:MI')) str_tc_cleared_time,
round(DECODE(TO_CHAR(a.tc_arrived_time,'yyyy'),'1970',NULL,(TRUNC(a.tc_arrived_time,'MI')-TRUNC(a.tc_called_time,'MI'))*1440)) tc_response_time,
round(DECODE(TO_CHAR(a.tc_cleared_time,'yyyy'),'1970',NULL,(TRUNC(a.tc_cleared_time,'MI')-TRUNC(a.tc_arrived_time,'MI'))*1440)) tc_clearance_time,
round(DECODE(TO_CHAR(a.tc_cleared_time,'yyyy'),'1970',NULL,(TRUNC(a.tc_cleared_time,'MI')-TRUNC(a.tc_called_time,'MI'))*1440)) tc_recovery_time,

cause,DECODE(a.action,0,'Tow',1,'Assist',2,'OTC/OTM',3,'Move Off','Others') action,

DECODE(TO_CHAR(a.otc_arrived_time,'yyyy'),'1970',NULL,TO_CHAR(a.otc_arrived_time,'HH24:MI')) str_otc_arrived_time,
DECODE(TO_CHAR(a.otc_cleared_time,'yyyy'),'1970',NULL,TO_CHAR(a.otc_cleared_time,'HH24:MI')) str_otc_cleared_time,
round(DECODE(TO_CHAR(a.otc_arrived_time,'yyyy'),'1970',NULL,(TRUNC(a.otc_arrived_time,'MI')-TRUNC(a.tc_called_time,'MI'))*1440)) otc_response_time,
round(DECODE(TO_CHAR(a.otc_cleared_time,'yyyy'),'1970',NULL,(TRUNC(a.otc_cleared_time,'MI')-TRUNC(a.otc_arrived_time,'MI'))*1440)) otc_clearance_time,	  
round(DECODE(TO_CHAR(a.otc_cleared_time,'yyyy'),'1970',NULL,(TRUNC(a.otc_cleared_time,'MI')-TRUNC(a.tc_called_time,'MI'))*1440)) otc_recovery_time,

a.veh_no, a.company_name, a.remarks, a.IR_ID_SEQ, b.source_desc        

FROM STM_EMAS_ACC_BKDW_MONTHLY a,IR_SOURCE b,IR_DIR c 


WHERE a.eway_name=c.eway_name  
AND a.dir=c.dir_id  
AND a.source=b.source_id 

AND  date_time >= :TIME1 AND date_time < :TIME2+1  
AND a.eway_name=:p_selectedroad   
AND b.disp_seq <> -1 

ORDER BY a.date_time, a.ir_id, a.IR_ID_SEQ     
) A ]]>
      </select>
      <displayInfo x="3.45215" y="0.03101" width="0.69995" height="0.19995"/>
      <group name="G_rownum">
        <displayInfo x="2.69275" y="0.52271" width="2.21448" height="4.53223"
        />
        <dataItem name="IR_ID_SEQ" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ir Id Seq">
          <dataDescriptor expression="IR_ID_SEQ"
           descriptiveExpression="IR_ID_SEQ" order="26"
           oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ROWNUM" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="REMARKS" datatype="vchar2" columnOrder="38"
         width="2000" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Remarks">
          <dataDescriptor expression="REMARKS" descriptiveExpression="REMARKS"
           order="25" width="2000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOWED_VEH_NO" datatype="vchar2" columnOrder="37"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Towed Veh No">
          <dataDescriptor expression="TOWED_VEH_NO"
           descriptiveExpression="TOWED_VEH_NO" order="8" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="action" datatype="vchar2" columnOrder="36" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Action">
          <xmlSettings xmlTag="DECODE_ACTION_0_TOW_1_ASSIST_2"/>
          <dataDescriptor expression="ACTION" descriptiveExpression="ACTION"
           order="17" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="str_tc_called_time" datatype="vchar2" columnOrder="31"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Str Tc Called Time">
          <dataDescriptor expression="STR_TC_CALLED_TIME"
           descriptiveExpression="STR_TC_CALLED_TIME" order="10" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="str_tc_arrived_time" datatype="vchar2"
         columnOrder="32" width="5" defaultWidth="50000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Str Tc Arrived Time">
          <dataDescriptor expression="STR_TC_ARRIVED_TIME"
           descriptiveExpression="STR_TC_ARRIVED_TIME" order="11" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="str_tc_cleared_time" datatype="vchar2"
         columnOrder="33" width="5" defaultWidth="50000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Str Tc Cleared Time">
          <dataDescriptor expression="STR_TC_CLEARED_TIME"
           descriptiveExpression="STR_TC_CLEARED_TIME" order="12" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="str_otc_arrived_time" datatype="vchar2"
         columnOrder="34" width="5" defaultWidth="50000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Str Otc Arrived Time">
          <dataDescriptor expression="STR_OTC_ARRIVED_TIME"
           descriptiveExpression="STR_OTC_ARRIVED_TIME" order="18" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="str_otc_cleared_time" datatype="vchar2"
         columnOrder="35" width="5" defaultWidth="50000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Str Otc Cleared Time">
          <dataDescriptor expression="STR_OTC_CLEARED_TIME"
           descriptiveExpression="STR_OTC_CLEARED_TIME" order="19" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="str_dir" datatype="vchar2" columnOrder="30" width="42"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Str Dir">
          <dataDescriptor expression="STR_DIR" descriptiveExpression="STR_DIR"
           order="9" width="42"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="str_date" datatype="vchar2" columnOrder="14"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Str Date">
          <dataDescriptor expression="STR_DATE"
           descriptiveExpression="STR_DATE" order="2" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="eway_name1" datatype="vchar2" columnOrder="15"
         width="50" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Eway Name1">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="3" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ir_id" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="4" oracleDatatype="number" width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="els_id" datatype="vchar2" columnOrder="17" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="5" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="veh_cat" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Veh Cat">
          <dataDescriptor expression="VEH_CAT" descriptiveExpression="VEH_CAT"
           order="6" oracleDatatype="number" width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CH" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ch">
          <dataDescriptor expression="CH" descriptiveExpression="CH" order="7"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="tc_response_time" oracleDatatype="number"
         columnOrder="20" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Tc Response Time">
          <dataDescriptor expression="TC_RESPONSE_TIME"
           descriptiveExpression="TC_RESPONSE_TIME" order="13"
           oracleDatatype="number" width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="tc_clearance_time" oracleDatatype="number"
         columnOrder="21" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Tc Clearance Time">
          <dataDescriptor expression="TC_CLEARANCE_TIME"
           descriptiveExpression="TC_CLEARANCE_TIME" order="14"
           oracleDatatype="number" width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="tc_recovery_time" oracleDatatype="number"
         columnOrder="22" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Tc Recovery Time">
          <dataDescriptor expression="TC_RECOVERY_TIME"
           descriptiveExpression="TC_RECOVERY_TIME" order="15"
           oracleDatatype="number" width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="cause" datatype="vchar2" columnOrder="23" width="50"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cause">
          <dataDescriptor expression="CAUSE" descriptiveExpression="CAUSE"
           order="16" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="otc_response_time" oracleDatatype="number"
         columnOrder="24" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Otc Response Time">
          <dataDescriptor expression="OTC_RESPONSE_TIME"
           descriptiveExpression="OTC_RESPONSE_TIME" order="20"
           oracleDatatype="number" width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="otc_clearance_time" oracleDatatype="number"
         columnOrder="25" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Otc Clearance Time">
          <dataDescriptor expression="OTC_CLEARANCE_TIME"
           descriptiveExpression="OTC_CLEARANCE_TIME" order="21"
           oracleDatatype="number" width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="otc_recovery_time" oracleDatatype="number"
         columnOrder="26" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Otc Recovery Time">
          <dataDescriptor expression="OTC_RECOVERY_TIME"
           descriptiveExpression="OTC_RECOVERY_TIME" order="22"
           oracleDatatype="number" width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="veh_no" datatype="vchar2" columnOrder="27"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Veh No">
          <dataDescriptor expression="VEH_NO" descriptiveExpression="VEH_NO"
           order="23" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="company_name" datatype="vchar2" columnOrder="28"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Company Name">
          <dataDescriptor expression="COMPANY_NAME"
           descriptiveExpression="COMPANY_NAME" order="24" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="source_desc" datatype="vchar2" columnOrder="29"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Source Desc">
          <dataDescriptor expression="SOURCE_DESC"
           descriptiveExpression="SOURCE_DESC" order="27" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_roadname" source="cf_roadnameformula"
     datatype="character" width="100" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="5.15625" y="0.20825" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="cf_roadnameformula" returnType="character">
      <textSource>
      <![CDATA[function CF_roadnameFormula return Char is
begin
		if :P_SELECTEDROAD = 'TUN' then 
			return('CTE TUNNEL');
		else 
			return(:P_SELECTEDROAD);
		end if;   
end;]]>
      </textSource>
    </function>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  insert into stm_sp_performance_log(sp_report,type,message,startlog,endlog,userid) values ('SP_STM_EMAS_ACC_BKDW_Monthly','Expressway Accident and Breakdown Details','PARAMETERS: Start Date: '||:TIME1||', End Date: '||:TIME2,LOCALTIMESTAMP, LOCALTIMESTAMP,:REQUESTOR);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="requestorvalidtrigger">
      <textSource>
      <![CDATA[function REQUESTORValidTrigger return boolean is
begin
  
  return (TRUE);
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

<html xmlns:o="urn:schemas-microsoft-com:office:office"
xmlns:x="urn:schemas-microsoft-com:office:excel"
xmlns="http://www.w3.org/TR/REC-html40">

<head>

<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>
<meta name=Generator content="Microsoft Excel 9">

<link rel=File-List href="./EA_ACC_BKDW_MONTHLY_files/filelist.xml">
<link rel=Edit-Time-Data href="./EA_ACC_BKDW_MONTHLY_files/editdata.mso">
<link rel=OLE-Object-Data href="./EA_ACC_BKDW_MONTHLY_files/oledata.mso">

<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>KHIN KHIN SU</o:Author>
  <o:LastAuthor>KHIN KHIN SU</o:LastAuthor>
  <o:Created>2010-12-17T18:30:56Z</o:Created>
  <o:LastSaved>2010-12-21T15:30:56Z</o:LastSaved>
  <o:Company>STERIA ASIA</o:Company>
  <o:Version>1.0</o:Version>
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

<!-- title -->
<tr><td colspan=26>
<table border=0 width='100%'>
 <tr height=14 style='height:10.2pt; text-align:left'>
  <td height=14 class=xl28 colspan=4> 
   <rw:field id="time1" src="TIME1"></rw:field> To <rw:field id="time2" src="TIME2"></rw:field></td>
  <td colspan=22>
<font style='font-size:10.0pt;font-weight:700; '>All Accidents and Breakdown Details for Expressway</font></td>
 </tr>
</table></td></tr>

<!-- column header -->
 <tr height=14 style='height:10.2pt'>
  <td colspan=26 height=14 class=xl29><rw:field id="eway_nameId" src="CF_roadname"></rw:field></td>
 </tr>
 <tr height=14 style='height:10.2pt' >
  <td rowspan=3 height=42 class=xl30 style='height:30.6pt'>S/N</td>
  <td rowspan=3 class=xl30>Date</td>
  <td rowspan=3 class=xl30>IR_ID</td>
  <td rowspan=3 class=xl30>ELS</td>
  <td rowspan=3 class=xl30>Veh Cat</td>
  <td colspan=2 rowspan=2 class=xl31>Location</td>
  <td colspan=6 rowspan=2 class=xl31>EMAS Vehicle Recovery Service</td>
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
  <td height=14 class=xl25 style='height:10.2pt'>Km</td>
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

<!-- details -->
<rw:foreach id="G_ROWNUMID" src="G_ROWNUM">
 <tr height=14 style='height:10.2pt' border=1>
  <td height=14 class=xl25 style='height:10.2pt' x:num><rw:field id="ROWNUMID" src="ROWNUM"></rw:field></td>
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
  <td class=xl25 x:num><rw:field id="ROWNUMID2" src="ROWNUM"></rw:field></td>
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
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         