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
<report name="EMAS_TUNNEL_OPERATIONS" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EMAS_TUNNEL_OPERATIONS" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SELECTEDMONTH" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_TUNNEL" datatype="character" width="50"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_RESPONSE" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CLEARANCE" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="REQUESTOR" datatype="character" width="50"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL 
decode(EMAS_TUN_OPR_RPRT1.SEG_NAME,'CS','Chin Swee','KJ','KG Java',EMAS_TUN_OPR_RPRT1.SEG_NAME) seg_name,
to_char(to_date(EMAS_TUN_OPR_RPRT1.yyyymm,'RRRRMM'),'MON RRRR') monYYYY, 
EMAS_TUN_OPR_RPRT1.TRAFFIC_VOL, EMAS_TUN_OPR_RPRT1.AM_PEAK_NB, 
EMAS_TUN_OPR_RPRT1.AM_PEAK_SB, EMAS_TUN_OPR_RPRT1.PM_PEAK_NB, EMAS_TUN_OPR_RPRT1.PM_PEAK_SB 
FROM EMAS_TUN_OPR_RPRT1 
WHERE EMAS_TUN_OPR_RPRT1.yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth 
and EMAS_TUN_OPR_RPRT1.eway_name = :p_tunnel   
order by EMAS_TUN_OPR_RPRT1.SEG_NAME,
EMAS_TUN_OPR_RPRT1.YYYYMM]]>
      </select>
      <displayInfo x="0.09375" y="0.03125" width="0.69995" height="0.21045"/>
      <group name="G_1">
        <displayInfo x="0.19153" y="0.59570" width="1.50464" height="1.62695"
        />
        <dataItem name="SEG_NAME" datatype="vchar2" columnOrder="21"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Seg Name">
          <dataDescriptor
           expression="decode ( EMAS_TUN_OPR_RPRT1.SEG_NAME , &apos;CS&apos; , &apos;Chin Swee&apos; , &apos;KJ&apos; , &apos;KG Java&apos; , EMAS_TUN_OPR_RPRT1.SEG_NAME )"
           descriptiveExpression="SEG_NAME" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TRAFFIC_VOL" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Traffic Vol">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT1.TRAFFIC_VOL"
           descriptiveExpression="TRAFFIC_VOL" order="3"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AM_PEAK_NB" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Am Peak Nb">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT1.AM_PEAK_NB"
           descriptiveExpression="AM_PEAK_NB" order="4"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AM_PEAK_SB" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Am Peak Sb">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT1.AM_PEAK_SB"
           descriptiveExpression="AM_PEAK_SB" order="5"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="PM_PEAK_NB" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Pm Peak Nb">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT1.PM_PEAK_NB"
           descriptiveExpression="PM_PEAK_NB" order="6"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="PM_PEAK_SB" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Pm Peak Sb">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT1.PM_PEAK_SB"
           descriptiveExpression="PM_PEAK_SB" order="7"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="monYYYY" datatype="vchar2" columnOrder="22" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Monyyyy">
          <dataDescriptor
           expression="to_char ( to_date ( EMAS_TUN_OPR_RPRT1.yyyymm , &apos;RRRRMM&apos; ) , &apos;MON RRRR&apos; )"
           descriptiveExpression="MONYYYY" order="2" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL EMAS_TUN_OPR_RPRT2.ME, EMAS_TUN_OPR_RPRT2.ACC, EMAS_TUN_OPR_RPRT2.UNATTEND, 
EMAS_TUN_OPR_RPRT2.NP, EMAS_TUN_OPR_RPRT2.FT, EMAS_TUN_OPR_RPRT2.OTH, 
DECODE(EMAS_TUN_OPR_RPRT2.VEH_CAT,0,'Motorcycle',1,'Car/Taxi',2,
'Van(Goods)',3,'PickUp',4,'Heavy Truck',5,'Bus') Vehicle_Cat,
me+ft+np+acc+unattend+oth veh_total
FROM EMAS_TUN_OPR_RPRT2 
WHERE EMAS_TUN_OPR_RPRT2.yyyymm= :p_selectedmonth  
and eway_name= :p_tunnel  
]]>
      </select>
      <displayInfo x="3.22925" y="0.03125" width="0.69995" height="0.19995"/>
      <group name="G_2">
        <displayInfo x="3.02490" y="0.43958" width="1.21301" height="1.79785"
        />
        <dataItem name="Vehicle_Cat" datatype="vchar2" columnOrder="29"
         width="11" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Vehicle Cat">
          <dataDescriptor
           expression="DECODE ( EMAS_TUN_OPR_RPRT2.VEH_CAT , 0 , &apos;Motorcycle&apos; , 1 , &apos;Car/Taxi&apos; , 2 , &apos;Van(Goods)&apos; , 3 , &apos;PickUp&apos; , 4 , &apos;Heavy Truck&apos; , 5 , &apos;Bus&apos; )"
           descriptiveExpression="VEHICLE_CAT" order="7" width="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ME" oracleDatatype="number" columnOrder="23"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Me">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT2.ME"
           descriptiveExpression="ME" order="1" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FT" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ft">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT2.FT"
           descriptiveExpression="FT" order="5" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NP" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Np">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT2.NP"
           descriptiveExpression="NP" order="4" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACC" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Acc">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT2.ACC"
           descriptiveExpression="ACC" order="2" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="UNATTEND" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Unattend">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT2.UNATTEND"
           descriptiveExpression="UNATTEND" order="3" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="OTH" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Oth">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT2.OTH"
           descriptiveExpression="OTH" order="6" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="veh_total" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Veh Total">
          <dataDescriptor expression="me + ft + np + acc + unattend + oth"
           descriptiveExpression="VEH_TOTAL" order="8" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_percent" source="cf_percentformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Percent"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[SELECT ALL
