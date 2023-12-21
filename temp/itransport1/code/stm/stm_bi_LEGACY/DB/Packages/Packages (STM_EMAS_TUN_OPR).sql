--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package Body STM_EMAS_TUN_OPR
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE BODY "DBO"."STM_EMAS_TUN_OPR" AS 

PROCEDURE SP_STM_EMAS_24_JOB IS--start all the procedures for emas report 24
last_month			CHAR(6);

BEGIN

SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO last_month FROM dual;
SP_STM_EMAS_241(last_month);
SP_STM_EMAS_242(last_month);
SP_STM_EMAS_243(last_month);
SP_STM_EMAS_244(last_month);
SP_STM_EMAS_245(last_month);
SP_STM_EMAS_246(last_month);
SP_STM_EMAS_247(last_month);
SP_STM_EMAS_248(last_month);

END SP_STM_EMAS_24_JOB; 

PROCEDURE SP_STM_EMAS_24(p_mon in varchar2) IS  --start all the procedures for emas report 24
--last_month			CHAR(6);
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO last_month FROM dual;
SP_STM_EMAS_241(p_mon);
SP_STM_EMAS_242(p_mon);
SP_STM_EMAS_243(p_mon);
SP_STM_EMAS_244(p_mon);
SP_STM_EMAS_245(p_mon);
SP_STM_EMAS_246(p_mon);
SP_STM_EMAS_247(p_mon);
SP_STM_EMAS_248(p_mon);
-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_24','SP:EMAS Tunnel Operational Report JOB','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_24','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_24;

FUNCTION STM_WEEKDAY(mdate IN DATE) RETURN BOOLEAN IS
m_holiday CHAR(10);
BEGIN
IF TO_CHAR(mdate,'d') IN (7,1) THEN -- 7 (Saturday) 1 (Sunday)
  RETURN FALSE;
ELSE
  SELECT str_date INTO m_holiday FROM holiday WHERE str_date=TO_CHAR(mdate,'YYYY.MM.DD');
  RETURN FALSE;
END IF;
EXCEPTION
  WHEN NO_DATA_FOUND THEN
    RETURN TRUE;
END STM_WEEKDAY;


PROCEDURE SP_STM_EMAS_241(p_mon IN VARCHAR2) IS--prepare data for emas 241
dummyDate DATE;
LINK	  NUMBER(9);
start_date DATE;
end_date DATE;
ms_date DATE;
me_date DATE;
mc  NUMBER;

avg_cs_daily		NUMBER;
avg_kj_daily		NUMBER;
avg_fct_daily		NUMBER;
avg_wsv_daily		NUMBER;
avg_kpe_daily		NUMBER;

temp_count			NUMBER;
i					NUMBER(1);
max_hour			DATE;
max_count	        NUMBER;
total_am_cs_sb_count   NUMBER;
total_pm_cs_sb_count   NUMBER;
total_am_kj_sb_count   NUMBER;
total_pm_kj_sb_count   NUMBER;
total_am_cs_nb_count   NUMBER;
total_pm_cs_nb_count   NUMBER;
total_am_kj_nb_count   NUMBER;
total_pm_kj_nb_count   NUMBER;

total_am_fct_d1_count   NUMBER;
total_pm_fct_d1_count   NUMBER;
total_am_wsv_d1_count   NUMBER;
total_pm_wsv_d1_count   NUMBER;
total_am_wsv_d2_count   NUMBER;
total_pm_wsv_d2_count   NUMBER;
total_am_kpe_d1_count   NUMBER;
total_pm_kpe_d1_count   NUMBER;
total_am_kpe_d2_count   NUMBER;
total_pm_kpe_d2_count   NUMBER;

weekday_count		NUMBER;
cs_count_hour7	        NUMBER;
cs_count_hour8		NUMBER;
cs_count_hour9		NUMBER;
cs_count_hour17		NUMBER;
cs_count_hour18		NUMBER;
cs_count_hour19		NUMBER;

kj_count_hour7		NUMBER;
kj_count_hour8		NUMBER;
kj_count_hour9		NUMBER;
kj_count_hour17		NUMBER;
kj_count_hour18		NUMBER;
kj_count_hour19		NUMBER;

fct_count_hour7	        NUMBER;
fct_count_hour8		NUMBER;
fct_count_hour9		NUMBER;
fct_count_hour17	NUMBER;
fct_count_hour18	NUMBER;
fct_count_hour19	NUMBER;

wsv_count_hour7	        NUMBER;
wsv_count_hour8		NUMBER;
wsv_count_hour9		NUMBER;
wsv_count_hour17	NUMBER;
wsv_count_hour18	NUMBER;
wsv_count_hour19	NUMBER;

kpe_count_hour7	      NUMBER;
kpe_count_hour8	      NUMBER;
kpe_count_hour9	      NUMBER;
kpe_count_hour17	NUMBER;
kpe_count_hour18	NUMBER;
kpe_count_hour19	NUMBER;

am_peak			VARCHAR2(20);
pm_peak			VARCHAR2(20);

avg_am_nb		NUMBER;
avg_am_sb		NUMBER;
avg_pm_nb		NUMBER;
avg_pm_sb		NUMBER;

