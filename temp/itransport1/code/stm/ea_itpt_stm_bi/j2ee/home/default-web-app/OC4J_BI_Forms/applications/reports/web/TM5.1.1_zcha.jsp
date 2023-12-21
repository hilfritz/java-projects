<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM5.1.1_zcha" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TM5.1" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="p_sdate" datatype="date" precision="10"
     initialValue="01/04/2004" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="p_edate" datatype="date" precision="10"
     initialValue="30/04/2004" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="p_inv" datatype="number" precision="10"
     initialValue="30" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_ds1" datatype="character" precision="10"
     initialValue="EMAS" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_ds2" datatype="character" precision="10"
     initialValue="EMAS" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_configdate" datatype="date" precision="10"
     initialValue="12/01/2004 15:52:06" inputMask="dd/mm/yyyy HH24:MI:SS"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_stime1" datatype="character" width="5"
     precision="10" initialValue="07:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime1" datatype="character" width="5"
     precision="10" initialValue="12:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_stime2" datatype="character" width="5"
     precision="10" initialValue="08:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime2" datatype="character" width="5"
     precision="10" initialValue="15:00" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[select period per_aye, speed1 sp_aye from dbo.tm511 where roadname = 'AYE'
order by per_aye]]>
      </select>
      <displayInfo x="0.31250" y="0.13550" width="0.69995" height="0.19995"/>
      <group name="G_aye">
        <displayInfo x="0.11255" y="0.83545" width="1.09998" height="0.60156"
        />
        <dataItem name="per_aye" datatype="vchar2" columnOrder="21" width="12"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period" descriptiveExpression="PER_AYE"
           order="1" width="12"/>
        </dataItem>
        <dataItem name="sp_aye" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_AYE"
           order="2" oracleDatatype="number" width="22" scale="2"
           precision="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[select period per_cte, speed1 sp_cte1, speed2 sp_cte2, speed3 sp_cte3 
