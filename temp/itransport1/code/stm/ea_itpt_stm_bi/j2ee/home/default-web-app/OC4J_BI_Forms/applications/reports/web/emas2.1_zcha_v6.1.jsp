<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel"%>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="emas21" DTDVersion="9.0.2.0.0">
  <xmlSettings xmlTag="EMAS2.1_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SELECTEDMONTH" datatype="date" width="40"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SELECTEDROAD" datatype="character" width="40"
     initialValue="AYE" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SELECTEDSDATE" datatype="character" width="40"
     precision="10" initialValue="20060501" defaultWidth="0" defaultHeight="0"
    />
    <userParameter name="P_SELECTEDEDATE" datatype="character" width="40"
     precision="10" initialValue="20060510" defaultWidth="0" defaultHeight="0"
    />
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[select rownum, date_time,ir_id,els_id,rdwk,obs,misc,called,arrived,resp_time,departure,clear_time, detail
from (
SELECT
to_char(EMAS21.DATE_TIME,'dd/mm/yyyy') date_time, 
EMAS21.IR_ID, EMAS21.ELS_ID, 
EMAS21.RDWK,EMAS21.OBS, EMAS21.MISC, 
to_char(EMAS21.CALLED,'hh24:mi') called, 
to_char(EMAS21.ARRIVED, 'hh24:mi') arrived,
round((trunc(EMAS21.ARRIVED,'MI')-trunc(EMAS21.CALLED,'MI'))*1440)  resp_time,
to_char(EMAS21.DEPARTURE,'hh24:mi') departure, 
round((trunc(EMAS21.DEPARTURE,'MI')-trunc(EMAS21.ARRIVED,'MI'))*1440) clear_time, 
EMAS21.DETAIL 
FROM EMAS21 
--where to_char(date_time,'yyyymm')=:p_selectedmonth
where date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
and eway_name=:p_selectedroad
order by date_time,ir_id
)
]]>
      </select>
      <displayInfo x="0.85425" y="0.26050" width="0.69995" height="0.19995"/>
      <group name="G_rownum">
        <displayInfo x="0.40613" y="0.70837" width="1.82642" height="3.33594"
        />
        <dataItem name="DETAIL" datatype="vchar2" columnOrder="27" width="200"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="DETAIL" descriptiveExpression="DETAIL"
           order="13" width="200"/>
        </dataItem>
        <dataItem name="rownum" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
        </dataItem>
        <dataItem name="date_time" datatype="vchar2" columnOrder="16"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="2" width="10"/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="110000" defaultHeight="10000">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
        </dataItem>
        <dataItem name="ELS_ID" datatype="vchar2" columnOrder="18" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="4" width="20"/>
        </dataItem>
        <dataItem name="RDWK" datatype="character" oracleDatatype="aFixedChar"
         columnOrder="19" width="1" defaultWidth="10000" defaultHeight="10000">
          <dataDescriptor expression="RDWK" descriptiveExpression="RDWK"
           order="5" oracleDatatype="aFixedChar" width="1"/>
        </dataItem>
        <dataItem name="OBS" datatype="character" oracleDatatype="aFixedChar"
         columnOrder="20" width="1" defaultWidth="10000" defaultHeight="10000">
          <dataDescriptor expression="OBS" descriptiveExpression="OBS"
           order="6" oracleDatatype="aFixedChar" width="1"/>
        </dataItem>
        <dataItem name="MISC" datatype="character" oracleDatatype="aFixedChar"
         columnOrder="21" width="1" defaultWidth="10000" defaultHeight="10000">
          <dataDescriptor expression="MISC" descriptiveExpression="MISC"
           order="7" oracleDatatype="aFixedChar" width="1"/>
        </dataItem>
        <dataItem name="called" datatype="vchar2" columnOrder="22" width="5"
         defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="8" width="5"/>
        </dataItem>
        <dataItem name="arrived" datatype="vchar2" columnOrder="23" width="5"
         defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="9" width="5"/>
        </dataItem>
        <dataItem name="resp_time" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="RESP_TIME"
           descriptiveExpression="RESP_TIME" order="10"
           oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <dataItem name="departure" datatype="vchar2" columnOrder="25"
         width="5" defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="DEPARTURE"
           descriptiveExpression="DEPARTURE" order="11" width="5"/>
        </dataItem>
        <dataItem name="clear_time" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="CLEAR_TIME"
           descriptiveExpression="CLEAR_TIME" order="12"
           oracleDatatype="number" width="22" scale="-127"/>
        </dataItem>
        <formula name="CF_rdwk" source="cf_rdwkformula" datatype="number"
         width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_obs" source="cf_obsformula" datatype="number"
         width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_misc" source="cf_miscformula" datatype="number"
         width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_total" source="cf_totalformula" datatype="number"
         width="20" precision="10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <summary name="ave_clear_time" source="clear_time" function="average"
     width="20" precision="10" reset="report" compute="report">
      <displayInfo x="2.59375" y="3.44812" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="ave_resp_time" source="resp_time" function="average"
     width="20" precision="10" reset="report" compute="report">
      <displayInfo x="2.60413" y="3.16663" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_clear" source="clear_time" function="sum" width="20"
     precision="10" reset="report" compute="report">
      <displayInfo x="2.61450" y="2.80212" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_resp" source="resp_time" function="sum" width="20"
     precision="10" reset="report" compute="report">
      <displayInfo x="2.62500" y="2.47925" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_total" source="CF_total" function="sum" width="20"
     precision="10" reset="report" compute="report">
      <displayInfo x="2.64587" y="1.30225" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_obs" source="CF_obs" function="sum" width="20"
     precision="10" reset="report" compute="report">
      <displayInfo x="2.64587" y="1.89587" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_misc" source="CF_misc" function="sum" width="20"
     precision="10" reset="report" compute="report">
      <displayInfo x="2.64600" y="2.19812" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_rdwk" source="CF_rdwk" function="sum" width="20"
     precision="10" reset="report" compute="report">
      <displayInfo x="2.65625" y="1.60413" width="0.79993" height="0.19995"/>
    </summary>
    <placeholder name="CP_ltresp12_p" datatype="number" width="20"
     precision="10">
      <displayInfo x="4.26038" y="1.93750" width="1.08337" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_veh_moveoff" datatype="number" width="20"
     precision="10">
      <displayInfo x="4.26050" y="2.33337" width="1.04163" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_ltresp15_p" datatype="number" width="20"
     precision="10">
      <displayInfo x="4.28125" y="1.66663" width="1.06250" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_gtresp15" datatype="number" width="20"
     precision="10">
      <displayInfo x="4.29163" y="1.10437" width="1.08337" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_gtresp12" datatype="number" width="20"
     precision="10">
      <displayInfo x="4.29163" y="1.38538" width="1.06250" height="0.19995"/>
    </placeholder>
    <formula name="CF_Calculation" source="cf_calculationformula"
     datatype="number" width="20" precision="10" breakOrder="none">
      <displayInfo x="4.70825" y="0.77063" width="1.52087" height="0.23975"/>
    </formula>
    <placeholder name="CP_ltclear12_P" datatype="number" width="20"
     precision="10">
      <displayInfo x="5.49988" y="1.94788" width="1.05225" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_ltclear15_P" datatype="number" width="20"
     precision="10">
      <displayInfo x="5.51038" y="1.68750" width="1.03125" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_gtclear15" datatype="number" width="20"
     precision="10">
      <displayInfo x="5.52075" y="1.11462" width="1.04175" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_gtclear12" datatype="number" width="20"
     precision="10">
      <displayInfo x="5.53137" y="1.40637" width="0.99988" height="0.19995"/>
    </placeholder>
  </data>
  <programUnits>
    <function name="cf_rdwkformula" returnType="number">
      <textSource>
      <![CDATA[function CF_rdwkFormula return Number is
l_rdwk number;
begin
	
  select decode(:rdwk,null,0,1) into l_rdwk from dual;
  return(l_rdwk);
   
end;
]]>
      </textSource>
    </function>
    <function name="cf_obsformula" returnType="number">
      <textSource>
      <![CDATA[function CF_obsFormula return Number is
  l_obs number;
begin
	
  select decode(:obs,null,0,1) into l_obs from dual;
  return(l_obs);
end;]]>
      </textSource>
    </function>
    <function name="cf_miscformula" returnType="number">
      <textSource>
      <![CDATA[function CF_miscFormula return Number is
  l_misc number;
begin
	
  select decode(:misc,null,0,1) into l_misc from dual;
  return(l_misc);
end;]]>
      </textSource>
    </function>
    <function name="cf_totalformula" returnType="number">
      <textSource>
      <![CDATA[function CF_totalFormula return Number is
begin
  return(:cf_rdwk+:cf_obs+:cf_misc);
  
end;]]>
      </textSource>
    </function>
    <function name="cf_calculationformula" returnType="number">
      <textSource>
      <![CDATA[function CF_CalculationFormula return Number is

 l_clear_total int;
 l_resp_total  int;
 l_cnt				 int;
 	
begin
	
	--calculate total no of road_work, obstacles and miscellaneous(datalist 15)
 	select count(*) into l_resp_total
 	from emas21
 	where eway_name=:p_selectedroad
 --	and to_char(date_time,'yyyymm')=:p_selectedmonth
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
 	and arrived-called>=0;
 	
 	--and arrived is not null;

  select count(*) into l_clear_total
 	from emas21
 	where eway_name=:p_selectedroad
 	--and   to_char(date_time,'yyyymm')=:p_selectedmonth
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
 	and		departure-arrived>=0;
 	
  --calculate total no of cases whose response time > 15 mins(datalist 18)
 	select count(*) into :cp_gtresp15
 	from emas21
 	where eway_name=:p_selectedroad
 --	and to_char(date_time,'yyyymm')=:p_selectedmonth
  and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
 	and round((trunc(ARRIVED,'MI')-trunc(CALLED,'MI'))*1440)>15;
 	
  --calculate total no of cases whose clearance time > 15 mins
  select count(*) into :cp_gtclear15
 	from emas21
 	where eway_name=:p_selectedroad
 	--and to_char(date_time,'yyyymm')=:p_selectedmonth
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
 	and round((trunc(DEPARTURE,'MI')-trunc(ARRIVED,'MI'))*1440)>15;
 	
 		
 	--calculate total no of cases whose response time > 12 mins
 	select count(*) into :cp_gtresp12
 	from emas21
 	where eway_name=:p_selectedroad
 	--and to_char(date_time,'yyyymm')=:p_selectedmonth
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
 	and round((trunc(ARRIVED,'MI')-trunc(CALLED,'MI'))*1440)>12;
 	
 	
 	--calculate total no of cases whose clearance time > 12 mins
  select count(*) into :cp_gtclear12
 	from emas21
 	where eway_name=:p_selectedroad
 	--and to_char(date_time,'yyyymm')=:p_selectedmonth
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
 	and round((trunc(DEPARTURE,'MI')-trunc(ARRIVED,'MI'))*1440)>12;
 	
 	 	
  if l_resp_total>0 then
	 	select count(*)/l_resp_total  into :cp_ltresp15_p
	  from	emas21
	 	where eway_name=:p_selectedroad
	 	--and		to_char(date_time,'yyyymm')=:p_selectedmonth
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
	 	and		round((trunc(ARRIVED,'MI')-trunc(CALLED,'MI'))*1440)<=15;
	 	
	 	
   	select count(*)/l_resp_total  into :cp_ltresp12_p
	  from	emas21
	 	where eway_name=:p_selectedroad
	 	--and		to_char(date_time,'yyyymm')=:p_selectedmonth
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
	 	and		round((trunc(ARRIVED,'MI')-trunc(CALLED,'MI'))*1440)<=12;
	 	
	 	
  
  else
  	:cp_ltresp15_p:=0;
  	:cp_ltresp12_p:=0;
  
  end if;
  
 	if l_clear_total>0 then
	 	select count(*)/l_clear_total  into :cp_ltclear15_p
	  from	emas21
	 	where eway_name=:p_selectedroad
	 	--and		to_char(date_time,'yyyymm')=:p_selectedmonth
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
	 	and	 round((trunc(DEPARTURE,'MI')-trunc(ARRIVED,'MI'))*1440)<=15;
	 	
	 	
   	select count(*)/l_clear_total  into :cp_ltclear12_p
	  from	emas21
	 	where eway_name=:p_selectedroad
	 	--and		to_char(date_time,'yyyymm')=:p_selectedmonth
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
	 	and	 round((trunc(DEPARTURE,'MI')-trunc(ARRIVED,'MI'))*1440)<=12;
	 	
	 else
  	:cp_ltclear15_p:=0;
  	:cp_ltclear12_p:=0;
  end if;
  
 	select count(*) into :cp_veh_moveoff  
 	from emas21
 	where eway_name=:p_selectedroad
 	--and to_char(date_time,'yyyymm')=:p_selectedmonth
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')
 	and arrived is null;
 	--and (departure is null or arrived is null);

return(1);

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
<link rel=File-List href="./emas2.1_zcha_files/filelist.xml">
<link rel=Edit-Time-Data href="./emas2.1_zcha_files/editdata.mso">
<link rel=OLE-Object-Data href="./emas2.1_zcha_files/oledata.mso">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author>jason</o:Author>
  <o:LastAuthor>Zhang ChunHua</o:LastAuthor>
  <o:Created>2002-09-03T03:51:20Z</o:Created>
  <o:LastSaved>2004-02-25T14:37:40Z</o:LastSaved>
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
	{margin:.98in .16in .98in .16in;
	mso-header-margin:.51in;
	mso-footer-margin:.51in;}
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
	font-family:Arial, sans-serif;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	mso-generic-font-family:auto;
	mso-font-charset:0;
	border:none;
	mso-protection:unlocked visible;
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
	mso-protection:unlocked visible;
	white-space:nowrap;
	mso-rotate:0;}
.xl28
	{mso-style-parent:style0;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl29
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl30
	{mso-style-parent:style0;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl31
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl32
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl33
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;
	white-space:normal;}
.xl34
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;
    white-space:normal;}
.xl35
	{mso-style-parent:style0;
	mso-number-format:"Short Date";
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl36
	{mso-style-parent:style0;
	mso-number-format:"Short Time";
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl37
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl38
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;
	white-space:normal;}
.xl39
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl40
	{mso-style-parent:style0;
	mso-number-format:"\@";
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl41
	{mso-style-parent:style0;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl42
	{mso-style-parent:style0;
	mso-number-format:"\@";
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl43
	{mso-style-parent:style0;
	text-align:left;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl44
	{mso-style-parent:style0;
	text-align:left;
	vertical-align:middle;
	mso-protection:unlocked visible;
	padding-left:108px;
	mso-char-indent-count:9;}
.xl45
	{mso-style-parent:style0;
	font-size:24.0pt;
	font-weight:700;
	text-decoration:underline;
	text-underline-style:single;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl46
	{mso-style-parent:style0;
	font-size:24.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl47
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl48
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl49
	{mso-style-parent:style0;
	text-align:center-across;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl50
	{mso-style-parent:style0;
	text-align:center-across;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl51
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl52
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;
	white-space:normal;}
.xl53
	{mso-style-parent:style0;
	mso-number-format:"Short Date";
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl54
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl55
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl56
	{mso-style-parent:style0;
    mso-number-format:"0\.0_ ";	
    font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl57
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl58
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl59
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl60
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl61
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl62
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl63
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl64
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl65
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl66
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;
	white-space:normal;}
.xl67
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl68
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl69
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl70
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl71
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;
	white-space:normal;}
.xl72
	{mso-style-parent:style0;
	color:#003366;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl73
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl74
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl75
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"0\.0%";
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl76
	{mso-style-parent:style0;
	font-size:14.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
    border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:none;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl77
	{mso-style-parent:style0;
	text-align:left;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl78
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl79
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl80
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl81
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl82
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl83
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl84
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl85
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl86
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl87
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl88
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>ELS-Others</x:Name>
    <x:WorksheetOptions>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:PaperSizeIndex>9</x:PaperSizeIndex>
      <x:HorizontalResolution>-4</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
      <x:RowColHeadings/>
     </x:Print>
     <x:CodeName>Sheet13</x:CodeName>
     <x:Zoom>85</x:Zoom>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>23</x:ActiveRow>
       <x:ActiveCol>10</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
    <x:Sorting>
     <x:Sort>Column A</x:Sort>
    </x:Sorting>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>6030</x:WindowHeight>
  <x:WindowWidth>11340</x:WindowWidth>
  <x:WindowTopX>360</x:WindowTopX>
  <x:WindowTopY>45</x:WindowTopY>
  <x:AcceptLabelsInFormulas/>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
 <x:ExcelName>
  <x:Name>_FilterDatabase</x:Name>
  <x:visible/>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!$A$1:$M$14</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>ACTION</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>ARR</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>CALL</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>CAT</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>CAUSE</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>CLEAR</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Clearance</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Clearance</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>DATE</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Details</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Details</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>ELS</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_CodePage</x:Name>
  <x:visible/>
  <x:Formula>=1252</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Control</x:Name>
  <x:visible/>
  <x:Formula>={&quot;'ELS-Others'!$K$14:$L$22&quot;}</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Description</x:Name>
  <x:visible/>
  <x:Formula>=&quot;&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Email</x:Name>
  <x:visible/>
  <x:Formula>=&quot;&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Header</x:Name>
  <x:visible/>
  <x:Formula>=&quot;ELS-Others&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LastUpdate</x:Name>
  <x:visible/>
  <x:Formula>=&quot;27/08/2003&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LineAfter</x:Name>
  <x:visible/>
  <x:Formula>=FALSE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LineBefore</x:Name>
  <x:visible/>
  <x:Formula>=FALSE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Name</x:Name>
  <x:visible/>
  <x:Formula>=&quot;Land Transport Authority&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OBDlg2</x:Name>
  <x:visible/>
  <x:Formula>=TRUE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OBDlg4</x:Name>
  <x:visible/>
  <x:Formula>=TRUE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OS</x:Name>
  <x:visible/>
  <x:Formula>=0</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_PathFile</x:Name>
  <x:visible/>
  <x:Formula>=&quot;C:\WINNT\Profiles\Administrator\Personal\MyHTML.htm&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Title</x:Name>
  <x:visible/>
  <x:Formula>=&quot;emas2&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Misc</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Misc</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Month</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Obstacle</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Obstacle</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Other</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Other</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Rdwork</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Rdwork</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Res</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Response</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Response</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
</xml><![endif]-->
</head>

<body link=blue vlink=purple class=xl28>

<table x:str border=0>

<col class=xl30 width=68 style='mso-width-source:userset;mso-width-alt:2486;
 width:51pt'>
 <col class=xl28 width=103 style='mso-width-source:userset;mso-width-alt:3766;
 width:77pt'>
 <col class=xl28 width=148 style='mso-width-source:userset;mso-width-alt:5412;
 width:111pt'>
 <col class=xl28 width=91 style='mso-width-source:userset;mso-width-alt:3328;
 width:68pt'>
 <col class=xl28 width=89 style='mso-width-source:userset;mso-width-alt:3254;
 width:67pt'>
 <col class=xl28 width=82 style='mso-width-source:userset;mso-width-alt:2998;
 width:62pt'>
 <col class=xl29 width=87 style='mso-width-source:userset;mso-width-alt:3181;
 width:65pt'>
 <col class=xl28 width=80 style='mso-width-source:userset;mso-width-alt:2925;
 width:60pt'>
 <col class=xl28 width=89 style='mso-width-source:userset;mso-width-alt:3254;
 width:67pt'>
 <col class=xl28 width=99 style='mso-width-source:userset;mso-width-alt:3620;
 width:74pt'>
 <col class=xl28 width=85 style='mso-width-source:userset;mso-width-alt:3108;
 width:64pt'>
 <col class=xl28 width=92 style='mso-width-source:userset;mso-width-alt:3364;
 width:69pt'>
 <col class=xl28 width=600 style='mso-width-source:userset;width:400pt;'>
 
 <tr class=xl28 height=31 style='mso-height-source:userset;height:23.25pt'>
  <td colspan=13 height=31 class=xl76 width=1252 style='height:23.25pt;
  width:939pt'> ELS - Other Information  <rw:field id="field" src="P_SELECTEDROAD"> &Field </rw:field>  <rw:field id="field1" src="P_SELECTEDMONTH"> &Field </rw:field></td>
  <td class=xl28 width=60 style='width:45pt'></td>
 </tr>
 <tr class=xl28 height=28 style='mso-height-source:userset;height:21.0pt'>
  <td colspan=13 height=28 class=xl77 style='height:21.0pt'>Road Works /
  Obstacle / Miscellaneous etc</td>
  <td class=xl28></td>
 </tr>
 <tr class=xl47 height=20 style='mso-height-source:userset;height:15.0pt'>
  <td rowspan=3 height=66 class=xl56 style='height:49.5pt;border-top:none'>S/N</td>
  <td rowspan=3 class=xl57 style='border-top:none'>Date</td>
  <td rowspan=3 class=xl57 style='border-top:none'>ELS_ID</td>
  <td rowspan=3 class=xl58 style='border-bottom:.5pt solid black;border-top:
  none'>IR</td>
  <td colspan=3 class=xl59 style='border-right:.5pt solid black;border-left:
  none'>IR Type</td>
  <td colspan=5 rowspan=2 class=xl62 style='border-right:.5pt solid black;
  border-bottom:.5pt solid black'>Time EMAS TC</td>
  <td rowspan=3 class=xl88 style='border-bottom:.5pt solid black;border-top:
  none'>Description / Details</td>
  <td class=xl47></td>
 </tr>
 <tr class=xl47 height=21 style='mso-height-source:userset;height:15.75pt'>
  <td rowspan=2 height=46 class=xl66 width=89 style='border-bottom:.5pt solid black;
  height:34.5pt;width:67pt' x:str="Road Work ">Road Work </td>
  <td rowspan=2 class=xl66 width=82 style='border-bottom:.5pt solid black;
  width:62pt'>Obstacle</td>
  <td rowspan=2 class=xl65 style='border-bottom:.5pt solid black'>Misc</td>
  <td class=xl47></td>
 </tr>
 <tr class=xl47 height=25 style='mso-height-source:userset;height:18.75pt'>
  <td height=25 class=xl57 style='height:18.75pt;border-top:none;border-left:
  none'>Called</td>
  <td class=xl57 style='border-top:none;border-left:none'>Arrived</td>
  <td class=xl57 style='border-top:none;border-left:none'>Cleared</td>
  <td class=xl57 style='border-top:none;border-left:none'>Response</td>
  <td class=xl57 style='border-top:none;border-left:none'>Clearance</td>
  <td class=xl47></td>
 </tr>

<rw:foreach id="g_rownum" src="g_rownum">

 <tr class=xl29 height=25 style='mso-height-source:auto'>
  <td height=25 class=xl31 style='height:18.75pt;border-top:none' x:num><rw:field id="SN" src="Rownum"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="IRdate" src="date_time"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="ELS" src="ELS_ID"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none' x:num><rw:field id="IR" src="IR_ID"> &Field </rw:field></td>
  <td class=xl33 width=89 style='border-left:none;width:67pt'><rw:field id="Rdwork" src="rdwk"> &Field </rw:field></td>
  <td class=xl33 width=82 style='border-left:none;width:62pt'><rw:field id="Obs" src="obs"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none'><rw:field id="Misc" src="misc"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Called" src="called"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Arrived" src="Arrived"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Cleared" src="Departure"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Response" src="Resp_time"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Clearance" src="clear_time"> &Field </rw:field></td>
  <td class=xl34 ><rw:field id="Comments" src="detail"> &Field </rw:field></td>
 </tr>
 
</rw:foreach>

<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 height=24 class=xl59 style='border-right:.5pt solid black;
  height:18.0pt'>SUB-TOTAL</td>
  <td class=xl56 style='border-top:none;border-left:none' x:num><rw:field id="cs_rdwk" src="cs_rdwk"> &Field </rw:field></td>
  <td class=xl56 style='border-top:none;border-left:none' x:num><rw:field id="cs_obs" src="cs_obs"> &Field </rw:field></td>
  <td class=xl56 style='border-top:none;border-left:none' x:num><rw:field id="cs_misc" src="cs_misc"> &Field </rw:field></td>
  <td colspan=3 class=xl86 style='border-right:.5pt solid black;border-left:
  none'>Total</td>
  <td class=xl56 style='border-top:none;border-left:none' x:num><rw:field id="cs_resp" src="cs_resp"> &Field </rw:field></td>
  <td class=xl56 style='border-top:none;border-left:none' x:num><rw:field id="cs_clear" src="cs_clear"> &Field </rw:field></td>

  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'></td>
</tr>

<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 rowspan=6 height=144 class=xl59 style='border-right:.5pt solid black;
  height:108.0pt' x:str="TOTAL ">TOTAL </td>
  <td colspan=3 rowspan=6 class=xl80 style='border-right:.5pt solid black;
  border-bottom:.5pt solid black' x:num><rw:field id="cs_total" src="cs_total"> &Field </rw:field></td>
  <td colspan=3 class=xl86 style='border-right:.5pt solid black;border-left:
  none'>Response &amp; Clearance &gt; 15 mins</td>
  <td class=xl56 style='border-top:none;border-left:none' x:num><rw:field id="cp_gtresp15" src="cp_gtresp15"> &Field </rw:field></td>
  <td class=xl56 style='border-top:none;border-left:none' x:num><rw:field id="cp_gtclear15" src="cp_gtclear15"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'></td>
 </tr>
 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;
  height:18.0pt;border-left:none'>Response &amp; Clearance &gt; 12 mins</td>
  <td class=xl56 style='border-top:none;border-left:none' x:num><rw:field id="cp_gtresp12" src="cp_gtresp12"> &Field </rw:field></td>
  <td class=xl56 style='border-top:none;border-left:none' x:num><rw:field id="cp_gtclear12" src="cp_gtclear12"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'></td>
 </tr>
 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;
  height:18.0pt;border-left:none'>Response &amp; Clearance &lt;= 15 mins</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_ltresp15_p" src="cp_ltresp15_p"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_ltclear15_p" src="cp_ltclear15_p"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'></td>
 </tr>
 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;
  height:18.0pt;border-left:none'>Response &amp; Clearance &lt;=12 mins</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_ltresp12_p" src="cp_ltresp12_p"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_ltclear12_p" src="cp_ltclear12_p"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'></td>
 </tr>
 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;
  height:18.0pt;border-left:none'>Average Time</td>
  <td class=xl56 style='border-top:none;border-left:none' x:num><rw:field id="ave_resp_time" src="ave_resp_time"> &Field </rw:field></td>
  <td class=xl56 style='border-top:none;border-left:none' x:num><rw:field id="ave_clear_time" src="ave_clear_time"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'></td>
 </tr>
 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;
  height:18.0pt;border-left:none'>Vehicles moved off before TC arrival</td>
  <td colspan=2 class=xl74 style='border-left:none' x:num><rw:field id="cp_veh_moveoff" src="cp_veh_moveoff"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'></td>
 </tr>


 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=68 style='width:51pt'></td>
  <td width=103 style='width:77pt'></td>
  <td width=148 style='width:111pt'></td>
  <td width=91 style='width:68pt'></td>
  <td width=89 style='width:67pt'></td>
  <td width=82 style='width:62pt'></td>
  <td width=87 style='width:65pt'></td>
  <td width=80 style='width:60pt'></td>
  <td width=89 style='width:67pt'></td>
  <td width=99 style='width:74pt'></td>
  <td width=85 style='width:64pt'></td>
  <td width=92 style='width:69pt'></td>
  <td width=600 style='width:500pt'></td>
 </tr>
 <![endif]>

 
</table>

</body>

</html>

</rw:report>
