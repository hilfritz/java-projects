<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="FCTOperation" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="FCTOPERATION" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_MON3" datatype="character" precision="10"
     initialValue="200610" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_mon1" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_mon2" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_MON1_DIS" datatype="character" precision="10"
     inputMask="MON-YY" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_MON2_DIS" datatype="character" precision="10"
     inputMask="MON-YY" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_MON3_DIS" datatype="character" precision="10"
     inputMask="MON-YY" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ME, ACC, UNATTEND, 
NP, FT, OTH, 
DECODE(VEH_CAT,0,'Motorcycle',1,'Car/Taxi',2,
'Van(Goods)',3,'PickUp',4,'Heavy Truck',5,'Bus') Vehicle_Cat,
me+ft+np+acc+unattend+oth veh_total,
decode(ss,0,0,(me+ft+np+acc+unattend+oth)/ss) subsum
FROM fctrep2 a,  (SELECT sum(me+acc+unattend+np+ft+oth) ss FROM fctrep2 WHERE yyyymm=:p_mon3) b 
WHERE a.yyyymm= :p_mon3 ]]>
      </select>
      <displayInfo x="1.77100" y="0.00000" width="0.69995" height="0.19995"/>
      <group name="G_2">
        <displayInfo x="1.83752" y="0.53333" width="1.21301" height="1.28516"
        />
        <dataItem name="subsum" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor
           expression="decode ( ss , 0 , 0 , ( me + ft + np + acc + unattend + oth ) / ss )"
           descriptiveExpression="SUBSUM" order="9" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
        <dataItem name="Vehicle_Cat" datatype="vchar2" columnOrder="23"
         width="11" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor
           expression="DECODE ( VEH_CAT , 0 , &apos;Motorcycle&apos; , 1 , &apos;Car/Taxi&apos; , 2 , &apos;Van(Goods)&apos; , 3 , &apos;PickUp&apos; , 4 , &apos;Heavy Truck&apos; , 5 , &apos;Bus&apos; )"
           descriptiveExpression="VEHICLE_CAT" order="7" width="11"/>
        </dataItem>
        <dataItem name="ME" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="ME" descriptiveExpression="ME" order="1"
           oracleDatatype="number" width="22" precision="5"/>
        </dataItem>
        <dataItem name="FT" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="FT" descriptiveExpression="FT" order="5"
           oracleDatatype="number" width="22" precision="5"/>
        </dataItem>
        <dataItem name="NP" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="NP" descriptiveExpression="NP" order="4"
           oracleDatatype="number" width="22" precision="5"/>
        </dataItem>
        <dataItem name="ACC" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="ACC" descriptiveExpression="ACC"
           order="2" oracleDatatype="number" width="22" precision="5"/>
        </dataItem>
        <dataItem name="UNATTEND" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="UNATTEND"
           descriptiveExpression="UNATTEND" order="3" oracleDatatype="number"
           width="22" precision="5"/>
        </dataItem>
        <dataItem name="OTH" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="OTH" descriptiveExpression="OTH"
           order="6" oracleDatatype="number" width="22" precision="5"/>
        </dataItem>
        <dataItem name="veh_total" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="me + ft + np + acc + unattend + oth"
           descriptiveExpression="VEH_TOTAL" order="8" oracleDatatype="number"
           width="22" precision="38"/>
        </dataItem>
        <formula name="CF_percent" source="cf_percentformula"
         datatype="number" width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[/*
SELECT 
to_char(to_date(yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
NO_BKDN, BKDN_RATE, NO_FATAL, 
NO_INJURY, NO_MINOR,ACC_RATE
FROM fctrep3 
WHERE yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth 
order by yyyymm
*/

SELECT f31,f32,f33,f34,f35,f36,s31,s32,s33,s34,s35,s36,t31,t32,t33,t34,t35,t36 FROM
(SELECT SUM(no_bkdn) f31, SUM(bkdn_rate) f32,SUM(no_minor) f33,SUM(no_injury) f34,SUM(no_fatal) f35,SUM(acc_rate) f36 FROM FCTREP3 WHERE yyyymm=:p_mon1) a,
(SELECT SUM(no_bkdn) s31, SUM(bkdn_rate) s32,SUM(no_minor) s33,SUM(no_injury) s34,SUM(no_fatal) s35,SUM(acc_rate) s36 FROM FCTREP3 WHERE yyyymm=:p_mon2) b,
(SELECT SUM(no_bkdn) t31, SUM(bkdn_rate) t32,SUM(no_minor) t33,SUM(no_injury) t34,SUM(no_fatal) t35,SUM(acc_rate) t36 FROM FCTREP3 WHERE yyyymm=:p_mon3) c
]]>
      </select>
      <displayInfo x="8.35413" y="0.08350" width="0.69995" height="0.19995"/>
      <group name="G_3">
        <displayInfo x="8.19641" y="0.75208" width="1.61609" height="1.11426"
        />
        <dataItem name="f31" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f31" descriptiveExpression="F31"
           order="1" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f32" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f32" descriptiveExpression="F32"
           order="2" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f33" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f33" descriptiveExpression="F33"
           order="3" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f34" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f34" descriptiveExpression="F34"
           order="4" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f35" oracleDatatype="number" columnOrder="31"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f35" descriptiveExpression="F35"
           order="5" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f36" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f36" descriptiveExpression="F36"
           order="6" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s31" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s31" descriptiveExpression="S31"
           order="7" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s32" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s32" descriptiveExpression="S32"
           order="8" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s33" oracleDatatype="number" columnOrder="35"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s33" descriptiveExpression="S33"
           order="9" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s34" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s34" descriptiveExpression="S34"
           order="10" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s35" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s35" descriptiveExpression="S35"
           order="11" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s36" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s36" descriptiveExpression="S36"
           order="12" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t31" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t31" descriptiveExpression="T31"
           order="13" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t32" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t32" descriptiveExpression="T32"
           order="14" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t33" oracleDatatype="number" columnOrder="41"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t33" descriptiveExpression="T33"
           order="15" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t34" oracleDatatype="number" columnOrder="42"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t34" descriptiveExpression="T34"
           order="16" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t35" oracleDatatype="number" columnOrder="43"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t35" descriptiveExpression="T35"
           order="17" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t36" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t36" descriptiveExpression="T36"
           order="18" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[/*
SELECT ALL 
to_char(to_date(yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
SOS_CASE, SOS_PERCENT
FROM fctrep4 
WHERE fctrep4.yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth 
order by YYYYMM
*/
SELECT f41,f42,s41,s42,t41,t42
FROM 
(SELECT SUM(SOS_CASE) f41, SUM(SOS_PERCENT) f42 FROM FCTREP4 WHERE yyyymm=:p_mon1) a,
(SELECT SUM(SOS_CASE) s41, SUM(SOS_PERCENT) s42 FROM FCTREP4 WHERE yyyymm=:p_mon2) b,
(SELECT SUM(SOS_CASE) t41, SUM(SOS_PERCENT) t42 FROM FCTREP4 WHERE yyyymm=:p_mon3) c
]]>
      </select>
      <displayInfo x="0.75012" y="2.54163" width="0.69995" height="0.19995"/>
      <group name="G_4">
        <displayInfo x="0.39453" y="3.10620" width="1.41089" height="0.77246"
        />
        <dataItem name="f41" oracleDatatype="number" columnOrder="45"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f41" descriptiveExpression="F41"
           order="1" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f42" oracleDatatype="number" columnOrder="46"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f42" descriptiveExpression="F42"
           order="2" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s41" oracleDatatype="number" columnOrder="47"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s41" descriptiveExpression="S41"
           order="3" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s42" oracleDatatype="number" columnOrder="48"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s42" descriptiveExpression="S42"
           order="4" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t41" oracleDatatype="number" columnOrder="49"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t41" descriptiveExpression="T41"
           order="5" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t42" oracleDatatype="number" columnOrder="50"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t42" descriptiveExpression="T42"
           order="6" width="22" scale="-127"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select>
      <![CDATA[SELECT   
f51,f52,f53,f54,f55,f56,f57,f58,f59,s51,s52,s53,s54,s55,s56,s57,s58,s59,t51,t52,t53,t54,t55,t56,t57,t58,t58,t59
FROM
(SELECT SUM(NO_VEH) f51,
SUM(NO_VEH_TOWED) f52, 
SUM(NO_VEH-NO_VEH_TOWED) f53, 
SUM(AVG_RESP_TIME) f54,  
SUM(AVG_RESP_TIME+AVG_CLEAR_TIME) f56,
SUM(AVG_CLEAR_TIME) f55, 
SUM(RESP_PERCENT) f57,
SUM(CLEAR_PERCENT) f58, 
SUM(RECO_PERCENT) f59
FROM FCTREP5
WHERE yyyymm= :p_mon1) a,
(SELECT SUM(NO_VEH) s51,
SUM(NO_VEH_TOWED) s52, 
SUM(NO_VEH-NO_VEH_TOWED) s53, 
SUM(AVG_RESP_TIME) s54,  
SUM(AVG_RESP_TIME+AVG_CLEAR_TIME) s56,
SUM(AVG_CLEAR_TIME) s55, 
SUM(RESP_PERCENT) s57,
SUM(CLEAR_PERCENT) s58, 
SUM(RECO_PERCENT) s59
FROM FCTREP5
WHERE yyyymm= :p_mon2) b,
(SELECT SUM(NO_VEH) t51,
SUM(NO_VEH_TOWED) t52, 
SUM(NO_VEH-NO_VEH_TOWED) t53, 
SUM(AVG_RESP_TIME) t54,  
SUM(AVG_RESP_TIME+AVG_CLEAR_TIME) t56,
SUM(AVG_CLEAR_TIME) t55, 
SUM(RESP_PERCENT) t57,
SUM(CLEAR_PERCENT) t58, 
SUM(RECO_PERCENT) t59
FROM FCTREP5
WHERE yyyymm=:p_mon3) c]]>
      </select>
      <displayInfo x="1.97925" y="2.13538" width="0.69995" height="0.19995"/>
      <group name="G_5">
        <displayInfo x="2.18103" y="2.71887" width="1.60876" height="1.62695"
        />
        <dataItem name="f51" oracleDatatype="number" columnOrder="51"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f51" descriptiveExpression="F51"
           order="1" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f52" oracleDatatype="number" columnOrder="52"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f52" descriptiveExpression="F52"
           order="2" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f53" oracleDatatype="number" columnOrder="53"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f53" descriptiveExpression="F53"
           order="3" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f54" oracleDatatype="number" columnOrder="54"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f54" descriptiveExpression="F54"
           order="4" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f55" oracleDatatype="number" columnOrder="55"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f55" descriptiveExpression="F55"
           order="5" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f56" oracleDatatype="number" columnOrder="56"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f56" descriptiveExpression="F56"
           order="6" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f57" oracleDatatype="number" columnOrder="57"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f57" descriptiveExpression="F57"
           order="7" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f58" oracleDatatype="number" columnOrder="58"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f58" descriptiveExpression="F58"
           order="8" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f59" oracleDatatype="number" columnOrder="59"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f59" descriptiveExpression="F59"
           order="9" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s51" oracleDatatype="number" columnOrder="60"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s51" descriptiveExpression="S51"
           order="10" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s52" oracleDatatype="number" columnOrder="61"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s52" descriptiveExpression="S52"
           order="11" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s53" oracleDatatype="number" columnOrder="62"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s53" descriptiveExpression="S53"
           order="12" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s54" oracleDatatype="number" columnOrder="63"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s54" descriptiveExpression="S54"
           order="13" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s55" oracleDatatype="number" columnOrder="64"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s55" descriptiveExpression="S55"
           order="14" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s56" oracleDatatype="number" columnOrder="65"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s56" descriptiveExpression="S56"
           order="15" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s57" oracleDatatype="number" columnOrder="66"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s57" descriptiveExpression="S57"
           order="16" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s58" oracleDatatype="number" columnOrder="67"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s58" descriptiveExpression="S58"
           order="17" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s59" oracleDatatype="number" columnOrder="68"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s59" descriptiveExpression="S59"
           order="18" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t51" oracleDatatype="number" columnOrder="69"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t51" descriptiveExpression="T51"
           order="19" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t52" oracleDatatype="number" columnOrder="70"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t52" descriptiveExpression="T52"
           order="20" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t53" oracleDatatype="number" columnOrder="71"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t53" descriptiveExpression="T53"
           order="21" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t54" oracleDatatype="number" columnOrder="72"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t54" descriptiveExpression="T54"
           order="22" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t55" oracleDatatype="number" columnOrder="73"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t55" descriptiveExpression="T55"
           order="23" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t56" oracleDatatype="number" columnOrder="74"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t56" descriptiveExpression="T56"
           order="24" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t57" oracleDatatype="number" columnOrder="75"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t57" descriptiveExpression="T57"
           order="25" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t58" oracleDatatype="number" columnOrder="76"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t58" descriptiveExpression="T58"
           order="26" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t1" oracleDatatype="number" columnOrder="77"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t58" descriptiveExpression="T58"
           order="27" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t59" oracleDatatype="number" columnOrder="78"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t59" descriptiveExpression="T59"
           order="28" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_6">
      <select>
      <![CDATA[/*SELECT  
to_char(to_date(yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
NO_VEH, NO_VEH_TOWED,
NO_VEH- NO_VEH_TOWED NO_VEH_ASS,
AVG_RESP_TIME, 
AVG_CLEAR_TIME, 
AVG_RESP_TIME+AVG_CLEAR_TIME AVG_RECV_TIME, 
RESP_PERCENT,
CLEAR_PERCENT, RECO_PERCENT
FROM FCTREP6 
WHERE yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth 
order by yyyymm
*/
SELECT   
f61,f62,f63,f64,f65,f66,f67,f68,f69,s61,s62,s63,s64,s65,s66,s67,s68,s69,t61,t62,t63,t64,t65,t66,t67,t68,t68,t69
FROM
(SELECT SUM(NO_VEH) f61,
SUM(NO_VEH_TOWED) f62, 
SUM(NO_VEH-NO_VEH_TOWED) f63, 
SUM(AVG_RESP_TIME) f64,  
SUM(AVG_RESP_TIME+AVG_CLEAR_TIME) f66,
SUM(AVG_CLEAR_TIME) f65, 
SUM(RESP_PERCENT) f67,
SUM(CLEAR_PERCENT) f68, 
SUM(RECO_PERCENT) f69
FROM FCTREP6
WHERE yyyymm= :p_mon1) a,
(SELECT SUM(NO_VEH) s61,
SUM(NO_VEH_TOWED) s62, 
SUM(NO_VEH-NO_VEH_TOWED) s63, 
SUM(AVG_RESP_TIME) s64,  
SUM(AVG_RESP_TIME+AVG_CLEAR_TIME) s66,
SUM(AVG_CLEAR_TIME) s65, 
SUM(RESP_PERCENT) s67,
SUM(CLEAR_PERCENT) s68, 
SUM(RECO_PERCENT) s69
FROM FCTREP6
WHERE yyyymm= :p_mon2) b,
(SELECT SUM(NO_VEH) t61,
SUM(NO_VEH_TOWED) t62, 
SUM(NO_VEH-NO_VEH_TOWED) t63, 
SUM(AVG_RESP_TIME) t64,  
SUM(AVG_RESP_TIME+AVG_CLEAR_TIME) t66,
SUM(AVG_CLEAR_TIME) t65, 
SUM(RESP_PERCENT) t67,
SUM(CLEAR_PERCENT) t68, 
SUM(RECO_PERCENT) t69
FROM FCTREP6
WHERE yyyymm=:p_mon3) c]]>
      </select>
      <displayInfo x="4.43762" y="1.76025" width="0.69995" height="0.19995"/>
      <group name="G_6">
        <displayInfo x="4.13953" y="2.41675" width="1.67126" height="1.96875"
        />
        <dataItem name="f61" oracleDatatype="number" columnOrder="79"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f61" descriptiveExpression="F61"
           order="1" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f62" oracleDatatype="number" columnOrder="80"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f62" descriptiveExpression="F62"
           order="2" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f63" oracleDatatype="number" columnOrder="81"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f63" descriptiveExpression="F63"
           order="3" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f64" oracleDatatype="number" columnOrder="82"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f64" descriptiveExpression="F64"
           order="4" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f65" oracleDatatype="number" columnOrder="83"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f65" descriptiveExpression="F65"
           order="5" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f66" oracleDatatype="number" columnOrder="84"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f66" descriptiveExpression="F66"
           order="6" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f67" oracleDatatype="number" columnOrder="85"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f67" descriptiveExpression="F67"
           order="7" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f68" oracleDatatype="number" columnOrder="86"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f68" descriptiveExpression="F68"
           order="8" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f69" oracleDatatype="number" columnOrder="87"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f69" descriptiveExpression="F69"
           order="9" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s61" oracleDatatype="number" columnOrder="88"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s61" descriptiveExpression="S61"
           order="10" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s62" oracleDatatype="number" columnOrder="89"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s62" descriptiveExpression="S62"
           order="11" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s63" oracleDatatype="number" columnOrder="90"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s63" descriptiveExpression="S63"
           order="12" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s64" oracleDatatype="number" columnOrder="91"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s64" descriptiveExpression="S64"
           order="13" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s65" oracleDatatype="number" columnOrder="92"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s65" descriptiveExpression="S65"
           order="14" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s66" oracleDatatype="number" columnOrder="93"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s66" descriptiveExpression="S66"
           order="15" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s67" oracleDatatype="number" columnOrder="94"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s67" descriptiveExpression="S67"
           order="16" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s68" oracleDatatype="number" columnOrder="95"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s68" descriptiveExpression="S68"
           order="17" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s69" oracleDatatype="number" columnOrder="96"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s69" descriptiveExpression="S69"
           order="18" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t61" oracleDatatype="number" columnOrder="97"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t61" descriptiveExpression="T61"
           order="19" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t62" oracleDatatype="number" columnOrder="98"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t62" descriptiveExpression="T62"
           order="20" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t63" oracleDatatype="number" columnOrder="99"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t63" descriptiveExpression="T63"
           order="21" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t64" oracleDatatype="number" columnOrder="100"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t64" descriptiveExpression="T64"
           order="22" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t65" oracleDatatype="number" columnOrder="101"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t65" descriptiveExpression="T65"
           order="23" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t66" oracleDatatype="number" columnOrder="102"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t66" descriptiveExpression="T66"
           order="24" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t67" oracleDatatype="number" columnOrder="103"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t67" descriptiveExpression="T67"
           order="25" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t68" oracleDatatype="number" columnOrder="104"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t68" descriptiveExpression="T68"
           order="26" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t2" oracleDatatype="number" columnOrder="105"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t68" descriptiveExpression="T68"
           order="27" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t69" oracleDatatype="number" columnOrder="106"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t69" descriptiveExpression="T69"
           order="28" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_8">
      <select>
      <![CDATA[/*SELECT A.ir_id, B.type_desc IR_TYPE,
TO_CHAR(start_time,'dd-Mon-yyyy hh24:mi') start_time, TO_CHAR(end_time,'dd-Mon-yyyy hh24:mi') end_time 
FROM HIST_IR A,ir_type B
WHERE start_time >= to_date(:p_mon3,'yyyymm') and start_time<add_months(to_date(:p_mon3,'yyyymm'),1)
and A.type=B.type_id
order by start_time
*/
SELECT to_char(start_time,'dd-Mon-yyyy') ir_date,
TO_CHAR(start_time,'hh24:mi') start_time, TO_CHAR(end_time,'hh24:mi') end_time 
FROM HIST_IR 
WHERE road_name='FCT' and type=8
and start_time >= to_date(:p_mon3,'yyyymm') 
and start_time<add_months(to_date(:p_mon3,'yyyymm'),1)
order by ir_date
]]>
      </select>
      <displayInfo x="8.05212" y="2.35413" width="0.69995" height="0.19995"/>
      <group name="G_8">
        <displayInfo x="7.81641" y="3.00220" width="1.29626" height="1.28516"
        />
        <dataItem name="ir_date" datatype="vchar2" columnOrder="109"
         width="11" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor
           expression="to_char ( start_time , &apos;dd-Mon-yyyy&apos; )"
           descriptiveExpression="IR_DATE" order="1" width="11"/>
        </dataItem>
        <dataItem name="end_time" datatype="vchar2" columnOrder="108"
         width="5" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor
           expression="TO_CHAR ( end_time , &apos;hh24:mi&apos; )"
           descriptiveExpression="END_TIME" order="3" width="5"/>
        </dataItem>
        <dataItem name="start_time" datatype="vchar2" columnOrder="107"
         width="5" defaultWidth="100000" defaultHeight="10000">
          <xmlSettings xmlTag="END_TIME"/>
          <dataDescriptor
           expression="TO_CHAR ( start_time , &apos;hh24:mi&apos; )"
           descriptiveExpression="START_TIME" order="2" width="5"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_1">
      <select>
      <![CDATA[/*
SELECT ALL 
to_char(to_date(yyyymm,'RRRRMM'),'MON RRRR') monYYYY,
TRAFFIC_VOL, AM_PEAK,PM_PEAK
FROM fctrep1 
WHERE yyyymm between 
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth 
order by YYYYMM
*/
/*
SELECT 1 seq, SUM(CASE yyyymm WHEN :p_mon1 THEN traffic_vol ELSE NULL END ) vol1,
SUM(CASE yyyymm WHEN :p_mon2 THEN traffic_vol ELSE NULL END ) vol2,
SUM(CASE yyyymm WHEN :p_mon3 THEN traffic_vol ELSE NULL END ) vol3
FROM FCTREP1
WHERE yyyymm between :p_mon1 and :p_mon3
UNION
SELECT 2, SUM(CASE yyyymm WHEN :p_mon1 THEN am_peak ELSE NULL END ),
SUM(CASE yyyymm WHEN :p_mon2 THEN am_peak ELSE NULL END ),
SUM(CASE yyyymm WHEN :p_mon3 THEN am_peak ELSE NULL END )
FROM FCTREP1
WHERE yyyymm between :p_mon1 and :p_mon3
UNION
SELECT 3, SUM(CASE yyyymm WHEN :p_mon1 THEN pm_peak ELSE NULL END ),
SUM(CASE yyyymm WHEN :p_mon2 THEN pm_peak ELSE NULL END ),
SUM(CASE yyyymm WHEN :p_mon3 THEN pm_peak ELSE NULL END )
FROM FCTREP1
WHERE yyyymm between :p_mon1 and :p_mon3
*/
SELECT v1,v2,v3,am1,am2,am3,pm1,pm2,pm3 FROM
(SELECT SUM(traffic_vol) v1, SUM(am_peak) am1,SUM(pm_peak) pm1 FROM FCTREP1 WHERE yyyymm = :p_mon1) a,
(SELECT SUM(traffic_vol) v2, SUM(am_peak) am2,SUM(pm_peak) pm2 FROM FCTREP1 WHERE yyyymm= :p_mon2) b,
(SELECT SUM(traffic_vol) v3, SUM(am_peak) am3,SUM(pm_peak) pm3 FROM FCTREP1 WHERE yyyymm= :p_mon3) c
]]>
      </select>
      <displayInfo x="0.93738" y="0.04175" width="0.69995" height="0.19995"/>
      <group name="G_1">
        <displayInfo x="0.19153" y="0.59570" width="1.50464" height="1.62695"
        />
        <dataItem name="v1" oracleDatatype="number" columnOrder="110"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="v1" descriptiveExpression="V1" order="1"
           oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="v2" oracleDatatype="number" columnOrder="111"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="v2" descriptiveExpression="V2" order="2"
           oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="v3" oracleDatatype="number" columnOrder="112"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="v3" descriptiveExpression="V3" order="3"
           oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="am1" oracleDatatype="number" columnOrder="113"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="am1" descriptiveExpression="AM1"
           order="4" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="am2" oracleDatatype="number" columnOrder="114"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="am2" descriptiveExpression="AM2"
           order="5" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="am3" oracleDatatype="number" columnOrder="115"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="am3" descriptiveExpression="AM3"
           order="6" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="pm1" oracleDatatype="number" columnOrder="116"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="pm1" descriptiveExpression="PM1"
           order="7" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="pm2" oracleDatatype="number" columnOrder="117"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="pm2" descriptiveExpression="PM2"
           order="8" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="pm3" oracleDatatype="number" columnOrder="118"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="pm3" descriptiveExpression="PM3"
           order="9" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_7">
      <select>
      <![CDATA[SELECT   
f71,f72,f73,f74,f75,f76,f77,f78,f79,s71,s72,s73,s74,s75,s76,s77,s78,s79,t71,t72,t73,t74,t75,t76,t77,t78,t79
FROM
(SELECT SUM(NO_VEH) f71,
SUM(NO_VEH_TOWED) f72, 
SUM(NO_VEH-NO_VEH_TOWED) f73, 
SUM(AVG_RESP_TIME) f74,  
SUM(AVG_RESP_TIME+AVG_CLEAR_TIME) f76,
SUM(AVG_CLEAR_TIME) f75, 
SUM(RESP_PERCENT) f77,
SUM(CLEAR_PERCENT) f78, 
SUM(RECO_PERCENT) f79
FROM FCTREP7
WHERE yyyymm= :p_mon1) a,
(SELECT SUM(NO_VEH) s71,
SUM(NO_VEH_TOWED) s72, 
SUM(NO_VEH-NO_VEH_TOWED) s73, 
SUM(AVG_RESP_TIME) s74,  
SUM(AVG_RESP_TIME+AVG_CLEAR_TIME) s76,
SUM(AVG_CLEAR_TIME) s75, 
SUM(RESP_PERCENT) s77,
SUM(CLEAR_PERCENT) s78, 
SUM(RECO_PERCENT) s79
FROM FCTREP7
WHERE yyyymm= :p_mon2) b,
(SELECT SUM(NO_VEH) t71,
SUM(NO_VEH_TOWED) t72, 
SUM(NO_VEH-NO_VEH_TOWED) t73, 
SUM(AVG_RESP_TIME) t74,  
SUM(AVG_RESP_TIME+AVG_CLEAR_TIME) t76,
SUM(AVG_CLEAR_TIME) t75, 
SUM(RESP_PERCENT) t77,
SUM(CLEAR_PERCENT) t78, 
SUM(RECO_PERCENT) t79
FROM FCTREP7
WHERE yyyymm=:p_mon3) c]]>
      </select>
      <displayInfo x="6.19788" y="2.05212" width="0.69995" height="0.19995"/>
      <group name="G_7">
        <displayInfo x="6.36243" y="2.71033" width="1.09998" height="1.62695"
        />
        <dataItem name="f71" oracleDatatype="number" columnOrder="119"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f71" descriptiveExpression="F71"
           order="1" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f72" oracleDatatype="number" columnOrder="120"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f72" descriptiveExpression="F72"
           order="2" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f73" oracleDatatype="number" columnOrder="121"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f73" descriptiveExpression="F73"
           order="3" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f74" oracleDatatype="number" columnOrder="122"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f74" descriptiveExpression="F74"
           order="4" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f75" oracleDatatype="number" columnOrder="123"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f75" descriptiveExpression="F75"
           order="5" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f76" oracleDatatype="number" columnOrder="124"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f76" descriptiveExpression="F76"
           order="6" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f77" oracleDatatype="number" columnOrder="125"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f77" descriptiveExpression="F77"
           order="7" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f78" oracleDatatype="number" columnOrder="126"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f78" descriptiveExpression="F78"
           order="8" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="f79" oracleDatatype="number" columnOrder="127"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="f79" descriptiveExpression="F79"
           order="9" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s71" oracleDatatype="number" columnOrder="128"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s71" descriptiveExpression="S71"
           order="10" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s72" oracleDatatype="number" columnOrder="129"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s72" descriptiveExpression="S72"
           order="11" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s73" oracleDatatype="number" columnOrder="130"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s73" descriptiveExpression="S73"
           order="12" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s74" oracleDatatype="number" columnOrder="131"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s74" descriptiveExpression="S74"
           order="13" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s75" oracleDatatype="number" columnOrder="132"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s75" descriptiveExpression="S75"
           order="14" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s76" oracleDatatype="number" columnOrder="133"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s76" descriptiveExpression="S76"
           order="15" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s77" oracleDatatype="number" columnOrder="134"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s77" descriptiveExpression="S77"
           order="16" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s78" oracleDatatype="number" columnOrder="135"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s78" descriptiveExpression="S78"
           order="17" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="s79" oracleDatatype="number" columnOrder="136"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="s79" descriptiveExpression="S79"
           order="18" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t71" oracleDatatype="number" columnOrder="137"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t71" descriptiveExpression="T71"
           order="19" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t72" oracleDatatype="number" columnOrder="138"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t72" descriptiveExpression="T72"
           order="20" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t73" oracleDatatype="number" columnOrder="139"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t73" descriptiveExpression="T73"
           order="21" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t74" oracleDatatype="number" columnOrder="140"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t74" descriptiveExpression="T74"
           order="22" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t75" oracleDatatype="number" columnOrder="141"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t75" descriptiveExpression="T75"
           order="23" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t76" oracleDatatype="number" columnOrder="142"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t76" descriptiveExpression="T76"
           order="24" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t77" oracleDatatype="number" columnOrder="143"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t77" descriptiveExpression="T77"
           order="25" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t78" oracleDatatype="number" columnOrder="144"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t78" descriptiveExpression="T78"
           order="26" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="t79" oracleDatatype="number" columnOrder="145"
         width="22" defaultWidth="20000" defaultHeight="10000">
          <dataDescriptor expression="t79" descriptiveExpression="T79"
           order="27" oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2_1">
      <select>
      <![CDATA[SELECT distinct 1 
FROM fctrep2 
WHERE yyyymm= :p_mon3 ]]>
      </select>
      <displayInfo x="3.10425" y="0.05212" width="0.69995" height="0.19995"/>
      <group name="G_2_1">
        <displayInfo x="3.14380" y="0.58508" width="1.09998" height="0.43066"
        />
        <dataItem name="A" oracleDatatype="number" columnOrder="146" width="2"
         defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="1" descriptiveExpression="1" order="1"
           width="2" precision="38"/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="CS_unattend" source="UNATTEND" function="sum" width="20"
     precision="10" reset="report" compute="report">
      <displayInfo x="4.45837" y="0.23950" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_me" source="ME" function="sum" width="20" precision="10"
     reset="report" compute="report">
      <displayInfo x="4.45837" y="0.54163" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_total" source="veh_total" function="sum" width="20"
     precision="10" reset="report" compute="report">
      <displayInfo x="4.51050" y="0.99988" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="cp_acc" source="cp_accformula" datatype="number" width="20"
     precision="10" breakOrder="none">
      <displayInfo x="4.60413" y="1.37488" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_ft" source="FT" function="sum" width="20" precision="10"
     reset="report" compute="report">
      <displayInfo x="5.40625" y="0.54175" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_acc" source="ACC" function="sum" width="20"
     precision="10" reset="report" compute="report">
      <displayInfo x="5.43750" y="0.23962" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CP_ft" source="cp_ftformula" datatype="number" width="20"
     precision="10" breakOrder="none">
      <displayInfo x="5.44788" y="1.00000" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="cp_unattend" source="cp_unattendformula" datatype="number"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="5.46863" y="1.37488" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="Cp_np" source="cp_npformula" datatype="number" width="20"
     precision="10" breakOrder="none">
      <displayInfo x="6.28113" y="0.99988" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_np" source="NP" function="sum" width="20" precision="10"
     reset="report" compute="report">
      <displayInfo x="6.29175" y="0.55212" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="Cp_me" source="cp_meformula" datatype="number" width="20"
     precision="10" breakOrder="none">
      <displayInfo x="6.32263" y="1.37500" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="Cp_oth" source="cp_othformula" datatype="number" width="20"
     precision="10" breakOrder="none">
      <displayInfo x="7.15625" y="0.98950" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_oth" source="OTH" function="sum" width="20"
     precision="10" reset="report" compute="report">
      <displayInfo x="7.16675" y="0.55212" width="0.79993" height="0.19995"/>
    </summary>
  </data>
  <layout>
  <section name="main" width="9.50000" height="12.00000">
    <body width="8.50000" height="10.00000"/>
  </section>
  </layout>
  <programUnits>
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
  return(:cs_me/:cs_total);
