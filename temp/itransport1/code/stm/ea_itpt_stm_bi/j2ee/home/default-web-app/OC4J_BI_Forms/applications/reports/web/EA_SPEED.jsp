<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_SPEED_REPORT" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EA_SPEED_REPORT" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="STARTDATE" datatype="date" width="10"
     initialValue="01/06/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="STARTTIME" datatype="character" width="5"
     initialValue="0600" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="DAY" datatype="character" width="7"
     initialValue="1111111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="HOLIDAY" datatype="number" width="1" initialValue="1"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDTIME" datatype="character" width="5"
     initialValue="1800" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDDATE" datatype="date" width="10"
     initialValue="01/06/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="EQUIPID" datatype="character" width="50"
     initialValue="DET_506001" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="INTERVAL" datatype="number" width="2" precision="2"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TYPE" datatype="character" width="3"
     initialValue="ONE" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="FUSSION" datatype="character" width="3"
     initialValue="100" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="SHOWIR" datatype="number" width="1" precision="1"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_MTYPE" datatype="number" width="2" precision="2"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="XML_HTTPS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.xmlpds.XMLDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <dataSource name="Q_3">
      <select>
      <![CDATA[SELECT ALL TO_DATE(HIST_IR.START_TIME, 'dd/mm/yyyy') DISPLAY_COL1, 
TO_CHAR(HIST_IR.START_TIME, 'hh24:mi') DISPLAY_COL2, TO_CHAR(HIST_IR.END_TIME, 'hh24:mi') DISPLAY_COL3, 
HIST_IR.IR_ID, HIST_IR.TYPE, HIST_IR.UP_POINT, 
HIST_IR.DN_POINT, HIST_IR.Q_END_POINT, HIST_IR.CONGT_STATUS  
 FROM 
 (select a.* from hist_ir a, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk   
 where a.DN_LINK_ID = lnk.LINK_ID) hist_ir, 
 (select distinct gis.zone_id, gis.eac_code, gis.dir, ir_dir.eway_name from gis_ea_fels_attr gis, ir_dir 
 where gis.eqt_id=:EQUIPID   
 and gis.eac_code = ir_dir.eway_code 
 and gis.dir = ir_dir.dir_id 
 ) ea     
 where upper(hist_ir.road_name) = upper(ea.eway_name)  
 and hist_ir.zone_id = ea.zone_id and hist_ir.dir= ea.dir  
 and (HIST_IR.START_TIME >= :startdate AND HIST_IR.START_TIME < (:enddate+1) 
 AND TO_CHAR(HIST_IR.START_TIME, 'hh24mi') BETWEEN :starttime AND :endtime 
 AND :showir = 1) 
 ORDER BY 1, 2, 3 ]]>
      </select>
      <displayInfo x="6.63538" y="1.03125" width="0.69995" height="0.19995"/>
      <group name="G_DISPLAY_COL1">
        <displayInfo x="6.16553" y="1.66870" width="1.45251" height="1.62695"
        />
        <dataItem name="DISPLAY_COL1" datatype="date" oracleDatatype="date"
         columnOrder="24" width="9" defaultWidth="120000"
         defaultHeight="10000" columnFlags="33" defaultLabel="Date">
          <dataDescriptor
           expression="TO_DATE ( HIST_IR.START_TIME , &apos;dd/mm/yyyy&apos; )"
           descriptiveExpression="DISPLAY_COL1" order="1"
           oracleDatatype="date" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DISPLAY_COL2" datatype="vchar2" columnOrder="25"
         width="5" defaultWidth="120000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Start Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.START_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="DISPLAY_COL2" order="2" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DISPLAY_COL3" datatype="vchar2" columnOrder="26"
         width="5" defaultWidth="120000" defaultHeight="10000"
         columnFlags="33" defaultLabel="End Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.END_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="DISPLAY_COL3" order="3" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="IR ID">
          <dataDescriptor expression="HIST_IR.IR_ID"
           descriptiveExpression="IR_ID" order="4" oracleDatatype="number"
           width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="UP_POINT" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Start Point">
          <dataDescriptor expression="HIST_IR.UP_POINT"
           descriptiveExpression="UP_POINT" order="6" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DN_POINT" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="End Point">
          <dataDescriptor expression="HIST_IR.DN_POINT"
           descriptiveExpression="DN_POINT" order="7" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TYPE1" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Type1">
          <dataDescriptor expression="HIST_IR.TYPE"
           descriptiveExpression="TYPE" order="5" oracleDatatype="number"
           width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Q_END_POINT" oracleDatatype="number" columnOrder="31"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Q End Point">
          <dataDescriptor expression="HIST_IR.Q_END_POINT"
           descriptiveExpression="Q_END_POINT" order="8"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="congt_status" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Congt Status">
          <dataDescriptor expression="HIST_IR.CONGT_STATUS"
           descriptiveExpression="CONGT_STATUS" order="9"
           oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="IR_TYPE" source="ir_typeformula" datatype="character"
         width="20" precision="10" defaultWidth="200000" defaultHeight="10000"
         columnFlags="48" defaultLabel="Type" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="Queue" source="queueformula" datatype="number"
         width="20" precision="10" defaultWidth="150000" defaultHeight="10000"
         columnFlags="48" defaultLabel="Queue Length" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL CAL_DATE, CAL_TIME, LANE, VAL, FUSION    
 FROM TM_EA_MEASURE_SPEED    ]]>
      </select>
      <displayInfo x="0.73962" y="0.80212" width="0.69995" height="0.19995"/>
      <group name="G_1">
        <displayInfo x="0.46118" y="1.38757" width="1.53589" height="0.77246"
        />
        <dataItem name="LANE" datatype="vchar2" columnOrder="37" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Lane">
          <dataDescriptor expression="LANE" descriptiveExpression="LANE"
           order="3" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_lanedesc" source="cf_lanedescformula"
         datatype="character" width="20" precision="10" defaultWidth="100000"
         defaultHeight="10000" columnFlags="49" defaultLabel="Cf Lanedesc"
         breakOrder="ascending">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="AvgVALPerLANE" source="VAL" function="average"
         width="22" precision="10" scale="2" reset="G_1" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_2">
        <displayInfo x="0.31543" y="2.23901" width="1.76501" height="0.60156"
        />
        <dataItem name="CAL_TIME" datatype="vchar2" columnOrder="36"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Cal Time">
          <dataDescriptor expression="CAL_TIME"
           descriptiveExpression="CAL_TIME" order="2" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="AvgVALPerCAL_TIME" source="VAL" function="average"
         width="22" precision="10" scale="2" reset="G_2" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_3">
        <displayInfo x="0.39343" y="3.10107" width="1.81714" height="0.77246"
        />
        <dataItem name="CAL_DATE" datatype="date" oracleDatatype="date"
         columnOrder="35" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Cal Date">
          <dataDescriptor expression="CAL_DATE"
           descriptiveExpression="CAL_DATE" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FUSION" datatype="vchar2" columnOrder="39" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Fusion">
          <dataDescriptor expression="FUSION" descriptiveExpression="FUSION"
           order="5" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_dategroup" source="cf_dategroupformula"
         datatype="character" width="40" precision="10" defaultWidth="100000"
         defaultHeight="10000" columnFlags="49" defaultLabel="Cf Dategroup"
         breakOrder="ascending">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="AvgVALPerCAL_DATE" source="VAL" function="average"
         width="22" precision="10" scale="2" reset="G_3" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_CAL_DATE">
        <displayInfo x="0.59595" y="3.93176" width="1.09998" height="0.60156"
        />
        <dataItem name="VAL" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="120000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Val">
          <dataDescriptor expression="VAL" descriptiveExpression="VAL"
           order="4" oracleDatatype="number" width="22" scale="2"
           precision="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL CAL_TIME, LANE, VAL, FUSION  
