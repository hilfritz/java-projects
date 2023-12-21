<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel"%>
<%
String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");
javax.servlet.http.Cookie cookie = new javax.servlet.http.Cookie("fileDownloadToken", token);
cookie.setPath("/");
response.addCookie(cookie);
%>
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EMAS_Overall_Per_Reco_Crew" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="EMAS_OVR_PER_RECO_CRW" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SELECTEDYEAR" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_RESPONSE" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CLEARANCE" datatype="number" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CLEARANCE1" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_RESPONSE1" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[
SELECT ALL to_char(to_date(EMAS2731.YYYYMM,'YYYYMM'),'Mon-YY') MMMYY,  EMAS2731.YYYYMM,   

decode(sum(EMAS2731.NO_CASE_RESP), 0, 0,(sum(rspclr.NO_RESP)/sum(EMAS2731.NO_CASE_RESP))*100)  RESP_PERCENT, 

decode(sum(EMAS2731.NO_CASE_CLEARED), 0, 0,(sum(rspclr.NO_CLEARED)/sum(EMAS2731.NO_CASE_CLEARED))*100) CLEAR_PERCENT  

--decode(sum(NO_CASE_CLEARED), 0, 0,sum(NO_RECOV)/sum(NO_CASE_CLEARED)*100) RECO_PERCENT

--avg(EA_OVERALL_PER_RECO_CREW.RESP_PERCENT) RESP_PERCENT, avg(EA_OVERALL_PER_RECO_CREW.CLEAR_PERCENT) CLEAR_PERCENT, avg(EA_OVERALL_PER_RECO_CREW.RECO_PERCENT) RECO_PERCENT


FROM STM_EMAS_2731 EMAS2731   

left outer join 

(select YYYYMM, eway_name,  
count(case when response <=  :P_RESPONSE then 1 else null end)  as NO_RESP,  
count(case when clearance <= :P_CLEARANCE  then 1 else null end)  as NO_CLEARED      
from STM_EMAS_2731 EMAS2731 where 
YYYYMM >= TO_CHAR(ADD_MONTHS(TO_DATE( :P_SELECTEDYEAR, 'yyyymm') ,-12),'YYYYMM') and YYYYMM <= :P_SELECTEDYEAR   
AND  detail_flag is not null and detail_flag = 'Y'   
AND response <=  :P_RESPONSE OR clearance <=   :P_CLEARANCE
group by YYYYMM, eway_name   
)  rspclr on EMAS2731.YYYYMM = rspclr.YYYYMM and EMAS2731.eway_name = rspclr.eway_name    

WHERE EMAS2731.YYYYMM >= TO_CHAR(ADD_MONTHS(TO_DATE( :P_SELECTEDYEAR, 'yyyymm') ,-12),'YYYYMM') and EMAS2731.YYYYMM <= :P_SELECTEDYEAR  
AND EMAS2731.detail_flag is null or EMAS2731.detail_flag <> 'Y'      

GROUP BY EMAS2731.YYYYMM  

ORDER  BY EMAS2731.YYYYMM  
]]>
      </select>
      <displayInfo x="1.44788" y="1.12500" width="0.69995" height="0.19995"/>
      <group name="G_YYYYMM">
        <displayInfo x="1.19666" y="1.74158" width="1.53589" height="1.28516"
        />
        <dataItem name="RESP_PERCENT" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Resp Percent">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT" oracleDatatype="number"
         columnOrder="19" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MMMYY" datatype="vchar2" columnOrder="17" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm Ea">
          <xmlSettings xmlTag="YYYYMM_EA"/>
          <dataDescriptor expression="MMMYY" descriptiveExpression="MMMYY"
           order="1" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="YYYYMM" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="16" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm">
          <dataDescriptor expression="YYYYMM" descriptiveExpression="YYYYMM"
           order="2" oracleDatatype="aFixedChar" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select canParse="no">
      <![CDATA[SELECT ALL to_char(to_date(EMAS2734.YYYYMM,'YYYYMM'),'Mon-YY') MMMYY,  EMAS2734.YYYYMM,   

decode(sum(EMAS2734.NO_CASE_RESP), 0, 0,(sum(rspclr.NO_RESP)/sum(EMAS2734.NO_CASE_RESP))*100)  RESP_PERCENT, 

decode(sum(EMAS2734.NO_CASE_CLEARED), 0, 0,(sum(rspclr.NO_CLEARED)/sum(EMAS2734.NO_CASE_CLEARED))*100) CLEAR_PERCENT  


FROM STM_EMAS_2734 EMAS2734    

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_RESPONSE1 then 1 else null end)  as NO_RESP,  
count(case when clearance <= :P_CLEARANCE1 then 1 else null end)  as NO_CLEARED      
from STM_EMAS_2734 EMAS2734 where 
YYYYMM >= TO_CHAR(ADD_MONTHS(TO_DATE( :P_SELECTEDYEAR, 'yyyymm') ,-12),'YYYYMM') and YYYYMM <= :P_SELECTEDYEAR   
AND  detail_flag is not null and detail_flag = 'Y'   
AND response <=  :P_RESPONSE1 OR clearance <=  :P_CLEARANCE1  
group by YYYYMM, eway_name   
)  rspclr on EMAS2734.YYYYMM = rspclr.YYYYMM and EMAS2734.eway_name = rspclr.eway_name    

