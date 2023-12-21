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
<report name="EA_OperationsReport" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="EA_OPERATIONSREPORT" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="CorridorName" datatype="character" width="250"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ReportMonth" datatype="character" width="6"
     initialValue="200408" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint1" datatype="number" precision="10"
     initialValue="0.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint1" datatype="number" precision="10"
     initialValue="4.50" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint2" datatype="number" precision="10"
     initialValue="4.50" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint2" datatype="number" precision="10"
     initialValue="7.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint3" datatype="number" precision="10"
     initialValue="7.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint3" datatype="number" precision="10"
     initialValue="9.05" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint4" datatype="number" precision="10"
     initialValue="9.05" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint4" datatype="number" precision="10"
     initialValue="12.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint5" datatype="number" precision="10"
     initialValue="12.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint5" datatype="number" precision="10"
     initialValue="15.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response1" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response2" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response3" datatype="number" precision="10"
     initialValue="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response4" datatype="number" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response5" datatype="number" precision="10"
     initialValue="13" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance1" datatype="number" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance2" datatype="number" precision="10"
     initialValue="16" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance3" datatype="number" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance4" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance5" datatype="number" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_LOCTYPE" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL 
EA_OPE01.ME, EA_OPE01.FT, EA_OPE01.NP, 
EA_OPE01.ACC, EA_OPE01.UNATTEND, EA_OPE01.OTH, 
DECODE(EA_OPE01.VEH_CAT,0,'Motorcycle',1,'Car/Taxi',2,'Van(Goods)',3,'PickUp',4,'Heavy Truck',5,'Bus') Vehicle_Cat
FROM EA_OPE01 
WHERE EA_OPE01.YYYYMM = :ReportMonth 
and EA_OPE01.EWAY_NAME = :CorridorName
]]>
      </select>
      <displayInfo x="0.86487" y="0.90625" width="0.69995" height="0.19995"/>
      <group name="G_1">
        <displayInfo x="0.37524" y="1.48938" width="1.65002" height="1.79785"
        />
        <dataItem name="ME" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Me">
          <dataDescriptor expression="EA_OPE01.ME" descriptiveExpression="ME"
           order="1" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FT" oracleDatatype="number" columnOrder="35"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ft">
          <dataDescriptor expression="EA_OPE01.FT" descriptiveExpression="FT"
           order="2" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NP" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Np">
          <dataDescriptor expression="EA_OPE01.NP" descriptiveExpression="NP"
           order="3" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACC" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Acc">
          <dataDescriptor expression="EA_OPE01.ACC"
           descriptiveExpression="ACC" order="4" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="UNATTEND" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Unattend">
          <dataDescriptor expression="EA_OPE01.UNATTEND"
           descriptiveExpression="UNATTEND" order="5" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="OTH" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Oth">
          <dataDescriptor expression="EA_OPE01.OTH"
           descriptiveExpression="OTH" order="6" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Vehicle_Cat" datatype="vchar2" columnOrder="40"
         width="11" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Vehicle Cat">
          <dataDescriptor
           expression="DECODE ( EA_OPE01.VEH_CAT , 0 , &apos;Motorcycle&apos; , 1 , &apos;Car/Taxi&apos; , 2 , &apos;Van(Goods)&apos; , 3 , &apos;PickUp&apos; , 4 , &apos;Heavy Truck&apos; , 5 , &apos;Bus&apos; )"
           descriptiveExpression="VEHICLE_CAT" order="7" width="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_TOTAL" source="cf_totalformula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Total" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PENCENT" source="cf_pencentformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Pencent"
         valueIfNull="0" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL EA_OPE02.NO_BKDN, EA_OPE02.NO_ACC, EA_OPE02.BKDN_RATE, EA_OPE02.ACC_RATE, 
EA_OPE02.NO_FATAL, EA_OPE02.NO_INJURY, EA_OPE02.NO_MINOR,
to_char(to_date(EA_OPE02.yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
EA_OPE02.yyyymm
FROM EA_OPE02 
WHERE eway_name=:CorridorName
and (yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm')
and :ReportMonth) 
order by yyyymm asc]]>
      </select>
      <displayInfo x="2.38550" y="0.95825" width="1.20825" height="0.23962"/>
      <group name="G_2">
        <displayInfo x="2.36755" y="1.59375" width="1.24426" height="1.62695"
        />
        <dataItem name="BKDN_RATE" oracleDatatype="number" columnOrder="50"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Bkdn Rate">
          <dataDescriptor expression="EA_OPE02.BKDN_RATE"
           descriptiveExpression="BKDN_RATE" order="3" oracleDatatype="number"
           width="22" scale="2" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACC_RATE" oracleDatatype="number" columnOrder="51"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Acc Rate">
          <dataDescriptor expression="EA_OPE02.ACC_RATE"
           descriptiveExpression="ACC_RATE" order="4" oracleDatatype="number"
           width="22" scale="2" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="yyyymm" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="49" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm">
          <dataDescriptor expression="EA_OPE02.yyyymm"
           descriptiveExpression="YYYYMM" order="9"
           oracleDatatype="aFixedChar" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="monYYYY" datatype="vchar2" columnOrder="48" width="8"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm">
          <xmlSettings xmlTag="YYYYMM"/>
          <dataDescriptor
           expression="to_char ( to_date ( EA_OPE02.yyyymm , &apos;RRRRMM&apos; ) , &apos;MON RRRR&apos; )"
           descriptiveExpression="MONYYYY" order="8" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_BKDN" oracleDatatype="number" columnOrder="43"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Bkdn">
          <dataDescriptor expression="EA_OPE02.NO_BKDN"
           descriptiveExpression="NO_BKDN" order="1" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_MINOR" oracleDatatype="number" columnOrder="47"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Minor">
          <dataDescriptor expression="EA_OPE02.NO_MINOR"
           descriptiveExpression="NO_MINOR" order="7" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_INJURY" oracleDatatype="number" columnOrder="46"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Injury">
          <dataDescriptor expression="EA_OPE02.NO_INJURY"
           descriptiveExpression="NO_INJURY" order="6" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_FATAL" oracleDatatype="number" columnOrder="45"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Fatal">
          <dataDescriptor expression="EA_OPE02.NO_FATAL"
           descriptiveExpression="NO_FATAL" order="5" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_ACC" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Acc">
          <dataDescriptor expression="EA_OPE02.NO_ACC"
           descriptiveExpression="NO_ACC" order="2" oracleDatatype="number"
           width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_BKDN_RATE" source="cf_bkdn_rateformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Bkdn Rate"
         valueIfNull="0" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_ACC_RATE" source="cf_acc_rateformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Acc Rate"
         valueIfNull="0" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select canParse="no">
      <![CDATA[SELECT ALL EA_OPE03.YYYYMM, EA_OPE03.NO_VEH, 
EA_OPE03.NO_VEH_TOWED, 
EA_OPE03.NO_VEH-EA_OPE03.NO_VEH_TOWED NO_VEH_ASS, EA_OPE03.AVG_RESP_TIME, EA_OPE03.AVG_CLEAR_TIME, 
EA_OPE03.AVG_RESP_TIME+ EA_OPE03.AVG_CLEAR_TIME AVG_REC_TIME,

decode(EA_OPE03.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt1,0)/EA_OPE03.NO_RESP)*100,1))  as RESP_PERCENT, 
decode(EA_OPE03.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt1,0)/EA_OPE03.NO_CLEAR)*100,1))  as CLEAR_PERCENT, 
decode(EA_OPE03.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt2,0)/EA_OPE03.NO_RESP)*100,1)) as RESP_PERCENT_2, 
decode(EA_OPE03.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt2,0)/EA_OPE03.NO_CLEAR)*100,1))  as CLEAR_PERCENT_2,
decode(EA_OPE03.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt3,0)/EA_OPE03.NO_RESP)*100,1)) as RESP_PERCENT_3, 
decode(EA_OPE03.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt3,0)/EA_OPE03.NO_CLEAR)*100,1))  as CLEAR_PERCENT_3,
decode(EA_OPE03.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt4,0)/EA_OPE03.NO_RESP)*100,1)) as RESP_PERCENT_4, 
decode(EA_OPE03.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt4,0)/EA_OPE03.NO_CLEAR)*100,1))  as CLEAR_PERCENT_4,
decode(EA_OPE03.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt5,0)/EA_OPE03.NO_RESP)*100,1)) as RESP_PERCENT_5, 
decode(EA_OPE03.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt5,0)/EA_OPE03.NO_CLEAR)*100,1))  as CLEAR_PERCENT_5,

to_char(to_date(EA_OPE03.yyyymm,'RRRRMM'),'MON RRRR') MonYYYY,
EA_OPE03.yyyymm
FROM EA_OPE03 
left outer join 

