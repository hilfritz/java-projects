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
<report name="TM5_4_zcha" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TM5_4_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_configdate" datatype="date" precision="10"
     inputMask=" dd/mm/yyyy hh24:mi:ss" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ds" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_sdate1" datatype="date" precision="10"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_edate1" datatype="date" precision="10"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_sdate2" datatype="date" precision="10"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_edate2" datatype="date" precision="10"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="day" datatype="character" width="7" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_stime" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_inv" datatype="number" width="2" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="holiday" datatype="number" width="1" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_mptime1" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_mptime2" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_optime1" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_optime2" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_eptime1" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_eptime2" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_zone" datatype="character" width="50"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="username" datatype="character" width="50"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT
VOL_MON1, 
VOL_MON2, 
decode(vol_mon1,0,null,(VOL_MON2-VOL_MON1)/VOL_MON1) CHANGE,
TIME_PERIOD
FROM TM_TRAFCON_DATA TM54
where substr(time_period,-5)<=:p_mptime2 and  tm54.time_period is not null 
order by time_period]]>
      </select>
      <displayInfo x="0.15637" y="0.48975" width="0.69995" height="0.19995"/>
      <group name="G_VOL_1">
        <displayInfo x="0.08728" y="1.16858" width="1.12109" height="0.94336"
        />
        <dataItem name="CHANGE" datatype="vchar2" columnOrder="33" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Change">
          <dataDescriptor
           expression="decode ( vol_mon1 , 0 , null , ( VOL_MON2 - VOL_MON1 ) / VOL_MON1 )"
           descriptiveExpression="CHANGE" order="3" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VOL_MON1" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Vol Mon1">
          <dataDescriptor expression="VOL_MON1"
           descriptiveExpression="VOL_MON1" order="1" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VOL_MON2" oracleDatatype="number" columnOrder="31"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Vol Mon2">
          <dataDescriptor expression="VOL_MON2"
           descriptiveExpression="VOL_MON2" order="2" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TIME_PERIOD" datatype="vchar2" columnOrder="32"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Time Period">
          <dataDescriptor expression="TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="4" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT VOL_MON1  V1, VOL_MON2 V2,
