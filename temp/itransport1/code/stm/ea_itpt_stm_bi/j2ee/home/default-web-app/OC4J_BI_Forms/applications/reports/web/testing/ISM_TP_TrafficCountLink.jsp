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
<report name="Traffic_Cnt_Link_Mid_Block" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TRAFFIC_CNT_LINK_MID_BLOCK" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_equip_id" datatype="character" width="50"
     precision="50" initialValue="DET_506055" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_gantry_id" datatype="character" width="100"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_site_id" datatype="character" width="10"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ewaylab" datatype="character" width="50"
     precision="50" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_sdate" datatype="date" precision="10"
     initialValue="01/06/2011" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_edate" datatype="date" precision="10"
     initialValue="01/06/2011" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_d_selected" datatype="character" width="4"
     precision="4" initialValue="100" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_dir" datatype="number" width="1" precision="1"
     initialValue="0" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_cate" datatype="character" width="5" precision="5"
     initialValue="EA" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL TP42.TIME_PERIOD time_period, 
TP42.CAR car, TP42.TAXI taxi, TP42.CAR_TAXI car_taxi, TP42.MOTORCYCLE motorcycle, TP42.LGV lgv, 
TP42.HGV, TP42.BUS bus, TP42.BUS_HGV bus_hgv, TP42.VHGV vhgv, TP42.SPEED speed
FROM TP_MIDBLOCK_TRAFFIC_COUNT TP42 
order by seq_no]]>
      </select>
      <displayInfo x="1.45825" y="0.23962" width="0.69995" height="0.19995"/>
      <group name="G_count">
        <displayInfo x="1.47778" y="0.93738" width="1.39001" height="2.65234"
        />
        <dataItem name="TIME_PERIOD" datatype="vchar2" columnOrder="20"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Time Period">
          <dataDescriptor expression="TP42.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="1" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAR" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Car">
          <dataDescriptor expression="TP42.CAR" descriptiveExpression="CAR"
           order="2" oracleDatatype="number" width="22" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TAXI" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Taxi">
          <dataDescriptor expression="TP42.TAXI" descriptiveExpression="TAXI"
           order="3" oracleDatatype="number" width="22" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAR_TAXI" oracleDatatype="number" columnOrder="23"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Car Taxi">
          <dataDescriptor expression="TP42.CAR_TAXI"
           descriptiveExpression="CAR_TAXI" order="4" oracleDatatype="number"
           width="22" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MOTORCYCLE" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Motorcycle">
          <dataDescriptor expression="TP42.MOTORCYCLE"
           descriptiveExpression="MOTORCYCLE" order="5"
           oracleDatatype="number" width="22" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LGV" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Lgv">
          <dataDescriptor expression="TP42.LGV" descriptiveExpression="LGV"
           order="6" oracleDatatype="number" width="22" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="HGV" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Hgv">
          <dataDescriptor expression="TP42.HGV" descriptiveExpression="HGV"
           order="7" oracleDatatype="number" width="22" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="BUS" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Bus">
          <dataDescriptor expression="TP42.BUS" descriptiveExpression="BUS"
           order="8" oracleDatatype="number" width="22" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="BUS_HGV" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Bus Hgv">
          <dataDescriptor expression="TP42.BUS_HGV"
           descriptiveExpression="BUS_HGV" order="9" oracleDatatype="number"
           width="22" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VHGV" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Vhgv">
          <dataDescriptor expression="TP42.VHGV" descriptiveExpression="VHGV"
           order="10" oracleDatatype="number" width="22" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SPEED" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Speed">
          <dataDescriptor expression="TP42.SPEED"
           descriptiveExpression="SPEED" order="11" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_total_veh" source="cf_total_vehformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Total Veh"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_total_pcu" source="cf_total_pcuformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Total Pcu"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL TP42_ERP.CAR, TP42_ERP.TAXI, 