i			NUMBER;
l_check                           NUMBER;
l_check2                          NUMBER;
l_tunnel                          VARCHAR2(50);
checkcnt       NUMBER;
maxcntdir1  number;
maxcntdir2  number;
maxhh24mi   varchar2(4);
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
BEGIN
  -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
      
    --delete data from table: EAMS241_TEMP
    EXECUTE IMMEDIATE 'TRUNCATE TABLE EMAS_TUN_OPR_RPRT1_TEMP';
    dbms_output.put_line('table EMAS_TUN_OPR_RPRT1_TEMP truncated');
    COMMIT;
    
    --delete the data of this month from the table
    Delete_Month_Data(p_mon,'EMAS_TUN_OPR_RPRT1');
    
    weekday_count:=0;
    dummyDate:=TO_DATE('1971','YYYY');
    start_date:=TO_DATE(p_mon||'01 000000','YYYYMMDD HH24MISS');
    end_date:=ADD_MONTHS(start_date,1);
    ms_date:=start_date;
    
    --calculate one hour traffic count for each selected detector for weekdays in the whole month
    WHILE ms_date<end_date LOOP
      --calculate one hour traffic count for each selected detector for 7-9 and 17-19
      IF STM_WEEKDAY(ms_date) THEN  --weekday
        weekday_count:=weekday_count+1;
        
    --    FOR cLINK IN (select link_id from EMAS_TUN_OPR_EQUIP_MAPPING) LOOP  
        -- CTE TUNNELS     
        l_check := 0; l_check2 := 0; 
        --FOR cLINK IN (select distinct a.link_id from emas_equip_mapping a, GIS_FELS_TRAFFIC_ATTR b, eway_config c  
        --where a.equip_id = b.eqt_id  and b.eway_code = c.eway_code and c.eway_lab = 'TUN' and lower(b.eqt_type) = 'wcs') LOOP    
        FOR cLINK IN (select link_id from EMAS_TUN_OPR_EQUIP_MAPPING) LOOP 
                  l_tunnel := 'CTE';
                  
                  me_date:=ms_date+6/24;          
                  FOR i IN 0..2 LOOP          
        --            IF cLINK.link_id= 103114035 THEN  
        --            --Changed by ChunHua on 140504 to cater for missing ponit of selected detector camera
        --                SELECT NVL(AVG(ROUND(vol)),0) INTO mc FROM HIST_EMAS_TRAFFIC_MEASURE
        --                WHERE date_time>(me_date+i/24) AND date_time<=(me_date+(1+i)/24) AND link_id in(cLINK.link_id,103114036);      
        --            END IF;         
                                        
                      IF cLINK.link_id in (103114035,103114036) THEN--CD1648 must be added with CB1648B   
                          IF l_check = 0 THEN 
                              SELECT NVL(AVG(ROUND(vol)),0), count(*) INTO mc, checkcnt FROM HIST_EMAS_TRAFFIC_MEASURE  
                              WHERE date_time>(me_date+i/24) AND date_time<=(me_date+(1+i)/24) AND link_id IN (103114035,103114036); 
                              l_check := l_check + 1;
                              if checkcnt > 0 then 
                                INSERT INTO EMAS_TUN_OPR_RPRT1_TEMP(date_time,LINK,traffic_count,tunnel) VALUES (me_date+(1+i)/24,cLINK.link_id,mc,l_tunnel);
                              end if; 
                          END IF;
                      ELSE
                          SELECT NVL(AVG(ROUND(vol)),0), count(*) INTO mc, checkcnt FROM HIST_EMAS_TRAFFIC_MEASURE  
                          WHERE date_time>(me_date+i/24) AND date_time<=(me_date+(1+i)/24) AND link_id=cLINK.link_id;
                          if checkcnt > 0 then 
                            INSERT INTO EMAS_TUN_OPR_RPRT1_TEMP(date_time,LINK,traffic_count,tunnel) VALUES (me_date+(1+i)/24,cLINK.link_id,mc,l_tunnel);
                          end if;
                      END IF;    
                  END LOOP;
                          
                  me_date:=ms_date+16/24;
                  FOR i IN 0..2 LOOP 
        --              IF cLINK.link_id= 103114035 THEN--CD1648 must be added with CB1648B
        --	      --Changed by ChunHua on 140504 to cater for missing ponit of selected detector camera
        --                  SELECT NVL(AVG(ROUND(vol)),0) INTO mc FROM HIST_EMAS_TRAFFIC_MEASURE
        --                  WHERE date_time>(me_date+i/24) AND date_time<=(me_date+(1+i)/24) AND link_id IN (cLINK.link_id,103114036);
                          
                      IF cLINK.link_id in (103114035,103114036) THEN--CD1648 must be added with CB1648B
                          IF l_check2 = 0 THEN 
                              SELECT NVL(AVG(ROUND(vol)),0), count(*) INTO mc, checkcnt FROM HIST_EMAS_TRAFFIC_MEASURE
                              WHERE date_time>(me_date+i/24) AND date_time<=(me_date+(1+i)/24) AND link_id IN (103114035,103114036);
                              l_check2 := l_check2 + 1;
                              if checkcnt > 0 then 
                                INSERT INTO EMAS_TUN_OPR_RPRT1_TEMP(date_time,LINK,traffic_count,tunnel) VALUES (me_date+(1+i)/24,cLINK.link_id,mc,l_tunnel);
                              end if;
                          END IF;
                      ELSE
                          SELECT NVL(AVG(ROUND(vol)),0), count(*) INTO mc, checkcnt FROM HIST_EMAS_TRAFFIC_MEASURE
                          WHERE date_time>(me_date+i/24) AND date_time<=(me_date+(1+i)/24) AND link_id=cLINK.link_id; 
                          if checkcnt > 0 then 
                            INSERT INTO EMAS_TUN_OPR_RPRT1_TEMP(date_time,LINK,traffic_count,tunnel) VALUES (me_date+(1+i)/24,cLINK.link_id,mc,l_tunnel);
                          end if;
                      END IF;              
                  END LOOP;
        END LOOP;
      
        -- FCT Tunnel  peak hour (am): 6-7,7-8,8-9; peak hour (pm): 16-17,17-18,18-19
                  
          me_date:=ms_date+6/24;          
          FOR i IN 0..2 LOOP     
                  
              INSERT INTO EMAS_TUN_OPR_RPRT1_TEMP                                                   
              SELECT me_date+(1+i)/24, hist_st_traffic_measure.link_id, NVL(AVG(ROUND(volume)),0), 'FCT', gis_st_camera.dir   
              FROM HIST_ST_TRAFFIC_MEASURE, st_equip_mapping, gis_st_camera     
              WHERE hist_st_traffic_measure.link_id = st_equip_mapping.link_id and st_equip_mapping.equip_id = gis_st_camera.eqt_id  
              and st_equip_mapping.equip_id like '%\_00\_%' escape '\'  
              and hist_st_traffic_measure.lane_id = -99 and hist_st_traffic_measure.date_time>(me_date+i/24) 
              AND hist_st_traffic_measure.date_time<=(me_date+(1+i)/24)   
              group by hist_st_traffic_measure.link_id, gis_st_camera.dir;   
     
          END LOOP;
                          
          me_date:=ms_date+16/24;
          FOR i IN 0..2 LOOP       
                          
              INSERT INTO EMAS_TUN_OPR_RPRT1_TEMP         
              SELECT me_date+(1+i)/24, hist_st_traffic_measure.link_id, NVL(AVG(ROUND(volume)),0), 'FCT', gis_st_camera.dir  
              FROM HIST_ST_TRAFFIC_MEASURE, st_equip_mapping, gis_st_camera     
              WHERE hist_st_traffic_measure.link_id = st_equip_mapping.link_id and st_equip_mapping.equip_id = gis_st_camera.eqt_id  
              and st_equip_mapping.equip_id like '%\_00\_%' escape '\'  
              and hist_st_traffic_measure.lane_id = -99 and hist_st_traffic_measure.date_time>(me_date+i/24) 
              AND hist_st_traffic_measure.date_time<=(me_date+(1+i)/24)  
              group by hist_st_traffic_measure.link_id, gis_st_camera.dir;         
                      
          END LOOP;     
     
    
        -- WSV Tunnel   peak hour (am): 6-7,7-8,8-9; peak hour (pm): 16-17,17-18,18-19
                  
          me_date:=ms_date+6/24;          
          FOR i IN 0..2 LOOP    
              INSERT INTO EMAS_TUN_OPR_RPRT1_TEMP                                                   
              SELECT me_date+(1+i)/24, hist_st_traffic_measure.link_id, NVL(AVG(ROUND(volume)),0), 'WVT', gis_st_camera.dir   
              FROM HIST_ST_TRAFFIC_MEASURE, st_equip_mapping, gis_st_camera     
              WHERE hist_st_traffic_measure.link_id = st_equip_mapping.link_id and st_equip_mapping.equip_id = gis_st_camera.eqt_id  
              and st_equip_mapping.equip_id like '%\_01\_%' escape '\'  
              and hist_st_traffic_measure.lane_id = -99 and hist_st_traffic_measure.date_time>(me_date+i/24) 
              AND hist_st_traffic_measure.date_time<=(me_date+(1+i)/24)     
              group by hist_st_traffic_measure.link_id, gis_st_camera.dir;   
          END LOOP;
                          
          me_date:=ms_date+16/24;
          FOR i IN 0..2 LOOP   
              INSERT INTO EMAS_TUN_OPR_RPRT1_TEMP                                                   
              SELECT me_date+(1+i)/24, hist_st_traffic_measure.link_id, NVL(AVG(ROUND(volume)),0), 'WVT', gis_st_camera.dir    
              FROM HIST_ST_TRAFFIC_MEASURE, st_equip_mapping, gis_st_camera     
              WHERE hist_st_traffic_measure.link_id = st_equip_mapping.link_id and st_equip_mapping.equip_id = gis_st_camera.eqt_id  
              and st_equip_mapping.equip_id like '%\_01\_%' escape '\'  
              and hist_st_traffic_measure.lane_id = -99 and hist_st_traffic_measure.date_time>(me_date+i/24)     
              AND hist_st_traffic_measure.date_time<=(me_date+(1+i)/24)         
              group by hist_st_traffic_measure.link_id, gis_st_camera.dir;                 
                           
          END LOOP;     
        
        
        -- KPE Tunnel   peak hour (am): 6-7,7-8,8-9; peak hour (pm): 16-17,17-18,18-19
                  
          me_date:=ms_date+6/24;          
          FOR i IN 0..2 LOOP     
                         
              INSERT INTO EMAS_TUN_OPR_RPRT1_TEMP       
              SELECT me_date+(1+i)/24, hist_kpe_traffic_measure.link_id, NVL(AVG(ROUND(vol)),0), 'KPE', gis_kpe_open_aidc.dir   
              FROM HIST_KPE_TRAFFIC_MEASURE, kpe_equip_mapping, gis_kpe_open_aidc        
              WHERE hist_kpe_traffic_measure.link_id = kpe_equip_mapping.link_id and kpe_equip_mapping.equip_id = gis_kpe_open_aidc.eqt_id  
              and hist_kpe_traffic_measure.date_time>(me_date+i/24)  
              AND hist_kpe_traffic_measure.date_time<=(me_date+(1+i)/24)           
              group by hist_kpe_traffic_measure.link_id, gis_kpe_open_aidc.dir;    
                                                       
          END LOOP;
                          
          me_date:=ms_date+16/24;
          FOR i IN 0..2 LOOP    
                  
              INSERT INTO EMAS_TUN_OPR_RPRT1_TEMP       
              SELECT me_date+(1+i)/24, hist_kpe_traffic_measure.link_id, NVL(AVG(ROUND(vol)),0), 'KPE', gis_kpe_open_aidc.dir   
              FROM HIST_KPE_TRAFFIC_MEASURE, kpe_equip_mapping, gis_kpe_open_aidc        
              WHERE hist_kpe_traffic_measure.link_id = kpe_equip_mapping.link_id and kpe_equip_mapping.equip_id = gis_kpe_open_aidc.eqt_id  
              and hist_kpe_traffic_measure.date_time>(me_date+i/24)       
              AND hist_kpe_traffic_measure.date_time<=(me_date+(1+i)/24)               
              group by hist_kpe_traffic_measure.link_id, gis_kpe_open_aidc.dir;  
                              
          END LOOP;                                  
    
      END IF;
      ms_date:=ms_date+1;
      --dbms_output.put_line('current hour:'||to_char(ms_date,'YYYYMMDD HH24MI'));
    END LOOP;
    dbms_output.put_line('generated traffic count per hour');
    COMMIT;
    
    --calculate average daily traffic volume
    --calculate for the whole month traffic volume for chin swee tunnel
    --CD1622 and CD1621
    SELECT SUM(ROUND(vol/12)) INTO temp_count FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>start_date
      AND date_time<=end_date AND link_id IN (103048174,103064495);
    avg_cs_daily:=ROUND(temp_count/(end_date-start_date));
    --dbms_output.put_line('temp_count='||temp_count);
    --dbms_output.put_line('avg_cs_daily='||avg_cs_daily);
    
    --calculate for the whole month traffic volume for kg java tunnel
    --CD1604 and CD1601
    SELECT SUM(ROUND(vol/12)) INTO temp_count FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>start_date
      AND date_time<=end_date AND link_id IN (103065470,103103039);
    avg_kj_daily:=ROUND(temp_count/(end_date-start_date));
    
    --calculate for the whole month traffic volume for fct tunnel 
    SELECT SUM(ROUND(volume/12)) INTO temp_count FROM HIST_ST_TRAFFIC_MEASURE a, ST_EQUIP_MAPPING e   --, GIS_CARRIAGEWAY b  
    WHERE a.link_id = e.link_id       --and e.link_id = b.link_id   
        and a.lane_id = -99  
      and e.equip_id like '%\_00\_%' escape '\'     --and b.roadname = 'FORT CANNING TUNNEL' 
     and a.date_time>start_date
     AND a.date_time<=end_date;
    avg_fct_daily:=ROUND(temp_count/(end_date-start_date));
    
    --calculate for the whole month traffic volume for wsv tunnel 
    SELECT SUM(ROUND(volume/12)) INTO temp_count FROM HIST_ST_TRAFFIC_MEASURE a, ST_EQUIP_MAPPING e    --, GIS_CARRIAGEWAY b  
    WHERE a.link_id = e.link_id       --and e.link_id = b.link_id   
        and a.lane_id = -99   
     and e.equip_id like '%\_01\_%' escape '\'    --and b.roadname = 'FORT CANNING TUNNEL' 
     and a.date_time>start_date
     AND a.date_time<=end_date;
    avg_wsv_daily:=ROUND(temp_count/(end_date-start_date));
    
    --calculate for the whole month traffic volume for kpe tunnel 
    SELECT SUM(ROUND(vol/12)) INTO temp_count FROM HIST_KPE_TRAFFIC_MEASURE a, KPE_EQUIP_MAPPING e    --, GIS_CARRIAGEWAY b  
    WHERE a.link_id = e.link_id     --and e.link_id = b.link_id    and b.roadname = 'KALLANG PAYA LEBAR EXPRESSWAY' 
    and a.date_time>start_date
    AND a.date_time<=end_date;
    avg_kpe_daily:=ROUND(temp_count/(end_date-start_date));
    
    dbms_output.put_line('generated average daily traffic count');
    
    --calculate average weekday peak hour traffic volume
    ms_date:=start_date;
    total_am_cs_sb_count:=0;
    total_pm_cs_sb_count:=0;
    total_am_cs_nb_count:=0;
    total_pm_cs_nb_count:=0;
    total_am_kj_sb_count:=0;
    total_pm_kj_sb_count:=0;
    total_am_kj_nb_count:=0;
    total_pm_kj_nb_count:=0;
    total_am_fct_d1_count:=0;
    total_pm_fct_d1_count:=0;
    total_am_wsv_d1_count:=0;
    total_pm_wsv_d1_count:=0;
    total_am_wsv_d2_count:=0;
    total_pm_wsv_d2_count:=0;
    total_am_kpe_d1_count:=0;
    total_pm_kpe_d1_count:=0;
    total_am_kpe_d2_count:=0;
    total_pm_kpe_d2_count:=0;
    cs_count_hour7:=0;
    cs_count_hour8:=0;
    cs_count_hour9:=0;
    cs_count_hour17:=0;
    cs_count_hour18:=0;
    cs_count_hour19:=0;
    kj_count_hour7:=0;
    kj_count_hour8:=0;
    kj_count_hour9:=0;
    kj_count_hour17:=0;
    kj_count_hour18:=0;
    kj_count_hour19:=0;
    fct_count_hour7:=0;
    fct_count_hour8:=0;
    fct_count_hour9:=0;
    fct_count_hour17:=0;
    fct_count_hour18:=0;
    fct_count_hour19:=0;
    wsv_count_hour7:=0;
    wsv_count_hour8:=0;
    wsv_count_hour9:=0;
    wsv_count_hour17:=0;
    wsv_count_hour18:=0;
    wsv_count_hour19:=0;
    kpe_count_hour7:=0;
    kpe_count_hour8:=0;
    kpe_count_hour9:=0;
    kpe_count_hour17:=0;
    kpe_count_hour18:=0;
    kpe_count_hour19:=0;
    
    --for each day
    WHILE ms_date<end_date LOOP
      --get morning peak volume   --choose the maximum value for chin swee tunnel;
      --(south bound)CD1621, CD1641, CD1647
      FOR cMAX IN (SELECT date_time,traffic_count FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
      AND LINK IN (103064495,103068042,103064742) and tunnel = 'CTE' 
      AND traffic_count=(SELECT MAX(traffic_count) FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
        AND LINK IN (103064495,103068042,103064742) and tunnel = 'CTE') ORDER BY date_time) LOOP
      max_count:=cMAX.traffic_count;
      max_hour:=cMAX.date_time;
      total_am_cs_sb_count:=total_am_cs_sb_count+max_count;
            
      --(north bound)CD1622, CD1644, CD1648
      SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
        WHERE date_time=max_hour AND LINK IN (103048174,103068043,103114035) and tunnel = 'CTE';
      total_am_cs_nb_count:=total_am_cs_nb_count+max_count;
            
      IF max_hour=(ms_date+7/24) THEN
        cs_count_hour7:=cs_count_hour7+1;
      ELSIF max_hour=(ms_date+8/24) THEN
        cs_count_hour8:=cs_count_hour8+1;
      ELSE
        cs_count_hour9:=cs_count_hour9+1;
      END IF;
      EXIT;
      END LOOP;
    
      --get morning peak volume   --choose the maximum value for kg java tunnel;
      --(south bound)CD1601, CD1611
      FOR cMAX IN (SELECT date_time,traffic_count FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
      AND LINK IN (103103039,103103878) and tunnel = 'CTE' 
      AND traffic_count=(SELECT MAX(traffic_count) FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
        AND LINK IN (103103039,103103878) and tunnel = 'CTE') ORDER BY date_time) LOOP
      max_count:=cMAX.traffic_count;
      max_hour:=cMAX.date_time;
      total_am_kj_sb_count:=total_am_kj_sb_count+max_count;
            
      --(north bound)CD1604, CD1616
      SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
        WHERE date_time=max_hour AND LINK IN (103065470,103067999) and tunnel = 'CTE';
      total_am_kj_nb_count:=total_am_kj_nb_count+max_count;
            
      IF max_hour=(ms_date+7/24) THEN
        kj_count_hour7:=kj_count_hour7+1;
      ELSIF max_hour=(ms_date+8/24) THEN
        kj_count_hour8:=kj_count_hour8+1;
      ELSE
        kj_count_hour9:=kj_count_hour9+1;
      END IF;
      EXIT;
      END LOOP;
      
      --get morning peak volume   --choose the maximum value for fct tunnel;
      --(towards orchard) 
      FOR cMAX IN (SELECT date_time,traffic_count FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
      AND tunnel = 'FCT'  --and dir = 1 
      AND traffic_count=(SELECT MAX(traffic_count) FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
        AND tunnel = 'FCT'  --and dir = 1
        ) ORDER BY date_time) LOOP
      max_count:=cMAX.traffic_count;
      max_hour:=cMAX.date_time;
            total_am_fct_d1_count:=total_am_fct_d1_count+max_count;
    
      IF max_hour=(ms_date+7/24) THEN
        fct_count_hour7:=fct_count_hour7+1;
      ELSIF max_hour=(ms_date+8/24) THEN
        fct_count_hour8:=fct_count_hour8+1;
      ELSE
        fct_count_hour9:=fct_count_hour9+1;
      END IF;
      EXIT;
      END LOOP;
     
      
      --get morning peak volume   --choose the maximum value for wsv tunnel;
      --(towards ) 
      max_hour:=(ms_date+0/24);maxcntdir1:=null;maxcntdir2:=null;max_count:=0;
      
      begin 
      select max(traffic_count) into max_count from EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
      AND tunnel = 'WVT'; 
      exception when no_data_found then 
        maxcntdir2:=null;
      end;
      
      begin 
      select min(dir) into maxcntdir1  from EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
      AND tunnel = 'WVT' and traffic_count = max_count; 
      exception when no_data_found then 
        maxcntdir2:=null;
      end;
        
      if  maxcntdir1 is not null then 
          if maxcntdir1 = 1 then 
    
                SELECT max(date_time) into max_hour FROM EMAS_TUN_OPR_RPRT1_TEMP
                WHERE tunnel = 'WVT' and dir = 1 and traffic_count = max_count; 
                total_am_wsv_d1_count:=total_am_wsv_d1_count+max_count;
                
                begin      
                    SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
                    WHERE tunnel = 'WVT' and dir=2 and date_time = max_hour;      
                    total_am_wsv_d2_count:=total_am_wsv_d2_count+max_count;  
                exception when no_data_found then 
                     max_count:=0;
                end;     
          elsif maxcntdir1 = 2 then 
                SELECT max(date_time) into max_hour FROM EMAS_TUN_OPR_RPRT1_TEMP
                WHERE tunnel = 'WVT' and dir = 2 and traffic_count = max_count; 
                total_am_wsv_d2_count:=total_am_wsv_d2_count+max_count;
                
                begin 
                    SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
                    WHERE tunnel = 'WVT' and dir=1 and date_time = max_hour;      
                    total_am_wsv_d1_count:=total_am_wsv_d1_count+max_count; 
                exception when no_data_found then 
                     max_count:=0;
                end;         
          end if;
          
            IF max_hour=(ms_date+7/24) THEN
              wsv_count_hour7:=wsv_count_hour7+1;
            ELSIF max_hour=(ms_date+8/24) THEN
              wsv_count_hour8:=wsv_count_hour8+1;
            ELSIF max_hour=(ms_date+9/24) THEN 
              wsv_count_hour9:=wsv_count_hour9+1;
            END IF;
      end if;
      
      --get morning peak volume   --choose the maximum value for kpe tunnel;
      --(towards TPE) 
      max_hour:=(ms_date+0/24);maxcntdir1:=null;maxcntdir2:=null;max_count:=0;
      begin  
      select max(traffic_count) into max_count from EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
      AND tunnel = 'KPE' ; 
      exception when no_data_found then 
        maxcntdir2:=null;
      end;
      
      begin 
      select min(dir) into maxcntdir1 from EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
      AND tunnel = 'KPE' and traffic_count = max_count; 
      exception when no_data_found then 
        maxcntdir2:=null;
      end;
      
      if  maxcntdir1 is not null then   
          if maxcntdir1 = 1 then 
                SELECT max(date_time) into max_hour FROM EMAS_TUN_OPR_RPRT1_TEMP
                WHERE tunnel = 'KPE' and dir = 1 and traffic_count = max_count; 
                total_am_kpe_d1_count:=total_am_kpe_d1_count+max_count;
                
                begin 
                    SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
                    WHERE tunnel = 'KPE' and dir=2 and date_time = max_hour;      
                    total_am_kpe_d2_count:=total_am_kpe_d2_count+max_count; 
                exception when no_data_found then 
                         max_count:=0;
                end;       
          elsif maxcntdir1 = 2 then 
                SELECT max(date_time) into max_hour FROM EMAS_TUN_OPR_RPRT1_TEMP
                WHERE tunnel = 'KPE' and dir = 2 and traffic_count = max_count; 
                total_am_kpe_d2_count:=total_am_kpe_d2_count+max_count;
                
                begin 
                    SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
                    WHERE tunnel = 'KPE' and dir=1 and date_time = max_hour;      
                    total_am_kpe_d1_count:=total_am_kpe_d1_count+max_count;  
                exception when no_data_found then 
                         max_count:=0;
                end;        
          end if;
          
            IF max_hour=(ms_date+7/24) THEN
              kpe_count_hour7:=kpe_count_hour7+1;
            ELSIF max_hour=(ms_date+8/24) THEN
              kpe_count_hour8:=kpe_count_hour8+1;
            ELSIF max_hour=(ms_date+9/24) THEN 
              kpe_count_hour9:=kpe_count_hour9+1;
            END IF;
      end if;
    
      --get afternoon peak volume   --choose the maximum value for chin swee tunnel;
      --(north bound)CD1622, CD1644, CD1648
      FOR cMAX IN (SELECT date_time,traffic_count FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24)
      AND LINK IN (103048174,103068043,103114035) and tunnel = 'CTE' 
      AND traffic_count=(SELECT MAX(traffic_count) FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24)
        AND LINK IN (103048174,103068043,103114035) and tunnel = 'CTE') ORDER BY date_time) LOOP 
      max_hour:=cMAX.date_time;
      max_count:=cMAX.traffic_count;
      total_pm_cs_nb_count:=total_pm_cs_nb_count+max_count;
            
      --(south bound)CD1621 CD1641 CD1647
      SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
        WHERE date_time=max_hour AND LINK IN (103064495,103068042,103064742) and tunnel = 'CTE';
      total_pm_cs_sb_count:=total_pm_cs_sb_count+max_count;
            
      IF max_hour=(ms_date+17/24) THEN
        cs_count_hour17:=cs_count_hour17+1;
      ELSIF max_hour=(ms_date+18/24) THEN
        cs_count_hour18:=cs_count_hour18+1;
      ELSE
        cs_count_hour19:=cs_count_hour19+1;
      END IF;
      EXIT;
      END LOOP;
    
      --get afternoon peak volume   --choose the maximum value for kg java tunnel;
      --(north bound)CD1604, CD1616
      FOR cMAX4 IN (SELECT date_time,traffic_count FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24)
      AND LINK IN (103065470,103067999) and tunnel = 'CTE' 
      AND traffic_count=(SELECT MAX(traffic_count) FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24)
        AND LINK IN (103065470,103067999) and tunnel = 'CTE') ORDER BY date_time) LOOP
      max_hour:=cMAX4.date_time;
      max_count:=cMAX4.traffic_count;
      total_pm_kj_nb_count:=total_pm_kj_nb_count+max_count;
            
      --(south bound)CD1601, CD1611
      SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
        WHERE date_time=max_hour AND LINK IN (103103039,103103878) and tunnel = 'CTE';
      total_pm_kj_sb_count:=total_pm_kj_sb_count+max_count;
            
      IF max_hour=(ms_date+17/24) THEN
        kj_count_hour17:=kj_count_hour17+1;
      ELSIF max_hour=(ms_date+18/24) THEN
        kj_count_hour18:=kj_count_hour18+1;
      ELSE
        kj_count_hour19:=kj_count_hour19+1;
      END IF;
      EXIT;
      END LOOP;
      
      --get afternoon peak volume   --choose the maximum value for fct tunnel;
      --(towards orchard) 
      FOR cMAX IN (SELECT date_time,traffic_count FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24)
      AND tunnel = 'FCT'  --and dir = 1  
      AND traffic_count=(SELECT MAX(traffic_count) FROM EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24)
        AND tunnel = 'FCT'   --and dir=1
        ) ORDER BY date_time) LOOP 
      max_hour:=cMAX.date_time;
      max_count:=cMAX.traffic_count;
            total_pm_fct_d1_count:=total_pm_fct_d1_count+max_count;
    
      IF max_hour=(ms_date+17/24) THEN
        fct_count_hour17:=fct_count_hour17+1;
      ELSIF max_hour=(ms_date+18/24) THEN
        fct_count_hour18:=fct_count_hour18+1;
      ELSE
        fct_count_hour19:=fct_count_hour19+1;
      END IF;
      EXIT;
      END LOOP;
      
      --get afternoon peak volume   --choose the maximum value for wsv tunnel;
      max_hour:=(ms_date+0/24);maxcntdir1:=null;maxcntdir2:=null;max_count:=0;
      begin
        select max(traffic_count) into max_count from EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24) 
      AND tunnel = 'WVT'; 
      exception when no_data_found then 
        maxcntdir2:=null;
      end;
      
      begin
        select max(dir) into maxcntdir1 from EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24) 
      AND tunnel = 'WVT' and traffic_count = max_count;  
      exception when no_data_found then 
        maxcntdir2:=null;
      end;
        
      if  maxcntdir1 is not null then 
          if maxcntdir1 = 1 then 
                SELECT max(date_time) into max_hour FROM EMAS_TUN_OPR_RPRT1_TEMP
                WHERE tunnel = 'WVT' and dir = 1 and traffic_count = max_count; 
                total_pm_wsv_d1_count:=total_pm_wsv_d1_count+max_count;
                
                begin 
                    SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
                    WHERE tunnel = 'WVT' and dir=2 and date_time = max_hour;      
                    total_pm_wsv_d2_count:=total_pm_wsv_d2_count+max_count; 
                exception when no_data_found then 
                         max_count:=0;
                end;       
          elsif maxcntdir1 = 2 then 
                SELECT max(date_time) into max_hour FROM EMAS_TUN_OPR_RPRT1_TEMP
                WHERE tunnel = 'WVT' and dir = 2 and traffic_count = max_count; 
                total_pm_wsv_d2_count:=total_pm_wsv_d2_count+max_count;
                
                begin    
                    SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
                    WHERE tunnel = 'WVT' and dir=1 and date_time = max_hour;      
                    total_pm_wsv_d1_count:=total_pm_wsv_d1_count+max_count; 
                exception when no_data_found then 
                         max_count:=0;
                end;         
          end if;
          
            IF max_hour=(ms_date+17/24) THEN
              wsv_count_hour17:=wsv_count_hour17+1;
            ELSIF max_hour=(ms_date+18/24) THEN
              wsv_count_hour18:=wsv_count_hour18+1;
            ELSIF max_hour=(ms_date+19/24) THEN
              wsv_count_hour19:=wsv_count_hour19+1;
            END IF;
      end if;
      
      --get afternoon peak volume   --choose the maximum value for kpe tunnel;
      --(towards TPE) 
      max_hour:=(ms_date+0/24);maxcntdir1:=null;maxcntdir2:=null;max_count:=0;
      begin 
        select max(traffic_count) into max_count from EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24) 
      AND tunnel = 'KPE'; 
      exception when no_data_found then 
        maxcntdir2:=null;
      end;
      
      begin 
        select max(dir) into maxcntdir1 from EMAS_TUN_OPR_RPRT1_TEMP
      WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24) 
      AND tunnel = 'KPE' and traffic_count = max_count; 
      exception when no_data_found then 
        maxcntdir2:=null;
      end;
      
      if  maxcntdir1 is not null then   
          if maxcntdir1 = 1 then 
                SELECT max(date_time) into max_hour FROM EMAS_TUN_OPR_RPRT1_TEMP
                WHERE tunnel = 'KPE' and dir = 1 and traffic_count = max_count; 
                total_pm_kpe_d1_count:=total_pm_kpe_d1_count+max_count;
                
                begin 
                    SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
                    WHERE tunnel = 'KPE' and dir=2 and date_time = max_hour;      
                    total_pm_kpe_d2_count:=total_pm_kpe_d2_count+max_count;  
                exception when no_data_found then 
                         max_count:=0;
                end;      
          elsif maxcntdir1 = 2 then 
                SELECT max(date_time) into max_hour FROM EMAS_TUN_OPR_RPRT1_TEMP
                WHERE tunnel = 'KPE' and dir = 2 and traffic_count = max_count; 
                total_pm_kpe_d2_count:=total_pm_kpe_d2_count+max_count;
                
                begin 
                    SELECT MAX(traffic_count) INTO max_count FROM EMAS_TUN_OPR_RPRT1_TEMP
                    WHERE tunnel = 'KPE' and dir=1 and date_time = max_hour;      
                    total_pm_kpe_d1_count:=total_pm_kpe_d1_count+max_count;  
                exception when no_data_found then 
                         max_count:=0;
                end;       
          end if;
          
            IF max_hour=(ms_date+17/24) THEN
              kpe_count_hour17:=kpe_count_hour17+1;
            ELSIF max_hour=(ms_date+18/24) THEN
              kpe_count_hour18:=kpe_count_hour18+1;
            ELSIF max_hour=(ms_date+19/24) THEN
              kpe_count_hour19:=kpe_count_hour19+1;
            END IF;
      end if;
      ms_date:=ms_date+1;
    END LOOP;
    
    --dbms_output.put_line('avg_cs_daily='||avg_cs_daily);
    
    avg_am_nb:=ROUND(total_am_cs_nb_count/weekday_count);
    avg_am_sb:=ROUND(total_am_cs_sb_count/weekday_count);
    avg_pm_nb:=ROUND(total_pm_cs_nb_count/weekday_count);
    avg_pm_sb:=ROUND(total_pm_cs_sb_count/weekday_count);
    INSERT INTO EMAS_TUN_OPR_RPRT1 (traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb,seg_name,
      count_hour7,count_hour8,count_hour9,count_hour17,count_hour18,count_hour19,yyyymm,eway_name)
      VALUES(avg_cs_daily,avg_am_nb,avg_am_sb,avg_pm_nb,avg_pm_sb,'CS',
      cs_count_hour7,cs_count_hour8,cs_count_hour9,cs_count_hour17,cs_count_hour18,cs_count_hour19,p_mon,'TUN');
    
    --dbms_output.put_line('avg_cs_daily='||avg_cs_daily);
    --dbms_output.put_line('avg_pm_nb='||avg_pm_nb);
    --dbms_output.put_line('p_mon='||p_mon);
    
    avg_am_nb:=ROUND(total_am_kj_nb_count/weekday_count);
    avg_am_sb:=ROUND(total_am_kj_sb_count/weekday_count);
    avg_pm_nb:=ROUND(total_pm_kj_nb_count/weekday_count);
    avg_pm_sb:=ROUND(total_pm_kj_sb_count/weekday_count);
    INSERT INTO EMAS_TUN_OPR_RPRT1 (traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb,seg_name,
      count_hour7,count_hour8,count_hour9,count_hour17,count_hour18,count_hour19,yyyymm,eway_name)
      VALUES(avg_kj_daily,avg_am_nb,avg_am_sb,avg_pm_nb,avg_pm_sb,'KJ',
      kj_count_hour7,kj_count_hour8,kj_count_hour9,kj_count_hour17,kj_count_hour18,kj_count_hour19,p_mon,'TUN');
    
    avg_am_nb:=ROUND(total_am_fct_d1_count/weekday_count);
    avg_pm_nb:=ROUND(total_pm_fct_d1_count/weekday_count);
    INSERT INTO EMAS_TUN_OPR_RPRT1 (traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb,seg_name,
      count_hour7,count_hour8,count_hour9,count_hour17,count_hour18,count_hour19,yyyymm,eway_name)
      VALUES(avg_fct_daily,avg_am_nb,null,avg_pm_nb,null,'FCT',
      fct_count_hour7,fct_count_hour8,fct_count_hour9,fct_count_hour17,fct_count_hour18,fct_count_hour19,p_mon,'FCT');
      
    avg_am_nb:=ROUND(total_am_wsv_d1_count/weekday_count);
    avg_am_sb:=ROUND(total_am_wsv_d2_count/weekday_count);
    avg_pm_nb:=ROUND(total_pm_wsv_d1_count/weekday_count);
    avg_pm_sb:=ROUND(total_pm_wsv_d2_count/weekday_count);
    INSERT INTO EMAS_TUN_OPR_RPRT1 (traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb,seg_name,
      count_hour7,count_hour8,count_hour9,count_hour17,count_hour18,count_hour19,yyyymm,eway_name)
      VALUES(avg_wsv_daily,avg_am_nb,avg_am_sb,avg_pm_nb,avg_pm_sb,'WVT',
      wsv_count_hour7,wsv_count_hour8,wsv_count_hour9,wsv_count_hour17,wsv_count_hour18,wsv_count_hour19,p_mon,'WVT');   
      
    avg_am_nb:=ROUND(total_am_kpe_d1_count/weekday_count);
    avg_am_sb:=ROUND(total_am_kpe_d2_count/weekday_count);
    avg_pm_nb:=ROUND(total_pm_kpe_d1_count/weekday_count);
    avg_pm_sb:=ROUND(total_pm_kpe_d2_count/weekday_count);
    INSERT INTO EMAS_TUN_OPR_RPRT1 (traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb,seg_name,
      count_hour7,count_hour8,count_hour9,count_hour17,count_hour18,count_hour19,yyyymm,eway_name)
      VALUES(avg_kpe_daily,avg_am_nb,avg_am_sb,avg_pm_nb,avg_pm_sb,'KPE',
      kpe_count_hour7,kpe_count_hour8,kpe_count_hour9,kpe_count_hour17,kpe_count_hour18,kpe_count_hour19,p_mon,'KPE');   
    
    ----added by Liu dong shan on 11-aug-2004 for keeping data consistence with table EMAS271 
    --UPDATE 	EMAS241
    --SET 	(traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb)=
    --		(SELECT 	traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb
    --		FROM		EMAS271
    --  		WHERE 		road_name IN ('KG JAVA')
    --		AND 		yyyymm=p_mon)
    --WHERE	seg_name='KJ'
    --AND		yyyymm=p_mon;
    --
    --UPDATE 	EMAS241 
    --SET 	(traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb)=
    --		(SELECT 	traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb
    --		FROM		EMAS271
    --  		WHERE 		road_name IN ('CHIN SWEE')
    --		AND 		yyyymm=p_mon)
    --WHERE	seg_name='CS'
    --AND		yyyymm=p_mon;
    
    COMMIT;
    
  -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
    
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_STM_EMAS_241','SP:EMAS Tunnel Operational Report 1','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
  COMMIT;
  
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
  NULL;
  WHEN OTHERS THEN
  err_num := SQLCODE;
    err_msg := SUBSTR(SQLERRM, 1, 300);
  
  INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
  VALUES('SP_STM_EMAS_241','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
  ' Error Message:'||err_msg,SYSDATE);
  
  COMMIT;
    