FROM TM_EA_MEASURE_SPEED
WHERE (CAL_DATE IS NULL  
 AND :type = 'ONE') 
]]>
      </select>
      <displayInfo x="3.46875" y="0.88538" width="0.69995" height="0.19995"/>
      <group name="G_4">
        <displayInfo x="3.03430" y="1.43958" width="1.89001" height="0.60156"
        />
        <dataItem name="CAL_TIME1" datatype="vchar2" columnOrder="45"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Cal Time1">
          <dataDescriptor expression="CAL_TIME"
           descriptiveExpression="CAL_TIME" order="1" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="MaxVAL1PerCAL_TIME1" source="VAL1" function="maximum"
         width="22" precision="10" scale="2" reset="G_4" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Maximum:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_6">
        <displayInfo x="3.04456" y="2.28064" width="1.76501" height="0.77246"
        />
        <dataItem name="FUSION1" datatype="vchar2" columnOrder="48" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Fusion1">
          <dataDescriptor expression="FUSION" descriptiveExpression="FUSION"
           order="4" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_fusion" source="cf_fusionformula"
         datatype="character" width="40" precision="10" defaultWidth="0"
         defaultHeight="0" columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="MaxVAL1PerFUSION1" source="VAL1" function="maximum"
         width="22" precision="10" scale="2" reset="G_6" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Maximum:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_5">
        <displayInfo x="3.06543" y="3.13220" width="1.66089" height="0.77246"
        />
        <dataItem name="LANE1" datatype="vchar2" columnOrder="46" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Lane1">
          <dataDescriptor expression="LANE" descriptiveExpression="LANE"
           order="2" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_lanedesc1" source="cf_lanedesc1formula"
         datatype="character" width="20" precision="10" defaultWidth="100000"
         defaultHeight="10000" columnFlags="49" defaultLabel="Cf Lanedesc1"
         breakOrder="ascending">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="MaxVAL1PerLANE1" source="VAL1" function="maximum"
         width="22" precision="10" scale="2" reset="G_5" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Maximum:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_CAL_TIME1">
        <displayInfo x="3.34595" y="4.09216" width="1.09998" height="0.43066"
        />
        <dataItem name="VAL1" oracleDatatype="number" columnOrder="47"
         width="22" defaultWidth="120000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Val1">
          <dataDescriptor expression="VAL" descriptiveExpression="VAL"
           order="3" oracleDatatype="number" width="22" scale="2"
           precision="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="AvgVALPerReport" source="VAL" function="average" width="22"
     precision="10" scale="2" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="0.00000" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="MaxVAL1PerReport" source="VAL1" function="maximum"
     width="22" precision="10" scale="2" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Maximum:">
      <displayInfo x="0.79993" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_locdesc" source="cf_locdescformula" datatype="character"
     width="200" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="2.41663" y="0.42712" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_INTERVAL" source="cf_1formula" datatype="character"
     width="40" precision="40" defaultWidth="90000" defaultHeight="10000"
     columnFlags="48" breakOrder="none">
      <displayInfo x="3.30212" y="0.18738" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_DET" source="cf_1formula0018" datatype="character"
     width="250" precision="250" defaultWidth="90000" defaultHeight="10000"
     columnFlags="48" breakOrder="none">
      <displayInfo x="4.36462" y="0.17700" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTDATE" source="title_rangeformula"
     datatype="character" width="40" precision="100" defaultWidth="90000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="5.55212" y="0.15613" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTTIME" source="title_timeformula"
     datatype="character" width="40" precision="100" defaultWidth="90000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="6.51050" y="0.12500" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDDATE" source="title_enddateformula"
     datatype="character" width="40" precision="40" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="7.62512" y="0.12500" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDTIME" source="title_endtimeformula"
     datatype="character" width="42" precision="40" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="8.77100" y="0.13538" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_days" source="cf_daysformula" datatype="character"
     width="100" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="0.88538" y="0.45837" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  sp_ea_speed(:equipid,:startdate,:enddate,:starttime,:endtime,:day,:holiday,:interval,:type,:fussion,:p_mtype);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="ir_typeformula" returnType="character">
      <textSource>
      <![CDATA[function IR_TYPEFormula return Char is
begin
  if :type1=0 then
  	return 'Accident';
  elsif :type1=1 then
  	return 'Road Works';
  elsif :type1=3 then
  	return 'Vehicle Breakdown';
  elsif :type1=5 then
  	return 'Obstacles';
  elsif :type1=8 then
  	return 'Heavy Traffic';
  elsif :type1=14 then
  	return 'Unattended Vehicle';
  else
  	return 'Unknown';
  end if;
end;]]>
      </textSource>
    </function>
    <function name="queueformula" returnType="number">
      <textSource>
      <![CDATA[function QueueFormula return Number is
begin
  if :congt_status=0 then
  	return 0;
  else
  	return abs(:q_end_point-:dn_point);
  end if;
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_1Formula return char is
begin		
  	return ('Interval: '||to_char(:interval)||' mins');
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula0018" returnType="character">
      <textSource>
      <![CDATA[function CF_1FORMULA0018 return char is
begin
  return 'Equipment: '||:equipid||' - '||:CF_locdesc;
end;]]>
      </textSource>
    </function>
    <function name="title_rangeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_RANGEFormula return char is
begin
  return 'Start Date: '||to_char(:startdate,'DD/MM/YYYY');
end;]]>
      </textSource>
    </function>
    <function name="title_timeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_TIMEFormula return char is