decode(vol_mon1,0,null,(VOL_MON2-VOL_MON1)/VOL_MON1)  V3
FROM TM_TRAFCON_DATA
where peak_desc = 'Morning Peak'
]]>
      </select>
      <displayInfo x="1.44873" y="0.43774" width="0.69995" height="0.19995"/>
      <group name="G_M_PEAK_VOL">
        <displayInfo x="1.32312" y="1.17712" width="1.08325" height="0.94336"
        />
        <dataItem name="V3" datatype="vchar2" columnOrder="36" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="V3">
          <dataDescriptor
           expression="decode ( vol_mon1 , 0 , null , ( VOL_MON2 - VOL_MON1 ) / VOL_MON1 )"
           descriptiveExpression="V3" order="3" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="V1" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="V1">
          <xmlSettings xmlTag="AVG_ALL_TM54_VOL_MON1"/>
          <dataDescriptor expression="VOL_MON1" descriptiveExpression="V1"
           order="1" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="V2" oracleDatatype="number" columnOrder="35"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="V2">
          <xmlSettings xmlTag="AVG_TM54_VOL_MON2"/>
          <dataDescriptor expression="VOL_MON2" descriptiveExpression="V2"
           order="2" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[SELECT VOL_MON1 NV1, VOL_MON2  NV2,
decode(vol_mon1,0,null,(VOL_MON2-VOL_MON1)/VOL_MON1)  NV3 
FROM TM_TRAFCON_DATA
where peak_desc = 'Off Peak' 
]]>
      </select>
      <displayInfo x="4.33337" y="0.34399" width="0.69995" height="0.19995"/>
      <group name="G_NONPEAK_VOL">
        <displayInfo x="4.11487" y="1.15833" width="1.22925" height="0.94336"
        />
        <dataItem name="NV1" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Nv1">
          <dataDescriptor expression="VOL_MON1" descriptiveExpression="NV1"
           order="1" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NV2" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Nv2">
          <dataDescriptor expression="VOL_MON2" descriptiveExpression="NV2"
           order="2" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NV3" datatype="vchar2" columnOrder="39" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Nv3">
          <dataDescriptor
           expression="decode ( vol_mon1 , 0 , null , ( VOL_MON2 - VOL_MON1 ) / VOL_MON1 )"
           descriptiveExpression="NV3" order="3" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[SELECT sum(VOL_MON1) TV1, sum(VOL_MON2)  TV2,
decode(sum(vol_mon1),0,null,(sum(VOL_MON2)-sum(VOL_MON1))/sum(VOL_MON1))  TV3
FROM TM_TRAFCON_DATA TM54 
where peak_desc is not null  ]]>
      </select>
      <displayInfo x="8.41663" y="0.37512" width="0.69995" height="0.19995"/>
      <group name="G_TOTAL">
        <displayInfo x="8.24792" y="1.16870" width="1.09998" height="0.94336"
        />
        <dataItem name="TV1" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Tv1">
          <dataDescriptor expression="sum ( VOL_MON1 )"
           descriptiveExpression="TV1" order="1" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TV2" oracleDatatype="number" columnOrder="41"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Tv2">
          <dataDescriptor expression="sum ( VOL_MON2 )"
           descriptiveExpression="TV2" order="2" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TV3" datatype="vchar2" columnOrder="42" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Tv3">
          <dataDescriptor
           expression="decode ( sum ( vol_mon1 ) , 0 , null , ( sum ( VOL_MON2 ) - sum ( VOL_MON1 ) ) / sum ( VOL_MON1 ) )"
           descriptiveExpression="TV3" order="3" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select>
      <![CDATA[SELECT ALL TM_TRAFCON_DATA.VOL_MON1, TM_TRAFCON_DATA.VOL_MON2, 
decode(vol_mon1,0,null,(TM_TRAFCON_DATA.VOL_MON2-TM_TRAFCON_DATA.VOL_MON1)/TM_TRAFCON_DATA.VOL_MON1)  CHANGE,
TM_TRAFCON_DATA.TIME_PERIOD
FROM TM_TRAFCON_DATA
where substr(TM_TRAFCON_DATA.time_period,1,5)>=:p_mptime2 and substr(TM_TRAFCON_DATA.time_period,-5)<=:p_optime2  
and  TM_TRAFCON_DATA.time_period is not null 
order by time_period]]>
      </select>
      <displayInfo x="3.00012" y="0.40625" width="0.69995" height="0.19995"/>
      <group name="G_VOL_2">
        <displayInfo x="2.60803" y="1.16870" width="1.26709" height="0.94336"
        />
        <dataItem name="VOL_MON3" oracleDatatype="number" columnOrder="43"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Vol Mon3">
          <dataDescriptor expression="TM_TRAFCON_DATA.VOL_MON1"
           descriptiveExpression="VOL_MON1" order="1" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VOL_MON4" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Vol Mon4">
          <dataDescriptor expression="TM_TRAFCON_DATA.VOL_MON2"
           descriptiveExpression="VOL_MON2" order="2" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CHANGE1" datatype="vchar2" columnOrder="45" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Change1">
          <dataDescriptor
           expression="decode ( vol_mon1 , 0 , null , ( TM_TRAFCON_DATA.VOL_MON2 - TM_TRAFCON_DATA.VOL_MON1 ) / TM_TRAFCON_DATA.VOL_MON1 )"
           descriptiveExpression="CHANGE" order="3" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TIME_PERIOD1" datatype="vchar2" columnOrder="46"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Time Period1">
          <dataDescriptor expression="TM_TRAFCON_DATA.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="4" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_6">
      <select>
      <![CDATA[SELECT ALL TM54.VOL_MON1, TM54.VOL_MON2, 
decode(vol_mon1,0,null,(TM54.VOL_MON2-TM54.VOL_MON1)/TM54.VOL_MON1) CHANGE,
TM54.TIME_PERIOD
FROM TM_TRAFCON_DATA TM54
where substr(tm54.time_period,1,5)>=:p_optime2 and substr(tm54.time_period,-5)<=:p_eptime2  
and  tm54.time_period is not null 
order by time_period]]>
      </select>
      <displayInfo x="5.80212" y="0.33337" width="0.69995" height="0.19995"/>
      <group name="G_VOL_3">
        <displayInfo x="5.47266" y="1.14783" width="1.37964" height="0.94336"
        />
        <dataItem name="VOL_MON5" oracleDatatype="number" columnOrder="47"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Vol Mon5">
          <dataDescriptor expression="TM54.VOL_MON1"
           descriptiveExpression="VOL_MON1" order="1" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VOL_MON6" oracleDatatype="number" columnOrder="48"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Vol Mon6">
          <dataDescriptor expression="TM54.VOL_MON2"
           descriptiveExpression="VOL_MON2" order="2" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CHANGE2" datatype="vchar2" columnOrder="49" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Change2">
          <dataDescriptor
           expression="decode ( vol_mon1 , 0 , null , ( TM54.VOL_MON2 - TM54.VOL_MON1 ) / TM54.VOL_MON1 )"
           descriptiveExpression="CHANGE" order="3" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TIME_PERIOD2" datatype="vchar2" columnOrder="50"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Time Period2">
          <dataDescriptor expression="TM54.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="4" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_7">
      <select>
      <![CDATA[SELECT sum(VOL_MON1) EV1, sum(VOL_MON2)  EV2,
decode(sum(vol_mon1),0,null,(sum(VOL_MON2)-sum(VOL_MON1))/sum(VOL_MON1))  EV3
FROM TM_TRAFCON_DATA
where peak_desc = 'Evening Peak' ]]>
      </select>
      <displayInfo x="7.20837" y="0.34375" width="0.69995" height="0.22083"/>
      <group name="G_E_PEAK_VOL">
        <displayInfo x="7.01880" y="1.14587" width="1.09998" height="0.94336"
        />
        <dataItem name="EV1" oracleDatatype="number" columnOrder="51"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ev1">
          <xmlSettings xmlTag="NV4"/>
          <dataDescriptor expression="sum ( VOL_MON1 )"
           descriptiveExpression="EV1" order="1" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EV2" oracleDatatype="number" columnOrder="52"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ev2">
          <xmlSettings xmlTag="NV5"/>
          <dataDescriptor expression="sum ( VOL_MON2 )"
           descriptiveExpression="EV2" order="2" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EV3" datatype="vchar2" columnOrder="53" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ev3">
          <xmlSettings xmlTag="NV6"/>
          <dataDescriptor
           expression="decode ( sum ( vol_mon1 ) , 0 , null , ( sum ( VOL_MON2 ) - sum ( VOL_MON1 ) ) / sum ( VOL_MON1 ) )"
           descriptiveExpression="EV3" order="3" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_MON1" source="cf_mon1formula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="0.25000" y="2.40637" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="cf_zone_desc" source="cf_zone_descformula"
     datatype="character" width="50" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="0.62512" y="3.27087" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_MON2" source="cf_mon2formula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="1.43726" y="2.40613" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  erp.ERP_TRAFCON_NEW(:p_configdate, 
	:p_ds,:p_sdate1,:p_edate1,:p_sdate2,
	:p_edate2,:day,:holiday,:p_stime,
	:P_etime,:p_inv,:p_mptime1,:p_mptime2,
	:p_optime1,:p_optime2,:p_eptime1,:p_eptime2,
	:p_zone,:username);
	return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_mon2formula" returnType="character">
      <textSource>
      <![CDATA[function CF_MON2Formula return char is
begin
    return(to_char(:p_sdate2,'Month yyyy'));
end;]]>
      </textSource>
    </function>
    <function name="cf_mon1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_MON1Formula return Char is
