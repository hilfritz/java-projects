<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>

<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TP41_zcha" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TP41_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_sdate" datatype="date" precision="10"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_edate" datatype="date" precision="10"
     inputMask="dd/mm/yyyy" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_stime" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_d_selected" datatype="character" width="4"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT TP41.MAIN_SEQ_NO, 
TP41.SEC_SEQ_NO, 
TP41.SUB_SEQ_NO, 
TP41.SCREENLINE,
decode(TP41.MAIN_SEQ_NO||TP41.SEC_SEQ_NO||TP41.SUB_SEQ_NO, 3215,'KPE, stadium boulevard towards TPE',TP41_SCREENLINE_MAPPING.LOCATION) location, 
decode(TP41.SEC_SEQ_NO,1,TP41_SCREENLINE_MAPPING.SITE_ID1, 
TP41_SCREENLINE_MAPPING.SITE_ID2) SITE_ID, 
decode(TP41.SEC_SEQ_NO,1,TP41_SCREENLINE_MAPPING.START_POINT, TP41_SCREENLINE_MAPPING.END_POINT) TOWARDS, 
decode(TP41.SEC_SEQ_NO,1,TP41_SCREENLINE_MAPPING.START_CHS, 
TP41_SCREENLINE_MAPPING.END_CHS) CHANNELS,
TP41.CAR, TP41.TAXI, TP41.CAR_TAXI, TP41.MOTORCYCLE, TP41.LGV, TP41.HGV, 
TP41.BUS, TP41.BUS_HGV, TP41.VHGV 
FROM tp41, TP41_SCREENLINE_MAPPING
where TP41.MAIN_SEQ_NO=TP41_SCREENLINE_MAPPING.MAIN_SEQ_NO
and  TP41.SUB_SEQ_NO=TP41_SCREENLINE_MAPPING.SUB_SEQ_NO
order by TP41.MAIN_SEQ_NO, 
TP41.SEC_SEQ_NO, 
TP41.SUB_SEQ_NO ]]>
      </select>
      <displayInfo x="0.37500" y="0.10413" width="0.69995" height="0.19995"/>
      <group name="G_screenline">
        <displayInfo x="1.13403" y="0.79272" width="1.44385" height="0.77246"
        />
        <dataItem name="MAIN_SEQ_NO" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TP41.MAIN_SEQ_NO"
           descriptiveExpression="MAIN_SEQ_NO" order="1"
           oracleDatatype="number" width="22" precision="2"/>
        </dataItem>
        <dataItem name="SEC_SEQ_NO" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="TP41.SEC_SEQ_NO"
           descriptiveExpression="SEC_SEQ_NO" order="2"
           oracleDatatype="number" width="22" precision="1"/>
        </dataItem>
        <dataItem name="SCREENLINE" datatype="vchar2" columnOrder="18"
         width="50" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="TP41.SCREENLINE"
           descriptiveExpression="SCREENLINE" order="4" width="50"/>
        </dataItem>
      </group>
      <group name="G_screenline_det">
        <displayInfo x="1.72778" y="1.92725" width="1.41089" height="2.82324"
        />
        <dataItem name="SITE_ID" datatype="vchar2" columnOrder="32"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor
           expression="decode ( TP41.SEC_SEQ_NO , 1 , TP41_SCREENLINE_MAPPING.SITE_ID1 , TP41_SCREENLINE_MAPPING.SITE_ID2 )"
           descriptiveExpression="SITE_ID" order="6" width="10"/>
        </dataItem>
        <dataItem name="SUB_SEQ_NO" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TP41.SUB_SEQ_NO"
           descriptiveExpression="SUB_SEQ_NO" order="3"
           oracleDatatype="number" width="22" precision="2"/>
        </dataItem>
        <dataItem name="TOWARDS" datatype="vchar2" columnOrder="30" width="50"
         defaultWidth="100000" defaultHeight="10000" breakOrder="none">
          <dataDescriptor
           expression="decode ( TP41.SEC_SEQ_NO , 1 , TP41_SCREENLINE_MAPPING.START_POINT , TP41_SCREENLINE_MAPPING.END_POINT )"
           descriptiveExpression="TOWARDS" order="7" width="50"/>
        </dataItem>
        <dataItem name="CHANNELS" datatype="vchar2" columnOrder="31"
         defaultWidth="100000" defaultHeight="10000" breakOrder="none">
          <dataDescriptor
           expression="decode ( TP41.SEC_SEQ_NO , 1 , TP41_SCREENLINE_MAPPING.START_CHS , TP41_SCREENLINE_MAPPING.END_CHS )"
           descriptiveExpression="CHANNELS" order="8" width="10"/>
        </dataItem>
        <dataItem name="LOCATION" datatype="vchar2" columnOrder="19"
         width="200" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor
           expression="decode ( TP41.MAIN_SEQ_NO || TP41.SEC_SEQ_NO || TP41.SUB_SEQ_NO , 3215 , &apos;KPE, stadium boulevard towards TPE&apos; , TP41_SCREENLINE_MAPPING.LOCATION )"
           descriptiveExpression="LOCATION" order="5" width="200"/>
        </dataItem>
        <dataItem name="CAR" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="TP41.CAR" descriptiveExpression="CAR"
           order="9" oracleDatatype="number" width="22" precision="8"/>
        </dataItem>
        <dataItem name="TAXI" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="TP41.TAXI" descriptiveExpression="TAXI"
           order="10" oracleDatatype="number" width="22" precision="8"/>
        </dataItem>
        <dataItem name="CAR_TAXI" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="TP41.CAR_TAXI"
           descriptiveExpression="CAR_TAXI" order="11" oracleDatatype="number"
           width="22" precision="8"/>
        </dataItem>
        <dataItem name="MOTORCYCLE" oracleDatatype="number" columnOrder="23"
         width="22" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="TP41.MOTORCYCLE"
           descriptiveExpression="MOTORCYCLE" order="12"
           oracleDatatype="number" width="22" precision="8"/>
        </dataItem>
        <dataItem name="LGV" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="TP41.LGV" descriptiveExpression="LGV"
           order="13" oracleDatatype="number" width="22" precision="8"/>
        </dataItem>
        <dataItem name="HGV" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="TP41.HGV" descriptiveExpression="HGV"
           order="14" oracleDatatype="number" width="22" precision="8"/>
        </dataItem>
        <dataItem name="BUS" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="TP41.BUS" descriptiveExpression="BUS"
           order="15" oracleDatatype="number" width="22" precision="8"/>
        </dataItem>
        <dataItem name="BUS_HGV" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="TP41.BUS_HGV"
           descriptiveExpression="BUS_HGV" order="16" oracleDatatype="number"
           width="22" precision="8"/>
        </dataItem>
        <dataItem name="VHGV" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TP41.VHGV" descriptiveExpression="VHGV"
           order="17" oracleDatatype="number" width="22" precision="8"/>
        </dataItem>
        <formula name="CF_total_veh" source="cf_total_vehformula"
         datatype="number" width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_total_pcu" source="cf_total_pcuformula"
         datatype="number" width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[select 
description, to_char(curr_rate,'90.99') rate 
from tp_pcu
order by veh_class]]>
      </select>
      <displayInfo x="5.84375" y="0.26038" width="0.69995" height="0.19995"/>
      <group name="G_rate">
        <displayInfo x="5.59253" y="1.00195" width="1.20251" height="0.60156"
        />
        <dataItem name="description" datatype="vchar2" columnOrder="35"
         width="50" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="description"
           descriptiveExpression="DESCRIPTION" order="1" width="50"/>
        </dataItem>
        <dataItem name="rate" datatype="vchar2" columnOrder="36" width="6"
         defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor
           expression="to_char ( curr_rate , &apos;90.99&apos; )"
           descriptiveExpression="RATE" order="2" width="6"/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_sdate" source="cf_sdateformula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="3.62500" y="1.17712" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_edate" source="cf_edateformula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="3.66663" y="1.73962" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_stime" source="cf_stimeformula" datatype="character"
     precision="10" breakOrder="none">
      <displayInfo x="3.67712" y="2.27087" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_etime" source="cf_etimeformula" datatype="character"
     precision="10" breakOrder="none">
      <displayInfo x="3.69800" y="2.73950" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
 SP_TP41_screenline(:p_sdate,:p_edate,:p_stime,:p_etime,:p_d_selected);
  return (TRUE);