from dbo.tm511 where roadname = 'CTE'
order by per_cte]]>
      </select>
      <displayInfo x="1.57300" y="0.14587" width="0.69995" height="0.19995"/>
      <group name="G_cte">
        <displayInfo x="1.37305" y="0.84583" width="1.09998" height="0.77246"
        />
        <dataItem name="sp_cte1" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_CTE1"
           order="2" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
        <dataItem name="per_cte" datatype="vchar2" columnOrder="23" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period" descriptiveExpression="PER_CTE"
           order="1" width="20"/>
        </dataItem>
        <dataItem name="sp_cte2" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed2" descriptiveExpression="SP_CTE2"
           order="3" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
        <dataItem name="sp_cte3" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed3" descriptiveExpression="SP_CTE3"
           order="4" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[select period per_pie1, speed1 sp_pie1 from dbo.tm511 where roadname = 'PIE(KALLANG)'
order by per_pie1]]>
      </select>
      <displayInfo x="2.88550" y="0.14587" width="0.69995" height="0.19995"/>
      <group name="G_pie1">
        <displayInfo x="2.68555" y="0.84583" width="1.09998" height="0.60156"
        />
        <dataItem name="per_pie1" datatype="vchar2" columnOrder="27"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period" descriptiveExpression="PER_PIE1"
           order="1" width="20"/>
        </dataItem>
        <dataItem name="sp_pie1" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_PIE1"
           order="2" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[select period per_pie2, speed1 sp_pie2 from dbo.tm511 where roadname = 'PIE(ADAM)'
order by per_pie2]]>
      </select>
      <displayInfo x="4.07288" y="0.16663" width="0.69995" height="0.19995"/>
      <group name="G_pie2">
        <displayInfo x="3.87292" y="0.86658" width="1.09998" height="0.60156"
        />
        <dataItem name="per_pie2" datatype="vchar2" columnOrder="29"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period" descriptiveExpression="PER_PIE2"
           order="1" width="20"/>
        </dataItem>
        <dataItem name="sp_pie2" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_PIE2"
           order="2" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select>
      <![CDATA[select period per_ecp, speed1 sp_ecp1, speed2 sp_ecp2, speed3 sp_ecp3 from dbo.tm511 where roadname = 'ECP' order by per_ecp]]>
      </select>
      <displayInfo x="5.27087" y="0.16663" width="0.69995" height="0.19995"/>
      <group name="G_ecp">
        <displayInfo x="5.07092" y="0.86658" width="1.09998" height="0.77246"
        />
        <dataItem name="sp_ecp1" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_ECP1"
           order="2" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
        <dataItem name="per_ecp" datatype="vchar2" columnOrder="31" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period" descriptiveExpression="PER_ECP"
           order="1" width="20"/>
        </dataItem>
        <dataItem name="sp_ecp2" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed2" descriptiveExpression="SP_ECP2"
           order="3" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
        <dataItem name="sp_ecp3" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed3" descriptiveExpression="SP_ECP3"
           order="4" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_6">
      <select>
      <![CDATA[select period per_kl, speed1 sp_kl from dbo.tm511 where roadname = 'KALLANG ROAD' order by per_kl]]>
      </select>
      <displayInfo x="6.59387" y="0.16663" width="0.69995" height="0.19995"/>
      <group name="G_kl">
        <displayInfo x="6.39392" y="0.86658" width="1.09998" height="0.60156"
        />
        <dataItem name="per_kl" datatype="vchar2" columnOrder="35" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period" descriptiveExpression="PER_KL"
           order="1" width="20"/>
        </dataItem>
        <dataItem name="sp_kl" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_KL"
           order="2" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_7">
      <select>
      <![CDATA[select period per_ts, speed1 sp_ts from dbo.tm511 where roadname = 'THOMSON ROAD' order by per_ts]]>
      </select>
      <displayInfo x="0.33337" y="1.65625" width="0.69995" height="0.19995"/>
      <group name="G_ts">
        <displayInfo x="0.13342" y="2.35620" width="1.09998" height="0.60156"
        />
        <dataItem name="per_ts" datatype="vchar2" columnOrder="37" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period" descriptiveExpression="PER_TS"
           order="1" width="20"/>
        </dataItem>
        <dataItem name="sp_ts" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_TS"
           order="2" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_8">
      <select>
      <![CDATA[select period per_bm, speed1 sp_bm from dbo.tm511 where roadname = 'BENDEMEER ROAD' order by per_bm]]>
      </select>
      <displayInfo x="1.75000" y="1.69800" width="0.69995" height="0.19995"/>
      <group name="G_bm">
        <displayInfo x="1.55005" y="2.39795" width="1.09998" height="0.60156"
        />
        <dataItem name="per_bm" datatype="vchar2" columnOrder="39" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period" descriptiveExpression="PER_BM"
           order="1" width="20"/>
        </dataItem>
        <dataItem name="sp_bm" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_BM"
           order="2" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_9">
      <select>
      <![CDATA[select period per_dn, speed1 sp_dn from dbo.tm511 where roadname = 'DUNEARN ROAD' order by per_dn]]>
      </select>
      <displayInfo x="3.01050" y="1.72913" width="0.69995" height="0.19995"/>
      <group name="G_dn">
        <displayInfo x="2.81055" y="2.42908" width="1.09998" height="0.60156"
        />
        <dataItem name="per_dn" datatype="vchar2" columnOrder="41" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period" descriptiveExpression="PER_DN"
           order="1" width="20"/>
        </dataItem>
        <dataItem name="sp_dn" oracleDatatype="number" columnOrder="42"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_DN"
           order="2" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_10">
      <select>
      <![CDATA[select period per_rz_wk, speed1 sp_rz_wk from dbo.tm511 where roadname = 'RESTRICTED ZONE ON WEEKDAYS' order by per_rz_wk]]>
      </select>
      <displayInfo x="4.37512" y="1.75000" width="0.69995" height="0.19995"/>
      <group name="G_rz_wk">
        <displayInfo x="4.12390" y="2.44995" width="1.20251" height="0.60156"
        />
        <dataItem name="per_rz_wk" datatype="vchar2" columnOrder="43"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period"
           descriptiveExpression="PER_RZ_WK" order="1" width="20"/>
        </dataItem>
        <dataItem name="sp_rz_wk" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_RZ_WK"
           order="2" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_11">
      <select>
      <![CDATA[select period per_rz_st, speed1 sp_rz_st from dbo.tm511 where roadname = 'RESTRICTED ZONE ON SATURDAYS' order by per_rz_st]]>
      </select>
      <displayInfo x="5.91663" y="1.76038" width="0.69995" height="0.19995"/>
      <group name="G_rz_st">
        <displayInfo x="5.69666" y="2.46033" width="1.14001" height="0.60156"
        />
        <dataItem name="per_rz_st" datatype="vchar2" columnOrder="45"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period"
           descriptiveExpression="PER_RZ_ST" order="1" width="20"/>
        </dataItem>
        <dataItem name="sp_rz_st" oracleDatatype="number" columnOrder="46"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_RZ_ST"
           order="2" oracleDatatype="number" width="22" scale="1"
           precision="6"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_12">
      <select>
      <![CDATA[select stretch1,stretch2,stretch3
from tm511
where roadname='ECP' and rownum=1]]>
      </select>
      <displayInfo x="0.98962" y="3.21887" width="0.69995" height="0.19995"/>
      <group name="G_ECP_STRETCH">
        <displayInfo x="0.86255" y="3.82507" width="1.09998" height="0.77246"
        />
        <dataItem name="stretch1" datatype="vchar2" columnOrder="47"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch1"
           descriptiveExpression="STRETCH1" order="1" width="100"/>
        </dataItem>
        <dataItem name="stretch2" datatype="vchar2" columnOrder="48"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch2"
           descriptiveExpression="STRETCH2" order="2" width="100"/>
        </dataItem>
        <dataItem name="stretch3" datatype="vchar2" columnOrder="49"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch3"
           descriptiveExpression="STRETCH3" order="3" width="100"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_13">
      <select>
      <![CDATA[select stretch1,stretch2,stretch3
from tm511
where roadname='CTE' and rownum=1]]>
      </select>
      <displayInfo x="3.08325" y="3.31238" width="0.69995" height="0.19995"/>
      <group name="G_CTE_STRETCH">
        <displayInfo x="2.96667" y="3.82483" width="1.09998" height="0.77246"
        />
        <dataItem name="stretch4" datatype="vchar2" columnOrder="50"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch1"
           descriptiveExpression="STRETCH1" order="1" width="100"/>
        </dataItem>
        <dataItem name="stretch5" datatype="vchar2" columnOrder="51"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch2"
           descriptiveExpression="STRETCH2" order="2" width="100"/>
        </dataItem>
        <dataItem name="stretch6" datatype="vchar2" columnOrder="52"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch3"
           descriptiveExpression="STRETCH3" order="3" width="100"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_14">
      <select>
      <![CDATA[select period per_fct, speed1 sp_fct from dbo.tm511 where roadname = 'FCT'
order by per_fct]]>
      </select>
      <displayInfo x="4.59387" y="3.32288" width="0.69995" height="0.19995"/>
      <group name="G_per_fct">
        <displayInfo x="4.39380" y="3.86682" width="1.09998" height="0.60156"
        />
        <dataItem name="per_fct" datatype="vchar2" columnOrder="55" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="period" descriptiveExpression="PER_FCT"
           order="1" width="20"/>
        </dataItem>
        <dataItem name="sp_fct" oracleDatatype="number" columnOrder="56"
         width="22" defaultWidth="80000" defaultHeight="10000">
          <dataDescriptor expression="speed1" descriptiveExpression="SP_FCT"
           order="2" width="22" scale="1" precision="6"/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_START_DATE" source="cf_start_dateformula"
     datatype="date" width="20" precision="10" breakOrder="none">
      <displayInfo x="6.01050" y="3.42712" width="1.09375" height="0.19995"/>
    </formula>
    <formula name="CF_END_DATE" source="cf_end_dateformula" datatype="date"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="6.02087" y="3.72913" width="1.10413" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is