begin
  return 'Start Time: '||substr(:starttime,1,2)||':'||substr(:starttime,3,4);
end;]]>
      </textSource>
    </function>
    <function name="title_enddateformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDDATEFormula return Char is
begin
  return 'End Date: '||to_char(:enddate,'DD/MM/YYYY');
end;]]>
      </textSource>
    </function>
    <function name="title_endtimeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDTIMEFormula return Char is
begin
  return 'End Time: '||substr(:endtime,1,2)||':'||substr(:endtime,3,4);
end;]]>
      </textSource>
    </function>
    <function name="cf_dategroupformula" returnType="character">
      <textSource>
      <![CDATA[function CF_dategroupFormula return Char is
begin
    if :cal_date is null then
  			if :fusion = '1' then
  					return 'Average';
  			elsif :fusion = '2' then
  					return '15th Percentile';
  			elsif :fusion = '3' then
  					return '85th Percentile';
  			end if;
  	else
  			return ' '||to_char(:cal_date);
  	end if;
end;]]>
      </textSource>
    </function>
    <function name="cf_lanedescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_lanedescFormula return Char is
begin
  return(case when :lane = 'ALL' then '' else 'Lane '||:lane end);
end;]]>
      </textSource>
    </function>
    <function name="cf_lanedesc1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_lanedesc1Formula return Char is
