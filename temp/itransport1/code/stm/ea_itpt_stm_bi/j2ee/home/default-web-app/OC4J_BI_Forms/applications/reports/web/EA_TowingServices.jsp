<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>

<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_TowingServices" DTDVersion="9.0.2.0.10"
 beforeParameterFormTrigger="beforepform"
 afterParameterFormTrigger="afterpform" beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EA_TOWINGSERVICES" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SELECTEDDATE" datatype="date" width="10"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[select rownum, IR_ID, ELS_ID, 
(case when loc_type = 3 then DIR_DESC else null end)  DIR_DESC,
(case when loc_type = 3 then DN_POINT else null end)  DN_POINT, TYPE,  
(case when loc_type = 3 then ROAD_NAME else up_node_desc end) ROAD_NAME,
TOWED_VEH_NO,TOWED_VEH_CAT   
 
from (


SELECT distinct HIST_IR.IR_ID, HIST_IR.ELS_ID1||decode(HIST_IR.ELS_ID2,0,NULL,','|| HIST_IR.ELS_ID2) ELS_ID, hist_ir.up_node_desc, hist_ir.loc_type,  
decode(upper(substr(trim(ir_dir.dir_desc),1,7)),'TOWARDS',
substr(trim(ir_dir.dir_desc),8),trim(ir_dir.dir_desc)) DIR_DESC,
 HIST_IR.DN_POINT, HIST_IR.TYPE,  HIST_IR.ROAD_NAME, 
HIST_TOW.TOWED_VEH_NO, HIST_TOW.TOWED_VEH_CAT, HIST_TOW.TC_REPORT_NO  

 FROM HIST_TOW, HIST_IR, IR_DIR   

 WHERE HIST_TOW.IR_ID = HIST_IR.IR_ID     
 and HIST_IR.TYPE in (0,3,14)   
 and lower(HIST_IR.ROAD_NAME)  = lower(IR_DIR.eway_name(+))    
 and HIST_IR.DIR = IR_DIR.dir_id(+)           
 and trunc(HIST_IR.START_TIME) = :P_selecteddate  
 and hist_tow.towing_type = 0  
 and hist_ir.loc_type in (3)    
 order by HIST_IR.IR_ID 
)           ]]>
      </select>
      <displayInfo x="0.84790" y="0.58337" width="0.70129" height="0.19995"/>
      <group name="G_IR_ID">
        <displayInfo x="0.48572" y="1.52283" width="1.46606" height="2.13965"
        />
        <dataItem name="ROAD_NAME" datatype="vchar2" columnOrder="22"
         width="200" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Road Name">
          <dataDescriptor expression="ROAD_NAME"
           descriptiveExpression="ROAD_NAME" order="7" width="200"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOWED_VEH_NO" datatype="vchar2" columnOrder="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Towed Veh No">
          <dataDescriptor expression="TOWED_VEH_NO"
           descriptiveExpression="TOWED_VEH_NO" order="8" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOWED_VEH_CAT" oracleDatatype="number"
         columnOrder="21" width="22" defaultWidth="40000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Towed Veh Cat">
          <dataDescriptor expression="TOWED_VEH_CAT"
           descriptiveExpression="TOWED_VEH_CAT" order="9"
           oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DN_POINT" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dn Point">
          <dataDescriptor expression="DN_POINT"
           descriptiveExpression="DN_POINT" order="5" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="dir_desc" datatype="vchar2" columnOrder="18"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Decode Upper Substr Trim Ir Di">
          <xmlSettings xmlTag="DECODE_UPPER_SUBSTR_TRIM_IR_DI"/>
          <dataDescriptor expression="DIR_DESC"
           descriptiveExpression="DIR_DESC" order="4" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TYPE" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Type">
          <dataDescriptor expression="TYPE" descriptiveExpression="TYPE"
           order="6" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ROWNUM" oracleDatatype="number" columnOrder="14"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum" valueIfNull="0">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID" datatype="vchar2" columnOrder="13" width="81"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id" valueIfNull="NULL">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="3" width="81"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="12"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id" valueIfNull="0">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="2" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_cause" source="cf_causeformula" datatype="character"
         width="50" precision="10" defaultWidth="100000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Cause" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <summary name="CountIR_IDPerReport" source="IR_ID" function="count"
     precision="8" reset="report" compute="report" defaultWidth="100000"
     defaultHeight="10000" columnFlags="552" defaultLabel="Count:"
     valueIfNull="0">
      <displayInfo x="0.96436" y="0.09363" width="0.79993" height="0.19995"/>
    </summary>
  </data>
  
  <programUnits>
    <function name="cf_causeformula" returnType="character">
      <textSource>
      <![CDATA[function CF_causeFormula return varChar2 is

l_acc_type number(2);
l_bd_type  number(2);
l_una_type number(2);
l_desc varchar2(50);

begin
	case :type  
	when 0 then --or :type=3 then 
  begin
  	select acc_type into l_acc_type from hist_ir_acc    
  	where ir_id=:IR_ID;
  	
  	select acc_type_desc into l_desc 
  	from ir_accident_type
  	where acc_type_id=l_acc_type;
    
    return(l_desc);
    	
  	exception
  	when others then
  			l_desc := 'Undefined Acc type';	
  				return(l_desc);
  END;
  
 when 3 then	
  BEGIN
  	select breakdown_type into l_bd_type from hist_ir_breakdown     
  	where ir_id=:IR_ID;
  
  	select breakdown_type_desc into l_desc 
  	from ir_breakdown_type
  	where breakdown_type_id= l_bd_type;
  	
  	return(l_desc);
  	
  	exception
  	when others then
  			l_desc:='Undefined BD type';
  				return(l_desc);
  	
  	end;	
 	else 
 				l_desc:='Unattended';
  				return(l_desc);
 	
 -- else
 -- 	l_desc:='exception2';
 -- 	return(l_desc);	
  --end if; 
 end case;
end;]]>
      </textSource>
    </function>
    <function name="beforepform">
      <textSource>
      <![CDATA[function BeforePForm return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="afterpform">
      <textSource>
      <![CDATA[function AfterPForm return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate versionFlags2="0" minFontPoints="0" templateName="rwbeige"/>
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
        
.common, .highlight, .number_format, .weight_bold, .highlight_bold{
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
}

.highlight, .highlight_bold{
    background:#FFFFB3;
    mso-pattern:auto none;
}


.number_format{
    mso-number-format:"0\.0 ";
}

.weight_bold, .highlight_bold{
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
  <td colspan=9 class=title_heading width=628 style='width:471pt'>EMAS Arterial Towing Services &nbsp;&nbsp;<rw:field id="sdate1" src="P_SELECTEDDATE"> &Field </rw:field></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
</table>

<!-- HEADER COLUMNS -->
<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>
 <col width=64 style='width:48pt'>
 <col width=130 style='mso-width-source:userset;mso-width-alt:4754;width:98pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:3657;width:75pt'>
 <col width=95 style='mso-width-source:userset;mso-width-alt:3474;width:71pt'>
 <col width=64 span=3 style='width:48pt'>
 <col width=111 style='mso-width-source:userset;mso-width-alt:4059;width:83pt'>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan=2 class=weight_bold width=130 style='width:50pt'>S/No</td>
  <td rowspan=1 colspan ="2" class=weight_bold width=100 style='width:130pt'>Report No</td>
  <td rowspan=2 class=weight_bold width=95 style='width:200pt'>Vehicle No</td>
  <td rowspan=2 class=weight_bold width=95 style='width:100pt'>Vehicle Category</td>
  <td rowspan=1 colspan ="3" class=weight_bold width=100 style='width:86pt'>Location</td>
  <td rowspan=2 class=weight_bold width=100 style='border-right:.5pt solid black; width:452pt'>Cause</td>
 </tr>
 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td class=weight_bold width=64 style='width:90pt'>IR</td>
  <td class=weight_bold width=64 style='width:130pt'>ELS</td>
  <td class=weight_bold width=64 style='width:90pt'>EMAS Arterial</td>
  <td class=weight_bold width=111 style='width:90pt'>KM</td>
  <td class=weight_bold width=111 style='width:90pt'>Towards</td>
 </tr>

<rw:foreach id="g1_foreach" src="G_IR_ID">

 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td>
  <td class=highlight><rw:field id="row_num" src="ROWNUM"> &Field </rw:field>&nbsp;</td>
  <td class=highlight><rw:field id="ir_id" src="IR_ID"> &Field </rw:field>&nbsp;</td>
  <td class=highlight><rw:field id="els_id" src="ELS_ID"> &Field </rw:field>&nbsp;</td>
  <td class=highlight x:num><rw:field id="vehicle_nod" src="TOWED_VEH_NO"> &Field </rw:field></td>
  <td class=highlight x:num><rw:field id="vehicle_cat" src="TOWED_VEH_CAT"> &Field </rw:field></td>
  <td class=highlight x:num><rw:field id="road_name" src="ROAD_NAME"> &Field </rw:field></td>
  <td class=highlight x:num><rw:field id="dn_point" src="DN_POINT"> &Field </rw:field></td>
  <td class=highlight x:num><rw:field id="dir_desc" src="dir_desc"> &Field </rw:field></td>
  <td class=highlight x:num><rw:field id="cause" src="CF_cause"> &Field </rw:field></td>
 </tr>
</rw:foreach>
</table>

<table>
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=highlight_bold></td>
  <td colspan=2 rowspan =1 class=highlight_bold>Total No of Vehicles Towed</td>
  <td colspan=1 class=highlight_bold><rw:field id="totalIR" src="CountIR_IDPerReport"> &Field </rw:field> </td>
  <td colspan=5 class=highlight_bold x:num></td>
 </tr>
</table>

</body>
</html>

<!--
</rw:report> 
-->