begin
	ERP.ERP_TRIGGER_5_1(:p_configdate,:p_ds1,:p_ds2,:p_sdate,:p_edate,
	:p_stime1,:p_etime1,:p_stime2,:p_etime2,:p_inv);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_start_dateformula" returnType="date">
      <textSource>
      <![CDATA[function CF_START_DATEFormula return Date is
begin
  RETURN(:P_SDATE);
end;]]>
      </textSource>
    </function>
    <function name="cf_end_dateformula" returnType="date">
      <textSource>
      <![CDATA[function CF_END_DATEFormula return Date is
begin
  RETURN(:P_EDATE);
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

<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>LTA</o:Author>
  <o:LastAuthor>Zhang ChunHua</o:LastAuthor>
  <o:LastPrinted>2003-08-15T03:21:29Z</o:LastPrinted>
  <o:Created>2003-08-14T07:11:41Z</o:Created>
  <o:LastSaved>2003-09-10T06:47:34Z</o:LastSaved>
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
	vertical-align:top;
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
	vertical-align:top;
	border:none;
	mso-background-source:auto;
	mso-pattern:auto;
	mso-protection:locked visible;
	white-space:nowrap;
	mso-rotate:0;}
.xl24
	{mso-style-parent:style0;
	text-align:center-across;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl25
	{mso-style-parent:style0;
	text-align:center-across;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl26
	{mso-style-parent:style0;
	text-align:center-across;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
    mso-number-format:"00\.0";}
.xl27
	{mso-style-parent:style0;
	text-align:center-across;}
.xl28
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
    white-space:normal;
    mso-number-format:"00\.0";}

.xl29
	{mso-style-parent:style0;
	text-align:center;}
.xl30
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.xl31
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl32
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl33
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
    mso-number-format:"00\.0";}

.xl34
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;}
.xl35
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.xl36
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl37
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}

