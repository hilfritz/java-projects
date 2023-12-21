<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM5.6_zcha" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TM5.6_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_configdate" datatype="date" precision="10"
     initialValue="27/09/2003 14:32:37" inputMask="dd/mm/yyyy hh24:mi:ss"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_edate3" datatype="date" precision="10"
     initialValue="30/06/2004" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_yyyymm" datatype="character" precision="10"
     initialValue="200408" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_d_selected" datatype="character" width="4"
     precision="10" initialValue="1111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_inv" datatype="number" precision="10"
     initialValue="30" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_stime1" datatype="character" precision="10"
     initialValue="07:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime1" datatype="character" precision="10"
     initialValue="12:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_stime2" datatype="character" precision="10"
     initialValue="07:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime2" datatype="character" precision="10"
     initialValue="12:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ds1" datatype="character" precision="10"
     initialValue="EMAS" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ds2" datatype="character" precision="10"
     initialValue="EMAS" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_sdate1" datatype="date" precision="10"
     initialValue="01/04/2004" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_edate1" datatype="date" precision="10"
     initialValue="30/04/2004" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_sdate2" datatype="date" precision="10"
     initialValue="01/05/2004" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_sdate3" datatype="date" precision="10"
     initialValue="01/06/2004" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_edate2" datatype="date" precision="10"
     initialValue="30/05/2004" inputMask="dd/mm/yyyy" defaultWidth="0"
     defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL TM56.TIME_PERIOD, 
TM56.SPEED1, TM56.SPEED2, TM56.SPEED3, TM56.SPEED4_TXT,
TM56.RATE1,TM56.PROS_CHANGE1_TXT,PROS_RATE1
FROM TM56 
WHERE PRINT_SEQ_NO=1
ORDER BY TM56.TIME_PERIOD]]>
      </select>
      <displayInfo x="0.92700" y="0.42712" width="0.69995" height="0.19995"/>
      <group name="G_RZ_CBD">
        <displayInfo x="0.48828" y="1.04382" width="1.83459" height="1.79785"
        />
        <dataItem name="TIME_PERIOD" datatype="vchar2" columnOrder="27"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="1" width="15"/>
        </dataItem>
        <dataItem name="SPEED4_TXT" datatype="vchar2" columnOrder="31"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED4_TXT"
           descriptiveExpression="SPEED4_TXT" order="5" width="30"/>
        </dataItem>
        <dataItem name="RATE1" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.RATE1"
           descriptiveExpression="RATE1" order="6" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT" datatype="vchar2" columnOrder="33"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="7" width="30"/>
        </dataItem>
        <dataItem name="PROS_RATE1" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="8"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="SPEED1" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED1"
           descriptiveExpression="SPEED1" order="2" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED2" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED2"
           descriptiveExpression="SPEED2" order="3" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED3" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED3"
           descriptiveExpression="SPEED3" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL tm56.print_seq_no,TM56.TIME_PERIOD, 
