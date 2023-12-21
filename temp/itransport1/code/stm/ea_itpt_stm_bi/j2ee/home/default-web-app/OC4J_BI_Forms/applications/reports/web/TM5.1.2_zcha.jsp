<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>


<rw:report id="report" >
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM5.1.2_zcha" DTDVersion="9.0.2.0.0">
  <xmlSettings xmlTag="TM5.1.2_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <dataSource name="Q_AYE">
      <select>
      <![CDATA[select to_char(start_time,'HH24:MI')||' -- '||to_char(end_time,'HH24:MI') time_aye,chrg_amt amt_aye from erp_rate where zone='AY1' and day_type_id=1 and vcc=102]]>
      </select>
      <displayInfo x="0.56262" y="0.46875" width="0.69995" height="0.19995"/>
      <group name="G_time_period_AYE">
        <displayInfo x="0.22290" y="0.93726" width="1.37085" height="0.77246"
        />
        <dataItem name="time_aye" datatype="vchar2" columnOrder="11"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD"/>
          <dataDescriptor
           expression="to_char ( start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_AYE" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt_aye" oracleDatatype="number" columnOrder="12"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="CHRG_AMT"/>
          <dataDescriptor expression="chrg_amt"
           descriptiveExpression="AMT_AYE" order="2" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_CTE">
      <select>
      <![CDATA[select to_char(a.start_time,'HH24:MI')||' -- '||to_char(a.end_time,'HH24:MI') time_cte,a.chrg_amt amt1_cte,b.chrg_amt amt2_cte from erp_rate a,erp_rate b
where a.zone='CT1' and a.day_type_id=1 and a.vcc=102
and b.zone='CT4' and b.day_type_id=1 and b.vcc=102
and a.start_time=b.start_time and a.end_time=b.end_time
union
select to_char(a.start_time,'HH24:MI')||' -- '||to_char(a.end_time,'HH24:MI') time_cte,a.chrg_amt amt1_cte,null amt2_cte
from erp_rate a
where a.zone='CT1'
and a.day_type_id=1 and a.vcc=102
and not exists (select start_time,end_time from erp_rate b where a.start_time=b.start_time and a.end_time=b.end_time 
and b.zone='CT4' and b.day_type_id=1 and b.vcc=102)
union
select to_char(a.start_time,'HH24:MI')||' -- '||to_char(a.end_time,'HH24:MI') time_cte,null amt1_cte,chrg_amt amt2_cte
from erp_rate a
where a.zone='CT4'
and a.day_type_id=1 and a.vcc=102
and not exists (select start_time,end_time from erp_rate b where a.start_time=b.start_time and a.end_time=b.end_time 
and b.zone='CT1' and b.day_type_id=1 and b.vcc=102)
order by time_cte]]>
      </select>
      <displayInfo x="2.00000" y="0.49988" width="0.69995" height="0.19995"/>
      <group name="G_time_period_CTE">
        <displayInfo x="1.66882" y="0.95862" width="1.29150" height="0.77246"
        />
        <dataItem name="time_cte" datatype="vchar2" columnOrder="13"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD1"/>
          <dataDescriptor
           expression="to_char ( a.start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( a.end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_CTE" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt2_cte" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="AMT2"/>
          <dataDescriptor expression="b.chrg_amt"
           descriptiveExpression="AMT2_CTE" order="3" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
        <dataItem name="amt1_cte" oracleDatatype="number" columnOrder="14"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="AMT1"/>
          <dataDescriptor expression="a.chrg_amt"
           descriptiveExpression="AMT1_CTE" order="2" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_PIE1">
      <select>
      <![CDATA[select to_char(start_time,'HH24:MI')||' -- '||to_char(end_time,'HH24:MI') time_pie1,chrg_amt amt_pie1 from erp_rate where zone='PE1' and day_type_id=1 and vcc=102]]>
      </select>
      <displayInfo x="3.32922" y="0.45007" width="0.69995" height="0.19995"/>
      <group name="G_time_period_PIE1">
        <displayInfo x="3.09583" y="0.92712" width="1.29150" height="0.77246"
        />
        <dataItem name="time_pie1" datatype="vchar2" columnOrder="16"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD2"/>
          <dataDescriptor
           expression="to_char ( start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_PIE1" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt_pie1" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="CHRG_AMT1"/>
          <dataDescriptor expression="chrg_amt"
           descriptiveExpression="AMT_PIE1" order="2" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_PIE2">
      <select>
      <![CDATA[select to_char(start_time,'HH24:MI')||' -- '||to_char(end_time,'HH24:MI') time_pie2,chrg_amt amt_pie2 from erp_rate where zone='PE2' and day_type_id=1 and vcc=102]]>
      </select>
      <displayInfo x="0.65833" y="2.26453" width="0.69995" height="0.19995"/>
      <group name="G_time_period_PIE2">
        <displayInfo x="0.36267" y="2.93311" width="1.29150" height="0.77246"
        />
        <dataItem name="time_pie2" datatype="vchar2" columnOrder="18"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD3"/>
          <dataDescriptor
           expression="to_char ( start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_PIE2" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt_pie2" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="CHRG_AMT2"/>
          <dataDescriptor expression="chrg_amt"
           descriptiveExpression="AMT_PIE2" order="2" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_PIE3">
      <select>
      <![CDATA[select to_char(start_time,'HH24:MI')||' -- '||to_char(end_time,'HH24:MI') time_pie3,chrg_amt amt_pie3 from erp_rate where zone='PE3' and day_type_id=1 and vcc=102]]>
      </select>
      <displayInfo x="2.24158" y="2.23547" width="0.69995" height="0.19995"/>
      <group name="G_time_period_PIE3">
        <displayInfo x="1.86255" y="2.90417" width="1.29150" height="0.77246"
        />
        <dataItem name="time_pie3" datatype="vchar2" columnOrder="20"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD4"/>
          <dataDescriptor
           expression="to_char ( start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_PIE3" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt_pie3" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="CHRG_AMT3"/>
          <dataDescriptor expression="chrg_amt"
           descriptiveExpression="AMT_PIE3" order="2" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_ECP">
      <select>
      <![CDATA[select to_char(a.start_time,'HH24:MI')||' -- '||to_char(a.end_time,'HH24:MI') time_ecp,a.chrg_amt amt1_ecp,b.chrg_amt amt2_ecp from erp_rate a,erp_rate b
where a.zone='EC1' and a.day_type_id=1 and a.vcc=102
and b.zone='EC2' and b.day_type_id=1 and b.vcc=102
and a.start_time=b.start_time and a.end_time=b.end_time
union
select to_char(a.start_time,'HH24:MI')||' -- '||to_char(a.end_time,'HH24:MI') time_ecp,a.chrg_amt amt1_ecp,null amt2_ecp
from erp_rate a
where a.zone='EC1'
and a.day_type_id=1 and a.vcc=102
and not exists (select start_time,end_time from erp_rate b where a.start_time=b.start_time and a.end_time=b.end_time 
and b.zone='EC2' and a.day_type_id=1 and a.vcc=102)
union
select to_char(a.start_time,'HH24:MI')||' -- '||to_char(a.end_time,'HH24:MI') time_ecp,null amt1_ecp,chrg_amt amt2_ecp
from erp_rate a
where a.zone='EC2'
and a.day_type_id=1 and a.vcc=102
and not exists (select start_time,end_time from erp_rate b where a.start_time=b.start_time and a.end_time=b.end_time 
and b.zone='EC1' and a.day_type_id=1 and a.vcc=102)
order by time_ecp]]>
      </select>
      <displayInfo x="3.66052" y="2.15820" width="0.69995" height="0.19995"/>
      <group name="G_time_period_ECP">
        <displayInfo x="3.53552" y="2.87512" width="1.29150" height="0.77246"
        />
        <dataItem name="time_ecp" datatype="vchar2" columnOrder="22"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD5"/>
          <dataDescriptor
           expression="to_char ( a.start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( a.end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_ECP" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt1_ecp" oracleDatatype="number" columnOrder="23"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="AMT3"/>
          <dataDescriptor expression="a.chrg_amt"
           descriptiveExpression="AMT1_ECP" order="2" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
        <dataItem name="amt2_ecp" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="AMT4"/>
          <dataDescriptor expression="b.chrg_amt"
           descriptiveExpression="AMT2_ECP" order="3" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_KAL">
      <select>
      <![CDATA[select to_char(start_time,'HH24:MI')||' -- '||to_char(end_time,'HH24:MI') time_kal,chrg_amt amt_kal from erp_rate where zone='KAL' and day_type_id=1 and vcc=102]]>
      </select>
      <displayInfo x="4.88538" y="0.43555" width="0.69995" height="0.19995"/>
      <group name="G_time_period_KAL">
        <displayInfo x="4.57922" y="0.91663" width="1.29150" height="0.77246"
        />
        <dataItem name="time_kal" datatype="vchar2" columnOrder="25"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD6"/>
          <dataDescriptor
           expression="to_char ( start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_KAL" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt_kal" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="CHRG_AMT4"/>
          <dataDescriptor expression="chrg_amt"
           descriptiveExpression="AMT_KAL" order="2" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_THM">
      <select>
      <![CDATA[select to_char(start_time,'HH24:MI')||' -- '||to_char(end_time,'HH24:MI') time_thm,chrg_amt amt_thm from erp_rate where zone='THM' and day_type_id=1 and vcc=102]]>
      </select>
      <displayInfo x="5.53540" y="2.08533" width="0.69995" height="0.19995"/>
      <group name="G_time_period_THM">
        <displayInfo x="5.15649" y="2.83337" width="1.52063" height="0.77246"
        />
        <dataItem name="time_thm" datatype="vchar2" columnOrder="27"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD7"/>
          <dataDescriptor
           expression="to_char ( start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_THM" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt_thm" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="CHRG_AMT5"/>
          <dataDescriptor expression="chrg_amt"
           descriptiveExpression="AMT_THM" order="2" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_OR1">
      <select>
      <![CDATA[select to_char(start_time,'HH24:MI')||' -- '||to_char(end_time,'HH24:MI') time_or1,chrg_amt amt_or1 from erp_rate where zone='OR1' and day_type_id=1 and vcc=102]]>
      </select>
      <displayInfo x="0.60632" y="4.14783" width="0.69995" height="0.19995"/>
      <group name="G_time_period_OR1">
        <displayInfo x="0.32104" y="4.80615" width="1.29150" height="0.60156"
        />
        <dataItem name="time_or1" datatype="vchar2" columnOrder="29"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD8"/>
          <dataDescriptor
           expression="to_char ( start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_OR1" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt_or1" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="CHRG_AMT6"/>
          <dataDescriptor expression="chrg_amt"
           descriptiveExpression="AMT_OR1" order="2" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_DZ1">
      <select>
      <![CDATA[select to_char(start_time,'HH24:MI')||' -- '||to_char(end_time,'HH24:MI') time_dz1,chrg_amt amt_dz1 from erp_rate where zone='DZ1' and day_type_id=1 and vcc=102]]>
      </select>
      <displayInfo x="2.16467" y="4.11462" width="0.69995" height="0.19995"/>
      <group name="G_time_period_DZ1">
        <displayInfo x="1.83765" y="4.79382" width="1.29150" height="0.60156"
        />
        <dataItem name="time_dz1" datatype="vchar2" columnOrder="31"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD9"/>
          <dataDescriptor
           expression="to_char ( start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_DZ1" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt_dz1" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="CHRG_AMT7"/>
          <dataDescriptor expression="chrg_amt"
           descriptiveExpression="AMT_DZ1" order="2" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_CBD">
      <select>
      <![CDATA[select to_char(start_time,'HH24:MI')||' -- '||to_char(end_time,'HH24:MI') time_cbd,chrg_amt amt_cbd from erp_rate where zone='CBD' and day_type_id=1 and vcc=102]]>
      </select>
      <displayInfo x="3.56873" y="4.06885" width="0.69995" height="0.19995"/>
      <group name="G_time_period_CBD">
        <displayInfo x="3.40015" y="4.76880" width="1.34985" height="0.60156"
        />
        <dataItem name="time_cbd" datatype="vchar2" columnOrder="33"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD10"/>
          <dataDescriptor
           expression="to_char ( start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_CBD" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt_cbd" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="CHRG_AMT8"/>
          <dataDescriptor expression="chrg_amt"
           descriptiveExpression="AMT_CBD" order="2" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_NIC">
      <select>
      <![CDATA[select to_char(start_time,'HH24:MI')||' -- '||to_char(end_time,'HH24:MI') time_nic,chrg_amt amt_nic from erp_rate where zone='NIC' and day_type_id=1 and vcc=102]]>
      </select>
      <displayInfo x="5.37500" y="4.01440" width="0.69995" height="0.19995"/>
      <group name="G_time_period_NIC">
        <displayInfo x="5.13330" y="4.76660" width="1.34985" height="0.60156"
        />
        <dataItem name="time_nic" datatype="vchar2" columnOrder="35"
         width="14" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="TIME_PERIOD11"/>
          <dataDescriptor
           expression="to_char ( start_time , &apos;HH24:MI&apos; ) || &apos; -- &apos; || to_char ( end_time , &apos;HH24:MI&apos; )"
           descriptiveExpression="TIME_NIC" order="1" width="14"/>
        </dataItem>
        <dataItem name="amt_nic" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <xmlSettings xmlTag="CHRG_AMT9"/>
          <dataDescriptor expression="chrg_amt"
           descriptiveExpression="AMT_NIC" order="2" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  <reportPrivate templateName="rwbeige"/>