begin
    return 'Lane '||:lane1;
end;]]>
      </textSource>
    </function>
    <function name="cf_locdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_locdescFormula return Char is 
l_desc char(200);
begin
   --select loc_desc into l_desc from gis_ea_fels_attr where eqt_id = :equipid;
   select max(location_description) into l_desc from eac_equipment where eqpt_code = :equipid;
	 return l_desc;
end;]]>
      </textSource>
    </function>
    <function name="cf_fusionformula" returnType="character">
      <textSource>
      <![CDATA[function CF_fusionFormula return Char is
begin
  			if :fusion1 = '1' then
  					return 'Average';
  			elsif :fusion1 = '2' then
  					return '15th Percentile';
  			elsif :fusion1 = '3' then
  					return '85th Percentile';
  			else
  				  return '';
  			end if;
end;]]>
      </textSource>
    </function>
    <function name="cf_daysformula" returnType="character">
      <textSource>
      <![CDATA[function CF_daysFormula return Char is
l_desc char(100);	  
begin
	select 'Days: '||decode(substr(:day,1,1),'1','Sunday,','')||decode(substr(:day,2,1),'1','Monday,','')||decode(substr(:day,3,1),'1','Tuesday,','')||decode(substr(:day,4,1),'1','Wednesday,','')||decode(substr(:day,5,1),'1','Thursday,','')||decode(substr(:day,6,1),'1','Friday,','')||decode(substr(:day,7,1),'1','Saturday,','')||decode(to_char(:holiday),'1','Public Holiday,','') into l_desc from dual ;
	select substr(l_desc,1,length(trim(l_desc))-1) into l_desc from dual;
	return l_desc;

end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate versionFlags2="0" templateName=""/>
  <reportWebSettings>
  <![CDATA[]]>
  </reportWebSettings>
</report>
</rw:objects>

<html xmlns:o="urn:schemas-microsoft-com:office:office" 
xmlns:x="urn:schemas-microsoft-com:office:excel" 
xmlns="http://www.w3.org/TR/REC-html40">

<head >
<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>
<meta name=GENERATOR content="Microsoft Excel 9">
<!--
<link rel=File-List href="./EA_Speed_files/filelist.xml">
<link rel=Edit-Time-Data href="./EA_Speed_files/editdata.mso">
<link rel=OLE-Object-Data href="./EA_Speed_files/oledata.mso">
-->
<style>
<!--  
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
	mso-style-name:Normal;
    mso-protection:unlocked visible;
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
	mso-protection:unlocked visible;
	white-space:nowrap;
	mso-rotate:0;}

.x124
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-protection:unlocked visible;}