END SP_STM_EMAS_241;


PROCEDURE SP_STM_EMAS_242(p_mon IN VARCHAR2) IS--prepare data for emas report 242
start_date			DATE;
end_date			DATE;
m_acc				NUMBER;--motor count for accident
c_acc				NUMBER;--car count for accident
v_acc				NUMBER;--van count for accident
p_acc				NUMBER;--pickup count for accident
t_acc				NUMBER;--heavy truck count for accident
b_acc				NUMBER;--bus count for accident
m_me				NUMBER;--motor count for breakdown (M)
m_ft				NUMBER;--motor count for breakdown (FT)
m_np				NUMBER;--motor count for breakdown (NP)
m_oth				NUMBER;--motor count for breakdown (OTH)
c_me				NUMBER;--car count for breakdown (M)
c_ft				NUMBER;--car count for breakdown (FT)
c_np				NUMBER;--car count for breakdown (NP)
c_oth				NUMBER;--car count for breakdown (OTH)
v_me				NUMBER;--van count for breakdown (M)
v_ft				NUMBER;--van count for breakdown (FT)
v_np				NUMBER;--van count for breakdown (NP)
v_oth				NUMBER;--van count for breakdown (OTH)
p_me				NUMBER;--pickup count for breakdown (M)
p_ft				NUMBER;--pickup count for breakdown (FT)
p_np				NUMBER;--pickup count for breakdown (NP)
p_oth				NUMBER;--pickup count for breakdown (OTH)
t_me				NUMBER;--heavy truct count for breakdown (M)
t_ft				NUMBER;--heavy truct count for breakdown (FT)
t_np				NUMBER;--heavy truct count for breakdown (NP)
t_oth				NUMBER;--heavy truct count for breakdown (OTH)
b_me				NUMBER;--bus count for breakdown (M)
b_ft				NUMBER;--bus count for breakdown (FT)
b_np				NUMBER;--bus count for breakdown (NP)
b_oth				NUMBER;--bus count for breakdown (OTH)
m_una				NUMBER;--motor count for unattend vehicle
c_una				NUMBER;--car count for unattend vehicle
v_una				NUMBER;--van count for unattend vehicle
p_una				NUMBER;--pickup count for unattend vehicle
t_una				NUMBER;--heavy truck count for unattend vehicle
b_una				NUMBER;--bus count for unattend vehicle
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'EMAS_TUN_OPR_RPRT2');