else
	return(0);
end if;

end;]]>
      </textSource>
    </function>
    <function name="cp_ftformula" returnType="number">
      <textSource>
      <![CDATA[function CP_ftFormula return Number is
begin
  if :cs_total>0 then
  return(:cs_ft/:cs_total);
else
	return(0);
end if;
end;]]>
      </textSource>
    </function>
    <function name="cp_npformula" returnType="number">
      <textSource>
      <![CDATA[function Cp_npFormula return Number is
begin
  if :cs_total>0 then
  return(:cs_np/:cs_total);
else
	return(0);
end if;
end;]]>
      </textSource>
    </function>
    <function name="cp_accformula" returnType="number">
      <textSource>
      <![CDATA[function cp_accFormula return Number is
begin
  if :cs_total>0 then
  return(:cs_acc/:cs_total);
else
	return(0);
end if;
end;]]>
      </textSource>
    </function>
    <function name="cp_unattendformula" returnType="number">
      <textSource>
      <![CDATA[function cp_unattendFormula return Number is
begin
  if :cs_total>0 then
  return(:cs_unattend/:cs_total);
else
	return(0);
end if;
end;]]>
      </textSource>
    </function>
    <function name="cp_othformula" returnType="number">
      <textSource>
      <![CDATA[function Cp_othFormula return Number is
begin
  if :cs_total>0 then
  return(:cs_oth/:cs_total);
else
	return(0);
end if;
end;]]>
      </textSource>
    </function>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  :p_mon1:=to_char(add_months(to_date(:p_mon3,'yyyymm'),-2),'yyyymm');
  :p_mon2:=to_char(add_months(to_date(:p_mon3,'yyyymm'),-1),'yyyymm');

  -- :p_mon1_dis, :p_mon1_dis, :p_mon1_dis for display in the report
	:p_mon1_dis:=to_char(add_months(to_date(:p_mon3,'yyyymm'),-2),'Mon-yy');
  :p_mon2_dis:=to_char(add_months(to_date(:p_mon3,'yyyymm'),-1),'Mon-yy');
	:p_mon3_dis:=to_char(to_date(:p_mon3,'yyyymm'),'Mon-yy');

  return (TRUE);