(select YYYYMM, eway_name,   
count(case when resp_time <= :clearance1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as resp_cnt1,  
count(case when clear_time<=:response1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as clear_cnt1,             

count(case when resp_time <=:clearance2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as resp_cnt2,  
count(case when clear_time<=:response2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as clear_cnt2,  

count(case when resp_time <= :clearance3 and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as resp_cnt3,  
count(case when clear_time<=:response3  and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as clear_cnt3,  

count(case when resp_time <= :clearance4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as resp_cnt4,  
count(case when clear_time<=:response4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as clear_cnt4,  

count(case when resp_time <= :clearance5  and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as resp_cnt5,  
count(case when clear_time<=  :response5 and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as clear_cnt5   
  
from EA_OPE03 where  
(yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm')  
and :ReportMonth)       
AND eway_name = :CorridorName       
AND  (resp_time is not null or clear_time is not null)   
group by yyyymm, eway_name       
)  rspclr on EA_OPE03.YYYYMM = rspclr.YYYYMM and EA_OPE03.eway_name = rspclr.eway_name        

WHERE EA_OPE03.eway_name=:CorridorName      
and (EA_OPE03.yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm')  
and :ReportMonth)  
and EA_OPE03.no_veh is not null and (EA_OPE03.resp_time is null and EA_OPE03.clear_time is null)    
order by EA_OPE03.yyyymm asc]]>
      </select>
      <displayInfo x="4.43750" y="1.07288" width="0.69995" height="0.19995"/>
      <group name="G_4">
        <displayInfo x="3.99353" y="1.55408" width="1.60876" height="1.62695"
        />
        <dataItem name="RESP_PERCENT_2" oracleDatatype="number"
         columnOrder="65" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 2">
          <dataDescriptor expression="RESP_PERCENT_2"
           descriptiveExpression="RESP_PERCENT_2" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_2" oracleDatatype="number"
         columnOrder="66" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent 2">
          <dataDescriptor expression="CLEAR_PERCENT_2"
           descriptiveExpression="CLEAR_PERCENT_2" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_3" oracleDatatype="number"
         columnOrder="67" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 3">
          <dataDescriptor expression="RESP_PERCENT_3"
           descriptiveExpression="RESP_PERCENT_3" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_3" oracleDatatype="number"
         columnOrder="68" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent 3">
          <dataDescriptor expression="CLEAR_PERCENT_3"
           descriptiveExpression="CLEAR_PERCENT_3" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_4" oracleDatatype="number"
         columnOrder="69" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 4">
          <dataDescriptor expression="RESP_PERCENT_4"
           descriptiveExpression="RESP_PERCENT_4" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_4" oracleDatatype="number"
         columnOrder="70" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent 4">
          <dataDescriptor expression="CLEAR_PERCENT_4"
           descriptiveExpression="CLEAR_PERCENT_4" order="15"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_5" oracleDatatype="number"
         columnOrder="71" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 5">
          <dataDescriptor expression="RESP_PERCENT_5"
           descriptiveExpression="RESP_PERCENT_5" order="16"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_5" oracleDatatype="number"
         columnOrder="72" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent 5">
          <dataDescriptor expression="CLEAR_PERCENT_5"
           descriptiveExpression="CLEAR_PERCENT_5" order="17"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="YYYYMM9" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="64" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm9">
          <dataDescriptor expression="YYYYMM" descriptiveExpression="YYYYMM"
           order="1" oracleDatatype="aFixedChar" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MonYYYY2" datatype="vchar2" columnOrder="62" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm3">
          <xmlSettings xmlTag="YYYYMM3"/>
          <dataDescriptor expression="MONYYYY" descriptiveExpression="MONYYYY"
           order="18" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT" oracleDatatype="number" columnOrder="60"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Resp Percent">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT" oracleDatatype="number"
         columnOrder="61" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH" oracleDatatype="number" columnOrder="55"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh">
          <dataDescriptor expression="NO_VEH" descriptiveExpression="NO_VEH"
           order="2" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED" oracleDatatype="number" columnOrder="56"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh Towed">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="3"
           oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_ASS1" oracleDatatype="number" columnOrder="63"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh Ass1">
          <dataDescriptor expression="NO_VEH_ASS"
           descriptiveExpression="NO_VEH_ASS" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME" oracleDatatype="number"
         columnOrder="58" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="5"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME" oracleDatatype="number"
         columnOrder="59" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="6"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_REC_TIME" oracleDatatype="number" columnOrder="57"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh Ass">
          <xmlSettings xmlTag="NO_VEH_ASS"/>
          <dataDescriptor expression="AVG_REC_TIME"
           descriptiveExpression="AVG_REC_TIME" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="YYYYMM2" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="54" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm2">
          <dataDescriptor expression="YYYYMM" descriptiveExpression="YYYYMM"
           order="19" oracleDatatype="aFixedChar" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select canParse="no">
      <![CDATA[SELECT ALL EA_OPE04.NO_VEH, EA_OPE04.NO_VEH NO_VEH_TOWED,
EA_OPE04.AVG_RESP_TIME, EA_OPE04.AVG_CLEAR_TIME, 
EA_OPE04.AVG_RESP_TIME+ EA_OPE04.AVG_CLEAR_TIME AVG_REC_TIME,  

decode(EA_OPE04.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt1,0)/EA_OPE04.NO_RESP)*100,1))  as RESP_PERCENT_5_1, 
decode(EA_OPE04.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt1,0)/EA_OPE04.NO_CLEAR)*100,1)) as CLEAR_PERCENT_5_1, 
decode(EA_OPE04.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt2,0)/EA_OPE04.NO_RESP)*100,1)) as RESP_PERCENT_5_2, 
decode(EA_OPE04.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt2,0)/EA_OPE04.NO_CLEAR)*100,1))  as CLEAR_PERCENT_5_2,
decode(EA_OPE04.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt3,0)/EA_OPE04.NO_RESP)*100,1)) as RESP_PERCENT_5_3, 
decode(EA_OPE04.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt3,0)/EA_OPE04.NO_CLEAR)*100,1))  as CLEAR_PERCENT_5_3,
decode(EA_OPE04.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt4,0)/EA_OPE04.NO_RESP)*100,1)) as RESP_PERCENT_5_4, 
decode(EA_OPE04.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt4,0)/EA_OPE04.NO_CLEAR)*100,1))  as CLEAR_PERCENT_5_4,
decode(EA_OPE04.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt5,0)/EA_OPE04.NO_RESP)*100,1)) as RESP_PERCENT_5_5, 
decode(EA_OPE04.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt5,0)/EA_OPE04.NO_CLEAR)*100,1))  as CLEAR_PERCENT_5_5,

to_char(to_date(EA_OPE04.yyyymm,'RRRRMM'),'MON RRRR') MonYYYY,
EA_OPE04.yyyymm     
FROM EA_OPE04 

left outer join 

(select YYYYMM, eway_name, 
count(case when resp_time <= :clearance1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as resp_cnt1,  
count(case when clear_time<=:response1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as clear_cnt1,             

count(case when resp_time <=:clearance2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as resp_cnt2,  
count(case when clear_time<=:response2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as clear_cnt2,  

count(case when resp_time <= :clearance3 and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as resp_cnt3,  
count(case when clear_time<=:response3  and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as clear_cnt3,  

count(case when resp_time <= :clearance4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as resp_cnt4,  
count(case when clear_time<=:response4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as clear_cnt4,  

count(case when resp_time <= :clearance5  and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as resp_cnt5,  
count(case when clear_time<=  :response5 and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as clear_cnt5   
  
from EA_OPE04 where  
(yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm')  
and :ReportMonth)       
AND eway_name = :CorridorName      
AND  (resp_time is not null or clear_time is not null)   
group by yyyymm, eway_name        
)  rspclr on EA_OPE04.YYYYMM = rspclr.YYYYMM and EA_OPE04.eway_name = rspclr.eway_name      

WHERE EA_OPE04.eway_name=:CorridorName     
and (EA_OPE04.yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm')
and :ReportMonth)    
and EA_OPE04.no_veh is not null and (EA_OPE04.resp_time is null and EA_OPE04.clear_time is null)   
order by EA_OPE04.yyyymm asc ]]>
      </select>
      <displayInfo x="6.34375" y="1.11462" width="0.69995" height="0.19995"/>
      <group name="G_5">
        <displayInfo x="5.86853" y="1.54370" width="1.67126" height="1.62695"
        />
        <dataItem name="RESP_PERCENT_5_2" oracleDatatype="number"
         columnOrder="82" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 5 2">
          <dataDescriptor expression="RESP_PERCENT_5_2"
           descriptiveExpression="RESP_PERCENT_5_2" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_5_2" oracleDatatype="number"
         columnOrder="83" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 5 2">
          <dataDescriptor expression="CLEAR_PERCENT_5_2"
           descriptiveExpression="CLEAR_PERCENT_5_2" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_5_3" oracleDatatype="number"
         columnOrder="84" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 5 3">
          <dataDescriptor expression="RESP_PERCENT_5_3"
           descriptiveExpression="RESP_PERCENT_5_3" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_5_3" oracleDatatype="number"
         columnOrder="85" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 5 3">
          <dataDescriptor expression="CLEAR_PERCENT_5_3"
           descriptiveExpression="CLEAR_PERCENT_5_3" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_5_4" oracleDatatype="number"
         columnOrder="86" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 5 4">
          <dataDescriptor expression="RESP_PERCENT_5_4"
           descriptiveExpression="RESP_PERCENT_5_4" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_5_4" oracleDatatype="number"
         columnOrder="87" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 5 4">
          <dataDescriptor expression="CLEAR_PERCENT_5_4"
           descriptiveExpression="CLEAR_PERCENT_5_4" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_5_5" oracleDatatype="number"
         columnOrder="88" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 5 5">
          <dataDescriptor expression="RESP_PERCENT_5_5"
           descriptiveExpression="RESP_PERCENT_5_5" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_5_5" oracleDatatype="number"
         columnOrder="89" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 5 5">
          <dataDescriptor expression="CLEAR_PERCENT_5_5"
           descriptiveExpression="CLEAR_PERCENT_5_5" order="15"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="yyyymm3" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="81" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm3">
          <dataDescriptor expression="YYYYMM" descriptiveExpression="YYYYMM"
           order="17" oracleDatatype="aFixedChar" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MonYYYY3" datatype="vchar2" columnOrder="78" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm4">
          <xmlSettings xmlTag="YYYYMM4"/>
          <dataDescriptor expression="MONYYYY" descriptiveExpression="MONYYYY"
           order="16" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH1" oracleDatatype="number" columnOrder="73"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh1">
          <dataDescriptor expression="NO_VEH" descriptiveExpression="NO_VEH"
           order="1" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED1" oracleDatatype="number"
         columnOrder="80" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed1">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="2"
           oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME1" oracleDatatype="number"
         columnOrder="74" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time1">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="3"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME1" oracleDatatype="number"
         columnOrder="75" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time1">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="4"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_REC_TIME1" oracleDatatype="number"
         columnOrder="79" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Recv Time">
          <xmlSettings xmlTag="AVG_RECV_TIME"/>
          <dataDescriptor expression="AVG_REC_TIME"
           descriptiveExpression="AVG_REC_TIME" order="5"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_5_1" oracleDatatype="number"
         columnOrder="76" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent1">
          <xmlSettings xmlTag="RESP_PERCENT1"/>
          <dataDescriptor expression="RESP_PERCENT_5_1"
           descriptiveExpression="RESP_PERCENT_5_1" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_5_1" oracleDatatype="number"
         columnOrder="77" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent1">
          <xmlSettings xmlTag="CLEAR_PERCENT1"/>
          <dataDescriptor expression="CLEAR_PERCENT_5_1"
           descriptiveExpression="CLEAR_PERCENT_5_1" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_6">
      <select canParse="no">
      <![CDATA[SELECT ALL EA_OPE05.NO_VEH,
EA_OPE05.NO_VEH_TOWED, 
EA_OPE05.NO_VEH-EA_OPE05.NO_VEH_TOWED NO_VEH_ASS,
EA_OPE05.AVG_RESP_TIME, EA_OPE05.AVG_CLEAR_TIME, 
EA_OPE05.AVG_RESP_TIME+ EA_OPE05.AVG_CLEAR_TIME avg_rec_time, 

decode(EA_OPE05.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt1,0)/EA_OPE05.NO_RESP)*100,1))  as RESP_PERCENT_6_1, 
decode(EA_OPE05.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt1,0)/EA_OPE05.NO_CLEAR)*100,1))  as CLEAR_PERCENT_6_1, 
decode(EA_OPE05.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt2,0)/EA_OPE05.NO_RESP)*100,1)) as RESP_PERCENT_6_2, 
decode(EA_OPE05.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt2,0)/EA_OPE05.NO_CLEAR)*100,1))  as CLEAR_PERCENT_6_2,
decode(EA_OPE05.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt3,0)/EA_OPE05.NO_RESP)*100,1)) as RESP_PERCENT_6_3, 
decode(EA_OPE05.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt3,0)/EA_OPE05.NO_CLEAR)*100,1))  as CLEAR_PERCENT_6_3,
decode(EA_OPE05.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt4,0)/EA_OPE05.NO_RESP)*100,1)) as RESP_PERCENT_6_4, 
decode(EA_OPE05.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt4,0)/EA_OPE05.NO_CLEAR)*100,1))  as CLEAR_PERCENT_6_4,
decode(EA_OPE05.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt5,0)/EA_OPE05.NO_RESP)*100,1)) as RESP_PERCENT_6_5, 
decode(EA_OPE05.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt5,0)/EA_OPE05.NO_CLEAR)*100,1))  as CLEAR_PERCENT_6_5,