WHERE EMAS2734.YYYYMM >= TO_CHAR(ADD_MONTHS(TO_DATE( :P_SELECTEDYEAR, 'yyyymm') ,-12),'YYYYMM') and EMAS2734.YYYYMM <= :P_SELECTEDYEAR  
AND EMAS2734.detail_flag is null or EMAS2734.detail_flag <> 'Y'      

GROUP BY EMAS2734.YYYYMM  

ORDER  BY EMAS2734.YYYYMM  
]]>
      </select>
      <displayInfo x="3.87500" y="1.09363" width="0.69995" height="0.19995"/>
      <group name="G_MMMYY1">
        <displayInfo x="3.46753" y="1.75208" width="1.59839" height="1.28516"
        />
        <dataItem name="MMMYY1" datatype="vchar2" columnOrder="20" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Mmmyy1">
          <dataDescriptor expression="MMMYY" descriptiveExpression="MMMYY"
           order="1" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="YYYYMM1" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="21" width="6"
         defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Yyyymm1">
          <dataDescriptor expression="YYYYMM" descriptiveExpression="YYYYMM"
           order="2" oracleDatatype="aFixedChar" width="6"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT1" oracleDatatype="number"
         columnOrder="22" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent1">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT1" oracleDatatype="number"
         columnOrder="23" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent1">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  <reportPrivate defaultReportType="matrix" versionFlags2="0" templateName=""
  />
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
        