to_char(to_date(EMAS_TUN_OPR_RPRT3.yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
EMAS_TUN_OPR_RPRT3.NO_BKDN, EMAS_TUN_OPR_RPRT3.BKDN_RATE, EMAS_TUN_OPR_RPRT3.NO_FATAL, 
EMAS_TUN_OPR_RPRT3.NO_INJURY, EMAS_TUN_OPR_RPRT3.NO_MINOR, 
EMAS_TUN_OPR_RPRT3.no_acc, EMAS_TUN_OPR_RPRT3.ACC_RATE      
FROM EMAS_TUN_OPR_RPRT3 
WHERE EMAS_TUN_OPR_RPRT3.yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth 
and eway_name= :p_tunnel      
order by EMAS_TUN_OPR_RPRT3.yyyymm  ]]>
      </select>
      <displayInfo x="8.35413" y="0.08350" width="0.69995" height="0.19995"/>
      <group name="G_3">
        <displayInfo x="8.19641" y="0.75208" width="1.61609" height="1.11426"
        />
        <dataItem name="no_acc" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Acc">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT3.no_acc"
           descriptiveExpression="NO_ACC" order="7" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="monYYYY1" datatype="vchar2" columnOrder="38" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Monyyyy1">
          <dataDescriptor
           expression="to_char ( to_date ( EMAS_TUN_OPR_RPRT3.yyyymm , &apos;RRRRMM&apos; ) , &apos;MON RRRR&apos; )"
           descriptiveExpression="MONYYYY" order="1" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_BKDN" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Bkdn">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT3.NO_BKDN"
           descriptiveExpression="NO_BKDN" order="2" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="BKDN_RATE" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Bkdn Rate">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT3.BKDN_RATE"
           descriptiveExpression="BKDN_RATE" order="3" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_MINOR" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Minor">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT3.NO_MINOR"
           descriptiveExpression="NO_MINOR" order="6" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_INJURY" oracleDatatype="number" columnOrder="35"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Injury">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT3.NO_INJURY"
           descriptiveExpression="NO_INJURY" order="5" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_FATAL" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Fatal">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT3.NO_FATAL"
           descriptiveExpression="NO_FATAL" order="4" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACC_RATE" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Acc Rate">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT3.ACC_RATE"
           descriptiveExpression="ACC_RATE" order="8" oracleDatatype="number"
           width="22" scale="2" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[SELECT ALL 
to_char(to_date(EMAS_TUN_OPR_RPRT4.yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
EMAS_TUN_OPR_RPRT4.SOS_CASE, EMAS_TUN_OPR_RPRT4.SOS_PERCENT
FROM EMAS_TUN_OPR_RPRT4 
WHERE EMAS_TUN_OPR_RPRT4.yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth 
and eway_name=:p_tunnel  
order by EMAS_TUN_OPR_RPRT4.YYYYMM
 ]]>
      </select>
      <displayInfo x="0.64587" y="2.54163" width="0.69995" height="0.19995"/>
      <group name="G_4">
        <displayInfo x="0.34253" y="3.23120" width="1.41089" height="0.77246"
        />
        <dataItem name="monYYYY2" datatype="vchar2" columnOrder="42" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Monyyyy2">
          <dataDescriptor
           expression="to_char ( to_date ( EMAS_TUN_OPR_RPRT4.yyyymm , &apos;RRRRMM&apos; ) , &apos;MON RRRR&apos; )"
           descriptiveExpression="MONYYYY" order="1" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SOS_CASE" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Sos Case">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT4.SOS_CASE"
           descriptiveExpression="SOS_CASE" order="2" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SOS_PERCENT" oracleDatatype="number" columnOrder="41"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Sos Percent" valueIfNull="0">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT4.SOS_PERCENT"
           descriptiveExpression="SOS_PERCENT" order="3"
           oracleDatatype="number" width="22" scale="1" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select canParse="no">
      <![CDATA[SELECT ALL  
to_char(to_date(EMAS_TUN_OPR_RPRT5.yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
EMAS_TUN_OPR_RPRT5.NO_VEH, 
EMAS_TUN_OPR_RPRT5.NO_VEH_TOWED, 
EMAS_TUN_OPR_RPRT5.NO_VEH-EMAS_TUN_OPR_RPRT5.NO_VEH_TOWED NO_VEH_ASS, 
EMAS_TUN_OPR_RPRT5.AVG_RESP_TIME,  
EMAS_TUN_OPR_RPRT5.AVG_RESP_TIME+EMAS_TUN_OPR_RPRT5.AVG_CLEAR_TIME AVG_RECV_TIME,
EMAS_TUN_OPR_RPRT5.AVG_CLEAR_TIME,  
ROUND((det.resp_percent_count/EMAS_TUN_OPR_RPRT5.no_resp)*100,1) as RESP_PERCENT,
ROUND((det.clear_percent_count/EMAS_TUN_OPR_RPRT5.no_clear)*100,1) as CLEAR_PERCENT, 
ROUND((det.reco_percent_count/EMAS_TUN_OPR_RPRT5.no_clear)*100,1) as RECO_PERCENT     
FROM EMAS_TUN_OPR_RPRT5  inner join 
(select yyyymm, eway_name, sum(case when resp_time <= :p_clearance  then 1 else 0 end)  as resp_percent_count,  
sum(case when clear_time <=  :p_response then 1 else 0 end)  as clear_percent_count,  
sum(case when (resp_time + clear_time) <= (:p_response + :p_clearance) then 1 else 0 end)  as reco_percent_count                      
from 
EMAS_TUN_OPR_RPRT5 where yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth  
and eway_name= :p_tunnel  and no_veh is null  
group by yyyymm, eway_name      
)  det on EMAS_TUN_OPR_RPRT5.yyyymm = det.yyyymm and EMAS_TUN_OPR_RPRT5.eway_name = det.eway_name   
WHERE EMAS_TUN_OPR_RPRT5.yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth  
and EMAS_TUN_OPR_RPRT5.eway_name= :p_tunnel 
and  EMAS_TUN_OPR_RPRT5.no_veh is not null       
order by EMAS_TUN_OPR_RPRT5.yyyymm ]]>
      </select>
      <displayInfo x="3.17712" y="2.54163" width="0.69995" height="0.19995"/>
      <group name="G_5">
        <displayInfo x="2.62903" y="2.98962" width="1.60876" height="1.62695"
        />
        <dataItem name="monYYYY3" datatype="vchar2" columnOrder="50" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Monyyyy3">
          <dataDescriptor expression="MONYYYY" descriptiveExpression="MONYYYY"
           order="1" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH" oracleDatatype="number" columnOrder="43"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh">
          <dataDescriptor expression="NO_VEH" descriptiveExpression="NO_VEH"
           order="2" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh Towed">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="3"
           oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_ASS" oracleDatatype="number" columnOrder="51"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh A">
          <xmlSettings xmlTag="NO_VEH_A"/>
          <dataDescriptor expression="NO_VEH_ASS"
           descriptiveExpression="NO_VEH_ASS" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME" oracleDatatype="number"
         columnOrder="45" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="5"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME" oracleDatatype="number"
         columnOrder="47" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="7"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RECV_TIME" oracleDatatype="number"
         columnOrder="52" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Recv Time">
          <xmlSettings xmlTag="RECV_TIME"/>
          <dataDescriptor expression="AVG_RECV_TIME"
           descriptiveExpression="AVG_RECV_TIME" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT" oracleDatatype="number" columnOrder="46"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Resp Percent">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT" oracleDatatype="number"
         columnOrder="48" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECO_PERCENT" oracleDatatype="number" columnOrder="49"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Reco Percent">
          <dataDescriptor expression="RECO_PERCENT"
           descriptiveExpression="RECO_PERCENT" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_6">
      <select canParse="no">
      <![CDATA[SELECT ALL 
to_char(to_date(emas246.yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
EMAS246.NO_VEH, EMAS246.NO_VEH_TOWED,
EMAS246.NO_VEH- EMAS246.NO_VEH_TOWED NO_VEH_ASS,
EMAS246.AVG_RESP_TIME, 
EMAS246.AVG_CLEAR_TIME, 
EMAS246.AVG_RESP_TIME+EMAS246.AVG_CLEAR_TIME AVG_RECV_TIME, 
case 

when EMAS246.no_resp <> 0 then ROUND((det.resp_percent_count/EMAS246.no_resp)*100,1) 

else 0

end as RESP_PERCENT,
case
 
when EMAS246.no_clear <> 0 then ROUND((det.clear_percent_count/EMAS246.no_clear)*100,1) 

else 0

end as CLEAR_PERCENT,
case
 
when EMAS246.no_clear<> 0 then ROUND((det.reco_percent_count/EMAS246.no_clear)*100,1) 

else 0

end as RECO_PERCENT
FROM EMAS_TUN_OPR_RPRT6 EMAS246  inner join 
(select yyyymm, eway_name, sum(case when resp_time <= :p_clearance then 1 else 0 end)  as resp_percent_count,  
sum(case when clear_time <= :p_response  then 1 else 0 end)  as clear_percent_count,  
sum(case when (resp_time + clear_time) <= (:p_response + :p_clearance) then 1 else 0 end)  as reco_percent_count                      
from 
EMAS_TUN_OPR_RPRT6 EMAS246 where yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth  
and eway_name= :p_tunnel  and no_veh is null  
group by yyyymm, eway_name      
)  det on EMAS246.yyyymm = det.yyyymm and EMAS246.eway_name = det.eway_name   

WHERE EMAS246.yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth   
and EMAS246.eway_name= :p_tunnel  and EMAS246.no_veh is not null     
order by EMAS246.yyyymm]]>
      </select>
      <displayInfo x="5.43762" y="2.18738" width="0.69995" height="0.19995"/>
      <group name="G_6">
        <displayInfo x="4.97290" y="2.68750" width="1.67126" height="1.96875"
        />
        <dataItem name="monYYYY4" datatype="vchar2" columnOrder="59" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Monyyyy4">
          <dataDescriptor expression="MONYYYY" descriptiveExpression="MONYYYY"
           order="1" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH1" oracleDatatype="number" columnOrder="53"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh1">
          <dataDescriptor expression="NO_VEH" descriptiveExpression="NO_VEH"
           order="2" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED1" oracleDatatype="number"
         columnOrder="54" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed1">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="3"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_ASS1" oracleDatatype="number" columnOrder="60"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh Ass1">
          <dataDescriptor expression="NO_VEH_ASS"
           descriptiveExpression="NO_VEH_ASS" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME1" oracleDatatype="number"
         columnOrder="55" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time1">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="5"
           oracleDatatype="number" width="22" scale="1" precision="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME1" oracleDatatype="number"
         columnOrder="56" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time1">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="6"
           oracleDatatype="number" width="22" scale="1" precision="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RECV_TIME1" oracleDatatype="number"
         columnOrder="61" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Recv Time1">
          <dataDescriptor expression="AVG_RECV_TIME"
           descriptiveExpression="AVG_RECV_TIME" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT1" oracleDatatype="number"
         columnOrder="62" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent1">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT1" oracleDatatype="number"
         columnOrder="57" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent1">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECO_PERCENT1" oracleDatatype="number"
         columnOrder="58" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Reco Percent1">
          <dataDescriptor expression="RECO_PERCENT"
           descriptiveExpression="RECO_PERCENT" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_7">
      <select canParse="no">
      <![CDATA[ SELECT ALL 
to_char(to_date(emas247.yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
EMAS247.NO_VEH, EMAS247.NO_VEH_TOWED,
EMAS247.NO_VEH- EMAS247.NO_VEH_TOWED NO_VEH_ASS,
EMAS247.AVG_RESP_TIME, 
EMAS247.AVG_CLEAR_TIME, 
EMAS247.AVG_RESP_TIME+EMAS247.AVG_CLEAR_TIME AVG_RECV_TIME, 
case 

when EMAS247.no_resp <> 0 then ROUND((det.resp_percent_count/EMAS247.no_resp)*100,1) 

else 0

end as RESP_PERCENT,
case
 
when EMAS247.no_clear <> 0 then ROUND((det.clear_percent_count/EMAS247.no_clear)*100,1) 

else 0

end as CLEAR_PERCENT,
case
 
when EMAS247.no_clear <> 0 then ROUND((det.reco_percent_count/EMAS247.no_clear)*100,1) 

else 0

end as RECO_PERCENT
FROM EMAS_TUN_OPR_RPRT7 EMAS247  inner join 
(select yyyymm, eway_name, sum(case when resp_time <= :p_clearance then 1 else 0 end)  as resp_percent_count,  
sum(case when clear_time <=:p_response then 1 else 0 end)  as clear_percent_count,  
sum(case when (resp_time + clear_time) <= (:p_response + :p_clearance) then 1 else 0 end)  as reco_percent_count                      
from 
EMAS_TUN_OPR_RPRT7 EMAS247 where yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth  
and eway_name= :p_tunnel  and no_veh is null  
group by yyyymm, eway_name      
)  det on EMAS247.yyyymm = det.yyyymm and EMAS247.eway_name = det.eway_name   

WHERE EMAS247.yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth 
and EMAS247.eway_name= :p_tunnel  and EMAS247.no_veh is not null    
order by EMAS247.yyyymm]]>
      </select>
      <displayInfo x="7.61450" y="2.17700" width="0.69995" height="0.19995"/>
      <group name="G_7">
        <displayInfo x="7.13928" y="2.65833" width="1.67126" height="1.96875"
        />
        <dataItem name="monYYYY5" datatype="vchar2" columnOrder="63" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Monyyyy5">
          <dataDescriptor expression="MONYYYY" descriptiveExpression="MONYYYY"
           order="1" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH2" oracleDatatype="number" columnOrder="64"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh2">
          <dataDescriptor expression="NO_VEH" descriptiveExpression="NO_VEH"
           order="2" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED2" oracleDatatype="number"
         columnOrder="65" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed2">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="3"
           oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_ASS2" oracleDatatype="number" columnOrder="66"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh Ass2">
          <dataDescriptor expression="NO_VEH_ASS"
           descriptiveExpression="NO_VEH_ASS" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME2" oracleDatatype="number"
         columnOrder="67" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time2">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="5"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME2" oracleDatatype="number"
         columnOrder="68" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time2">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="6"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RECV_TIME2" oracleDatatype="number"
         columnOrder="69" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Recv Time2">
          <dataDescriptor expression="AVG_RECV_TIME"
           descriptiveExpression="AVG_RECV_TIME" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT2" oracleDatatype="number"
         columnOrder="70" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent2">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT2" oracleDatatype="number"
         columnOrder="71" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent2">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECO_PERCENT2" oracleDatatype="number"
         columnOrder="72" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Reco Percent2">
          <dataDescriptor expression="RECO_PERCENT"
           descriptiveExpression="RECO_PERCENT" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_8">
      <select>
      <![CDATA[SELECT ALL 
to_char(to_date(EMAS_TUN_OPR_RPRT8.YYYYMMDD,'yyyy/mm/dd'),'dd-Mon-yyyy') yyyymmdd, 
EMAS_TUN_OPR_RPRT8.KJTO, EMAS_TUN_OPR_RPRT8.KJFROM, EMAS_TUN_OPR_RPRT8.CSFROM, 
EMAS_TUN_OPR_RPRT8.CSTO, EMAS_TUN_OPR_RPRT8.EXIT2FROM,
EMAS_TUN_OPR_RPRT8.EXIT2TO, EMAS_TUN_OPR_RPRT8.EXIT5FROM, EMAS_TUN_OPR_RPRT8.EXIT5TO
FROM EMAS_TUN_OPR_RPRT8 
where substr(yyyymmdd,1,6)=:p_selectedmonth
order by yyyymmdd]]>
      </select>
      <displayInfo x="0.59387" y="4.67712" width="0.69995" height="0.19995"/>
      <group name="G_8">
        <displayInfo x="0.41028" y="5.22095" width="1.29626" height="1.28516"
        />
        <dataItem name="YYYYMMDD" datatype="vchar2" columnOrder="73"
         width="11" defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymmdd">
          <dataDescriptor
           expression="to_char ( to_date ( EMAS_TUN_OPR_RPRT8.YYYYMMDD , &apos;yyyy/mm/dd&apos; ) , &apos;dd-Mon-yyyy&apos; )"
           descriptiveExpression="YYYYMMDD" order="1" width="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="KJFROM" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="75" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Kjfrom">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT8.KJFROM"
           descriptiveExpression="KJFROM" order="3"
           oracleDatatype="aFixedChar" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="KJTO" datatype="character" oracleDatatype="aFixedChar"
         columnOrder="74" width="4" defaultWidth="40000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Kjto">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT8.KJTO"
           descriptiveExpression="KJTO" order="2" oracleDatatype="aFixedChar"
           width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CSFROM" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="76" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Csfrom">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT8.CSFROM"
           descriptiveExpression="CSFROM" order="4"
           oracleDatatype="aFixedChar" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CSTO" datatype="character" oracleDatatype="aFixedChar"
         columnOrder="77" width="4" defaultWidth="40000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Csto">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT8.CSTO"
           descriptiveExpression="CSTO" order="5" oracleDatatype="aFixedChar"
           width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EXIT5FROM" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="79" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Exit5from">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT8.EXIT5FROM"
           descriptiveExpression="EXIT5FROM" order="8"
           oracleDatatype="aFixedChar" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EXIT2TO" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="78" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Exit2to">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT8.EXIT2TO"
           descriptiveExpression="EXIT2TO" order="7"
           oracleDatatype="aFixedChar" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EXIT2FROM" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="81" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Exit2from">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT8.EXIT2FROM"
           descriptiveExpression="EXIT2FROM" order="6"
           oracleDatatype="aFixedChar" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EXIT5TO" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="80" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Exit5to">
          <dataDescriptor expression="EMAS_TUN_OPR_RPRT8.EXIT5TO"
           descriptiveExpression="EXIT5TO" order="9"
           oracleDatatype="aFixedChar" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_am_peak" source="cf_am_peakformula" datatype="character"
     width="20" precision="10" defaultWidth="100000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cf Am Peak" breakOrder="none">
      <displayInfo x="1.80200" y="1.12500" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_pm_peak" source="cf_pm_peakformula" datatype="character"
     width="20" precision="10" defaultWidth="100000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cf Pm Peak" breakOrder="none">
      <displayInfo x="1.80200" y="1.38550" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_Dir_2" source="cf_dir_2formula" datatype="character"
     width="100" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="1.80200" y="1.91663" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_TUNNEL" source="cf_tunnelformula" datatype="character"
     width="100" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="1.81250" y="0.86450" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_Dir_1" source="cf_dir_1formula" datatype="character"
     width="100" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="1.81262" y="1.64575" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_me" source="ME" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Me">
      <displayInfo x="4.54150" y="0.08337" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_unattend" source="UNATTEND" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Unattend">
      <displayInfo x="4.56238" y="0.61438" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="Cp_me" source="cp_meformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Me" breakOrder="none">
      <displayInfo x="4.59351" y="0.99988" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="cp_acc" source="cp_accformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Acc" breakOrder="none">
      <displayInfo x="4.60413" y="1.37488" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_oth" source="OTH" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Oth">
      <displayInfo x="5.40637" y="0.62488" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_ft" source="FT" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Ft">
      <displayInfo x="5.42725" y="0.09375" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CP_ft" source="cp_ftformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Ft" breakOrder="none">
      <displayInfo x="5.44788" y="1.00000" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="cp_unattend" source="cp_unattendformula" datatype="number"
     width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Unattend" breakOrder="none">
      <displayInfo x="5.46863" y="1.37488" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_np" source="NP" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Np">
      <displayInfo x="6.23975" y="0.09375" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_total" source="veh_total" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Total">
      <displayInfo x="6.25000" y="0.63538" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="Cp_np" source="cp_npformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Np" breakOrder="none">
      <displayInfo x="6.28113" y="0.99988" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="Cp_total" source="cp_totalformula" datatype="number"
     width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Total" breakOrder="none">
      <displayInfo x="6.28125" y="1.37488" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_acc" source="ACC" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Acc">
      <displayInfo x="7.14563" y="0.08337" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="Cp_oth" source="cp_othformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Oth" breakOrder="none">
      <displayInfo x="7.15625" y="0.98950" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_selectedmonth" source="cf_selectedmonthformula"
     datatype="character" width="20" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="16" defaultLabel="Cf Selectedmonth"
     breakOrder="none">
      <displayInfo x="7.27087" y="5.70837" width="1.41663" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="cf_am_peakformula" returnType="character">
      <textSource>
      <![CDATA[function CF_am_peakFormula return Char is
l_hour1 number;
l_hour2 number;
l_hour3 number;
begin
  select max(count_hour7),max(count_hour8),max(count_hour9)
  into l_hour1,l_hour2,l_hour3
  from EMAS_TUN_OPR_RPRT1
  WHERE yyyymm=:p_selectedmonth  
  and EMAS_TUN_OPR_RPRT1.eway_name = :p_tunnel; 

  if l_hour1 is not null and l_hour1 > 0 and l_hour1>=l_hour2 and l_hour1>=l_hour3 then
  	return('0600 - 0700 AM');
  elsif l_hour2 is not null and l_hour2 > 0 and l_hour2>=l_hour1 and l_hour2>=l_hour3 then
  	return('0700 - 0800 AM');	
  elsif l_hour3 is not null and l_hour3 > 0 and l_hour3>=l_hour1 and l_hour3>=l_hour2 then
  	return('0800 - 0900 AM');	
  else
  	return(null);
  end if;
  	
end;]]>
      </textSource>
    </function>
    <function name="cf_pm_peakformula" returnType="character">
      <textSource>
      <![CDATA[function CF_pm_peakFormula return Char is

l_hour1 number;
l_hour2 number;
l_hour3 number;

begin

  select max(count_hour17),max(count_hour18),max(count_hour19)
  into l_hour1,l_hour2,l_hour3
  from EMAS_TUN_OPR_RPRT1
  WHERE yyyymm=:p_selectedmonth   
  and EMAS_TUN_OPR_RPRT1.eway_name = :p_tunnel; 

  if l_hour1 is not null and l_hour1 > 0 and l_hour1>=l_hour2 and l_hour1>=l_hour3 then
  	return('1600 - 1700 PM');
  elsif l_hour2 is not null and l_hour2 > 0 and l_hour2>=l_hour1 and l_hour2>=l_hour3 then
  	return('1700 - 1800 PM');	
  elsif l_hour3 is not null and l_hour3 > 0 and l_hour3>=l_hour1 and l_hour3>=l_hour2 then
  	return('1800 - 1900 PM');	
  else
  	return(null);
  end if;
    	
end;]]>
      </textSource>
    </function>
    <function name="cf_percentformula" returnType="number">
      <textSource>
      <![CDATA[function CF_percentFormula return Number is
begin
if :cs_total>0 then
  return(:veh_total/:cs_total*100);
else 
	return(null);
end if;

end;]]>
      </textSource>
    </function>
    <function name="cp_meformula" returnType="number">
      <textSource>
      <![CDATA[function Cp_meFormula return Number is
begin
if :cs_total>0 then
  return(:cs_me/:cs_total*100);
else
	return(null);
end if;

end;]]>
      </textSource>
    </function>
    <function name="cp_ftformula" returnType="number">
      <textSource>
      <![CDATA[function CP_ftFormula return Number is
begin
  if :cs_total>0 then
  return(:cs_ft/:cs_total*100);
else
	return(null);
end if;
end;]]>
      </textSource>
    </function>
    <function name="cp_npformula" returnType="number">
      <textSource>
      <![CDATA[function Cp_npFormula return Number is
begin
  if :cs_total>0 then
  return(:cs_np/:cs_total*100);
else
	return(null);
end if;
end;]]>
      </textSource>
    </function>
    <function name="cp_accformula" returnType="number">
      <textSource>
      <![CDATA[function cp_accFormula return Number is
begin
  if :cs_total>0 then
  return(:cs_acc/:cs_total*100);
else
	return(null);
end if;
end;]]>
      </textSource>
    </function>
    <function name="cp_unattendformula" returnType="number">
      <textSource>
      <![CDATA[function cp_unattendFormula return Number is
begin
  if :cs_total>0 then
  return(:cs_unattend/:cs_total*100);
else
	return(null);
end if;
end;]]>
      </textSource>
    </function>
    <function name="cp_totalformula" returnType="number">
      <textSource>
      <![CDATA[function Cp_totalFormula return Number is
begin
  if :cs_total>0 then
  return(100);
else
	return(null);
end if;
end;]]>
      </textSource>
    </function>
    <function name="cp_othformula" returnType="number">
      <textSource>
      <![CDATA[function Cp_othFormula return Number is
begin
  if :cs_total>0 then
  return(:cs_oth/:cs_total*100);
else
	return(null);
end if;
end;]]>
      </textSource>
    </function>
    <function name="cf_selectedmonthformula" returnType="character">
      <textSource>
      <![CDATA[function CF_selectedmonthFormula return Char is
begin
  return(to_char(to_date(:p_selectedmonth,'RRRRMM'),'MON RRRR'));
end;]]>
      </textSource>
    </function>
    <function name="cf_dir_1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_Dir_1Formula return Char is 
	dir char(100);
begin 
		select ' i) '||dir_desc||decode(:p_tunnel,'TUN',' (NB)','') into dir from ir_dir where eway_name = trim(:p_tunnel) and dir_id = 1; 
			return(dir);  
	exception 
		when others then 
			return('-');
end;
/*
  IF :p_tunnel = 'TUN' THEN 
  	return('i) Towards SLE (NB)');
  ELSIF :p_tunnel = 'FCT' THEN 
  	return('i) Towards Orchard');
  ELSIF :p_tunnel = 'KPE' THEN 
  	return('i) Towards TPE');
  ELSIF :p_tunnel = 'WSV' THEN 
  	return('i) Towards Woodlands');
  ELSE
  	return(' ');
  END IF;
*/
  
]]>
      </textSource>
    </function>
    <function name="cf_dir_2formula" returnType="character">
      <textSource>
      <![CDATA[function CF_Dir_2Formula return Char is  
	dir char(100);
begin 
		select ' ii) '||dir_desc||decode(:p_tunnel,'TUN',' (SB)','') into dir from ir_dir where eway_name = :p_tunnel and dir_id = 2; 
			return (dir); 	
	exception 
		when others then 
			return ('-');
end;

/*
  IF :p_tunnel = 'TUN' THEN 
  	return('ii) Towards AYE (SB)');
  ELSIF :p_tunnel = 'FCT' THEN 
  	return(' ');
  ELSIF :p_tunnel = 'KPE' THEN 
  	return('ii) Towards ECP');
  ELSIF :p_tunnel = 'WSV' THEN 
  	return('ii) Towards City');
  ELSE 
  	return(' ');
  END IF;
*/
  ]]>
      </textSource>
    </function>
    <function name="cf_tunnelformula" returnType="character">
      <textSource>
      <![CDATA[function CF_TUNNELFormula return Char is
begin
  IF :p_tunnel = 'TUN' THEN 
  	return('CTE');
  ELSE 
  	return(:p_tunnel);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="m_g_8_grpfrformattrigger">
      <textSource>
      <![CDATA[function M_G_8_GRPFRFormatTrigger return boolean is
begin
  IF :p_tunnel = 'TUN' THEN 
  	return (TRUE);
  ELSE 
  	return (FALSE);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  insert into stm_sp_performance_log(sp_report,type,message,startlog,endlog,userid) values ('SP_STM_TUNNEL_OPERATIONS_REPORT','Tunnel Operations Report','PARAMETERS: Tunnel: '||:P_TUNNEL||', MONTH: '||:P_SELECTEDMONTH||', CL1: '||:P_CLEARANCE||', RESP1: '||:P_RESPONSE,LOCALTIMESTAMP, LOCALTIMESTAMP,:REQUESTOR);
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate defaultReportType="tabular" versionFlags2="0" templateName=""
  />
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
         mso-displayed-decimal-separator:"\:";
	mso-displayed-thousand-separator:"\,";}
@page
	{margin:1.0in .75in 1.0in .75in;
	mso-header-margin:.5in;
	mso-footer-margin:.5in;}
tr, col
	{mso-height-source:auto;}
br
	{mso-data-placement:same-cell;}

.style0, td{
    mso-number-format:General;
    text-align:general;
    vertical-align:bottom;
    border:none;
    mso-generic-font-family:auto;
    mso-font-charset:0;
    mso-background-source:auto;
    mso-pattern:auto;
    mso-protection:unlocked visible;
    font-size:10.0pt;
    font-weight:400;
    font-style:normal;
    text-decoration:none;
    font-family:Arial;
    color:windowtext;
    white-space:nowrap;
    mso-rotate:0;
}

.style0{
    mso-generic-font-family:auto;
    mso-font-charset:0;
    mso-style-name:Normal;
    mso-style-id:0;}

td{
    mso-style-parent:style0;
    padding-top:1px;
    padding-right:1px;
    padding-left:1px;
    mso-ignore:padding;
}

.section_total, .section_details, .common_weight, .number_format_percent{
    border-top:.5pt solid windowtext;
    border-right:.5pt solid windowtext;
    border-bottom:.5pt solid windowtext;
    border-left:.5pt solid windowtext;
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
}

.title_heading{
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
    font-weight:700;
}

.section_heading, .section_heading_no_underline{
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    mso-protection:unlocked visible;
    white-space:pre-wrap;
    margin:0;
    font-weight:700;
}


.section_heading{
    text-decoration: underline;
    text-align:left;
}

.section_heading_no_underline{
    text-align:left;
}

.section_details, .number_format_percent{
    background:#FFFFB3;
    mso-pattern:auto none;
}

.section_total{
    background:#64F5BB;
    mso-pattern:auto none;
}

.number_format_percent{
    mso-number-format:General;
}

.common_weight, .section_details{
    font-weight:700;
}

.title_heading{
    font-size:14.0pt;
}


-->
</style>
</head>

<body link=blue vlink=purple>
    
<!-- HEADER TITLE -->
    <table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
    collapse;table-layout:auto;width:519pt'>

        <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=36 width=64 style='height:27.0pt;width:48pt'></td>
        <td colspan=9 class=title_heading width=628 style='width:471pt'>
            <rw:field id="selected_tunnel" src="CF_TUNNEL"> &Field </rw:field> &nbsp;&nbsp;
            TUNNEL OPERATIONS REPORT FOR &nbsp;&nbsp;
            <rw:field id="selected_month" src="CF_selectedmonth"> &Field </rw:field></td>
        </tr>

        <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

<!-- TRAFFIC VOLUME -->
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="7" class=section_heading width=64 style='width:90pt'>1. TRAFFIC VOLUME</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>


        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td rowspan="2" colspan="3" class=common_weight style='width:304pt; height:51pt'>Description</td>
            <rw:foreach id="g_segname_foreach" src="G_1">
                <td class=section_details><rw:field id="SEG_NAME" src="SEG_NAME"> &Field </rw:field></td>
            </rw:foreach>

        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <rw:foreach id="g_monyyyy_foreach" src="G_1">
                <td class=section_details><rw:field id="monYYYY" src="monYYYY"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td rowspan="1" colspan="3" class=common_weight style='width:304pt; height:12.75'>Average Daily Traffic Volume</td>
            <rw:foreach id="g_trafficvol_foreach" src="G_1">
                <td class=section_details><rw:field id="TRAFFIC_VOL" src="TRAFFIC_VOL"> &Field </rw:field></td>
            </rw:foreach>

        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td rowspan="4" colspan="1" class=common_weight>Average Weekday Peak Traffic Volume</td>
            <td rowspan="2" colspan="1" class=common_weight>AM Peak</td>
            <td colspan="1" class=common_weight><rw:field id="CF_Dir_1" src="CF_Dir_1"> &Field </rw:field></td>
            <rw:foreach id="g_ampeaknb_foreach" src="G_1">
                <td class=section_details><rw:field id="AM_PEAK_NB" src="AM_PEAK_NB"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="1" class=common_weight><rw:field id="CF_Dir_2" src="CF_Dir_2"> &Field </rw:field></td>
            <rw:foreach id="g_ampeaksb_foreach" src="G_1">
                <td class=section_details><rw:field id="AM_PEAK_SB" src="AM_PEAK_SB"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
                <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td rowspan="2" colspan="1" class=common_weight>PM Peak</td>
            <td colspan="1" class=common_weight><rw:field id="CF_Dir_1" src="CF_Dir_1"> &Field </rw:field></td>
            <rw:foreach id="g_pmpeaknb_foreach" src="G_1">
                <td class=section_details><rw:field id="PM_PEAK_NB" src="PM_PEAK_NB"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="1" class=common_weight><rw:field id="CF_Dir_2" src="CF_Dir_2"> &Field </rw:field></td>
            <rw:foreach id="g_pmpeaksb_foreach" src="G_1">
                <td class=section_details><rw:field id="PM_PEAK_SB" src="PM_PEAK_SB"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
        </tr>

        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="1" class=section_heading>Peak Hrs:   <rw:field id="g_CF_am_peak" src="CF_am_peak"> &Field </rw:field>       <rw:field id="g_CF_pm_peak" src="CF_pm_peak"> &Field </rw:field></td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
        </tr>

        
<!-- BREAKDOWN DETAILS -->
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="7" class=section_heading width=64 style='width:90pt'>1. BREAKDOWN DETAILS</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td rowspan="2" colspan="1" class=common_weight>Type of Vehicles</td>
        <td colspan="8" class=common_weight>CAUSE</td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td class=common_weight>M&E</td>
        <td class=common_weight>FT</td>
        <td class=common_weight>NP</td>
        <td class=common_weight>Acc</td>
        <td class=common_weight>Unattended</td>
        <td class=common_weight>Others</td>
        <td class=common_weight>Total</td>
        <td class=common_weight>%</td>
        </tr>

        <rw:foreach id="g2_foreach" src="G_2">

            <tr height=57>
                <td height=57></td>
                <td class=section_details style="width:115px"><rw:field id="vehicle_category" src="Vehicle_Cat"> &Field </rw:field></td>
                <td class=section_details><rw:field id="me" src="ME"> &Field </rw:field></td>
                <td class=section_details><rw:field id="ft" src="FT"> &Field </rw:field></td>
                <td class=section_details><rw:field id="np" src="NP"> &Field </rw:field></td>
                <td class=section_details><rw:field id="acc" src="ACC"> &Field </rw:field></td>
                <td class=section_details><rw:field id="unattend" src="UNATTEND"> &Field </rw:field></td>
                <td class=section_details><rw:field id="oth" src="OTH"> &Field </rw:field></td>
                <td class=section_details><rw:field id="veh_total" src="veh_total"> &Field </rw:field></td>
                <td class="number_format_percent"><rw:field formatMask="NN0.0%" id="CF_percent" src="CF_percent"> &Field </rw:field></td>
            </tr>

        </rw:foreach>

        <tr height=57>
            <td height=57></td>
            <td class=section_total>Total</td>
            <td class=section_total><rw:field id="me" src="CS_ME"> &Field </rw:field></td>
            <td class=section_total><rw:field id="ft" src="CS_FT"> &Field </rw:field></td>
            <td class=section_total><rw:field id="np" src="CS_NP"> &Field </rw:field></td>
            <td class=section_total><rw:field id="acc" src="CS_ACC"> &Field </rw:field></td>
            <td class=section_total><rw:field id="unattend" src="CS_UNATTEND"> &Field </rw:field></td>
            <td class=section_total><rw:field id="oth" src="CS_OTH"> &Field </rw:field></td>
            <td colspan="2" class=section_total><rw:field id="cf_total" src="CS_TOTAL"> &Field </rw:field></td>
        </tr>

        <tr height=57>
            <td height=57></td>
            <td class=section_total>%</td>
            <td class=section_total><rw:field formatMask="NN0.0%" id="me" src="CP_ME"> &Field </rw:field></td>
            <td class=section_total><rw:field formatMask="NN0.0%" id="ft" src="CP_FT"> &Field </rw:field></td>
            <td class=section_total><rw:field formatMask="NN0.0%" id="np" src="CP_NP"> &Field </rw:field></td>
            <td class=section_total><rw:field formatMask="NN0.0%" id="acc" src="CP_ACC"> &Field </rw:field></td>
            <td class=section_total><rw:field formatMask="NN0.0%" id="unattend" src="CP_UNATTEND"> &Field </rw:field></td>
            <td class=section_total><rw:field formatMask="NN0.0%" id="oth" src="CP_OTH"> &Field </rw:field></td>
            <td colspan="2" class="section_total"><rw:field formatMask="NN0.0%" id="cf_pencent" src="CP_TOTAL"> &Field </rw:field></td>
        </tr>

<!-- NO OF BREAKDOWN AND ACCIDENTS -->
        <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="7" class=section_heading width=64 style='width:90pt'>2. NO OF BREAKDOWN AND ACCIDENTS</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Description</td>
            <rw:foreach id="g2_desc_foreach" src="G_3">
                <td class=section_details><rw:field id="monyyyy" src="monYYYY1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Breakdown Cases</td>
            <rw:foreach id="g2_bkdncase_foreach" src="G_3">
                <td class=section_details><rw:field id="no_bkdn" src="NO_BKDN"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Breakdown Rate(per MIL Veh-KM Travelled)</td>
            <rw:foreach id="g2_bkdnrate_foreach" src="G_3">
                <td class=section_details><rw:field id="BKDN_RATE" src="BKDN_RATE"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="1" rowspan="3" class=common_weight>Number of Accident Cases</td>
            <td colspan="3" class=common_weight>i) Minor</td>
            <rw:foreach id="g2_acccase_foreach" src="G_3">
                <td class=section_details><rw:field id="no_minor" src="NO_MINOR"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="3" class=common_weight>ii) Injury</td>
            <rw:foreach id="g2_injury_foreach" src="G_3">
                <td class=section_details><rw:field id="no_injury" src="NO_INJURY"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="3" class=common_weight>iii) Fatal</td>
            <rw:foreach id="g2_fatal_foreach" src="G_3">
                <td class=section_details><rw:field id="no_fatal" src="NO_FATAL"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Total Number of Accidents</td>
            <rw:foreach id="g2_numacc_foreach" src="G_3">
                <td class=section_details><rw:field id="no_acc" src="NO_ACC"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Accident Rate(per MIL Veh-KM Travelled)</td>
            <rw:foreach id="g2_accrate_foreach" src="G_3">
                <td class=section_details><rw:field id="ACC_RATE" src="ACC_RATE"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="1" class=section_heading_no_underline>Response threshold: <rw:field id="P_RESPONSE" src="P_RESPONSE"> &Field </rw:field> minutes</td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="1" class=section_heading_no_underline>Clearance threshold: <rw:field id="P_CLEARANCE" src="P_CLEARANCE"> &Field </rw:field> minutes</td>
        </tr>
        

<!--  USAGE OF EMERGENCY TELEPHONE (SOS) -->
        <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="7" class=section_heading width=64 style='width:90pt'>4. USAGE OF EMERGENCY TELEPHONE (SOS)</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Description</td>
            <rw:foreach id="g4_desc_foreach" src="G_4">
                <td class=section_details><rw:field id="monyyyy2" src="monYYYY2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of cases using SOS phones</td>
            <rw:foreach id="g4_sos_case_foreach" src="G_4">
                <td class=section_details><rw:field id="SOS_CASE" src="SOS_CASE"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
                
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% using SOS phones</td>
            <rw:foreach id="g4_sos_percent_foreach" src="G_4">
                <td class=section_details><rw:field id="SOS_PERCENT" src="SOS_PERCENT"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
                
        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>

        <!--  INCIDENT MANAGEMENT PERFORMANCE BY EMAS RECOVERY -->

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>5. INCIDENT MANAGEMENT PERFORMANCE BY EMAS RECOVERY</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Description</td>
            <rw:foreach id="g5_desc_foreach" src="G_5">
                <td class=section_details><rw:field id="g_monyyyy3" src="monYYYY3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Total Number of Vehicles Attended</td>
            <rw:foreach id="g5_noveh_foreach" src="G_5">
                <td class=section_details><rw:field id="g_NO_VEH" src="NO_VEH"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Towed</td>
            <rw:foreach id="g5_novehtowed_foreach" src="G_5">
                <td class=section_details><rw:field id="g_NO_VEH_TOWED" src="NO_VEH_TOWED"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Assisted</td>
            <rw:foreach id="g5_novehass1_foreach" src="G_5">
                <td class=section_details><rw:field id="g_NO_VEH_ASS" src="NO_VEH_ASS"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Response Time</td>
            <rw:foreach id="g5_avgresptime_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="g_AVG_RESP_TIME" src="AVG_RESP_TIME"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Clearance Time</td>
            <rw:foreach id="g5_avgcleartime_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="g_AVG_CLEAR_TIME" src="AVG_CLEAR_TIME"> &Field </rw:field></td>
            </rw:foreach>
        </tr>     

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Recovery Time</td>
            <rw:foreach id="g5_avgrectime_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="g_AVG_RECV_TIME" src="AVG_RECV_TIME"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded</td>
            <rw:foreach id="g5_percentresp1_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="g_RESP_PERCENT" src="RESP_PERCENT"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared</td>
            <rw:foreach id="g5_percentclear1_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="g_CLEAR_PERCENT" src="CLEAR_PERCENT"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>BREAKDOWN CASES</td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="1" class=section_heading_no_underline>Response threshold: <rw:field id="P_RESPONSE" src="P_RESPONSE"> &Field </rw:field> minutes</td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="1" class=section_heading_no_underline>Clearance threshold: <rw:field id="P_CLEARANCE" src="P_CLEARANCE"> &Field </rw:field> minutes</td>
        </tr>

<!--  INCIDENT MANAGEMENT PERFORMANCE BY EMAS RECOVERY -->
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>6. INCIDENT MANAGEMENT PERFORMANCE BY EMAS RECOVERY</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Description</td>
            <rw:foreach id="g6_desc_foreach" src="G_6">
                <td class=section_details><rw:field id="monyyyy4" src="MonYYYY4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Total Number of Vehicles Attended</td>
            <rw:foreach id="g6_noveh_foreach" src="G_6">
                <td class=section_details><rw:field id="NO_VEH1" src="NO_VEH1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Towed</td>
            <rw:foreach id="g6_novehtowed_foreach" src="G_6">
                <td class=section_details><rw:field id="NO_VEH_TOWED1" src="NO_VEH_TOWED1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Assisted</td>
            <rw:foreach id="g6_novehass1_foreach" src="G_6">
                <td class=section_details><rw:field id="NO_VEH_ASS1" src="NO_VEH_ASS1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Response Time</td>
            <rw:foreach id="g6_avgresptime_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_RESP_TIME1" src="AVG_RESP_TIME1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Clearance Time</td>
            <rw:foreach id="g6_avgcleartime_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_CLEAR_TIME1" src="AVG_CLEAR_TIME1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>     

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Recovery Time</td>
            <rw:foreach id="g6_avgrectime_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_REC_TIME1" src="AVG_RECV_TIME1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded</td>
            <rw:foreach id="g6_percentresp1_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT1" src="RESP_PERCENT1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared</td>
            <rw:foreach id="g6_percentclear1_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT1" src="CLEAR_PERCENT1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

                
        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>ACCIDENT AND CLASS 5 CASES</td>
        </tr>
        
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>7. INCIDENT MANAGEMENT PERFORMANCE BY EMAS RECOVERY</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Description</td>
            <rw:foreach id="g7_desc_foreach" src="G_7">
                <td class=section_details><rw:field id="monyyyy5" src="MonYYYY5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Total Number of Vehicles Attended</td>
            <rw:foreach id="g7_noveh_foreach" src="G_7">
                <td class=section_details><rw:field id="NO_VEH2" src="NO_VEH2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Towed</td>
            <rw:foreach id="g7_novehtowed_foreach" src="G_7">
                <td class=section_details><rw:field id="NO_VEH_TOWED2" src="NO_VEH_TOWED2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Assisted</td>
            <rw:foreach id="g7_novehass1_foreach" src="G_7">
                <td class=section_details><rw:field id="NO_VEH_ASS2" src="NO_VEH_ASS2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Response Time</td>
            <rw:foreach id="g7_avgresptime_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_RESP_TIME2" src="AVG_RESP_TIME2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Clearance Time</td>
            <rw:foreach id="g7_avgcleartime_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_CLEAR_TIME2" src="AVG_CLEAR_TIME2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>     

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Recovery Time</td>
            <rw:foreach id="g7_avgrectime_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_REC_TIME2" src="AVG_RECV_TIME2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded</td>
            <rw:foreach id="g7_percentresp1_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT2" src="RESP_PERCENT2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared</td>
            <rw:foreach id="g7_percentclear1_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT2" src="CLEAR_PERCENT2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

                
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>8. TRAFFIC CONGESTION / OTHER MAJOR ACTIVITIES</td>
        </tr>

        
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td rowspan="2" colspan="1" class=common_weight>Date</td>
            <td colspan="2" class=common_weight>KG Java Tunnel (NB)</td>
            <td colspan="2" class=common_weight>Chin Swee Tunnel(NB)</td>
            <td colspan="2" class=common_weight>Exit2(To Havelock Road)</td>
            <td colspan="2" class=common_weight>Exit5 (To Cairnhill Circle)</td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td class=common_weight>From(Hrs)</td>
            <td class=common_weight>To(Hrs)</td>
            <td class=common_weight>From(Hrs)</td>
            <td class=common_weight>To(Hrs)</td>
            <td class=common_weight>From(Hrs)</td>
            <td class=common_weight>To(Hrs)</td>
            <td class=common_weight>From(Hrs)</td>
            <td class=common_weight>To(Hrs)</td>
        </tr>

        <rw:foreach id="g8_foreach" src="G_8">

            <tr height=57>
                <td height=57></td>
                <td class=section_details style="width:115px"><rw:field id="g8_YYYYMMDD" src="YYYYMMDD"> &Field </rw:field></td>
                <td class=section_details><rw:field id="g8_KJFROM" src="KJFROM"> &Field </rw:field></td>
                <td class=section_details><rw:field id="g8_KJTO" src="KJTO"> &Field </rw:field></td>
                <td class=section_details><rw:field id="g8_CSFROM" src="CSFROM"> &Field </rw:field></td>
                <td class=section_details><rw:field id="g8_CSTO" src="CSTO"> &Field </rw:field></td>
                <td class=section_details><rw:field id="g8_EXIT2FROM" src="EXIT2FROM"> &Field </rw:field></td>
                <td class=section_details><rw:field id="g8_EXIT2TO" src="EXIT2TO"> &Field </rw:field></td>
                <td class=section_details><rw:field id="g8_EXIT5FROM" src="EXIT5FROM"> &Field </rw:field></td>
                <td class=section_details><rw:field id="g8_EXIT5TO" src="EXIT5TO"> &Field </rw:field></td>
            </tr>

        </rw:foreach>
        
        
    </table>




</body>
</html>

<!--
</rw:report> 
-->
Datatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED1" oracleDatatype="number"
         columnOrder="54" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed1">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="3"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_ASS1" oracleDatatype="number" columnOrder="60"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh Ass1">
          <dataDescriptor expression="NO_VEH_ASS"
           descriptiveExpression="NO_VEH_ASS" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME1" oracleDatatype="number"
         columnOrder="55" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time1">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="5"
           oracleDatatype="number" width="22" scale="1" precision="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME1" oracleDatatype="number"
         columnOrder="56" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time1">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="6"
           oracleDatatype="number" width="22" scale="1" precision="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RECV_TIME1" oracleDatatype="number"
         columnOrder="61" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Recv Time1">
          <dataDescriptor expression="AVG_RECV_TIME"
           descriptiveExpression="AVG_RECV_TIME" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT1" oracleDatatype="number"
         columnOrder="62" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent1">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT1" oracleDatatype="number"
         columnOrder="57" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent1">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECO_PERCENT1" oracleDatatype="number"
         columnOrder="58" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Reco Percent1">
          <dataDescriptor expression="RECO_PERCENT"
           descriptiveExpression="RECO_PERCENT" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_7">
      <select canParse="no">
      <![CDATA[ SELECT ALL 
to_char(to_date(emas247.yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
EMAS247.NO_VEH, EMAS247.NO_VEH_TOWED,
EMAS247.NO_VEH- EMAS247.NO_VEH_TOWED NO_VEH_ASS,
EMAS247.AVG_RESP_TIME, 
EMAS247.AVG_CLEAR_TIME, 
EMAS247.AVG_RESP_TIME+EMAS247.AVG_CLEAR_TIME AVG_RECV_TIME, 
case 

when EMAS247.no_resp <> 0 then ROUND((det.resp_percent_count/EMAS247.no_resp)*100,1) 

else 0

end as RESP_PERCENT,
case
 
when EMAS247.no_clear <> 0 then ROUND((det.clear_percent_count/EMAS247.no_clear)*100,1) 

else 0

end as CLEAR_PERCENT,
case
 
when EMAS247.no_clear <> 0 then ROUND((det.reco_percent_count/EMAS247.no_clear)*100,1) 

else 0

end as RECO_PERCENT
FROM EMAS_TUN_OPR_RPRT7 EMAS247  inner join 
(select yyyymm, eway_name, sum(case when resp_time <= :p_clearance then 1 else 0 end)  as resp_percent_count,  
sum(case when clear_time <=:p_response then 1 else 0 end)  as clear_percent_count,  
sum(case when (resp_time + clear_time) <= (:p_response + :p_clearance) then 1 else 0 end)  as reco_percent_count                      
from 
EMAS_TUN_OPR_RPRT7 EMAS247 where yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth  
and eway_name= :p_tunnel  and no_veh is null  
group by yyyymm, eway_name      
)  det on EMAS247.yyyymm = det.yyyymm and EMAS247.eway_name = det.eway_name   

WHERE EMAS247.yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth 
and EMAS247.eway_name= :p_tunnel  and EMAS247.no_veh is not null    
order by EMAS247.yyyymm]]>
      </select>
      <displayInfo x="7.61450" y="2.17700" width="0.69995" height="0.19995"/>
      <group name="G_7">
        <displayInfo x="7.13928" y="2.65833" width="1.67126" height="1.96875"
        />
        <dataItem name="monYYYY5" datatype="vchar2" columnOrder="63" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Monyyyy5">
          <dataDescriptor expression="MONYYYY" descriptiveExpression="MONYYYY"
           order="1" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH2" oracleDatatype="number" columnOrder="64"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh2">
          <dataDescriptor expression="NO_VEH" descriptiveExpression="NO_VEH"
           order="2" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED2" oracleDatatype="number"
         columnOrder="65" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed2">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_