end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate defaultReportType="tabular" templateName="rwbeige"/>
</report>
</rw:objects>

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
	mso-displayed-thousand-separator:"\,";}
@page
	{margin:1.0in .75in 1.0in .75in;
	mso-header-margin:.5in;
	mso-footer-margin:.5in;}
.font5
	{color:windowtext;
	font-size:11.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.font7
	{color:windowtext;
	font-size:11.0pt;
	font-weight:700;
	font-style:normal;
	text-decoration:none;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.font10
	{color:windowtext;
	font-size:11.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:Symbol, serif;
	mso-font-charset:2;}
.font11
	{color:windowtext;
	font-size:7.0pt;
	font-weight:700;
	font-style:normal;
	text-decoration:none;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;}
tr
	{mso-height-source:auto;
	mso-ruby-visibility:none;}
col
	{mso-width-source:auto;
	mso-ruby-visibility:none;}
br
	{mso-data-placement:same-cell;}
.style0
	{mso-number-format:General;
	text-align:general;
	vertical-align:middle;
	white-space:nowrap;
	mso-rotate:0;
	mso-background-source:auto;
	mso-pattern:auto;
	color:windowtext;
	font-size:10.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:Arial, sans-serif;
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
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:General;
	text-align:general;
	vertical-align:middle;
	border:none;
	mso-background-source:auto;
	mso-pattern:auto;
	mso-protection:locked visible;
	white-space:nowrap;
	mso-rotate:0;}
.xl24
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:justify;
	vertical-align:top;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl25
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:center;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl26
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:center;}
.xl27
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl28
	{mso-style-parent:style0;
	font-weight:700;}
.xl29
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:left;
	vertical-align:top;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl30
	{mso-style-parent:style0;
	font-size:11.0pt;
	mso-number-format:"\[ENG\]mmm\\-yy";
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl31
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl32
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:justify;}
.xl33
	{mso-style-parent:style0;
	font-size:11.0pt;
	mso-number-format:"0\.00%";
	text-align:center;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl34
	{mso-style-parent:style0;
	font-size:11.0pt;
	mso-number-format:"0\.00%";
	text-align:justify;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl35
	{mso-style-parent:style0;
	font-size:11.0pt;
	mso-number-format:"\[ENG\]mmm\\-yy";
	text-align:center;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl36
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:center;
	vertical-align:top;
	border:1.0pt solid windowtext;
	white-space:normal;}
.xl37
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:justify;
	vertical-align:top;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl38
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:center;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl39
	{mso-style-parent:style0;
	font-size:11.0pt;
	mso-number-format:"0\.00%";
	text-align:center;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl40
	{mso-style-parent:style0;
	font-size:11.0pt;
	mso-number-format:"Medium Date";
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl41
	{mso-style-parent:style0;
	font-size:11.0pt;
	font-weight:700;
	text-align:justify;
	border-top:none;
	border-right:none;
	border-bottom:1.0pt solid windowtext;
	border-left:none;}
.xl42
	{mso-style-parent:style0;
	border-top:none;
	border-right:none;
	border-bottom:1.0pt solid windowtext;
	border-left:none;}
.xl43
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:justify;
	border-top:none;
	border-right:none;
	border-bottom:1.0pt solid windowtext;
	border-left:none;}
.xl44
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:left;
	vertical-align:top;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl45
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:left;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:none;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl46
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:left;
	vertical-align:top;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:none;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl47
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:left;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:none;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl48
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:left;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl49
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:center;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:none;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl50
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:center;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:none;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl51
	{mso-style-parent:style0;
	font-size:11.0pt;
	font-weight:700;
	font-family:"Times New Roman", serif;
	mso-font-charset:0;
	text-align:justify;}
.xl52
	{mso-style-parent:style0;
	font-size:11.0pt;
	mso-number-format:0%;
	text-align:center;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:none;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl53
	{mso-style-parent:style0;
	font-size:11.0pt;
	mso-number-format:0%;
	text-align:center;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl54
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:center;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:none;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl55
	{mso-style-parent:style0;
	font-size:11.0pt;
	font-weight:700;
	text-align:left;}
.xl56
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:left;}
.xl57
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:justify;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:none;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl58
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:justify;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
.xl59
	{mso-style-parent:style0;
	font-size:11.0pt;
	text-align:center;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl60
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:top;
	border-top:1.0pt solid windowtext;
	border-right:1.0pt solid windowtext;
	border-bottom:none;
	border-left:none;
	white-space:normal;}
.xl61
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:none;
	border-bottom:1.0pt solid windowtext;
	border-left:1.0pt solid windowtext;
	white-space:normal;}
.xl62
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:top;
	border-top:none;
	border-right:1.0pt solid windowtext;
	border-bottom:1.0pt solid windowtext;
	border-left:none;
	white-space:normal;}
ruby
	{ruby-align:left;}
rt
	{color:windowtext;
	font-size:9.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:NSimSun, monospace;
	mso-font-charset:134;
	mso-char-type:none;
	display:none;}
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
       <x:ActiveRow>21</x:ActiveRow>
       <x:ActiveCol>7</x:ActiveCol>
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
  <x:WindowHeight>9465</x:WindowHeight>
  <x:WindowWidth>14790</x:WindowWidth>
  <x:WindowTopX>435</x:WindowTopX>
  <x:WindowTopY>15</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=879 style='border-collapse:
 collapse;table-layout:fixed;width:659pt'>
 <col width=240 style='mso-width-source:userset;mso-width-alt:8777;width:180pt'>
 <col width=95 style='mso-width-source:userset;mso-width-alt:3474;width:71pt'>
 <col width=84 style='mso-width-source:userset;mso-width-alt:3072;width:63pt'>
 <col width=87 style='mso-width-source:userset;mso-width-alt:3181;width:65pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:3657;width:75pt'>
 <col width=81 style='mso-width-source:userset;mso-width-alt:2962;width:61pt'>
 <col width=64 span=3 style='width:48pt'>
 <tr height=20 style='height:15.0pt'>
  <td colspan=5 height=20 class=xl55 width=606 style='height:15.0pt;width:454pt'>1.
  TRAFFIC VOLUME</td>
  <td width=81 style='width:61pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
 </tr>
 <tr height=18 style='height:13.5pt'>
  <td height=18 colspan=9 style='height:13.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr class=xl28 height=20 style='height:15.0pt'>
  <td colspan=2 rowspan=2 height=40 class=xl59 width=335 style='border-right:
  1.0pt solid black;border-bottom:1.0pt solid black;height:30.0pt;width:251pt'>Description</td>
  <td colspan=3 class=xl50 width=271 style='border-right:1.0pt solid black;
  border-left:none;width:203pt'>Time Period</td>
  <td colspan=4 class=xl28 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl30 width=84 style='height:15.0pt;width:63pt'><rw:field id="p_mon1_d1" src="p_mon1_dis"> &field </rw:field></td>
  <td class=xl30 width=87 style='width:65pt'><rw:field id="p_mon2_d1" src="p_mon2_dis"> &field </rw:field></td>
  <td class=xl30 width=100 style='width:75pt'><rw:field id="p_mon3_d1" src="p_mon3_dis"> &field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_1" src="G_1">

 <tr height=38 style='mso-height-source:userset;height:28.5pt'>
  <td colspan=2 height=38 class=xl57 width=335 style='border-right:1.0pt solid black;
  height:28.5pt;width:251pt'>Average Daily Traffic Volume</td>
  <td class=xl24 width=84 style='width:63pt' x:num><rw:field id="v1" src="v1"> &field </rw:field></td>
  <td class=xl24 width=87 style='width:65pt' x:num><rw:field id="v2" src="v2"> &field </rw:field></td>
  <td class=xl24 width=100 style='width:75pt' x:num><rw:field id="v3" src="v3"> &field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=42 style='mso-height-source:userset;height:31.5pt'>
  <td rowspan=2 height=86 class=xl45 width=240 style='border-bottom:1.0pt solid black;
  height:64.5pt;border-top:none;width:180pt'>Average Weekday Peak Traffic
  Volume</td>
  <td class=xl44 width=95 style='width:71pt'>AM Peak (7am-9am)</td>
  <td class=xl24 width=84 style='width:63pt' x:num><rw:field id="am1" src="am1"> &field </rw:field></td>
  <td class=xl24 width=87 style='width:65pt' x:num><rw:field id="am2" src="am2"> &field </rw:field></td>
  <td class=xl24 width=100 style='width:75pt' x:num><rw:field id="am3" src="am3"> &field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=44 style='mso-height-source:userset;height:33.0pt'>
  <td height=44 class=xl44 width=95 style='height:33.0pt;width:71pt'>PM Peak
  (5pm-7pm)</td>
  <td class=xl24 width=84 style='width:63pt' x:num><rw:field id="pm1" src="pm1"> &field </rw:field></td>
  <td class=xl24 width=87 style='width:65pt' x:num><rw:field id="pm2" src="pm2"> &field </rw:field></td>
  <td class=xl24 width=100 style='width:75pt' x:num><rw:field id="pm3" src="pm3"> &field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=19 style='height:14.25pt'>
  <td height=19 colspan=2 class=xl26 style='height:14.25pt;mso-ignore:colspan'></td>
  <td colspan=7 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td colspan=9 height=20 class=xl55 style='height:15.0pt'>2. BREAKDOWN DETAILS</td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl32 style='height:15.0pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td rowspan=2 height=47 class=xl49 width=240 style='border-bottom:1.0pt solid black;
  height:35.25pt;width:180pt'>Type of Vehicles</td>
  <td colspan=8 class=xl50 width=639 style='border-right:1.0pt solid black;
  border-left:none;width:479pt'>CAUSE</td>
 </tr>

 <tr height=27 style='mso-height-source:userset;height:20.25pt'>
  <td height=27 class=xl27 width=95 style='height:20.25pt;width:71pt'>M&amp;E</td>
  <td class=xl27 width=84 style='width:63pt'>FT</td>
  <td class=xl27 width=87 style='width:65pt'>NP</td>
  <td class=xl27 width=100 style='width:75pt'>Acc</td>
  <td class=xl27 width=81 style='width:61pt'>Unattended</td>
  <td class=xl27 width=64 style='width:48pt'>Others</td>
  <td class=xl27 width=64 style='width:48pt'>Total</td>
  <td class=xl27 width=64 style='width:48pt'>%</td>
 </tr>

<rw:foreach id="G_2" src="G_2">

 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl31 width=240 style='height:15.0pt;width:180pt'><rw:field id="vehicle_cat" src="vehicle_cat"> &field </rw:field></td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="me" src="me"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="ft" src="ft"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="np" src="np"> &field </rw:field></td>
  <td class=xl27 width=100 style='width:75pt' x:num><rw:field id="acc" src="acc"> &field </rw:field></td>
  <td class=xl27 width=81 style='width:61pt' x:num><rw:field id="unattend" src="unattend"> &field </rw:field></td>
  <td class=xl27 width=64 style='width:48pt' x:num><rw:field id="oth" src="oth"> &field </rw:field></td>
  <td class=xl27 width=64 style='width:48pt' x:num><rw:field id="veh_total" src="veh_total"> &field </rw:field></td>
  <td class=xl33 width=64 style='width:48pt' x:num><rw:field id="subsum" src="subsum"> &field </rw:field></td>
 </tr>

 </rw:foreach>

<rw:foreach id="G_2_1" src="G_2_1">
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl31 width=240 style='height:15.0pt;width:180pt'>%</td>
  <td class=xl33 width=95 style='width:71pt' x:num><rw:field id="cp_me" src="cp_me"> &field </rw:field></td>
  <td class=xl33 width=84 style='width:63pt' x:num><rw:field id="cp_ft" src="cp_ft"> &field </rw:field></td>
  <td class=xl33 width=87 style='width:65pt' x:num><rw:field id="cp_np" src="cp_np"> &field </rw:field></td>
  <td class=xl33 width=100 style='width:75pt' x:num><rw:field id="cp_acc" src="cp_acc"> &field </rw:field></td>
  <td class=xl33 width=81 style='width:61pt' x:num><rw:field id="cp_unattend" src="cp_unattend"> &field </rw:field></td>
  <td class=xl33 width=64 style='width:48pt' x:num><rw:field id="cp_oth" src="cp_oth"> &field </rw:field></td>
  <td colspan=2 class=xl52 width=128 style='border-right:1.0pt solid black;
  border-left:none;width:96pt' x:num="1">100%</td>
 </tr>
</rw:foreach>

 <tr height=19 style='height:14.25pt'>
  <td height=19 class=xl32 style='height:14.25pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=5 height=17 class=xl51 style='height:12.75pt'>3<font class="font7">.</font><font
  class="font11">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font><font class="font7">NO
  OF BREAKDOWN AND ACCIDENTS</font></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=21 style='height:15.75pt'>
  <td height=21 class=xl41 style='height:15.75pt'>&#12288;</td>
  <td class=xl42>&#12288;</td>
  <td class=xl42>&#12288;</td>
  <td class=xl42>&#12288;</td>
  <td class=xl42>&#12288;</td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td colspan=2 height=20 class=xl50 width=335 style='border-right:1.0pt solid black;
  height:15.0pt;width:251pt'>Description</td>
  <td class=xl35 width=84 style='border-top:none;width:63pt' ><rw:field id="p_mon1_d2" src="p_mon1_dis"> &field </rw:field></td>
  <td class=xl35 width=87 style='border-top:none;width:65pt' ><rw:field id="p_mon2_d2" src="p_mon2_dis"> &field </rw:field></td>
  <td class=xl35 width=100 style='border-top:none;width:75pt'><rw:field id="p_mon3_d2" src="p_mon3_dis"> &field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_3" src="G_3">

 <tr height=20 style='height:15.0pt'>
  <td colspan=2 height=20 class=xl47 width=335 style='border-right:1.0pt solid black;
  height:15.0pt;width:251pt'>Number of Breakdown Cases</td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="f31" src="f31"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="s31" src="s31"> &field </rw:field></td>
  <td class=xl27 width=100 style='width:75pt' x:num><rw:field id="t31" src="t31"> &field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=38 style='mso-height-source:userset;height:28.5pt'>
  <td colspan=2 height=38 class=xl47 width=335 style='border-right:1.0pt solid black;
  height:28.5pt;width:251pt'>Breakdown Rate (per MIL Veh-KM Travelled)</td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="f32" src="f32"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="s32" src="s32"> &field </rw:field></td>
  <td class=xl27 width=100 style='width:75pt' x:num><rw:field id="t32" src="t32"> &field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td rowspan=3 height=60 class=xl45 width=240 style='border-bottom:1.0pt solid black;
  height:45.0pt;border-top:none;width:180pt'>Number of Accident Cases</td>
  <td class=xl44 width=95 style='width:71pt'>i) Minor</td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="f33" src="f33"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="s33" src="s33"> &field </rw:field></td>
  <td class=xl27 width=100 style='width:75pt' x:num><rw:field id="t33" src="t33"> &field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl44 width=95 style='height:15.0pt;width:71pt'>ii) With
  injury</td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="f34" src="f34"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="s34" src="s34"> &field </rw:field></td>
  <td class=xl27 width=100 style='width:75pt' x:num><rw:field id="t34" src="t34"> &field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl44 width=95 style='height:15.0pt;width:71pt'>iii) Fatal</td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="f35" src="f35"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="s35" src="s35"> &field </rw:field></td>
  <td class=xl27 width=100 style='width:75pt' x:num><rw:field id="t35" src="t35"> &field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td colspan=2 height=20 class=xl47 width=335 style='border-right:1.0pt solid black;
  height:15.0pt;width:251pt'>Accident Rate (per MIL VEH-KM Travelled)</td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="f36" src="f36"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="s36" src="s36"> &field </rw:field></td>
  <td class=xl27 width=100 style='width:75pt' x:num><rw:field id="t36" src="t36"> &field </rw:field></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=19 style='height:14.25pt'>
  <td height=19 class=xl32 style='height:14.25pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=4 height=17 class=xl51 style='height:12.75pt'>4<font class="font7">.</font><font
  class="font11">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font><font class="font7">USAGE
  OF EMERGENCY TELEPHONE (SOS)</font></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl32 style='height:15.0pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl36 width=240 style='height:15.0pt;width:180pt'>Description</td>
  <td class=xl25 width=95 style='width:71pt'><span style='mso-spacerun:yes'></span><rw:field id="p_mon1_d4" src="p_mon1_dis"> &field </rw:field></td>
  <td class=xl35 width=84 style='width:63pt' ><rw:field id="p_mon2_d4" src="p_mon2_dis"> &field </rw:field></td>
  <td class=xl35 width=87 style='width:65pt' ><rw:field id="p_mon3_d4" src="p_mon3_dis"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_4" src="G_4">

 <tr height=39 style='height:29.25pt'>
  <td height=39 class=xl37 width=240 style='height:29.25pt;width:180pt'>Number of cases using SOS phones</td>
  <td class=xl38 width=95 style='width:71pt' x:num><rw:field id="f41" src="f41"> &field </rw:field></td>
  <td class=xl38 width=84 style='width:63pt' x:num><rw:field id="s41" src="s41"> &field </rw:field></td>
  <td class=xl38 width=87 style='width:65pt' x:num><rw:field id="t41" src="t41"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl37 width=240 style='height:15.0pt;width:180pt'>% using SOS phones</td>
  <td class=xl39 width=95 style='width:71pt' x:num><rw:field id="f42" src="f42"> &field </rw:field></td>
  <td class=xl39 width=84 style='width:63pt' x:num><rw:field id="s42" src="s42"> &field </rw:field></td>
  <td class=xl39 width=87 style='width:65pt' x:num><rw:field id="t42" src="t42"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=19 style='height:14.25pt'>
  <td height=19 class=xl32 style='height:14.25pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=7 height=17 class=xl51 style='height:12.75pt'>5<font class="font7">.</font><font
  class="font11">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font><font class="font7">INCIDENT
  MANAGEMENT PERFORMANCE(ACCIDENT/VEHICLE BREAKDOWN)</font></td>
  <td colspan=7 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl43 style='height:15.0pt'>&#12288;</td>
  <td class=xl42>&#12288;</td>
  <td class=xl42>&#12288;</td>
  <td class=xl42>&#12288;</td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl36 width=240 style='height:15.0pt;border-top:none;
  width:180pt'>Description</td>
  <td class=xl35 width=95 style='border-top:none;width:71pt' ><rw:field id="p_mon1_d5" src="p_mon1_dis"> &field </rw:field></td>
  <td class=xl35 width=84 style='border-top:none;width:63pt' ><rw:field id="p_mon2_d5" src="p_mon2_dis"> &field </rw:field></td>
  <td class=xl35 width=87 style='border-top:none;width:65pt' ><rw:field id="p_mon3_d5" src="p_mon3_dis"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_5" src="G_5">
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'
  x:str="Total Number of Vehicles ">Total Number of Vehicles<span style='mso-spacerun:yes'> </span></td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f51" src="f51"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s51" src="s51"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t51" src="t51"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Number of Vehicles Towed</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f52" src="f52"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s52" src="s52"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t52" src="t52"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Number of Vehicles Assisted</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f53" src="f53"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s53" src="s53"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t53" src="t53"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Average Response Time</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f54" src="f54"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s54" src="s54"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t54" src="t54"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Average Clearance Time</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f55" src="f55"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s55" src="s55"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t55" src="t55"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Average Recovery Time</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f56" src="f56"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s56" src="s56"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t56" src="t56"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td height=21 class=xl29 width=240 style='height:15.75pt;width:180pt'>% of Incidents Responded <font class="font10">£</font><font class="font5">8 mins</font></td>
  <td class=xl33 width=95 style='width:71pt' x:num><rw:field id="f57" src="f57"> &field </rw:field></td>
  <td class=xl33 width=84 style='width:63pt' x:num><rw:field id="s57" src="s57"> &field </rw:field></td>
  <td class=xl33 width=87 style='width:65pt' x:num><rw:field id="t57" src="t57"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td height=21 class=xl29 width=240 style='height:15.75pt;width:180pt'>% of
  Incidents Cleared <font class="font10">£</font><font class="font5"> 8 mins</font></td>
  <td class=xl33 width=95 style='width:71pt' x:num><rw:field id="f58" src="f58"> &field </rw:field></td>
  <td class=xl33 width=84 style='width:63pt' x:num><rw:field id="s58" src="s58"> &field </rw:field></td>
  <td class=xl33 width=87 style='width:65pt' x:num><rw:field id="t58" src="t58"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td height=21 class=xl29 width=240 style='height:15.75pt;width:180pt'>% of Incidents Recovered <font class="font10">£</font><font class="font5"> 16 mins</font></td>
  <td class=xl33 width=95 style='width:71pt' x:num><rw:field id="f59" src="f59"> &field </rw:field></td>
  <td class=xl33 width=84 style='width:63pt' x:num><rw:field id="s59" src="s59"> &field </rw:field></td>
  <td class=xl33 width=87 style='width:65pt' x:num><rw:field id="t59" src="t59"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