to_char(to_date(EA_OPE05.yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
EA_OPE05.yyyymm 
   
FROM EA_OPE05 

left outer join 

(select YYYYMM, eway_name,    
count(case when resp_time <= :clearance1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as resp_cnt1,  
count(case when clear_time<=:response1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as clear_cnt1,             

count(case when resp_time <=:clearance2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as resp_cnt2,  
count(case when clear_time<=:response2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as clear_cnt2,  

count(case when resp_time <= :clearance3 and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as resp_cnt3,  
count(case when clear_time<=:response3  and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as clear_cnt3,  

count(case when resp_time <= :clearance4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as resp_cnt4,  
count(case when clear_time<=:response4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as clear_cnt4,  

count(case when resp_time <= :clearance5  and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as resp_cnt5,  
count(case when clear_time<=  :response5 and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as clear_cnt5   
  
from EA_OPE05 where  
(yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm')  
and :ReportMonth)       
AND eway_name = :CorridorName      
AND  (resp_time is not null or clear_time is not null)   
group by yyyymm, eway_name     
)  rspclr on EA_OPE05.YYYYMM = rspclr.YYYYMM and EA_OPE05.eway_name = rspclr.eway_name       

WHERE EA_OPE05.eway_name=:CorridorName        
and (EA_OPE05.yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm')
and :ReportMonth)   
and EA_OPE05.no_veh is not null and (EA_OPE05.resp_time is null and EA_OPE05.clear_time is null)     
order by EA_OPE05.yyyymm asc  ]]>
      </select>
      <displayInfo x="0.72913" y="3.76050" width="0.69995" height="0.19995"/>
      <group name="G_6">
        <displayInfo x="0.20190" y="4.35413" width="1.67126" height="1.96875"
        />
        <dataItem name="RESP_PERCENT_6_2" oracleDatatype="number"
         columnOrder="100" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 5 7"
          >
          <xmlSettings xmlTag="RESP_PERCENT_5_7"/>
          <dataDescriptor expression="RESP_PERCENT_6_2"
           descriptiveExpression="RESP_PERCENT_6_2" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_6_2" oracleDatatype="number"
         columnOrder="101" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 5 7">
          <xmlSettings xmlTag="CLEAR_PERCENT_5_7"/>
          <dataDescriptor expression="CLEAR_PERCENT_6_2"
           descriptiveExpression="CLEAR_PERCENT_6_2" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_6_3" oracleDatatype="number"
         columnOrder="102" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 5 8"
          >
          <xmlSettings xmlTag="RESP_PERCENT_5_8"/>
          <dataDescriptor expression="RESP_PERCENT_6_3"
           descriptiveExpression="RESP_PERCENT_6_3" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_6_3" oracleDatatype="number"
         columnOrder="103" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 5 8">
          <xmlSettings xmlTag="CLEAR_PERCENT_5_8"/>
          <dataDescriptor expression="CLEAR_PERCENT_6_3"
           descriptiveExpression="CLEAR_PERCENT_6_3" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_6_4" oracleDatatype="number"
         columnOrder="104" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 5 9"
          >
          <xmlSettings xmlTag="RESP_PERCENT_5_9"/>
          <dataDescriptor expression="RESP_PERCENT_6_4"
           descriptiveExpression="RESP_PERCENT_6_4" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_6_4" oracleDatatype="number"
         columnOrder="105" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 5 9">
          <xmlSettings xmlTag="CLEAR_PERCENT_5_9"/>
          <dataDescriptor expression="CLEAR_PERCENT_6_4"
           descriptiveExpression="CLEAR_PERCENT_6_4" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_6_5" oracleDatatype="number"
         columnOrder="106" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Resp Percent 5 10">
          <xmlSettings xmlTag="RESP_PERCENT_5_10"/>
          <dataDescriptor expression="RESP_PERCENT_6_5"
           descriptiveExpression="RESP_PERCENT_6_5" order="15"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_6_5" oracleDatatype="number"
         columnOrder="107" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 5 10">
          <xmlSettings xmlTag="CLEAR_PERCENT_5_10"/>
          <dataDescriptor expression="CLEAR_PERCENT_6_5"
           descriptiveExpression="CLEAR_PERCENT_6_5" order="16"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="yyyymm4" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="99" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm4">
          <dataDescriptor expression="YYYYMM" descriptiveExpression="YYYYMM"
           order="18" oracleDatatype="aFixedChar" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="monYYYY4" datatype="vchar2" columnOrder="98" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm5">
          <xmlSettings xmlTag="YYYYMM5"/>
          <dataDescriptor expression="MONYYYY" descriptiveExpression="MONYYYY"
           order="17" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH2" oracleDatatype="number" columnOrder="90"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh2">
          <dataDescriptor expression="NO_VEH" descriptiveExpression="NO_VEH"
           order="1" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED2" oracleDatatype="number"
         columnOrder="91" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed2">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="2"
           oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_ASS" oracleDatatype="number" columnOrder="92"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh Ass">
          <dataDescriptor expression="NO_VEH_ASS"
           descriptiveExpression="NO_VEH_ASS" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME2" oracleDatatype="number"
         columnOrder="93" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time2">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="4"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME2" oracleDatatype="number"
         columnOrder="94" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time2">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="5"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avg_rec_time2" oracleDatatype="number"
         columnOrder="95" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Rec Time2">
          <dataDescriptor expression="AVG_REC_TIME"
           descriptiveExpression="AVG_REC_TIME" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_6_1" oracleDatatype="number"
         columnOrder="96" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent2">
          <xmlSettings xmlTag="RESP_PERCENT2"/>
          <dataDescriptor expression="RESP_PERCENT_6_1"
           descriptiveExpression="RESP_PERCENT_6_1" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_6_1" oracleDatatype="number"
         columnOrder="97" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent2">
          <xmlSettings xmlTag="CLEAR_PERCENT2"/>
          <dataDescriptor expression="CLEAR_PERCENT_6_1"
           descriptiveExpression="CLEAR_PERCENT_6_1" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_7">
      <select canParse="no">
      <![CDATA[SELECT ALL 
EA_OPE06.NO_VEH NO_VEH3, EA_OPE06.NO_VEH NO_VEH_TOWED,  
EA_OPE06.AVG_RESP_TIME, EA_OPE06.AVG_CLEAR_TIME, 
EA_OPE06.AVG_RESP_TIME+ EA_OPE06.AVG_CLEAR_TIME AVG_REC_TIME, 

decode(EA_OPE06.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt1,0)/EA_OPE06.NO_RESP)*100,1))  as RESP_PERCENT_7_1, 
decode(EA_OPE06.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt1,0)/EA_OPE06.NO_CLEAR)*100,1))  as CLEAR_PERCENT_7_1, 
decode(EA_OPE06.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt2,0)/EA_OPE06.NO_RESP)*100,1)) as RESP_PERCENT_7_2, 
decode(EA_OPE06.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt2,0)/EA_OPE06.NO_CLEAR)*100,1))  as CLEAR_PERCENT_7_2,
decode(EA_OPE06.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt3,0)/EA_OPE06.NO_RESP)*100,1)) as RESP_PERCENT_7_3, 
decode(EA_OPE06.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt3,0)/EA_OPE06.NO_CLEAR)*100,1))  as CLEAR_PERCENT_7_3,
decode(EA_OPE06.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt4,0)/EA_OPE06.NO_RESP)*100,1)) as RESP_PERCENT_7_4, 
decode(EA_OPE06.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt4,0)/EA_OPE06.NO_CLEAR)*100,1))  as CLEAR_PERCENT_7_4,
decode(EA_OPE06.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt5,0)/EA_OPE06.NO_RESP)*100,1)) as RESP_PERCENT_7_5, 
decode(EA_OPE06.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt5,0)/EA_OPE06.NO_CLEAR)*100,1))  as CLEAR_PERCENT_7_5,

to_char(to_date(EA_OPE06.yyyymm,'RRRRMM'),'MON RRRR') MonYYYY, 
EA_OPE06.yyyymm 

FROM EA_OPE06  
 
left outer join 