start_date := TO_DATE(p_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);

--for all the tunnel expressways
FOR cEWAY IN (SELECT distinct eway_lab FROM eway_config WHERE eway_lab in ('TUN','FCT','KPE','MCE','WVT')) LOOP 
	--initialize for each tunnel expressway
	m_acc:=0;
	c_acc:=0;
	v_acc:=0;
	p_acc:=0;
	t_acc:=0;
	b_acc:=0;
	m_me:=0;
	m_ft:=0;
	m_np:=0;
	m_oth:=0;
	c_me:=0;
	c_ft:=0;
	c_np:=0;
	c_oth:=0;
	v_me:=0;
	v_ft:=0;
	v_np:=0;
	v_oth:=0;
	p_me:=0;
	p_ft:=0;
	p_np:=0;
	p_oth:=0;
	t_me:=0;
	t_ft:=0;
	t_np:=0;
	t_oth:=0;
	b_me:=0;
	b_ft:=0;
	b_np:=0;
	b_oth:=0;
	m_una:=0;
	c_una:=0;
	v_una:=0;
	p_una:=0;
	t_una:=0;
	b_una:=0;

	FOR cIR IN (SELECT ir_id,TYPE FROM HIST_IR WHERE start_time>=start_date
		AND start_time<end_date AND road_name=cEWAY.eway_lab AND ((road_name = 'KPE' and loc_type = 1) or 
                road_name <> 'KPE') AND TYPE IN (0,3,14)) LOOP 
		IF cIR.TYPE=0 THEN--accident 
		   --FOR cCOUNT IN (SELECT DISTINCT towed_veh_cat FROM HIST_TOW WHERE ir_id=cIR.ir_id AND towing_type IN (0,1,2,3)) LOOP
		   FOR cCOUNT IN (SELECT towed_veh_cat FROM HIST_TOW WHERE ir_id=cIR.ir_id) LOOP 