.xl38
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl39
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
    white-space:normal;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl40
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
    white-space:normal;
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
      <x:PaperSizeIndex>9</x:PaperSizeIndex>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>3</x:ActiveRow>
       <x:ActiveCol>2</x:ActiveCol>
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
  <x:Formula>={&quot;'Sheet1'!$H$73&quot;}</x:Formula>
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
  <x:Formula>=&quot;Z:\Shirleen\excel\TM5.1.1.htm&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Title</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;TM5&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Print_Area</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>=Sheet1!$A$3:$G$70</x:Formula>
 </x:ExcelName>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>
<table x:str border=0 cellpadding=0 cellspacing=0 width=781 style='border-collapse:
 collapse;width:662pt'>
 <col width=130 style='mso-width-source:userset;mso-width-alt:4754;width:98pt'>
 <col width=217 span=3 style='mso-width-source:userset;mso-width-alt:4278;
 width:150pt'>

<tr height=17 style='height:12.75pt'>
  <td colspan=5 height=17 class=xl30 width=781 style='height:12.75pt;
  width:662pt' align='CENTER'>AVERAGE SPEED REPORT FOR ERP GANTRIES FROM 
<rw:field id="CF_START_DATE" src="CF_START_DATE"> &Field </rw:field> TO 
<rw:field id="CF_END_DATE" src="CF_END_DATE"> &Field </rw:field></td>
  <td width=117 style='width:88pt'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl30 style='height:12.75pt'>EXPRESSWAYS</td>
  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl34 align=center style='mso-ignore:colspan'>TABLE 1 -
  AYE</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl36 align=center style='height:12.75pt;
  mso-ignore:colspan;border-right:.5pt solid black'>Time Period</td>
  <td colspan=2 class=xl38 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>Average Speed (kph)</td>
 </tr>
<rw:foreach id="foreach1" src="G_aye">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl24 align=center style='height:12.75pt;
  border-right:.5pt solid black'><rw:field id="field" src="per_aye"> &Field </rw:field></td>
  <td colspan=2 class=xl26 align=center style='border-right:.5pt solid black'>
  <rw:field id="field1" src="sp_aye"> &Field </rw:field></td>
 </tr>
</rw:foreach>


 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl34 align=center style='mso-ignore:colspan'>TABLE 2 -
  CTE</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 
<tr style='mso-height-source:userset'>
 <rw:foreach id="g_cte_stretch" src="g_cte_stretch">
  <td class=xl39 >Time Period</td>
  <td class=xl39 style='border-left:none'><rw:field id="stretch4" src="stretch4"> &Field </rw:field></td>
  <td class=xl39 style='border-left:none'><rw:field id="stretch5" src="stretch5"> &Field </rw:field></td>
  <td class=xl40 style='border-left:none'><rw:field id="stretch6" src="stretch6"> &Field </rw:field></td>
 </rw:foreach>
</tr>