end;]]>
      </textSource>
    </function>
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
  return(to_char(:p_edate,'dd-Mon-YY'));
end;]]>
      </textSource>
    </function>
    <function name="cf_stimeformula" returnType="character">
      <textSource>
      <![CDATA[function CF_stimeFormula return Char is
begin
  if :p_stime>='12:00' then
  	return(:p_stime||' pm');
  else
  	return(:p_stime||' am');
	end if;  	
end;]]>
      </textSource>
    </function>
    <function name="cf_etimeformula" returnType="character">
      <textSource>
      <![CDATA[function CF_etimeFormula return Char is
begin
  if :p_etime>='12:00' then
  	return(:p_etime||' pm');
  else
  	return(:p_etime||' am');
	end if;  	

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
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.xl25
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
.xl26
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl27
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
.xl28
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl29
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl30
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	border:.5pt solid windowtext;
	background:white;
	mso-pattern:auto none;}
.xl31
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;}
.xl32
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl33
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl34
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:white;
	mso-pattern:auto none;}
.xl35
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;}
.xl36
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
.xl37
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl38
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl39
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl40
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl41
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	border-top:none;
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
	text-align:left;
	vertical-align:middle;
	border-top:none;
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
	text-align:left;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl44
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid black;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl45
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl46
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid black;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl47
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid black;
	border-bottom:.5pt solid black;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl48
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
	mso-pattern:auto none;
	white-space:normal;}