/* -- Refer to CRF 72, Date 21 Feb 05, added by lsp on 4 Mar 05
   		   FOR cCOUNT IN (SELECT DISTINCT towed_veh_cat FROM HIST_TOW WHERE ir_id=cIR.ir_id AND (towing_type IN (0,1,2)
		   AND notify_date > TO_DATE('1971','RRRR') AND arri_date>TO_DATE('1971','RRRR') AND depart_date > TO_DATE('1971','RRRR')) or (towing_type =3
		   AND notify_date > TO_DATE('1971','RRRR')) ) LOOP

*/
		   	   CASE cCOUNT.towed_veh_cat
			   		WHEN 1 THEN m_acc:=m_acc+1;
					WHEN 2 THEN c_acc:=c_acc+1;
					WHEN 3 THEN v_acc:=v_acc+1;
					WHEN 4 THEN p_acc:=p_acc+1;
					WHEN 5 THEN t_acc:=t_acc+1;
					WHEN 6 THEN b_acc:=b_acc+1;
					ELSE dbms_output.put_line('no such cat:'||cCOUNT.towed_veh_cat);
			   END CASE;
		   END LOOP;
		ELSIF cIR.TYPE=3 THEN--breakdown
		   --FOR cCOUNT IN (SELECT DISTINCT a.towed_veh_cat,b.breakdown_type FROM HIST_TOW a,HIST_IR_BREAKDOWN b
		   FOR cCOUNT IN (SELECT a.towed_veh_cat,b.breakdown_type FROM HIST_TOW a,HIST_IR_BREAKDOWN b
		   	   WHERE a.IR_ID=cIR.ir_id AND a.ir_id=b.ir_id) LOOP

 /* -- Refer to CRF 72, Date 21 Feb 05, added by lsp on 4 Mar 05
 FOR cCOUNT IN (SELECT DISTINCT a.towed_veh_cat,b.breakdown_type FROM HIST_TOW a,HIST_IR_BREAKDOWN b
 WHERE a.IR_ID=cIR.ir_id AND a.ir_id=b.ir_id AND (towing_type IN (0,1,2)
		   AND notify_date > TO_DATE('1971','RRRR') AND arri_date>TO_DATE('1971','RRRR') AND depart_date > TO_DATE('1971','RRRR')) OR (towing_type =3
		   AND notify_date > TO_DATE('1971','RRRR')) )  LOOP
*/

			   IF cCOUNT.breakdown_type=0 THEN--NP
			   	  CASE cCOUNT.towed_veh_cat
				  	WHEN 1 THEN m_np:=m_np+1;
					WHEN 2 THEN c_np:=c_np+1;
					WHEN 3 THEN v_np:=v_np+1;
					WHEN 4 THEN p_np:=p_np+1;
					WHEN 5 THEN t_np:=t_np+1;
					WHEN 6 THEN b_np:=b_np+1;
					ELSE dbms_output.put_line('no such cat:'||cCOUNT.towed_veh_cat);
				  END CASE;
			   ELSIF cCOUNT.breakdown_type=1 THEN --FT
			   	  CASE cCOUNT.towed_veh_cat
				  	WHEN 1 THEN m_ft:=m_ft+1;
					WHEN 2 THEN c_ft:=c_ft+1;
					WHEN 3 THEN v_ft:=v_ft+1;
					WHEN 4 THEN p_ft:=p_ft+1;
					WHEN 5 THEN t_ft:=t_ft+1;
					WHEN 6 THEN b_ft:=b_ft+1;
					ELSE dbms_output.put_line('no such cat:'||cCOUNT.towed_veh_cat);
				  END CASE;
			   ELSIF cCOUNT.breakdown_type=2 THEN--M
			      CASE cCOUNT.towed_veh_cat
				  	WHEN 1 THEN m_me:=m_me+1;
					WHEN 2 THEN c_me:=c_me+1;
					WHEN 3 THEN v_me:=v_me+1;
					WHEN 4 THEN p_me:=p_me+1;
					WHEN 5 THEN t_me:=t_me+1;
					WHEN 6 THEN b_me:=b_me+1;
					ELSE dbms_output.put_line('no such cat:'||cCOUNT.towed_veh_cat);
				  END CASE;
			   ELSE --OTH
			      CASE cCOUNT.towed_veh_cat
				  	WHEN 1 THEN m_oth:=m_oth+1;
					WHEN 2 THEN c_oth:=c_oth+1;
					WHEN 3 THEN v_oth:=v_oth+1;
					WHEN 4 THEN p_oth:=p_oth+1;
					WHEN 5 THEN t_oth:=t_oth+1;
					WHEN 6 THEN b_oth:=b_oth+1;
					ELSE dbms_output.put_line('no such cat:'||cCOUNT.towed_veh_cat);
				  END CASE;
			   END IF;
		   END LOOP;
		ELSE--unattend vehicle
		--   FOR cCOUNT IN (SELECT towed_veh_cat FROM HIST_TOW WHERE ir_id=cIR.ir_id AND towing_type IN (0,1,2,3)) LOOP

		     FOR cCOUNT IN (SELECT towed_veh_cat FROM HIST_TOW WHERE ir_id=cIR.ir_id) LOOP

		   /* -- Refer to CRF 72, Date 21 Feb 05, added by lsp on 4 Mar 05
		   FOR cCOUNT IN (SELECT towed_veh_cat FROM HIST_TOW WHERE ir_id=cIR.ir_id AND (towing_type IN (0,1,2)
		   AND notify_date > TO_DATE('1971','RRRR') AND arri_date>TO_DATE('1971','RRRR') AND depart_date > TO_DATE('1971','RRRR')) OR (towing_type =3
		   AND notify_date > TO_DATE('1971','RRRR')) ) LOOP
		   */

		   	   CASE cCOUNT.towed_veh_cat
			   		WHEN 1 THEN m_una:=m_una+1;
					WHEN 2 THEN c_una:=c_una+1;
					WHEN 3 THEN v_una:=v_una+1;
					WHEN 4 THEN p_una:=p_una+1;
					WHEN 5 THEN t_una:=t_una+1;
					WHEN 6 THEN b_una:=b_una+1;
					ELSE dbms_output.put_line('no such cat:'||cCOUNT.towed_veh_cat);
			   END CASE;
		   END LOOP;
		END IF;
	END LOOP;
	--motor cycle record
	INSERT INTO EMAS_TUN_OPR_RPRT2 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (p_mon,cEWAY.eway_lab,m_me,m_ft,m_np,m_acc,m_una,m_oth,0);
	--car/taxi record
	INSERT INTO EMAS_TUN_OPR_RPRT2 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (p_mon,cEWAY.eway_lab,c_me,c_ft,c_np,c_acc,c_una,c_oth,1);
	--van(goods) record
	INSERT INTO EMAS_TUN_OPR_RPRT2 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (p_mon,cEWAY.eway_lab,v_me,v_ft,v_np,v_acc,v_una,v_oth,2);
	--pickup records
	INSERT INTO EMAS_TUN_OPR_RPRT2 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (p_mon,cEWAY.eway_lab,p_me,p_ft,p_np,p_acc,p_una,p_oth,3);
	--heavy truck record
	INSERT INTO EMAS_TUN_OPR_RPRT2 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (p_mon,cEWAY.eway_lab,t_me,t_ft,t_np,t_acc,t_una,t_oth,4);
	--bus record
	INSERT INTO EMAS_TUN_OPR_RPRT2 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (p_mon,cEWAY.eway_lab,b_me,b_ft,b_np,b_acc,b_una,b_oth,5);

	COMMIT;
END LOOP;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_242','SP:EMAS Tunnel Operational Report 2','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_242','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_242;

PROCEDURE SP_STM_EMAS_243(p_mon IN VARCHAR2) IS--prepare data for emas report 243
--etwcs_1648b 103114036
--etwcs_1644  103068043
--etwcs_1641  103068042
--etwcs_1622  103048174
--etwcs_1616  103067999
--etwcs_1604  103065470
--etwcs_1647  103064742
--etwcs_1621  103064495
--etwcs_1611  103103878
--etwcs_1601  103103039
start_date			DATE;
end_date			DATE;
ms_date				DATE;
me_date				DATE;
no_bkdn_case		 NUMBER;
no_acc_case			 NUMBER;
no_minor			 NUMBER;
no_injury			 NUMBER;
no_fatal			 NUMBER;
bkdn_rate			 NUMBER(5,2);
acc_rate			 NUMBER(5,2);
cd1648b_weekly_count	 NUMBER(9);
cd1644_weekly_count	 NUMBER(9);
cd1641_weekly_count	 NUMBER(9);
slipm_weekly_count	 NUMBER(9);
slipg_weekly_count	 NUMBER(9);
slipc_weekly_count	 NUMBER(9);
slipl_weekly_count	 NUMBER(9);
slipn_weekly_count	 NUMBER(9);
sliph_weekly_count	 NUMBER(9);
slipd_weekly_count	 NUMBER(9);
cd1648b_daily_count	 NUMBER(9);
cd1644_daily_count	 NUMBER(9);
cd1641_daily_count	 NUMBER(9);
slipm_daily_count	 NUMBER(9);
slipg_daily_count	 NUMBER(9);
slipc_daily_count	 NUMBER(9);
slipl_daily_count	 NUMBER(9);
slipn_daily_count	 NUMBER(9);
sliph_daily_count	 NUMBER(9);
slipd_daily_count	 NUMBER(9);
weekly_count	 NUMBER(9);
daily_count	 NUMBER(9);
total_daily_count	 NUMBER;
mon_day				 DATE;
temp_count1			 NUMBER;
temp_count2			 NUMBER;
temp_CD1622			 NUMBER;
temp_CD1616			 NUMBER;
temp_CD1641			 NUMBER;
temp_CD1621			 NUMBER;
temp_CD1611			 NUMBER;

i					 NUMBER;
week_count			 NUMBER;
mil_km_travelled	 NUMBER(9,2);
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'EMAS_TUN_OPR_RPRT3');