.common, .number_format, .weight_bold, .total{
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

.highlight{
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
}

.title_heading, .noborder, .date_query{
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
    font-weight:700;
}


.number_format{
    mso-number-format:"0\.0 ";
}

.weight_bold, .common, .total, .highlight{
    font-weight:700;
}

.title_heading{
    font-size:14.0pt;
}

-->
</style>

</head>


<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>

 <tr height=36 style='mso-height-source:userset;height:27.0pt'>
  <td height=36 width=64 style='height:27.0pt;width:48pt'></td>
  <td colspan=12 class=title_heading width=628 style='width:471pt'>OVERALL PERFORMANCE OF RECOVERY CREW</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
</table>

<!-- HEADER COLUMNS -->
<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>

 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td colspan=12 class=weight_bold> <script>exportToChartExcel()</script></td>
 </tr>
 
 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td ></td>
 </tr>

 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td ></td>
 </tr>
  
 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td class=highlight>Response threshold:</td>
  <td class=highlight><rw:field id="P_RESPONSE" src="P_RESPONSE"> &Field </rw:field></td>
  <td class=highlight>mins</td>
  <td colspan="2"></td>
  <td colspan="3" class=highlight>Clearance threshold:</td>
  <td class=highlight><rw:field id="P_CLEARANCE" src="P_CLEARANCE"> &Field </rw:field></td>
  <td class=highlight>mins</td>
 </tr>

 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td>
  <td class=weight_bold>Month</td>
    <rw:foreach id="g1_month_foreach" src="G_YYYYMM">
        <td class=weight_bold><rw:field id="MMMYY" src="MMMYY"> &Field </rw:field>&nbsp;</td>
    </rw:foreach>
 </tr>

 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td>
  <td class=weight_bold>Response within threshold</td>
    <rw:foreach id="g1_response_foreach" src="G_YYYYMM">
    <td class=weight_bold><rw:field formatMask="NN0.0" id="RESP_PERCENT" src="RESP_PERCENT"> &Field </rw:field>&nbsp;</td>
    </rw:foreach>
 </tr>
 
 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td>
  <td class=weight_bold>Clearance within threshold</td>
   <rw:foreach id="g1_clearance_foreach" src="G_YYYYMM">
    <td class=weight_bold><rw:field formatMask="NN0.0" id="CLEAR_PERCENT" src="CLEAR_PERCENT"> &Field </rw:field>&nbsp;</td>
   </rw:foreach>
 </tr>
</rw:foreach>
 
  <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td ></td>
 </tr>

 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td ></td>
 </tr>
   
 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td ></td>
 </tr>

 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td ></td>
 </tr>

</table>
    

<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>

 <tr height=36 style='mso-height-source:userset;height:27.0pt'>
  <td height=36 width=64 style='height:27.0pt;width:48pt'></td>
  <td colspan=12 class=title_heading width=628 style='width:471pt'>OVERALL PERFORMANCE OF RECOVERY CREW (TUNNELS)</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
</table>

<!-- HEADER COLUMNS -->
<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>

 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td colspan=12 class=weight_bold> <script>exportToChartExcel()</script></td>
 </tr>
 
 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td ></td>
 </tr>

 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td ></td>
 </tr>
  
 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td class=highlight>Response threshold:</td>
  <td class=highlight><rw:field id="P_RESPONSE" src="P_RESPONSE1"> &Field </rw:field></td>
  <td class=highlight>mins</td>
  <td colspan="2"></td>
  <td colspan="3" class=highlight>Clearance threshold:</td>
  <td class=highlight><rw:field id="P_CLEARANCE" src="P_CLEARANCE1"> &Field </rw:field></td>
  <td class=highlight>mins</td>
 </tr>

 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td>
  <td class=weight_bold>Month</td>
    <rw:foreach id="g1_month1_foreach" src="G_MMMYY1">
        <td class=weight_bold><rw:field id="MMMYY1" src="MMMYY1"> &Field </rw:field>&nbsp;</td>
    </rw:foreach>
 </tr>

 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td>
  <td class=weight_bold>Response within threshold</td>
    <rw:foreach id="g1_response1_foreach" src="G_MMMYY1">
    <td class=weight_bold><rw:field formatMask="NN0.0" id="RESP_PERCENT1" src="RESP_PERCENT1"> &Field </rw:field>&nbsp;</td>
    </rw:foreach>
 </tr>
 
 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td>
  <td class=weight_bold>Clearance within threshold</td>
   <rw:foreach id="g1_clearance1_foreach" src="G_MMMYY1">
    <td class=weight_bold><rw:field formatMask="NN0.0" id="CLEAR_PERCENT1" src="CLEAR_PERCENT1"> &Field </rw:field>&nbsp;</td>
   </rw:foreach>
 </tr>
</rw:foreach>
 
</table>

</body>
</html>

<!--
</rw:report> 
-->
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              