(select YYYYMM, eway_name,    
count(case when resp_time <= :clearance1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as resp_cnt1,  
count(case when clear_time<=:response1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as clear_cnt1,             

count(case when resp_time <=:clearance2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as resp_cnt2,  
count(case when clear_time<=:response2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as clear_cnt2,  

count(case when resp_time <= :clearance3 and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as resp_cnt3,  
count(case when clear_time<=:response3  and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as clear_cnt3,  

count(case when resp_time <= :clearance4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as resp_cnt4,  
count(case when clear_time<=:response4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as clear_cnt4,  

count(case when resp_time <= :clearance5  and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as resp_cnt5,  
count(case when clear_time<=  :response5 and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as clear_cnt5   
  
from EA_OPE06 where  
(yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm')  
and :ReportMonth)       
AND eway_name = :CorridorName   
AND  (resp_time is not null or clear_time is not null)   
group by yyyymm, eway_name        
)  rspclr on EA_OPE06.YYYYMM = rspclr.YYYYMM and EA_OPE06.eway_name = rspclr.eway_name      

WHERE EA_OPE06.eway_name=:CorridorName        
and (EA_OPE06.yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm')
and :ReportMonth)    
and EA_OPE06.no_veh is not null and (EA_OPE06.resp_time is null and EA_OPE06.clear_time is null)    
order by EA_OPE06.yyyymm asc]]>
      </select>
      <displayInfo x="2.77087" y="3.75000" width="0.69995" height="0.19995"/>
      <group name="G_7">
        <displayInfo x="2.30615" y="4.29370" width="1.83960" height="1.96875"
        />
        <dataItem name="RESP_PERCENT_7_2" oracleDatatype="number"
         columnOrder="117" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 7 2">
          <dataDescriptor expression="RESP_PERCENT_7_2"
           descriptiveExpression="RESP_PERCENT_7_2" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_7_2" oracleDatatype="number"
         columnOrder="118" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 7 2">
          <dataDescriptor expression="CLEAR_PERCENT_7_2"
           descriptiveExpression="CLEAR_PERCENT_7_2" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_7_3" oracleDatatype="number"
         columnOrder="119" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 7 3">
          <dataDescriptor expression="RESP_PERCENT_7_3"
           descriptiveExpression="RESP_PERCENT_7_3" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_7_3" oracleDatatype="number"
         columnOrder="120" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 7 3">
          <dataDescriptor expression="CLEAR_PERCENT_7_3"
           descriptiveExpression="CLEAR_PERCENT_7_3" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_7_4" oracleDatatype="number"
         columnOrder="121" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 7 4">
          <dataDescriptor expression="RESP_PERCENT_7_4"
           descriptiveExpression="RESP_PERCENT_7_4" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_7_4" oracleDatatype="number"
         columnOrder="122" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 7 4">
          <dataDescriptor expression="CLEAR_PERCENT_7_4"
           descriptiveExpression="CLEAR_PERCENT_7_4" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_7_5" oracleDatatype="number"
         columnOrder="123" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 7 5">
          <dataDescriptor expression="RESP_PERCENT_7_5"
           descriptiveExpression="RESP_PERCENT_7_5" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_7_5" oracleDatatype="number"
         columnOrder="124" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 7 5">
          <dataDescriptor expression="CLEAR_PERCENT_7_5"
           descriptiveExpression="CLEAR_PERCENT_7_5" order="15"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="yyyymm5" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="116" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm5">
          <dataDescriptor expression="YYYYMM" descriptiveExpression="YYYYMM"
           order="17" oracleDatatype="aFixedChar" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MonYYYY5" datatype="vchar2" columnOrder="113"
         width="8" defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm7">
          <xmlSettings xmlTag="YYYYMM7"/>
          <dataDescriptor expression="MONYYYY" descriptiveExpression="MONYYYY"
           order="16" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH3" oracleDatatype="number" columnOrder="114"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh4">
          <xmlSettings xmlTag="NO_VEH4"/>
          <dataDescriptor expression="NO_VEH3" descriptiveExpression="NO_VEH3"
           order="1" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED3" oracleDatatype="number"
         columnOrder="108" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh3">
          <xmlSettings xmlTag="NO_VEH3"/>
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="2"
           oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME3" oracleDatatype="number"
         columnOrder="109" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time3">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="3"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME3" oracleDatatype="number"
         columnOrder="110" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time3">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="4"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_REC_TIME3" oracleDatatype="number"
         columnOrder="115" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Rec Time3">
          <dataDescriptor expression="AVG_REC_TIME"
           descriptiveExpression="AVG_REC_TIME" order="5"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_7_1" oracleDatatype="number"
         columnOrder="111" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent3">
          <xmlSettings xmlTag="RESP_PERCENT3"/>
          <dataDescriptor expression="RESP_PERCENT_7_1"
           descriptiveExpression="RESP_PERCENT_7_1" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_7_1" oracleDatatype="number"
         columnOrder="112" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent3">
          <xmlSettings xmlTag="CLEAR_PERCENT3"/>
          <dataDescriptor expression="CLEAR_PERCENT_7_1"
           descriptiveExpression="CLEAR_PERCENT_7_1" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_8">
      <select canParse="no">
      <![CDATA[SELECT ALL EA_OPE07.NO_VEH,
EA_OPE07.NO_VEH_TOWED, 
EA_OPE07.NO_VEH-EA_OPE07.NO_VEH_TOWED NO_VEH_ASS,
EA_OPE07.AVG_RESP_TIME, EA_OPE07.AVG_CLEAR_TIME, 
EA_OPE07.AVG_RESP_TIME+ EA_OPE07.AVG_CLEAR_TIME avg_rec_time, 

decode(EA_OPE07.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt1,0)/EA_OPE07.NO_RESP)*100,1))  as RESP_PERCENT_8_1, 
decode(EA_OPE07.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt1,0)/EA_OPE07.NO_CLEAR)*100,1))  as CLEAR_PERCENT_8_1, 
decode(EA_OPE07.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt2,0)/EA_OPE07.NO_RESP)*100,1)) as RESP_PERCENT_8_2, 
decode(EA_OPE07.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt2,0)/EA_OPE07.NO_CLEAR)*100,1))  as CLEAR_PERCENT_8_2,
decode(EA_OPE07.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt3,0)/EA_OPE07.NO_RESP)*100,1)) as RESP_PERCENT_8_3, 
decode(EA_OPE07.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt3,0)/EA_OPE07.NO_CLEAR)*100,1))  as CLEAR_PERCENT_8_3,
decode(EA_OPE07.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt4,0)/EA_OPE07.NO_RESP)*100,1)) as RESP_PERCENT_8_4, 
decode(EA_OPE07.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt4,0)/EA_OPE07.NO_CLEAR)*100,1))  as CLEAR_PERCENT_8_4,
decode(EA_OPE07.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt5,0)/EA_OPE07.NO_RESP)*100,1)) as RESP_PERCENT_8_5, 
decode(EA_OPE07.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt5,0)/EA_OPE07.NO_CLEAR)*100,1))  as CLEAR_PERCENT_8_5,

