<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel"%>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="emas2.5_zcha" DTDVersion="9.0.2.0.0">
  <xmlSettings xmlTag="EMAS2.5_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_selectedmonth" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_selectedroad" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ROWNUM,  DATE_TIME, IR_ID, ELS_ID, VEH_CAT, CH, DIR, CALLED, ARRIVED, CLEARED, RESPONSE, CLEARANCE, RECOVERY, CAUSE, ACTION, SOURCE, EWAY_NAME 
FROM EMAS25
WHERE to_char(date_time,'yyyymm')=:p_selectedmonth
AND eway_name=:P_selectedroad
ORDER by DATE_TIME
]]>
      </select>
      <displayInfo x="2.71875" y="1.44788" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM">
        <displayInfo x="2.39453" y="2.14783" width="1.34839" height="1.62695"
        />
        <dataItem name="ROWNUM" oracleDatatype="number" columnOrder="13"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" width="22" precision="38"/>
        </dataItem>
        <dataItem name="DATE_TIME" datatype="date" oracleDatatype="date"
         columnOrder="14" width="9" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="2" width="9"/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="110000" defaultHeight="10000">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" width="22" precision="9"/>
        </dataItem>
        <dataItem name="ELS_ID" datatype="vchar2" columnOrder="16" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="4" width="20"/>
        </dataItem>
        <dataItem name="VEH_CAT" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="30000" defaultHeight="10000">
          <dataDescriptor expression="VEH_CAT" descriptiveExpression="VEH_CAT"
           order="5" width="22" precision="1"/>
        </dataItem>
        <dataItem name="CH" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="CH" descriptiveExpression="CH" order="6"
           width="22" scale="2" precision="5"/>
        </dataItem>
        <dataItem name="DIR" datatype="vchar2" columnOrder="19" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="DIR" descriptiveExpression="DIR"
           order="7" width="20"/>
        </dataItem>
        <dataItem name="CALLED" datatype="vchar2" columnOrder="20" width="5"
         defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="8" width="5"/>
        </dataItem>
        <dataItem name="ARRIVED" datatype="vchar2" columnOrder="21" width="5"
         defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="9" width="5"/>
        </dataItem>
        <dataItem name="CLEARED" datatype="vchar2" columnOrder="22" width="5"
         defaultWidth="50000" defaultHeight="10000">
          <dataDescriptor expression="CLEARED" descriptiveExpression="CLEARED"
           order="10" width="5"/>
        </dataItem>
        <dataItem name="RESPONSE" oracleDatatype="number" columnOrder="23"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="RESPONSE"
           descriptiveExpression="RESPONSE" order="11" width="22"
           precision="5"/>
        </dataItem>
        <dataItem name="CLEARANCE" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="CLEARANCE"
           descriptiveExpression="CLEARANCE" order="12" width="22"
           precision="5"/>
        </dataItem>
        <dataItem name="RECOVERY" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="70000" defaultHeight="10000">
          <dataDescriptor expression="RECOVERY"
           descriptiveExpression="RECOVERY" order="13" width="22"
           precision="5"/>
        </dataItem>
        <dataItem name="CAUSE" datatype="vchar2" columnOrder="26" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="CAUSE" descriptiveExpression="CAUSE"
           order="14" width="20"/>
        </dataItem>
        <dataItem name="ACTION" datatype="vchar2" columnOrder="27" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="ACTION" descriptiveExpression="ACTION"
           order="15" width="20"/>
        </dataItem>
        <dataItem name="SOURCE" datatype="vchar2" columnOrder="28" width="20"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="SOURCE" descriptiveExpression="SOURCE"
           order="16" width="20"/>
        </dataItem>
        <dataItem name="EWAY_NAME" datatype="vchar2" columnOrder="29"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="17" width="10"/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  <reportPrivate templateName="rwbeige"/>
</report>
</rw:objects>
<HTML>
<HEAD>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<TITLE>2.5 Late Response Cases (Response Time&gt;15 mins)</TITLE>
</HEAD>
<BODY>
<H1><CENTER><Font size=5>Late Response Cases (Response Time&gt; 15 mins)</Font></CENTER></H1>
<!-- The following table was generated by the Internet Assistant Wizard for Microsoft Excel. -->
<!-- ------------------------- -->
<!-- START OF CONVERTED OUTPUT -->
<!-- ------------------------- -->


<Table border>
<TR VALIGN="middle">
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>S/N</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Date</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>IR</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>ELS_ID</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Vehicle Category</B></FONT></TD>

<TD ALIGN="center" COLSPAN=3><FONT FACE="Arial"><B>Loc</B></FONT></TD>
<TD ALIGN="center" COLSPAN=6><FONT FACE="Arial"><B>Time EMAS TC</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD>
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
</TR>
<TR VALIGN="middle">
<TD ALIGN="center"><FONT FACE="Arial"><B>Eway</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>CH</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Dir</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Called</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Arrived</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Cleared</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Response</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Clearance</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Recovery</B></FONT></TD>
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD-->
</TR>

<rw:foreach id="Rownum" src="G_Rownum">


<TR ALIGN="center">
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="S/N" src="Rownum"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial" ><rw:field id="date1" src="date_time"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="IR" src="IR_ID"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="ELS" src="ELS_ID"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Vehcat" src="Veh_cat"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="eway" src="eway_name"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="CH" src="CH"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Dir" src="Dir"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Called" src="Called"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Arrived" src="Arrived"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Cleared" src="Cleared"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Response" src="response"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Clearance" src="Clearance"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Recovery" src="Recovery"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="cause" src="cause"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Action" src="action"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Source" src="Source"> &Field </rw:field></FONT></TD>
</TR>

</rw:foreach>
</Table>
<!-- ------------------------- -->
<!-- END OF CONVERTED OUTPUT -->
<!-- ------------------------- -->
<FONT SIZE=-1><I>
<BR>Last Updated on <rw:field id="currentdate" src="Currentdate"> &Field </rw:field>
<BR>By Land Transport Authority
<FONT SIZE=+0></I>
</BODY>
</HTML>

</rw:report>