TM56.SPEED1, TM56.SPEED2, TM56.SPEED3, TM56.SPEED4_TXT,
TM56.RATE1,TM56.PROS_CHANGE1_TXT,PROS_RATE1,
route_desc
FROM TM56 
WHERE PRINT_SEQ_NO IN (3,4,5,6)
ORDER BY TM56.TIME_PERIOD]]>
      </select>
      <displayInfo x="5.03162" y="0.13538" width="0.69995" height="0.19995"/>
      <group name="G_gantry_loc1">
        <displayInfo x="4.60828" y="0.70093" width="1.73730" height="0.60156"
        />
        <dataItem name="print_seq_no1" oracleDatatype="number"
         columnOrder="43" width="22" defaultWidth="90000"
         defaultHeight="10000">
          <dataDescriptor expression="tm56.print_seq_no"
           descriptiveExpression="PRINT_SEQ_NO" order="1"
           oracleDatatype="number" width="22" precision="38"/>
        </dataItem>
        <dataItem name="route_desc" datatype="vchar2" columnOrder="44"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="route_desc"
           descriptiveExpression="ROUTE_DESC" order="10" width="100"/>
        </dataItem>
      </group>
      <group name="G_NON_RZ_1">
        <displayInfo x="4.61462" y="1.54395" width="1.73950" height="1.79785"
        />
        <dataItem name="TIME_PERIOD1" datatype="vchar2" columnOrder="35"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="2" width="15"/>
        </dataItem>
        <dataItem name="SPEED4" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED1"
           descriptiveExpression="SPEED1" order="3" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED5" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED2"
           descriptiveExpression="SPEED2" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED6" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED3"
           descriptiveExpression="SPEED3" order="5" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED4_TXT1" datatype="vchar2" columnOrder="39"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED4_TXT"
           descriptiveExpression="SPEED4_TXT" order="6" width="30"/>
        </dataItem>
        <dataItem name="RATE2" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.RATE1"
           descriptiveExpression="RATE1" order="7" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT1" datatype="vchar2" columnOrder="41"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="8" width="30"/>
        </dataItem>
        <dataItem name="PROS_RATE2" oracleDatatype="number" columnOrder="42"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="9"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_13">
      <select>
      <![CDATA[select time_period,pros_change_txt from tm56_sum 
where print_seq_no=1
order by time_period]]>
      </select>
      <displayInfo x="0.44800" y="3.67676" width="0.69995" height="0.19995"/>
      <group name="G_RZ_CBD_SUM">
        <displayInfo x="0.04565" y="4.34570" width="1.50464" height="0.60156"
        />
        <dataItem name="time_period12" datatype="vchar2" columnOrder="45"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="time_period"
           descriptiveExpression="TIME_PERIOD" order="1" width="15"/>
        </dataItem>
        <dataItem name="pros_change_txt" datatype="vchar2" columnOrder="46"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="pros_change_txt"
           descriptiveExpression="PROS_CHANGE_TXT" order="2" width="30"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_14">
      <select>
      <![CDATA[SELECT DISTINCT print_seq_no,location,time_period,pros_change_txt FROM TM56_SUM 
WHERE print_seq_no>2
ORDER BY print_seq_no,time_period   ]]>
      </select>
      <displayInfo x="4.06287" y="3.51025" width="0.69995" height="0.19995"/>
      <group name="G_location">
        <displayInfo x="3.60840" y="3.82324" width="1.60010" height="0.60156"
        />
        <dataItem name="print_seq_no" oracleDatatype="number" columnOrder="50"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="print_seq_no"
           descriptiveExpression="PRINT_SEQ_NO" order="1"
           oracleDatatype="number" width="22" precision="38"/>
        </dataItem>
        <dataItem name="location" datatype="vchar2" columnOrder="49"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="location"
           descriptiveExpression="LOCATION" order="2" width="100"/>
        </dataItem>
      </group>
      <group name="G_NON_RZ_PROS">
        <displayInfo x="3.62903" y="4.60632" width="1.56714" height="0.77246"
        />
        <dataItem name="time_period13" datatype="vchar2" columnOrder="47"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="time_period"
           descriptiveExpression="TIME_PERIOD" order="3" width="15"/>
        </dataItem>
        <dataItem name="pros_change_txt1" datatype="vchar2" columnOrder="48"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="pros_change_txt"
           descriptiveExpression="PROS_CHANGE_TXT" order="4" width="30"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[select distinct time_period
from tm56_sum 
where print_seq_no>2
order by time_period]]>
      </select>
      <displayInfo x="5.67688" y="3.60413" width="0.69995" height="0.19995"/>
      <group name="G_NON_RZ_TP">
        <displayInfo x="5.38416" y="4.15833" width="1.28589" height="0.43066"
        />
        <dataItem name="time_period2" datatype="vchar2" columnOrder="51"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="time_period"
           descriptiveExpression="TIME_PERIOD" order="1" width="15"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[select time_period,pros_change_txt from tm56_sum 
where print_seq_no=2
order by time_period]]>
      </select>
      <displayInfo x="2.12512" y="3.66663" width="0.69995" height="0.19995"/>
      <group name="G_RZ_NIC_SUM">
        <displayInfo x="1.75378" y="4.34583" width="1.44409" height="0.77246"
        />
        <dataItem name="time_period3" datatype="vchar2" columnOrder="52"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="time_period"
           descriptiveExpression="TIME_PERIOD" order="1" width="15"/>
        </dataItem>
        <dataItem name="pros_change_txt2" datatype="vchar2" columnOrder="53"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="pros_change_txt"
           descriptiveExpression="PROS_CHANGE_TXT" order="2" width="30"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select>
      <![CDATA[SELECT ALL TM56.TIME_PERIOD, 
TM56.SPEED1, TM56.SPEED2, TM56.SPEED3, TM56.SPEED4_TXT,
TM56.RATE1,TM56.PROS_CHANGE1_TXT,PROS_RATE1
FROM TM56 
WHERE PRINT_SEQ_NO=2
ORDER BY TM56.TIME_PERIOD]]>
      </select>
      <displayInfo x="3.26038" y="0.44800" width="0.69995" height="0.19995"/>
      <group name="G_RZ_NIC">
        <displayInfo x="2.60803" y="1.04370" width="1.83801" height="1.79785"
        />
        <dataItem name="TIME_PERIOD4" datatype="vchar2" columnOrder="54"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="1" width="15"/>
        </dataItem>
        <dataItem name="SPEED7" oracleDatatype="number" columnOrder="55"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED1"
           descriptiveExpression="SPEED1" order="2" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED8" oracleDatatype="number" columnOrder="56"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED2"
           descriptiveExpression="SPEED2" order="3" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED9" oracleDatatype="number" columnOrder="57"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED3"
           descriptiveExpression="SPEED3" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED4_TXT2" datatype="vchar2" columnOrder="58"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED4_TXT"
           descriptiveExpression="SPEED4_TXT" order="5" width="30"/>
        </dataItem>
        <dataItem name="RATE3" oracleDatatype="number" columnOrder="59"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.RATE1"
           descriptiveExpression="RATE1" order="6" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT2" datatype="vchar2" columnOrder="60"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="7" width="30"/>
        </dataItem>
        <dataItem name="PROS_RATE3" oracleDatatype="number" columnOrder="61"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="8"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_6">
      <select>
      <![CDATA[SELECT ALL tm56.print_seq_no,TM56.TIME_PERIOD, 
TM56.RATE1,TM56.PROS_CHANGE1_TXT,PROS_RATE1
FROM TM56 
WHERE PRINT_SEQ_NO=7
ORDER BY TM56.TIME_PERIOD]]>
      </select>
      <displayInfo x="7.15625" y="0.10425" width="0.69995" height="0.19995"/>
      <group name="G_PIE_SLIP">
        <displayInfo x="6.53516" y="0.69995" width="1.83801" height="1.62695"
        />
        <dataItem name="print_seq_no2" oracleDatatype="number"
         columnOrder="62" width="22" defaultWidth="90000"
         defaultHeight="10000">
          <dataDescriptor expression="tm56.print_seq_no"
           descriptiveExpression="PRINT_SEQ_NO" order="1"
           oracleDatatype="number" width="22" precision="38"/>
        </dataItem>
        <dataItem name="TIME_PERIOD5" datatype="vchar2" columnOrder="63"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="2" width="15"/>
        </dataItem>
        <dataItem name="RATE4" oracleDatatype="number" columnOrder="64"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.RATE1"
           descriptiveExpression="RATE1" order="3" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT3" datatype="vchar2" columnOrder="65"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="4" width="30"/>
        </dataItem>
        <dataItem name="PROS_RATE4" oracleDatatype="number" columnOrder="66"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="5"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_7">
      <select>
      <![CDATA[SELECT ALL tm56.print_seq_no,TM56.TIME_PERIOD, 
TM56.SPEED1, TM56.SPEED2, TM56.SPEED3, TM56.SPEED4_TXT,
TM56.RATE1,TM56.PROS_CHANGE1_TXT,PROS_RATE1,
route_desc
FROM TM56 
WHERE PRINT_SEQ_NO>7
ORDER BY TM56.TIME_PERIOD]]>
      </select>
      <displayInfo x="9.26038" y="0.10413" width="0.69995" height="0.19995"/>
      <group name="G_GANTRY_LOC2">
        <displayInfo x="8.63940" y="0.62842" width="1.87097" height="0.60156"
        />
        <dataItem name="print_seq_no3" oracleDatatype="number"
         columnOrder="67" width="22" defaultWidth="90000"
         defaultHeight="10000">
          <dataDescriptor expression="tm56.print_seq_no"
           descriptiveExpression="PRINT_SEQ_NO" order="1"
           oracleDatatype="number" width="22" precision="38"/>
        </dataItem>
        <dataItem name="route_desc1" datatype="vchar2" columnOrder="76"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="route_desc"
           descriptiveExpression="ROUTE_DESC" order="10" width="100"/>
        </dataItem>
      </group>
      <group name="G_NON_RZ_2">
        <displayInfo x="8.63940" y="1.46057" width="1.83801" height="1.96875"
        />
        <dataItem name="TIME_PERIOD6" datatype="vchar2" columnOrder="68"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="2" width="15"/>
        </dataItem>
        <dataItem name="SPEED10" oracleDatatype="number" columnOrder="69"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED1"
           descriptiveExpression="SPEED1" order="3" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED11" oracleDatatype="number" columnOrder="70"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED2"
           descriptiveExpression="SPEED2" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED12" oracleDatatype="number" columnOrder="71"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED3"
           descriptiveExpression="SPEED3" order="5" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED4_TXT3" datatype="vchar2" columnOrder="72"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.SPEED4_TXT"
           descriptiveExpression="SPEED4_TXT" order="6" width="30"/>
        </dataItem>
        <dataItem name="RATE5" oracleDatatype="number" columnOrder="73"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM56.RATE1"
           descriptiveExpression="RATE1" order="7" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT4" datatype="vchar2" columnOrder="74"
         width="30" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM56.PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="8" width="30"/>
        </dataItem>
        <dataItem name="PROS_RATE5" oracleDatatype="number" columnOrder="75"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="9"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_mon1" source="cf_mon1formula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="0.33325" y="0.06250" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_mon2" source="cf_mon2formula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="1.28137" y="0.08337" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_mon3" source="cf_mon3formula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="2.23938" y="0.09375" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_mon4" source="cf_mon4formula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="3.17712" y="0.08325" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin

  erp.ERP_REDUCTION_5_6(
  :p_configdate,  
	:p_ds1,
	:p_ds2,
	:p_sdate1,:p_edate1,
	:p_sdate2,:p_edate2,
	:p_sdate3,:p_edate3,
	:P_yyyymm,
	:p_stime1,
	:p_etime1,
	:p_stime2,
	:p_etime2,
	:p_d_selected,
	:p_inv);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_mon1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_mon1Formula return Char is