.x125
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-pattern:auto none;
	white-space:normal;
	mso-protection:unlocked visible;}

.x128
	{mso-style-parent:style0;
	mso-number-format:"0\#\#00";
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}

.x134
	{mso-style-parent:style0;
    mso-number-format:"d\\-mmm\\-yy";
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-pattern:auto none;
	white-space:normal;
	mso-protection:unlocked visible;}

.x440
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
    mso-number-format:"0\.00_ ";
	mso-protection:unlocked visible;}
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
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>18</x:ActiveRow>
       <x:ActiveCol>6</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>9210</x:WindowHeight>
  <x:WindowWidth>11355</x:WindowWidth>
  <x:WindowTopX>480</x:WindowTopX>
  <x:WindowTopY>30</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->

</head>

<body>
<h3><center>EMAS Arterial Speed Report</center></h3>
<table >
<tr>
 <th> <rw:field id="F_TITLE_SRANGE" src="TITLE_STARTDATE" nullValue="&nbsp;"> &Field </rw:field></th>
 <th> <rw:field id="F_TITLE_ERANGE" src="TITLE_ENDDATE" nullValue="&nbsp;"> &Field </rw:field></th>
</tr>
<tr>
 <th> <rw:field id="F_TITLE_STIME" src="TITLE_STARTTIME" nullValue="&nbsp;"> &Field </rw:field></th>
 <th> <rw:field id="F_TITLE_ETIME" src="TITLE_ENDTIME" nullValue="&nbsp;"> &Field </rw:field></th>
</tr>
<tr>
 <th> <rw:field id="F_TITLE_INTERVAL" src="TITLE_INTERVAL" nullValue="&nbsp;"> &Field </rw:field></th>
 <th> <rw:field id="F_TITLE_DAYS" src="CF_days" nullValue="&nbsp;"> &Field </rw:field></th>
</tr>
<tr>
 <th> <rw:field id="F_TITLE_DET" src="TITLE_DET" nullValue="&nbsp;"> &Field </rw:field></th>
</tr>
</table>
<% int line_cnt = 0;%>
<rw:foreach id="G_lane" src="G_1">
<% line_cnt = 0;%>
<table>
<tr><td></td></tr>
<tr><td><b><rw:field id="F_LANE" src="CF_lanedesc"> &Field </rw:field></b></td></tr></table>
<table border="0">
 <!--<caption><rw:field id="F_LANE" src="CF_lanedesc"> &Field </rw:field></caption> -->
 <rw:foreach id="G_time" src="G_2">
 <% if(line_cnt == 0) {%>
 <tr>
    <td class=x125 x:str > Time (hrs) </td>

    <rw:foreach id="G_Date" src="G_3">
      <td class=x134 x:str><rw:field id="F_Date" src="CF_dategroup"> &Field </rw:field></td>
    </rw:foreach>
 </tr>
 <% line_cnt = line_cnt +1 ;}%>
 <tr>
    <td class=x125 x:str><rw:field id="F_Time" src="CAL_TIME"> &Field </rw:field></td> 
    <rw:foreach id="G_Date2" src="G_3">
		<%int cnt=0;%>
        <rw:foreach id="G_Val" src="G_CAL_DATE">
				<%cnt=1;%>
               <td class=x440 x:num>
                   <rw:field id="F_Val" src="VAL" > &Field </rw:field>
               </td>
        </rw:foreach>
		<%if(cnt==0){%>
		<td class=x125 >&nbsp;</td>
		<%}%>	
    </rw:foreach>    
 </tr>
 </rw:foreach> 