<rw:foreach id="foreach2" src="G_cte">
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl28 style='height:12.75pt'><rw:field id="field2" src="per_cte"> &Field </rw:field></td>
  <td class=xl28 style='border-left:none'><rw:field id="field3" src="sp_cte1"> &Field </rw:field></td>
  <td class=xl28 style='border-left:none'><rw:field id="field4" src="sp_cte2"> &Field </rw:field></td>
  <td class=xl28 style='border-left:none'><rw:field id="field5" src="sp_cte3"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl34 align=center style='mso-ignore:colspan'>TABLE 3 -
  PIE (KALLANG)</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl36 align=center style='height:12.75pt;
  mso-ignore:colspan;border-right:.5pt solid black'>Time Period</td>
  <td colspan=2 class=xl38 align=center style='border-right:
  .5pt solid black'>Average Speed (kph)</td>
 </tr>

<rw:foreach id="g_pie1" src="G_pie1">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl24 align=center style='height:12.75pt;
  border-right:.5pt solid black'><rw:field id="field24" src="per_pie1"> &Field </rw:field></td>
  <td colspan=2 class=xl26 align=center style='border-right:
  .5pt solid black'><rw:field id="field25" src="sp_pie1"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl34 align=center style='mso-ignore:colspan'>TABLE 4 -
  PIE (ADAM)</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl36 align=center style='height:12.75pt;
  border-right:.5pt solid black'>Time Period</td>
  <td colspan=2 class=xl38 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>Average Speed (kph)</td>
 </tr>
<rw:foreach id="g_pie2" src="G_pie2">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl24 align=center style='height:12.75pt;
  border-right:.5pt solid black'><rw:field id="field22" src="per_pie2"> &Field </rw:field></td>
  <td colspan=2 class=xl26 align=center style='border-right:
  .5pt solid black'><rw:field id="field23" src="sp_pie2"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl34 align=center style='mso-ignore:colspan'>TABLE 5 -
  ECP</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl39 style='height:12.75pt'>Time Period</td>

 <rw:foreach id="g_ecp_stretch" src="g_ecp_stretch">
  <td class=xl39 style='border-left:none'><rw:field id="stretch1" src="stretch1"> &Field </rw:field></td>
  <td class=xl39 style='border-left:none'><rw:field id="stretch2" src="stretch2"> &Field </rw:field></td>
  <td class=xl40><rw:field id="stretch3" src="stretch3"> &Field </rw:field></td>
 </rw:foreach>

 </tr>
<rw:foreach id="g_ecp" src="G_ecp">
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl28 style='height:12.75pt' x:num><rw:field id="field18" src="per_ecp"> &Field </rw:field></td>
  <td class=xl28 style='border-left:none'><rw:field id="field19" src="sp_ecp1"> &Field </rw:field></td>
  <td class=xl28 style='border-left:none'><rw:field id="field20" src="sp_ecp2"> &Field </rw:field></td>
  <td class=xl28 style='border-left:none'><rw:field id="field21" src="sp_ecp3"> &Field </rw:field></td>
 </tr>
</rw:foreach> 

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl30 style='height:12.75pt'>OUTER RING ROAD</td>
  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>
 
<tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl34 align=center style='mso-ignore:colspan'>TABLE 6 -
  KALLANG ROAD</td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl36 align=center style='height:12.75pt;
  border-right:.5pt solid black'>Time Period</td>
  <td colspan=2 class=xl38 align=center style='border-right:
  .5pt solid black'>Average Speed (kph)</td>
 </tr>

<rw:foreach id="g_kl" src="G_kl">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl24 align=center style='height:12.75pt;
  border-right:.5pt solid black'><rw:field id="field16" src="per_kl"> &Field </rw:field></td>
  <td colspan=2 class=xl26 align=center style='border-right:
  .5pt solid black'><rw:field id="field17" src="sp_kl"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl34 align=center style='mso-ignore:colspan'>TABLE 7 -
  THOMSON ROAD</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl36 align=center style='height:12.75pt;
  border-right:.5pt solid black'>Time Period</td>
  <td colspan=2 class=xl38 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>Average Speed (kph)</td>
 </tr>