begin
  return(to_char(:p_sdate1,'Month yyyy'));
end;]]>
      </textSource>
    </function>
    <function name="cf_mon2formula" returnType="character">
      <textSource>
      <![CDATA[function CF_mon2Formula return Char is
begin
   return(to_char(:p_sdate2,'Month yyyy'));
end;]]>
      </textSource>
    </function>
    <function name="cf_mon3formula" returnType="character">
      <textSource>
      <![CDATA[function CF_mon3Formula return Char is
begin
   return(to_char(:p_sdate3,'Month yyyy'));
end;]]>
      </textSource>
    </function>
    <function name="cf_mon4formula" returnType="character">
      <textSource>
      <![CDATA[function CF_mon4Formula return Char is
begin
   return(to_char(to_date(:p_yyyymm,'yyyymm'),'Month yyyy'));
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
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl25
	{mso-style-parent:style0;
	text-align:center;
	border:.5pt solid windowtext;}
.xl26
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.xl27
	{mso-style-parent:style0;
	text-align:left;}
.xl28
	{mso-style-parent:style0;
	text-align:center;}
.xl29
	{mso-style-parent:style0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl30
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl31
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
.xl32
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl33
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border:.5pt solid windowtext;
	white-space:normal;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl34
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl35
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl36
	{mso-style-parent:style0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl37
	{mso-style-parent:style0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl38
	{mso-style-parent:style0;
	text-align:center-across;
	border:.5pt solid windowtext;}
.xl39
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl40
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl41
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

.xl42
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl43
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl44
	{mso-style-parent:style0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl45
	{mso-style-parent:style0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl46
	{mso-style-parent:style0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl47
	{mso-style-parent:style0;
	text-align:center;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:top;
	border:.5pt solid windowtext;}
.xl48
	{mso-style-parent:style0;
	text-align:center;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:top;
	border:.5pt solid windowtext;
	white-space:normal;}
.xl49
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:top;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}
.xl50
	{mso-style-parent:style0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl51
	{mso-style-parent:style0;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl52
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	vertical-align:top;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl53
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;}
.xl54
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}

.xl55
	{mso-style-parent:style0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;}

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
     <x:TopRowVisible>28</x:TopRowVisible>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>48</x:ActiveRow>
       <x:ActiveCol>1</x:ActiveCol>
       <x:RangeSelection>B49:I49</x:RangeSelection>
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
  <x:WindowHeight>8070</x:WindowHeight>
  <x:WindowWidth>15180</x:WindowWidth>
  <x:WindowTopX>120</x:WindowTopX>
  <x:WindowTopY>0</x:WindowTopY>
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
  <x:Formula>={&quot;'Sheet1'!$A$37:$E$38&quot;}</x:Formula>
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
  <x:Formula>=&quot;Z:\Shirleen\excel\TM5.6.htm&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Title</x:Name>
  <x:Hidden/>
  <x:Formula>=&quot;TM5&quot;</x:Formula>
 </x:ExcelName>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=1320 style='border-collapse:
 collapse;width:1000pt'>
 <col width=120 style='mso-width-source:userset;width:91pt'>
 <col width=120 span=9 style='mso-width-source:userset;width:91pt'>
 <col width=120 style='mso-width-source:userset;width:91pt'>

 <tr height=17 style='height:12.75pt'>
  <td class=xl26 colspan=2 width=190 style='width:142pt'>ERP
  REDUCTION REPORT</td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26></td>
  <td colspan=7></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'</td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td colspan=8 class=xl30>Average Speeds and Proposed ERP Rates within the
  Restricted Zone(CBD)</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>
 <tr height=34 style='height:25.5pt'>
  <td class=xl32>Time Period</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon1_1" src="cf_mon1"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon2_1" src="cf_mon2"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon3_1" src="cf_mon3"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon4_1" src="cf_mon4"> &Field </rw:field>
  (estimated)</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt;mso-number-format:"0\.00"' x:num>Current rates</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'>Proposed change</td>
  <td class=xl34 width=120 style='width:91pt;mso-number-format:"$0\.00"' x:num>Proposed rates</td>
  <td height=34 style='height:25.5pt'></td>
   </tr>

<rw:foreach id="G_RZ_CBD" src="G_RZ_CBD">
 <tr height=17 style='height:12.75pt'>
  <td class=xl24><rw:field id="time_period" src="time_period"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed1" src="speed1"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed2" src="speed2"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed3" src="speed3"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed4_txt" src="speed4_txt"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none;mso-number-format:"$0\.00"' x:num><rw:field id="rate1" src="rate1"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="pros_change1_txt" src="pros_change1_txt"> &Field </rw:field></td>
  <td class=xl29 style='mso-number-format:"$0\.00"' x:num><rw:field id="pros_rate1" src="pros_rate1"> &Field </rw:field></td>
  <td height=17 style='height:12.75pt'></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'</td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td colspan=8 class=xl30>Average Speeds and Proposed ERP Rates within the
  Restricted Zone(NIC)</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>
 <tr height=34 style='height:25.5pt'>
  <td class=xl32>Time Period</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon1_2" src="cf_mon1"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon2_2" src="cf_mon2"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon3_2" src="cf_mon3"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon4_2" src="cf_mon4"> &Field </rw:field>
  (estimated)</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt;mso-number-format:"$0\.00"' x:num>Current rates</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'>Proposed change</td>
  <td class=xl34 width=120 style='width:91pt;mso-number-format:"$0\.00"' x:num>Proposed rates</td>
  <td height=34 style='height:25.5pt'></td>
   </tr>

<rw:foreach id="G_RZ_NIC" src="G_RZ_NIC">
 <tr height=17 style='height:12.75pt'>
  <td class=xl24><rw:field id="time_period4" src="time_period4"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed7" src="speed7"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed8" src="speed8"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed9" src="speed9"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed4_txt2" src="speed4_txt2"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none;mso-number-format:"$0\.00"' x:num><rw:field id="rate3" src="rate3"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="pros_change1_txt2" src="pros_change1_txt2"> &Field </rw:field></td>
  <td class=xl29 style='mso-number-format:"$0\.00"' x:num><rw:field id="pros_rate3" src="pros_rate3"> &Field </rw:field></td>
  <td height=17 style='height:12.75pt'></td>
 </tr>
</rw:foreach>

<rw:foreach id="g_gantry_loc1" src="g_gantry_loc1">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl27></td>
  <td colspan=4 class=xl28></td>
  <td colspan=3 class=xl27></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=8 class=xl30>Average Speeds and Proposed ERP Rates along <rw:field id="route_desc" src="route_desc"> &Field </rw:field></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>
 <tr height=34 style='height:25.5pt'>
  <td class=xl33 width=120 style='width:71pt'>Time Period</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon1_3" src="cf_mon1"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon2_3" src="cf_mon2"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon3_3" src="cf_mon3"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon4_3" src="cf_mon4"> &Field </rw:field>
  (estimated)</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt;mso-number-format:"$0\.00"' x:num>Current rates</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'>Proposed change</td>
  <td class=xl34 width=120 style='width:91pt;mso-number-format:"$0\.00"' x:num>Proposed rates</td>
 </tr>

<rw:foreach id="g_non_rz_1" src="g_non_rz_1">
 <tr height=17 style='height:12.75pt'>
  <td class=xl24><rw:field id="time_period1" src="time_period1"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed4" src="speed4"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed5" src="speed5"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed6" src="speed6"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed4_txt1" src="speed4_txt1"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none;mso-number-format:"$0\.00"' x:num><rw:field id="rate2" src="rate2"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="pros_change1_txt1" src="pros_change1_txt1"> &Field </rw:field></td>
  <td class=xl29 style='mso-number-format:"$0\.00"' x:num><rw:field id="pros_rate2" src="pros_rate2"> &Field </rw:field></td>
 </tr>
</rw:foreach>

</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'</td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td colspan=8 class=xl30>Proposed ERP Rates for PIE SLIP ROAD INTO CTE</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>
 <tr height=34 style='height:25.5pt'>
  <td></td>
  <td></td>
  <td class=xl32>Time Period</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'>Current rates</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'>Proposed change</td>
  <td class=xl34 width=120 style='width:91pt'>Proposed rates</td>
  <td height=34 style='height:25.5pt'></td>
 </tr>

<rw:foreach id="G_PIE_SLIP" src="G_PIE_SLIP">
 <tr height=17 style='height:12.75pt'>
  <td></td>
  <td></td>
  <td class=xl24><rw:field id="time_period5" src="time_period5"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none;mso-number-format:"$0\.00"' x:num><rw:field id="rate4" src="rate4"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="pros_change1_txt3" src="pros_change1_txt3"> &Field </rw:field></td>
  <td class=xl29 style='mso-number-format:"$0\.00"' x:num><rw:field id="pros_rate4" src="pros_rate4"> &Field </rw:field></td>
  <td height=17 style='height:12.75pt'></td>
 </tr>
</rw:foreach>

<rw:foreach id="g_gantry_loc2" src="g_gantry_loc2">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl27></td>
  <td colspan=4 class=xl28></td>
  <td colspan=3 class=xl27></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=8 class=xl30>Average Speeds and Proposed ERP Rates along <rw:field id="route_desc1" src="route_desc1"> &Field </rw:field></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>
 <tr height=34 style='height:25.5pt'>
  <td class=xl33 width=120 style='width:71pt'>Time Period</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon1_4" src="cf_mon1"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon2_4" src="cf_mon2"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon3_4" src="cf_mon3"> &Field </rw:field></td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'><rw:field id="cf_mon4_4" src="cf_mon4"> &Field </rw:field>
  (estimated)</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'>Current rates</td>
  <td class=xl33 width=120 style='border-left:none;width:91pt'>Proposed change</td>
  <td class=xl34 width=120 style='width:91pt'>Proposed rates</td>
 </tr>

<rw:foreach id="g_non_rz_2" src="g_non_rz_2">
 <tr height=17 style='height:12.75pt'>
  <td class=xl24><rw:field id="time_period6" src="time_period6"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed10" src="speed10"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed11" src="speed11"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed12" src="speed12"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="speed4_txt3" src="speed4_txt3"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none;mso-number-format:"$0\.00"' x:num><rw:field id="rate5" src="rate5"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="pros_change1_txt4" src="pros_change1_txt4"> &Field </rw:field></td>
  <td class=xl29 style='mso-number-format:"$0\.00"' x:num><rw:field id="pros_rate5" src="pros_rate5"> &Field </rw:field></td>
 </tr>
</rw:foreach>

</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=3 class=xl31>Summary of recommendations</td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=8 class=xl31>Proposed Changes to ERP Rate for restricted zone(CBD)</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>

 <tr height=22 style='mso-height-source:userset;height:16.5pt'>
 
 <rw:foreach id="G_RZ_CBD_SUM" src="G_RZ_CBD_SUM">
  <td class=xl32><rw:field id="time_period12" src="time_period12"> &Field </rw:field></td>
 </rw:foreach>

</tr>

 <tr height=17 style='height:12.75pt'>
  <rw:foreach id="G_RZ_CBD_SUM_1" src="G_RZ_CBD_SUM">
   <td class=xl25 style='border-top:none'><rw:field id="pros_change_txt" src="pros_change_txt"> &Field </rw:field> </td>
  </rw:foreach>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=8 class=xl31>Proposed Changes to ERP Rate for restricted zone(NIC)</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>

 <tr height=22 style='mso-height-source:userset;height:16.5pt'>
 
 <rw:foreach id="G_RZ_NIC_SUM" src="G_RZ_NIC_SUM">
  <td class=xl32><rw:field id="time_period3" src="time_period3"> &Field </rw:field></td>
 </rw:foreach>

</tr>

 <tr height=17 style='height:12.75pt'>
  <rw:foreach id="G_RZ_NIC_SUM_1" src="G_RZ_NIC_SUM">
   <td class=xl25 style='border-top:none'><rw:field id="pros_change_txt2" src="pros_change_txt2"> &Field </rw:field> </td>
  </rw:foreach>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td colspan=8 class=xl31>Proposed Changes to ERP Rate for expressways and
  radial roads</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=9 style='height:12.75pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>

 <td colspan=3 class=xl41 style='border-right:.5pt solid black'>Location</td>

 <rw:foreach id="g_non_rz_tp" src="g_non_rz_tp">
   <td class=xl40 width=120 style='width:91pt;border-left:none'><rw:field id="time_period2" src="time_period2"> &Field </rw:field></td>
 </rw:foreach> 

 </tr>

<rw:foreach id="g_location" src="g_location">

<tr height=17 style='height:12.75pt'>
  <td colspan=3 class=xl44 style='border-right:.5pt solid black'><rw:field id="location" src="location"> &Field </rw:field></td>

 <rw:foreach id="g_non_rz_pros" src="g_non_rz_pros">
  <td class=xl25 width=120 style='width:91pt;border-top:none;border-left:none'><rw:field id="pros_change_txt1" src="pros_change_txt1"> &Field </rw:field></td>
 </rw:foreach>

</tr>
</rw:foreach> 

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
  <td width=120 style='width:91pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