</report>
</rw:objects>

<report name="emp" DTDVersion="1.0">
</report>

<html xmlns:o="urn:schemas-microsoft-com:office:office"
xmlns:x="urn:schemas-microsoft-com:office:excel"
xmlns="http://www.w3.org/TR/REC-html40">

<TITLE> Your Title </TITLE>

<head>

<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>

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
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl25
	{mso-style-parent:style0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl26
	{mso-style-parent:style0;
	text-align:center;
	border:.5pt solid windowtext;}
.xl27
	{mso-style-parent:style0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl28
	{mso-style-parent:style0;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl29
	{mso-style-parent:style0;
	text-align:center-across;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl30
	{mso-style-parent:style0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl31
	{mso-style-parent:style0;
	text-align:center;}
.xl32
	{mso-style-parent:style0;
	text-align:left;}
.xl33
	{mso-style-parent:style0;
	text-align:left;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl34
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}

.xl35
	{mso-style-parent:style0;
	text-align:left;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}

.xl37
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl38
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}

.xl40
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl41
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}

.xl43
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl44
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl45
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}

.xl47
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}

.xl50
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl51
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl52
	{mso-style-parent:style0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}

.xl53
	{mso-style-parent:style0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-number-format:"$0\.00";}

.xl54
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl55
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl56
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl57
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl58
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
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
       <x:ActiveCol>1</x:ActiveCol>
       <x:RangeSelection>B1:D1</x:RangeSelection>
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
  <x:Formula>={&quot;'Sheet1'!$C$51:$C$53&quot;}</x:Formula>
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
  <x:Formula>=&quot;Z:\Shirleen\excel\TM5.1.2.htm&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Title</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;TM5&quot;</x:Formula>
 </x:ExcelName>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=640 style='border-collapse:
 collapse;table-layout:fixed;width:480pt'>
 <col width=64 style='width:48pt'>                                      
 <col width=93 style='mso-width-source:userset;mso-width-alt:3401;width:70pt'>
 <col width=60 style='mso-width-source:userset;mso-width-alt:2194;width:45pt'>
 <col width=93 style='mso-width-source:userset;mso-width-alt:3401;width:70pt'>
 <col width=93 style='mso-width-source:userset;mso-width-alt:3401;width:70pt'>
 <col width=70 span=2 style='mso-width-source:userset;mso-width-alt:2340;
 width:50pt'>
 <col width=107 style='mso-width-source:userset;mso-width-alt:3547;width:83pt'>
 <tr height=17 style='height:12.75pt'>
  <td height=17 width=64 style='height:12.75pt;width:48pt'></td>
  <td colspan=3 class=xl45 width=246 style='width:185pt'>CURRENT ERP RATES
  REVIEW</td>
  <td width=90 style='width:68pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=97 style='width:73pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=3 class=xl45>EXPRESSWAYS</td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 1 - AYE</td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 
<tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl54 >Time Period</td>
  <td class=xl55 colspan=3 style='border-right:.5pt solid black'>Current ERP Rates (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="AYEID" src="G_TIME_PERIOD_AYE">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl35><rw:field id="TIME_AYEID" src="TIME_AYE"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT_AYEID" src="AMT_AYE"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 2 - CTE</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td rowspan=2 class=xl56 style='border-bottom:.5pt solid black'>Time Period</td>
  <td colspan=3 class=xl57 style='border-right:.5pt solid black;border-left:
  none'>Gantry north of Braddell Road</td>
  <td colspan=3 class=xl57 style='border-right:.5pt solid black;border-left:
  none'>3 gantries south of Braddell Road</td>
 </tr>
 <tr height=22 style='mso-height-source:userset;height:16.5pt'>
  <td height=22 style='height:16.5pt'></td>
  <td colspan=3 class=xl58 width=243 style='border-right:.5pt solid black;
  border-left:none;width:183pt'>Current ERP Rates (per PCU)</td>
  <td colspan=3 class=xl58 width=225 style='border-right:.5pt solid black;
  border-left:none;width:169pt'>Current ERP Rates (per PCU)</td>
 </tr>

<rw:foreach id="CTEID" src="G_TIME_PERIOD_CTE">
 <tr height=18 style='mso-height-source:userset;height:13.5pt'>
  <td height=18 style='height:13.5pt'></td>
  <td class=xl26 style='border-top:none'><rw:field id="TIME_CTEID" src="TIME_CTE"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT2_CTEID" src="AMT2_CTE"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT1_CTEID" src="AMT1_CTE"></rw:field></td>
 </tr>
</rw:foreach>


 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 3 - PIE(KALLANG)</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

<tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl54>Time Period</td>
  <td class=xl55 colspan=3 style='border-right:.5pt solid black'>Current
  ERP Rates (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="PIE1ID" src="G_TIME_PERIOD_PIE1">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25><rw:field id="TIME_PIE1ID" src="TIME_PIE1"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT_PIE1ID" src="AMT_PIE1"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 4 - PIE SLIP INTO CTE</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl54>Time Period</td>
  <td class=xl55 colspan=3 style='border-right:.5pt solid black'>Current
  ERP Rates (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="PIE3ID" src="G_TIME_PERIOD_PIE3">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25><rw:field id="TIME_PIE3ID" src="TIME_PIE3"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT_PIE3ID" src="AMT_PIE3"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>


 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 5 - PIE (ADAM)</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl24>&nbsp;</td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl54 style='border-top:none'>Time Period</td>
  <td class=xl55 colspan=3 style='border-right:.5pt solid black'>Current
  ERP Rates (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="PIE2ID" src="G_TIME_PERIOD_PIE2">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25><rw:field id="TIME_PIE2ID" src="TIME_PIE2"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT_PIE2ID" src="AMT_PIE2"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 6 - ECP</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl24>&nbsp;</td>
  <td class=xl24>&nbsp;</td>
  <td class=xl24>&nbsp;</td>
  <td class=xl24>&nbsp;</td>
  <td class=xl24>&nbsp;</td>
  <td class=xl24>&nbsp;</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td rowspan=2 class=xl56 style='border-bottom:.5pt solid black'>Time Period</td>
  <td colspan=3 class=xl57 style='border-right:.5pt solid black;border-left:
  none'>ECP(Fort Rd)</td>
  <td colspan=3 class=xl57 style='border-right:.5pt solid black;border-left:
  none'>ECP (Ophir Rd)</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=3 class=xl57 align=center width=243 
   style='border-right:.5pt solid black;width:183pt'>Current ERP Rates (per PCU)</td>
  <td colspan=3 class=xl57 align=center width=225 
    style='border-right:.5pt solid black;width:169pt'>Current ERP Rates (per PCU)</td>
 </tr>

<rw:foreach id="ECPID" src="G_TIME_PERIOD_ECP">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26 style='border-top:none'><rw:field id="TIME_PERIODID" src="TIME_ECP"> &Field </rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT1_ECPID" src="AMT1_ECP"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT2_ECPID" src="AMT2_ECP"></rw:field></td>

 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl31></td>
  <td></td>
  <td class=xl31></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
  <td class=xl31></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl34 colspan=2 style='mso-ignore:colspan'>OUTER RING ROAD</td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 7 - KALLANG ROAD</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl54>Time Period</td>
  <td class=xl55 colspan=3 style='border-right:.5pt solid black'>Current
  ERP Rates (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="KALID" src="G_TIME_PERIOD_KAL">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25><rw:field id="TIME_KALID" src="TIME_KAL"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT_KALID" src="AMT_KAL"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 8 - THOMSON ROAD</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl54>Time Period</td>
  <td class=xl55 colspan=3 style='border-right:.5pt solid black'>Current
  ERP Rates (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="THMID" src="G_TIME_PERIOD_THM">

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25><rw:field id="TIME_THMID" src="TIME_THM"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT_THMID" src="AMT_THM"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 9 - BENDEMEER ROAD</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
<tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl54>Time Period</td>
  <td class=xl55 colspan=3 style='border-right:.5pt solid black'>Current
  ERP Rates (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="OR1ID" src="G_TIME_PERIOD_OR1">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25><rw:field id="TIME_OR1ID" src="TIME_OR1"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT_OR1ID" src="AMT_OR1"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl34></td>
  <td colspan=4 class=xl44>TABLE 10 - DUNEARN ROAD</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
<tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl54>Time Period</td>
  <td class=xl55 colspan=3 style='border-right:.5pt solid black'>Current
  ERP Rates (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="DZ1ID" src="G_TIME_PERIOD_DZ1">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25><rw:field id="TIME_DZ1ID" src="TIME_DZ1"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT_DZ1ID" src="AMT_DZ1"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl31 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl31 style='mso-ignore:colspan'></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=2 class=xl45>RESTRICTED ZONE</td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl34></td>
  <td colspan=6 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 11-RESTRICTED ZONE-CBD ON WEEKDAYS</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
<tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl54>Time Period</td>
  <td class=xl55 colspan=3 style='border-right:.5pt solid black'>Current
  ERP Rates (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="CBDID" src="G_TIME_PERIOD_CBD">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25><rw:field id="TIME_CBDID" src="TIME_CBD"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT_CBDID" src="AMT_CBD"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl34></td>
  <td colspan=6 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 12-RESTRICTED ZONE-NIC ON WEEKDAYS</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
<tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl54>Time Period</td>
  <td class=xl55 colspan=3 style='border-right:.5pt solid black'>Current
  ERP Rates (per PCU)</td>
  <td></td>
 </tr>

<rw:foreach id="NICID" src="G_TIME_PERIOD_NIC">
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25><rw:field id="TIME_NICID" src="TIME_NIC"></rw:field></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num><rw:field id="AMT_NICID" src="AMT_NIC"></rw:field></td>
  <td></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=6 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl32></td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td colspan=4 class=xl44>TABLE 13 - RESTRICTED ZONE ON SATURDAYS</td>
  <td></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
<tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl54>Time Period</td>
  <td class=xl55 colspan=3 style='border-right:.5pt solid black'>Current
  ERP Rates (per PCU)</td>
  <td></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl25></td>
  <td colspan=3 class=xl53 style='border-right:.5pt solid black;border-left:
  none' x:num></td>
  <td></td>
 </tr>
 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=93 style='width:70pt'></td>
  <td width=60 style='width:45pt'></td>
  <td width=93 style='width:70pt'></td>
  <td width=90 style='width:68pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=97 style='width:73pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>
</rw:report>