begin
    return(to_char(:p_sdate1,'Month yyyy'));
end;]]>
      </textSource>
    </function>
    <function name="cf_zone_descformula" returnType="character">
      <textSource>
      <![CDATA[function cf_zone_descFormula return Char is
begin
  return(upper(substr(:p_zone,3)));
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
	text-align:center;
	border:.5pt solid windowtext;}

.xl25
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;}

.xl26
	{mso-style-parent:style0;
	text-align:center;}

.xl27
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
	white-space:normal;}

.xl28
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
	white-space:normal;}
.xl29
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
    white-space:normal;}

.xl30
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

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
      <x:HorizontalResolution>-4</x:HorizontalResolution>
      <x:VerticalResolution>0</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>6</x:ActiveRow>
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
  <x:Formula>={&quot;'Sheet1'!$D$8&quot;}</x:Formula>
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
  <x:Formula>=&quot;Z:\Shirleen\excel\TM5.4.htm&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Title</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;TM5&quot;</x:Formula>
 </x:ExcelName>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=721 style='border-collapse:
 collapse;table-layout:fixed;width:542pt'>
 <col width=60 style='mso-width-source:userset;mso-width-alt:2194;width:45pt'>
 <col width=169 style='mso-width-source:userset;mso-width-alt:6180;width:127pt'>
 <col width=138 style='mso-width-source:userset;mso-width-alt:5046;width:104pt'>
 <col width=142 style='mso-width-source:userset;mso-width-alt:5193;width:107pt'>
 <col width=212 style='mso-width-source:userset;mso-width-alt:7753;width:159pt'>

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl26 width=60 style='height:12.75pt;width:45pt'></td>
  <td colspan=4 class=xl29 width=661 style='width:497pt;text-align:center'>TRAFFIC VOLUME REPORT</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=5 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'> 
  <td height=17 class=xl26 width=60 style='height:12.75pt;width:45pt'></td>
  <td colspan=4 class=xl29 >COMPARISON OF TRAFFIC VOLUME ENTERING <rw:field id="cf_zone_desc" src="cf_zone_desc"> &Field </rw:field></td>
 </tr>
 
 <tr height=17 style='height:12.75pt'> 
 <td height=17 class=xl26 width=60 style='height:12.75pt;width:45pt'></td>
 <td colspan=4 class=xl29 >FOR THE MONTH OF <rw:field id="Cf_mon1_0" src="cf_mon1"> &Field </rw:field> AND 
  <rw:field id="cf_mon2_0" src="cf_mon2"> &Field </rw:field></td>
 </tr>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=5 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl30>Time Slot</td>
  <td class=xl30 style='border-left:none'><rw:field id="cf_mon1_1" src="cf_mon1"> &Field </rw:field></td>
  <td class=xl30 style='border-left:none'><rw:field id="cf_mon2_1" src="cf_mon2"> &Field </rw:field></td>
  <td class=xl30 style='border-left:none'>Percentage Change</td>
 </tr>
 <rw:foreach id="g_vol_1" src="g_vol_1">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24 style='border-top:none'><rw:field id="time_period" src="time_period"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="vol_mon1" src="vol_mon1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="vol_mon2" src="vol_mon2"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none;mso-number-format:"0\.0%"' x:num><rw:field id="change" src="change"> &Field </rw:field></td>
 </tr>