TP42_ERP.TIME_PERIOD, TP42_ERP.CAR_TAXI, TP42_ERP.LGV, TP42_ERP.MOTORCYCLE, 
TP42_ERP.HGV, TP42_ERP.BUS, TP42_ERP.BUS_HGV, TP42_ERP.VHGV
FROM TP_MIDBLOCK_TRAFFIC_ERP TP42_ERP 
order by time_period]]>
      </select>
      <displayInfo x="4.32288" y="1.09375" width="0.69995" height="0.19995"/>
      <group name="G_ERP">
        <displayInfo x="3.95715" y="1.61658" width="1.45251" height="1.79785"
        />
        <dataItem name="TIME_PERIOD1" datatype="vchar2" columnOrder="35"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Time Period1">
          <dataDescriptor expression="TP42_ERP.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="3" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAR1" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Car1">
          <dataDescriptor expression="TP42_ERP.CAR"
           descriptiveExpression="CAR" order="1" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TAXI1" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Taxi1">
          <dataDescriptor expression="TP42_ERP.TAXI"
           descriptiveExpression="TAXI" order="2" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAR_TAXI1" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Car Taxi1">
          <dataDescriptor expression="TP42_ERP.CAR_TAXI"
           descriptiveExpression="CAR_TAXI" order="4" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LGV1" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Lgv1">
          <dataDescriptor expression="TP42_ERP.LGV"
           descriptiveExpression="LGV" order="5" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MOTORCYCLE1" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Motorcycle1">
          <dataDescriptor expression="TP42_ERP.MOTORCYCLE"
           descriptiveExpression="MOTORCYCLE" order="6"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="HGV1" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Hgv1">
          <dataDescriptor expression="TP42_ERP.HGV"
           descriptiveExpression="HGV" order="7" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="BUS1" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Bus1">
          <dataDescriptor expression="TP42_ERP.BUS"
           descriptiveExpression="BUS" order="8" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="BUS_HGV1" oracleDatatype="number" columnOrder="41"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Bus Hgv1">
          <dataDescriptor expression="TP42_ERP.BUS_HGV"
           descriptiveExpression="BUS_HGV" order="9" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VHGV1" oracleDatatype="number" columnOrder="42"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Vhgv1">
          <dataDescriptor expression="TP42_ERP.VHGV"
           descriptiveExpression="VHGV" order="10" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[select 
description, to_char(curr_rate,'90.99') rate 
from tp_pcu
order by veh_class]]>
      </select>
      <displayInfo x="6.01050" y="1.06262" width="0.69995" height="0.19995"/>
      <group name="G_veh_factor">
        <displayInfo x="5.79041" y="1.63757" width="1.20251" height="0.60156"
        />
        <dataItem name="description" datatype="vchar2" columnOrder="43"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Description">
          <dataDescriptor expression="description"
           descriptiveExpression="DESCRIPTION" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="rate" datatype="vchar2" columnOrder="44" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rate">
          <dataDescriptor
           expression="to_char ( curr_rate , &apos;90.99&apos; )"
           descriptiveExpression="RATE" order="2" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[SELECT ALL 
decode(:p_dir,1,DIR1,2, dir2) dir,
LOCATION
FROM TP42_COUNT_SITES
where 
SITE_ID=:p_site_id
]]>
      </select>
      <displayInfo x="3.10413" y="3.53125" width="0.69995" height="0.19995"/>
      <group name="G_dir">
        <displayInfo x="2.85803" y="3.87708" width="1.19214" height="0.60156"
        />
        <dataItem name="dir" datatype="vchar2" columnOrder="45" width="100"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir">
          <dataDescriptor
           expression="decode ( : p_dir , 1 , DIR1 , 2 , dir2 )"
           descriptiveExpression="DIR" order="1" width="100"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LOCATION" datatype="vchar2" columnOrder="46"
         width="200" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Location">
          <dataDescriptor expression="LOCATION"
           descriptiveExpression="LOCATION" order="2" width="200"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select>
      <![CDATA[select ostn_loc gantry_loc
  from erp_ostn
  where ostn_id=:p_gantry_id
]]>
      </select>
      <displayInfo x="4.82288" y="3.69788" width="0.69995" height="0.19995"/>
      <group name="G_gantry_loc">
        <displayInfo x="4.55591" y="4.09583" width="1.25464" height="0.43066"
        />
        <dataItem name="gantry_loc" datatype="vchar2" columnOrder="47"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Gantry Loc">
          <dataDescriptor expression="ostn_loc"
           descriptiveExpression="GANTRY_LOC" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_EQTDESC" source="cf_eqtdescformula" datatype="character"
     width="100" precision="100" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="0.28125" y="1.15625" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_sdate" source="cf_sdateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="3.64587" y="0.59375" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_edate" source="cf_edateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="5.01050" y="0.58337" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="cf_total_vehformula" returnType="number">
      <textSource>
      <![CDATA[function CF_total_vehFormula return Number is
begin
  	if  :car is null 
	 			and :taxi is null 
	 			and :car_taxi is null 
	 			and :motorcycle is null 
	 			and :lgv is null 
	 			and :hgv is null 
	 			and :bus is null 
	 			and :bus_hgv is null 
	 			and :vhgv is null then
			 	return(null);
  	else
				return(nvl(:car,0)+nvl(:taxi,0)+nvl(:car_taxi,0)+
	    	nvl(:motorcycle,0)+nvl(:lgv,0)+nvl(:hgv,0)+
		    nvl(:bus,0)+nvl(:bus_hgv,0)+nvl(:vhgv,0));
	end if;		
  
end;]]>
      </textSource>
    </function>
    <function name="cf_total_pcuformula" returnType="number">
      <textSource>
      <![CDATA[function CF_total_pcuFormula return Number is

l_cl1 number;
l_cl2 number;
l_cl3 number;
l_cl4 number;
l_cl5	number;
l_cl6 number;
l_cl7 number;

begin
	select curr_rate into l_cl1
	from tp_pcu 
	where veh_class=1;
	 
	select curr_rate into l_cl2
	from tp_pcu 
	where veh_class=2;

	select curr_rate into l_cl3
	from tp_pcu 
	where veh_class=3;

	select curr_rate into l_cl4
	from tp_pcu 
	where veh_class=4;

	select curr_rate into l_cl5
	from tp_pcu 
	where veh_class=5;

	select curr_rate into l_cl6
	from tp_pcu 
	where veh_class=6;

	select curr_rate into l_cl7
	from tp_pcu 
	where veh_class=7;

 	if 	:car is null 
 			and :taxi is null 
 			and :car_taxi is null 
 			and :motorcycle is null 
 			and :lgv is null 
 			and :hgv is null 
 			and :bus is null 
 			and :bus_hgv is null 
 			and :vhgv is null then
		  return(null);
  else
		  return(round(nvl(:car,0)+nvl(:taxi,0)+nvl(:car_taxi,0)*l_cl2+
   	  nvl(:motorcycle,0)*l_cl1+nvl(:lgv,0)*l_cl3+nvl(:hgv,0)*l_cl7+
      nvl(:bus,0)*l_cl6+nvl(:bus_hgv,0)*l_cl4+nvl(:vhgv,0)*l_cl5));
	end if;		

  exception
	when others then
	return(null);
end;]]>
      </textSource>
    </function>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  SP_TP_MIDBLOCK_TRAFFIC_COUNT(:P_equip_id,:p_gantry_id,:p_site_id,:p_dir,:p_sdate,:p_edate,:p_d_selected,:p_cate,:P_ewaylab);
  --(:P_equip_id,:p_gantry_id,:p_site_id,:p_dir,:p_sdate,:p_edate,:p_d_selected);

  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_sdateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_sdateFormula return Char is