to_char(to_date(EA_OPE07.yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
EA_OPE07.yyyymm  

FROM EA_OPE07  

left outer join 

(select YYYYMM, eway_name,    
count(case when resp_time <= :clearance1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as resp_cnt1,  
count(case when clear_time<=:response1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as clear_cnt1,             

count(case when resp_time <=:clearance2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as resp_cnt2,  
count(case when clear_time<=:response2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as clear_cnt2,  

count(case when resp_time <= :clearance3 and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as resp_cnt3,  
count(case when clear_time<=:response3  and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as clear_cnt3,  

count(case when resp_time <= :clearance4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as resp_cnt4,  
count(case when clear_time<=:response4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as clear_cnt4,  

count(case when resp_time <= :clearance5  and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as resp_cnt5,  
count(case when clear_time<=  :response5 and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as clear_cnt5    
  
from EA_OPE07 where  
(yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm')  
and :ReportMonth)       
AND eway_name = :CorridorName          
AND  (resp_time is not null or clear_time is not null)   
group by yyyymm, eway_name        
)  rspclr on EA_OPE07.YYYYMM = rspclr.YYYYMM and EA_OPE07.eway_name = rspclr.eway_name           

WHERE EA_OPE07.eway_name=:CorridorName       
and (EA_OPE07.yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm') 
and :ReportMonth)    
and EA_OPE07.no_veh is not null and (EA_OPE07.resp_time is null and EA_OPE07.clear_time is null)    
order by EA_OPE07.yyyymm asc]]>
      </select>
      <displayInfo x="5.09387" y="3.70837" width="0.69995" height="0.19995"/>
      <group name="G_8">
        <displayInfo x="4.60815" y="4.22070" width="1.67126" height="1.96875"
        />
        <dataItem name="RESP_PERCENT_8_2" oracleDatatype="number"
         columnOrder="135" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 8 2">
          <dataDescriptor expression="RESP_PERCENT_8_2"
           descriptiveExpression="RESP_PERCENT_8_2" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_8_2" oracleDatatype="number"
         columnOrder="136" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 8 2">
          <dataDescriptor expression="CLEAR_PERCENT_8_2"
           descriptiveExpression="CLEAR_PERCENT_8_2" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_8_3" oracleDatatype="number"
         columnOrder="137" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 8 3">
          <dataDescriptor expression="RESP_PERCENT_8_3"
           descriptiveExpression="RESP_PERCENT_8_3" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_8_3" oracleDatatype="number"
         columnOrder="138" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 8 3">
          <dataDescriptor expression="CLEAR_PERCENT_8_3"
           descriptiveExpression="CLEAR_PERCENT_8_3" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_8_4" oracleDatatype="number"
         columnOrder="139" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 8 4">
          <dataDescriptor expression="RESP_PERCENT_8_4"
           descriptiveExpression="RESP_PERCENT_8_4" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_8_4" oracleDatatype="number"
         columnOrder="140" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 8 4">
          <dataDescriptor expression="CLEAR_PERCENT_8_4"
           descriptiveExpression="CLEAR_PERCENT_8_4" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_8_5" oracleDatatype="number"
         columnOrder="141" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 8 5">
          <dataDescriptor expression="RESP_PERCENT_8_5"
           descriptiveExpression="RESP_PERCENT_8_5" order="15"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_8_5" oracleDatatype="number"
         columnOrder="142" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 8 5">
          <dataDescriptor expression="CLEAR_PERCENT_8_5"
           descriptiveExpression="CLEAR_PERCENT_8_5" order="16"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="yyyymm6" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="134" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm6">
          <dataDescriptor expression="YYYYMM" descriptiveExpression="YYYYMM"
           order="18" oracleDatatype="aFixedChar" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="monYYYY6" datatype="vchar2" columnOrder="133"
         width="8" defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm6">
          <xmlSettings xmlTag="YYYYMM6"/>
          <dataDescriptor expression="MONYYYY" descriptiveExpression="MONYYYY"
           order="17" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH4" oracleDatatype="number" columnOrder="125"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh4">
          <dataDescriptor expression="NO_VEH" descriptiveExpression="NO_VEH"
           order="1" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED4" oracleDatatype="number"
         columnOrder="126" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed4">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="2"
           oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_ASS2" oracleDatatype="number" columnOrder="127"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh Ass2">
          <dataDescriptor expression="NO_VEH_ASS"
           descriptiveExpression="NO_VEH_ASS" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME4" oracleDatatype="number"
         columnOrder="128" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time4">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="4"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME4" oracleDatatype="number"
         columnOrder="129" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time4">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="5"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avg_rec_time4" oracleDatatype="number"
         columnOrder="130" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Rec Time4">
          <dataDescriptor expression="AVG_REC_TIME"
           descriptiveExpression="AVG_REC_TIME" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_8_1" oracleDatatype="number"
         columnOrder="131" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent4">
          <xmlSettings xmlTag="RESP_PERCENT4"/>
          <dataDescriptor expression="RESP_PERCENT_8_1"
           descriptiveExpression="RESP_PERCENT_8_1" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_8_1" oracleDatatype="number"
         columnOrder="132" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent4">
          <xmlSettings xmlTag="CLEAR_PERCENT4"/>
          <dataDescriptor expression="CLEAR_PERCENT_8_1"
           descriptiveExpression="CLEAR_PERCENT_8_1" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_9">
      <select canParse="no">
      <![CDATA[SELECT ALL EA_OPE08.NO_VEH,
EA_OPE08.NO_VEH NO_VEH_TOWED, 
EA_OPE08.AVG_RESP_TIME, EA_OPE08.AVG_CLEAR_TIME, 
EA_OPE08.AVG_RESP_TIME+ EA_OPE08.AVG_CLEAR_TIME avg_rec_time, 

decode(EA_OPE08.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt1,0)/EA_OPE08.NO_RESP)*100,1))  as RESP_PERCENT_9_1, 
decode(EA_OPE08.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt1,0)/EA_OPE08.NO_CLEAR)*100,1))  as CLEAR_PERCENT_9_1, 
decode(EA_OPE08.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt2,0)/EA_OPE08.NO_RESP)*100,1)) as RESP_PERCENT_9_2, 
decode(EA_OPE08.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt2,0)/EA_OPE08.NO_CLEAR)*100,1))  as CLEAR_PERCENT_9_2,
decode(EA_OPE08.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt3,0)/EA_OPE08.NO_RESP)*100,1)) as RESP_PERCENT_9_3, 
decode(EA_OPE08.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt3,0)/EA_OPE08.NO_CLEAR)*100,1))  as CLEAR_PERCENT_9_3,
decode(EA_OPE08.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt4,0)/EA_OPE08.NO_RESP)*100,1)) as RESP_PERCENT_9_4, 
decode(EA_OPE08.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt4,0)/EA_OPE08.NO_CLEAR)*100,1))  as CLEAR_PERCENT_9_4,
decode(EA_OPE08.NO_RESP, 0, 0,round((nvl(rspclr.resp_cnt5,0)/EA_OPE08.NO_RESP)*100,1)) as RESP_PERCENT_9_5, 
decode(EA_OPE08.NO_CLEAR, 0, 0,round((nvl(rspclr.clear_cnt5,0)/EA_OPE08.NO_CLEAR)*100,1))  as CLEAR_PERCENT_9_5,