</table>
</rw:foreach>

<% if((request.getParameter("type")).equals("ONE")){%> 
<table><tr><td>&nbsp;</td></tr>
<tr><td><b>Summary</b></td></tr></table>
<% line_cnt = 0;%>
<table border="1" cellpadding=0 cellspacing=0>
<!--<caption> <b>Summary</b> </caption>-->

    <rw:foreach id="G_time2" src="G_4">
	 <% if(line_cnt == 0) {%>
      <tr>
         <td class=x125 x:str rowspan="2"> Time (hrs) </td>
		 <td class=x125><table><tr>
         <rw:foreach id="G_fusion1" src="G_6">
		        <td class=x125 x:str> <rw:field id="F_fusiondesc" src="CF_fusion"> &Field </rw:field> </td>
         </rw:foreach> 
		 </tr></table></td>
      </tr>
      <tr><td class=x125><table border="1" cellpadding=0 cellspacing=0><tr>
            <rw:foreach id="G_fusion2" src="G_6">  
               <td class=x125><table><tr> 
               <rw:foreach id="G_lane2" src="G_5">
                  <td class=x125 x:str><rw:field id="F_Lane2" src="CF_lanedesc1"> &Field </rw:field></td>
               </rw:foreach>
               </tr></table></td>
            </rw:foreach> 
          </tr></table></td>
      </tr>
	 <% line_cnt = line_cnt +1 ;}%>
      <tr>
               <td class=x125 x:str><rw:field id="F_Time2" src="CAL_TIME1"> &Field </rw:field></td> 
               <td class=x125><table border="1" cellpadding=0 cellspacing=0><tr>
                 <rw:foreach id="G_fusion3" src="G_6">  
			         <td class=x125><table><tr> 
                  <rw:foreach id="G_lane3" src="G_5">
                      <rw:foreach id="G_ValSum" src="G_CAL_TIME1">
                         <td class=x440 x:num>
                           <rw:field id="F_Val2" src="VAL1" > &Field </rw:field>
                         </td>
                      </rw:foreach>
                  </rw:foreach>
                     </tr></table></td>
                  </rw:foreach>
              </tr></table></td>
      </tr>
    </rw:foreach> 

 </table>
<%}%>


<% if(request.getParameter("showir").equals("1")){%> 
<table><tr><td>&nbsp;</td></tr></table>   

<table  border="1">
<caption> <b>IR Summary</b> </caption>
 <!-- Header -->
  <tr>
   <th class=x125 > Date </th>
   <th class=x125 > Start Time </th>
   <th class=x125 > End Time </th>
   <th class=x125 > IR ID </th>
   <th class=x125 > Type </th>
   <th class=x125 > Start Point </th>
   <th class=x125 > End Point </th>
   <th class=x125 > Queue Length </th>
  </tr>
 <!-- Body -->
  <rw:foreach id="RGDISPLAYCOL1871" src="G_DISPLAY_COL1">
   <tr>
    <td class=x134 x:str ><rw:field id="FDISPLAYCOL187" src="DISPLAY_COL1" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:str ><rw:field id="FDISPLAYCOL287" src="DISPLAY_COL2" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:str ><rw:field id="FDISPLAYCOL387" src="DISPLAY_COL3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:num ><rw:field id="FIRID87" src="IR_ID" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:str ><rw:field id="FIRTYPE87" src="IR_TYPE" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:num ><rw:field id="FUPPOINT87" src="UP_POINT" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:num ><rw:field id="FDNPOINT87" src="DN_POINT" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:num ><rw:field id="FQueue87" src="Queue" nullValue="&nbsp;"> &Field </rw:field></td>
   </tr>
  </rw:foreach>
</table>
<%}%>

</body>
</html>


</rw:report> 