begin
  return(to_char(:p_sdate,'dd-Mon-yy'));
end;]]>
      </textSource>
    </function>
    <function name="cf_edateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_edateFormula return Char is
begin
    return(to_char(:p_edate,'dd-Mon-yy'));

end;]]>
      </textSource>
    </function>
    <function name="cf_eqtdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_EQTDESCFormula return Char is 
EQTDESC CHARACTER(100);
begin 
  IF :P_CATE = 'EMAS' and :P_ewaylab in ('WVT','FCT') THEN 
		SELECT LOC_DESC INTO EQTDESC FROM GIS_ST_CAMERA WHERE EQT_ID = :P_EQUIP_ID;
  ELSIF :P_CATE = 'EMAS' and :P_ewaylab = 'KPE' THEN 
		SELECT LOC_DESC INTO EQTDESC FROM gis_kpe_open_aidc WHERE EQT_ID = :P_EQUIP_ID;
  ELSIF :P_CATE = 'EMAS' and :P_ewaylab = 'MCE' THEN 
		SELECT LOC_DESC INTO EQTDESC FROM gis_kpe_open_aidc WHERE EQT_ID = :P_EQUIP_ID;
  ELSIF :P_CATE = 'EMAS' and :P_ewaylab not in ('WVT','FCT','KPE','MCE') THEN 
		SELECT LOC_DESC INTO EQTDESC FROM GIS_FELS_TRAFFIC_ATTR WHERE EQT_ID = :P_EQUIP_ID;
  ELSIF :P_CATE = 'EA' THEN 
  		SELECT LOC_DESC INTO EQTDESC FROM GIS_EA_FELS_ATTR WHERE EQT_ID = :P_EQUIP_ID;
  END IF;
	
  RETURN EQTDESC;
  	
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
	{mso-header-data:"&C&\0022Arial\,Bold\0022&9Preliminary List of Data Requirement \(for Modelling\) from manage\.smart";
	mso-footer-data:&L&F&R&D;
	margin:.25in .25in .25in .25in;
	mso-header-margin:.25in;
	mso-footer-margin:.25in;
	mso-horizontal-page-align:center;
	mso-vertical-page-align:center;}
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
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
    mso-number-format:"$0\.00";}

.xl25
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:0000;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;}
.xl26
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl27
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	white-space:normal;}
.xl28
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;}
.xl29
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;}
.xl30
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;}
.xl31
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:0000;
	text-align:center;
	vertical-align:middle;}
.xl32
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}

.xl33
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border:.5pt solid windowtext;}
.xl34
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl35
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl36
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl37
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl38
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl39
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}
.xl40
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl41
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl42
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl43
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;}

.xl44
	{mso-style-parent:style0;
	font-size:9.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;}

.xl45
	{mso-style-parent:style0;
	font-size:9.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;}

.xl46
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
    mso-number-format:"0\.0";}

-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>General Traffic Data</x:Name>
    <x:WorksheetOptions>
     <x:DefaultRowHeight>225</x:DefaultRowHeight>
     <x:FitToPage/>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:PaperSizeIndex>9</x:PaperSizeIndex>
      <x:Scale>67</x:Scale>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>13</x:ActiveRow>
       <x:ActiveCol>15</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>8580</x:WindowHeight>
  <x:WindowWidth>12120</x:WindowWidth>
  <x:WindowTopX>120</x:WindowTopX>
  <x:WindowTopY>45</x:WindowTopY>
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
  <x:Formula>={&quot;'General Traffic Data'!$K$20&quot;}</x:Formula>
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
  <x:Formula>=&quot;01/11/2011&quot;</x:Formula>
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
  <x:Formula>=&quot;C:\excel\plan4.2.htm&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Title</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;plann4&quot;</x:Formula>
 </x:ExcelName>
</xml><![endif]-->
</head>

<body link=blue vlink=purple class=xl26>

<table x:str border=0 cellpadding=0 cellspacing=0 width=1036 style='border-collapse:
 collapse;table-layout:fixed;width:777pt'>
 <col class=xl26 width=84 style='mso-width-source:userset;mso-width-alt:3072;
 width:63pt'>
 <col class=xl26 width=68 span=255 style='mso-width-source:userset;mso-width-alt:
 2486;width:51pt'>
 <tr height=15 style='height:11.25pt'>
  <td height=15 class=xl26 width=84 style='height:11.25pt;width:63pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
  <td class=xl26 width=68 style='width:51pt'></td>
 </tr>
 <tr height=21 style='height:15.75pt'>
  <td colspan=13 height=21 class=xl39 style='height:15.75pt'>Traffic Count Information - Link (mid-block)</td>
  <td colspan=2 class=xl26 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td colspan=13 height=21 class=xl44 style='height:15.75pt'>Date( From <rw:field id="cf_sdate" src="cf_sdate"> &Field </rw:field>
  to <rw:field id="cf_edate" src="cf_edate"> &Field </rw:field> )</td>
  <td colspan=2 class=xl26 style='mso-ignore:colspan'></td>
 </tr>

<tr height=21 style='height:15.75pt'>
  <td></td>
 </tr>

 <% if((request.getParameter("p_cate")).equals("EMAS")||(request.getParameter("p_cate")).equals("EA")){%> 
<tr height=21 style='height:15.75pt'>
<td colspan=13 height=21 class=xl45 style='height:15.75pt'>Location: <rw:field id="p_equip_id" src="p_equip_id"> &Field </rw:field>
---<rw:field id="loc_desc" src="CF_EQTDESC"> &Field </rw:field> 
</td>
</tr>
<%}%>
 
<rw:foreach id="g_dir" src="g_dir">
 <tr height=21 style='height:15.75pt'>
  <td colspan=13 height=21 class=xl45 style='height:15.75pt'>Location: <rw:field id="location" src="location"> &Field </rw:field>
  ---<rw:field id="dir" src="dir"> &Field </rw:field>
 </td>
 </tr>
</rw:foreach>

<tr height=21 style='height:15.75pt'>
  <td></td>
 </tr>

<tr height=21 style='height:15.75pt'>
  <td colspan=3 class=xl45>Vehicle Factors </td>
 </tr>

<tr height=21 style='height:15.75pt'>
  <td colspan=3 class=xl35> Vehicle Type</td> 
  <td height=21 class=xl35> Factor</td>
 </tr>

<rw:foreach id="g_veh_factor" src="g_veh_factor">
 <td colspan=3 class=xl24> <rw:field id="description" src="description"> &Field </rw:field></td> 
 <td class=xl24> <rw:field id="rate" src="rate"> &Field </rw:field></td>
 </tr>
</rw:foreach>
 
<tr height=21 style='height:15.75pt'>
  <td></td>
 </tr>

<tr height=21 style='height:15.75pt'>
  <td colspan=3 class=xl45>Classified Counts</td>
 </tr>

 <tr class=xl27 height=15 style='height:11.25pt'>
  <td rowspan=2 height=30 class=xl35 width=84 style='height:22.5pt;width:63pt'>Time of day</td>
  <td colspan=9 class=xl35 width=544 style='border-left:none;width:408pt'>Classified Vehicle Counts along Links</td>
  <td rowspan=2 class=xl35 width=68 style='width:51pt'>Total
  Vehicles</td>
  <td rowspan=2 class=xl35 width=68 style='width:51pt'>Total
  PCUs</td>
  <td rowspan=2 class=xl35 width=68 style='width:51pt'>Speed</td>
  <td rowspan=2 class=xl34 width=68 style='width:51pt'>&nbsp;</td>
  <td rowspan=2 class=xl27 width=68 style='width:51pt'></td>
 </tr>
 <tr class=xl27 height=15 style='height:11.25pt'>
  <td height=15 class=xl35 width=68 style='height:11.25pt;border-top:none;
  border-left:none;width:51pt'>Car</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>Taxi</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>Car
  &amp; Taxi</td>
  <td class=xl35 width=68 style='width:51pt'>Motorcycle</td>
  <td class=xl35 width=68 style='border-top:none;width:51pt'>LGV</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>HGV</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>Bus</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>Bus
  &amp; HGV</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>VHGV</td>
 </tr>

<rw:foreach id="g_count" src="g_count">
 <tr height=15 style='height:11.25pt'>
  <td height=15 class=xl25 style='height:11.25pt;border-top:none'>
<rw:field id="time_period" src="time_period"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none'><rw:field id="car" src="car"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none'><rw:field id="taxi" src="taxi"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none'><rw:field id="car_taxi" src="car_taxi"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="motorcycle" src="motorcycle"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none'><rw:field id="lgv" src="lgv"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none'><rw:field id="hgv" src="hgv"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none'><rw:field id="bus" src="bus"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none'><rw:field id="bus_hgv" src="bus_hgv"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none'><rw:field id="vhgv" src="vhgv"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none'><rw:field id="cf_total_veh" src="cf_total_veh"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none'><rw:field id="cf_total_pcu" src="cf_total_pcu"> &Field </rw:field></td>
  <td class=xl46 style='border-top:none;border-left:none' x:num><rw:field id="speed" src="speed"> &Field </rw:field></td>
  <td class=xl26></td>
 </tr>
</rw:foreach>

 <tr height=15 style='height:11.25pt'>
  <td height=15 class=xl31 style='height:11.25pt'><span style="mso-spacerun:
  yes"> </span></td>
  <td colspan=14 class=xl26 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=15 style='height:11.25pt'>
  <td></td>
 </tr>

<rw:foreach id="g_gantry_loc" src="g_gantry_loc">

 <tr height=15 style='height:11.25pt'>
  <td colspan=14 class=xl45>ERP Rates ( Selected Gantry Location: <rw:field id="gantry_loc" src="gantry_loc"> &Field </rw:field> )</td>
 </tr>
 
<tr height=15 style='height:11.25pt'>
  <td rowspan=2 height=30 class=xl35 width=84 style='height:22.5pt;width:63pt'>Time
  of day</td>
  <td class=xl41 style='border-left:none'>&nbsp;</td>
  <td class=xl42>&nbsp;</td>
  <td class=xl42>&nbsp;</td>
  <td class=xl42>&nbsp;</td>
  <td class=xl42>ERP Rates</td>
  <td class=xl42>&nbsp;</td>
  <td class=xl42>&nbsp;</td>
  <td class=xl42>&nbsp;</td>
  <td class=xl43>&nbsp;</td>
  <td colspan=5 class=xl26 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=15 style='height:11.25pt'>
  <td height=15 class=xl35 width=68 style='height:11.25pt;border-top:none;
  border-left:none;width:51pt'>Car</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>Taxi</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>Car
  &amp; Taxi</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>Motorcycle</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>LGV</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>HGV</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>Bus</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>Bus
  &amp; HGV</td>
  <td class=xl35 width=68 style='border-top:none;border-left:none;width:51pt'>VHGV</td>
  <td colspan=5 class=xl26 style='mso-ignore:colspan'></td>
 </tr>

</rw:foreach>

<rw:foreach id="g_erp" src="g_erp">

 <tr height=15 style='height:11.25pt'>
  <td height=15 class=xl25 style='height:11.25pt;border-top:none'>
<rw:field id="time_period1" src="time_period1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="car1" src="car1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="taxi1" src="taxi1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="car_taxi1" src="car_taxi1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="motorcycle1" src="motorcycle1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="lgv1" src="lgv1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="hgv1" src="hgv1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="bus1" src="bus1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none;border-left:none' x:num><rw:field id="bus_hgv1" src="bus_hgv1"> &Field </rw:field></td>
  <td class=xl24 style='border-top:none' x:num><rw:field id="vhgv1" src="vhgv1"> &Field </rw:field></td>
  <td colspan=5 class=xl26 style='mso-ignore:colspan'></td>
 </tr>

</rw:foreach>

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=84 style='width:63pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
  <td width=68 style='width:51pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           