--This report is only for CTE Tunnle
start_date := TO_DATE(p_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
--initialize for CTE tunnel
no_minor:=0;
no_injury:=0;
no_fatal:=0;
cd1648b_daily_count:=0;
cd1644_daily_count:=0;
cd1641_daily_count:=0;
slipm_daily_count:=0;
slipg_daily_count:=0;
slipc_daily_count:=0;
slipl_daily_count:=0;
slipn_daily_count:=0;
sliph_daily_count:=0;
slipd_daily_count:=0;
week_count:=0;

-------------------------- CTE Tunnel ----------------------
--total number of breakdown and unattend vehicle cases for CTE tunnel  
SELECT COUNT(*) INTO no_bkdn_case FROM HIST_IR WHERE start_time>=start_date
  AND start_time<end_date AND road_name='TUN' AND TYPE IN (3,14);

ms_date:=TRUNC(start_date,'D')+1;--first monday;
WHILE (ms_date+6)<end_date LOOP
  --initial for every week
  temp_count1:=0;
  temp_count2:=0;
  temp_CD1622:=0;
  temp_CD1616:=0;
  temp_CD1641:=0;
  temp_CD1621:=0;
  temp_CD1611:=0;
  cd1648b_weekly_count:=0;
  cd1644_weekly_count:=0;
  cd1641_weekly_count:=0;
  slipm_weekly_count:=0;
  slipg_weekly_count:=0;
  slipc_weekly_count:=0;
  slipl_weekly_count:=0;
  slipn_weekly_count:=0;
  sliph_weekly_count:=0;
  slipd_weekly_count:=0;
  --dbms_output.put_line('DATE:'||TO_CHAR(ms_date,'YYYYMMDD'));
  
  --for CD 1648B 
  SELECT NVL(SUM(ROUND(vol/12)),0) INTO cd1648b_weekly_count FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>ms_date
    AND date_time<=(ms_date+7) AND link_id=103114036;
  --dbms_output.put_line('CD1648B:'||cd1648b_weekly_count);
  --for CD 1644
  SELECT NVL(SUM(ROUND(vol/12)),0) INTO cd1644_weekly_count FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>ms_date
    AND date_time<=(ms_date+7) AND link_id=103068043;
  --dbms_output.put_line('CD1644:'||cd1644_weekly_count);
  --for CD 1641
  SELECT NVL(SUM(ROUND(vol/12)),0) INTO cd1641_weekly_count FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>ms_date
    AND date_time<=(ms_date+7) AND link_id=103068042;
  --dbms_output.put_line('CD1641:'||cd1641_weekly_count);
  
  FOR i IN 0..6 LOOP  
    --or Slip M (CD1622-CD1644)
    --CD1622
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_CD1622 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103048174;        
    --CD1644
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count2 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103068043;
    slipm_weekly_count:=slipm_weekly_count+(temp_CD1622-temp_count2);

    --for Slip G (CD1616-CD1622)
    --CD1616
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_CD1616 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103067999;      
    slipg_weekly_count:=slipg_weekly_count+(temp_CD1616-temp_CD1622);

    --for Slip C (CD1604-CD1616)
    --CD1604
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count1 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103065470;
    slipc_weekly_count:=slipc_weekly_count+(temp_count1-temp_CD1616);

    --for Slip L (CD1647-CD1641)
    --CD1647
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count1 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103064742;
    --CD1641
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_CD1641 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103068042;
    slipl_weekly_count:=slipl_weekly_count+(temp_count1-temp_CD1641);

    --for Slip N (CD1621-CD1641)
    --CD1621
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_CD1621 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103064495;
    slipn_weekly_count:=slipn_weekly_count+(temp_CD1621-temp_CD1641);

    --for Slip H (CD1611-CD1621)
    --CD1611
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_CD1611 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103103878;
    sliph_weekly_count:=sliph_weekly_count+(temp_CD1611-temp_CD1621);

    --for Slip D (CD1601-CD1611)
    --CD1601
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count1 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103103039;
    slipd_weekly_count:=slipd_weekly_count+(temp_count1-temp_CD1611);
  END LOOP;
  
  cd1648b_daily_count:=cd1648b_daily_count+ROUND((cd1648b_weekly_count/7)*0.9);
  cd1644_daily_count:=cd1644_daily_count+ROUND((cd1644_weekly_count/7)*3.6);
  cd1641_daily_count:=cd1641_daily_count+ROUND((cd1641_weekly_count/7)*3.6);
  
  slipm_daily_count:=slipm_daily_count+ROUND((slipm_weekly_count/7)*3.25);
  slipg_daily_count:=slipg_daily_count+ROUND((slipg_weekly_count/7)*1.45);
  slipc_daily_count:=slipc_daily_count+ROUND((slipc_weekly_count/7)*0.9);
  slipl_daily_count:=slipl_daily_count+ROUND((slipl_weekly_count/7)*0.85);
  slipn_daily_count:=slipn_daily_count+ROUND((slipn_weekly_count/7)*3.1);
  sliph_daily_count:=sliph_daily_count+ROUND((sliph_weekly_count/7)*1.5);
  slipd_daily_count:=slipd_daily_count+ROUND((slipd_weekly_count/7)*0.9);
  
  week_count:=week_count+1;
  --dbms_output.put_line('week:'||week_count);
  ms_date:=ms_date+7;
END LOOP;

mil_km_travelled:=((((cd1648b_daily_count+cd1644_daily_count+cd1641_daily_count+slipm_daily_count+
  slipg_daily_count+slipc_daily_count+slipl_daily_count+slipn_daily_count+sliph_daily_count+
  slipd_daily_count)/week_count)/1000000)*365)/12;

IF (mil_km_travelled<>0) THEN
  bkdn_rate:=ROUND((no_bkdn_case/mil_km_travelled),2);
ELSE
  bkdn_rate:=0;
END IF;

--total number of accident cases for CTE tunnel
SELECT COUNT(*) INTO no_acc_case FROM HIST_IR WHERE start_time>=start_date
  AND start_time<end_date AND road_name='TUN' AND TYPE=0;
  
FOR cACC IN (SELECT b.fatal_no,b.serious_no,b.slight_no FROM HIST_IR a, HIST_IR_ACC b
  WHERE a.start_time>=start_date AND a.start_time<end_date
  AND a.road_name='TUN' AND a.TYPE=0 AND a.ir_id=b.ir_id) LOOP
  IF cACC.fatal_no<>0 THEN
	no_fatal:=no_fatal+1;
  ELSIF (cACC.serious_no<>0 OR cACC.slight_no<>0) THEN
	no_injury:=no_injury+1;
  ELSE
	no_minor:=no_minor+1;
  END IF;
END LOOP;

IF (mil_km_travelled<>0) THEN
  acc_rate:=ROUND((no_acc_case/mil_km_travelled),2);
ELSE
  acc_rate:=0;
END IF;

INSERT INTO EMAS_TUN_OPR_RPRT3 (yyyymm,eway_name,no_bkdn,bkdn_rate,no_fatal,no_injury,no_minor,acc_rate,no_acc)
  VALUES (p_mon,'TUN',no_bkdn_case,bkdn_rate,no_fatal,no_injury,no_minor,acc_rate,no_acc_case);
COMMIT;

-------------------------- FCT, WSV and KPE Tunnel ---------------------- 
for ctun in (select distinct eway_lab from eway_config where eway_lab in ('FCT','WVT','KPE')) loop   
    week_count:=0;      
    no_minor:=0;
    no_injury:=0;
    no_fatal:=0;
    total_daily_count:=0;
    mil_km_travelled:=0;acc_rate:=0;bkdn_rate:=0;
    no_bkdn_case:=0;no_acc_case:=0;
    --total number of breakdown and unattend vehicle cases for FCT tunnel  
    SELECT COUNT(*) INTO no_bkdn_case FROM HIST_IR WHERE start_time>=start_date
      AND start_time<end_date AND road_name=ctun.eway_lab AND ((road_name = 'KPE' and loc_type = 1) or 
                road_name <> 'KPE') 
      AND TYPE IN (3,14);
      
    IF ctun.eway_lab in ('FCT','WVT') THEN      
        
        SELECT NVL(SUM(ROUND(hist_st_traffic_measure.volume/12)),0) INTO total_daily_count FROM HIST_ST_TRAFFIC_MEASURE, 
        (SELECT distinct link_id FROM ST_EQUIP_MAPPING 
        WHERE (ctun.eway_lab = 'FCT' and (equip_id like '%\_00\_%' escape '\')) or (ctun.eway_lab in ('WVT') and (equip_id like '%\_01\_%' escape '\'))) eqt_map      
        WHERE hist_st_traffic_measure.link_id = eqt_map.link_id  
        and hist_st_traffic_measure.date_time>start_date AND hist_st_traffic_measure.date_time<=end_date   
        AND hist_st_traffic_measure.lane_id = -99;  
          
    ELSIF ctun.eway_lab = 'KPE' THEN  
    
        SELECT NVL(SUM(ROUND(hist_kpe_traffic_measure.vol/12)),0) INTO total_daily_count FROM HIST_KPE_TRAFFIC_MEASURE, (SELECT distinct link_id FROM kpe_equip_mapping ) eqt_map     
        WHERE hist_kpe_traffic_measure.link_id = eqt_map.link_id 
        and hist_kpe_traffic_measure.date_time>start_date AND hist_kpe_traffic_measure.date_time<=end_date;   

    END IF;
    mil_km_travelled:=total_daily_count/1000000*365;
    --mil_km_travelled:=(((total_daily_count/week_count)/1000000)*365)/12;
    
    IF (mil_km_travelled<>0) THEN
      bkdn_rate:=ROUND((no_bkdn_case/mil_km_travelled),2);
    ELSE
      bkdn_rate:=0;
    END IF;
    
    --total number of accident cases  
    SELECT COUNT(*) INTO no_acc_case FROM HIST_IR WHERE start_time>=start_date
      AND start_time<end_date AND road_name=ctun.eway_lab AND ((road_name = 'KPE' and loc_type = 1) or 
                road_name <> 'KPE')  
      AND TYPE=0;  
    
    FOR cACC IN (SELECT b.fatal_no,b.serious_no,b.slight_no FROM HIST_IR a, HIST_IR_ACC b
      WHERE a.start_time>=start_date AND a.start_time<end_date 
      AND a.road_name=ctun.eway_lab AND ((a.road_name = 'KPE' and a.loc_type = 1) or 
                a.road_name <> 'KPE')    
      AND a.TYPE=0 AND a.ir_id=b.ir_id) LOOP
      IF cACC.fatal_no<>0 THEN
            no_fatal:=no_fatal+1;
      ELSIF (cACC.serious_no<>0 OR cACC.slight_no<>0) THEN
            no_injury:=no_injury+1;
      ELSE
            no_minor:=no_minor+1;
      END IF;
    END LOOP;
    
    IF (mil_km_travelled<>0) THEN
      acc_rate:=ROUND((no_acc_case/mil_km_travelled),2);
    ELSE
      acc_rate:=0;
    END IF;
    
    INSERT INTO EMAS_TUN_OPR_RPRT3 (yyyymm,eway_name,no_bkdn,bkdn_rate,no_fatal,no_injury,no_minor,acc_rate,no_acc)
      VALUES (p_mon,ctun.eway_lab,no_bkdn_case,bkdn_rate,no_fatal,no_injury,no_minor,acc_rate,no_acc_case);
    COMMIT;
      
end loop; 

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_243','SP:EMAS Tunnel Operational Report 3','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_243','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_243;


PROCEDURE SP_STM_EMAS_244(p_mon IN VARCHAR2) IS--prepare data from emas report 244
start_date			DATE;
end_date			DATE;
no_sos_case			 NUMBER;
no_case				 NUMBER;
sos_percent			 NUMBER(4,1);
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'EMAS_TUN_OPR_RPRT4');

start_date := TO_DATE(p_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
--for all the tunnel expressways
FOR cEWAY IN (SELECT distinct eway_lab FROM EWAY_CONFIG WHERE eway_lab in ('TUN','FCT','WVT','KPE','MCE') ) LOOP 

  SELECT COUNT(*) INTO no_case FROM HIST_IR WHERE start_time>=start_date
    AND start_time<end_date AND road_name=cEWAY.eway_lab AND ((road_name = 'KPE' and loc_type = 1) or 
                road_name <> 'KPE') 
    AND TYPE IN (0,3,14);
    
  SELECT COUNT(*) INTO no_sos_case FROM HIST_IR WHERE start_time>=start_date
    AND start_time<end_date AND road_name=cEWAY.eway_lab AND ((road_name = 'KPE' and loc_type = 1) or 
                road_name <> 'KPE') 
    AND TYPE IN (0,3,14) AND source=0;
    
  IF no_case=0 THEN
    sos_percent:=0;
  ELSE
    sos_percent:=ROUND((no_sos_case/no_case)*100,1);
  END IF;
  INSERT INTO EMAS_TUN_OPR_RPRT4(yyyymm,eway_name,sos_case,sos_percent) VALUES (p_mon,cEWAY.eway_lab,no_sos_case,sos_percent);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_244','SP:EMAS Tunnel Operational Report 4','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_244','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_244;


PROCEDURE SP_STM_EMAS_245(p_mon IN VARCHAR2) IS--prepare data for emas report 245
no_veh	  			 NUMBER;
no_veh_towed	 	 NUMBER;
clearance			 NUMBER(10,1);
response			 NUMBER(10,1);
total_resp_time		NUMBER(10,1);
no_response				 NUMBER;
avg_resp			 NUMBER(10,1);
no_clearance			 NUMBER;
total_clear_time	NUMBER(10,1);
avg_clear			 NUMBER(10,1);
resp_percent_count	 NUMBER;
resp_percent		 NUMBER(4,1);
clear_percent_count	 NUMBER;
clear_percent		 NUMBER(4,1);
reco_percent		 NUMBER(4,1);
reco_percent_count	 NUMBER;
resp_flag			BOOLEAN;
clear_flag			BOOLEAN;
start_date			DATE;
end_date			DATE;
dummyDate			DATE;
m_arri_date			DATE;
m_depart_date		DATE;
i					NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'EMAS_TUN_OPR_RPRT5');

start_date := TO_DATE(p_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each tunnel expressway
FOR cEWAY IN (SELECT distinct eway_lab FROM EWAY_CONFIG WHERE eway_lab in ('TUN','FCT','WVT','KPE','MCE')) LOOP
  --select total number of vehicle attended
    SELECT COUNT(a.ir_id) INTO no_veh
    FROM HIST_TOW a, HIST_IR b
    WHERE b.start_time>=start_date
    AND b.start_time<end_date
    AND b.road_name=cEWAY.eway_lab AND ((b.road_name = 'KPE' and b.loc_type = 1) or 
                    b.road_name <> 'KPE')
    AND b.TYPE IN (0,3,14)
    AND b.ir_id=a.ir_id
    AND a.towing_type IN (0,1);
    -- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested by lsp, ngbc on 8 Oct 04
    --AND a.depart_date>TO_DATE('1971','yyyy');

  --select total number of vehicle towed
    SELECT COUNT(a.ir_id) INTO no_veh_towed FROM HIST_TOW a, HIST_IR b
	WHERE b.start_time>=start_date AND b.start_time<end_date AND b.road_name=cEWAY.eway_lab 
        AND ((b.road_name = 'KPE' and b.loc_type = 1) or b.road_name <> 'KPE')  
	AND b.TYPE IN (0,3,14) AND b.ir_id=a.ir_id AND a.towing_type=0;
  --init for each tunnel expressway
  no_clearance:=0;
  no_response:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0;
  clear_percent_count:=0;
  resp_percent_count:=0;
  reco_percent_count:=0;
  resp_percent:=0.0;
  clear_percent:=0.0;
  reco_percent:=0.0;
  FOR cIR IN (SELECT ir_id FROM HIST_IR WHERE START_TIME>=start_date AND START_TIME<end_date
	AND road_name=cEWAY.EWAY_LAB AND ((road_name = 'KPE' and loc_type = 1) or 
                road_name <> 'KPE')  
        AND TYPE IN (0,3,14)) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	response:=null;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate AND notify_date>dummyDate
	  AND TOWING_TYPE IN (0,1) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  response:=cRESP.rtime;
	  total_resp_time:=total_resp_time+response;
	  no_response:=no_response+1;
      
--	  IF resp_time<=10 THEN
--	    resp_percent_count:=resp_percent_count+1;
--	  END IF;
	  EXIT;
	END LOOP;
	--select clear time (the earliest notify date or the earliest arrival date if notify date is the same
	--the maximum of depart date for each IR)
	clear_flag:=FALSE;
	i:=0;
	m_depart_date:=dummyDate;
	FOR cARRI IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE FROM HIST_TOW
	  WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate AND DEPART_DATE>dummyDate
	  AND notify_date>dummyDate
	  -- Soon Peng advise to add assist status on 7 Sep. 04
	  AND TOWING_TYPE IN (0,1)
	  ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  clear_flag:=TRUE;
	  IF i=0 THEN
	    m_arri_date:=cARRI.ARRI_DATE;
		i:=i+1;
	  END IF;
	  IF m_depart_date<cARRI.DEPART_DATE THEN
	    m_depart_date:=cARRI.DEPART_DATE;
	  END IF;
	END LOOP;
        
        clearance := null;
	IF clear_flag THEN
	  clearance:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  --dbms_output.put_line('clear time:'||clear_time);
	  total_clear_time:=total_clear_time+clearance;
	  no_clearance:=no_clearance+1;
	  --dbms_output.put_line('no clear:'||no_clear);
--	  IF clear_time<=8 THEN
--	    clear_percent_count:=clear_percent_count+1;
--	  END IF;
--	  IF (resp_time+clear_time)<=18 THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;
	END IF;
        
        if resp_flag or clear_flag then 
          INSERT INTO EMAS_TUN_OPR_RPRT5(yyyymm,eway_name,resp_time,clear_time) VALUES (p_mon,cEWAY.eway_lab,response,clearance);
        end if;
        
  END LOOP;
  IF no_response<>0 THEN
--    resp_percent:=ROUND((resp_percent_count/no_resp)*100,1);
	avg_resp:=ROUND(total_resp_time/no_response,1);
  END IF;
  IF no_clearance<>0 THEN
    avg_clear:=ROUND(total_clear_time/no_clearance,1);
--    clear_percent:=ROUND((clear_percent_count/no_clear)*100,1);
--	reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
  END IF;
  INSERT INTO EMAS_TUN_OPR_RPRT5(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,no_resp,no_clear) 
    VALUES (p_mon,cEWAY.eway_lab,no_veh,no_veh_towed,avg_resp,avg_clear,no_response,no_clearance);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_245','SP:EMAS Tunnel Operational Report 5','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_245','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_245;


PROCEDURE SP_STM_EMAS_246(p_mon IN VARCHAR2) IS--prepare data for emas report 246
no_veh	  			 NUMBER;
no_veh_towed	 	 NUMBER;
response			 NUMBER(10,1);
total_resp_time		NUMBER(10,1);
no_response				 NUMBER;
avg_resp			 NUMBER(10,1);
clearance			 NUMBER(10,1);
no_clearance			 NUMBER;
total_clear_time	NUMBER(10,1);
avg_clear			 NUMBER(10,1);
resp_percent_count	 NUMBER;
resp_percent		 NUMBER(4,1);
clear_percent_count	 NUMBER;
clear_percent		 NUMBER(4,1);
reco_percent		 NUMBER(4,1);
reco_percent_count	 NUMBER;
resp_flag			BOOLEAN;
clear_flag			BOOLEAN;
start_date			DATE;
end_date			DATE;
dummyDate			DATE;
m_arri_date			DATE;
m_depart_date		DATE;
i					NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'EMAS_TUN_OPR_RPRT6');

start_date := TO_DATE(p_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each tunnel expressway
FOR cEWAY IN (SELECT distinct eway_lab FROM EWAY_CONFIG WHERE eway_lab in ('TUN','FCT','WVT','KPE','MCE')) LOOP

    SELECT COUNT(a.ir_id) INTO no_veh
    FROM HIST_TOW a, HIST_IR b
    WHERE b.start_time>=start_date
    AND b.start_time<end_date
    AND b.road_name=cEWAY.eway_lab  
    AND ((b.road_name = 'KPE' and b.loc_type = 1) or 
                    b.road_name <> 'KPE')  
    AND b.TYPE IN (3,14)
    AND b.ir_id=a.ir_id
    AND a.towing_type IN (0,1)
    AND a.towed_veh_cat IN (1,2,3,4);
    -- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested by lsp, ngbc on 8 Oct 04
    --AND a.depart_date>TO_DATE('1971','yyyy');

  --dbms_output.put_line('no veh:'||no_veh);
  --select total number of vehicle towed
  SELECT COUNT(a.ir_id) INTO no_veh_towed FROM HIST_TOW a, HIST_IR b
	WHERE b.start_time>=start_date AND b.start_time<end_date AND b.road_name=cEWAY.eway_lab 
        AND ((b.road_name = 'KPE' and b.loc_type = 1) or b.road_name <> 'KPE')  
	AND b.TYPE IN (3,14) AND b.ir_id=a.ir_id AND a.towing_type=0 AND a.towed_veh_cat IN (1,2,3,4);
  --dbms_output.put_line('no veh towed :'||no_veh_towed);
  --init for each expressway
  no_clearance:=0;
  no_response:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=.00;
  clear_percent_count:=0;
  resp_percent_count:=0;
  reco_percent_count:=0;
  resp_percent:=0.0;
  clear_percent:=0.0;
  reco_percent:=0.0;
  FOR cIR IN (SELECT ir_id FROM HIST_IR WHERE START_TIME>=start_date AND START_TIME<end_date
	AND road_name=cEWAY.EWAY_LAB AND ((road_name = 'KPE' and loc_type = 1) or 
                road_name <> 'KPE')   
        AND TYPE IN (3,14)) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	response:=null;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate
	  AND notify_date>dummyDate
	  AND TOWING_TYPE IN (0,1) AND towed_veh_cat IN (1,2,3,4) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  response:=cRESP.rtime;
	  total_resp_time:=total_resp_time+response;
	  no_response:=no_response+1;
--	  IF resp_time<=10 THEN
--	    resp_percent_count:=resp_percent_count+1;
--	  END IF;
	  EXIT;
	END LOOP;
	--select clear time (the earliest notify date or the earliest arrival date if notify date is the same
	--the maximum of depart date for each IR)
	i:=0;
	clear_flag:=FALSE;
	m_depart_date:=dummyDate;
	FOR cCLEAR IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE FROM HIST_TOW
	  WHERE IR_ID=cIR.IR_ID AND DEPART_DATE>dummyDate AND notify_date>dummyDate
	  AND ARRI_DATE>dummyDate AND TOWING_TYPE=0 AND towed_veh_cat IN (1,2,3,4)
	  ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  clear_flag:=TRUE;
	  IF i=0 THEN
	    m_arri_date:=cCLEAR.ARRI_DATE;
		i:=i+1;
	  END IF;
	  IF m_depart_date<cCLEAR.DEPART_DATE THEN
	  	 m_depart_date:=cCLEAR.DEPART_DATE;
	  END IF;
	END LOOP;
        clearance:=null;
	IF clear_flag THEN
	  clearance:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clearance;
	  no_clearance:=no_clearance+1;
--	  IF clear_time<=8 THEN
--	    clear_percent_count:=clear_percent_count+1;
--	  END IF;
--	  IF (resp_time+clear_time)<=18 THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;
	END IF;
        
        if resp_flag or clear_flag then 
          INSERT INTO EMAS_TUN_OPR_RPRT6(yyyymm,eway_name,resp_time,clear_time) VALUES (p_mon,cEWAY.eway_lab,response,clearance);
        end if;
  END LOOP;
  IF no_response<>0 THEN
--    resp_percent:=ROUND((resp_percent_count/no_resp)*100,1);
	avg_resp:=ROUND(total_resp_time/no_response,1);
  END IF;
  IF no_clearance<>0 THEN
    avg_clear:=ROUND(total_clear_time/no_clearance,1);
--    clear_percent:=ROUND((clear_percent_count/no_clear)*100,1);
--	reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
  END IF;
  INSERT INTO EMAS_TUN_OPR_RPRT6(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,
    no_resp,no_clear) VALUES (p_mon,cEWAY.eway_lab,no_veh,
	no_veh_towed,avg_resp,avg_clear,no_response,no_clearance);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_246','SP:EMAS Tunnel Operational Report 6','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_246','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_246;


PROCEDURE SP_STM_EMAS_247(p_mon IN VARCHAR2) IS--prepare data for emas report 247
no_veh	  			 NUMBER;
no_veh_towed	 	 NUMBER;
response			 NUMBER(10,1);
total_resp_time		NUMBER(10,1);
no_response				 NUMBER;
avg_resp			 NUMBER(10,1);
clearance			 NUMBER(10,1);
no_clearance			 NUMBER;
total_clear_time	NUMBER(10,1);
avg_clear			 NUMBER(10,1);
resp_percent_count	 NUMBER;
resp_percent		 NUMBER(4,1);
clear_percent_count	 NUMBER;
clear_percent		 NUMBER(4,1);
reco_percent		 NUMBER(4,1);
reco_percent_count	 NUMBER;
resp_flag			BOOLEAN;
clear_flag			BOOLEAN;
start_date			DATE;
end_date			DATE;
dummyDate			DATE;
m_arri_date			DATE;
m_depart_date		DATE;
i					NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'EMAS_TUN_OPR_RPRT7');


start_date := TO_DATE(p_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each tunnel expressway
FOR cEWAY IN (SELECT distinct eway_lab FROM EWAY_CONFIG WHERE eway_lab in ('TUN','FCT','WVT','KPE','MCE')) LOOP 
  --select total number of vehicle attended
    SELECT COUNT(a.ir_id) INTO no_veh
    FROM HIST_TOW a, HIST_IR b
    WHERE b.start_time>=start_date
    AND b.start_time<end_date
    AND b.road_name=cEWAY.eway_lab  
    AND ((b.road_name = 'KPE' and b.loc_type = 1) or 
                    b.road_name <> 'KPE')   
    AND ((b.TYPE=0 AND b.ir_id=a.ir_id AND a.towing_type IN (0,1)) 
            OR (b.TYPE IN (3,14) AND b.ir_id=a.ir_id AND a.towing_type IN (0,1) AND a.towed_veh_cat IN (5,6)));
    -- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested by lsp, ngbc on 8 Oct 04
    --AND a.depart_date>TO_DATE('1971','yyyy');

  --select total number of vehicle towed
  SELECT COUNT(a.ir_id) INTO no_veh_towed FROM HIST_TOW a, HIST_IR b
	WHERE b.start_time>=start_date AND b.start_time<end_date AND b.road_name=cEWAY.eway_lab   
        AND ((b.road_name = 'KPE' and b.loc_type = 1) or 
                b.road_name <> 'KPE')  
	AND ((b.TYPE=0 AND b.ir_id=a.ir_id AND a.towing_type=0)
	OR (b.TYPE IN (3,14) AND b.ir_id=a.ir_id AND a.towing_type=0 AND a.towed_veh_cat IN (5,6)));
  --init for each tunnel expressway
  no_clearance:=0;
  no_response:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0;
  clear_percent_count:=0;
  resp_percent_count:=0;
  reco_percent_count:=0;
  resp_percent:=0.0;
  clear_percent:=0.0;
  reco_percent:=0.0;
  --for accident
  FOR cIR IN (SELECT ir_id FROM HIST_IR WHERE START_TIME>=start_date AND START_TIME<end_date
	AND road_name=cEWAY.EWAY_LAB AND ((road_name = 'KPE' and loc_type = 1) or 
                road_name <> 'KPE')   
        AND TYPE=0) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	response:=null;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate
	  AND notify_date>dummyDate
	  AND TOWING_TYPE IN (0,1) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  response:=cRESP.rtime;
	  total_resp_time:=total_resp_time+response;
	  no_response:=no_response+1;
--	  IF resp_time<=10 THEN
--	    resp_percent_count:=resp_percent_count+1;
--	  END IF;
	  EXIT;
	END LOOP;
	--select clear time (the earliest notify date or the earliest arrival date if notify date is the same
	--the maximum of depart date for each IR)
	i:=0;
	clear_flag:=FALSE;
	m_depart_date:=dummyDate;
	FOR cCLEAR IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE FROM HIST_TOW
	  WHERE IR_ID=cIR.IR_ID AND DEPART_DATE>dummyDate
	  AND notify_date>dummyDate
	  AND ARRI_DATE>dummyDate AND TOWING_TYPE=0
	  ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  clear_flag:=TRUE;
	  IF i=0 THEN
	    m_arri_date:=cCLEAR.ARRI_DATE;
		i:=i+1;
	  END IF;
	  IF m_depart_date<cCLEAR.DEPART_DATE THEN
	  	 m_depart_date:=cCLEAR.DEPART_DATE;
	  END IF;
	END LOOP;
        clearance:=null;
	IF clear_flag THEN
	  no_clearance:=no_clearance+1;
	  clearance:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clearance;
--	  IF clear_time<=8 THEN
--	    clear_percent_count:=clear_percent_count+1;
--	  END IF;
--	  IF (resp_time+clear_time)<=18 THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;
	END IF;
        
        if resp_flag or clear_flag THEN
            INSERT INTO EMAS_TUN_OPR_RPRT7(yyyymm,eway_name,resp_time,clear_time) VALUES (p_mon,cEWAY.eway_lab,response,clearance);      
        end if;
        
  END LOOP;
  
  --for breakdown and unattended of vehicle category 5,6
  FOR cIR IN (SELECT ir_id FROM HIST_IR WHERE START_TIME>=start_date AND START_TIME<end_date
	AND road_name=cEWAY.EWAY_LAB AND ((road_name = 'KPE' and loc_type = 1) or 
                road_name <> 'KPE')   
        AND TYPE IN (3,14)) LOOP 
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	response:=null;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate
	  AND notify_date>dummyDate
	  AND TOWING_TYPE IN (0,1) AND towed_veh_cat IN (5,6) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  response:=cRESP.rtime;
	  total_resp_time:=total_resp_time+response;
	  no_response:=no_response+1;
--	  IF resp_time<=10 THEN
--	    resp_percent_count:=resp_percent_count+1;
--	  END IF;
	  EXIT;
	END LOOP;
	--select clear time (the earliest notify date or the earliest arrival date if notify date is the same
	--the maximum of depart date for each IR)
	i:=0;
	clear_flag:=FALSE;
	m_depart_date:=dummyDate;
	FOR cCLEAR IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE FROM HIST_TOW
	  WHERE IR_ID=cIR.IR_ID AND DEPART_DATE>dummyDate
	  AND notify_date>dummyDate
	  AND ARRI_DATE>dummyDate AND TOWING_TYPE=0 AND towed_veh_cat IN (5,6)
	  ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  clear_flag:=TRUE;
	  IF i=0 THEN
	    m_arri_date:=cCLEAR.ARRI_DATE;
		i:=i+1;
	  END IF;
	  IF m_depart_date<cCLEAR.DEPART_DATE THEN
	  	 m_depart_date:=cCLEAR.DEPART_DATE;
	  END IF;
	END LOOP;
        clearance:=null;
	IF clear_flag THEN
	  no_clearance:=no_clearance+1;
	  clearance:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clearance;
--	  IF clear_time<=8 THEN
--	    clear_percent_count:=clear_percent_count+1;
--	  END IF;
--	  IF (resp_time+clear_time)<=18 THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;
	END IF;
        
        if resp_flag or clear_flag THEN
            INSERT INTO EMAS_TUN_OPR_RPRT7(yyyymm,eway_name,resp_time,clear_time) VALUES (p_mon,cEWAY.eway_lab,response,clearance);      
        end if;
  END LOOP;
  
  IF no_response<>0 THEN
--    resp_percent:=ROUND((resp_percent_count/no_resp)*100,1);
	avg_resp:=ROUND(total_resp_time/no_response,1);
  END IF;
  
  IF no_clearance<>0 THEN
    avg_clear:=ROUND(total_clear_time/no_clearance,1);
--    clear_percent:=ROUND((clear_percent_count/no_clear)*100,1);
--	reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
  END IF;
  
  INSERT INTO EMAS_TUN_OPR_RPRT7(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,
    no_resp,no_clear) VALUES (p_mon,cEWAY.eway_lab,no_veh,
	no_veh_towed,avg_resp,avg_clear,no_response,no_clearance);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_247','SP:EMAS Tunnel Operational Report 7','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_247','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_247;


PROCEDURE SP_STM_EMAS_248(p_mon IN VARCHAR2) IS--prepare data for emas report 248
--CHIN SWEE	(2.05--3.85)
--KG JAVA (4.34--5.15)
--EXIT2-havelock road (EXI_TUNSHAVELOCK)
--EXIT5-cairnhill circle (EXI_TUNSCAIRNHILL)
start_date			DATE;
end_date			DATE;
ms_date				DATE;
me_date				DATE;
csfrom				CHAR(4);
csto				CHAR(4);
kjfrom				CHAR(4);
kjto				CHAR(4);
exit2from			CHAR(4);
exit2to				CHAR(4);
exit5from			CHAR(4);
exit5to				CHAR(4);
l_cnt				NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

SELECT COUNT(*) INTO l_cnt FROM EMAS_TUN_OPR_RPRT8
WHERE SUBSTR(yyyymmdd,1,6)=p_mon;

IF l_cnt>0 THEN
   DELETE FROM EMAS_TUN_OPR_RPRT8
   WHERE SUBSTR(yyyymmdd,1,6)=p_mon;
END IF;

start_date := TO_DATE(p_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
ms_date:=start_date;
me_date:=ms_date+1;
csfrom:=' ';
csto:=' ';
kjfrom:=' ';
kjto:=' ';
exit2from:=' ';
exit2to:=' ';
exit5from:=' ';
exit5to:=' ';
WHILE ms_date<end_date LOOP
  --for each day
  FOR cIR IN (SELECT start_time,end_time,dn_point,loc_code,UPPER(loc_detail) detail FROM HIST_IR WHERE start_time>=ms_date AND start_time<me_date
    AND road_name='TUN' AND TYPE=8
    AND ((dir=1 AND loc_code=0 AND ((dn_point BETWEEN 2.05 AND 3.85) OR (dn_point BETWEEN 4.34 AND 5.15)))
    OR (loc_code=1 AND (UPPER(loc_detail)='CCEXI_TUNSCAIRNHILL' OR UPPER(loc_detail)='CCEXI_TUNSHAVELOCK'))) ORDER BY start_time) LOOP
	IF cIR.loc_code=0 THEN--main expressway
	  IF cIR.dn_point>=2.05 AND cIR.dn_point<=3.85 THEN
	    IF csfrom<>' ' THEN
		  INSERT INTO EMAS_TUN_OPR_RPRT8(yyyymmdd,kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to)
		    VALUES (TO_CHAR(ms_date,'YYYYMMDD'),kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to);
		  kjfrom:=' ';
		  kjto:=' ';
		  csfrom:=' ';
		  csto:=' ';
		  exit2from:=' ';
		  exit2to:=' ';
		  exit5from:=' ';
		  exit5to:=' ';
		END IF;
	    csfrom:=TO_CHAR(cIR.start_time,'HH24MI');
		csto:=TO_CHAR(cIR.end_time,'HH24MI');
	  ELSE
	    IF kjfrom<>' ' THEN
		  INSERT INTO EMAS_TUN_OPR_RPRT8(yyyymmdd,kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to)
		    VALUES (TO_CHAR(ms_date,'YYYYMMDD'),kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to);
		  kjfrom:=' ';
		  kjto:=' ';
		  csfrom:=' ';
		  csto:=' ';
		  exit2from:=' ';
		  exit2to:=' ';
		  exit5from:=' ';
		  exit5to:=' ';
		END IF;
	    kjfrom:=TO_CHAR(cIR.start_time,'HH24MI');
		kjto:=TO_CHAR(cIR.end_time,'HH24MI');
	  END IF;
	ELSE--exit
	  IF cIR.detail='CCEXI_TUNSCAIRNHILL' THEN--exit5
	    IF exit5from<>' ' THEN
		  INSERT INTO EMAS_TUN_OPR_RPRT8(yyyymmdd,kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to)
		    VALUES (TO_CHAR(ms_date,'YYYYMMDD'),kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to);
		  kjfrom:=' ';
		  kjto:=' ';
		  csfrom:=' ';
		  csto:=' ';
		  exit2from:=' ';
		  exit2to:=' ';
		  exit5from:=' ';
		  exit5to:=' ';
		END IF;
	    exit5from :=TO_CHAR(cIR.start_time,'HH24MI');
		exit5to:=TO_CHAR(cIR.end_time,'HH24MI');
	  ELSE
	    IF exit2from<>' ' THEN
		  INSERT INTO EMAS_TUN_OPR_RPRT8(yyyymmdd,kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to)
		    VALUES (TO_CHAR(ms_date,'YYYYMMDD'),kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to);
		  kjfrom:=' ';
		  kjto:=' ';
		  csfrom:=' ';
		  csto:=' ';
		  exit2from:=' ';
		  exit2to:=' ';
		  exit5from:=' ';
		  exit5to:=' ';
		END IF;
	    exit2from:=TO_CHAR(cIR.start_time,'HH24MI');
		exit2to:=TO_CHAR(cIR.end_time,'HH24MI');
	  END IF;
	END IF;
  END LOOP;
  IF (kjfrom<>' ' OR csfrom<>' 'OR exit2from<>' ' OR exit5from<>' ') THEN
    INSERT INTO EMAS_TUN_OPR_RPRT8(yyyymmdd,kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to)
	  VALUES (TO_CHAR(ms_date,'YYYYMMDD'),kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to);
    kjfrom:=' ';
    kjto:=' ';
    csfrom:=' ';
    csto:=' ';
    exit2from:=' ';
    exit2to:=' ';
    exit5from:=' ';
    exit5to:=' ';
  END IF;
  ms_date:=me_date;
  me_date:=me_date+1;
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_248','SP:EMAS Tunnel Operational Report 8','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_248','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_248;



END STM_EMAS_TUN_OPR;

/