<rw:foreach id="g_ts" src="G_ts">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl24 align=center style='height:12.75pt;
  border-right:.5pt solid black'><rw:field id="field14" src="per_ts"> &Field </rw:field></td>
  <td colspan=2 class=xl26 align=center style='border-right:
  .5pt solid black'><rw:field id="field15" src="sp_ts"> &Field </rw:field></td>
 </tr>
 </rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl34 align=center style='mso-ignore:colspan'>TABLE 8 -
  BENDEMEER ROAD</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl36 align=center style='height:12.75pt;
  border-right:.5pt solid black'>Time Period</td>
  <td colspan=2 class=xl38 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>Average Speed (kph)</td>
 </tr>
<rw:foreach id="g_bm" src="G_bm">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl24 align=center style='height:12.75pt;
  border-right:.5pt solid black'><rw:field id="field12" src="per_bm"> &Field </rw:field></td>
  <td colspan=2 class=xl26 align=center style='border-right:
  .5pt solid black'><rw:field id="field13" src="sp_bm"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl34 align=center style='mso-ignore:colspan'>TABLE 9 -
  DUNEARN ROAD</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl36 align=center style='height:12.75pt;
  border-right:.5pt solid black'>Time Period</td>
  <td colspan=2 class=xl38 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>Average Speed (kph)</td>
 </tr>
<rw:foreach id="g_dn" src="G_dn">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl31 align=center style='height:12.75pt;
  border-right:.5pt solid black'><rw:field id="field8" src="per_dn"> &Field </rw:field></td>
  <td colspan=2 class=xl33 align=center style='border-right:
  .5pt solid black'><rw:field id="field9" src="sp_dn"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl30 style='height:12.75pt'>RESTRICTED ZONE</td>
  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl30 style='height:12.75pt'></td>
  <td colspan=3 class=xl34 align=center style='mso-ignore:colspan'>TABLE 10 -
  RESTRICTED ZONE ON WEEKDAYS</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl36 align=center style='height:12.75pt;
  border-right:.5pt solid black'>Time Period</td>
  <td colspan=2 class=xl38 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>Average Speed (kph)</td>
 </tr>
<rw:foreach id="foreach9" src="G_rz_wk">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl31 align=center style='height:12.75pt;
  border-right:.5pt solid black'><rw:field id="field10" src="per_rz_wk"> &Field </rw:field></td>
  <td colspan=2 class=xl33 align=center style='border-right:
  .5pt solid black'><rw:field id="field11" src="sp_rz_wk"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl30 style='height:12.75pt'></td>
  <td colspan=3 class=xl34 align=center style='mso-ignore:colspan'>TABLE 11 -
  RESTRICTED ZONE ON SATURDAYS</td>
  <td></td>
 </tr>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl36 align=center style='height:12.75pt;
  border-right:.5pt solid black'>Time Period</td>
  <td colspan=2 class=xl38 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>Average Speed (kph)</td>
 </tr>
<rw:foreach id="foreach10" src="G_rz_st">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl31 align=center style='height:12.75pt;
  border-right:.5pt solid black'><rw:field id="per_rz_st" src="per_rz_st"> &Field </rw:field></td>
  <td colspan=2 class=xl33 align=center style='border-right:.5pt solid black'><rw:field id="sp_rz_st" src="sp_rz_st"> &Field </rw:field></td>
 </tr>
</rw:foreach>

<tr height=17 style='height:12.75pt'>
  <td height=17 colspan=4 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 class=xl30 style='height:12.75pt'></td>
  <td colspan=3 class=xl34 align=center style='mso-ignore:colspan'>TABLE 12 - FCT </td>
  <td></td>
 </tr>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl27 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl36 align=center style='height:12.75pt;
  border-right:.5pt solid black'>Time Period</td>
  <td colspan=2 class=xl38 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>Average Speed (kph)</td>
 </tr>
<rw:foreach id="g_per_fct" src="G_per_fct">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 class=xl31 align=center style='height:12.75pt;
  border-right:.5pt solid black'><rw:field id="per_fct" src="per_fct"> &Field </rw:field></td>
  <td colspan=2 class=xl33 align=center style='border-right:.5pt solid black'><rw:field id="sp_fct" src="sp_fct"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=130 style='width:98pt'></td>
  <td width=117 style='width:88pt'></td>
  <td width=117 style='width:88pt'></td>
  <td width=117 style='width:88pt'></td>
 </tr>
 <![endif]>

</table>

</body>

</html>

</rw:report>