to_char(to_date(EA_OPE08.yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
EA_OPE08.yyyymm  

FROM EA_OPE08   

left outer join  

(select YYYYMM, eway_name,        
count(case when resp_time <= :clearance1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as resp_cnt1,  
count(case when clear_time<=:response1 and (dn_point >= :startpoint1 and dn_point <= :endpoint1) then 1 else null end)  as clear_cnt1,             

count(case when resp_time <=:clearance2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as resp_cnt2,  
count(case when clear_time<=:response2 and (dn_point > :startpoint2 and dn_point <= :endpoint2) then 1 else null end)  as clear_cnt2,  

count(case when resp_time <= :clearance3 and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as resp_cnt3,  
count(case when clear_time<=:response3  and (dn_point > :startpoint3 and dn_point <= :endpoint3) then 1 else null end)  as clear_cnt3,  

count(case when resp_time <= :clearance4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as resp_cnt4,  
count(case when clear_time<=:response4 and (dn_point > :startpoint4 and dn_point <= :endpoint4) then 1 else null end)  as clear_cnt4,  

count(case when resp_time <= :clearance5  and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as resp_cnt5,  
count(case when clear_time<=  :response5 and (dn_point > :startpoint5 and dn_point <= :endpoint5) then 1 else null end)  as clear_cnt5   
  
from EA_OPE08 where  
(yyyymm between 
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm')  
and :ReportMonth)       
AND eway_name = :CorridorName         
AND  (resp_time is not null or clear_time is not null)   
group by yyyymm, eway_name         
)  rspclr on EA_OPE08.YYYYMM = rspclr.YYYYMM and EA_OPE08.eway_name = rspclr.eway_name        

WHERE EA_OPE08.eway_name=:CorridorName  
and (EA_OPE08.yyyymm between  
to_char(add_months(to_date(:ReportMonth,'yyyymm'),-2),'yyyymm') 
and :ReportMonth)    
and EA_OPE08.no_veh is not null and (EA_OPE08.resp_time is null and EA_OPE08.clear_time is null)     
order by EA_OPE08.yyyymm asc]]>
      </select>
      <displayInfo x="7.19775" y="3.67712" width="0.69995" height="0.19995"/>
      <group name="G_9">
        <displayInfo x="6.71228" y="4.26233" width="1.67126" height="1.96875"
        />
        <dataItem name="RESP_PERCENT_9_2" oracleDatatype="number"
         columnOrder="152" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 9 2">
          <dataDescriptor expression="RESP_PERCENT_9_2"
           descriptiveExpression="RESP_PERCENT_9_2" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_9_2" oracleDatatype="number"
         columnOrder="153" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 9 2">
          <dataDescriptor expression="CLEAR_PERCENT_9_2"
           descriptiveExpression="CLEAR_PERCENT_9_2" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_9_3" oracleDatatype="number"
         columnOrder="154" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 9 3">
          <dataDescriptor expression="RESP_PERCENT_9_3"
           descriptiveExpression="RESP_PERCENT_9_3" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_9_3" oracleDatatype="number"
         columnOrder="155" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 9 3">
          <dataDescriptor expression="CLEAR_PERCENT_9_3"
           descriptiveExpression="CLEAR_PERCENT_9_3" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_9_4" oracleDatatype="number"
         columnOrder="156" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 9 4">
          <dataDescriptor expression="RESP_PERCENT_9_4"
           descriptiveExpression="RESP_PERCENT_9_4" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_9_4" oracleDatatype="number"
         columnOrder="157" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 9 4">
          <dataDescriptor expression="CLEAR_PERCENT_9_4"
           descriptiveExpression="CLEAR_PERCENT_9_4" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_9_5" oracleDatatype="number"
         columnOrder="158" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent 9 5">
          <dataDescriptor expression="RESP_PERCENT_9_5"
           descriptiveExpression="RESP_PERCENT_9_5" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_9_5" oracleDatatype="number"
         columnOrder="159" width="22" defaultWidth="80000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Percent 9 5">
          <dataDescriptor expression="CLEAR_PERCENT_9_5"
           descriptiveExpression="CLEAR_PERCENT_9_5" order="15"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="yyyymm7" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="151" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm7">
          <dataDescriptor expression="YYYYMM" descriptiveExpression="YYYYMM"
           order="17" oracleDatatype="aFixedChar" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="monYYYY7" datatype="vchar2" columnOrder="150"
         width="8" defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm8">
          <xmlSettings xmlTag="YYYYMM8"/>
          <dataDescriptor expression="MONYYYY" descriptiveExpression="MONYYYY"
           order="16" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH5" oracleDatatype="number" columnOrder="143"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh5">
          <dataDescriptor expression="NO_VEH" descriptiveExpression="NO_VEH"
           order="1" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED5" oracleDatatype="number"
         columnOrder="144" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed5">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="2"
           oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME5" oracleDatatype="number"
         columnOrder="145" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time5">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="3"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME5" oracleDatatype="number"
         columnOrder="146" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time5">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="4"
           oracleDatatype="number" width="22" scale="1" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avg_rec_time5" oracleDatatype="number"
         columnOrder="147" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Rec Time5">
          <dataDescriptor expression="AVG_REC_TIME"
           descriptiveExpression="AVG_REC_TIME" order="5"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT_9_1" oracleDatatype="number"
         columnOrder="148" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent5">
          <xmlSettings xmlTag="RESP_PERCENT5"/>
          <dataDescriptor expression="RESP_PERCENT_9_1"
           descriptiveExpression="RESP_PERCENT_9_1" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT_9_1" oracleDatatype="number"
         columnOrder="149" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent5">
          <xmlSettings xmlTag="CLEAR_PERCENT5"/>
          <dataDescriptor expression="CLEAR_PERCENT_9_1"
           descriptiveExpression="CLEAR_PERCENT_9_1" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="CS_ME" source="ME" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Me">
      <displayInfo x="0.44788" y="0.15625" width="0.79993" height="0.21875"/>
    </summary>
    <formula name="CP_ME" source="cp_meformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Me" valueIfNull="0" breakOrder="none">
      <displayInfo x="0.46875" y="0.40625" width="0.81250" height="0.20837"/>
    </formula>
    <summary name="CS_FT" source="FT" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Ft">
      <displayInfo x="1.26050" y="0.15625" width="0.79993" height="0.21875"/>
    </summary>
    <formula name="CP_FT" source="cp_ftformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Ft" valueIfNull="0" breakOrder="none">
      <displayInfo x="1.29187" y="0.41650" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_NP" source="NP" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Np">
      <displayInfo x="2.08337" y="0.15625" width="0.79993" height="0.22913"/>
    </summary>
    <formula name="CP_NP" source="cp_npformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Np" valueIfNull="0" breakOrder="none">
      <displayInfo x="2.11462" y="0.42700" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_ACC" source="ACC" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Acc">
      <displayInfo x="2.90625" y="0.14587" width="0.79993" height="0.23950"/>
    </summary>
    <formula name="CP_ACC" source="cp_accformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Acc" valueIfNull="0" breakOrder="none">
      <displayInfo x="2.93750" y="0.43750" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_UNATTEND" source="UNATTEND" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Unattend">
      <displayInfo x="3.70837" y="0.13538" width="0.85193" height="0.23962"/>
    </summary>
    <formula name="CP_UNATTEND" source="cp_unattendformula" datatype="number"
     width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Unattend" valueIfNull="0"
     breakOrder="none">
      <displayInfo x="3.78125" y="0.44788" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_OTH" source="OTH" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Oth">
      <displayInfo x="4.58325" y="0.13562" width="0.85413" height="0.23950"/>
    </summary>
    <formula name="CP_OTH" source="cp_othformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Oth" valueIfNull="0" breakOrder="none">
      <displayInfo x="4.62500" y="0.44800" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_TOTAL" source="CF_TOTAL" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Total">
      <displayInfo x="5.45825" y="0.12500" width="1.28125" height="0.26038"/>
    </summary>
    <formula name="CP_TOTAL" source="cp_totalformula" datatype="number"
     width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Total" valueIfNull="0"
     breakOrder="none">
      <displayInfo x="5.46887" y="0.44788" width="1.26025" height="0.21875"/>
    </formula>
    <formula name="CF_MONTH_EMAS" source="cf_selectedmonthformula"
     datatype="character" width="30" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="6.90625" y="0.12500" width="1.47913" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="cf_totalformula" returnType="number">
      <textSource>
      <![CDATA[function CF_TOTALFormula return Number is
begin
  if :me is 			null 			and
  	 :ft is 			null 			and
  	 :np is 			null 			and
  	 :acc is 			null 			and
  	 :unattend is null			and
  	 :oth is null						then
  	 return(null);
  else
  	 return(nvl(:me,0)+nvl(:ft,0)+nvl(:np,0)+nvl(:acc,0)
  	 +nvl(:unattend,0)+nvl(:oth,0));
  end if; 	 
end;]]>
      </textSource>
    </function>
    <function name="cf_pencentformula" returnType="number">
      <textSource>
      <![CDATA[function CF_PENCENTFormula return Number is
begin
	IF :CS_TOTAL=0 THEN
		RETURN(NULL);
	ELSE	
  	RETURN(:CF_TOTAL/:CS_TOTAL*100);
	END IF;
end;
]]>
      </textSource>
    </function>
    <function name="cp_meformula" returnType="number">
      <textSource>
      <![CDATA[function CP_MEFormula return Number is
begin
	IF :CS_TOTAL=0 THEN
		RETURN(NULL);
	ELSE	
  	RETURN(:CS_ME/:CS_TOTAL*100);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_ftformula" returnType="number">
      <textSource>
      <![CDATA[function CP_FTFormula return Number is
begin
  	IF :CS_TOTAL=0 THEN
		RETURN(NULL);
	ELSE	
  	RETURN(:CS_FT/:CS_TOTAL*100);
	END IF;

end;]]>
      </textSource>
    </function>
    <function name="cp_npformula" returnType="number">
      <textSource>
      <![CDATA[function CP_NPFormula return Number is
begin
 	IF :CS_TOTAL=0 THEN
		RETURN(NULL);
	ELSE	
  	RETURN(:CS_NP/:CS_TOTAL*100);
	END IF;

end;]]>
      </textSource>
    </function>
    <function name="cp_accformula" returnType="number">
      <textSource>
      <![CDATA[function CP_ACCFormula return Number is
begin
  IF :CS_TOTAL=0 THEN
		RETURN(NULL);
	ELSE	
  	RETURN(:CS_ACC/:CS_TOTAL*100);
	END IF;

end;]]>
      </textSource>
    </function>
    <function name="cp_unattendformula" returnType="number">
      <textSource>
      <![CDATA[function CP_UNATTENDFormula return Number is
begin
  	IF :CS_TOTAL=0 THEN
		RETURN(NULL);
	ELSE	
  	RETURN(:CS_UNATTEND/:CS_TOTAL*100);
	END IF;

end;]]>
      </textSource>
    </function>
    <function name="cp_othformula" returnType="number">
      <textSource>
      <![CDATA[function CP_OTHFormula return Number is
begin
  	IF :CS_TOTAL=0 THEN
		RETURN(NULL);
	ELSE	
  	RETURN(:CS_OTH/:CS_TOTAL*100);
	END IF;

end;]]>
      </textSource>
    </function>
    <function name="cp_totalformula" returnType="number">
      <textSource>
      <![CDATA[function CP_TOTALFormula return Number is
begin
	IF :CS_TOTAL=0 or :cs_total is null THEN
		RETURN(NULL);
	ELSE	
  	RETURN(100);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_selectedmonthformula" returnType="character">
      <textSource>
      <![CDATA[function CF_SELECTEDMONTHFormula return Char is
begin
  RETURN(to_char(to_date(:ReportMonth,'yyyymm'),'MON RRRR'));
end;]]>
      </textSource>
    </function>
    <function name="cp_bkdn_rate">
      <textSource>
      <![CDATA[
FUNCTION CP_BKDN_RATE RETURN NUMBER IS
BEGIN
    IF :NO_BKDN=0 THEN
		RETURN(NULL);
	ELSE	
  	RETURN((:NO_BKDN/1000000)*100);
	END IF;
END;
]]>
      </textSource>
    </function>
    <function name="cf_bkdn_rateformula" returnType="number">
      <textSource>
      <![CDATA[function CF_BKDN_RATEFormula return Number is
begin 
	IF :NO_BKDN <> 0 THEN 
  	RETURN((:NO_BKDN / 1000000) * 100);
	ELSE
		RETURN (0);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_acc_rateformula" returnType="number">
      <textSource>
      <![CDATA[function CF_ACC_RATEFormula return Number is
begin
  IF :NO_ACC <> 0 THEN 
  	RETURN ((:NO_ACC / 1000000) * 100);
  ELSE 
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="b_8formattrigger">
      <textSource>
      <![CDATA[function B_8FormatTrigger return boolean is
begin
  if :CorridorName in ('TUN','FCT','WVT') then 
  	return (TRUE);
  else 
  	return (FALSE);
  end if;
end;]]>
      </textSource>
    </function>
    <function name="f_26formattrigger">
      <textSource>
      <![CDATA[function F_26FormatTrigger return boolean is
begin
  if :CorridorName in ('TUN','FCT','WVT') then 
  	return (TRUE);
  else 
  	return (FALSE);
  end if;
end;]]>
      </textSource>
    </function>
    <function name="b_19formattrigger">
      <textSource>
      <![CDATA[function B_19FormatTrigger return boolean is
begin
  if :CorridorName in ('TUN','FCT','WVT') then 
  	return (TRUE);
  else 
  	return (FALSE);
  end if;
end;]]>
      </textSource>
    </function>
    <function name="f_27formattrigger">
      <textSource>
      <![CDATA[function F_27FormatTrigger return boolean is
begin
  if :CorridorName in ('TUN','FCT','WVT') then 
  	return (TRUE);
  else 
  	return (FALSE);
  end if;
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate defaultReportType="matrix" versionFlags2="0"
   minFontPoints="0" templateName=""/>
  <reportWebSettings>
  <![CDATA[]]>
  </reportWebSettings>
</report>
</rw:objects>
-->

<html xmlns:o="urn:schemas-microsoft-com:office:office"
xmlns:x="urn:schemas-microsoft-com:office:excel"
xmlns="http://www.w3.org/TR/REC-html40">

<head>
<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>
<meta name=Generator content="Microsoft Excel 10">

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

.section_heading{
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    mso-protection:unlocked visible;
    white-space:normal;
    font-weight:700;
}


.section_heading{
    text-decoration: underline;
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
            EMAS ARTERIAL OPERATIONS REPORT FOR &nbsp;&nbsp;
            <rw:field id="head_date" src="CF_MONTH_EMAS"> &Field </rw:field></td>
        </tr>

        <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="7" class=section_heading width=64 style='width:90pt'>1. BREAKDOWN DETAILS</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

    <!-- BREAKDOWN DETAILS -->

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td rowspan="2" colspan="1" class=common_weight>Type of Vehicles</td>
        <td colspan="8" class=common_weight>CAUSE OF BREAKDOWN</td>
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

        <rw:foreach id="g1_foreach" src="G_1">

            <tr height=57>
                <td height=57></td>
                <td class=section_details style="width:115px"><rw:field id="vehicle_category" src="Vehicle_Cat"> &Field </rw:field></td>
                <td class=section_details><rw:field id="me" src="ME"> &Field </rw:field></td>
                <td class=section_details><rw:field id="ft" src="FT"> &Field </rw:field></td>
                <td class=section_details><rw:field id="np" src="NP"> &Field </rw:field></td>
                <td class=section_details><rw:field id="acc" src="ACC"> &Field </rw:field></td>
                <td class=section_details><rw:field id="unattend" src="UNATTEND"> &Field </rw:field></td>
                <td class=section_details><rw:field id="oth" src="OTH"> &Field </rw:field></td>
                <td class=section_details><rw:field id="cf_total" src="CF_TOTAL"> &Field </rw:field></td>
                <td class="number_format_percent"><rw:field formatMask="NN0.0%" id="cf_pencent" src="CF_PENCENT"> &Field </rw:field></td>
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
            <rw:foreach id="g2_desc_foreach" src="G_2">
                <td class=section_details><rw:field id="monyyyy" src="monYYYY"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Breakdown Cases</td>
            <rw:foreach id="g2_bkdncase_foreach" src="G_2">
                <td class=section_details><rw:field id="no_bkdn" src="NO_BKDN"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

         <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="1" rowspan="3" class=common_weight>Number of Accident Cases</td>
            <td colspan="3" class=common_weight>i) Minor</td>
            <rw:foreach id="g2_acccase_foreach" src="G_2">
                <td class=section_details><rw:field id="no_minor" src="NO_MINOR"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="3" class=common_weight>ii) Injury</td>
            <rw:foreach id="g2_injury_foreach" src="G_2">
                <td class=section_details><rw:field id="no_injury" src="NO_INJURY"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="3" class=common_weight>iii) Fatal</td>
            <rw:foreach id="g2_fatal_foreach" src="G_2">
                <td class=section_details><rw:field id="no_fatal" src="NO_FATAL"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Total Number of Accidents</td>
            <rw:foreach id="g2_numacc_foreach" src="G_2">
                <td class=section_details><rw:field id="no_acc" src="NO_ACC"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <!-- Segment 1 -->
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td class=common_weight>Segment 1</td>
            <td class=common_weight>From (km)</td>
            <td class=common_weight><rw:field id="startpoint1" src="startpoint1"> &Field </rw:field></td>
            <td class=common_weight>To (km)</td>
            <td class=common_weight><rw:field id="endpoint1" src="endpoint1"> &Field </rw:field></td>
            <td class=common_weight>Response (mins)</td>
            <td class=common_weight><rw:field id="Response1" src="Response1"> &Field </rw:field></td>
            <td class=common_weight>Clearance (mins)</td>
            <td class=common_weight><rw:field id="Clearance1" src="Clearance1"> &Field </rw:field></td>
        </tr>

        <!-- Segment 2 -->
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td class=common_weight>Segment 2</td>
            <td class=common_weight>From (km)</td>
            <td class=common_weight><rw:field id="startpoint2" src="startpoint2"> &Field </rw:field></td>
            <td class=common_weight>To (km)</td>
            <td class=common_weight><rw:field id="endpoint2" src="endpoint2"> &Field </rw:field></td>
            <td class=common_weight>Response (mins)</td>
            <td class=common_weight><rw:field id="Response2" src="Response2"> &Field </rw:field></td>
            <td class=common_weight>Clearance (mins)</td>
            <td class=common_weight><rw:field id="Clearance2" src="Clearance2"> &Field </rw:field></td>
        </tr>

        <!-- Segment 3 -->
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td class=common_weight>Segment 3</td>
            <td class=common_weight>From (km)</td>
            <td class=common_weight><rw:field id="startpoint3" src="startpoint3"> &Field </rw:field></td>
            <td class=common_weight>To (km)</td>
            <td class=common_weight><rw:field id="endpoint3" src="endpoint3"> &Field </rw:field></td>
            <td class=common_weight>Response (mins)</td>
            <td class=common_weight><rw:field id="Response3" src="Response3"> &Field </rw:field></td>
            <td class=common_weight>Clearance (mins)</td>
            <td class=common_weight><rw:field id="Clearance3" src="Clearance3"> &Field </rw:field></td>
        </tr>

        <!-- Segment 4 -->
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td class=common_weight>Segment 4</td>
            <td class=common_weight>From (km)</td>
            <td class=common_weight><rw:field id="startpoint4" src="startpoint4"> &Field </rw:field></td>
            <td class=common_weight>To (km)</td>
            <td class=common_weight><rw:field id="endpoint4" src="endpoint4"> &Field </rw:field></td>
            <td class=common_weight>Response (mins)</td>
            <td class=common_weight><rw:field id="Response4" src="Response4"> &Field </rw:field></td>
            <td class=common_weight>Clearance (mins)</td>
            <td class=common_weight><rw:field id="Clearance4" src="Clearance4"> &Field </rw:field></td>
        </tr>

        <!-- Segment 5 -->
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td class=common_weight>Segment 5</td>
            <td class=common_weight>From (km)</td>
            <td class=common_weight><rw:field id="startpoint5" src="startpoint5"> &Field </rw:field></td>
            <td class=common_weight>To (km)</td>
            <td class=common_weight><rw:field id="endpoint5" src="endpoint5"> &Field </rw:field></td>
            <td class=common_weight>Response (mins)</td>
            <td class=common_weight><rw:field id="Response5" src="Response5"> &Field </rw:field></td>
            <td class=common_weight>Clearance (mins)</td>
            <td class=common_weight><rw:field id="Clearance5" src="Clearance5"> &Field </rw:field></td>
        </tr>

        
        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

<!-- OVERALL INCIDENT MANAGEMENT PERFORMANCE BY EMAS RECOVERY -->

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>3. OVERALL INCIDENT MANAGEMENT PERFORMANCE BY EMAS RECOVERY</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Description</td>
            <rw:foreach id="g4_desc_foreach" src="G_4">
                <td class=section_details><rw:field id="monyyyy2" src="MonYYYY2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Total Number of Vehicles Attended</td>
            <rw:foreach id="g4_noveh_foreach" src="G_4">
                <td class=section_details><rw:field id="NO_VEH" src="NO_VEH"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Towed</td>
            <rw:foreach id="g4_novehtowed_foreach" src="G_4">
                <td class=section_details><rw:field id="NO_VEH_TOWED" src="NO_VEH_TOWED"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Assisted</td>
            <rw:foreach id="g4_novehass1_foreach" src="G_4">
                <td class=section_details><rw:field id="NO_VEH_ASS1" src="NO_VEH_ASS1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Response Time</td>
            <rw:foreach id="g4_avgresptime_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_RESP_TIME" src="AVG_RESP_TIME"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Clearance Time</td>
            <rw:foreach id="g4_avgcleartime_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_CLEAR_TIME" src="AVG_CLEAR_TIME"> &Field </rw:field></td>
            </rw:foreach>
        </tr>     

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Recovery Time</td>
            <rw:foreach id="g4_avgrectime_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_REC_TIME" src="AVG_REC_TIME"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 1</td>
            <rw:foreach id="g4_percentresp1_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT" src="RESP_PERCENT"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 1</td>
            <rw:foreach id="g4_percentclear1_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT" src="CLEAR_PERCENT"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 2</td>
            <rw:foreach id="g4_percentresp2_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_2" src="RESP_PERCENT_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 2</td>
            <rw:foreach id="g4_percentclear2_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_2" src="CLEAR_PERCENT_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 3</td>
            <rw:foreach id="g4_percentresp3_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_3" src="RESP_PERCENT_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 3</td>
            <rw:foreach id="g4_percentclear3_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_3" src="CLEAR_PERCENT_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 4</td>
            <rw:foreach id="g4_percentresp4_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_4" src="RESP_PERCENT_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 4</td>
            <rw:foreach id="g4_percentclear4_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_4" src="CLEAR_PERCENT_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 5</td>
            <rw:foreach id="g4_percentresp5_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_5" src="RESP_PERCENT_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 5</td>
            <rw:foreach id="g4_percentclear5_foreach" src="G_4">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_5" src="CLEAR_PERCENT_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>


        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td colspan="6" height=57 style='height:42.75pt'></td>
            <td>Checked by: ___________________________</td>
        </tr>
        
        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

<!-- OVERALL INCIDENT MANAGEMENT PERFORMANCE BY OTC/OTM -->

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>4. OVERALL INCIDENT MANAGEMENT PERFORMANCE BY OTC/OTM</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Description</td>
            <rw:foreach id="g5_desc_foreach" src="G_5">
                <td class=section_details><rw:field id="monyyyy3" src="MonYYYY3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Total Number of Vehicles Attended</td>
            <rw:foreach id="g5_noveh_foreach" src="G_5">
                <td class=section_details><rw:field id="NO_VEH1" src="NO_VEH1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Towed</td>
            <rw:foreach id="g5_novehtowed_foreach" src="G_5">
                <td class=section_details><rw:field id="NO_VEH_TOWED1" src="NO_VEH_TOWED1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Response Time</td>
            <rw:foreach id="g5_avgresptime_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_RESP_TIME1" src="AVG_RESP_TIME1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Clearance Time</td>
            <rw:foreach id="g5_avgcleartime_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_CLEAR_TIME1" src="AVG_CLEAR_TIME1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>     

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Recovery Time</td>
            <rw:foreach id="g5_avgrectime_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_REC_TIME1" src="AVG_REC_TIME1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 1</td>
            <rw:foreach id="g5_percentresp1_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_5_1" src="RESP_PERCENT_5_1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 1</td>
            <rw:foreach id="g5_percentclear1_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_5_1" src="CLEAR_PERCENT_5_1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 2</td>
            <rw:foreach id="g5_percentresp2_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_5_2" src="RESP_PERCENT_5_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 2</td>
            <rw:foreach id="g5_percentclear2_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_5_2" src="CLEAR_PERCENT_5_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 3</td>
            <rw:foreach id="g5_percentresp3_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_5_3" src="RESP_PERCENT_5_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 3</td>
            <rw:foreach id="g5_percentclear3_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_5_3" src="CLEAR_PERCENT_5_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 4</td>
            <rw:foreach id="g5_percentresp4_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_5_4" src="RESP_PERCENT_5_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 4</td>
            <rw:foreach id="g5_percentclear4_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_5_4" src="CLEAR_PERCENT_5_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 5</td>
            <rw:foreach id="g5_percentresp5_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_5_5" src="RESP_PERCENT_5_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 5</td>
            <rw:foreach id="g5_percentclear5_foreach" src="G_5">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_5_5" src="CLEAR_PERCENT_5_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td colspan="6" height=57 style='height:42.75pt'></td>
            <td>Checked by: ___________________________</td>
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
            <td colspan="7" class=section_heading width=64 style='width:90pt'>BREAKDOWN CASES</td>
        </tr>
        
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
            <rw:foreach id="g6_desc_foreach" src="G_6">
                <td class=section_details><rw:field id="monyyyy4" src="MonYYYY4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Total Number of Vehicles Attended</td>
            <rw:foreach id="g6_noveh_foreach" src="G_6">
                <td class=section_details><rw:field id="NO_VEH2" src="NO_VEH2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Towed</td>
            <rw:foreach id="g6_novehtowed_foreach" src="G_6">
                <td class=section_details><rw:field id="NO_VEH_TOWED2" src="NO_VEH_TOWED2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Assisted</td>
            <rw:foreach id="g6_novehass1_foreach" src="G_6">
                <td class=section_details><rw:field id="NO_VEH_ASS" src="NO_VEH_ASS"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Response Time</td>
            <rw:foreach id="g6_avgresptime_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_RESP_TIME2" src="AVG_RESP_TIME2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Clearance Time</td>
            <rw:foreach id="g6_avgcleartime_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_CLEAR_TIME2" src="AVG_CLEAR_TIME2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>     

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Recovery Time</td>
            <rw:foreach id="g6_avgrectime_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_REC_TIME2" src="AVG_REC_TIME2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 1</td>
            <rw:foreach id="g6_percentresp1_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_6_1" src="RESP_PERCENT_6_1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 1</td>
            <rw:foreach id="g6_percentclear1_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_6_1" src="CLEAR_PERCENT_6_1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 2</td>
            <rw:foreach id="g6_percentresp2_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_6_2" src="RESP_PERCENT_6_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 2</td>
            <rw:foreach id="g6_percentclear2_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_6_2" src="CLEAR_PERCENT_6_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 3</td>
            <rw:foreach id="g6_percentresp3_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_6_3" src="RESP_PERCENT_6_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 3</td>
            <rw:foreach id="g6_percentclear3_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_6_3" src="CLEAR_PERCENT_6_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 4</td>
            <rw:foreach id="g6_percentresp4_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_6_4" src="RESP_PERCENT_6_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 4</td>
            <rw:foreach id="g6_percentclear4_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_6_4" src="CLEAR_PERCENT_6_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 5</td>
            <rw:foreach id="g6_percentresp5_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_6_5" src="RESP_PERCENT_6_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 5</td>
            <rw:foreach id="g6_percentclear5_foreach" src="G_6">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_6_5" src="CLEAR_PERCENT_6_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>
        
        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td colspan="6" height=57 style='height:42.75pt'></td>
            <td>Checked by: ___________________________</td>
        </tr>
        
        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>
        
<!-- OVERALL INCIDENT MANAGEMENT PERFORMANCE BY OTC/OTM -->

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>6. OVERALL INCIDENT MANAGEMENT PERFORMANCE BY OTC/OTM</td>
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
                <td class=section_details><rw:field id="NO_VEH3" src="NO_VEH3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Towed</td>
            <rw:foreach id="g7_novehtowed_foreach" src="G_7">
                <td class=section_details><rw:field id="NO_VEH_TOWED3" src="NO_VEH_TOWED3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Response Time</td>
            <rw:foreach id="g7_avgresptime_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_RESP_TIME3" src="AVG_RESP_TIME3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Clearance Time</td>
            <rw:foreach id="g7_avgcleartime_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_CLEAR_TIME3" src="AVG_CLEAR_TIME3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>     

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Recovery Time</td>
            <rw:foreach id="g7_avgrectime_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_REC_TIME3" src="AVG_REC_TIME3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 1</td>
            <rw:foreach id="g7_percentresp1_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_7_1" src="RESP_PERCENT_7_1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 1</td>
            <rw:foreach id="g7_percentclear1_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_7_1" src="CLEAR_PERCENT_7_1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 2</td>
            <rw:foreach id="g7_percentresp2_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_7_2" src="RESP_PERCENT_7_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 2</td>
            <rw:foreach id="g7_percentclear2_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_7_2" src="CLEAR_PERCENT_7_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 3</td>
            <rw:foreach id="g7_percentresp3_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_7_3" src="RESP_PERCENT_7_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 3</td>
            <rw:foreach id="g7_percentclear3_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_7_3" src="CLEAR_PERCENT_7_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 4</td>
            <rw:foreach id="g7_percentresp4_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_7_4" src="RESP_PERCENT_7_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 4</td>
            <rw:foreach id="g7_percentclear4_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_7_4" src="CLEAR_PERCENT_7_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 5</td>
            <rw:foreach id="g7_percentresp5_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_7_5" src="RESP_PERCENT_7_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 5</td>
            <rw:foreach id="g7_percentclear5_foreach" src="G_7">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_7_5" src="CLEAR_PERCENT_7_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        
        
        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>

        
        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>ACCIDENT AND CLASS 5 CASES</td>
        </tr>
        
        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>7. OVERALL INCIDENT MANAGEMENT PERFORMANCE BY EMAS RECOVERY</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Description</td>
            <rw:foreach id="g8_desc_foreach" src="G_8">
                <td class=section_details><rw:field id="monyyyy6" src="MonYYYY6"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Total Number of Vehicles Attended</td>
            <rw:foreach id="g8_noveh_foreach" src="G_8">
                <td class=section_details><rw:field id="NO_VEH4" src="NO_VEH4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Towed</td>
            <rw:foreach id="g8_novehtowed_foreach" src="G_8">
                <td class=section_details><rw:field id="NO_VEH_TOWED4" src="NO_VEH_TOWED4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Assisted</td>
            <rw:foreach id="g8_novehass1_foreach" src="G_8">
                <td class=section_details><rw:field id="NO_VEH_ASS2" src="NO_VEH_ASS2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Response Time</td>
            <rw:foreach id="g8_avgresptime_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_RESP_TIME4" src="AVG_RESP_TIME4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Clearance Time</td>
            <rw:foreach id="g8_avgcleartime_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_CLEAR_TIME4" src="AVG_CLEAR_TIME4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>     

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Recovery Time</td>
            <rw:foreach id="g8_avgrectime_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_REC_TIME4" src="AVG_REC_TIME4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 1</td>
            <rw:foreach id="g8_percentresp1_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_8_1" src="RESP_PERCENT_8_1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 1</td>
            <rw:foreach id="g8_percentclear1_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_8_1" src="CLEAR_PERCENT_8_1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 2</td>
            <rw:foreach id="g8_percentresp2_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_8_2" src="RESP_PERCENT_8_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 2</td>
            <rw:foreach id="g8_percentclear2_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_8_2" src="CLEAR_PERCENT_8_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 3</td>
            <rw:foreach id="g8_percentresp3_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_8_3" src="RESP_PERCENT_8_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 3</td>
            <rw:foreach id="g8_percentclear3_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_8_3" src="CLEAR_PERCENT_8_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 4</td>
            <rw:foreach id="g8_percentresp4_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_8_4" src="RESP_PERCENT_8_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 4</td>
            <rw:foreach id="g8_percentclear4_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_8_4" src="CLEAR_PERCENT_8_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 5</td>
            <rw:foreach id="g8_percentresp5_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_8_5" src="RESP_PERCENT_8_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 5</td>
            <rw:foreach id="g8_percentclear5_foreach" src="G_8">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_8_5" src="CLEAR_PERCENT_8_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>
        
        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td colspan="6" height=57 style='height:42.75pt'></td>
            <td>Checked by: ___________________________</td>
        </tr>
        
        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>
        
<!-- INCIDENT MANAGEMENT PERFORMANCE BY OTC/OTM -->

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="7" class=section_heading width=64 style='width:90pt'>8. INCIDENT MANAGEMENT PERFORMANCE BY OTC/OTM</td>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'></td>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Description</td>
            <rw:foreach id="g9_desc_foreach" src="G_9">
                <td class=section_details><rw:field id="monyyyy7" src="MonYYYY7"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Total Number of Vehicles Attended</td>
            <rw:foreach id="g9_noveh_foreach" src="G_9">
                <td class=section_details><rw:field id="NO_VEH5" src="NO_VEH5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Number of Vehicles Towed</td>
            <rw:foreach id="g9_novehtowed_foreach" src="G_9">
                <td class=section_details><rw:field id="NO_VEH_TOWED5" src="NO_VEH_TOWED5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Response Time</td>
            <rw:foreach id="g9_avgresptime_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_RESP_TIME5" src="AVG_RESP_TIME5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Clearance Time</td>
            <rw:foreach id="g9_avgcleartime_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_CLEAR_TIME5" src="AVG_CLEAR_TIME5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>     

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>Average Recovery Time</td>
            <rw:foreach id="g9_avgrectime_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NNN,NN0.0" id="AVG_REC_TIME5" src="AVG_REC_TIME5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 1</td>
            <rw:foreach id="g9_percentresp1_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_9_1" src="RESP_PERCENT_9_1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 1</td>
            <rw:foreach id="g9_percentclear1_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_9_1" src="CLEAR_PERCENT_9_1"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 2</td>
            <rw:foreach id="g9_percentresp2_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_9_2" src="RESP_PERCENT_9_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 2</td>
            <rw:foreach id="g9_percentclear2_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_9_2" src="CLEAR_PERCENT_9_2"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 3</td>
            <rw:foreach id="g9_percentresp3_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_9_3" src="RESP_PERCENT_9_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 3</td>
            <rw:foreach id="g9_percentclear3_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_9_3" src="CLEAR_PERCENT_9_3"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 4</td>
            <rw:foreach id="g9_percentresp4_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_9_4" src="RESP_PERCENT_9_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 4</td>
            <rw:foreach id="g9_percentclear4_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_9_4" src="CLEAR_PERCENT_9_4"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Responded in segment 5</td>
            <rw:foreach id="g9_percentresp5_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NN0.0%" id="RESP_PERCENT_9_5" src="RESP_PERCENT_9_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td height=57 style='height:42.75pt'></td>
            <td colspan="4" class=common_weight>% of Incidents Cleared in segment 5</td>
            <rw:foreach id="g9_percentclear5_foreach" src="G_9">
                <td class=section_details><rw:field formatMask="NN0.0%" id="CLEAR_PERCENT_9_5" src="CLEAR_PERCENT_9_5"> &Field </rw:field></td>
            </rw:foreach>
        </tr>

        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>
        
        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>
        
        <tr height=57 style='mso-height-source:userset;height:42.75pt'>
            <td colspan="6" height=57 style='height:42.75pt'></td>
            <td>Checked by: ___________________________</td>
        </tr>
        
        <tr height=17 style='height:12.75pt'>
            <td rowspan="5" height=17 colspan=9 style='height:12.75pt;mso-ignore:colspan'> </td>
        </tr>
        
    </table>

</body>
</html>

<!--
</rw:report> 
-->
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
            EMAS ARTERIAL OPERATIONS REPORT FOR &nbsp;&nbsp;
            <rw:field id="head_date" src="CF_MONTH_EMAS"> &Field </rw:field></td>
        </tr>

        <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=9 style='height: