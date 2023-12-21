--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for View V_ALL_CMD_LOG_EA
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "DBO"."V_ALL_CMD_LOG_EA" ("DATE_TIME", "IR_ID", "LOG_TYPE", "IW_ID", "USER_PROF", "USER_ID", "DESCRIPTION") AS 
  (
  (SELECT date_time,
    0,
    'EQP',
    iw_id,
    user_prof,
    user_id,
    equip_site_id
    || DECODE (ctrl_type, NULL, NULL, ','
    || ctrl_type)
    || DECODE (para, NULL, NULL, ','
    || para)
  FROM hist_eqp_cmd_log
  WHERE sys_id = 'EA'
  )
UNION
  (SELECT date_time,
    ir_id,
    'IR',
    iw_id,
    user_prof,
    user_id,
    cmd_type
    || '-'
    || ir_id
  FROM hist_ir_cmd_log
  WHERE ir_loc_type=3
  )
UNION
  (SELECT date_time,
    0,
    'PP',
    iw_id,
    user_prof,
    user_id,
    cmd_type
    || DECODE (pp_id, NULL, NULL, ','
    || pp_id)
    || DECODE (equip_site_id, NULL, NULL, ','
    || equip_site_id)
    || DECODE (ctrl_type, NULL, NULL, ','
    || ctrl_type)
    || DECODE (para, NULL, NULL, ','
    || para)
  FROM v_hist_pp_cmd_log_emas
  WHERE sys_id='EA'
  )
UNION
  (SELECT date_time,
    0,
    'OPE',
    iw_id,
    user_prof,
    user_id,
    cmd_type
    || DECODE (cmd_key, NULL, NULL, ','
    || cmd_key)
    || DECODE (cmd_para, NULL, NULL, ','
    || cmd_para)
  FROM hist_ope_cmd_log
  ));
--------------------------------------------------------
--  DDL for View V_ALL_CMD_LOG_EMAS
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "DBO"."V_ALL_CMD_LOG_EMAS" ("DATE_TIME", "IR_ID", "LOG_TYPE", "IW_ID", "USER_PROF", "USER_ID", "DESCRIPTION") AS 
  (SELECT date_time,
    0,
    'EQP',
    iw_id,
    user_prof,
    user_id,
    equip_site_id
    || DECODE (ctrl_type, NULL, NULL, ','
    || ctrl_type)
    || DECODE (para, NULL, NULL, ','
    || para)
  FROM hist_eqp_cmd_log
  WHERE sys_id = 'EM'
  UNION
  SELECT date_time,
    ir_id,
    'IR',
    iw_id,
    user_prof,
    user_id,
    cmd_type
    || '-'
    || ir_id
  FROM hist_ir_cmd_log
  UNION
  SELECT date_time,
    0,
    'PP',
    iw_id,
    user_prof,
    user_id,
    cmd_type
    || DECODE (pp_id, NULL, NULL, ','
    || pp_id)
    || DECODE (equip_site_id, NULL, NULL, ','
    || equip_site_id)
    || DECODE (ctrl_type, NULL, NULL, ','
    || ctrl_type)
    || DECODE (para, NULL, NULL, ','
    || para)
  FROM v_hist_pp_cmd_log_emas
  UNION
  SELECT date_time,
    0,
    'OPE',
    iw_id,
    user_prof,
    user_id,
    cmd_type
    || DECODE (cmd_key, NULL, NULL, ','
    || cmd_key)
    || DECODE (cmd_para, NULL, NULL, ','
    || cmd_para)
  FROM hist_ope_cmd_log
  );
--------------------------------------------------------
--  DDL for View V_EWAY_CONFIG
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "DBO"."V_EWAY_CONFIG" ("EWAY_CODE", "EWAY_LAB", "EWAY_SRP", "EWAY_ERP", "EWAY_DUP", "EWAY_DDO", "EWAY_IST", "EWAY_NAME") AS 
  SELECT "EWAY_CODE","EWAY_LAB","EWAY_SRP","EWAY_ERP","EWAY_DUP","EWAY_DDO","EWAY_IST","EWAY_NAME" FROM eway_config;
--------------------------------------------------------
--  DDL for View V_HIST_ACTIVATED_IP_EMAS
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "DBO"."V_HIST_ACTIVATED_IP_EMAS" ("IR_ID", "IP_ID", "ACTIVATED_DATE", "CMD_ID", "SYS_ID", "EQT_CTRL_TYPE", "EQT_SITE_ID", "CMD_LIST", "CMD_STATUS", "ACK") AS 
  SELECT T1.IR_ID,T1.IP_ID,T1.ACTIVATED_DATE,T2.CMD_ID,T2.SYS_ID,T2.EQT_CTRL_TYPE,T2.EQT_SITE_ID,T2.CMD_LIST,T2.CMD_STATUS,T2.ACK   
FROM HIST_ACTIVATED_IP T1, TABLE(T1.ACTIVATED_IP) T2;
--------------------------------------------------------
--  DDL for View V_HIST_ATTRIBUTE
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "DBO"."V_HIST_ATTRIBUTE" ("DATE_TIME", "EQUIP_ID", "ATTRIBUTE_TYPE", "ATTRIBUTE") AS 
  SELECT DISTINCT date_time,equip_id, attribute_type, attribute 
FROM HIST_ATTRIBUTE 
UNION 
SELECT DISTINCT date_time,equip_id, 'kpe' , attribute 
FROM HIST_KPE_ATTRIBUTE;
--------------------------------------------------------
--  DDL for View V_HIST_EMAS_MEASURE_INV
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "DBO"."V_HIST_EMAS_MEASURE_INV" ("LINK_ID", "DATE_TIME", "TIME_PERIOD", "AVG_SPEED", "AVG_VOLUME") AS 
  SELECT 
	 LINK_ID, date_time, 
	 LPAD(FLOOR((tp-1)/2),2,0)||':'||LPAD(MOD(tp-1,2)*30,2,0)|| 
	 '-'||LPAD(FLOOR(tp/2),2,0)||':'||LPAD(MOD(tp,2)*30,2,0) TIME_PERIOD, 
	 speed, volume 
FROM (SELECT 
	 LINK_ID, 
	 TRUNC(date_time) date_time, 
	 TO_CHAR(date_time,'hh24')*2+CEIL((TO_CHAR(date_time,'MI')+CEIL(TO_CHAR(date_time,'SS')/60))/30) tp, 
	 AVG(speed) speed,AVG(vol)/2 volume 
FROM	HIST_EMAS_TRAFFIC_MEASURE 
WHERE  date_time>TRUNC(date_time) 
GROUP BY link_id,TRUNC(date_time), 
TO_CHAR(date_time,'hh24')*2+CEIL((TO_CHAR(date_time,'MI')+CEIL(TO_CHAR(date_time,'SS')/60))/30));
--------------------------------------------------------
--  DDL for View V_HIST_EMAS_TRAFFIC_MEASURE
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "DBO"."V_HIST_EMAS_TRAFFIC_MEASURE" ("YEAR", "MONTH", "WEEK", "DAY", "HOUR", "LINK_ID", "AVG_VOLUME", "AVG_SPEED") AS 
  SELECT  TO_CHAR(date_time,'YYYY') YEAR,
		TO_CHAR(date_time,'MON')  MONTH,
		TO_CHAR(date_time,'W')  WEEK,
		TO_CHAR(date_time,'DD')   DAY,
		TO_CHAR(date_time,'HH24') HOUR,
		LINK_ID,
		ROUND(AVG(vol)) AVG_VOLUME,
		ROUND(AVG(speed)) AVG_SPEED
FROM	HIST_EMAS_TRAFFIC_MEASURE
GROUP BY TO_CHAR(date_time,'YYYY'), 
		TO_CHAR(date_time,'MON'),
		TO_CHAR(date_time,'W'),
		TO_CHAR(date_time,'DD'),
		TO_CHAR(date_time,'HH24'),
		LINK_ID;
--------------------------------------------------------
--  DDL for View V_HIST_PP_CMD_LOG_EMAS
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "DBO"."V_HIST_PP_CMD_LOG_EMAS" ("DATE_TIME", "USER_ID", "IW_ID", "USER_PROF", "CMD_TYPE", "PP_ID", "PP_TYPE", "CMD_NO", "SYS_ID", "EQUIP_SITE_ID", "CTRL_TYPE", "PARA") AS 
  SELECT T1.DATE_TIME, T1.USER_ID, T1.IW_ID, T1.USER_PROF, T1.CMD_TYPE, T1.PP_ID,
          T1.PP_TYPE, T2.CMD_NO, T2.SYS_ID, T2.EQUIP_SITE_ID, T2.CTRL_TYPE, T2.PARA    
     FROM dbo.hist_pp_cmd_log T1, 
          TABLE (T1.PP_LIST) T2;
--------------------------------------------------------
--  DDL for View V_HIST_ST_MEASURE_INV
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "DBO"."V_HIST_ST_MEASURE_INV" ("LINK_ID", "DATE_TIME", "TIME_PERIOD", "SPEED", "VOLUME") AS 
  SELECT 
	 LINK_ID, date_time, 
	 LPAD(FLOOR((tp-1)/2),2,0)||':'||LPAD(MOD(tp-1,2)*30,2,0)|| 
	 '-'||LPAD(FLOOR(tp/2),2,0)||':'||LPAD(MOD(tp,2)*30,2,0) TIME_PERIOD, 
	 speed, volume 
FROM (SELECT 
	 LINK_ID, 
	 TRUNC(date_time) date_time, 
	 TO_CHAR(date_time,'hh24')*2+CEIL((TO_CHAR(date_time,'MI')+CEIL(TO_CHAR(date_time,'SS')/60))/30) tp, 
	 DECODE(AVG(speed),0,0,AVG(speed)-VARIANCE(speed)/AVG(speed)) speed,SUM(volume/12) volume 
FROM	HIST_ST_TRAFFIC_MEASURE 
WHERE  date_time>TRUNC(date_time) 
AND link_id IN (SELECT link_id FROM ST_EQUIP_MAPPING WHERE equip_id LIKE '%_00_%') 
GROUP BY link_id,TRUNC(date_time), 
TO_CHAR(date_time,'hh24')*2+CEIL((TO_CHAR(date_time,'MI')+CEIL(TO_CHAR(date_time,'SS')/60))/30));
--------------------------------------------------------
--  DDL for View V_NEW_PMCS_EQUIP
--------------------------------------------------------

  CREATE OR REPLACE FORCE VIEW "DBO"."V_NEW_PMCS_EQUIP" ("EQT_ID", "LOC_DESC", "EWAYNAME") AS 
  SELECT eqt_id,'CTE Tunnel '||name AS loc_desc, 'TUN' as ewayname FROM gis_pmcs_aircon_fan 
UNION SELECT eqt_id,'CTE Tunnel '||name AS loc_desc, 'TUN' as ewayname FROM gis_pmcs_aircon_temp 
UNION SELECT eqt_id,nvl(loc_desc,name) as loc_desc, 'TUN' as ewayname FROM gis_pmcs_drainage_pump 
UNION SELECT eqt_id,nvl(loc_desc,name) as loc_desc, 'TUN' as ewayname FROM gis_pmcs_fire_staircase_fan 
UNION SELECT eqt_id,'CTE Tunnel '||name AS loc_desc, 'TUN' as ewayname FROM gis_pmcs_lighting_control 
UNION SELECT eqt_id,'CTE Tunnel '||name AS loc_desc, 'TUN' as ewayname FROM gis_pmcs_lighting_switchunit 
UNION SELECT eqt_id,nvl(loc_desc,name) as loc_desc, 'TUN' as ewayname FROM gis_pmcs_power_equip 
UNION SELECT eqt_id,'CTE Tunnel '||name as loc_desc, 'TUN' as ewayname FROM gis_pmcs_vent_airquality 
UNION SELECT eqt_id,loc_desc||' '||name as loc_desc, 'TUN' as ewayname FROM gis_pmcs_vent_fan 
UNION SELECT eqt_id, 'FCT Tunnel '||name as loc_desc, 'FCT' as ewayname FROM gis_st_pmcs_ams where eqt_id like '%\_00\_%' escape '\' 
UNION SELECT eqt_id, nvl(loc_desc,name) as loc_desc, 'FCT' as ewayname FROM gis_st_pmcs_light where eqt_id like '%\_00\_%' escape '\' 
UNION SELECT eqt_id, nvl(loc_desc,name) as loc_desc, 'FCT' as ewayname FROM gis_st_pmcs_power_equip where eqt_id like '%\_00\_%' escape '\'  
UNION SELECT eqt_id, nvl(loc_desc,name) as loc_desc, 'FCT' as ewayname FROM gis_st_pmcs_vent_fan where eqt_id like '%\_00\_%' escape '\'  
UNION SELECT eqt_id, 'FCT Tunnel '||name as loc_desc, 'FCT' as ewayname FROM GIS_ST_PLANT_FANS where eqt_id like '%\_00\_%' escape '\'  
UNION SELECT eqt_id, nvl(loc_desc,name) as loc_desc, 'FCT' as ewayname FROM GIS_ST_PLANT_PUMP where eqt_id like '%\_00\_%' escape '\'  
UNION SELECT eqt_id, nvl(loc_desc,name) as loc_desc, 'FCT' as ewayname FROM GIS_ST_PLANT_OTHEREQT where eqt_id like '%\_00\_%' escape '\'  
UNION SELECT eqt_id, 'WVT Tunnel '||name as loc_desc, 'WVT' as ewayname FROM gis_st_pmcs_ams where eqt_id like '%\_01\_%' escape '\' 
UNION SELECT eqt_id, nvl(loc_desc,name) as loc_desc, 'WVT' as ewayname FROM gis_st_pmcs_light where eqt_id like '%\_01\_%' escape '\' 
UNION SELECT eqt_id, nvl(loc_desc,name) as loc_desc, 'WVT' as ewayname FROM gis_st_pmcs_power_equip where eqt_id like '%\_01\_%' escape '\' 
UNION SELECT eqt_id, nvl(loc_desc,name) as loc_desc, 'WVT' as ewayname FROM gis_st_pmcs_vent_fan where eqt_id like '%\_01\_%' escape '\'
UNION SELECT eqt_id, 'WVT Tunnel '||name as loc_desc, 'WVT' as ewayname FROM GIS_ST_PLANT_FANS where eqt_id like '%\_01\_%' escape '\'  
UNION SELECT eqt_id, nvl(loc_desc,name) as loc_desc, 'WVT' as ewayname FROM GIS_ST_PLANT_PUMP where eqt_id like '%\_01\_%' escape '\'  
UNION SELECT eqt_id, nvl(loc_desc,name) as loc_desc, 'WVT' as ewayname FROM GIS_ST_PLANT_OTHEREQT where eqt_id like '%\_01\_%' escape '\';