</rw:foreach>

<rw:foreach id="g_vol_2" src="g_vol_2">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl28 width=169 style='border-top:none;width:127pt'><rw:field id="time_PERIOD1" src="time_period1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="vol_mon3" src="vol_mon3"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="vol_mon4" src="vol_mon4"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none;mso-number-format:"0\.0%"' x:num><rw:field id="change1" src="change1"> &Field </rw:field></td>
 </tr>
</rw:foreach>
 
<rw:foreach id="g_vol_3" src="g_vol_3">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl28 width=169 style='border-top:none;width:127pt'><rw:field id="time_period2" src="time_period2"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="vol_mon5" src="vol_mon5"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="vol_mon6" src="vol_mon6"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none;mso-number-format:"0\.0%"' x:num><rw:field id="change2" src="change2"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr rowspan="5">
     <td>&nbsp;</td>
 </tr>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl30 colspan="4">Summary</td>
 </tr>
 
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl27 width=169 style='border-top:none;width:127pt'>Morning Peak
  Sub-Total (<rw:field id="mpfrom" src="p_mptime1"> &Field </rw:field> - <rw:field id="mpto" src="p_mptime2"> &Field </rw:field>)</td>

 <rw:foreach id="G_M_PEAK_VOL" src="G_M_PEAK_VOL">
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="v1" src="v1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="v2" src="v2"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none;mso-number-format:"0\.0%"' x:num><rw:field id="v3" src="v3"> &Field </rw:field></td>
 </rw:foreach>

 </tr>
 
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl27 width=169 style='border-top:none;width:127pt'>Off-Peak
  Sub-Total<span style="mso-spacerun: yes">   </span>(<rw:field id="opfrom" src="p_optime1"> &Field </rw:field> - <rw:field id="opto" src="p_optime2"> &Field </rw:field>)</td>

<rw:foreach id="g_nonpeak_vol" src="g_nonpeak_vol">
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="nv1" src="nv1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="nv2" src="nv2"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none;mso-number-format:"0\.0%"' x:num><rw:field id="nv3" src="nv3"> &Field </rw:field></td>
</rw:foreach>

 </tr>
 
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl27 width=169 style='border-top:none;width:127pt'>Evening Peak
  Sub-Total (<rw:field id="epfrom" src="p_eptime1"> &Field </rw:field> - <rw:field id="epto" src="p_eptime2"> &Field </rw:field>)</td>

<rw:foreach id="G_E_PEAK_VOL" src="G_E_PEAK_VOL">
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="ev1" src="ev1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="ev2" src="ev2"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none;mso-number-format:"0\.0%"' x:num><rw:field id="ev3" src="ev3"> &Field </rw:field></td>
</rw:foreach>

 </tr>
 
 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td>
  <td class=xl25 style='border-top:none'>Total (<rw:field id="peakfrom" src="p_mptime1"> &Field </rw:field> - <rw:field id="peakto" src="p_eptime2"> &Field </rw:field>)</td>

<rw:foreach id="g_total" src="g_total">
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="tv1" src="tv1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="tv2" src="tv2"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none;mso-number-format:"0\.0%"' x:num><rw:field id="tv3" src="tv3"> &Field </rw:field></td>
</rw:foreach>

 </tr>
 
 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=60 style='width:45pt'></td>
  <td width=169 style='width:127pt'></td>
  <td width=138 style='width:104pt'></td>
  <td width=142 style='width:107pt'></td>
  <td width=212 style='width:159pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         