</rw:foreach>

 <tr height=19 style='height:14.25pt'>
  <td height=19 class=xl32 style='height:14.25pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=7 height=17 class=xl51 style='height:12.75pt'>6<font class="font7">.</font><font
  class="font11">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font><font class="font7">INCIDENT
  MANAGEMENT PERFORMANCE(VEHICLE BREAKDOWN)</font></td>
  <td colspan=7 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl32 style='height:15.0pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl36 width=240 style='height:15.0pt;width:180pt'>Description</td>
  <td class=xl35 width=95 style='width:71pt'><rw:field id="p_mon1_d6" src="p_mon1_dis"> &field </rw:field></td>
  <td class=xl35 width=84 style='width:63pt'><rw:field id="p_mon2_d6" src="p_mon2_dis"> &field </rw:field></td>
  <td class=xl35 width=87 style='width:65pt'><rw:field id="p_mon3_d6" src="p_mon3_dis"> &field </rw:field></td>
 
 <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 
<rw:foreach id="G_6" src="G_6">
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'
  x:str="Total Number of Vehicles ">Total Number of Vehicles<span style='mso-spacerun:yes'> </span></td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f61" src="f61"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s61" src="s61"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t61" src="t61"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Number of Vehicles Towed</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f62" src="f62"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s62" src="s62"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t62" src="t62"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Number of Vehicles Assisted</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f63" src="f63"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s63" src="s63"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t63" src="t63"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Average Response Time</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f64" src="f64"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s64" src="s64"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t64" src="t64"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Average Clearance Time</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f65" src="f65"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s65" src="s65"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t65" src="t65"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Average Recovery Time</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f66" src="f66"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s66" src="s66"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t66" src="t66"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td height=21 class=xl29 width=240 style='height:15.75pt;width:180pt'>% of Incidents Responded <font class="font10">£</font><font class="font5">8 mins</font></td>
  <td class=xl33 width=95 style='width:71pt' x:num><rw:field id="f67" src="f67"> &field </rw:field></td>
  <td class=xl33 width=84 style='width:63pt' x:num><rw:field id="s67" src="s67"> &field </rw:field></td>
  <td class=xl33 width=87 style='width:65pt' x:num><rw:field id="t67" src="t67"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td height=21 class=xl29 width=240 style='height:15.75pt;width:180pt'>% of
  Incidents Cleared <font class="font10">£</font><font class="font5"> 8 mins</font></td>
  <td class=xl33 width=95 style='width:71pt' x:num><rw:field id="f68" src="f68"> &field </rw:field></td>
  <td class=xl33 width=84 style='width:63pt' x:num><rw:field id="s68" src="s68"> &field </rw:field></td>
  <td class=xl33 width=87 style='width:65pt' x:num><rw:field id="t68" src="t68"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td height=21 class=xl29 width=240 style='height:15.75pt;width:180pt'>% of Incidents Recovered <font class="font10">£</font><font class="font5"> 16 mins</font></td>
  <td class=xl33 width=95 style='width:71pt' x:num><rw:field id="f69" src="f69"> &field </rw:field></td>
  <td class=xl33 width=84 style='width:63pt' x:num><rw:field id="s69" src="s69"> &field </rw:field></td>
  <td class=xl33 width=87 style='width:65pt' x:num><rw:field id="t69" src="t69"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=19 style='height:14.25pt'>
  <td height=19 class=xl32 style='height:14.25pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=7 height=17 class=xl51 style='height:12.75pt'>7<font class="font7">.</font><font
  class="font11">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font><font class="font7">INCIDENT
  MANAGEMENT PERFORMANCE(ACCIDENT AND CLASS 5 CASES)</font></td>
  <td colspan=7 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl32 style='height:15.0pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl36 width=240 style='height:15.0pt;width:180pt'>Description</td>
  <td class=xl35 width=95 style='width:71pt'><rw:field id="p_mon1_d7" src="p_mon1_dis"> &field </rw:field></td>
  <td class=xl35 width=84 style='width:63pt'><rw:field id="p_mon2_d7" src="p_mon2_dis"> &field </rw:field></td>
  <td class=xl35 width=87 style='width:65pt'><rw:field id="p_mon3_d7" src="p_mon3_dis"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_7" src="G_7">
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'
  x:str="Total Number of Vehicles ">Total Number of Vehicles<span style='mso-spacerun:yes'> </span></td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f71" src="f71"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s71" src="s71"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t71" src="t71"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Number of Vehicles Towed</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f72" src="f72"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s72" src="s72"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t72" src="t72"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Number of Vehicles Assisted</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f73" src="f73"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s73" src="s73"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t73" src="t73"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Average Response Time</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f74" src="f74"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s74" src="s74"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t74" src="t74"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Average Clearance Time</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f75" src="f75"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s75" src="s75"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t75" src="t75"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl29 width=240 style='height:15.0pt;width:180pt'>Average Recovery Time</td>
  <td class=xl27 width=95 style='width:71pt' x:num><rw:field id="f76" src="f76"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' x:num><rw:field id="s76" src="s76"> &field </rw:field></td>
  <td class=xl27 width=87 style='width:65pt' x:num><rw:field id="t76" src="t76"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td height=21 class=xl29 width=240 style='height:15.75pt;width:180pt'>% of Incidents Responded <font class="font10">£</font><font class="font5">8 mins</font></td>
  <td class=xl33 width=95 style='width:71pt' x:num><rw:field id="f77" src="f77"> &field </rw:field></td>
  <td class=xl33 width=84 style='width:63pt' x:num><rw:field id="s77" src="s77"> &field </rw:field></td>
  <td class=xl33 width=87 style='width:65pt' x:num><rw:field id="t77" src="t77"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td height=21 class=xl29 width=240 style='height:15.75pt;width:180pt'>% of
  Incidents Cleared <font class="font10">£</font><font class="font5"> 8 mins</font></td>
  <td class=xl33 width=95 style='width:71pt' x:num><rw:field id="f78" src="f78"> &field </rw:field></td>
  <td class=xl33 width=84 style='width:63pt' x:num><rw:field id="s78" src="s78"> &field </rw:field></td>
  <td class=xl33 width=87 style='width:65pt' x:num><rw:field id="t78" src="t78"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=21 style='height:15.75pt'>
  <td height=21 class=xl29 width=240 style='height:15.75pt;width:180pt'>% of Incidents Recovered <font class="font10">£</font><font class="font5"> 16 mins</font></td>
  <td class=xl33 width=95 style='width:71pt' x:num><rw:field id="f79" src="f79"> &field </rw:field></td>
  <td class=xl33 width=84 style='width:63pt' x:num><rw:field id="s79" src="s79"> &field </rw:field></td>
  <td class=xl33 width=87 style='width:65pt' x:num><rw:field id="t79" src="t79"> &field </rw:field></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=19 style='height:14.25pt'>
  <td height=19 class=xl32 style='height:14.25pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td colspan=3 height=17 class=xl51 style='height:12.75pt'>8<font class="font7">.</font><font
  class="font11">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </font><font class="font7">TRAFFIC CONGESTION</font></td>
  <td colspan=6 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl32 style='height:15.0pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=20 style='height:15.0pt'>
  <td rowspan=1 height=40 class=xl49 width=240 style='border-bottom:1.0pt solid black;
  height:30.0pt;width:180pt'>Date</td>
 <td colspan=4 class=xl50 width=179 style='border-right:1.0pt solid black;
  border-left:none;width:134pt'>FCT(Fort Canning Tunnel)</td>
  <td colspan=6 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=20 style='height:15.0pt'>
  <td height=40 class=xl49 width=240 style='border-bottom:1.0pt solid black;
  height:30.0pt;width:180pt'></td>
  <td class=xl27 width=95 colspan=2>From Time </td>
  <td class=xl27 width=84 colspan=2>To Time</td>
  <td colspan=6 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_8" src="G_8">

 <tr height=20 style='height:15.0pt'>
  <td height=20 class=xl27 width=240 style='width:180pt'><rw:field id="ir_date" src="ir_date"> &field </rw:field></td>
  <td class=xl27 width=95 style='width:71pt' colspan=2><rw:field id="start_time" src="start_time"> &field </rw:field></td>
  <td class=xl27 width=84 style='width:63pt' colspan=2><rw:field id="end_time" src="end_time"> &field </rw:field></td>
  <td colspan=6 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=19 style='height:14.25pt'>
  <td height=19 class=xl32 style='height:14.25pt'></td>
  <td colspan=8 style='mso-ignore:colspan'></td>
 </tr>
 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=240 style='width:180pt'></td>
  <td width=95 style='width:71pt'></td>
  <td width=84 style='width:63pt'></td>
  <td width=87 style='width:65pt'></td>
  <td width=100 style='width:75pt'></td>
  <td width=81 style='width:61pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