.xl49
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
	border-left:.5pt solid black;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl50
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
.xl51
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl52
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl53
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:white;
	mso-pattern:auto none;}
.xl54
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:white;
	mso-pattern:auto none;}
.xl55
	{mso-style-parent:style0;
	font-size:8.0pt;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:white;
	mso-pattern:auto none;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>Screenlines</x:Name>
    <x:WorksheetOptions>
     <x:DefaultRowHeight>225</x:DefaultRowHeight>
     <x:FitToPage/>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:PaperSizeIndex>8</x:PaperSizeIndex>
      <x:Scale>84</x:Scale>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:TopRowVisible>34</x:TopRowVisible>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>53</x:ActiveRow>
       <x:ActiveCol>13</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>7650</x:WindowHeight>
  <x:WindowWidth>12675</x:WindowWidth>
  <x:WindowTopX>0</x:WindowTopX>
  <x:WindowTopY>255</x:WindowTopY>
  <x:AcceptLabelsInFormulas/>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<title> </title>
<body link=blue vlink=purple class=xl24>

<table x:str border=0 cellpadding=0 cellspacing=0 width=1599 style='border-collapse:
 collapse;table-layout:fixed;width:1200pt'>

 <col class=xl25 width=195 style='mso-width-source:userset;mso-width-alt:7131;
 width:146pt'>
 <col class=xl25 width=50 style='mso-width-source:userset;mso-width-alt:1828;
 width:38pt'>
 <col class=xl25 width=249 style='mso-width-source:userset;mso-width-alt:9106;
 width:187pt'>
 <col class=xl25 width=100 style='mso-width-source:userset;mso-width-alt:3657;
 width:75pt'>
 <col class=xl25 width=0 style='display:none;mso-width-source:userset;
 mso-width-alt:3803'>
 <col class=xl25 width=163 style='mso-width-source:userset;mso-width-alt:5961;
 width:122pt'>
 <col class=xl26 width=64 span=3 style='width:48pt'>
 <col class=xl26 width=77 style='mso-width-source:userset;mso-width-alt:2816;
 width:58pt'>
 <col class=xl26 width=89 style='mso-width-source:userset;mso-width-alt:3254;
 width:67pt'>
 <col class=xl26 width=64 span=6 style='width:48pt'>
 <col class=xl24 width=100 style='mso-width-source:userset;mso-width-alt:3657;
 width:75pt'>

 <tr height=21 style='height:15.75pt'>
  <td colspan=3 height=21 class=xl36 width=610 style='height:15.75pt;
  width:390pt'>Screenlines - PCU Statistics</td>
  <td class=xl25 width=100 style='width:75pt'></td>
  <td class=xl25 width=163 style='width:122pt'></td>
  <td class=xl26 width=64 style='width:48pt'></td>
  <td class=xl26 width=64 style='width:48pt'></td>
  <td class=xl26 width=64 style='width:48pt'></td>
  <td class=xl26 width=77 style='width:58pt'></td>
  <td class=xl26 width=89 style='width:67pt'></td>
  <td class=xl26 width=64 style='width:48pt'></td>
  <td class=xl26 width=64 style='width:48pt'></td>
  <td class=xl26 width=64 style='width:48pt'></td>
  <td class=xl26 width=64 style='width:48pt'></td>
  <td class=xl26 width=64 style='width:48pt'></td>
  <td class=xl26 width=64 style='width:48pt'></td>
  <td class=xl24 width=100 style='width:75pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl25 style='mso-ignore:colspan'></td>
  <td colspan=11 class=xl26 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=3 height=17 class=xl27 style='height:12.75pt'>Date (From <rw:field id="cf_sdate" src="cf_sdate"> &Field </rw:field> to <rw:field id="cf_edate" src="cf_edate"> &Field </rw:field>)</td>
  <td colspan=3 class=xl25 style='mso-ignore:colspan'></td>
  <td colspan=11 class=xl26 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl27 style='height:12.75pt'>Time (<rw:field id="cf_stime" src="cf_stime"> &Field </rw:field> - <rw:field id="cf_etime" src="cf_etime"> &Field </rw:field>)</td>
  <td colspan=5 class=xl25 style='mso-ignore:colspan'></td>
  <td colspan=11 class=xl26 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl25 style='mso-ignore:colspan'></td>
  <td colspan=11 class=xl26 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl27 style='height:12.75pt'>PCU Factors</td>
  <td class=xl27></td>
  <td colspan=4 class=xl25 style='mso-ignore:colspan'></td>
  <td colspan=11 class=xl26 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=15 style='height:11.25pt'>
  <td height=15 class=xl28 style='height:11.25pt'>Vehicle Type</td>
  <td class=xl29 style='border-left:none'>Factor</td>
  <td colspan=4 class=xl25 style='mso-ignore:colspan'></td>
  <td colspan=11 class=xl26 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="g_rate" src="g_rate">
 <tr height=15 style='height:11.25pt'>
  <td height=15 class=xl30 style='height:11.25pt;border-top:none'><rw:field id="description" src="description"> &Field </rw:field></td>
  <td class=xl31 style='border-top:none;border-left:none'><rw:field id="rate" src="rate"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl25 style='mso-ignore:colspan'></td>
  <td colspan=11 class=xl26 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="g_screenline" src="g_screenline">

 <tr height=15 style='height:11.25pt'>
  <td colspan=4 height=15 class=xl37 style='height:11.25pt'>SCREENLINE <rw:field id="main_seq_no" src="main_seq_no"> 
&Field </rw:field> - <rw:field id="screeline" src="screenline"> &Field </rw:field>
  <td colspan=2 class=xl25 style='mso-ignore:colspan'></td>
  <td colspan=11 class=xl26 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=15 style='height:11.25pt'>
  <td colspan=3 rowspan=2 height=32 class=xl38 style='border-right:.5pt solid black;
  border-bottom:.5pt solid black;height:24.0pt'>Location</td>
  <td rowspan=2 class=xl45 style='border-bottom:.5pt solid black;border-top:
  none'>TM Site ID</td>
  <td rowspan=2 colspan=2 class=xl45 style='border-bottom:.5pt solid black'>Approaches</td>
  <td rowspan=2 class=xl44 style='border-bottom:.5pt solid black'>Channels</td>
  <td colspan=9 class=xl49 width=600 style='border-right:.5pt solid black;
  border-left:none;width:458pt'>Classified Vehicle Counts along Links</td>
  <td rowspan=2 class=xl51 width=64 style='border-bottom:.5pt solid black;
  width:48pt'>Total Vehicles</td>
  <td rowspan=2 class=xl51 width=64 style='border-bottom:.5pt solid black;
  width:48pt'>Total PCUs</td>
 </tr>
<tr height=17 style='mso-height-source:userset;height:12.75pt'>
  <td height=17 class=xl32 width=64 style='height:12.75pt;width:48pt'>Car</td>
  <td class=xl32 width=64 style='width:48pt'>Taxi</td>
  <td class=xl32 width=77 style='width:58pt'>Car&amp;Taxi</td>
  <td class=xl32 width=89 style='width:67pt'>Motorcycle</td>
  <td class=xl32 width=64 style='width:48pt'>LGV</td>
  <td class=xl32 width=64 style='width:48pt'>HGV</td>
  <td class=xl32 width=64 style='width:48pt'>Bus</td>
  <td class=xl32 width=64 style='width:48pt'>Bus&amp;HGV</td>
  <td class=xl32 width=64 style='width:48pt'>VHGV</td>
 </tr>

<rw:foreach id="g_screenline_det" src="g_screenline_det">
 <tr height=15 style='height:11.25pt'>
  <td colspan=3 height=15 class=xl53 style='border-right:.5pt solid black;
  height:11.25pt'><rw:field id="location" src="location"> &Field </rw:field></td>
  <td class=xl33><rw:field id="site_id" src="site_id"> &Field </rw:field></td>
  <td class=xl34 colspan=2><rw:field id="towards" src="towards"> &Field </rw:field></td>
  <td class=xl33><rw:field id="channels" src="channels"> &Field </rw:field></td>
  <td class=xl33><rw:field id="car" src="car"> &Field </rw:field></td>
  <td class=xl33><rw:field id="taxi" src="taxi"> &Field </rw:field></td>
  <td class=xl33><rw:field id="car_taxi" src="car_taxi"> &Field </rw:field></td>
  <td class=xl33><rw:field id="motorcycle" src="motorcycle"> &Field </rw:field></td>
  <td class=xl33><rw:field id="lgv" src="lgv"> &Field </rw:field></td>
  <td class=xl33><rw:field id="hgv" src="hgv"> &Field </rw:field></td>
  <td class=xl33><rw:field id="bus" src="bus"> &Field </rw:field></td>
  <td class=xl33><rw:field id="bus_hgv" src="bus_hgv"> &Field </rw:field></td>
  <td class=xl33><rw:field id="vhgv" src="vhgv"> &Field </rw:field></td>
  <td class=xl33><rw:field id="cf_total_veh" src="cf_total_veh"> &Field </rw:field></td>
  <td class=xl33><rw:field id="cf_total_pcu" src="cf_total_pcu"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=15 style='height:11.25pt'>
  <td height=15 colspan=3 class=xl35 style='height:11.25pt;mso-ignore:colspan'></td>
  <td colspan=14 class=xl26 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

</table>

</body>

</html>
</body><!--
</rw:report> 
-->
</rw:report>
