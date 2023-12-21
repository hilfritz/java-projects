--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Procedure DELETE_DATA_DAILY_JOB
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."DELETE_DATA_DAILY_JOB" IS

l_count 		NUMBER;
l_str			VARCHAR2(100);
l_table 		VARCHAR2(40);
l_date_field	VARCHAR2(20);
l_month			VARCHAR2(3);	
l_min_date		DATE;	

BEGIN

	FOR i IN 1..32 LOOP

		l_date_field:='date_time';
		l_month:='-12';
		
		IF i=1 THEN
		   	l_table:='hist_traffic_alert';
		   	l_month:='-6';
		ELSIF i=2 THEN
		   	l_table:='hist_eqp_cmd_log';
		ELSIF i=3 THEN
		   	l_table:='hist_ir_cmd_log';
		ELSIF i=4 THEN
		   	l_table:='hist_pp_cmd_log';
		ELSIF i=5 THEN
		   	l_table:='hist_ope_cmd_log';
			l_month:='-24';
		ELSIF i=6 THEN
		   	l_table:='hist_activated_ip';
		   	l_date_field:='activated_date';
		ELSIF i=7 THEN
		   	l_table:='hist_ctrl_err_log';
		ELSIF i=8 THEN
		   	l_table:='hist_pmcs_measure';
		ELSIF i=9 THEN
		   	l_table:='hist_attribute';
		ELSIF i=10 THEN
		   	l_table:='hist_emas_traffic_alert';
		   	l_month:='-6';
		ELSIF i=11 THEN
		   	l_table:='hist_glide_smd';
		ELSIF i=12 THEN
		   	l_table:='hist_glide_sa_data';
		ELSIF i=13 THEN
		   	l_table:='hist_glide_traffic_alert';
			l_month:='-6';
		ELSIF i=14 THEN
		   	l_table:='hist_tem_event';  
		   	l_date_field:='start_date';
		ELSIF i=15 THEN
		   	l_table:='hist_tem_plan';
		   	l_date_field:='gen_date';
		ELSIF i=16 THEN
		   	l_table:='ifm_case_activation';
		ELSIF i=17 THEN
		   	l_table:='hist_ifm_log';
			l_month:='-60';
		ELSIF i=18 THEN
			 l_table:='hist_work_order';
			 l_date_field:='status_time';
			 l_month:='-6';
		ELSIF i=19 THEN
			 l_table:='hist_umh_emas_tech_alarm';
			 l_month:='-6';
		ELSIF i=20 THEN
			 l_table:='hist_umh_glide_tech_alarm';
			 l_date_field:='start_time';
			 l_month:='-6';
		ELSIF i=21 THEN
			 l_table:='hist_umh_callin_tech_alarm';
			 l_month:='-6';
		ELSIF i=22 THEN
			 l_table:='hist_ts_fault';
		ELSIF i=23 THEN
			 l_table:='hist_jeyes_technical_alarm';
			 l_date_field:='start_time';
		ELSIF i=24 THEN
			 l_table:='hist_umh_reading_alarm'; 
			 l_month:='-6';
		ELSIF i=25 THEN
			 l_table:='hist_no_rt_attr'; 
			 l_date_field:='fels_ack_time';
			 l_month:='-6';
		ELSIF i=26 THEN
			  l_table:='hist_st_plant_reading';
		ELSIF i=27 THEN
			  l_table:='hist_st_attribute';
		ELSIF i=28 THEN
			  l_table:='hist_st_reading_alarm';
			  l_date_field:='close_time';
		ELSIF i=29 THEN
			  l_table:='hist_st_technical_alarm';
			  l_date_field:='end_time';
		ELSIF i=30 THEN
			  l_table:='hist_st_traffic_alert';
			  l_date_field:='ack_time';
			  l_month:='-6';
		ELSIF i=31 THEN
			  l_table:='hist_kpe_attribute';
		ELSIF i=32 THEN
			  l_table:='hist_kpe_travel_time';
		--ELSIF i=18 THEN
		--   	l_table:='old_erp_rate';  
		--	l_date_field:='eff_end_date';
		END IF;
					
		l_str:='select trunc(min('||l_date_field||'))+1 FROM '||l_table;

		--dbms_output.put_line(l_str);

		EXECUTE IMMEDIATE l_str INTO l_min_date;
		
		IF l_min_date<ADD_MONTHS(SYSDATE,l_month) THEN
--   	 		l_str:='delete from '||l_table||' where '||l_date_field||'<'''||l_min_date||'''';
   	 		l_str:='delete from '||l_table||' where '||l_date_field||'<'''||ADD_MONTHS(SYSDATE,l_month)||'''';
		--		dbms_output.put_line(l_str);
			insert into deletedata (tblname, vresult,data_time) values(l_table,'PENDING',sysdate);
   			EXECUTE IMMEDIATE l_str;
			COMMIT;
		END IF;
		
		--IF i<18 THEN
			l_str:='alter table '||l_table||' deallocate unused';      
			EXECUTE IMMEDIATE l_str;
      execute immediate 'update deletedata set vresult=''OK'' where tblname='''||l_table||''' and trunc(data_time)= trunc(sysdate) ';
		--END IF;
		
    
	END LOOP;

 exception
  when others then
  dbms_output.put_line(substr(sqlerrm,1,1000));	
END;

/
--------------------------------------------------------
--  DDL for Procedure DELETE_MONTH_DATA
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."DELETE_MONTH_DATA" (p_mon IN VARCHAR2,p_tablename IN VARCHAR2) IS

l_count NUMBER;
l_str	VARCHAR2(100);

BEGIN

	l_str:='select count(*) from '||p_tablename||' where yyyymm='||p_mon;

	EXECUTE IMMEDIATE l_str INTO l_count;

	IF l_count>0 THEN
   	 	l_str:='delete from '||p_tablename||' where yyyymm='||p_mon;
   		EXECUTE IMMEDIATE l_str;
	END IF;

END;

/
--------------------------------------------------------
--  DDL for Procedure PROC_TRUNCATE_REMOTE_TABLE
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."PROC_TRUNCATE_REMOTE_TABLE" (p_tablename varchar2) AS
BEGIN
   EXECUTE IMMEDIATE 'TRUNCATE TABLE ' || p_tablename;
END PROC_TRUNCATE_REMOTE_TABLE;

/
--------------------------------------------------------
--  DDL for Procedure SP_EA_ACC_BKDW_MONTHLY
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EA_ACC_BKDW_MONTHLY" (st_date in date, end_date in date) IS 

l_yyyymm CHAR(6); --st_date DATE;end_date DATE;
ir_id_row number; 
/*
used for report: All Accident and Breakdown Details for EMAS Arterial 
*/
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
  
-- Get last month --SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'yyyymm') INTO l_yyyymm FROM dual; --l_yyyymm := '200408';  --TO_CHAR(date_time,'RRRRMM')= l_yyyymm

    DELETE FROM EA_ACC_BKDW_MONTHLY WHERE date_time >= st_date and date_time < end_date + 1; 
    COMMIT; 

-- dbms_output.put_line('testing'); --st_date:=TO_DATE('20040801 000000','YYYYMMDD HH24MISS'); --st_date:=TO_DATE(TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') || '01 000000','YYYYMMDD HH24MISS');  --end_date:=LAST_DAY(st_date)+1;

 --for all the emas arterials and directions
 --FOR c1 IN (select distinct road_name, dir, eac_desc from eac_road_config, eac_config where eac_road_config.eac_id=eac_config.eac_id AND road_type='EAC') LOOP 

 --for each emas arterial and direction and accident 
    FOR c2 IN (SELECT a.start_time,a.ir_id,(a.els_id1||','||a.els_id2) els_id,a.dn_point,a.source,a.comments remarks,c.acc_type_desc, a.dir, t.eac_desc as road_name, t.dir_name      
	FROM HIST_IR a, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
         (select distinct eac_road_config.road_name, ir_dir.dir_id as dir, ir_dir.dir_desc as dir_name, eac_config.eac_desc 
         from ir_dir, eac_road_config, eac_config where lower(ir_dir.eway_name) = lower(eac_road_config.road_name) and ir_dir.dir_id = eac_road_config.dir    
         AND eac_road_config.road_type='EAC' and eac_road_config.eac_id=eac_config.eac_id ) t, 
        HIST_IR_ACC b,IR_ACCIDENT_TYPE c     
        WHERE a.DN_LINK_ID = lnk.LINK_ID AND lower(a.road_name) = lower(t.road_name) AND a.dir=t.dir    
        and a.ir_id=b.ir_id AND b.acc_type=c.acc_type_id       
        AND a.start_time>=st_date AND a.start_time<end_date + 1 AND a.TYPE=0  ) LOOP  
        ir_id_row := 0;
	 --dbms_output.put_line('id:'||c2.ir_id);
	 FOR c3 IN (SELECT notify_date,arri_date,depart_date,towed_veh_cat,towing_type,towing_veh_no,towing_company,towed_veh_no
	 FROM HIST_TOW WHERE ir_id=c2.ir_id) LOOP 
                ir_id_row := ir_id_row + 1; 
	 --dbms_output.put_line('towing type:'||c3.towing_type);
		IF (c3.towing_type=2) THEN--OTC/OTM
		 INSERT INTO EA_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,otc_arrived_time,otc_cleared_time,veh_no,company_name,remarks,source,towed_veh_no,IR_ID_SEQ,dir_desc)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,c2.acc_type_desc,2,c3.notify_date,c3.arri_date,c3.depart_date,c3.towing_veh_no,c3.towing_company,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,c2.dir_name);
		ELSE
		 INSERT INTO EA_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,tc_arrived_time,tc_cleared_time,remarks,source,towed_veh_no,IR_ID_SEQ,dir_desc)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,c2.acc_type_desc,c3.towing_type,c3.notify_date,c3.arri_date,c3.depart_date,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,c2.dir_name);
		END IF;
	 END LOOP;
    END LOOP;
    COMMIT;

	--for each emas arterial and direction and breakdown
    FOR c2 IN (SELECT a.start_time,a.ir_id,(a.els_id1||','||a.els_id2) els_id,a.dn_point,a.source,a.comments remarks,c.breakdown_type_desc, a.dir, t.eac_desc as road_name, t.dir_name     
	FROM HIST_IR a,   (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
        (select distinct eac_road_config.road_name, ir_dir.dir_id as dir, ir_dir.dir_desc as dir_name, eac_config.eac_desc 
         from ir_dir, eac_road_config, eac_config where lower(ir_dir.eway_name) = lower(eac_road_config.road_name) and ir_dir.dir_id = eac_road_config.dir    
         AND eac_road_config.road_type='EAC' and eac_road_config.eac_id=eac_config.eac_id ) t, 
  HIST_IR_BREAKDOWN b,IR_BREAKDOWN_TYPE c 
        WHERE a.DN_LINK_ID = lnk.LINK_ID AND lower(a.road_name) = lower(t.road_name)  AND a.dir=t.dir   AND  
        a.ir_id=b.ir_id AND b.breakdown_type=c.breakdown_type_id     --AND a.road_name=c1.eway_name AND a.dir=c1.dir_id          
	AND a.start_time>=st_date AND a.start_time<end_date + 1 AND a.TYPE=3 ) LOOP 
        ir_id_row := 0; 
	 FOR c3 IN (SELECT notify_date,arri_date,depart_date,towed_veh_cat,towing_type,towing_veh_no,towing_company,towed_veh_no
	 FROM HIST_TOW WHERE ir_id=c2.ir_id) LOOP  
                ir_id_row := ir_id_row + 1; 
                IF (c3.towing_type=2) THEN--OTC/OTM
		 INSERT INTO EA_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,otc_arrived_time,otc_cleared_time,veh_no,company_name,remarks,source,towed_veh_no,IR_ID_SEQ,dir_desc)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,c2.breakdown_type_desc,2,c3.notify_date,c3.arri_date,c3.depart_date,c3.towing_veh_no,c3.towing_company,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,c2.dir_name);
		ELSE
		 INSERT INTO EA_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,tc_arrived_time,tc_cleared_time,remarks,source,towed_veh_no,IR_ID_SEQ,dir_desc)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,c2.breakdown_type_desc,c3.towing_type,c3.notify_date,c3.arri_date,c3.depart_date,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,c2.dir_name);
		END IF;
	 END LOOP;
    END LOOP;
    COMMIT;
    
 	--for each emas arterial and direction and Unattended
    FOR c2 IN (SELECT a.start_time,a.ir_id,(a.els_id1||','||a.els_id2) els_id,a.dn_point,a.source,a.comments remarks, a.dir, t.eac_desc as road_name, t.dir_name     
	FROM HIST_IR a, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
           (select distinct eac_road_config.road_name, ir_dir.dir_id as dir, ir_dir.dir_desc as dir_name, eac_config.eac_desc 
         from ir_dir, eac_road_config, eac_config where lower(ir_dir.eway_name) = lower(eac_road_config.road_name) and ir_dir.dir_id = eac_road_config.dir    
         AND eac_road_config.road_type='EAC' and eac_road_config.eac_id=eac_config.eac_id ) t    
        WHERE a.DN_LINK_ID = lnk.LINK_ID AND lower(a.road_name) = lower(t.road_name)  AND a.dir=t.dir    
     --AND a.road_name=c1.eway_name AND a.dir=c1.dir_id 
	AND a.start_time>=st_date AND a.start_time<end_date + 1  AND a.TYPE=14) LOOP 
        ir_id_row := 0; 
	 FOR c3 IN (SELECT notify_date,arri_date,depart_date,towed_veh_cat,towing_type,towing_veh_no,towing_company,towed_veh_no
	 FROM HIST_TOW WHERE ir_id=c2.ir_id) LOOP  
                ir_id_row := ir_id_row + 1; 
                IF (c3.towing_type=2) THEN--OTC/OTM
		 INSERT INTO EA_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,otc_arrived_time,otc_cleared_time,veh_no,company_name,remarks,source,towed_veh_no,IR_ID_SEQ,dir_desc)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,'Unattended',2,c3.notify_date,c3.arri_date,c3.depart_date,c3.towing_veh_no,c3.towing_company,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,c2.dir_name);
		ELSE
		 INSERT INTO EA_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,tc_arrived_time,tc_cleared_time,remarks,source,towed_veh_no,IR_ID_SEQ,dir_desc)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,'Unattended',c3.towing_type,c3.notify_date,c3.arri_date,c3.depart_date,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,c2.dir_name);
		END IF;
	 END LOOP;
    END LOOP;
    COMMIT;
 --END LOOP;

  -- UPDATE EA_ACC_BKDW_MONTHLY a
  -- SET a.ir_id = NULL,a.els_id=NULL--,a.ch=NULL--,a.dir=NULL
  -- WHERE a.ROWID > ANY(SELECT b.ROWID FROM EA_ACC_BKDW_MONTHLY b WHERE a.ir_id = b.ir_id);
  --COMMIT;
   
      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_EA_ACC_BKDW_MONTHLY','SP:EMAS Arterial All Accident and Breakdwon Details','PARAMETERS: Start Date: '||st_date||', End Date: '||end_date, perfStart, perfTotal);
    COMMIT;

   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EA_ACC_BKDW_MONTHLY','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);

      COMMIT;

END SP_EA_ACC_BKDW_MONTHLY;

/
--------------------------------------------------------
--  DDL for Procedure SP_EA_DAILY_VOL
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EA_DAILY_VOL" 
  (
    p_equip_id1 IN VARCHAR2,
    p_equip_id2 IN VARCHAR2,
    p_sd        IN DATE,
    p_ed        IN DATE,
    p_vol1 OUT NUMBER,
    p_vol2 OUT NUMBER)
IS
  /******************************************************************************
  NAME:          sp_ea_daily_vol_by_camid
  PURPOSE:       To calculate the peak hour volume for the specified camera id.
  parameter:
  p_sd:               start date of the caculation period
  p_ed:                end date of the caculation period
  p_am_vol1,p_am_vol2:   return volume of the am peak hours (7-9) for east/north bound
  p_pm_vol1,p_pm_vol2:   return volume of the pm peak hours (5-7) for west/south bound
  calculation days:   from p_sd to p_ed, exclude public holiday
  Result in temp table:
  VISIONS:
  Ver        Date            Author                Description
  ---------  ----------       ---------------    ------------------------------------
  ******************************************************************************/
  l_day DATE;
  l_flag     NUMBER;
  l_vol      NUMBER;
  l_link_id1 NUMBER;
  l_link_id2 NUMBER;
  l_ed DATE;
  l_wrong_parameter EXCEPTION;
  l_cnt_days        NUMBER;
  err_num 		    NUMBER;
  err_msg 		    VARCHAR2(300);
  perfStart       TIMESTAMP;
  perfTotal       TIMESTAMP;

BEGIN

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
  
  IF p_sd>p_ed THEN
    RAISE l_wrong_parameter;
  END IF;
  /* get valid dates into temporary table*/
  l_day:= p_sd;
  l_ed :=p_ed+1;
  DELETE FROM EA_DAILY_VOL;
  LOOP
    BEGIN
      SELECT 1 INTO l_flag FROM HOLIDAY WHERE str_date=TO_CHAR(l_day,'yyyy')||'.'||TO_CHAR(l_day,'mm')||'.'||TO_CHAR(l_day,'dd');
    EXCEPTION
    WHEN NO_DATA_FOUND THEN
      INSERT INTO EA_DAILY_VOL VALUES(l_day);
    END;
    l_day  := l_day+1;
    IF l_day>l_ed THEN
      EXIT;
    END IF;
  END LOOP;
  
  p_vol1:=0;
  p_vol2:=0;
    
  /*equipment 1*/
  FOR cur              IN
  (SELECT /*+index(HIST_EAC_TRAFFIC_MEASURE INDX_HIST_EAC_TRAFFIC_MEASURE)*/ ROUND(SUM(vol)/(COUNT(DISTINCT TRUNC(date_time)))) AS vol
    FROM HIST_EAC_TRAFFIC_MEASURE A
    WHERE date_time                       >p_sd 
    AND date_time                        <=l_ed 
    AND trim(equip_id)                    =p_equip_id1  
   AND  MEASURE_TYPE = 2    
   AND  lane_id = 0 and lane_type = 9  
    AND trunc(date_time) IN
      (SELECT date_time FROM EA_DAILY_VOL
      )
    GROUP BY equip_id
  )
  LOOP
    p_vol1:=cur.vol;
  END LOOP;
  
  IF p_vol1 IS NULL THEN
    p_vol1  :=0;
  END IF;
  
  /*equipment 2*/
  FOR cur              IN
  (SELECT /*+index(HIST_EAC_TRAFFIC_MEASURE INDX_HIST_EAC_TRAFFIC_MEASURE)*/ ROUND(SUM(vol)/(COUNT(DISTINCT TRUNC(date_time)))) AS vol
    FROM HIST_EAC_TRAFFIC_MEASURE A
    WHERE date_time                       >p_sd 
    AND date_time                        <=l_ed  
    AND trim(equip_id)                    =p_equip_id2       
   AND  MEASURE_TYPE = 2    
   AND  lane_id = 0 and lane_type = 9  
    AND trunc(date_time) IN
      (SELECT date_time FROM EA_DAILY_VOL
      )
    GROUP BY equip_id
  )
  LOOP
    p_vol2:=cur.vol;
  END LOOP;
  
  IF p_vol2 IS NULL THEN
    p_vol2  :=0;
  END IF;
  
  
      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_EA_DAILY_VOL','SP:EMAS Arterial Daily Volume','PARAMETERS: Equip1: '||p_equip_id1||', Equip2:'||p_equip_id2||', Start Date: '||p_sd||', End Date: '||p_ed||', VOL1:'||p_vol1||', VOL2:'||p_vol2, perfStart, perfTotal);
    COMMIT;
    
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EA_DAILY_VOL','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);

      COMMIT;
      
END SP_EA_DAILY_VOL;

/
--------------------------------------------------------
--  DDL for Procedure SP_EA_ELS_OTHER_INFO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EA_ELS_OTHER_INFO" (p_startdate date, p_enddate date) IS 


--mdate DATE;
--last_mon CHAR(6);
str_date DATE;
end_date DATE;
dumyDate DATE;
m_notify DATE;
m_arri DATE;
m_depart DATE;
resp_time number;
clear_time number;
flag BOOLEAN;
i NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
  
   --SELECT ADD_MONTHS(SYSDATE,-1) INTO mdate FROM dual;
   --SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO last_mon FROM dual;
    str_date := p_startdate; 
    end_date := p_enddate + 1; 
   --DELETE FROM EA_ELS_OTH_INFO WHERE TO_CHAR(date_time,'YYYYMM') = p_mon; 
    DELETE FROM EA_ELS_OTH_INFO WHERE date_time >= str_date and date_time < p_enddate + 1;
   --str_date := TO_DATE(TO_CHAR(mdate,'YYYYMM')||'01 000000','YYYYMMDD HH24MISS');
   --str_date := TO_DATE(p_mon,'YYYYMM');
   --end_date := ADD_MONTHS(str_date,1);
   dumyDate := TO_DATE('1971','YYYY');
   i :=0;
   --select all the IR which happened in the month and type is road work, obstacle or miscellaneous

   FOR cIR IN (SELECT a.START_TIME,c.EAC_DESC, a.ROAD_NAME,a.IR_ID,a.ELS_ID1||','||a.ELS_ID2 AS ELS_ID,TYPE, 
              SUBSTR(a.COMMENTS,1,200) AS DETAIL, a.DN_POINT  
              FROM HIST_IR a, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk,  
              (select distinct EAC_ID, ROAD_NAME  from eac_road_config where road_type='EAC') b, EAC_CONFIG c  
              WHERE a.DN_LINK_ID = lnk.LINK_ID AND    
              lower(a.road_name)=lower(b.road_name)  
                    and b.EAC_ID=c.EAC_ID 
                    --and b.road_type='EAC'                    
                    and a.START_TIME>=str_date AND a.START_TIME<end_date 
                    and a.TYPE IN (1,5,9)) LOOP
	 flag := FALSE;
	 i := 0;
   	 --select all the tow infomation which towing type is tow or assist
	 FOR cTOW IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE  
	   FROM HIST_TOW WHERE IR_ID=cIR.IR_ID
	   AND TOWING_TYPE IN (0,1) AND NOTIFY_DATE > dumyDate ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	   IF i=0 THEN
	   	  --get the eariest notify date and it's arrival date
	   	  m_notify := cTOW.NOTIFY_DATE;
		  m_arri := cTOW.ARRI_DATE;
		  m_depart := cTOW.DEPART_DATE;
		  i := i+1;
	   ELSE
	   	  --get the latest depart date
	   	  IF (m_depart<cTOW.DEPART_DATE) THEN
		  	 m_depart := cTOW.DEPART_DATE;
		  END IF;
	   END IF;
	   flag := TRUE;
	 END LOOP;
         
	 IF flag THEN
         
                resp_time:=round((trunc(m_arri,'MI')-trunc(m_notify,'MI'))*1440);
                clear_time:=round((trunc(m_depart,'MI')-trunc(m_arri,'MI'))*1440);
              
                IF m_notify<dumyDate THEN
		   m_notify:=NULL;
                   resp_time:=NULL;
		END IF;
		IF m_arri<dumyDate THEN
		   m_arri:=NULL;
                   resp_time:=NULL;
                   clear_time:=NULL;
		END IF;
		IF m_depart<dumyDate THEN
		   m_depart:=NULL;
                   clear_time:=NULL;
		END IF;

	 	IF cIR.TYPE=1 THEN
	   	   	  INSERT INTO dbo.EA_ELS_OTH_INFO(DATE_TIME,EWAY_NAME,ELS_ID,IR_ID,RDWK,CALLED,ARRIVED,DEPARTURE,DETAIL,RESPONSE,CLEARANCE,DN_POINT,SEMI_EWAY)
		   	  VALUES (cIR.START_TIME,cIR.EAC_DESC,cIR.ELS_ID,cIR.IR_ID,'X',m_notify,m_arri,m_depart,cIR.DETAIL,resp_time,clear_time,cIR.DN_POINT,cIR.ROAD_NAME);

	 	ELSIF cIR.TYPE=5 THEN
	   	   	   INSERT INTO dbo.EA_ELS_OTH_INFO(DATE_TIME,EWAY_NAME,ELS_ID,IR_ID,OBS,CALLED,ARRIVED,DEPARTURE,DETAIL,RESPONSE,CLEARANCE,DN_POINT,SEMI_EWAY)
		  	   VALUES (cIR.START_TIME,cIR.EAC_DESC,cIR.ELS_ID,cIR.IR_ID,'X',m_notify,m_arri,m_depart,cIR.DETAIL,resp_time,clear_time,cIR.DN_POINT,cIR.ROAD_NAME);

                ELSE
	   	   	  INSERT INTO dbo.EA_ELS_OTH_INFO(DATE_TIME,EWAY_NAME,ELS_ID,IR_ID,MISC,CALLED,ARRIVED,DEPARTURE,DETAIL,RESPONSE,CLEARANCE,DN_POINT,SEMI_EWAY)
		  	  VALUES (cIR.START_TIME,cIR.EAC_DESC,cIR.ELS_ID,cIR.IR_ID,'X',m_notify,m_arri,m_depart,cIR.DETAIL,resp_time,clear_time,cIR.DN_POINT,cIR.ROAD_NAME);

		END IF;
	 END IF;
   END LOOP;
   
   COMMIT;
   
      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_EA_ELS_OTHER_INFO','SP:EMAS Arterial ELS Other Information','PARAMETERS: Start Date: '||p_startdate||', End Date: '||p_enddate, perfStart, perfTotal);
    COMMIT;

   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EA_ELS_OTHER_INFO','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);

      COMMIT;


END SP_EA_ELS_OTHER_INFO;

/
--------------------------------------------------------
--  DDL for Procedure SP_EA_HIST_MEASR_CURV
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EA_HIST_MEASR_CURV" (p_equip_id IN CHAR,p_sdate IN DATE,p_edate IN DATE,p_mcode IN VARCHAR2,p_inv IN NUMBER,p_lane_sel IN NUMBER,p_mtype IN NUMBER) IS 

mdate  	  		  DATE; 
msdate  	          DATE; 
medate  	          DATE; 
days                      NUMBER;
j	   		  NUMBER;
i                         NUMBER;
hourly_measure	          NUMBER;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

start_pos		  NUMBER;
end_pos			  NUMBER;

str_code		  NUMBER;
str_field		  VARCHAR2(10);
str_exec		  VARCHAR(200);

l_time                    NUMBER;
l_cnt                     NUMBER;


BEGIN
          
        -- Get Start Log Time
      perfStart := LOCALTIMESTAMP;
      
      EXECUTE IMMEDIATE 'truncate table EA_HIST_DATA_BUFFER';
      EXECUTE IMMEDIATE 'truncate table EA_HIST_MEASR_CURV';
      COMMIT;
      
      INSERT INTO EA_HIST_DATA_BUFFER 
      SELECT DISTINCT EQUIP_ID,DATE_TIME,VOL,OCC,SPEED,HEADWAY,DELAY,VEH_LENGTH,CLASS1,CLASS2,CLASS3,CLASS4,CLASS5,LANE_ID,LANE_TYPE,MEASURE_TYPE 
--      FROM (SELECT * FROM HIST_EAC_TRAFFIC_MEASURE WHERE date_time between p_sdate and p_edate+1)
      FROM (SELECT /*+index(HIST_EAC_TRAFFIC_MEASURE INDX_HIST_EAC_TRAFFIC_MEASURE)*/ * FROM HIST_EAC_TRAFFIC_MEASURE WHERE date_time between p_sdate and p_edate+1)
      WHERE 	date_time>p_sdate-p_inv/1440    
      AND 	date_time<=p_edate+1   
      AND	trim(equip_id)=trim(p_equip_id)      
      AND MEASURE_TYPE = p_mtype     
      AND ((p_lane_sel = 0 AND lane_id = 0 AND lane_type = 9) 
      OR (p_lane_sel <> 0 AND lane_id <> 0 AND lane_type <> 9));    
      
      COMMIT;
      
      start_pos:=1;
      end_pos:=1;
      
      days:=trunc(p_edate-p_sdate)+1;
      
      l_time:=(1440*days)-p_inv;
      
      WHILE (p_mcode IS NOT NULL AND end_pos>0) LOOP 
      
            IF SUBSTR(p_mcode,end_pos,1)=1 THEN
                    str_code:=end_pos;
            ELSE
                    str_code:=0;
            END IF;
      
            end_pos:=end_pos+1;
      
            IF end_pos>LENGTH(p_mcode) THEN
                    end_pos:=0;
            END IF;
      
            CASE str_code
                  WHEN 1  THEN str_field:='vol';
                            str_exec:='select round((AVG(vol)/60)*'||p_inv||')';
                  WHEN 2  THEN str_field:='occ';
                            str_exec:='select round(avg(occ))';
                  WHEN 3  THEN str_field:='speed';
                            str_exec:='select round(avg(speed))';
                  WHEN 4  THEN str_field:='headway';
                            str_exec:='select avg(headway)';
                  --WHEN 5  THEN str_field:='delay';
                  --          str_exec:='select avg(delay)';
                  --WHEN 6  THEN str_field:='veh_length';
                  --          str_exec:='select avg(veh_length)';
                  WHEN 5  THEN str_field:='flow1';
                            str_exec:='select sum(round(flow1))';
                  WHEN 6  THEN str_field:='flow2';
                            str_exec:='select sum(round(flow2))';
                  WHEN 7  THEN str_field:='flow3';
                            str_exec:='select sum(round(flow3))';
                  WHEN 8 THEN str_field:='flow4';
                            str_exec:='select sum(round(flow4))';
                  WHEN 9 THEN str_field:='flow5';
                            str_exec:='select sum(round(flow5))';
                  ELSE
                            str_exec:=NULL;
            END CASE;
      
            IF p_lane_sel = 0 THEN  -- ALL LANES 
                IF str_exec IS NOT NULL THEN  
                    str_exec:=str_exec||' from EA_HIST_DATA_BUFFER'||
                     ' where date_time>:1 and date_time<=:2 and '||
                     ' equip_id=:3';
                     --' link_id=(SELECT link_id FROM eac_equip_mapping WHERE equip_id=:3)'; 
        
                    FOR j IN 0..l_time/p_inv LOOP 
                        mdate := p_sdate+j*p_inv/1440;
                        msdate := mdate-p_inv/1440;                       
                        EXECUTE IMMEDIATE str_exec INTO hourly_measure USING msdate,mdate,p_equip_id;
                        INSERT INTO EA_HIST_MEASR_CURV VALUES (mdate,hourly_measure,str_code,NULL);
                    END LOOP; --loop for each interval
                END IF;
              
            ELSE  -- LANE BY LANE 
                IF str_exec IS NOT NULL THEN  
                    str_exec:=str_exec||' from EA_HIST_DATA_BUFFER'||
                     ' where date_time>:1 and date_time<=:2 and '||
                     ' equip_id=:3 and lane_id=:4';  
        
                    FOR j IN 0..l_time/p_inv LOOP 
                        mdate := p_sdate+j*p_inv/1440;
                        msdate := mdate-p_inv/1440;                       
                                                
                        FOR CUR IN(SELECT DISTINCT LANE_ID FROM EA_HIST_DATA_BUFFER WHERE DATE_TIME>=msdate  
                              AND DATE_TIME<mdate AND EQUIP_ID=p_equip_id) LOOP 
                            
                            EXECUTE IMMEDIATE str_exec INTO hourly_measure USING msdate,mdate,p_equip_id,CUR.LANE_ID;
                            INSERT INTO EA_HIST_MEASR_CURV VALUES (mdate,hourly_measure,str_code,CUR.LANE_ID);
                        END LOOP; -- loop for each lane id 
                    END LOOP; --loop for each interval
                END IF;            
            END IF;
      
            ---- 
            FOR i IN 0..l_time/p_inv LOOP 
                        medate := p_sdate+i*p_inv/1440;
                        --msdate := medate-p_inv/1440;  

                FOR cur2 IN(SELECT distinct lane, mcode FROM EA_HIST_MEASR_CURV WHERE mdate>=p_sdate AND mdate<=p_edate+1) LOOP 
                
                    IF cur2.lane IS NOT NULL THEN  
                        SELECT COUNT(*) INTO l_cnt FROM EA_HIST_MEASR_CURV WHERE mdate=medate AND lane = cur2.lane AND mcode=cur2.mcode; 
                        
                        IF l_cnt = 0 THEN  
                            INSERT INTO EA_HIST_MEASR_CURV VALUES (medate,null,cur2.mcode,cur2.lane);
                        END IF;
                    ELSE
                        SELECT COUNT(*) INTO l_cnt FROM EA_HIST_MEASR_CURV WHERE mdate=medate AND lane is null AND mcode=cur2.mcode; 
                        
                        IF l_cnt = 0 THEN  
                            INSERT INTO EA_HIST_MEASR_CURV VALUES (medate,null,cur2.mcode,cur2.lane);
                        END IF;                    
                    END IF;
                END LOOP; -- loop for each lane id 
            END LOOP; --loop for each interval
            
            ----
      
      END LOOP; --loop for each measure code
      
--    COMMIT;
            -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_EA_HIST_MEASR_CURV','SP:EMAS Arterial FELS Measure Curve','PARAMETERS: Equip:'||p_equip_id||', Start Date: '||p_sdate||', End Date: '||p_edate||', MCode: '||p_mcode||', Interval: '||p_inv||', Lane: '||p_lane_sel||', Measure_Type:'||p_mtype, perfStart, perfTotal);
    COMMIT;
    
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EA_HIST_MEASR_CURV','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);

      COMMIT;

END SP_EA_HIST_MEASR_CURV;

/
--------------------------------------------------------
--  DDL for Procedure SP_EA_LATE_RESP
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EA_LATE_RESP" (Rpt_Mon in VarChar2) IS 

--last_mon		  CHAR(6);

l_cause			  VARCHAR2(50);
l_source		  VARCHAR2(50);
l_VEH_CAT		  NUMBER;
l_TOWING_TYPE	  NUMBER;
l_RESP_MIN		  NUMBER;
l_CLEARANCE_MIN	  NUMBER;
l_RECO_MIN		  NUMBER;
d_ARRI_DATE		  DATE;
d_NOTIFY_DATE	  DATE;
d_DEPART_DATE	  DATE;
l_ARRI_DATE		  VARCHAR2(5);
l_NOTIFY_DATE	  VARCHAR2(5);
l_DEPART_DATE	  VARCHAR2(5); 
flag	          BOOLEAN;
i		  NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN
    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
    
  DELETE FROM EA_LATE_RESP WHERE TO_CHAR(date_time,'YYYYMM') = Rpt_Mon;
  
  COMMIT;

      -- Loop for each expressway incident in Acc, Breakdown and unattended in last month
      FOR c2 IN (SELECT HIST_IR.IR_ID, HIST_IR.ROAD_NAME,  
      HIST_IR.ELS_ID1 || DECODE(HIST_IR.ELS_ID2,0,NULL,', '||ELS_ID2) ELS_ID,
                                              HIST_IR.START_TIME, HIST_IR.TYPE,
                                              HIST_IR.DN_POINT,
                                              HIST_IR.SOURCE,
                                              DECODE(UPPER(SUBSTR(trim(IR_DIR.DIR_DESC),1,7)),'TOWARDS',
                                              SUBSTR(trim(IR_DIR.DIR_DESC),8),trim(IR_DIR.DIR_DESC)) DIR_DESC,
                                      HIST_IR.CAUSE, a.eac_desc    
                              FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
                              (select distinct eac_road_config.ROAD_NAME, eac_config.eac_desc from eac_road_config, eac_config where eac_road_config.eac_id = eac_config.eac_id and eac_road_config.road_type='EAC') a, 
                              IR_DIR   
                              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
                              AND HIST_IR.DIR=IR_DIR.DIR_ID  
                              AND lower(HIST_IR.ROAD_NAME) = lower(IR_DIR.EWAY_NAME)     
                              AND HIST_IR.TYPE IN (0,3,14)      
                              AND TO_CHAR(HIST_IR.start_time,'YYYYMM') = Rpt_Mon
                              ORDER BY HIST_IR.START_TIME) LOOP
                              -- Loop for each IR to get the Call time, Arri time and Clear time based on
                              -- Rule of earlier Call time, earlier Arri time if Call TIme is same.
                              flag := FALSE;
                              i := 0;
                              l_VEH_CAT := NULL;
                              l_TOWING_TYPE := NULL;
                              d_NOTIFY_DATE := NULL;
                              d_ARRI_DATE := NULL;
                              d_DEPART_DATE := NULL;

            FOR c3 IN (SELECT HIST_TOW.TOWED_VEH_CAT,HIST_TOW.TOWING_TYPE,
                                                    HIST_TOW.NOTIFY_DATE,
                                                    HIST_TOW.ARRI_DATE,
                                                    HIST_TOW.DEPART_DATE
                                    FROM HIST_TOW
                                    WHERE HIST_TOW.IR_ID = c2.IR_ID
                                    AND HIST_TOW.TOWING_TYPE IN (0,1)
                                    AND HIST_TOW.ARRI_DATE > TO_DATE('1971','YYYY')
                                    -- Below condition added as found Towing data not reasonable
                                    AND HIST_TOW.NOTIFY_DATE > TO_DATE('1971','YYYY')
                                    ORDER BY HIST_TOW.NOTIFY_DATE,HIST_TOW.ARRI_DATE) LOOP
                                    -- Take the first towing case with earliest Called Time or Earliest Arri Time if Called time is the same.
  
                        flag:=TRUE;

                         IF i = 0 THEN
                                 l_VEH_CAT := c3.TOWED_VEH_CAT;
                                 l_TOWING_TYPE := c3.TOWING_TYPE;
                                 d_NOTIFY_DATE := c3.NOTIFY_DATE;
                                 d_ARRI_DATE := c3.ARRI_DATE;
                                 d_DEPART_DATE := c3.DEPART_DATE;

                                 i := i+1;
                --Check if there are more than 1 towing cases for 1 IR, then take the latest Clear Time
                         ELSE
                                 IF (d_DEPART_DATE < c3.DEPART_DATE) THEN
                                    d_DEPART_DATE := c3.DEPART_DATE;

                                 END IF;
                         END IF;
              END LOOP;	-- C3

              IF d_DEPART_DATE < TO_DATE('1971','YYYY') THEN
                              l_CLEARANCE_MIN := NULL;
                              l_DEPART_DATE := NULL;
                              l_NOTIFY_DATE := TO_CHAR(d_NOTIFY_DATE,'HH24:MI');
                              l_ARRI_DATE := TO_CHAR(d_ARRI_DATE,'HH24:MI');
                              l_RESP_MIN := ROUND((TRUNC(d_ARRI_DATE,'MI')-TRUNC(d_NOTIFY_DATE,'MI'))*1440);

              ELSE
                              l_NOTIFY_DATE := TO_CHAR(d_NOTIFY_DATE,'HH24:MI');
                              l_ARRI_DATE := TO_CHAR(d_ARRI_DATE,'HH24:MI');
                              l_DEPART_DATE := TO_CHAR(d_DEPART_DATE,'HH24:MI');
                              l_RESP_MIN := ROUND((TRUNC(d_ARRI_DATE,'MI')-TRUNC(d_NOTIFY_DATE,'MI'))*1440);
                              l_CLEARANCE_MIN := ROUND((TRUNC(d_DEPART_DATE,'MI')-TRUNC(d_ARRI_DATE,'MI'))*1440);
                              l_RECO_MIN := ROUND((TRUNC(d_DEPART_DATE,'MI')-TRUNC(d_NOTIFY_DATE,'MI'))*1440);
              END IF;
 
              -- Derive Cause description based on the Type of HIST_IR and Sub type of HIST_IR_XXX respectively(0-Acc,3-Breakdown,14-Unattended)
              IF c2.TYPE = 0 THEN
                  BEGIN
                          SELECT acc_type_desc INTO l_cause
                          FROM IR_ACCIDENT_TYPE
                          WHERE acc_type_id=(SELECT acc_type
                                                                  FROM HIST_IR_ACC
                                                                  WHERE ir_id=c2.ir_id);
                          EXCEPTION
                                  WHEN OTHERS THEN
                                  l_cause:=NULL;
                  END;
              ELSIF c2.TYPE = 3 THEN
                  BEGIN
                          SELECT breakdown_type_desc INTO l_cause
                          FROM IR_BREAKDOWN_TYPE
                          WHERE breakdown_type_id=(SELECT breakdown_type
                                                                  FROM HIST_IR_BREAKDOWN
                                                                  WHERE ir_id=c2.ir_id);
                  EXCEPTION
                          WHEN OTHERS THEN
                          l_cause:=NULL;
                  END;
              ELSE
                  l_cause:='Unattended';
              END IF;
              -- Retrieve Source description based on Source ID
              BEGIN
                  SELECT source_desc INTO l_source FROM IR_SOURCE WHERE source_id = c2.source;
              EXCEPTION
                  WHEN OTHERS THEN
                  l_source:=NULL;
              END;

              --dbms_output.put_line(c1.eway_lab||'  Noti:'||l_NOTIFY_DATE||','||'ARR:'||l_ARRI_DATE||','||'Dep'||l_DEPART_DATE);

              INSERT INTO EA_LATE_RESP(DATE_TIME,EWAY_NAME,IR_ID,ELS_ID,VEH_CAT,CH,DIR,CALLED,ARRIVED,CLEARED,RESPONSE,
                                              CLEARANCE,RECOVERY,CAUSE,ACTION,SOURCE,CORRIDOR)
              VALUES(c2.START_TIME,c2.road_name,c2.IR_ID,c2.ELS_ID,l_VEH_CAT,c2.DN_POINT,
                      c2.DIR_DESC,l_NOTIFY_DATE,l_ARRI_DATE,l_DEPART_DATE,l_RESP_MIN,l_CLEARANCE_MIN,
                      l_RECO_MIN,L_CAUSE,DECODE(l_TOWING_TYPE,0,'Tow',1,'Assist'),l_source,c2.eac_desc);
      --END IF;
                                                        
                                                  
	END LOOP;  	--C2

	COMMIT;

    -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_EA_LATE_RESP','SP:EMAS Arterial Late Response','PARAMETERS: Month: '||Rpt_Mon, perfStart, perfTotal);
  COMMIT;
  
 EXCEPTION
   WHEN NO_DATA_FOUND THEN
   NULL;
   WHEN OTHERS THEN
    err_num := SQLCODE;
      err_msg := SUBSTR(SQLERRM, 1, 300);
  
    INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
    VALUES('SP_EA_LATE_RESP','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
    ' Error Message:'||err_msg,SYSDATE);

    COMMIT;

END SP_EA_LATE_RESP;

/
--------------------------------------------------------
--  DDL for Procedure SP_EA_LTM_RESP
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EA_LTM_RESP" (SDate in date, EDate in date) IS

--last_mon		  CHAR(6);

l_RESP_MIN	NUMBER;
l_CLEARANCE_MIN	  NUMBER;
--l_RECO_MIN	NUMBER;
d_ARRI_DATE	DATE;
d_NOTIFY_DATE	  DATE;
d_DEPART_DATE	  DATE;
l_ARRI_DATE	DATE;
l_NOTIFY_DATE	  DATE;
l_DEPART_DATE	  DATE; 
l_Officer         VARCHAR2(50);
l_partner_type  VARCHAR2(50);
l_veh_no      VARCHAR2(20);

flag			  BOOLEAN;
i				  NUMBER;
r             NUMBER; 
tot_lane      NUMBER;
lane_no       NUMBER;
l_lane          VARCHAR2(25);
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN
    
        -- Get Start Log Time
      perfStart := LOCALTIMESTAMP;
      
      DELETE FROM EA_LTM_RESP WHERE date_time >= SDate and date_time < EDate + 1;
      --execute immediate 'truncate TABLE EA_LTM_RESP';

      COMMIT;

		-- Loop for the selected corridor and IR type in Acc, Breakdown and unattended in last month
	FOR c2 IN (SELECT distinct HIST_IR.IR_ID, HIST_IR.ELS_ID1 ||DECODE(HIST_IR.ELS_ID2,0,NULL,','||HIST_IR.ELS_ID2) ELS_ID,
							HIST_IR.START_TIME, HIST_IR.TYPE,IR_TYPE.TYPE_DESC IR_TYPE_DESC, HIST_IR.DIR, 
							HIST_IR.DN_POINT, HIST_IR.COMMENTS, 
							DECODE(UPPER(SUBSTR(trim(ir_dir.dir_desc),1,7)),'TOWARDS',
							SUBSTR(trim(ir_dir.dir_desc),8),trim(ir_dir.dir_desc)) DIR_DESC, 
                                                        replace(substr(HIST_IR.LANE_BLOCKAGE,2,length(HIST_IR.LANE_BLOCKAGE)-1),'9') LANE, 
                                                        substr(HIST_IR.LANE_BLOCKAGE,1,1) SH, HIST_IR.road_name, eac_config.EAC_DESC         
                                                        
					FROM HIST_IR,     --IR_DIR, EAC_ROAD_CONFIG, EAC_CONFIG   
                (
                select distinct IR_ID from HIST_PARTNER 
                where HIST_PARTNER.TYPE in (7,9) 
                ) partner,   
                (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
                (SELECT distinct IR_DIR.DIR_ID, IR_DIR.DIR_DESC, IR_DIR.EWAY_NAME, IR_DIR.EWAY_CODE from IR_DIR, EAC_ROAD_CONFIG 
                WHERE LOWER(IR_DIR.EWAY_NAME) = LOWER(EAC_ROAD_CONFIG.ROAD_NAME) AND IR_DIR.DIR_ID = EAC_ROAD_CONFIG.DIR AND UPPER(EAC_ROAD_CONFIG.ROAD_TYPE) = 'EAC') IR_DIR, 
                eac_config,    IR_TYPE                                
			WHERE HIST_IR.IR_ID = partner.IR_ID AND hist_ir.DN_LINK_ID = lnk.LINK_ID   
               and  lower(hist_ir.road_name) = lower(ir_dir.eway_name) and hist_ir.dir = ir_dir.dir_id 
               and ir_dir.eway_code = eac_config.eac_id   
              --AND (lower(eac_config.eac_desc)=lower(CdrName) or lower(CdrName) = 'all')  
					--AND HIST_IR.TYPE IN (0,3,14) 
					AND HIST_IR.start_time >= SDate and HIST_IR.start_time < EDate+1          
                                        AND HIST_IR.TYPE = IR_TYPE.TYPE_ID (+)   
					ORDER BY HIST_IR.START_TIME) LOOP 
                -- Loop for each IR to get the Call time, Arri time and Clear time based on
                -- Rule of earlier Call time, earlier Arri time if Call TIme is same.
                flag := FALSE;
                i := 0;
                d_NOTIFY_DATE := NULL;
                d_ARRI_DATE := NULL;
                d_DEPART_DATE := NULL;
                l_Officer := Null;
                l_partner_type := Null;
                l_veh_no := Null;

		FOR c3 IN (SELECT distinct  
                      HIST_PARTNER.NOTIFY_DATE,HIST_PARTNER.ARRI_DATE,HIST_PARTNER.DEPART_DATE, 
                      HIST_PARTNER.OFFICER_NAME IR_PARTNER, HIST_PARTNER.VEH_NUM VEHICLE, IR_PARTNER_TYPE.PARTNER_TYPE_DESC       
              FROM HIST_PARTNER,  IR_PARTNER_TYPE       
              WHERE --HIST_TOW.IR_ID = c2.IR_ID 
                    HIST_PARTNER.IR_ID=c2.IR_ID  --AND HIST_TOW.TOWING_VEH_NO=HIST_PARTNER.VEH_NUM  
                    AND HIST_PARTNER.TYPE=IR_PARTNER_TYPE.PARTNER_TYPE_ID  
                    --AND HIST_TOW.TOWING_TYPE IN (0,1)  
                    AND HIST_PARTNER.TYPE in (7,9)  
                    --AND HIST_TOW.ARRI_DATE > TO_DATE('1971','YYYY')
                    -- Below condition added as found Towing data not reasonable
                    --AND HIST_TOW.NOTIFY_DATE > TO_DATE('1971','YYYY')
                    ORDER BY HIST_PARTNER.NOTIFY_DATE,HIST_PARTNER.ARRI_DATE) LOOP
                    -- Take the first towing case with earliest Called Time or Earliest Arri Time if Called time is the same.
                        
                            flag:=TRUE;

                        IF i = 0 THEN 
                          IF c3.NOTIFY_DATE > TO_DATE('1971','YYYY') THEN 
                             d_NOTIFY_DATE := c3.NOTIFY_DATE;
                          ELSE 
                             d_NOTIFY_DATE := NULL;
                          END IF;
                          IF c3.ARRI_DATE > TO_DATE('1971','YYYY') THEN  
                             d_ARRI_DATE := c3.ARRI_DATE;
                          ELSE 
                             d_ARRI_DATE := NULL;
                          END IF;
                             l_veh_no := c3.VEHICLE;
                             d_DEPART_DATE := c3.DEPART_DATE;
                             l_Officer := c3.IR_PARTNER;  
                             l_partner_type := c3.PARTNER_TYPE_DESC; 
                             i := i+1;
                        --Check if there are more than 1 towing cases for 1 IR, then take the latest Clear Time
                        ELSE
                             IF (d_DEPART_DATE < c3.DEPART_DATE) THEN
                                d_DEPART_DATE := c3.DEPART_DATE;
                        
                             END IF;
                        END IF;
                END LOOP;	-- C3
               
                if (flag) then 
                
                       IF d_NOTIFY_DATE IS NOT NULL AND d_ARRI_DATE IS NOT NULL THEN 
                            l_RESP_MIN := ROUND((TRUNC(d_ARRI_DATE,'MI')-TRUNC(d_NOTIFY_DATE,'MI'))*1440);
                       ELSE 
                            l_RESP_MIN := NULL;
                       END IF;
                       --l_NOTIFY_DATE := d_NOTIFY_DATE;
                       --l_ARRI_DATE := d_ARRI_DATE;
                       --l_NOTIFY_DATE := TO_CHAR(d_NOTIFY_DATE,'HH24:MI');l_ARRI_DATE := TO_CHAR(d_ARRI_DATE,'HH24:MI');
                
                      IF d_DEPART_DATE < TO_DATE('1971','YYYY') OR d_DEPART_DATE IS NULL THEN
                              l_CLEARANCE_MIN := NULL;
                              l_DEPART_DATE := NULL;
                      ELSE
                              l_DEPART_DATE := d_DEPART_DATE;
--                              l_DEPART_DATE := TO_CHAR(d_DEPART_DATE,'HH24:MI'); 
                              IF d_ARRI_DATE IS NOT NULL THEN 
                                  l_CLEARANCE_MIN := ROUND((TRUNC(d_DEPART_DATE,'MI')-TRUNC(d_ARRI_DATE,'MI'))*1440); 
                              ELSE 
                                  l_CLEARANCE_MIN :=NULL;
                              END IF;
                              --l_RECO_MIN := ROUND((TRUNC(d_DEPART_DATE,'MI')-TRUNC(d_NOTIFY_DATE,'MI'))*1440);
                      END IF;
                      --DBMS_OUTPUT.PUT_LINE('flag true');
                      
                      l_lane := '';
                      tot_lane := nvl(length(c2.LANE),0); 
                      lane_no := 0; 
                      If tot_lane > 0 then 
                          for r in reverse 1..tot_lane loop 
                              lane_no := lane_no + 1;
                              if substr(c2.LANE,r,1) <> '1' then 
                                  l_lane := l_lane||lane_no||',' ;
                              end if;
                            end loop; 
                       end if; 
                       
                       l_lane := l_lane||'SH'; 
                      IF nvl(length(c2.SH),0) = 0 or (nvl(length(c2.SH),0) > 0 and (c2.SH = '1' or c2.SH = '9'))  then   
                          l_lane := replace(l_lane,',SH');  
                      end if; 
                      
                      INSERT INTO EA_LTM_RESP(DATE_TIME,CORRIDOR,IR_ID,ELS_ID,CALLED,ARRIVED,CLEARED,DIRECTION,RESPONSE,
                      CLEARANCE,KM,LANE,NATURE,LTM_ID,REMARKS,IR_TYPE_DESC,VEH_NUM,PARTNER_TYPE,DIR,ROAD_NAME) 
                      VALUES(c2.START_TIME,c2.EAC_DESC,c2.IR_ID,c2.ELS_ID,d_NOTIFY_DATE,d_ARRI_DATE,l_DEPART_DATE,c2.DIR_DESC,l_RESP_MIN,
                      l_CLEARANCE_MIN,c2.DN_POINT,l_lane,c2.TYPE,l_Officer,c2.COMMENTS,c2.IR_TYPE_DESC,l_veh_no,l_partner_type,c2.DIR,c2.ROAD_NAME); 
                end if;
                
        END LOOP;  	--C2
	COMMIT;

      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_EA_LTM_RESP','SP:EMAS Arterial LTM Overall Performance Report','PARAMETERS: Start Date: '||SDate||', End Date: '||EDate, perfStart, perfTotal);
    COMMIT;
    
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EA_LTM_RESP','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);

      COMMIT;
        
END SP_EA_LTM_RESP;

/
--------------------------------------------------------
--  DDL for Procedure SP_EA_MEASR_CURV
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EA_MEASR_CURV" (p_equip_id IN CHAR,p_sdate IN DATE,p_edate IN DATE,p_mcode IN VARCHAR2,p_inv IN NUMBER,p_lane_sel IN NUMBER,p_mtype IN NUMBER) IS 

mdate  	  		  DATE; 
msdate  	          DATE; 
medate  	          DATE; 
days                      NUMBER;
j	   		  NUMBER;
i                         NUMBER;
hourly_measure	          NUMBER;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

start_pos		  NUMBER;
end_pos			  NUMBER;

str_code		  NUMBER;
str_field		  VARCHAR2(10);
str_exec		  VARCHAR(200);

l_time                    NUMBER;
l_cnt                     NUMBER;


BEGIN
          
        -- Get Start Log Time
      perfStart := LOCALTIMESTAMP;
      
      EXECUTE IMMEDIATE 'truncate table EA_DATA_BUFFER';
      EXECUTE IMMEDIATE 'truncate table EA_MEASR_CURV';
      COMMIT;
      
      INSERT INTO EA_DATA_BUFFER 
      SELECT DISTINCT EQUIP_ID,DATE_TIME,VOL,OCC,SPEED,HEADWAY,DELAY,VEH_LENGTH,CLASS1,CLASS2,CLASS3,CLASS4,CLASS5,LANE_ID,LANE_TYPE,MEASURE_TYPE 
      FROM (SELECT /*+index(HIST_EAC_TRAFFIC_MEASURE INDX_HIST_EAC_TRAFFIC_MEASURE)*/ * FROM HIST_EAC_TRAFFIC_MEASURE WHERE date_time between p_sdate and p_edate+1)
      WHERE 	date_time>p_sdate-p_inv/1440    
      AND 	date_time<=p_edate+1   
      AND	trim(equip_id)=trim(p_equip_id)      
      and MEASURE_TYPE = p_mtype     
      and ((p_lane_sel = 0 and lane_id = 0 and lane_type = 9) 
      or (p_lane_sel <> 0 and lane_id <> 0 and lane_type <> 9));    
    
      --AND	link_id=(SELECT link_id FROM eac_equip_mapping WHERE equip_id=p_equip_id);
      
      COMMIT;
      
      start_pos:=1;
      end_pos:=1;
      
      days:=trunc(p_edate-p_sdate)+1;
      
      l_time:=(1440*days)-p_inv;
      
      WHILE (p_mcode IS NOT NULL AND end_pos>0) LOOP 
      
            IF SUBSTR(p_mcode,end_pos,1)=1 THEN
                    str_code:=end_pos;
            ELSE
                    str_code:=0;
            END IF;
      
            end_pos:=end_pos+1;
      
            IF end_pos>LENGTH(p_mcode) THEN
                    end_pos:=0;
            END IF;
      
            CASE str_code
                  WHEN 1  THEN str_field:='vol';
                           str_exec:='select round((AVG(vol)/60)*'||p_inv||')';
                  WHEN 2  THEN str_field:='occ';
                            str_exec:='select round(avg(occ))';
                  WHEN 3  THEN str_field:='speed';
                            str_exec:='select round(avg(speed))';
                  WHEN 4  THEN str_field:='headway';
                            str_exec:='select avg(headway)';
                  --WHEN 5  THEN str_field:='delay';
                  --          str_exec:='select avg(delay)';
                  --WHEN 6  THEN str_field:='veh_length';
                  --          str_exec:='select avg(veh_length)';
                  WHEN 5  THEN str_field:='flow1';
                            str_exec:='select sum(round(flow1))';
                  WHEN 6  THEN str_field:='flow2';
                            str_exec:='select sum(round(flow2))';
                  WHEN 7  THEN str_field:='flow3';
                            str_exec:='select sum(round(flow3))';
                  WHEN 8 THEN str_field:='flow4';
                            str_exec:='select sum(round(flow4))';
                  WHEN 9 THEN str_field:='flow5';
                            str_exec:='select sum(round(flow5))';
                  ELSE
                            str_exec:=NULL;
            END CASE;
      
            IF p_lane_sel = 0 THEN  -- ALL LANES 
                IF str_exec IS NOT NULL THEN  
                    str_exec:=str_exec||' from EA_DATA_BUFFER'||
                     ' where date_time>:1 and date_time<=:2 and '||
                     ' equip_id=:3';
                     --' link_id=(SELECT link_id FROM eac_equip_mapping WHERE equip_id=:3)'; 
        
                    FOR j IN 0..l_time/p_inv LOOP 
                        mdate := p_sdate+j*p_inv/1440;
                        msdate := mdate-p_inv/1440;                       
                        EXECUTE IMMEDIATE str_exec INTO hourly_measure USING msdate,mdate,p_equip_id;
                        INSERT INTO EA_MEASR_CURV VALUES (mdate,hourly_measure,str_code,NULL);
                    END LOOP; --loop for each interval
                END IF;
              
            ELSE  -- LANE BY LANE 
                IF str_exec IS NOT NULL THEN  
                    str_exec:=str_exec||' from EA_DATA_BUFFER'||
                     ' where date_time>:1 and date_time<=:2 and '||
                     ' equip_id=:3 and lane_id=:4';  
        
                    FOR j IN 0..l_time/p_inv LOOP 
                        mdate := p_sdate+j*p_inv/1440;
                        msdate := mdate-p_inv/1440;                       
                                                
                        FOR CUR IN(SELECT DISTINCT LANE_ID FROM EA_DATA_BUFFER WHERE DATE_TIME>=msdate  
                              AND DATE_TIME<mdate AND EQUIP_ID=p_equip_id) LOOP 
                            
                            EXECUTE IMMEDIATE str_exec INTO hourly_measure USING msdate,mdate,p_equip_id,CUR.LANE_ID;
                            INSERT INTO EA_MEASR_CURV VALUES (mdate,hourly_measure,str_code,CUR.LANE_ID);
                        END LOOP; -- loop for each lane id 
                    END LOOP; --loop for each interval
                END IF;            
            END IF;
      
            ---- 
            FOR i IN 0..l_time/p_inv LOOP 
                        medate := p_sdate+i*p_inv/1440;
                        --msdate := medate-p_inv/1440;  

                FOR cur2 IN(SELECT distinct lane, mcode FROM EA_MEASR_CURV WHERE mdate>=p_sdate AND mdate<=p_edate+1) LOOP 
                
                    IF cur2.lane IS NOT NULL THEN  
                        SELECT COUNT(*) INTO l_cnt FROM EA_MEASR_CURV WHERE mdate=medate AND lane = cur2.lane AND mcode=cur2.mcode; 
                        
                        IF l_cnt = 0 THEN  
                            INSERT INTO EA_MEASR_CURV VALUES (medate,null,cur2.mcode,cur2.lane);
                        END IF;
                    ELSE
                        SELECT COUNT(*) INTO l_cnt FROM EA_MEASR_CURV WHERE mdate=medate AND lane is null AND mcode=cur2.mcode; 
                        
                        IF l_cnt = 0 THEN  
                            INSERT INTO EA_MEASR_CURV VALUES (medate,null,cur2.mcode,cur2.lane);
                        END IF;                    
                    END IF;
                END LOOP; -- loop for each lane id 
            END LOOP; --loop for each interval
            
            ----
      
      END LOOP; --loop for each measure code
      
    COMMIT;
            -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_EA_MEASR_CURV','SP:EMAS Arterial FELS Measure Curve','PARAMETERS: Equip:'||p_equip_id||', Start Date: '||p_sdate||', End Date: '||p_edate||', MCode: '||p_mcode||', Interval: '||p_inv||', Lane: '||p_lane_sel||', Measure_Type:'||p_mtype, perfStart, perfTotal);
    COMMIT;
        
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EA_MEASR_CURV','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);

      COMMIT;

END SP_EA_MEASR_CURV;

/
--------------------------------------------------------
--  DDL for Procedure SP_EA_NUM_BKDN_VEH
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EA_NUM_BKDN_VEH" (p_mon IN VARCHAR2) IS 

--Breakdown Statistic

l_start_date	 	DATE;
l_end_date 			DATE;
l_curmon        VARCHAR2(6);
l_road_name			VARCHAR2(250);
l_count				  NUMBER;
l_seqno         NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
    
  l_start_date:=TO_DATE(p_mon,'yyyymm');
  l_end_date:=ADD_MONTHS(l_start_date,1);
  
  --delete the data of this month from the table
  Delete_Month_Data(p_mon,'EA_NUM_BKDN_VEH');
  
  FOR c1 IN (SELECT eac_id, eac_desc from EAC_CONFIG)  LOOP  
    
            FOR c IN (Select b.towing_type, COUNT(*) cnt 
                      From HIST_IR a, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk,  
                      (select distinct road_name from eac_road_config  where eac_road_config.eac_id= c1.eac_id AND eac_road_config.road_type='EAC') t, 
                      HIST_TOW b  
                      Where a.DN_LINK_ID = lnk.LINK_ID 
                      AND lower(a.road_name)=lower(t.road_name) 
                      AND a.ir_id = b.ir_id
                        AND		a.start_time>=l_start_date 
                        AND		a.start_time<l_end_date 
                        AND		a.TYPE IN (3,14) 
                        GROUP BY b.towing_type) LOOP 
                        
                    INSERT INTO EA_NUM_BKDN_VEH(yyyymm,eway_name,no_bd,s_no,towing_type)
                    VALUES(p_mon,c1.eac_desc,c.cnt,null,c.towing_type);
                    
            END LOOP;
  
  END LOOP;
  
  COMMIT;
  
   
    -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_EA_NUM_BKDN_VEH','SP:EMAS Arterial Number of Breakdown Vehicles','PARAMETERS: Month: '||p_mon, perfStart, perfTotal);
  COMMIT;
  
 EXCEPTION
   WHEN NO_DATA_FOUND THEN
   NULL;
   WHEN OTHERS THEN
    err_num := SQLCODE;
      err_msg := SUBSTR(SQLERRM, 1, 300);
  
    INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
    VALUES('SP_EA_NUM_BKDN_VEH','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
    ' Error Message:'||err_msg,SYSDATE);

    COMMIT;

END SP_EA_NUM_BKDN_VEH;

/
--------------------------------------------------------
--  DDL for Procedure SP_EA_OVR_PER_RECO_CRW
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EA_OVR_PER_RECO_CRW" (p_mon IN VARCHAR2) IS 

l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;
flag			BOOLEAN;
l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

l_resp_time			NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

l_road_name			VARCHAR2(250);

l_arri_date			DATE;
l_depart_date		DATE;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

-- Get Start Log Time
perfStart := LOCALTIMESTAMP;

l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

Delete_Month_Data(p_mon,'EA_OVR_PER_RECO_CRW');

l_road_name :=NULL;

l_no_veh_attend:=0;
l_no_veh_towed:=0;

l_no_case_resp:=0;
l_no_case_cleared:=0;

l_total_resp_time:=0;
l_avg_resp_time:=0;

l_total_clear_time:=0;
l_avg_clear_time:=0;

FOR cIR IN (SELECT  	a.road_name,a.ir_id
			FROM		HIST_IR a, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
                        (select distinct eac_road_config.ROAD_NAME from eac_road_config, eac_config where 
                        eac_road_config.eac_id = eac_config.eac_id and eac_road_config.road_type='EAC') t  
                        
      WHERE	a.DN_LINK_ID = lnk.LINK_ID 
      AND   	lower(a.road_name) = lower(t.road_name)   
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date
			AND			a.TYPE IN (0,3,14)
			) LOOP
      flag := FALSE;
      l_road_name := cIR.road_name;
      --No of vehicles attended
      SELECT COUNT(*)
      INTO	l_count
        FROM	HIST_TOW
      WHERE	IR_ID=cIR.IR_ID
      AND		TOWING_TYPE IN (0,1);
      --AND		arri_date>TO_DATE('1971','yyyy')
      -- uncommented below line as requested by lsp + ngbc on 8 Oct 04
      --AND		depart_date>TO_DATE('1971','yyyy');
    
      l_no_veh_attend:=l_no_veh_attend+l_count;
    
      --No of vehicles towed
      SELECT COUNT(*)
      INTO	l_count
        FROM	HIST_TOW
      WHERE	IR_ID=cIR.IR_ID
      AND		TOWING_TYPE=0;
      --AND		arri_date>TO_DATE('1971','yyyy')
      --AND		depart_date>TO_DATE('1971','yyyy');

      l_no_veh_towed:=l_no_veh_towed+l_count;

	--respnse time (minimal notify_date or arri_date)
      l_resp_time:= null;
      FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time
                  FROM	HIST_TOW
              WHERE	IR_ID=cIR.IR_ID
              AND		TOWING_TYPE IN (0,1)
              AND		notify_date>TO_DATE('1971','yyyy') 
              AND		arri_date>TO_DATE('1971','yyyy') 
              ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
          flag:=TRUE;
          l_resp_time:=cRESP.resp_time;
          l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
          l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed
          EXIT;
      END LOOP;

	--select clear time (the earliest notify date
	--OR the earliest arrival DATE IF notify DATE IS the same
	--the maximum of depart date for each IR)

      l_arri_date:=NULL;
      l_depart_date:=NULL;
    
      FOR cARRI IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE
            FROM	HIST_TOW
            WHERE	IR_ID=cIR.IR_ID
            AND		notify_date>TO_DATE('1971','yyyy')
            AND		ARRI_DATE>TO_DATE('1971','yyyy')
            AND		DEPART_DATE>TO_DATE('1971','yyyy')
            AND		TOWING_TYPE IN (0,1)
            ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
          flag:=TRUE;
          IF l_arri_date IS NULL THEN
              l_arri_date:=cARRI.ARRI_DATE;
          END IF;
      
          IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
              l_depart_date:=cARRI.DEPART_DATE;
          END IF;
    
      END LOOP;
      l_clear_time:=null;
      IF l_arri_date IS NOT NULL THEN	--existing record in table hist_tow for this ir_id
          l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
          l_total_clear_time:=l_total_clear_time+l_clear_time;
          l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared
      END IF;
      
      if (flag) then    
            INSERT INTO EA_OVR_PER_RECO_CRW(yyyymm,response, clearance, detail_flag)
            VALUES(p_mon,l_resp_time,l_clear_time,'Y'); 
      end if;

END LOOP;

--insert into one record for last road data
IF l_road_name IS NOT NULL THEN

   	IF l_no_case_resp>0 THEN
        l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
    END IF;

    IF l_no_case_cleared>0 THEN
        l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
    END IF;

	INSERT INTO EA_OVR_PER_RECO_CRW(yyyymm,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
	VALUES(p_mon,l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,
					l_avg_resp_time,l_avg_clear_time);

END IF;

COMMIT;

    -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_EA_OVR_PER_RECO_CRW','SP:EMAS Arterial Overall Performance of Recovery Crew','PARAMETERS: Month:'||p_mon, perfStart, perfTotal);
  COMMIT;
  
 EXCEPTION
   WHEN NO_DATA_FOUND THEN
   NULL;
   WHEN OTHERS THEN
    err_num := SQLCODE;
      err_msg := SUBSTR(SQLERRM, 1, 300);
  
    INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
    VALUES('SP_EA_OVR_PER_RECO_CRW','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
    ' Error Message:'||err_msg,SYSDATE);

    COMMIT;

END SP_EA_OVR_PER_RECO_CRW;

/
--------------------------------------------------------
--  DDL for Procedure SP_EA_PEAK_HRS_VOL
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EA_PEAK_HRS_VOL" (p_equip_id1 IN VARCHAR2, p_equip_id2 IN VARCHAR2,p_sd IN DATE, p_ed IN DATE,p_am_vol1 OUT NUMBER,p_pm_vol1 OUT NUMBER,p_am_vol2 OUT NUMBER,p_pm_vol2 OUT NUMBER) IS
/******************************************************************************
   NAME:         	sp_emas_peak_hrs_vol_by_camid
   PURPOSE:    	  To calculate the peak hour volume for the specified camera id.
   parameter:
   p_link_id: 	 	  	   	   	   calculate the traffic volume for the link_id
   p_sd:	    		    		start date of the caculation period
   p_ed:	    		    	    end date of the caculation period
   p_am_vol1,p_am_vol2:	  return volume of the am peak hours (7-9) for east/north bound
   p_pm_vol1,p_pm_vol2:	  return volume of the pm peak hours (5-7) for west/south bound
   calculation days:			from p_sd to p_ed, exclude saturday, sunday, public holiday

   Result in temp table:
   VISIONS:
   Ver        Date        			 Author           		 	 Description
   ---------  ----------  		   ---------------  	 ------------------------------------
   1.0        12/22/2006  		liu dong shan         Created this procedure.

******************************************************************************/

l_day	 	 DATE;
l_flag        NUMBER;
l_vol		  NUMBER;
l_ed         DATE;
wrong_parameter EXCEPTION;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN
  
    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
  
	IF p_sd>p_ed THEN
	 	RAISE  wrong_parameter;
	END IF;
  
	/* get valid dates into temporary table*/
	l_day:= p_sd;
	l_ed:=p_ed+1;

	delete from HIST_DATE_TIME_BUFFER;
  
	LOOP
		BEGIN
			 IF NOT ((TO_CHAR(l_day,'d')=1 OR TO_CHAR(l_day,'d')=7)) THEN
		   	 	SELECT 1 INTO l_flag FROM HOLIDAY WHERE str_date=TO_CHAR(l_day,'yyyy')||'.'||TO_CHAR(l_day,'mm')||'.'||TO_CHAR(l_day,'dd');
          --dbms_output.put_line('holiday:'||TO_CHAR(l_day,'yy/mm/dd'));
			 END IF;
			 EXCEPTION
			 WHEN NO_DATA_FOUND THEN
          INSERT INTO HIST_DATE_TIME_BUFFER VALUES(l_day);
       END;
       l_day:= l_day+1;
       IF l_day>p_ed THEN
          EXIT;
       END IF;
    END LOOP;
    commit;

   /* am peak hour volume */
   for cur in 
  (SELECT	 /*+index(HIST_EAC_TRAFFIC_MEASURE INDX_HIST_EAC_TRAFFIC_MEASURE)*/ equip_id, ROUND(AVG(vol)) vol
   FROM	  	 hist_eac_traffic_measure
   WHERE     date_time>p_sd
   AND		   date_time<=l_ed
   AND       TO_CHAR(date_time,'hh24mi') between '0700' AND '0900'
   AND		   trim(equip_id) in (p_equip_id1,p_equip_id2) 
   AND  MEASURE_TYPE = 2    
   AND  lane_id = 0 and lane_type = 9  
   AND       trunc(date_time) IN (SELECT date_time FROM HIST_DATE_TIME_BUFFER)
   group by  equip_id) 
   loop
   		 if trim(cur.equip_id) = p_equip_id1 then
   		       p_am_vol1:=cur.vol;
		   else
		   	     p_am_vol2:=cur.vol;
   		 end if;
   end loop;

   /* pm peak hour volume */
   for cur in
  (SELECT	   /*+index(HIST_EAC_TRAFFIC_MEASURE INDX_HIST_EAC_TRAFFIC_MEASURE)*/ equip_id, ROUND(AVG(vol)) vol
   FROM	  	 HIST_EAC_TRAFFIC_MEASURE
   WHERE     date_time>p_sd
   AND		   date_time<=l_ed
   AND       TO_CHAR(date_time,'hh24mi') between '1700' AND '1900'
   AND		   trim(equip_id) in (p_equip_id1,p_equip_id2)   
   AND  MEASURE_TYPE = 2    
   AND  lane_id = 0 and lane_type = 9  
   AND      trunc(date_time) IN (SELECT date_time FROM HIST_DATE_TIME_BUFFER)
   group by  equip_id) 
   loop
   		if trim(cur.equip_id) = p_equip_id1 then
   		   p_pm_vol1:=cur.vol;
		  else
         p_pm_vol2:=cur.vol;
		  end if;
   end loop;
   
  if p_am_vol1 is null then 
      p_am_vol1:=0;
  end if;
  if p_am_vol2 is null then 
      p_am_vol2:=0;
  end if;
  if p_pm_vol1 is null then 
      p_pm_vol1:=0;
  end if;
  if p_pm_vol2 is null then 
      p_pm_vol2:=0;
  end if;

      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_EA_PEAK_HRS_VOL','SP:EMAS Arterial Peak Hours Volume','PARAMETERS: Equip1: '||p_equip_id1||', Equip2:'||p_equip_id2||', Start Date: '||p_sd||', End Date: '||p_ed||', VOL1: AM-'||p_am_vol1||' PM-'||p_pm_vol1||', VOL2: AM-'||p_am_vol2||' PM-'||p_pm_vol2, perfStart, perfTotal);
    COMMIT;
    
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EA_PEAK_HRS_VOL','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);

      COMMIT;

END SP_EA_PEAK_HRS_VOL;

/
--------------------------------------------------------
--  DDL for Procedure SP_EA_PGS
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EA_PGS" (p_eqt_code IN VARCHAR2, p_sd Date, p_ed Date, p_interval IN NUMBER, p_cal IN VARCHAR2) IS
/*************************************************************************************
    NAME:       	SP_EA_PGS
    PURPOSE:    	To calculate the carpark occupancy/lot availability

    REVISIONS:
    Ver        Date        Author           Description
    ---------  ----------  ---------------  ------------------------------------
    1.0        02/03/2011  Jenny            1. Created this procedure.

    PARAMETERS:
    (INPUT)
      1. p_eqt_code   CMS ID
      2. p_user       Report's user
      3. p_sd         Start Date of calculation
      4. s_ed         End date of calculation
      5. p_interval   Interval to group data
      6. p_calculation  O - Occupancy %
                        A - Availability %

	CALLED BY: EA PGS Report
*********************************************************************************/
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
  
  /* delete buffered data in PGS_DATA_BUFFER */
  EXECUTE IMMEDIATE 'truncate table pgs_data_buffer'; 
  
  if p_cal='occ' then 
    insert into pgs_data_buffer (eqt_code, cal_date, period, valocc)
      select trim(CMS_ID),
          trunc(det_time), 
          (case when (floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval) = 60 then  
substr(to_char(det_time, 'HH24')||':'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0',1,5)
               ||'-'||substr(to_char(det_time + (1/24), 'HH24')||':00',1,5) 
               else 
substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval),(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0'),1,5)
               ||'-'||substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval)||'0'),1,5)            
               end) ,  100-round(max(avai_lots)/max(capacity)*100,2)  
          --AVG(100-round(avai_lots/capacity*100,2))   
                 
      from HIST_CMS_INFO,       
      (            
        select max(det_time) maxdet  from HIST_CMS_INFO     
        where CMS_ID=p_eqt_code 
        and det_time >= p_sd and det_time < (p_ed+1)  
        group by CMS_ID, trunc(det_time),(case when (floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval) = 60 then  
        substr(to_char(det_time, 'HH24')||':'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0',1,5)
        ||'-'||substr(to_char(det_time + (1/24), 'HH24')||':00',1,5) 
        else 
        substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval),(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0'),1,5)
        ||'-'||substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval)||'0'),1,5)           
        end)    
      
      )   MAXDT          
      where HIST_CMS_INFO.det_time = MAXDT.maxdet 
      and CMS_ID=p_eqt_code 
      and det_time >= p_sd and det_time < (p_ed+1)  
      group by CMS_ID, trunc(det_time),(case when (floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval) = 60 then  
substr(to_char(det_time, 'HH24')||':'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0',1,5)
               ||'-'||substr(to_char(det_time + (1/24), 'HH24')||':00',1,5) 
               else 
substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval),(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0'),1,5)
               ||'-'||substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval)||'0'),1,5)           
               end) ;
               
               
               
  elsif p_cal='ava' then 
    insert into pgs_data_buffer (eqt_code, cal_date, period, valava)
      select trim(CMS_ID), 
          trunc(det_time), 
          (case when (floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval) = 60 then  
substr(to_char(det_time, 'HH24')||':'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0',1,5)
               ||'-'||substr(to_char(det_time + (1/24), 'HH24')||':00',1,5) 
               else 
substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval),(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0'),1,5)
               ||'-'||substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval)||'0'),1,5)           
               end) , max(avai_lots)   
          --AVG(round(avai_lots/capacity*100,2))          
      from HIST_CMS_INFO,       
      (            
        select max(det_time) maxdet  from HIST_CMS_INFO     
        where CMS_ID=p_eqt_code 
        and det_time >= p_sd and det_time < (p_ed+1)  
        group by CMS_ID, trunc(det_time),(case when (floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval) = 60 then  
        substr(to_char(det_time, 'HH24')||':'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0',1,5)
        ||'-'||substr(to_char(det_time + (1/24), 'HH24')||':00',1,5) 
        else 
        substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval),(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0'),1,5)
        ||'-'||substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval)||'0'),1,5)           
        end)    
      
      )   MAXDT          
      where HIST_CMS_INFO.det_time = MAXDT.maxdet                
      and CMS_ID=p_eqt_code 
      and det_time >= p_sd and det_time < (p_ed+1)   
      group by CMS_ID, trunc(det_time),(case when (floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval) = 60 then  
substr(to_char(det_time, 'HH24')||':'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0',1,5)
               ||'-'||substr(to_char(det_time + (1/24), 'HH24')||':00',1,5) 
               else 
substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval),(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0'),1,5)
               ||'-'||substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval)||'0'),1,5)       
               end) ;
     
       
  else
    insert into pgs_data_buffer (eqt_code, cal_date, period, valocc, valava)
      select trim(CMS_ID), 
          trunc(det_time), 
          (case when (floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval) = 60 then  
substr(to_char(det_time, 'HH24')||':'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0',1,5)
               ||'-'||substr(to_char(det_time + (1/24), 'HH24')||':00',1,5) 
               else 
substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval),(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0'),1,5)
               ||'-'||substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval)||'0'),1,5)           
               end) ,  100-round(max(avai_lots)/max(capacity)*100,2), max(avai_lots)      
          --AVG(100-round(avai_lots/capacity*100,2)),   AVG(round(avai_lots/capacity*100,2))            
      from HIST_CMS_INFO,    
      (            
        select max(det_time) maxdet  from HIST_CMS_INFO     
        where CMS_ID=p_eqt_code 
        and det_time >= p_sd and det_time < (p_ed+1)  
        group by CMS_ID, trunc(det_time),(case when (floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval) = 60 then  
        substr(to_char(det_time, 'HH24')||':'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0',1,5)
        ||'-'||substr(to_char(det_time + (1/24), 'HH24')||':00',1,5) 
        else 
        substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval),(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0'),1,5)
        ||'-'||substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval)||'0'),1,5)           
        end)    
      
      )   MAXDT          
      where HIST_CMS_INFO.det_time = MAXDT.maxdet               
      and  CMS_ID=p_eqt_code 
      and det_time >= p_sd and det_time < (p_ed+1)   
      group by CMS_ID, trunc(det_time),(case when (floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval) = 60 then  
substr(to_char(det_time, 'HH24')||':'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0',1,5)
               ||'-'||substr(to_char(det_time + (1/24), 'HH24')||':00',1,5) 
               else 
substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval)*p_interval),(floor(to_char(det_time, 'MI')/p_interval)*p_interval)||'0'),1,5)
               ||'-'||substr(to_char(det_time, 'HH24')||':'||decode((floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),'5','0'||(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval),(floor(to_char(det_time, 'MI')/p_interval + 1)*p_interval)||'0'),1,5)       
               end) ;  
  end if;

      -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_EA_PGS','SP:EMAS Arterial PGS','PARAMETERS: Equip_Code: '||p_eqt_code||', Start Date: '||p_sd||', End Date: '||p_ed||', Interval: '||p_interval||', Cal'||p_cal, perfStart, perfTotal);
  COMMIT;
  
 EXCEPTION
   WHEN NO_DATA_FOUND THEN
   NULL;
   WHEN OTHERS THEN
    err_num := SQLCODE;
      err_msg := SUBSTR(SQLERRM, 1, 300);
  
    INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
    VALUES('SP_EA_PGS','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
    ' Error Message:'||err_msg,SYSDATE);

    COMMIT;
  
END SP_EA_PGS;

/
--------------------------------------------------------
--  DDL for Procedure SP_EMAS_ELS_OTHERINFO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EMAS_ELS_OTHERINFO" (p_startdate date, p_enddate date) IS
/******************************************************************************
   NAME:       SP_EMAS_ELS_OTHERINFO
   PURPOSE:    To be executed weekly for Expressway ELS-Other Information Report

   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        1/30/2004             1. Created this procedure.
   2.0        6/13/2011             1. Modified by khin su 

   PARAMETERS:  Start Date of the Week, End Date of the Week
   INPUT:
   OUTPUT:      
   CALLED BY:
   CALLS:
   EXAMPLE USE:     SP_EMAS_ELS_OTHERINFO;
   ASSUMPTIONS:
   LIMITATIONS:
   ALGORITHM:
   NOTES:

   Here is the complete list of automatically available Auto Replace Keywords:
      Object Name:     SP_EMAS_ELS_OTHERINFO or SP_EMAS_ELS_OTHERINFO
      Sysdate:         1/30/2004
      Date/Time:       1/30/2004 10:36:50 AM
      Date:            1/30/2004
      Time:            10:36:50 AM
      Username:         (set in TOAD Options, Procedure Editor)
      Table Name:      %TableName% (set in the Create New Procedure dialog)

******************************************************************************/

str_date DATE;
end_date DATE;
dumyDate DATE;
m_notify DATE;
m_arri DATE;
m_depart DATE;
resp_time number;
clear_time number;
flag BOOLEAN;
i NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;

  str_date := p_startdate; 
  end_date := p_enddate + 1; 
  dumyDate := TO_DATE('1971','YYYY'); 
  DELETE FROM EMAS_ELS_OTHERINFO WHERE date_time >= str_date and date_time < p_enddate + 1; 
  --TO_CHAR(date_time,'YYYYMM') = p_mon; --str_date := TO_DATE(TO_CHAR(mdate,'YYYYMM')||'01 000000','YYYYMMDD HH24MISS'); --str_date := TO_DATE(p_mon,'YYYYMM'); --end_date := ADD_MONTHS(str_date,1);
   
   i :=0;
   --select all the IR which happened in the month and type is road work, obstacle or miscellaneous
   FOR cIR IN (SELECT a.START_TIME,a.ROAD_NAME,a.IR_ID,a.ELS_ID1||','||a.ELS_ID2 AS ELS_ID,a.TYPE, 
              SUBSTR(a.COMMENTS,1,200) AS DETAIL, a.DN_POINT  
   	 FROM HIST_IR a     
         WHERE a.START_TIME>=str_date AND a.START_TIME<end_date 
	 AND a.loc_type in (0,1) and a.TYPE IN (1,5,9)) LOOP 
	 flag := FALSE;
	 i := 0;
   	 --select all the tow infomation which towing type is tow or assist
	 FOR cTOW IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE  
	   FROM HIST_TOW WHERE IR_ID=cIR.IR_ID  
	   AND TOWING_TYPE IN (0,1) AND NOTIFY_DATE > dumyDate ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	   IF i=0 THEN
	   	  --get the eariest notify date and it's arrival date
	   	  m_notify := cTOW.NOTIFY_DATE;
		  m_arri := cTOW.ARRI_DATE;
		  m_depart := cTOW.DEPART_DATE;
		  i := i+1;
	   ELSE
	   	  --get the latest depart date
	   	  IF (m_depart<cTOW.DEPART_DATE) THEN
		  	 m_depart := cTOW.DEPART_DATE;
		  END IF;
	   END IF;
	   flag := TRUE;
	 END LOOP;
         
	 IF flag THEN
         
                resp_time:=round((trunc(m_arri,'MI')-trunc(m_notify,'MI'))*1440);
                clear_time:=round((trunc(m_depart,'MI')-trunc(m_arri,'MI'))*1440);
              
                IF m_notify<dumyDate THEN
		   m_notify:=NULL;
                   resp_time:=NULL;
		END IF;
		IF m_arri<dumyDate THEN
		   m_arri:=NULL;
                   resp_time:=NULL;
                   clear_time:=NULL;
		END IF;
		IF m_depart<dumyDate THEN
		   m_depart:=NULL;
                   clear_time:=NULL;
		END IF;

	 	IF cIR.TYPE=1 THEN
	   	   	  INSERT INTO dbo.EMAS_ELS_OTHERINFO(DATE_TIME,EWAY_NAME,ELS_ID,IR_ID,RDWK,CALLED,ARRIVED,DEPARTURE,DETAIL,RESPONSE,CLEARANCE,DN_POINT)
		   	  VALUES (cIR.START_TIME,cIR.ROAD_NAME,cIR.ELS_ID,cIR.IR_ID,'X',m_notify,m_arri,m_depart,cIR.DETAIL,resp_time,clear_time,cIR.DN_POINT);

	 	ELSIF cIR.TYPE=5 THEN
	   	   	   INSERT INTO dbo.EMAS_ELS_OTHERINFO(DATE_TIME,EWAY_NAME,ELS_ID,IR_ID,OBS,CALLED,ARRIVED,DEPARTURE,DETAIL,RESPONSE,CLEARANCE,DN_POINT)
		  	   VALUES (cIR.START_TIME,cIR.ROAD_NAME,cIR.ELS_ID,cIR.IR_ID,'X',m_notify,m_arri,m_depart,cIR.DETAIL,resp_time,clear_time,cIR.DN_POINT);

                ELSE
	   	   	  INSERT INTO dbo.EMAS_ELS_OTHERINFO(DATE_TIME,EWAY_NAME,ELS_ID,IR_ID,MISC,CALLED,ARRIVED,DEPARTURE,DETAIL,RESPONSE,CLEARANCE,DN_POINT)
		  	  VALUES (cIR.START_TIME,cIR.ROAD_NAME,cIR.ELS_ID,cIR.IR_ID,'X',m_notify,m_arri,m_depart,cIR.DETAIL,resp_time,clear_time,cIR.DN_POINT);

		END IF;
	 END IF;
   END LOOP;
   
   COMMIT;
   
    -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_EMAS_ELS_OTHERINFO','SP: Exway ELS Other Information','PARAMETERS: Start Date:'||p_startdate||', End Date:'||p_enddate, perfStart, perfTotal);
  COMMIT;
     
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
       INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
            VALUES('SP_EMAS_ELS_OTHERINFO','SP:Runtime Error',' No Data Error',SYSDATE);
            COMMIT;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EMAS_ELS_OTHERINFO','SP:Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
      COMMIT;

END SP_EMAS_ELS_OTHERINFO;

/
--------------------------------------------------------
--  DDL for Procedure SP_EMAS_LATE_RESP
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EMAS_LATE_RESP" (Rpt_Mon in VarChar2) IS 

--last_mon		  CHAR(6);

l_cause			  VARCHAR2(50);
l_source		  VARCHAR2(50);
l_VEH_CAT		  NUMBER;
l_TOWING_TYPE	  NUMBER;
l_RESP_MIN		  NUMBER;
l_CLEARANCE_MIN	  NUMBER;
l_RECO_MIN		  NUMBER;
d_ARRI_DATE		  DATE;
d_NOTIFY_DATE	  DATE;
d_DEPART_DATE	  DATE;
l_ARRI_DATE		  VARCHAR2(5);
l_NOTIFY_DATE	  VARCHAR2(5);
l_DEPART_DATE	  VARCHAR2(5); 
flag	          BOOLEAN;
i		  NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
  
BEGIN

--SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO last_mon FROM dual;

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;
  
DELETE FROM EMAS_LATE_RESP WHERE TO_CHAR(date_time,'YYYYMM') = Rpt_Mon;

COMMIT;

      -- Loop for each expressway incident in Acc, Breakdown and unattended in last month
      FOR c2 IN (SELECT HIST_IR.IR_ID, HIST_IR.ROAD_NAME,  
      --(case when HIST_IR.road_name in('FCT','WVI','WSV','TUN','MCE') or (HIST_IR.road_name = 'KPE' and HIST_IR.loc_type = 1) then 1 else 0 end) as loc_type, 
      HIST_IR.ELS_ID1 || DECODE(HIST_IR.ELS_ID2,0,NULL,', '||ELS_ID2) ELS_ID,
                                              HIST_IR.START_TIME, HIST_IR.TYPE,
                                              HIST_IR.DN_POINT,
                                              HIST_IR.SOURCE,
                                              DECODE(UPPER(SUBSTR(trim(IR_DIR.DIR_DESC),1,7)),'TOWARDS',
                                              SUBSTR(trim(IR_DIR.DIR_DESC),8),trim(IR_DIR.DIR_DESC)) DIR_DESC,
                                      HIST_IR.CAUSE 
                              FROM HIST_IR, IR_DIR 
                              WHERE HIST_IR.DIR=IR_DIR.DIR_ID  
                              AND lower(HIST_IR.ROAD_NAME) = lower(IR_DIR.EWAY_NAME)     
                              AND HIST_IR.TYPE IN (0,3,14) 
                              --AND HIST_IR.LOC_TYPE IN (0,1)     
                              AND HIST_IR.ROAD_NAME IN (SELECT distinct eway_lab FROM EWAY_CONFIG where loc_type in (0,1))  
                              AND TO_CHAR(HIST_IR.start_time,'YYYYMM') = Rpt_Mon
                              ORDER BY HIST_IR.START_TIME) LOOP
                              -- Loop for each IR to get the Call time, Arri time and Clear time based on
                              -- Rule of earlier Call time, earlier Arri time if Call TIme is same.
                              flag := FALSE;
                              i := 0;
                              l_VEH_CAT := NULL;
                              l_TOWING_TYPE := NULL;
                              d_NOTIFY_DATE := NULL;
                              d_ARRI_DATE := NULL;
                              d_DEPART_DATE := NULL;

            FOR c3 IN (SELECT HIST_TOW.TOWED_VEH_CAT,HIST_TOW.TOWING_TYPE,
                                                    HIST_TOW.NOTIFY_DATE,
                                                    HIST_TOW.ARRI_DATE,
                                                    HIST_TOW.DEPART_DATE
                                    FROM HIST_TOW
                                    WHERE HIST_TOW.IR_ID = c2.IR_ID
                                    AND HIST_TOW.TOWING_TYPE IN (0,1)
                                    AND HIST_TOW.ARRI_DATE > TO_DATE('1971','YYYY')
                                    -- Below condition added as found Towing data not reasonable
                                    AND HIST_TOW.NOTIFY_DATE > TO_DATE('1971','YYYY')
                                    ORDER BY HIST_TOW.NOTIFY_DATE,HIST_TOW.ARRI_DATE) LOOP
                                    -- Take the first towing case with earliest Called Time or Earliest Arri Time if Called time is the same.
  
                        flag:=TRUE;

                         IF i = 0 THEN
                                 l_VEH_CAT := c3.TOWED_VEH_CAT;
                                 l_TOWING_TYPE := c3.TOWING_TYPE;
                                 d_NOTIFY_DATE := c3.NOTIFY_DATE;
                                 d_ARRI_DATE := c3.ARRI_DATE;
                                 d_DEPART_DATE := c3.DEPART_DATE;

                        /*	 dbms_output.put_line(i);
                                 dbms_output.put_line(i||','||c2.IR_ID||','||TO_CHAR(c3.NOTIFY_DATE,'YYYYMMDD HH24:MI:SS'));
                                 dbms_output.put_line(i||','||c2.IR_ID||','||TO_CHAR(c3.ARRI_DATE,'YYYYMMDD HH24:MI:SS'));
                                 dbms_output.put_line(i||','||c2.IR_ID||','||TO_CHAR(c3.DEPART_DATE,'YYYYMMDD HH24:MI:SS'));
                        */
                                 i := i+1;
                --Check if there are more than 1 towing cases for 1 IR, then take the latest Clear Time
                         ELSE
                                 IF (d_DEPART_DATE < c3.DEPART_DATE) THEN
                                    d_DEPART_DATE := c3.DEPART_DATE;

                                --	dbms_output.put_line(i||','||c3.DEPART_DATE);
                                --	dbms_output.put_line(i);
                                 END IF;
                         END IF;
              END LOOP;	-- C3

                      --l_notify_DATE := NULL;
      --		dbms_output.put_line('Loop1 - Noti:'||l_NOTIFY_DATE||','||'ARR:'||l_ARRI_DATE||','||'Dep'||l_DEPART_DATE);

              IF d_DEPART_DATE < TO_DATE('1971','YYYY') THEN
                              l_CLEARANCE_MIN := NULL;
                              l_DEPART_DATE := NULL;
                              l_NOTIFY_DATE := TO_CHAR(d_NOTIFY_DATE,'HH24:MI');
                              l_ARRI_DATE := TO_CHAR(d_ARRI_DATE,'HH24:MI');
                              l_RESP_MIN := ROUND((TRUNC(d_ARRI_DATE,'MI')-TRUNC(d_NOTIFY_DATE,'MI'))*1440);

              ELSE
                              l_NOTIFY_DATE := TO_CHAR(d_NOTIFY_DATE,'HH24:MI');
                              l_ARRI_DATE := TO_CHAR(d_ARRI_DATE,'HH24:MI');
                              l_DEPART_DATE := TO_CHAR(d_DEPART_DATE,'HH24:MI');
                              l_RESP_MIN := ROUND((TRUNC(d_ARRI_DATE,'MI')-TRUNC(d_NOTIFY_DATE,'MI'))*1440);
                              l_CLEARANCE_MIN := ROUND((TRUNC(d_DEPART_DATE,'MI')-TRUNC(d_ARRI_DATE,'MI'))*1440);
                              l_RECO_MIN := ROUND((TRUNC(d_DEPART_DATE,'MI')-TRUNC(d_NOTIFY_DATE,'MI'))*1440);
              END IF;
 
              -- Justify the response time More than 15 mins 
              -- Derive Cause description based on the Type of HIST_IR and Sub type of HIST_IR_XXX respectively(0-Acc,3-Breakdown,14-Unattended)
              IF c2.TYPE = 0 THEN
                  BEGIN
                          SELECT acc_type_desc INTO l_cause
                          FROM IR_ACCIDENT_TYPE
                          WHERE acc_type_id=(SELECT acc_type
                                                                  FROM HIST_IR_ACC
                                                                  WHERE ir_id=c2.ir_id);
                          EXCEPTION
                                  WHEN OTHERS THEN
                                  l_cause:=NULL;
                  END;
              ELSIF c2.TYPE = 3 THEN
                  BEGIN
                          SELECT breakdown_type_desc INTO l_cause
                          FROM IR_BREAKDOWN_TYPE
                          WHERE breakdown_type_id=(SELECT breakdown_type
                                                                  FROM HIST_IR_BREAKDOWN
                                                                  WHERE ir_id=c2.ir_id);
                  EXCEPTION
                          WHEN OTHERS THEN
                          l_cause:=NULL;
                  END;
              ELSE
                  l_cause:='Unattended';
              END IF;
              -- Retrieve Source description based on Source ID
              BEGIN
                  SELECT source_desc INTO l_source FROM IR_SOURCE WHERE source_id = c2.source;
              EXCEPTION
                  WHEN OTHERS THEN
                  l_source:=NULL;
              END;

              --dbms_output.put_line(c1.eway_lab||'  Noti:'||l_NOTIFY_DATE||','||'ARR:'||l_ARRI_DATE||','||'Dep'||l_DEPART_DATE);

              INSERT INTO EMAS_LATE_RESP(DATE_TIME,EWAY_NAME,IR_ID,ELS_ID,VEH_CAT,CH,DIR,CALLED,ARRIVED,CLEARED,RESPONSE,
                                              CLEARANCE,RECOVERY,CAUSE,ACTION,SOURCE,LOC_TYPE)
              VALUES(c2.START_TIME,c2.road_name,c2.IR_ID,c2.ELS_ID,l_VEH_CAT,c2.DN_POINT,
                      c2.DIR_DESC,l_NOTIFY_DATE,l_ARRI_DATE,l_DEPART_DATE,l_RESP_MIN,l_CLEARANCE_MIN,
                      l_RECO_MIN,L_CAUSE,DECODE(l_TOWING_TYPE,0,'Tow',1,'Assist'),l_source,null);
      --END IF;
                                                        
                                                  
	END LOOP;  	--C2

	COMMIT;

    -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_EMAS_LATE_RESP','SP:Executing Log','PARAMETERS: Month: '||Rpt_Mon, perfStart, perfTotal);
  COMMIT;
  
  EXCEPTION
  WHEN OTHERS THEN
    err_num := SQLCODE;
      err_msg := SUBSTR(SQLERRM, 1, 300);
  
    INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
    VALUES('SP_EMAS_LATE_RESP','SP:Runtime Error',' Err Number:'||TO_CHAR(err_num)||
    ' Error Message:'||err_msg,SYSDATE);

    COMMIT;
    
END SP_EMAS_LATE_RESP;

/
--------------------------------------------------------
--  DDL for Procedure SP_EMAS_LTM_RESP
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EMAS_LTM_RESP" (SDate in date, EDate in date) IS 
--PROCEDURE SP_EMAS_LTM_RESP(CdrName in VarChar2, SDate in date, EDate in date, Dir in Number) IS 

--last_mon		  CHAR(6);

l_RESP_MIN	NUMBER;
l_CLEARANCE_MIN	  NUMBER;
--l_RECO_MIN	NUMBER;
d_ARRI_DATE	DATE;
d_NOTIFY_DATE	  DATE;
d_DEPART_DATE	  DATE;
l_ARRI_DATE	DATE;
l_NOTIFY_DATE	  DATE;
l_DEPART_DATE	  DATE; 
l_Officer         VARCHAR2(50);
l_lane          VARCHAR2(25);
l_veh_no      VARCHAR2(10);
l_partner_type  VARCHAR2(50);

flag	      BOOLEAN;
i	      NUMBER;
r             NUMBER; 
tot_lane      NUMBER;
lane_no       NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN 

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;

    --execute immediate 'truncate TABLE EMAS_LTM_RESP';
    DELETE FROM EMAS_LTM_RESP WHERE date_time >= SDate and date_time < EDate + 1;
    COMMIT;

		-- Loop for the selected Eway and IR type in Acc, Breakdown and unattended in last month
	FOR c2 IN (SELECT HIST_IR.IR_ID, HIST_IR.ELS_ID1 ||DECODE(HIST_IR.ELS_ID2,0,NULL,','||HIST_IR.ELS_ID2) ELS_ID,
							HIST_IR.START_TIME, HIST_IR.TYPE, IR_TYPE.TYPE_DESC IR_TYPE_DESC, 
							HIST_IR.DN_POINT, HIST_IR.COMMENTS, 
							DECODE(UPPER(SUBSTR(trim(IR_DIR.DIR_DESC),1,7)),'TOWARDS',
							SUBSTR(trim(IR_DIR.DIR_DESC),8),trim(IR_DIR.DIR_DESC)) DIR_DESC, 
                                                        replace(substr(HIST_IR.LANE_BLOCKAGE,2,length(HIST_IR.LANE_BLOCKAGE)-1),'9') LANE, 
                                                        substr(HIST_IR.LANE_BLOCKAGE,1,1) SH, IR_DIR.DIR_ID, HIST_IR.road_name    --, 
                                                        --(case when HIST_IR.road_name in('FCT','WVI','WSV','TUN','MCE') or (HIST_IR.road_name = 'KPE' and HIST_IR.loc_type = 1) then 1 else 0 end) as loc_type   
                                                        
		FROM HIST_IR,   
                (
                select distinct IR_ID from HIST_PARTNER 
                where HIST_PARTNER.TYPE in (7,9) 
                ) partner, IR_DIR,  IR_TYPE    
                WHERE HIST_IR.IR_ID = partner.IR_ID AND   
                HIST_IR.DIR=IR_DIR.DIR_ID AND IR_DIR.eway_name=HIST_IR.road_name    AND  
                HIST_IR.road_name in (select distinct eway_lab from eway_config where loc_type in (0,1))   
                --AND HIST_IR.TYPE IN (0,3,14)        
                AND HIST_IR.start_time >= SDate and HIST_IR.start_time < EDate+1   
                AND HIST_IR.TYPE = IR_TYPE.TYPE_ID (+)   
                ORDER BY HIST_IR.START_TIME) LOOP   
                               
                flag := FALSE;
                i := 0; 
                d_NOTIFY_DATE := NULL;
                d_ARRI_DATE := NULL;
                d_DEPART_DATE := NULL;
                l_Officer := Null; 

		FOR c3 IN (SELECT distinct  
                      HIST_PARTNER.NOTIFY_DATE,HIST_PARTNER.ARRI_DATE,HIST_PARTNER.DEPART_DATE, 
                      HIST_PARTNER.OFFICER_NAME IR_PARTNER, HIST_PARTNER.VEH_NUM VEHICLE, IR_PARTNER_TYPE.PARTNER_TYPE_DESC       
                FROM HIST_PARTNER,  IR_PARTNER_TYPE       
                WHERE  HIST_PARTNER.TYPE=IR_PARTNER_TYPE.PARTNER_TYPE_ID    
                    AND HIST_PARTNER.IR_ID=c2.IR_ID  --HIST_TOW.IR_ID = c2.IR_ID AND HIST_TOW.TOWING_VEH_NO=HIST_PARTNER.VEH_NUM  --AND HIST_TOW.TOWING_TYPE IN (0,1)  
                    AND HIST_PARTNER.TYPE in (7,9)  --AND HIST_TOW.ARRI_DATE > TO_DATE('1971','YYYY') -- Below condition added as found Towing data not reasonable  --AND HIST_TOW.NOTIFY_DATE > TO_DATE('1971','YYYY')
                    ORDER BY HIST_PARTNER.NOTIFY_DATE,HIST_PARTNER.ARRI_DATE) LOOP 
                            -- Take the first towing case with earliest Called Time or Earliest Arri Time if Called time is the same.
                        
                            flag:=TRUE;
 
                        IF i = 0 THEN  
                          IF c3.NOTIFY_DATE > TO_DATE('1971','YYYY') THEN 
                             d_NOTIFY_DATE := c3.NOTIFY_DATE;
                          ELSE 
                             d_NOTIFY_DATE := NULL;
                          END IF;
                          IF c3.ARRI_DATE > TO_DATE('1971','YYYY') THEN  
                             d_ARRI_DATE := c3.ARRI_DATE;
                          ELSE 
                             d_ARRI_DATE := NULL;
                          END IF;                  
                             d_DEPART_DATE := c3.DEPART_DATE;
                             l_Officer := c3.IR_PARTNER;  
                             l_partner_type := c3.PARTNER_TYPE_DESC; 
                             l_veh_no := c3.VEHICLE;
                             i := i+1;
                        --Check if there are more than 1 towing cases for 1 IR, then take the latest Clear Time
                        ELSE
                             IF (d_DEPART_DATE < c3.DEPART_DATE) THEN
                                d_DEPART_DATE := c3.DEPART_DATE;                    
                             END IF;
                        END IF;
                END LOOP;	-- C3
        
                
                if (flag) then 
                       IF d_NOTIFY_DATE IS NOT NULL AND d_ARRI_DATE IS NOT NULL THEN 
                            l_RESP_MIN := ROUND((TRUNC(d_ARRI_DATE,'MI')-TRUNC(d_NOTIFY_DATE,'MI'))*1440);
                       ELSE 
                            l_RESP_MIN := NULL;
                       END IF;
                       --l_NOTIFY_DATE := d_NOTIFY_DATE;
                       --l_ARRI_DATE := d_ARRI_DATE;
                       --l_NOTIFY_DATE := TO_CHAR(d_NOTIFY_DATE,'HH24:MI');l_ARRI_DATE := TO_CHAR(d_ARRI_DATE,'HH24:MI');
                
                      IF d_DEPART_DATE < TO_DATE('1971','YYYY') OR d_DEPART_DATE IS NULL THEN
                              l_CLEARANCE_MIN := NULL;
                              l_DEPART_DATE := NULL;
                      ELSE
                              l_DEPART_DATE := d_DEPART_DATE;
--                              l_DEPART_DATE := TO_CHAR(d_DEPART_DATE,'HH24:MI'); 
                              IF d_ARRI_DATE IS NOT NULL THEN 
                                  l_CLEARANCE_MIN := ROUND((TRUNC(d_DEPART_DATE,'MI')-TRUNC(d_ARRI_DATE,'MI'))*1440); 
                              ELSE 
                                  l_CLEARANCE_MIN := NULL;
                              END IF;
                              --l_RECO_MIN := ROUND((TRUNC(d_DEPART_DATE,'MI')-TRUNC(d_NOTIFY_DATE,'MI'))*1440);
                      END IF;                
                      
                      l_lane := '';
                      tot_lane := nvl(length(c2.LANE),0); 
                      lane_no := 0; 
                      If tot_lane > 0 then 
                          for r in reverse 1..tot_lane loop 
                              lane_no := lane_no + 1;
                              if substr(c2.LANE,r,1) <> '1' then 
                                  l_lane := l_lane||lane_no||',' ;
                              end if;
                            end loop; 
                       end if; 
                       
                       l_lane := l_lane||'SH'; 
                      IF nvl(length(c2.SH),0) = 0 or (nvl(length(c2.SH),0) > 0 and (c2.SH = '1' or c2.SH = '9'))  then   
                          l_lane := replace(l_lane,',SH');  
                      end if; 
                      
                      INSERT INTO EMAS_LTM_RESP(DATE_TIME,EWAY_NAME,IR_ID,ELS_ID,CALLED,ARRIVED,CLEARED,DIRECTION,RESPONSE,
                      CLEARANCE,KM,LANE,NATURE,LTM_ID,REMARKS,DIR_ID,VEH_NUM,PARTNER_TYPE,IR_TYPE_DESC,LOC_TYPE) 
                      VALUES(c2.START_TIME,c2.road_name,c2.IR_ID,c2.ELS_ID,d_NOTIFY_DATE,d_ARRI_DATE,l_DEPART_DATE,c2.DIR_DESC,l_RESP_MIN,
                      l_CLEARANCE_MIN,c2.DN_POINT,l_lane,c2.TYPE,l_Officer,c2.COMMENTS,c2.DIR_ID,l_veh_no,l_partner_type,c2.IR_TYPE_DESC,null); 
                end if;
                
        END LOOP;  	--C2
	COMMIT;

    -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_EMAS_LTM_RESP','SP:Expressway LTM Response','PARAMETERS: Start Date: '||SDate||', End Date: '||EDate, perfStart, perfTotal);
  COMMIT;
  

	EXCEPTION
	WHEN OTHERS THEN
	dbms_output.put_line(SUBSTR(SQLERRM, 1, 300));
    err_num := SQLCODE;
      err_msg := SUBSTR(SQLERRM, 1, 300);
  
    INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
    VALUES('SP_EMAS_LTM_RESP','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
    ' Error Message:'||err_msg,SYSDATE);

    COMMIT;
    
END SP_EMAS_LTM_RESP;

/
--------------------------------------------------------
--  DDL for Procedure SP_EMAS_PMCS_MEASURE
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EMAS_PMCS_MEASURE" (p_equip_id IN VARCHAR2, p_sdate IN DATE, p_mcode IN NUMBER, p_road IN VARCHAR2) IS

mdate  	  		  DATE;
j	   			  NUMBER;
hourly_measure	  NUMBER;

err_num 		  NUMBER;
err_msg 		  VARCHAR2(100);

l_mdate			  DATE;
l_measure_code	  number;    
l_st_measure_code	  VARCHAR2(30);
l_measure 		  NUMBER;
l_count           NUMBER;

perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

/******************************************************************************
   NAME:       EMAS_PMCS_MEASURE
   PURPOSE:    To calculate the desired information.

   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        1/3/2004             1. Created this procedure.

   PARAMETERS:
   INPUT:
   OUTPUT:
   CALLED BY:
   CALLS:
   EXAMPLE USE:     EMAS_PMCS_MEASURE;
   ASSUMPTIONS:
   LIMITATIONS:
   ALGORITHM:
   NOTES:

   Here is the complete list of automatically available Auto Replace Keywords:
      Object Name:     EMAS_PMCS_MEASURE
      Sysdate:         1/3/2004
      Date/Time:       1/3/2004 2:32:39 PM
      Date:            1/3/2004
      Time:            2:32:39 PM
      Username:         (set in TOAD Options, Procedure Editor)
      Table Name:      %TableName% (set in the Create New Procedure dialog)

******************************************************************************/
BEGIN

      -- Get Start Log Time
    perfStart := LOCALTIMESTAMP;

execute immediate 'truncate TABLE EMAS_PMCS_MEASURE';

    if p_road in ('WVT','FCT') then 
        begin 
         	SELECT 		max(measure_code)      
        	INTO		l_st_measure_code  
        	FROM   		hist_st_plant_reading   
        	WHERE 		date_time >= p_sdate AND date_time < p_sdate+1 
        	AND  		equip_id = p_equip_id;  
              
        	EXCEPTION
        	WHEN OTHERS THEN
        	l_st_measure_code:=NULL;
        end;
    else 
        begin
         	SELECT 		max(measure_code)      
        	INTO		l_measure_code  
        	FROM   		HIST_PMCS_MEASURE   
        	WHERE 		date_time >= p_sdate AND date_time < p_sdate+1 
        	AND  		equip_id = p_equip_id;
            
        	EXCEPTION
        	WHEN OTHERS THEN
        	l_measure_code:=NULL;
        end;
    end if;


IF p_road in ('WVT','FCT') and l_st_measure_code IS NOT NULL THEN

    INSERT INTO EMAS_PMCS_MEASURE(mdate,mdesc,value)
        SELECT 		distinct date_time, measure_code, 
        (case when LENGTH(TRIM(TRANSLATE(measure, ' +-.0123456789',' '))) >= 1 then 0 else to_number(measure) end) measure    
	FROM   		hist_st_plant_reading     
	WHERE  		date_time >= p_sdate AND date_time < p_sdate+1
	AND    		  equip_id = p_equip_id;
    
     for lp in (select distinct mdate from EMAS_PMCS_MEASURE) loop 
            for lp2 in (select distinct mdesc from EMAS_PMCS_MEASURE) loop
                select count(*) into l_count from EMAS_PMCS_MEASURE where mdesc = lp2.mdesc and mdate = lp.mdate;
                if l_count = 0 then  
                     INSERT INTO EMAS_PMCS_MEASURE(mdate,mdesc,value) values(lp.mdate,lp2.mdesc,null);
                end if;
            end loop;
     end loop;
 

ELSIF p_road = 'TUN' and l_measure_code IS NOT NULL THEN

    INSERT INTO EMAS_PMCS_MEASURE(mdate,mcode,value) 
        SELECT 	distinct	date_time, measure_code,measure
	FROM   		HIST_PMCS_MEASURE
	WHERE  		date_time >= p_sdate AND date_time < p_sdate+1
	AND    		  equip_id = p_equip_id;
    

     for lp in (select distinct mdate from EMAS_PMCS_MEASURE) loop 
        for lp2 in (select distinct mcode from EMAS_PMCS_MEASURE) loop
            select count(*) into l_count from EMAS_PMCS_MEASURE where mcode = lp2.mcode and mdate = lp.mdate;
            if l_count = 0 then  
                 INSERT INTO EMAS_PMCS_MEASURE(mdate,mcode,value) values(lp.mdate,lp2.mcode,null);
            end if;
        end loop;
     end loop;

END IF; 


    -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_EMAS_PMCS_MEASURE','PROCESS_TEST','PARAMETERS: EquipID: '||p_equip_id||', Start Date: '||p_sdate||', MCode: '||p_mcode||', RoadName: '||p_road, perfStart, perfTotal);
  COMMIT;
  
  EXCEPTION
  WHEN OTHERS THEN
    err_num := SQLCODE;
      err_msg := SUBSTR(SQLERRM, 1, 300);
  
    INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
    VALUES('SP_EMAS_PMCS_MEASURE','EMAS Tunnel Equipment Measure Curves',' Err Number:'||TO_CHAR(err_num)||
    ' Error Message:'||err_msg,SYSDATE);

END SP_EMAS_PMCS_MEASURE;

/
--------------------------------------------------------
--  DDL for Procedure SP_EMAS_STATUS_CHANGE_LOG
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EMAS_STATUS_CHANGE_LOG" (p_time1 IN DATE, p_time2 IN DATE) IS

perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);

BEGIN
  -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
    
EXECUTE IMMEDIATE 'TRUNCATE TABLE EMAS_STATUS_CHANGE_LOG';

INSERT INTO EMAS_STATUS_CHANGE_LOG
select HIST_ATTRIBUTE.date_time, HIST_ATTRIBUTE.attribute_type, HIST_ATTRIBUTE.equip_id, 
(case 
when UPPER(SUBSTR(HIST_ATTRIBUTE.equip_id,1,2))='AX' then 'TUNNEL'
when UPPER(SUBSTR(HIST_ATTRIBUTE.equip_id,3,3)) in ('TSD', 'TID', 'VMS', 'ASI', 'TTD') then (SELECT LOC_DESC FROM GIS_VMS_ATTR WHERE EQT_ID=HIST_ATTRIBUTE.equip_id)
when UPPER(SUBSTR(HIST_ATTRIBUTE.equip_id,3,3))='SOS' then (SELECT LOC_DESC FROM GIS_SOS_ATTR WHERE EQT_ID=HIST_ATTRIBUTE.equip_id)
when UPPER(SUBSTR(HIST_ATTRIBUTE.equip_id,3,3))='LUS' then (SELECT LOC_DESC FROM GIS_TUN_LUS_ATTR WHERE EQT_ID=HIST_ATTRIBUTE.equip_id)
when UPPER(SUBSTR(HIST_ATTRIBUTE.equip_id,3,3)) in ('VTR', 'DET', 'WCS') then (SELECT LOC_DESC FROM GIS_TUN_LUS_ATTR WHERE EQT_ID=HIST_ATTRIBUTE.equip_id)
when UPPER(SUBSTR(HIST_ATTRIBUTE.equip_id,3,3))='JFA' then (SELECT LOC_DESC FROM GIS_PMCS_VENT_FAN WHERE EQT_ID=HIST_ATTRIBUTE.equip_id)
when UPPER(SUBSTR(HIST_ATTRIBUTE.equip_id,3,3)) in ('HIV','HIC','HIP','HVB','HVO','HIO','HVF','HVM','HVP','LMI','LMO','UVR','DCP','GEN','ATS','MTS','EPO','UPS','UNB','UMB','UPV','ANN','EPU','BCP','STG','FIR','COM','MON') then (SELECT LOC_DESC FROM GIS_PMCS_POWER_EQUIP WHERE EQT_ID=HIST_ATTRIBUTE.equip_id)
when UPPER(SUBSTR(HIST_ATTRIBUTE.equip_id,3,3)) in ('TMP', 'DWP','CLP') then (SELECT LOC_DESC FROM GIS_PMCS_DRAINAGE_PUMP WHERE EQT_ID=HIST_ATTRIBUTE.equip_id)
when UPPER(SUBSTR(HIST_ATTRIBUTE.equip_id,3,3)) in ('PFA', 'NFA') then (SELECT LOC_DESC FROM GIS_PMCS_FIRE_STAIRCASE_FAN WHERE EQT_ID=HIST_ATTRIBUTE.equip_id)
end
) location_id
, HIST_ATTRIBUTE_CMD.remote_cmd_type, 
(case 
when length(HIST_ATTRIBUTE.attribute) < 3 then 
  (SELECT code_desc FROM EMAS_CODE_MAPPING 
  WHERE HIST_ATTRIBUTE.attribute = EMAS_CODE_MAPPING.code 
  AND HIST_ATTRIBUTE_CMD.remote_cmd_type = EMAS_CODE_MAPPING.ctrl_type 
  AND SUBSTR(HIST_ATTRIBUTE.equip_id,3,3)  IN (SUBSTR(EMAS_CODE_MAPPING.class_id,1,3),SUBSTR(EMAS_CODE_MAPPING.class_id,5,3),SUBSTR(EMAS_CODE_MAPPING.class_id,9,3)))
when length(HIST_ATTRIBUTE.attribute) > 3 then HIST_ATTRIBUTE.attribute
end
)
from HIST_ATTRIBUTE, HIST_ATTRIBUTE_CMD 
where HIST_ATTRIBUTE_CMD.attribute_type=HIST_ATTRIBUTE.attribute_type 
and SUBSTR(HIST_ATTRIBUTE.equip_id,3,3)=HIST_ATTRIBUTE_CMD.class_id
AND HIST_ATTRIBUTE.date_time BETWEEN p_time1 AND p_time2
order by HIST_ATTRIBUTE.date_time;

INSERT INTO EMAS_STATUS_CHANGE_LOG
SELECT a.date_time,a.attribute_type,a.equip_id,NULL,'kpe', a.attribute
FROM HIST_KPE_ATTRIBUTE a WHERE a.date_time BETWEEN p_time1 AND p_time2 order by a.date_time;


  -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. To be removed
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_EMAS_STATUS_CHANGE_LOG','SP: EMAS Status Change Log','PARAMETERS: Start Time: '||p_time1||', End Time: '||p_time2, perfStart, perfTotal);
    COMMIT;
      
  	EXCEPTION
    WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EMAS_STATUS_CHANGE_LOG','EMAS Procedure',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
      
END SP_EMAS_STATUS_CHANGE_LOG;

/
--------------------------------------------------------
--  DDL for Procedure SP_EMAS_TECH_ALARM
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EMAS_TECH_ALARM" (p_equip_id IN VARCHAR2,p_sdate IN DATE,p_edate IN DATE,p_eway_name in varchar2,p_category in varchar2) IS
/******************************************************************************
   NAME:       SP_EMAS_TECH_ALARM_CONFIG
   PURPOSE:    To calculate the information provided by emas technical alarm and
   				emas reading alarm.

   REVISIONS:
   Ver        Date        Author
   ---------  ----------  ---------------
   1.0        3/30/2004   Liu Dong Shan        
   2.0        7/13/2011  Khin Khin Su

******************************************************************************/

l_equip_id	VARCHAR2(100);
l_choice	NUMBER;
l_eqt_like        VARCHAR2(15);
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

--INSERT INTO TM5_LOG(message) VALUES(p_equip_id);
--COMMIT;

-- Get Start Log Time
perfStart := LOCALTIMESTAMP;

execute immediate 'truncate TABLE EMAS_TECH_ALARM_CONFIG';
--commit;

l_equip_id:=UPPER(p_equip_id);

IF p_eway_name ='FCT' THEN 
    IF l_equip_id='ALLFCTTECH' OR l_equip_id='ALL' THEN 
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
              (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	HIST_ST_TECHNICAL_ALARM 
              WHERE 	equip_id like '%\_00\_%' escape '\'   
              AND 	start_time >= p_sdate
              AND		start_time <= p_edate    
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('FELS','ITPM','RCK','AIDS','AVMS','DET','LUS','NLTS','TMD','VSM',
'CIS','ETS','MGW','MPX','PABX','OMR','RBBI','TRP','VRS','EMSB','CB','GEN','MSB','SBD','TLS','UPS',
'ACM','AMS','FAF','JFN','MVF','PLC') ; 
 
    END IF;
              
    IF l_equip_id='ALLFCTREAD' OR l_equip_id='ALL' THEN                
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
              (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	HIST_ST_READING_ALARM 
              WHERE 	equip_id like '%\_00\_%' escape '\'   
              AND 	date_time >= p_sdate
              AND		date_time <= p_edate   
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('FDC','FELS','ITPM','NMS','AIDS','AVMS','LUS','NLTS','TMD','BEA','NES',
'OMR','RBBI','VRS','FCP','FOT','GEN','MAP','TLS','UPS',
'ACM','AMS','FAF','DOR','FAS','FAST','JFN','MVF','NDOR','JFNG','IAS','WDT');                  
    END IF;
    
    IF  l_equip_id NOT IN ('ALLFCTTECH','ALLFCTREAD','ALL') THEN 
    
      IF p_category = '1' and l_equip_id = 'ITPMS' THEN 
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
              (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	HIST_ST_TECHNICAL_ALARM 
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'   
              AND 	start_time >= p_sdate
              AND		start_time <= p_edate  
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('FELS','ITPM','RCK');    
              
      END IF;
       
      IF p_category = '2' and l_equip_id ='ITPMS' THEN          
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
              (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_READING_ALARM 
              WHERE 	date_time >= p_sdate AND date_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'   
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('FDC','FELS','ITPM','NMS'); 
       END IF; 
       
      IF p_category = '1' and l_equip_id = 'TCMS' THEN 
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
              (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
              WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'   
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('AIDS','AVMS','DET','LUS','NLTS','TMD','VSM');    
              
      END IF;
       
      IF p_category = '2' and l_equip_id ='TCMS' THEN          
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
              (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_READING_ALARM 
              WHERE 	date_time >= p_sdate AND date_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'   
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('AIDS','AVMS','LUS','NLTS','TMD','BEA','NES'); 
       END IF; 
       
      IF p_category = '1' and l_equip_id = 'COMMU' THEN 
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
              (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
              WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'   
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('CIS','ETS','MGW','MPX','PABX','OMR','RBBI','TRP','VRS');    
              
      END IF;
       
      IF p_category = '2' and l_equip_id ='COMMU' THEN          
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
              (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_READING_ALARM 
              WHERE 	date_time >= p_sdate AND date_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'   
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('OMR','RBBI','VRS'); 
       END IF; 
       
      IF p_category = '1' and l_equip_id = 'ELEC' THEN 
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
              (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
              WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'   
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('EMSB','CB','GEN','MSB','SBD','TLS','UPS');    
              
      END IF;
       
      IF p_category = '2' and l_equip_id ='ELEC' THEN          
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
              (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_READING_ALARM 
              WHERE 	date_time >= p_sdate AND date_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'   
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('FCP','FOT','GEN','MAP','TLS','UPS'); 
       END IF; 
       
      IF p_category = '1' and l_equip_id = 'MECH' THEN 
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
              (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
              WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'   
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('ACM','AMS','FAF','JFN','MVF');    
              
      END IF;
       
      IF p_category = '2' and l_equip_id ='MECH' THEN          
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
              (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_READING_ALARM 
              WHERE 	date_time >= p_sdate AND date_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'   
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('ACM','AMS','FAF','DOR','FAS','FAST','JFN','MVF','NDOR','JFNG'); 
       END IF; 
       
      IF p_category = '1' and l_equip_id = 'PROG' THEN 
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
              (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
              WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'   
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('PLC');    
              
      END IF;
       
       
      IF p_category = '2' and l_equip_id ='INTRU' THEN          
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
              (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_READING_ALARM 
              WHERE 	date_time >= p_sdate AND date_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('IAS'); 
       END IF; 
       
       
      IF p_category = '2' and l_equip_id ='WATER' THEN          
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
              (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'FCT Tunnel', user_id,'FCT',1       
              FROM	(SELECT * FROM HIST_ST_READING_ALARM 
              WHERE 	date_time >= p_sdate AND date_time <= p_edate)
              WHERE 	equip_id like l_equip_id||'\_00\_%' escape '\'
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('WDT'); 
       END IF; 
    END IF;  
    
ELSIF p_eway_name in ('WVT') THEN  
    IF l_equip_id='ALLWSVTECH' OR l_equip_id='ALL'  THEN 
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
              (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'WVT Tunnel', user_id,'WVT',1       
              FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
              WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
              WHERE 	equip_id like '%\_01\_%' escape '\'
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('JFNG','JFN','LSC','AMS','ACM','ACP','FAF','MVF','TLSW','CB','MSB','GEN','SBD','UPS',
'HFS','HGV','DLCP','DMCP','DSV','DPCP','FCPP','JOP','AVRS','CISW','ETS','FMR','MGW','MPX','OMR','RBBIW','RBBS','TRP','IASCT','TS','DRPU','RIO','AIDS','DET','AVMS','EVMS','LUS','PTZ','VBB',
'FELS','RCK');    
    END IF;
    
    IF l_equip_id='ALLWSVREAD' OR l_equip_id='ALL'  THEN           
          INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                   alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
              SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
              (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
              'WVT Tunnel', user_id,'WVT',1       
              FROM	(SELECT * FROM HIST_ST_READING_ALARM 
              WHERE 	date_time >= p_sdate AND date_time <= p_edate)
              WHERE 	equip_id like '%\_01\_%' escape '\' 
              AND substr(equip_id,1,instrb(equip_id,'_',1,1)-1) IN ('JFN','LSC','AMS','FAF','MVF','TMP','TLSW','FST','FSV','GEN','BEA','CGP','FAZ','FCP','FGDP','FMAP','FMC','FSAP','FSP',
              'DLT','DMCP','SWFL','SWP','SWSP','WWFL','WWDP','WWSP','AVRS','CISW','ETS','MGW','MPX','NENC','PRS','RBBS','DOR','ELDR','FEDR','IASC','IASS','ITDR',
              'ERB','ERBG','TS','DRPU','AIDS','AVMS','EVMS','LUS','TPS','VBB','VSM','FELS','WDOG','WKS');  
    END IF;
    
    IF l_equip_id NOT IN ('ALLWSVTECH','ALLWSVREAD','ALL') THEN  
        IF p_category = '1' THEN  
            IF l_equip_id='AIR MONITORING' THEN  
              INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
                  WHERE 	equip_id like 'AMS_01\_%' escape '\';    
              
            ELSIF l_equip_id=UPPER('Automatic Incident Detection') THEN  
              INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
                  WHERE 	((equip_id like 'AIDS_01\_%' escape '\') OR (equip_id like 'DET_01\_%' escape '\'));    
              
            ELSIF l_equip_id=UPPER('Communication') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
                  WHERE 	((equip_id like 'AVRS_01\_%' escape '\') OR (equip_id like 'CISW_01\_%' escape '\') OR (equip_id like 'ETS_01\_%' escape '\')  
                  OR (equip_id like 'FMR_01\_%' escape '\') OR (equip_id like 'MGW_01\_%' escape '\') OR (equip_id like 'MPX_01\_%' escape '\')   
                  OR (equip_id like 'OMR_01\_%' escape '\')    
                  OR (equip_id like 'RBBIW_01\_%' escape '\') OR (equip_id like 'RBBS_01\_%' escape '\') OR (equip_id like 'TRP_01\_%' escape '\') );    
   
              
            ELSIF l_equip_id=UPPER('Deluge') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
                  WHERE 	((equip_id like 'DLCP_01\_%' escape '\') OR (equip_id like 'DMCP_01\_%' escape '\') OR (equip_id like 'DSV_01\_%' escape '\')   
                  OR (equip_id like 'DPCP_01\_%' escape '\')  OR (equip_id like 'FCPP_01\_%' escape '\') OR (equip_id like 'JOP_01\_%' escape '\'));     
              
            ELSIF l_equip_id=UPPER('Electrical') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
                  WHERE 	((equip_id like 'CB_01\_%' escape '\') OR (equip_id like 'MSB_01\_%' escape '\')  
                  OR (equip_id like 'GEN_01\_%' escape '\')  
                  OR (equip_id like 'SBD_01\_%' escape '\') OR (equip_id like 'UPS_01\_%' escape '\'));     
              
            ELSIF l_equip_id=UPPER('Entrance Ramp Barrier and Traffic Signal') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
                  WHERE 	(equip_id like 'TS_01\_%' escape '\');    
        
            ELSIF l_equip_id=UPPER('Environment Control') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	HIST_ST_TECHNICAL_ALARM 
                  WHERE 	((equip_id like 'ACM_01\_%' escape '\') OR (equip_id like 'ACP_01\_%' escape '\') OR (equip_id like 'FAF_01\_%' escape '\')  
                  OR (equip_id like 'MVF_01\_%' escape '\') )        
                  AND 	start_time >= p_sdate
                  AND		start_time <= p_edate;    
              
            ELSIF l_equip_id=UPPER('Fire Protection') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate)
                  WHERE               ((equip_id like 'HFS_01\_%' escape '\')  
                  OR (equip_id like 'HGV_01\_%' escape '\'));  
 
            ELSIF l_equip_id=UPPER('Intrusion Detection') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate)  
                  WHERE 	(equip_id like 'IASCT_01\_%' escape '\');   
              
            ELSIF l_equip_id=UPPER('Other Devices') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate)   
                  WHERE 	((equip_id like 'FELS_01\_%' escape '\') OR (equip_id like 'RCK_01\_%' escape '\') ); 
              
            ELSIF l_equip_id=UPPER('PLC/DRPU') THEN  
              INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate)   
                  WHERE 	((equip_id like 'DRPU_01\_%' escape '\') OR (equip_id like 'RIO_01\_%' escape '\'));        
        
            ELSIF l_equip_id=UPPER('Tunnel Lighting') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1           
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate)     
                  WHERE 	equip_id like 'TLSW_01\_%' escape '\';  
              
            ELSIF l_equip_id=UPPER('Tunnel Ventillation') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate) 
                  WHERE 	((equip_id like 'JFNG_01\_%' escape '\') OR (equip_id like 'JFN_01\_%' escape '\') OR (equip_id like 'LSC_01\_%' escape '\'));
              
            ELSIF l_equip_id=UPPER('VMS/LUS/CCTV') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),start_time,
                  (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_TECHNICAL_ALARM 
                  WHERE 	start_time >= p_sdate AND	start_time <= p_edate) 
                  WHERE 	((equip_id like 'AVMS_01\_%' escape '\') OR (equip_id like 'EVMS_01\_%' escape '\') OR (equip_id like 'LUS_01\_%' escape '\')  
                  OR (equip_id like 'PTZ_01\_%' escape '\') OR (equip_id like 'VBB_01\_%' escape '\') );
                  
            END IF;
        ELSIF p_category = '2' THEN  

            IF l_equip_id='AIR MONITORING' THEN      
              INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	equip_id like 'AMS_01\_%' escape '\';    
              
            ELSIF l_equip_id=UPPER('Automatic Incident Detection') THEN               
              INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	(equip_id like 'AIDS_01\_%' escape '\');    
              
            ELSIF l_equip_id=UPPER('Communication') THEN          
                INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	((equip_id like 'AVRS_01\_%' escape '\') OR (equip_id like 'CISW_01\_%' escape '\') OR (equip_id like 'ETS_01\_%' escape '\')  
                  OR (equip_id like 'MGW_01\_%' escape '\') OR (equip_id like 'MPX_01\_%' escape '\')   
                  OR (equip_id like 'NENC_01\_%' escape '\') OR (equip_id like 'PRS_01\_%' escape '\')   
                  OR (equip_id like 'RBBS_01\_%' escape '\') );     
              
            ELSIF l_equip_id=UPPER('Deluge') THEN                
                INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	((equip_id like 'DLT_01\_%' escape '\') OR (equip_id like 'DMCP_01\_%' escape '\') ); 
              
            ELSIF l_equip_id=UPPER('Drainage') THEN  
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	((equip_id like 'SWFL_01\_%' escape '\') OR (equip_id like 'SWP_01\_%' escape '\') OR (equip_id like 'SWSP_01\_%' escape '\')  
                  OR (equip_id like 'WWFL_01\_%' escape '\') OR (equip_id like 'WWDP_01\_%' escape '\') OR (equip_id like 'WWSP_01\_%' escape '\'));     
              
            ELSIF l_equip_id=UPPER('Electrical') THEN                
                INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	((equip_id like 'FST_01\_%' escape '\')  
                  OR (equip_id like 'FSV_01\_%' escape '\') OR (equip_id like 'GEN_01\_%' escape '\')  );  
              
            ELSIF l_equip_id=UPPER('Entrance Ramp Barrier and Traffic Signal') THEN                
                INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	((equip_id like 'ERB_01\_%' escape '\') OR (equip_id like 'ERBG_01\_%' escape '\') OR (equip_id like 'TS_01\_%' escape '\')  );
        
            ELSIF l_equip_id=UPPER('Environment Control') THEN                  
              INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	((equip_id like 'FAF_01\_%' escape '\')  
                  OR (equip_id like 'MVF_01\_%' escape '\')  OR (equip_id like 'TMP_01\_%' escape '\'));
              
            ELSIF l_equip_id=UPPER('Fire Protection') THEN                
                INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE               ((equip_id like 'BEA_01\_%' escape '\')   
                  OR (equip_id like 'CGP_01\_%' escape '\') OR (equip_id like 'FAZ_01\_%' escape '\') OR (equip_id like 'FCP_01\_%' escape '\') 
                  OR (equip_id like 'FGDP_01\_%' escape '\') OR (equip_id like 'FMAP_01\_%' escape '\') OR (equip_id like 'FMC_01\_%' escape '\') 
                  OR (equip_id like 'FSAP_01\_%' escape '\') OR (equip_id like 'FSP_01\_%' escape '\') );  
 
            ELSIF l_equip_id=UPPER('Intrusion Detection') THEN                
                INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	((equip_id like 'DOR_01\_%' escape '\') OR (equip_id like 'ELDR_01\_%' escape '\') OR (equip_id like 'FEDR_01\_%' escape '\')  
                  OR (equip_id like 'IASC_01\_%' escape '\') OR (equip_id like 'IASS_01\_%' escape '\') OR (equip_id like 'ITDR_01\_%' escape '\')  ); 
              
            ELSIF l_equip_id=UPPER('Other Devices') THEN                
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	((equip_id like 'FELS_01\_%' escape '\') OR (equip_id like 'WDOG_01\_%' escape '\')  
                    OR (equip_id like 'WKS_01\_%' escape '\'));
              
            ELSIF l_equip_id=UPPER('PLC/DRPU') THEN                
              INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	(equip_id like 'DRPU_01\_%' escape '\');    
        
            ELSIF l_equip_id=UPPER('Tunnel Lighting') THEN                
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	equip_id like 'TLSW_01\_%' escape '\';
              
            ELSIF l_equip_id=UPPER('Tunnel Ventillation') THEN                
                  INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	((equip_id like 'JFN_01\_%' escape '\') OR (equip_id like 'LSC_01\_%' escape '\')); 
              
            ELSIF l_equip_id=UPPER('VMS/LUS/CCTV') THEN                
               INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
                                                       alarm_id,alarm_code,free_text,reporting_source,eway_name,loc_type)
                  SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
                  (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,alarm_description,alarm_id,alarm_code,
                  'WVT Tunnel', user_id,'WVT',1       
                  FROM	(SELECT * FROM HIST_ST_READING_ALARM 
                  WHERE 	date_time >= p_sdate AND date_time <= p_edate)
                  WHERE 	((equip_id like 'AVMS_01\_%' escape '\') OR (equip_id like 'EVMS_01\_%' escape '\') OR (equip_id like 'LUS_01\_%' escape '\')  
                  OR (equip_id like 'TPS_01\_%' escape '\') OR (equip_id like 'VBB_01\_%' escape '\')   
                  OR (equip_id like 'VSM_01\_%' escape '\') );      
            END IF;        
        END IF; 
    END IF;  
    
ELSE 

  IF l_equip_id='ALLFELS' THEN
     l_choice:=1;
  ELSIF l_equip_id IN ('SOS','TID','TTD','LUS','SUPERVISION','TED','TSD','TMD','VIDEO') THEN
     l_choice:=11;
  ELSIF l_equip_id='TRAFFIC' THEN
     l_choice:=12;
  ELSIF l_equip_id='ALLPMCS' THEN
     l_choice:=2;
  ELSIF l_equip_id='VENTILATION SYSTEM' THEN
     l_choice:=21;
  ELSIF l_equip_id='AIRCON SYSTEM' THEN
     l_choice:=22;
  ELSIF l_equip_id='FIRE SYSTEM' THEN
     l_choice:=23;
  ELSIF l_equip_id='LIGHTING SYSTEM' THEN
     l_choice:=24;
  ELSIF l_equip_id='POWER CONTROL SYSTEM' THEN
     l_choice:=25;
  ELSIF l_equip_id='DRAINAGE SYSTEM' THEN
     l_choice:=26;
  ELSIF l_equip_id='DOOR AND STAIRCASE SYSTEM' THEN
     l_choice:=27;
  ELSIF l_equip_id='ALL' THEN
     l_choice:=3;
  END IF;

  IF l_choice IN (11) THEN        --any of FELS except traffic
    INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
  	  				     alarm_id,alarm_code,free_text,reporting_source)
	SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
        (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,NULL,alarm_id,alarm_type,NULL, user_id  
	FROM	(SELECT * FROM HIST_EMAS_TECHNICAL_ALARM
  WHERE date_time >= p_sdate	AND	date_time <= p_edate)
	WHERE 	UPPER(SUBSTR(equip_id,3,3))=DECODE(l_equip_id,'SOS','SOS','TID','VMS','TTD','TTD',
			'LUS','LUS','SUPERVISION','MAC','TED','TED','TSD','ASI','TMD','TMD','VIDEO','MAT');
  END IF;

  IF l_choice IN (12) THEN      -- if TRAFFIC

    INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
  	  				     alarm_id,alarm_code,free_text,reporting_source)
	SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
        (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,NULL,alarm_id,alarm_type,NULL, user_id   
	FROM	(SELECT * FROM HIST_EMAS_TECHNICAL_ALARM
  WHERE date_time >= p_sdate	AND	date_time <= p_edate)
	WHERE 	UPPER(SUBSTR(equip_id,3,3)) IN ('DET','VTR');
  END IF;

  IF l_choice IN (1,3) THEN     -- ALL or ALL FELS

    INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
  	  				     alarm_id,alarm_code,free_text,reporting_source)
	SELECT	1,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
        (case when TO_CHAR(end_time,'yyyy')='1970' then NULL else end_time end),equip_id,NULL,alarm_id,alarm_type,NULL, user_id  
	FROM	(SELECT * FROM HIST_EMAS_TECHNICAL_ALARM
  WHERE date_time >= p_sdate	AND	date_time <= p_edate);
  END IF;

  IF l_choice IN (2,3,21) THEN    -- ALL or ALL PMCS or VENTILATION SYSTEM

    INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
  	  				     alarm_id,alarm_code,free_text,reporting_source)
	SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
        (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,NULL,alarm_id,alarm_code,NULL, user_id  
	FROM	(SELECT * FROM HIST_READING_ALARM
  WHERE date_time >= p_sdate	AND	date_time <= p_edate)
	WHERE	UPPER(SUBSTR(equip_id,1,2))='AX'
	AND 	UPPER(SUBSTR(equip_id,3,3)) IN ('JFA','TSF','ANE','COT','COE','VIS','FPE');

  END IF;

  IF l_choice IN (2,3,22) THEN    -- ALL or ALL PMCS or AIRCON SYSTEM  

    INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
  	  				     alarm_id,alarm_code,free_text,reporting_source)
	SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
        (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,NULL,alarm_id,alarm_code,NULL, user_id   
	FROM	(SELECT * FROM HIST_READING_ALARM
  WHERE date_time >= p_sdate	AND	date_time <= p_edate)
	WHERE	UPPER(SUBSTR(equip_id,1,2))='AX'
	AND 	UPPER(SUBSTR(equip_id,3,3)) IN ('AIR','RTP');
  END IF;

  IF l_choice IN (2,3,23) THEN     -- ALL or ALL PMCS or FIRE SYSTEM

    INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
  	  				     alarm_id,alarm_code,free_text,reporting_source)
	SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
        (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,NULL,alarm_id,alarm_code,NULL, user_id  
	FROM	(SELECT * FROM HIST_READING_ALARM
  WHERE date_time >= p_sdate	AND	date_time <= p_edate)
	WHERE	UPPER(SUBSTR(equip_id,1,2))='AX'
	AND 	UPPER(SUBSTR(equip_id,3,3))='DSF';
  END IF;

  IF l_choice IN (2,3,24) THEN      -- ALL or ALL PMCS or LIGHTING SYSTEM 

    INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
  	  				     alarm_id,alarm_code,free_text,reporting_source)
	SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
        (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,NULL,alarm_id,alarm_code,NULL, user_id  
	FROM	(SELECT * FROM HIST_READING_ALARM
  WHERE date_time >= p_sdate	AND	date_time <= p_edate)
	WHERE	UPPER(SUBSTR(equip_id,1,2))='AX'
	AND 	UPPER(SUBSTR(equip_id,3,3)) IN ('PHO','BSW','BLG');
  END IF;

  IF l_choice IN (2,3,25) THEN    -- ALL or ALL PMCS or POWER CONTROL SYSTEM

    INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
  	  				     alarm_id,alarm_code,free_text,reporting_source)
	SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
        (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,NULL,alarm_id,alarm_code,NULL, user_id   
	FROM	(SELECT * FROM HIST_READING_ALARM
  WHERE date_time >= p_sdate	AND	date_time <= p_edate)
	WHERE	UPPER(SUBSTR(equip_id,1,2))='AX'
	AND 	UPPER(SUBSTR(equip_id,3,3)) IN ('HIV','HIC','HIP','HVB','HVO','HIO','HVF',
			'HVM','HVP','LMI','LMO','UVR','DCP','GEN','ATS','MTS','EPO','UPS','UNB','UMB',
			'UPV','ANN','EPU','BCP');
  END IF;

  IF l_choice IN (2,3,26) THEN    -- ALL or ALL PMCS or DRAINAGE SYSTEM

    INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
  	  				     alarm_id,alarm_code,free_text,reporting_source)
	SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
        (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,NULL,alarm_id,alarm_code,NULL, user_id  
	FROM	(SELECT * FROM HIST_READING_ALARM
  WHERE date_time >= p_sdate	AND	date_time <= p_edate)
	WHERE	UPPER(SUBSTR(equip_id,1,2))='AX'
	AND 	UPPER(SUBSTR(equip_id,3,3)) IN ('TMP','TMS','DWP','CLP','CLS');
  END IF;

  IF l_choice IN (2,3,27) THEN    -- ALL or ALL PMCS or DOOR AND STAIRCASE SYSTEM

    INSERT INTO EMAS_TECH_ALARM_CONFIG( DATA_TYPE,ack_date,start_date,end_date,equip_id,alarm_type,
  	  				     alarm_id,alarm_code,free_text,reporting_source)
	SELECT	2,(case when TO_CHAR(ack_time,'yyyy')='1970' then NULL else ack_time end),date_time,
        (case when TO_CHAR(close_time,'yyyy')='1970' then NULL else close_time end),equip_id,NULL,alarm_id,alarm_code,NULL, user_id  
	FROM	(SELECT * FROM HIST_READING_ALARM
  WHERE date_time >= p_sdate	AND	date_time <= p_edate)
	WHERE	UPPER(SUBSTR(equip_id,1,2))='AX'
	AND 	UPPER(SUBSTR(equip_id,3,3)) IN ('VDO','PDO','STA','PFA','NFA');
  END IF;

-- get locations from particular tables 
for c in (select a.equip_id, b.loc_desc, e.eway_lab, e.loc_type  
from EMAS_TECH_ALARM_CONFIG a, gis_sos_attr b, eway_config e   
where a.equip_id = b.eqt_id and b.eway_code = e.eway_code and UPPER(SUBSTR(a.equip_id,3,3))='SOS' ) loop 
    UPDATE EMAS_TECH_ALARM_CONFIG SET free_text= c.loc_desc, eway_name = c.eway_lab, loc_type = c.loc_type  
    where equip_id = c.equip_id; 
end loop;

--UPDATE EMAS_TECH_ALARM_CONFIG SET free_text=(SELECT a.loc_desc FROM gis_sos_attr WHERE a.eqt_id=EMAS_TECH_ALARM_CONFIG.equip_id) 
--WHERE UPPER(SUBSTR(equip_id,3,3))='SOS';

for c in (select a.equip_id, (case when UPPER(SUBSTR(a.equip_id,3,3))='ASI' then 'AS '||name||' at '||DECODE(UPPER(SUBSTR(b.loc_desc,1,2)),'AS',
SUBSTR(free_text,4),b.loc_desc) else b.loc_desc end) as loc_desc, e.eway_lab, e.loc_type   
from EMAS_TECH_ALARM_CONFIG a, gis_vms_attr b, eway_config e      
where a.equip_id = b.eqt_id and b.eway_code = e.eway_code and UPPER(SUBSTR(a.equip_id,3,3)) IN ('VMS','TTD','TED','ASI','TMD') ) loop 
    UPDATE EMAS_TECH_ALARM_CONFIG SET free_text= c.loc_desc, eway_name = c.eway_lab, loc_type = c.loc_type     
    where equip_id = c.equip_id; 
end loop;

--UPDATE EMAS_TECH_ALARM_CONFIG SET free_text=(SELECT loc_desc FROM gis_vms_attr WHERE eqt_id=EMAS_TECH_ALARM_CONFIG.equip_id) 
--WHERE UPPER(SUBSTR(equip_id,3,3)) IN ('VMS','TTD','TED','ASI','TMD');

for c in (select a.equip_id, b.loc_desc, e.eway_lab, e.loc_type     
from EMAS_TECH_ALARM_CONFIG a, gis_tun_lus_attr b, eway_config e      
where a.equip_id = b.eqt_id and b.eway_code = e.eway_code and UPPER(SUBSTR(equip_id,3,3))='LUS' ) loop 
    UPDATE EMAS_TECH_ALARM_CONFIG SET free_text= c.loc_desc, eway_name = c.eway_lab, loc_type = c.loc_type     
    where equip_id = c.equip_id; 
end loop;

--UPDATE EMAS_TECH_ALARM_CONFIG SET free_text=(SELECT loc_desc FROM gis_tun_lus_attr WHERE eqt_id=EMAS_TECH_ALARM_CONFIG.equip_id) 
--WHERE UPPER(SUBSTR(equip_id,3,3))='LUS';

for c in (select a.equip_id, b.loc_desc, e.eway_lab, e.loc_type    
from EMAS_TECH_ALARM_CONFIG a, gis_fels_traffic_attr b, eway_config e          
where a.equip_id = b.eqt_id and b.eway_code = e.eway_code and UPPER(SUBSTR(equip_id,3,3)) IN ('DET','VTR')  ) loop 
    UPDATE EMAS_TECH_ALARM_CONFIG SET free_text= c.loc_desc, eway_name = c.eway_lab, loc_type = c.loc_type   
    where equip_id = c.equip_id; 
end loop;

--UPDATE EMAS_TECH_ALARM_CONFIG SET free_text=(SELECT loc_desc FROM gis_fels_traffic_attr WHERE eqt_id=EMAS_TECH_ALARM_CONFIG.equip_id)
--WHERE UPPER(SUBSTR(equip_id,3,3)) IN ('DET','VTR');
--UPDATE EMAS_TECH_ALARM_CONFIG SET free_text='Control Room' WHERE UPPER(SUBSTR(equip_id,3,3)) IN ('MAC','MAT');
  
UPDATE EMAS_TECH_ALARM_CONFIG SET free_text='CTE Tunnel', eway_name = 'TUN', loc_type = 1        
where  UPPER(SUBSTR(equip_id,3,3)) IN ('JFA','TSF','ANE','COT','COE','VIS','FPE','AIR','RTP','DSF','PHO',
'BSW','BLG','HIV','HIC','HIP','HVB','HVO','HIO','HVF','HVM','HVP','LMI','LMO','UVR','DCP','GEN','ATS','MTS',
'EPO','UPS','UNB','UMB','UPV','ANN','EPU','BCP','TMP','TMS','DWP','CLP','CLS','VDO','PDO','STA','PFA','NFA')  ; 

---------
UPDATE EMAS_TECH_ALARM_CONFIG SET free_text='Control Room', eway_name = 'Control Room', equip_id='VIDEO' 
WHERE UPPER(SUBSTR(equip_id,3,3))='MAT';

UPDATE EMAS_TECH_ALARM_CONFIG SET free_text='Control Room', eway_name = 'Control Room', 
equip_id= (case when UPPER(equip_id) IN ('CCMAC_WKADM','CCMAC_SDSCCT','CCMAC_SDSCET') then 
DECODE(UPPER(equip_id),'CCMAC_WKADM','Admin. Workstation','CCMAC_SDSCCT','Main Server','CCMAC_SDSCET','Sec. Server') 
else equip_id end)  
WHERE  UPPER(SUBSTR(equip_id,3,3)) = 'MAC';

--UPDATE EMAS_TECH_ALARM_CONFIG SET free_text=(SELECT 'AS '||name||' at '||DECODE(UPPER(SUBSTR(free_text,1,2)),'AS',
--SUBSTR(free_text,4),free_text) FROM gis_vms_attr WHERE eqt_id=EMAS_TECH_ALARM_CONFIG.equip_id)
--WHERE UPPER(SUBSTR(equip_id,3,3))='ASI';

UPDATE EMAS_TECH_ALARM_CONFIG  SET alarm_type=(SELECT alarm_desc
        FROM emas_tech_alarm_desc
        WHERE alarm_code=EMAS_TECH_ALARM_CONFIG.alarm_code
        AND UPPER(eqt_type)=UPPER(SUBSTR(EMAS_TECH_ALARM_CONFIG.EQUIP_ID,3,3)));

END IF;

--UPDATE EMAS_TECH_ALARM_CONFIG SET end_date=NULL WHERE TO_CHAR(end_date,'yyyy')='1970';
--UPDATE EMAS_TECH_ALARM_CONFIG SET ack_date=NULL WHERE TO_CHAR(ack_date,'yyyy')='1970';

--COMMIT;
  -- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_EMAS_TECH_ALARM','SP:EMAS Technical and Reading Alarm','PARAMETERS: EquipID: '||p_equip_id||', Start Date: '||p_sdate||', End Date: '||p_edate||', Expressway: '||p_eway_name||', Category: '||p_category, perfStart, perfTotal);
COMMIT;

EXCEPTION
 WHEN NO_DATA_FOUND THEN
 NULL;
 WHEN OTHERS THEN
  err_num := SQLCODE;
    err_msg := SUBSTR(SQLERRM, 1, 300);

  INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
  VALUES('SP_EMAS_TECH_ALARM','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
  ' Error Message:'||err_msg,SYSDATE);

  COMMIT;

END SP_EMAS_TECH_ALARM;

/
--------------------------------------------------------
--  DDL for Procedure SP_EMAS_TRAFFIC_ALERT
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EMAS_TRAFFIC_ALERT" (p_sdate IN DATE, p_edate IN DATE, p_ds IN VARCHAR2) IS
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
BEGIN

--INSERT INTO TM5_LOG(message) VALUES(p_ds);

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
      
  execute immediate 'truncate TABLE EMAS_TRAFFIC_ALERT';

  IF p_ds = 'EMAS' THEN
  
      INSERT INTO EMAS_TRAFFIC_ALERT(alert_source,date_time,ack_time,alert_code,qualification, alert_desc)
      SELECT 	DECODE(SUBSTR(alert_id,1,3),'SOS','SOS','CLA','CLAID','DET','Traffic'),
          date_time,ack_time,alert_code,qualif,alert_desc
      FROM (SELECT * FROM	HIST_EMAS_TRAFFIC_ALERT
      WHERE	date_time >= P_SDATE AND date_time < P_EDATE);
  
  END IF;
  
  IF p_ds = 'SOS' THEN
  
      INSERT INTO EMAS_TRAFFIC_ALERT(alert_source,date_time,ack_time,alert_code,qualification, alert_desc)
      SELECT 	SUBSTR(alert_id,1,3),date_time,ack_time,alert_code,qualif,alert_desc
      FROM 	(SELECT * FROM HIST_EMAS_TRAFFIC_ALERT
      WHERE	date_time >= P_SDATE AND date_time < P_EDATE)
      WHERE 	alert_id LIKE 'SOS%';
  
  END IF;
    
  IF p_ds = 'CLA' THEN  
  
      INSERT INTO EMAS_TRAFFIC_ALERT(alert_source,date_time,ack_time,alert_code,qualification, alert_desc)
      SELECT 	'CLAID',date_time,ack_time,alert_code,qualif,alert_desc
      FROM 	(SELECT * FROM HIST_EMAS_TRAFFIC_ALERT
      WHERE	date_time >= P_SDATE AND date_time < P_EDATE)
      WHERE 	alert_id LIKE 'CLA%';
  
  END IF;
  
  IF p_ds = 'DET' THEN  

      INSERT INTO EMAS_TRAFFIC_ALERT(alert_source,date_time,ack_time,alert_code,qualification, alert_desc)
      SELECT 	'Traffic',date_time,ack_time,alert_code,qualif,alert_desc
      FROM 	(SELECT * FROM HIST_EMAS_TRAFFIC_ALERT
      WHERE	date_time >= P_SDATE AND date_time < P_EDATE)
      WHERE 	alert_id LIKE 'DET%';
  
  END IF;
  
  IF p_ds = 'IT' THEN  

      INSERT INTO EMAS_TRAFFIC_ALERT(alert_source,date_time,ack_time,alert_code,qualification, alert_desc)
      SELECT 	'AID',date_time,ack_time,'AID',qualif,'AID Alert'
      FROM 	(SELECT * FROM HIST_TRAFFIC_ALERT
      WHERE	date_time >= P_SDATE AND date_time < P_EDATE);
  
  END IF;
  
  IF p_ds = 'GLIDE' THEN  
  
      INSERT INTO EMAS_TRAFFIC_ALERT(alert_source,date_time,ack_time,alert_code,qualification, alert_desc)
      SELECT 	'UCD',date_time,ack_time,'UCD',qualif,'Unusual Congestion'
      FROM 	(SELECT * FROM HIST_GLIDE_TRAFFIC_ALERT
      WHERE	date_time >= P_SDATE AND date_time < P_EDATE);
      
  END IF;

    -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_EMAS_TRAFFIC_ALERT','SP:Expressway Traffic Alert','PARAMETERS: Start Date: '||p_sdate||', End Date: '||p_edate||', Source: '||p_ds, perfStart, perfTotal);
  COMMIT;
    
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EMAS_TRAFFIC_ALERT','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
  
      COMMIT;
      
END SP_EMAS_TRAFFIC_ALERT;

/
--------------------------------------------------------
--  DDL for Procedure SP_EMAS_TRAFFIC_MEASURE_CURVE
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_EMAS_TRAFFIC_MEASURE_CURVE" (p_eway_name IN VARCHAR2, p_equip_id IN CHAR, p_sdate IN DATE,p_edate IN DATE, p_mcode IN VARCHAR2,p_inv NUMBER) IS

mdate  	  		  DATE; 
msdate  	          DATE; 
medate  	          DATE; 
days                      NUMBER;
j	   		  NUMBER;
i                         NUMBER;
hourly_measure	          NUMBER;

start_pos		  NUMBER;
end_pos			  NUMBER;

str_code		  NUMBER;
str_field		  VARCHAR2(10);
str_exec		  VARCHAR(200);

l_time                    NUMBER;
l_cnt                     NUMBER;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

/******************************************************************************
   NAME:       EMAS_TRAFFIC_MEASURE_CURVE
   PURPOSE:    To calculate the desired information.

   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        1/3/2004             1. Created this procedure.
   2.0        8/7/2011             2. Modified this procedure.

   PARAMETERS:
   INPUT:
   OUTPUT:
   CALLED BY:
   CALLS:
   EXAMPLE USE:     EMAS218;
   ASSUMPTIONS:
   LIMITATIONS:
   ALGORITHM:
   NOTES:

   Here is the complete list of automatically available Auto Replace Keywords:
      Sysdate:         1/3/2004
      Date/Time:       1/3/2004 2:32:39 PM
      Date:            1/3/2004
      Time:            2:32:39 PM
      Username:         (set in TOAD Options, Procedure Editor)
      Table Name:      %TableName% (set in the Create New Procedure dialog)

******************************************************************************/
BEGIN
    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
    
  EXECUTE IMMEDIATE 'truncate table emas_data_buffer';
  EXECUTE IMMEDIATE 'truncate table EMAS_TRAFFIC_MEASURE_CURVE';
  --COMMIT;
  
  IF p_eway_name IN('FCT','WVT') THEN 
      INSERT /* +append */ INTO EMAS_DATA_BUFFER  
      SELECT DISTINCT LINK_ID,DATE_TIME,VOLUME,OCCUPANCY,SPEED,HEADWAY,NULL,NULL,FLOW1,FLOW2,FLOW3,FLOW4,FLOW5  
      FROM (SELECT * FROM HIST_ST_TRAFFIC_MEASURE WHERE date_time between p_sdate and p_edate+1) 
      WHERE 	date_time>p_sdate-p_inv/1440   
      AND 	date_time<=p_edate+1 
      AND     lane_id = -99   
      AND		link_id=(SELECT link_id FROM st_equip_mapping WHERE equip_id=p_equip_id); 
    
  ELSIF p_eway_name = 'KPE' THEN 
      INSERT /* +append */ INTO EMAS_DATA_BUFFER  
      SELECT DISTINCT LINK_ID,DATE_TIME,VOL,OCC,SPEED,HEADWAY,NULL,NULL,FLOW1,FLOW2,FLOW3,FLOW4,FLOW5   
      FROM (SELECT * FROM HIST_KPE_TRAFFIC_MEASURE  WHERE date_time between p_sdate and p_edate+1)
      WHERE 	date_time>p_sdate-p_inv/1440   
      AND 	date_time<=p_edate+1 
      AND		link_id=(SELECT link_id FROM kpe_equip_mapping WHERE equip_id=p_equip_id); 
  ELSE 
      INSERT /* +append */ INTO EMAS_DATA_BUFFER
      SELECT DISTINCT LINK_ID,DATE_TIME,VOL,OCC,SPEED,HEADWAY,DELAY,VEH_LENGTH,FLOW1,FLOW2,FLOW3,FLOW4,FLOW5   
      FROM (SELECT * FROM HIST_EMAS_TRAFFIC_MEASURE  WHERE date_time between p_sdate and p_edate+1)  
      WHERE 	date_time>p_sdate-p_inv/1440   
      AND 	date_time<=p_edate+1 
      AND		link_id=(SELECT link_id FROM emas_equip_mapping WHERE equip_id=p_equip_id); 
  END IF;
  
  --COMMIT;
  
  start_pos:=1;
  end_pos:=1;
  
  days:=trunc(p_edate-p_sdate)+1;
  
  l_time:=(1440*days)-p_inv;
  
  WHILE (p_mcode IS NOT NULL AND end_pos>0) LOOP 
  
        IF SUBSTR(p_mcode,end_pos,1)=1 THEN
                str_code:=end_pos;
        ELSE
                str_code:=0;
        END IF;
  
        end_pos:=end_pos+1;
  
        IF end_pos>LENGTH(p_mcode) THEN
                end_pos:=0;
        END IF;
  
        CASE str_code
              WHEN 1  THEN str_field:='vol';
                                       str_exec:='select sum(round(vol/12))';     
              WHEN 2  THEN str_field:='occ';
                                       str_exec:='select round(avg(occ))';
              WHEN 3  THEN str_field:='speed';
                                   str_exec:='select round(avg(speed))';
              WHEN 4  THEN str_field:='headway';
                                       str_exec:='select avg(headway)';
              WHEN 5  THEN str_field:='delay';
                                       str_exec:='select avg(delay)';
              WHEN 6  THEN str_field:='veh_length';
                                       str_exec:='select avg(veh_length)';
              WHEN 7  THEN str_field:='flow1';
                                       str_exec:='select sum(round(flow1/12))';           
              WHEN 8  THEN str_field:='flow2';
                                       str_exec:='select sum(round(flow2/12))';           
              WHEN 9  THEN str_field:='flow3';
                                       str_exec:='select sum(round(flow3/12))';          
              WHEN 10 THEN str_field:='flow4';
                                       str_exec:='select sum(round(flow4/12))';           
              WHEN 11 THEN str_field:='flow5';
                                       str_exec:='select sum(round(flow5/12))';          
              ELSE
                      str_exec:=NULL;
        END CASE;
  
        IF str_exec IS NOT NULL THEN  
            IF p_eway_name IN('FCT','WVT') THEN 
                str_exec:=str_exec||' from emas_data_buffer'||
                 ' where date_time>:1 and date_time<=:2 and '||
                 ' link_id=(SELECT link_id FROM st_equip_mapping WHERE equip_id=:3)';
                 
            ELSIF p_eway_name = 'KPE' THEN 
                str_exec:=str_exec||' from emas_data_buffer'||
                 ' where date_time>:1 and date_time<=:2 and '||
                 ' link_id=(SELECT link_id FROM kpe_equip_mapping WHERE equip_id=:3)';
                 
            ELSE
                str_exec:=str_exec||' from emas_data_buffer'||
                 ' where date_time>:1 and date_time<=:2 and '||
                 ' link_id=(SELECT link_id FROM emas_equip_mapping WHERE equip_id=:3)';          
            
            END IF;
  
                FOR j IN 0 ..l_time/p_inv LOOP
                          mdate := p_sdate+j*p_inv/1440;
                          msdate := mdate-p_inv/1440;                       
                      EXECUTE IMMEDIATE str_exec INTO hourly_measure USING msdate,mdate,p_equip_id;
                      INSERT INTO EMAS_TRAFFIC_MEASURE_CURVE VALUES (mdate,hourly_measure,str_code);             
                END LOOP; --loop for each hour
  
        END IF;
  
  END LOOP; --loop for each measure code
  
  

    -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_EMAS_TRAFFIC_MEASURE_CURVE','SP:EMAS Traffic Measure Curve','PARAMETERS: Expressway: '||p_eway_name||', Equip: '||p_equip_id||', Start Date:'||p_sdate||', End Date: '||p_edate||', MCode'||p_mcode||', Interval: '||p_inv, perfStart, perfTotal);
  COMMIT;

 EXCEPTION
   WHEN NO_DATA_FOUND THEN
   NULL;
   WHEN OTHERS THEN
    err_num := SQLCODE;
      err_msg := SUBSTR(SQLERRM, 1, 300);
  
    INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
    VALUES('SP_EMAS_TRAFFIC_MEASURE_CURVE','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
    ' Error Message:'||err_msg,SYSDATE);

    COMMIT;


END SP_EMAS_TRAFFIC_MEASURE_CURVE;

/
--------------------------------------------------------
--  DDL for Procedure SP_RD_SFTY_ARTRD
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_RD_SFTY_ARTRD" (p_site IN VARCHAR2, p_startrec IN VARCHAR2, p_startdate IN DATE, p_enddate IN DATE) IS

  l_day         DATE;
  err_num 		  NUMBER;
  err_msg			  VARCHAR2(200);
  perfStart       TIMESTAMP;
  perfTotal       TIMESTAMP;
  
BEGIN

      -- Get Start Log Time
    perfStart := LOCALTIMESTAMP;
    
     /* delete old data */
    EXECUTE IMMEDIATE 'truncate table ROAD_SAFETY_BUFFER_ARTRD'; 
    EXECUTE IMMEDIATE 'truncate table ROAD_SAFETY_DATA_ARTRD';  
    EXECUTE IMMEDIATE 'truncate table HIST_DATE_TIME_BUFFER';  


    IF p_startdate IS NULL THEN
        
        INSERT INTO ROAD_SAFETY_BUFFER_ARTRD(getdate, site_id, channel, cl1, cl2, cl3, cl4, cl5, cl6, cl7, cl8, cl9, cl10, cl11, cl12, cl13)
        SELECT 
        CASE 
          WHEN hhmm = '0000' then to_date(SUBSTR(startrec,7)||hhmm,'dd/mm/rrhh24mi')-1/1440
          ELSE to_date(SUBSTR(startrec,7)||hhmm,'dd/mm/rrhh24mi')
        END AS getDateTime, site_id, channel, cl1, cl2, cl3, cl4, cl5, cl6, cl7, cl8, cl9, cl10, cl11, cl12, cl13 
        FROM TM_SURVEY_CLASS 
        WHERE site_id = p_site
        AND SUBSTR(startrec,7) = SUBSTR(p_startrec,7);
        COMMIT;
        
        INSERT INTO ROAD_SAFETY_DATA_ARTRD(getdate, gettime, site_id, channel, mc, light, heavy)
        SELECT DISTINCT getHistDateTime.getDate, 
        DECODE(to_char(getHistDateTime.getTime+60/1440,'hh24mi'),'0000','2400',to_char(getHistDateTime.getTime+60/1440,'hh24mi')) as getTime, 
        p_site /*getFilteredData.site_id*/, getFilteredData.channel, 
        DECODE(getFilteredData.mc,NULL,0,getFilteredData.mc) AS MC, 
        DECODE(getFilteredData.light,NULL,0,getFilteredData.light) AS LIGHT, 
        DECODE(getFilteredData.heavy,NULL,0,getFilteredData.heavy) AS HEAVY
        FROM (
              SELECT trunc(getDate) AS getDate, 
              trunc(getDate,'hh24') + (trunc((to_char(getDate,'mi')-1)/60)*60)/1440 AS getTime,
              site_id, 
              channel,
              SUM(cl1) AS mc, 
              SUM(cl2+cl3) AS light, 
              SUM(CL4+CL5+CL6+CL7+CL8+CL9+CL10+CL11+CL12+CL13) AS heavy 
              FROM ROAD_SAFETY_BUFFER_ARTRD
              WHERE trunc(getDate) = trunc(to_date(SUBSTR(p_startrec,7)||'0000','dd/mm/rrhh24mi'))
              GROUP BY trunc(getDate), trunc(getDate,'hh24') + (trunc((to_char(getDate,'mi')-1)/60)*60)/1440, site_id, channel
            ) getFilteredData
          RIGHT OUTER JOIN (
                            SELECT trunc(date_time) as getDate, trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/60)*60)/1440 as getTime, channel
                            FROM 
                            (
                              SELECT to_date(queryTime.getData||histDateTime.var_time,'dd-MON-rrhh24mi') as date_time, getChannel.channel
                              FROM hist_date_time histDateTime, (SELECT to_char(to_date(substr(p_startrec,7,8),'dd/mm/rr'),'dd-MON-rr') AS getData FROM dual) queryTime, 
                                   (SELECT DISTINCT CHANNEL FROM ROAD_SAFETY_BUFFER_ARTRD) getChannel
                            )
                           )getHistDateTime 
          ON (getFilteredData.getTime = getHistDateTime.getTime AND getFilteredData.getDate = getHistDateTime.getDate AND getFilteredData.channel = getHistDateTime.channel)  
          ORDER BY 2, 3, 4 ASC;
       
    ELSE 

        /* get valid dates into temporary table*/
        l_day:= p_startdate;
          
        LOOP
          BEGIN
        
           IF l_day > p_enddate THEN
              EXIT;
           END IF;
           
           INSERT INTO HIST_DATE_TIME_BUFFER VALUES(l_day);
           
           EXCEPTION
               WHEN NO_DATA_FOUND THEN
                   INSERT INTO HIST_DATE_TIME_BUFFER VALUES(l_day);
           END;
           
           l_day:= l_day+1;
           
        END LOOP;
        COMMIT;
      
        INSERT INTO ROAD_SAFETY_BUFFER_ARTRD(getdate, site_id, channel, cl1, cl2, cl3, cl4, cl5, cl6, cl7, cl8, cl9, cl10, cl11, cl12, cl13)
        SELECT  filterHistDateTime.date_time, filterRawData.site_id, filterHistDateTime.channel, 
        DECODE(filterRawData.cl1,NULL,0,filterRawData.cl1) as cl1, 
        DECODE(filterRawData.cl2,NULL,0,filterRawData.cl2) as cl2, 
        DECODE(filterRawData.cl3,NULL,0,filterRawData.cl3) as cl3, 
        DECODE(filterRawData.cl4,NULL,0,filterRawData.cl4) as cl4, 
        DECODE(filterRawData.cl5,NULL,0,filterRawData.cl5) as cl5, 
        DECODE(filterRawData.cl6,NULL,0,filterRawData.cl6) as cl6, 
        DECODE(filterRawData.cl7,NULL,0,filterRawData.cl7) as cl7, 
        DECODE(filterRawData.cl8,NULL,0,filterRawData.cl8) as cl8, 
        DECODE(filterRawData.cl9,NULL,0,filterRawData.cl9) as cl9, 
        DECODE(filterRawData.cl10,NULL,0,filterRawData.cl10) as cl10, 
        DECODE(filterRawData.cl11,NULL,0,filterRawData.cl11) as cl11,
        DECODE(filterRawData.cl12,NULL,0,filterRawData.cl12) as cl12,
        DECODE(filterRawData.cl13,NULL,0,filterRawData.cl13) as cl13
        FROM 
        (SELECT to_date(SUBSTR(startrec,7)||hhmm,'dd/mm/rrhh24mi') AS getDateTime, site_id, channel, 
                cl1, cl2, cl3, cl4, cl5, cl6, cl7, cl8, cl9, cl10, cl11, cl12, cl13 
                FROM TM_SURVEY_CLASS 
                WHERE trim(site_id) = trim(p_site)
                  AND trunc(TO_DATE(SUBSTR(startrec,7),'dd/mm/rr')) BETWEEN trunc(to_date(p_startdate,'dd/mm/rr')) AND trunc(to_date(p_enddate,'dd/mm/rr')+1)) filterRawData, 
        (SELECT to_date(queryTime.getData||histDateTime.var_time,'dd-MON-rrhh24mi') as date_time, getChannel.channel
                FROM hist_date_time histDateTime, (SELECT to_char(trunc(date_time),'dd-MON-rr') AS getData FROM HIST_DATE_TIME_BUFFER) queryTime, 
                  (SELECT DISTINCT CHANNEL 
                   FROM TM_SURVEY_CLASS
                   WHERE trim(site_id) = trim(p_site)
                    AND trunc(TO_DATE(SUBSTR(startrec,7),'dd/mm/rr')) BETWEEN trunc(to_date(p_startdate,'dd/mm/rr')) AND trunc(to_date(p_enddate,'dd/mm/rr')+1)) getChannel
        ) filterHistDateTime
        WHERE filterRawData.getDateTime(+) = filterHistDateTime.date_time
        AND filterRawData.channel(+) = filterHistDateTime.channel;
        COMMIT;
        
        INSERT INTO ROAD_SAFETY_DATA_ARTRD(getdate, gettime, site_id, channel, mc, light, heavy)
        SELECT DISTINCT getDate, 
        DECODE(to_char(getTime+60/1440,'hh24mi'),'0000','2400',to_char(getTime+60/1440,'hh24mi')) as getTime, 
        p_site, channel, 
        DECODE(mc,NULL,0,mc) AS MC, 
        DECODE(light,NULL,0,light) AS LIGHT, 
        DECODE(heavy,NULL,0,heavy) AS HEAVY
        FROM (
          SELECT trunc(getDate) AS getDate, 
            trunc(getDate,'hh24') + (trunc((to_char(getDate,'mi')-1)/60)*60)/1440 AS getTime,
            site_id, channel,
            SUM(cl1) AS mc, 
            SUM(cl2+cl3) AS light, 
            SUM(CL4+CL5+CL6+CL7+CL8+CL9+CL10+CL11+CL12+CL13) AS heavy 
          FROM ROAD_SAFETY_BUFFER_ARTRD
          WHERE trunc(getDate) IN (SELECT trunc(date_time) FROM HIST_DATE_TIME_BUFFER)
            AND to_date(getDate,'dd-MON-rrhh24mi') > to_date(trunc(p_startdate)||'0000','dd-MON-rrhh24mi')
            AND to_date(getDate,'dd-MON-rrhh24mi') <= to_date(trunc(p_enddate+1)||'0000','dd-MON-rrhh24mi')
          GROUP BY trunc(getDate), trunc(getDate,'hh24') + (trunc((to_char(getDate,'mi')-1)/60)*60)/1440, site_id, channel)
        ORDER BY 2, 3, 4 ASC;
        
    END IF;
  
      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_RD_SFTY_ARTRD','SP: Road Safety Arterial Detector','PARAMETERS: Site: '||p_site||', Start Rec: '||p_startrec||', Start Date: '||p_startdate||', End Date:'||p_enddate, perfStart, perfTotal);
    COMMIT;
    
    EXCEPTION
    WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_RD_SFTY_ARTRD','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
      
      COMMIT;
      
END SP_RD_SFTY_ARTRD;

/
--------------------------------------------------------
--  DDL for Procedure SP_RD_SFTY_EA
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_RD_SFTY_EA" 
( p_equip_id IN VARCHAR2, p_sdate IN DATE, p_edate IN DATE, p_inv IN NUMBER, 
              p_fhr IN VARCHAR2, p_fmi IN VARCHAR2, p_thr IN VARCHAR2, p_tmi IN VARCHAR2) IS
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
l_day           DATE;
l_e_date        DATE;
l_f_hr          VARCHAR2(2);
l_f_mi          VARCHAR2(2);
l_t_hr          VARCHAR2(2);
l_t_mi          VARCHAR2(2);
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
BEGIN

  -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
    
      EXECUTE IMMEDIATE 'truncate table ROAD_SAFETY_DATA_EA';
      EXECUTE IMMEDIATE 'truncate table ROAD_SAFETY_BUFFER_EA';
      EXECUTE IMMEDIATE 'truncate table HIST_DATE_TIME_BUFFER';
        
      l_day:= p_sdate;
      
--      IF p_thr = 24 then
--        l_e_date := p_edate + 1;
--        l_t_hr := '00';
--      ELSE
--        l_e_date := p_edate;
--        l_t_hr := p_thr;
--      END IF;
      l_e_date := p_edate + 1;
      
      IF p_thr = 24 then
        l_t_hr := '00';
      ELSE
        l_t_hr := p_thr;
      END IF;
        
      LOOP
        BEGIN
    
         IF l_day > l_e_date THEN
            EXIT;
         END IF;
         
         INSERT INTO HIST_DATE_TIME_BUFFER VALUES(l_day);
         
         EXCEPTION
             WHEN NO_DATA_FOUND THEN
                 INSERT INTO HIST_DATE_TIME_BUFFER VALUES(l_day);
         END;
         
         l_day:= l_day+1;
         
      END LOOP;
      COMMIT;
      
      INSERT INTO ROAD_SAFETY_BUFFER_EA(LANE_ID, DATE_TIME, FLOW1, FLOW2, FLOW3, FLOW4, FLOW5, TOT_VOL, OCC, SPEED, HEADWAY)
      SELECT lane_id,
        CASE
          WHEN to_char(date_time,'hh24mi') = '0000' THEN date_time-1/1440
          ELSE date_time
        END AS date_time,
      class1 AS fl1, class2 AS fl2, class3 AS fl3, class4 AS fl4, class5 AS fl5, (class1+class2+class3+class4+class5)total_vol, 
      occ, speed, headway
      FROM (SELECT * FROM hist_eac_traffic_measure where date_time >= (select min(date_time) from HIST_DATE_TIME_BUFFER) and date_time <= (select max(date_time) from HIST_DATE_TIME_BUFFER))
--      WHERE to_date(date_time,'dd-MON-rr') >= to_date(p_sdate,'dd-MON-rr')
--      AND to_date(date_time,'dd-MON-rr') <= to_date(l_e_date,'dd-MON-rr')
--      AND to_char(date_time,'hh24mi') >= to_char(to_date(p_sdate||p_fhr||p_fmi,'dd-MON-rrhh24mi'),'hh24mi')
--      AND to_char(date_time,'hh24mi') <= to_char(to_date(l_e_date||l_t_hr||p_tmi,'dd-MON-rrhh24mi'),'hh24mi')
      WHERE trim(equip_id) = trim(p_equip_id)
      AND (lane_id <> 0 and lane_type <> 9)
      AND MEASURE_TYPE = 2;
      COMMIT;
  
      INSERT INTO ROAD_SAFETY_DATA_EA(START_TIME,FLOW1,FLOW2,FLOW3,FLOW4,FLOW5,TOT_VOL,AVG_SPEED,AVG_OCC,AVG_HEADWAY,LANE) 
      SELECT DISTINCT 
      CASE 
        WHEN to_char(Buffered_Date_Time.getTime + p_inv/1440, 'hh24mi') = '0000'  THEN to_char(Buffered_Date_Time.getTime,'dd-MON-rr')||' 24:00'
        ELSE to_char(Buffered_Date_Time.getTime,'dd-MON-rr')||' '||to_char(Buffered_Date_Time.getTime + p_inv/1440, 'hh24:mi')
      END AS getTime,
      DECODE(Motorcycle,NULL,0,Motorcycle) AS Motorcycle, 
      DECODE(CarTaxi,NULL,0,CarTaxi) AS CarTaxi,
      DECODE(LVP,NULL,0,LVP) AS LVP,
      DECODE(BusHGV,NULL,0,BusHGV) AS BusHGV,
      DECODE(VeryHGV,NULL,0,VeryHGV) AS VeryHGV,
      DECODE(TotVol,NULL,0,TotVol) AS TotVol,
      DECODE(AvgSpeed,NULL,0,AvgSpeed) AS AvgSpeed,
      DECODE(AvgOccu,NULL,0,AvgOccu) AS AvgOccu,
      DECODE(AvgHeadway,NULL,0,AvgHeadway) AS AvgHeadway, 
      Buffered_Date_Time.lane
      FROM
      ( /* GET THE DATA FROM HIST_EAC_TRAFFIC_MEASURE */
          SELECT lane_id, trunc(date_time) as getDate, trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/p_inv)*p_inv)/1440 as getTime,
            sum(round(flow1)) Motorcycle, sum(round(flow2)) CarTaxi, sum(round(flow3)) LVP, sum(round(flow4)) BusHGV, sum(round(flow5)) VeryHGV,
            sum(round(tot_vol)) TotVol, round(avg(occ),2) AvgOccu, round(avg(speed),2) AvgSpeed, round(avg(headway),2) AvgHeadway 
          FROM ROAD_SAFETY_BUFFER_EA
          WHERE date_time >= (select min(date_time) from HIST_DATE_TIME_BUFFER)--to_char(date_time, 'dd-MON-rr') >= p_sdate 
            AND date_time <= (select max(date_time) from HIST_DATE_TIME_BUFFER)--to_char(date_time, 'dd-MON-rr') <= l_e_date
          GROUP BY lane_id, trunc(date_time), trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/p_inv)*p_inv)/1440
          ORDER BY 1, 2, 3 ASC
      ) Formulated_Data
      RIGHT OUTER JOIN
      ( /* GET THE DATE AND TIME FOR FILLING THE GAPS */
        SELECT distinct trunc(getTiming.date_time) AS getDate, trunc(getTiming.date_time,'hh24') + (trunc((to_char(getTiming.date_time,'mi')-1)/p_inv)*p_inv)/1440 AS getTime, getTiming.LANE_ID as lane
        FROM 
          (
            SELECT to_date(b.getData||a.var_time,'dd-MON-rrhh24mi') AS date_time, getLane.LANE_ID as LANE_ID
            FROM hist_date_time a, (SELECT to_char(date_time,'dd-MON-rr') AS getData FROM HIST_DATE_TIME_BUFFER) b, (SELECT DISTINCT LANE_ID FROM ROAD_SAFETY_BUFFER_EA ORDER BY 1 ASC) getLane
            WHERE trunc(to_date(b.getData||a.var_time,'dd-MON-rrhh24mi')) >= trunc(to_date(p_sdate||p_fhr||p_fmi,'dd-MON-rrhh24mi'))
            AND trunc(to_date(b.getData||a.var_time,'dd-MON-rrhh24mi')) < trunc(to_date(l_e_date||l_t_hr||p_tmi,'dd-MON-rrhh24mi'))
--            AND to_char(to_date(b.getData||a.var_time,'dd-MON-rrhh24mi'),'hh24mi') >= to_char(to_date(p_sdate||p_fhr||p_fmi,'dd-MON-rrhh24mi'),'hh24mi')
--            AND to_char(to_date(b.getData||a.var_time,'dd-MON-rrhh24mi'),'hh24mi') <= to_char(to_date(l_e_date||l_t_hr||p_tmi,'dd-MON-rrhh24mi'),'hh24mi')
          ) getTiming          
        ORDER BY 1, 2, 3 ASC
      ) Buffered_Date_Time
      ON (Formulated_Data.getTime = Buffered_Date_Time.getTime AND Formulated_Data.getDate = Buffered_Date_Time.getDate AND Formulated_Data.lane_id=Buffered_Date_Time.lane)
      ORDER BY 1 ASC;
          
      COMMIT;
  
  -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. To be removed
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_RD_SFTY_EA','SP:Road Safety EA Counting Station','PARAMETERS: Equip: '||p_equip_id||', Start Date:'||p_sdate||', End Date: '||p_edate||', Interval: '||p_inv||', Start Time:'||p_fhr||p_fmi||', End Time:'||p_thr||p_tmi, perfStart, perfTotal);
    COMMIT;
      
  	EXCEPTION
    WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_RD_SFTY_EA','SP:Road Safety EA Counting Station',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
       
END SP_RD_SFTY_EA;

/
--------------------------------------------------------
--  DDL for Procedure SP_RD_SFTY_EXWAY
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_RD_SFTY_EXWAY" ( p_sroad_id IN VARCHAR2 , p_det_id IN VARCHAR2 , p_sdate IN DATE , p_edate IN DATE ) IS

  l_day           DATE;
  err_num 		    NUMBER;
  err_msg 		    VARCHAR2(300);
  perfStart       TIMESTAMP;
  perfTotal       TIMESTAMP;
  
BEGIN

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
    
  EXECUTE IMMEDIATE 'truncate table ROAD_SAFETY_DATA';
  EXECUTE IMMEDIATE 'truncate table HIST_DATE_TIME_BUFFER';
  COMMIT;  
  
  l_day:= p_sdate;
  
  LOOP
    BEGIN

     IF l_day > p_edate THEN
        EXIT;
     END IF;
     
     INSERT INTO HIST_DATE_TIME_BUFFER VALUES(l_day);
     
     EXCEPTION
         WHEN NO_DATA_FOUND THEN
             INSERT INTO HIST_DATE_TIME_BUFFER VALUES(l_day);
     END;
     
     l_day:= l_day+1;
     
  END LOOP;
  COMMIT;
    

    IF p_sroad_id = 'WVT' OR p_sroad_id = 'FCT' THEN
         
        INSERT INTO ROAD_SAFETY_DATA(DATE_VAL, TIME_VAL, FLOW1, FLOW2, FLOW3, TOT_VOL)
        SELECT DISTINCT Buffered_Date_Time.getDate, 
        CASE 
          WHEN to_char(Buffered_Date_Time.getTime + 60/1440, 'hh24mi') = '0000'  THEN '2400'
          ELSE to_char(Buffered_Date_Time.getTime + 60/1440, 'hh24mi')
        END AS getTime,
        DECODE(Formulated_Data.count1,NULL,0,Formulated_Data.count1) AS MC, 
        DECODE(Formulated_Data.count2,NULL,0,Formulated_Data.count2) AS LIGHT, 
        DECODE(Formulated_Data.count3,NULL,0,Formulated_Data.count3) AS HEAVY,
        DECODE(Formulated_Data.count1+Formulated_Data.count2+Formulated_Data.count3,NULL,0,Formulated_Data.count1+Formulated_Data.count2+Formulated_Data.count3) AS TOTAL
        FROM
        ( /* GET THE DATA FROM HIST_ST_TRAFFIC_MEASURE */
          SELECT trunc(date_time) as getDate, trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/60)*60)/1440 as getTime,
          --sum(fl1)*60 AS count1, sum(fl2)*60 AS count2, sum(fl3)*60 AS count3
          round(avg(fl1)) AS count1, round(avg(fl2)) AS count2, round(avg(fl3)) AS count3
          FROM 
          ( SELECT 
            CASE
              WHEN to_char(date_time,'hh24mi') = '0000' THEN date_time-5/1440
              ELSE date_time
            END AS date_time,
            --(flow1/60) AS fl1, ((flow2/60)+(flow3/60)) AS fl2, ((flow4/60)+(flow5/60)) AS fl3
            (flow1) AS fl1, ((flow2)+(flow3)) AS fl2, ((flow4)+(flow5)) AS fl3
            FROM (SELECT * FROM hist_st_traffic_measure
            WHERE date_time BETWEEN p_sdate AND p_edate+1)
            WHERE link_id = ( SELECT link_id 
                            FROM ST_EQUIP_MAPPING 
                            WHERE equip_id = p_det_id)
            AND lane_id = -99
            AND interval = 5
          ) filtered_tm  
          WHERE to_char(date_time, 'dd-MON-rr') >= p_sdate 
            AND to_char(date_time, 'dd-MON-rr') <= p_edate
          GROUP BY trunc(date_time), trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/60)*60)/1440
          ORDER BY 1, 2 ASC
        ) Formulated_Data
        RIGHT OUTER JOIN
        ( /* GET THE DATE AND TIME FOR FILLING THE GAPS */
          SELECT trunc(date_time) AS getDate, trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/60)*60)/1440 AS getTime
          FROM 
            (
              SELECT to_date(b.getData||a.var_time,'dd-MON-rrhh24mi') AS date_time
              FROM hist_date_time a, (SELECT to_char(date_time,'dd-MON-rr') AS getData FROM HIST_DATE_TIME_BUFFER) b
            )
        ) Buffered_Date_Time
        ON (Formulated_Data.getTime = Buffered_Date_Time.getTime AND Formulated_Data.getDate = Buffered_Date_Time.getDate)
        ORDER BY 1 ASC;
            
        COMMIT;
        
    ELSIF p_sroad_id = 'KPE' THEN
    
        INSERT INTO ROAD_SAFETY_DATA(DATE_VAL, TIME_VAL, FLOW1, FLOW2, FLOW3, TOT_VOL)
        SELECT DISTINCT Buffered_Date_Time.getDate, 
        CASE 
          WHEN to_char(Buffered_Date_Time.getTime + 60/1440, 'hh24mi') = '0000'  THEN '2400'
          ELSE to_char(Buffered_Date_Time.getTime + 60/1440, 'hh24mi')
        END AS getTime,
        DECODE(Formulated_Data.count1,NULL,0,Formulated_Data.count1) AS MC, 
        DECODE(Formulated_Data.count2,NULL,0,Formulated_Data.count2) AS LIGHT, 
        DECODE(Formulated_Data.count3,NULL,0,Formulated_Data.count3) AS HEAVY,
        DECODE(Formulated_Data.count1+Formulated_Data.count2+Formulated_Data.count3,NULL,0,Formulated_Data.count1+Formulated_Data.count2+Formulated_Data.count3) AS TOTAL
        FROM
        ( /* GET THE DATA FROM HIST_KPE_TRAFFIC_MEASURE */
          SELECT trunc(date_time) as getDate, trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/60)*60)/1440 as getTime,
          --sum(fl1)*60 AS count1, sum(fl2)*60 AS count2, sum(fl3)*60 AS count3
          round(avg(fl1)) AS count1, round(avg(fl2)) AS count2, round(avg(fl3)) AS count3
          FROM 
          ( SELECT 
            CASE
              WHEN to_char(date_time,'hh24mi') = '0000' THEN date_time-5/1440
              ELSE date_time
            END AS date_time,
            --(flow1/60) AS fl1, ((flow2/60)+(flow3/60)) AS fl2, ((flow4/60)+(flow5/60)) AS fl3
            (flow1) AS fl1, ((flow2)+(flow3)) AS fl2, ((flow4)+(flow5)) AS fl3
            FROM (SELECT * FROM HIST_KPE_TRAFFIC_MEASURE
            WHERE date_time BETWEEN p_sdate AND p_edate+1)
            WHERE link_id = ( SELECT link_id 
                            FROM KPE_EQUIP_MAPPING 
                            WHERE equip_id = p_det_id)
          ) filtered_tm  
          WHERE to_char(date_time, 'dd-MON-rr') >= p_sdate 
            AND to_char(date_time, 'dd-MON-rr') <= p_edate
          GROUP BY trunc(date_time), trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/60)*60)/1440
          ORDER BY 1, 2 ASC
        ) Formulated_Data
        RIGHT OUTER JOIN
        ( /* GET THE DATE AND TIME FOR FILLING THE GAPS */
          SELECT trunc(date_time) AS getDate, trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/60)*60)/1440 AS getTime
          FROM 
            (
              SELECT to_date(b.getData||a.var_time,'dd-MON-rrhh24mi') AS date_time
              FROM hist_date_time a, (SELECT to_char(date_time,'dd-MON-rr') AS getData FROM HIST_DATE_TIME_BUFFER) b
            )
        ) Buffered_Date_Time
        ON (Formulated_Data.getTime = Buffered_Date_Time.getTime AND Formulated_Data.getDate = Buffered_Date_Time.getDate)
        ORDER BY 1 ASC;
    
        COMMIT;
        
    ELSE
    
      INSERT INTO ROAD_SAFETY_DATA(DATE_VAL, TIME_VAL, FLOW1, FLOW2, FLOW3, TOT_VOL)
        SELECT DISTINCT Buffered_Date_Time.getDate, 
        CASE 
          WHEN to_char(Buffered_Date_Time.getTime + 60/1440, 'hh24mi') = '0000'  THEN '2400'
          ELSE to_char(Buffered_Date_Time.getTime + 60/1440, 'hh24mi')
        END AS getTime,
        DECODE(Formulated_Data.count1,NULL,0,Formulated_Data.count1) AS MC, 
        DECODE(Formulated_Data.count2,NULL,0,Formulated_Data.count2) AS LIGHT, 
        DECODE(Formulated_Data.count3,NULL,0,Formulated_Data.count3) AS HEAVY,
        DECODE(Formulated_Data.count1+Formulated_Data.count2+Formulated_Data.count3,NULL,0,Formulated_Data.count1+Formulated_Data.count2+Formulated_Data.count3) AS TOTAL
        FROM
        ( /* GET THE DATA FROM HIST_EMAS_TRAFFIC_MEASURE */
          SELECT trunc(date_time) as getDate, trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/60)*60)/1440 as getTime,
          --sum(fl1)*60 AS count1, sum(fl2)*60 AS count2, sum(fl3)*60 AS count3
          round(avg(fl1)) AS count1, round(avg(fl2)) AS count2, round(avg(fl3)) AS count3
          FROM 
          ( SELECT 
            CASE
              WHEN to_char(date_time,'hh24mi') = '0000' THEN date_time-5/1440
              ELSE date_time
            END AS date_time,
            --(flow1/60) AS fl1, ((flow2/60)+(flow3/60)) AS fl2, ((flow4/60)+(flow5/60)) AS fl3
            (flow1) AS fl1, ((flow2)+(flow3)) AS fl2, ((flow4)+(flow5)) AS fl3
            FROM (SELECT * FROM HIST_EMAS_TRAFFIC_MEASURE
            WHERE date_time BETWEEN p_sdate AND p_edate+1)
            WHERE link_id = ( SELECT link_id 
                            FROM EMAS_EQUIP_MAPPING 
                            WHERE equip_id = p_det_id)
          ) filtered_tm  
          WHERE to_char(date_time, 'dd-MON-rr') >= p_sdate 
            AND to_char(date_time, 'dd-MON-rr') <= p_edate
          GROUP BY trunc(date_time), trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/60)*60)/1440
          ORDER BY 1, 2 ASC
        ) Formulated_Data
        RIGHT OUTER JOIN
        ( /* GET THE DATE AND TIME FOR FILLING THE GAPS */
          SELECT trunc(date_time) AS getDate, trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/60)*60)/1440 AS getTime
          FROM 
            (
              SELECT to_date(b.getData||a.var_time,'dd-MON-rrhh24mi') AS date_time
              FROM hist_date_time a, (SELECT to_char(date_time,'dd-MON-rr') AS getData FROM HIST_DATE_TIME_BUFFER) b
            )
        ) Buffered_Date_Time
        ON (Formulated_Data.getTime = Buffered_Date_Time.getTime AND Formulated_Data.getDate = Buffered_Date_Time.getDate)
        ORDER BY 1 ASC;
      
        COMMIT;
        
    END IF;
    
      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_RD_SFTY_EXWAY','SP: Road Safety Exway Counting Station','PARAMETERS: Road ID: '||p_sroad_id||', Detector ID: '||p_det_id||', Start Date: '||p_sdate||', End Date: '||p_edate, perfStart, perfTotal);
    COMMIT;
    
    EXCEPTION
    WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_RD_SFTY_EXWAY','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);

      COMMIT;
END SP_RD_SFTY_EXWAY;

/
--------------------------------------------------------
--  DDL for Procedure SP_RD_SFTY_RD_DET
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_RD_SFTY_RD_DET" (p_site_id IN NUMBER, p_sdate IN DATE) IS

  err_num 		    NUMBER;
  err_msg			    VARCHAR2(200);
  perfStart       TIMESTAMP;
  perfTotal       TIMESTAMP;
  
BEGIN

    -- Get Start Log Time
    perfStart := LOCALTIMESTAMP;

     /* delete old data */
    EXECUTE IMMEDIATE 'truncate table ROAD_SAFETY_DATA_DETECTOR'; 
    EXECUTE IMMEDIATE 'truncate table ROAD_SAFETY_BUFFER_DETECTOR'; 
    EXECUTE IMMEDIATE 'truncate table ROAD_SAFETY_BUFFER_HIST_TIME'; 
    
    -- Query data for buffer
    INSERT INTO ROAD_SAFETY_BUFFER_DETECTOR(GETDATE, DET_ID, VOL)
    SELECT trunc(DATE_TIME,'hh24') + (trunc((to_char(DATE_TIME,'mi')-1)/15)*15)/1440 AS getTime, DET_ID, sum(VOL) AS Vol
    FROM   (SELECT * FROM   HIST_GLIDE_DET_DATA  WHERE SITE_ID = p_site_id)
      WHERE DATE_TIME between p_sdate and p_sdate+1
--      AND trunc(DATE_TIME+1) <= to_date(p_sdate+1,'dd-MON-rr')
--      AND to_date(DATE_TIME,'dd-MON-rrhh24mi') > to_date(p_sdate||'0000','dd-MON-rrhh24mi')
--      AND to_date(DATE_TIME+1,'dd-MON-rrhh24mi') <= to_date(p_sdate||'0000','dd-MON-rrhh24mi')+1
      AND VOL NOT IN (2046,2047)
    GROUP BY trunc(DATE_TIME,'hh24') + (trunc((to_char(DATE_TIME,'mi')-1)/15)*15)/1440, DET_ID
    ORDER BY 1, 2 ASC;
    COMMIT;

    -- Merge Detector ID with Historical Date and Time
    FOR getID IN (SELECT DISTINCT DET_ID FROM ROAD_SAFETY_BUFFER_DETECTOR) LOOP   
      BEGIN
        INSERT INTO ROAD_SAFETY_BUFFER_HIST_TIME(getdate, det_id)
        SELECT trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/15)*15)/1440, det_id
        FROM (
          SELECT getTime.date_time AS date_time, getDetectorID.det_id AS det_id
          FROM (SELECT to_date(p_sdate||histDateTime.var_time,'dd-MON-rrhh24mi') AS date_time 
                FROM hist_date_time histDateTime)getTime,  
               (SELECT DISTINCT getID.DET_ID AS DET_ID FROM DUAL) getDetectorID 
          ORDER BY 1, 2 ASC )  
        GROUP BY trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/15)*15)/1440, det_id;
        COMMIT;
      END;
    END LOOP; 
    
    -- Finalizing Data
    INSERT INTO ROAD_SAFETY_DATA_DETECTOR(DET_ID, VOL, DATE_TIME)
    SELECT rightTable.det_id AS idDetector, decode(leftTable.vol,NULL,0,leftTable.vol) AS totVol, rightTable.getDate AS getDateTime 
    FROM ROAD_SAFETY_BUFFER_DETECTOR leftTable, ROAD_SAFETY_BUFFER_HIST_TIME rightTable
    WHERE leftTable.det_id(+) = rightTable.DET_ID
    AND leftTable.getdate(+) = rightTable.getdate
    ORDER BY 3, 1 ASC;
    COMMIT;
    
    -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_RD_SFTY_RD_DET','SP: Road Detector Count','PARAMETERS: SITE: '||p_site_id||', Date:'||p_sdate, perfStart, perfTotal);
    COMMIT;
    
    EXCEPTION
    WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
    INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
    VALUES('SP_RD_SFTY_RD_DET','Road Detector Count',' Err Number:'||TO_CHAR(err_num)||
    ' Error Message:'||err_msg,SYSDATE);
  
END SP_RD_SFTY_RD_DET;

/
--------------------------------------------------------
--  DDL for Procedure SP_STM_EMAS_ACC_BKDW_MONTHLY
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_STM_EMAS_ACC_BKDW_MONTHLY" (st_date in date, end_date in date) IS 

l_yyyymm CHAR(6);
ir_id_row number; 
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
--st_date DATE;end_date DATE;
/*
used for report: All Accident and Breakdown Details for Expressway
*/

BEGIN

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
    
-- Get last month -- SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'yyyymm') INTO l_yyyymm FROM dual; --l_yyyymm := '200408';   --TO_CHAR(date_time,'YYYYMM') = p_mon   --st_date := TO_DATE(p_mon,'YYYYMM');end_date := ADD_MONTHS(st_date,1);

    DELETE FROM STM_EMAS_ACC_BKDW_MONTHLY WHERE date_time >= st_date and date_time < end_date + 1;  
    COMMIT;

 --for all the expressway and directions
 --FOR c1 IN (SELECT a.eway_name,a.dir_id FROM IR_DIR a join eway_config b on a.eway_name = b.eway_lab and b.loc_type in (0,1)) LOOP 
    
 --for accident 
    FOR c2 IN (SELECT a.start_time,a.ir_id,(a.els_id1||','||a.els_id2) els_id,a.dn_point,a.source,a.comments remarks,c.acc_type_desc, a.dir, a.road_name  --, 
    --(case when a.road_name in('FCT','WVI','WSV','TUN','MCE') or (a.road_name = 'KPE' and a.loc_type = 1) then 1 else 0 end) as loc_type  
	FROM HIST_IR a,HIST_IR_ACC b,IR_ACCIDENT_TYPE c    
        WHERE a.ir_id=b.ir_id AND b.acc_type=c.acc_type_id    
        AND a.start_time>=st_date AND a.start_time<end_date + 1 AND a.TYPE=0 
        AND a.road_name in (SELECT distinct eway_lab FROM EWAY_CONFIG where loc_type in (0,1))    
        ) LOOP 
        ir_id_row := 0;
	 --dbms_output.put_line('id:'||c2.ir_id);
	 FOR c3 IN (SELECT notify_date,arri_date,depart_date,towed_veh_cat,towing_type,towing_veh_no,towing_company,towed_veh_no
	 FROM HIST_TOW WHERE ir_id=c2.ir_id) LOOP  
                ir_id_row := ir_id_row + 1; 
	 --dbms_output.put_line('towing type:'||c3.towing_type);
		IF (c3.towing_type=2) THEN--OTC/OTM
		 INSERT INTO STM_EMAS_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,otc_arrived_time,otc_cleared_time,veh_no,company_name,remarks,source,towed_veh_no,IR_ID_SEQ,LOC_TYPE)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,c2.acc_type_desc,2,c3.notify_date,c3.arri_date,c3.depart_date,c3.towing_veh_no,c3.towing_company,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,null);
		ELSE
		 INSERT INTO STM_EMAS_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,tc_arrived_time,tc_cleared_time,remarks,source,towed_veh_no,IR_ID_SEQ,LOC_TYPE)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,c2.acc_type_desc,c3.towing_type,c3.notify_date,c3.arri_date,c3.depart_date,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,null);
		END IF;
	 END LOOP;
    END LOOP;
    COMMIT;

	--for breakdown
    FOR c2 IN (SELECT a.start_time,a.ir_id,(a.els_id1||','||a.els_id2) els_id,a.dn_point,a.source,a.comments remarks,c.breakdown_type_desc, a.dir, a.road_name    --, 
    --(case when a.road_name in('FCT','WVI','WSV','TUN','MCE') or (a.road_name = 'KPE' and a.loc_type = 1) then 1 else 0 end) as loc_type  
	FROM HIST_IR a,HIST_IR_BREAKDOWN b,IR_BREAKDOWN_TYPE c    
        WHERE a.ir_id=b.ir_id AND b.breakdown_type=c.breakdown_type_id              
        AND a.start_time>=st_date AND a.start_time<end_date + 1 AND a.TYPE=3  
        AND a.road_name in (SELECT distinct eway_lab FROM EWAY_CONFIG where loc_type in (0,1)) ) LOOP 
         
        ir_id_row := 0;
	 FOR c3 IN (SELECT notify_date,arri_date,depart_date,towed_veh_cat,towing_type,towing_veh_no,towing_company,towed_veh_no
	 FROM HIST_TOW WHERE ir_id=c2.ir_id) LOOP 
                ir_id_row := ir_id_row + 1; 
                IF (c3.towing_type=2) THEN--OTC/OTM
		 INSERT INTO STM_EMAS_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,otc_arrived_time,otc_cleared_time,veh_no,company_name,remarks,source,towed_veh_no,IR_ID_SEQ,LOC_TYPE)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,c2.breakdown_type_desc,2,c3.notify_date,c3.arri_date,c3.depart_date,c3.towing_veh_no,c3.towing_company,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,null);
		ELSE
		 INSERT INTO STM_EMAS_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,tc_arrived_time,tc_cleared_time,remarks,source,towed_veh_no,IR_ID_SEQ,LOC_TYPE)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,c2.breakdown_type_desc,c3.towing_type,c3.notify_date,c3.arri_date,c3.depart_date,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,null);
		END IF;
	 END LOOP;
    END LOOP;
    COMMIT;
    
 	--for each emas arterial and direction and Unattended
    FOR c2 IN (SELECT a.start_time,a.ir_id,(a.els_id1||','||a.els_id2) els_id,a.dn_point,a.source,a.comments remarks, a.dir, a.road_name    --, 
    --(case when a.road_name in('FCT','WVI','WSV','TUN','MCE') or (a.road_name = 'KPE' and a.loc_type = 1) then 1 else 0 end) as loc_type  
	FROM HIST_IR a     
        WHERE  a.start_time>=st_date AND a.start_time<end_date + 1 AND a.TYPE=14  
        AND a.road_name in (SELECT distinct eway_lab FROM EWAY_CONFIG where loc_type in (0,1))) LOOP 
        ir_id_row := 0;
	 FOR c3 IN (SELECT notify_date,arri_date,depart_date,towed_veh_cat,towing_type,towing_veh_no,towing_company,towed_veh_no  
	 FROM HIST_TOW WHERE ir_id=c2.ir_id) LOOP  
                ir_id_row := ir_id_row + 1;  
                IF (c3.towing_type=2) THEN--OTC/OTM
		 INSERT INTO STM_EMAS_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,otc_arrived_time,otc_cleared_time,veh_no,company_name,remarks,source,towed_veh_no,IR_ID_SEQ,LOC_TYPE)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,'Unattended',2,c3.notify_date,c3.arri_date,c3.depart_date,c3.towing_veh_no,c3.towing_company,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,null);
		ELSE
		 INSERT INTO STM_EMAS_ACC_BKDW_MONTHLY(date_time,eway_name,ir_id,els_id,veh_cat,ch,dir,cause,action,tc_called_time,tc_arrived_time,tc_cleared_time,remarks,source,towed_veh_no,IR_ID_SEQ,LOC_TYPE)
		 VALUES (c2.start_time,c2.road_name,c2.ir_id,c2.els_id,c3.towed_veh_cat,c2.dn_point,c2.dir,'Unattended',c3.towing_type,c3.notify_date,c3.arri_date,c3.depart_date,c2.remarks,c2.source,c3.towed_veh_no,ir_id_row,null);
		END IF;
	 END LOOP;
    END LOOP;
    COMMIT;
 --END LOOP;

 --UPDATE STM_EMAS_ACC_BKDW_MONTHLY a
 --SET a.ir_id = NULL,a.els_id=NULL--,a.ch=NULL--,a.dir=NULL
 --WHERE a.ROWID > ANY(SELECT b.ROWID FROM EA_ACC_BKDW_MONTHLY b WHERE a.ir_id = b.ir_id);
 --COMMIT;
    
      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_STM_EMAS_ACC_BKDW_Monthly','SP:Expressway Accident and Breakdown Details','PARAMETERS: Start Date: '||st_date||', End Date: '||end_date, perfStart, perfTotal);
    COMMIT;
    
EXCEPTION
 WHEN NO_DATA_FOUND THEN
 NULL;
 WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_STM_EMAS_ACC_BKDW_Monthly','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);

      COMMIT;

END SP_STM_EMAS_ACC_BKDW_Monthly;

/
--------------------------------------------------------
--  DDL for Procedure SP_STM_EMAS_DAILY_VOL
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_STM_EMAS_DAILY_VOL" (p_eway_name IN VARCHAR2, p_equip_id1 IN VARCHAR2, p_equip_id2 IN VARCHAR2,p_sd IN DATE, p_ed IN DATE,p_vol1 OUT NUMBER,p_vol2 OUT NUMBER) IS
/******************************************************************************
   NAME:         	sp_emas_daily_vol
   PURPOSE:    	  To calculate the daily volume for the specified camera id and period.
   parameter:
   p_link_id: 	 	  	  calculate the traffic volume for the link_id
   p_sd:	    		   start date of the caculation period
   p_ed:	    		   end date of the caculation period
   p_vol1:				   return volume of the calculation period for east/north bound
   p_vol2:				   return volume of the calculation period for west/south bound

   calculation days:	from p_sd to p_ed, exclude public holiday

   Result in temp table:
   VISIONS:
   Ver        Date        			 Author           		 	 Description
   ---------  ------------ 		   ---------------  	 ------------------------------------

******************************************************************************/

l_day	 	 DATE;
l_flag        NUMBER;
l_vol		  NUMBER;
l_link_id1  NUMBER;
l_link_id2  NUMBER;

l_ed		 DATE;
l_wrong_parameter EXCEPTION;

l_cnt_days NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN
    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;

  IF p_sd>p_ed THEN
	 	RAISE  l_wrong_parameter;
	END IF;
  
 IF p_equip_id1 is not null THEN 
 begin

        IF p_eway_name in ('FCT','WVT') THEN 
            SELECT link_id INTO l_link_id1 FROM ST_EQUIP_MAPPING WHERE equip_id=p_equip_id1;
        ELSIF p_eway_name = 'KPE' THEN 
            SELECT link_id INTO l_link_id1 FROM KPE_EQUIP_MAPPING WHERE equip_id=p_equip_id1;       
        ELSE 
            SELECT link_id INTO l_link_id1 FROM EMAS_EQUIP_MAPPING WHERE equip_id=p_equip_id1;
        END IF;
    EXCEPTION 
    WHEN OTHERS THEN 
        l_link_id1 := null;    
 end;
 END IF;
 
 IF p_equip_id2 is not null THEN 
 begin
        IF p_eway_name in ('FCT','WVT') THEN 
            SELECT link_id INTO l_link_id2 FROM ST_EQUIP_MAPPING WHERE equip_id=p_equip_id2;
        ELSIF p_eway_name = 'KPE' THEN 
            SELECT link_id INTO l_link_id2 FROM KPE_EQUIP_MAPPING WHERE equip_id=p_equip_id2;
        ELSE 
            SELECT link_id INTO l_link_id2 FROM EMAS_EQUIP_MAPPING WHERE equip_id=p_equip_id2;
        END IF;
     EXCEPTION 
     WHEN OTHERS THEN 
        l_link_id2 := null;    
 end;
 END IF;
 

	/* get valid dates into temporary table*/
	l_day:= p_sd;
	l_ed:=p_ed+1;

	EXECUTE IMMEDIATE 'truncate table STM_EMAS_PEAK_HRS_VOL';

	LOOP
		BEGIN
			 --IF NOT (TO_CHAR(l_day,'d')=1 OR TO_CHAR(l_day,'d')=7) THEN
		   	 SELECT 1 INTO l_flag FROM HOLIDAY WHERE str_date=TO_CHAR(l_day,'yyyy')||'.'||TO_CHAR(l_day,'mm')||'.'||TO_CHAR(l_day,'dd');
			 --END IF;
			 EXCEPTION
			 WHEN NO_DATA_FOUND THEN
			 INSERT INTO STM_EMAS_PEAK_HRS_VOL VALUES(l_day);                     
		END;
    
		 l_day:= l_day+1;
		 IF l_day>l_ed THEN
		 	EXIT;
		 END IF;
  END LOOP;

 IF l_link_id1 is not null THEN  
 begin 
       IF p_eway_name in ('FCT','WVT') THEN 
      /* equipment 1 */      
              SELECT  ROUND(SUM(volume/12)/(COUNT(DISTINCT TRUNC(date_time))))      
              INTO p_vol1
              FROM	  (SELECT * FROM HIST_ST_TRAFFIC_MEASURE 
              WHERE    date_time>p_sd AND date_time<=l_ed)
              WHERE		  link_id=l_link_id1   
              AND       lane_id = -99   --carriageway
              AND    	    TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL);
           
        ELSIF p_eway_name = 'KPE' THEN 
      /* equipment 1 */      
              SELECT  ROUND(SUM(vol/12)/(COUNT(DISTINCT TRUNC(date_time))))      
              INTO p_vol1
              FROM	(SELECT * FROM HIST_KPE_TRAFFIC_MEASURE 
              WHERE    date_time>p_sd AND date_time<=l_ed)
              WHERE		    link_id=l_link_id1
              AND    	    TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL);
         
        ELSE 
      /* equipment 1 */   
              SELECT  ROUND(SUM(vol/12)/(COUNT(DISTINCT TRUNC(date_time))))       
              INTO p_vol1
              FROM	  (SELECT * FROM HIST_EMAS_TRAFFIC_MEASURE 
              WHERE    date_time>p_sd AND	date_time<=l_ed)
              WHERE		    link_id=l_link_id1
              AND    	    TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL);

        END IF;
     EXCEPTION 
     WHEN OTHERS THEN 
        p_vol1 := 0;  
 end;    
 END IF;

 IF l_link_id2 is not null THEN 
 begin 
       IF p_eway_name in ('FCT','WVT') THEN 
      /* equipment 2 */

              SELECT  ROUND(SUM(volume/12)/(COUNT(DISTINCT TRUNC(date_time))))       
              INTO 	  p_vol2
              FROM	  (SELECT * FROM HIST_ST_TRAFFIC_MEASURE 
              WHERE    date_time>p_sd AND date_time<=l_ed)
              WHERE		link_id=l_link_id2  
              AND       lane_id = -99   
              AND    	TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL);

           
        ELSIF p_eway_name = 'KPE' THEN 
      /* equipment 2 */
              SELECT  ROUND(SUM(vol/12)/(COUNT(DISTINCT TRUNC(date_time))))       
              INTO 	  p_vol2
              FROM	(SELECT * FROM HIST_KPE_TRAFFIC_MEASURE 
              WHERE    date_time>p_sd AND date_time<=l_ed)
              WHERE		link_id=l_link_id2
              AND    	TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL);
         
        ELSE 
      /* equipment 2 */

              SELECT  ROUND(SUM(vol/12)/(COUNT(DISTINCT TRUNC(date_time))))        
              INTO 	  p_vol2
              FROM	  (SELECT * FROM HIST_EMAS_TRAFFIC_MEASURE 
              WHERE    date_time>p_sd AND	date_time<=l_ed)
              WHERE		link_id=l_link_id2
              AND    	TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL);      

        END IF;
      EXCEPTION 
      WHEN OTHERS THEN 
        p_vol2 := 0;  
 end;
 END IF;

      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_STM_EMAS_DAILY_VOL','SP:Expressway  Daily Volume','PARAMETERS: Equip1: '||p_equip_id1||', Equip2:'||p_equip_id2||', Start Date: '||p_sd||', End Date: '||p_ed||', VOL1:'||p_vol1||', VOL2:'||p_vol2, perfStart, perfTotal);
    COMMIT;
    
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_STM_EMAS_DAILY_VOL','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);

      COMMIT;

END SP_STM_EMAS_DAILY_VOL;

/
--------------------------------------------------------
--  DDL for Procedure SP_STM_EMAS_PEAK_HRS_VOL
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_STM_EMAS_PEAK_HRS_VOL" (p_eway_name IN VARCHAR2, p_equip_id1 IN VARCHAR2, p_equip_id2 IN VARCHAR2,p_sd IN DATE, p_ed IN DATE,p_am_vol1 OUT NUMBER,p_pm_vol1 OUT NUMBER,p_am_vol2 OUT NUMBER,p_pm_vol2 OUT NUMBER) IS
/******************************************************************************
   NAME:         	sp_STM_EMAS_PEAK_HRS_VOL_by_camid
   PURPOSE:    	  To calculate the peak hour volume for the specified camera id.
   parameter:
   p_link_id: 	 	  	   	   	   calculate the traffic volume for the link_id
   p_sd:	    		    		start date of the caculation period
   p_ed:	    		    	    end date of the caculation period
   p_am_vol1,p_am_vol2:	  return volume of the am peak hours (7-9) for east/north bound
   p_pm_vol1,p_pm_vol2:	  return volume of the pm peak hours (5-7) for west/south bound
   calculation days:			from p_sd to p_ed, exclude saturday, sunday, public holiday

   Result in temp table:
   VISIONS:
   Ver        Date        			 Author           		 	 Description
   ---------  ----------  		   ---------------  	 ------------------------------------
   1.0        12/22/2006  		liu dong shan         Created this procedure.
   2.0        12/07/2011                khin khin su          Modified this procedure.

******************************************************************************/

l_day	 	 DATE;
l_flag        NUMBER;
l_vol		  NUMBER;
l_link_id1  NUMBER;
l_link_id2  NUMBER;

l_ed         DATE;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
wrong_parameter EXCEPTION;
BEGIN

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
  
  IF p_sd>p_ed THEN
	 	RAISE  wrong_parameter;
	END IF; 
   
 IF p_equip_id1 is not null THEN 
 begin

        IF p_eway_name in ('FCT','WVT') THEN 
            SELECT link_id INTO l_link_id1 FROM ST_EQUIP_MAPPING WHERE equip_id=p_equip_id1;
        ELSIF p_eway_name = 'KPE' THEN 
            SELECT link_id INTO l_link_id1 FROM KPE_EQUIP_MAPPING WHERE equip_id=p_equip_id1;       
        ELSE 
            SELECT link_id INTO l_link_id1 FROM EMAS_EQUIP_MAPPING WHERE equip_id=p_equip_id1;
        END IF;
    EXCEPTION 
    WHEN OTHERS THEN 
        l_link_id1 := null;    
 end;
 END IF;
 
 IF p_equip_id2 is not null THEN 
 begin
        IF p_eway_name in ('FCT','WVT') THEN 
            SELECT link_id INTO l_link_id2 FROM ST_EQUIP_MAPPING WHERE equip_id=p_equip_id2;
        ELSIF p_eway_name = 'KPE' THEN 
            SELECT link_id INTO l_link_id2 FROM KPE_EQUIP_MAPPING WHERE equip_id=p_equip_id2;
        ELSE 
            SELECT link_id INTO l_link_id2 FROM EMAS_EQUIP_MAPPING WHERE equip_id=p_equip_id2;
        END IF;
     EXCEPTION 
     WHEN OTHERS THEN 
        l_link_id2 := null;    
 end;
 END IF;

	/* get valid dates into temporary table*/
	l_day:= p_sd;
	l_ed:=p_ed+1;

	EXECUTE IMMEDIATE 'truncate table STM_EMAS_PEAK_HRS_VOL';
	LOOP
		BEGIN
			 IF NOT (TO_CHAR(l_day,'d')=1 OR TO_CHAR(l_day,'d')=7) THEN
		   	 	SELECT 1 INTO l_flag FROM HOLIDAY WHERE str_date=TO_CHAR(l_day,'yyyy')||'.'||TO_CHAR(l_day,'mm')||'.'||TO_CHAR(l_day,'dd');
				dbms_output.put_line('holiday:'||TO_CHAR(l_day,'yy/mm/dd'));
			 END IF;
			 EXCEPTION
			 WHEN NO_DATA_FOUND THEN
                                INSERT INTO STM_EMAS_PEAK_HRS_VOL VALUES(l_day);
		END;
		 l_day:= l_day+1;
		 IF l_day>p_ed THEN
		 	EXIT;
		 END IF;
        END LOOP;

      p_am_vol1:=0;
      p_pm_vol1:=0;
      p_am_vol2:=0;
      p_pm_vol2:=0;
      
        IF p_eway_name in ('FCT','WVT') THEN  
               /* am peak hour volume */           
               
               for cur in
               (SELECT	link_id,ROUND(AVG(volume)) vol
               FROM	  	 (SELECT * FROM HIST_ST_TRAFFIC_MEASURE  
               WHERE     date_time>p_sd  AND date_time<=l_ed )
               WHERE       TO_CHAR(date_time,'hh24mi') between '0700' AND '0900' 
               AND		 link_id in (l_link_id1,l_link_id2)  
               AND      lane_id = -99   --carriageway
               and       TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL)
               group by  link_id) loop
            
                    if cur.link_id = l_link_id1 then
                            p_am_vol1:=cur.vol;
                    else
                            p_am_vol2:=cur.vol;
                    end if;
               end loop;
            
                /* pm peak hour volume */ 
               
               for cur in
               (SELECT	link_id,ROUND(AVG(volume)) vol
               FROM	  	 (SELECT * FROM HIST_ST_TRAFFIC_MEASURE  
               WHERE     date_time>p_sd  AND date_time<=l_ed )
               WHERE       TO_CHAR(date_time,'hh24mi') between '1700' AND '1900'
               AND		 link_id in (l_link_id1,l_link_id2)  
               AND      lane_id = -99   
               and       TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL)
               group by  link_id) loop
            
                      if cur.link_id = l_link_id1 then
                         p_pm_vol1:=cur.vol;
                      else
                         p_pm_vol2:=cur.vol;
                      end if;
               end loop;
        
        ELSIF p_eway_name = 'KPE' THEN  
               /* am peak hour volume */     
               
               for cur in
               (SELECT	link_id,ROUND(AVG(vol)) vol
               FROM	  	 (SELECT * FROM HIST_KPE_TRAFFIC_MEASURE
               WHERE     date_time>p_sd AND date_time<=l_ed)
               WHERE       TO_CHAR(date_time,'hh24mi') between '0700' AND '0900'
               AND		 link_id in (l_link_id1,l_link_id2)
               and       TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL)
               group by  link_id) loop
            
                    if cur.link_id = l_link_id1 then
                            p_am_vol1:=cur.vol;
                    else
                            p_am_vol2:=cur.vol;
                    end if;
               end loop;
            
                /* pm peak hour volume */
               
               for cur in
               (SELECT	link_id,ROUND(AVG(vol)) vol
               FROM	  	 (SELECT * FROM HIST_KPE_TRAFFIC_MEASURE
               WHERE     date_time>p_sd AND date_time<=l_ed)
               WHERE       TO_CHAR(date_time,'hh24mi') between '1700' AND '1900'
               AND		 link_id in (l_link_id1,l_link_id2)
               and       TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL)
               group by  link_id) loop
            
                      if cur.link_id = l_link_id1 then
                         p_pm_vol1:=cur.vol;
                      else
                         p_pm_vol2:=cur.vol;
                      end if;
               end loop;
               
        ELSE 
               /* am peak hour volume */  
               
               for cur in
               (SELECT	link_id,ROUND(AVG(vol)) vol
               FROM	  	 (SELECT * FROM HIST_EMAS_TRAFFIC_MEASURE
               WHERE     date_time>p_sd AND date_time<=l_ed)
               WHERE       TO_CHAR(date_time,'hh24mi') between '0700' AND '0900'
               AND		 link_id in (l_link_id1,l_link_id2)
               and       TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL)
               group by  link_id) loop
            
                    if cur.link_id = l_link_id1 then
                            p_am_vol1:=cur.vol;
                    else
                            p_am_vol2:=cur.vol;
                    end if;
               end loop;
            
                /* pm peak hour volume */
                
               for cur in
               (SELECT	link_id,ROUND(AVG(vol)) vol
               FROM	  	 (SELECT * FROM HIST_EMAS_TRAFFIC_MEASURE
               WHERE     date_time>p_sd AND date_time<=l_ed)
               WHERE       TO_CHAR(date_time,'hh24mi') between '1700' AND '1900'
               AND		 link_id in (l_link_id1,l_link_id2)
               and       TRUNC(date_time) IN (SELECT date_time FROM STM_EMAS_PEAK_HRS_VOL)
               group by  link_id) loop
            
                      if cur.link_id = l_link_id1 then
                         p_pm_vol1:=cur.vol;
                      else
                         p_pm_vol2:=cur.vol;
                      end if;
               end loop;
        END IF;

      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_STM_EMAS_PEAK_HRS_VOL','SP:Expressway Peak Hours Volume','PARAMETERS: Equip1: '||p_equip_id1||', Equip2:'||p_equip_id2||', Start Date: '||p_sd||', End Date: '||p_ed||', VOL1: AM-'||p_am_vol1||' PM-'||p_pm_vol1||', VOL2: AM-'||p_am_vol2||' PM-'||p_pm_vol2, perfStart, perfTotal);
    COMMIT;
    
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_STM_EMAS_PEAK_HRS_VOL','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);

      COMMIT;
      
END SP_STM_EMAS_PEAK_HRS_VOL;

/
--------------------------------------------------------
--  DDL for Procedure SP_TM_DATA
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_TM_DATA" 
( 
  p_sd IN DATE, p_ed IN DATE, p_day IN VARCHAR2, p_holiday IN NUMBER, p_inv IN NUMBER, p_mtype IN NUMBER, p_type VARCHAR2, 
  p_equip_id IN VARCHAR2, p_st IN VARCHAR2, p_et IN VARCHAR2, p_report_type IN VARCHAR2, p_area_type IN VARCHAR2, p_veh_type IN VARCHAR2
) IS

l_day  DATE;  l_ed  DATE; l_flag  NUMBER; wrong_parameter  EXCEPTION; err_num NUMBER; err_msg VARCHAR2(300);
  perfStart       TIMESTAMP;
  perfTotal       TIMESTAMP;
  
BEGIN

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
  
  
	IF p_sd>p_ed THEN
	 	RAISE  wrong_parameter;
	END IF;
  
	/* get valid dates into temporary table*/
	l_day:= p_sd;

     /* delete old data */
    EXECUTE IMMEDIATE 'truncate table HIST_DATE_TIME_BUFFER';  
    EXECUTE IMMEDIATE 'truncate table TM_DATA_BUFFER';  
    EXECUTE IMMEDIATE 'truncate table TM_DATA_FUNCTIONS';  
      
    LOOP
      BEGIN

       IF l_day > p_ed THEN
          EXIT;
       END IF;
       
    -- Checks if dates are in the public holidays or selected
      l_flag := 0;
       IF CHECKDATE(p_day,l_day)= '1' THEN 
                IF p_holiday = 0 THEN 
                  SELECT 1 INTO l_flag FROM HOLIDAY WHERE str_date=TO_CHAR(l_day,'yyyy')||'.'||TO_CHAR(l_day,'mm')||'.'||TO_CHAR(l_day,'dd');
                ELSE 
                  INSERT INTO HIST_DATE_TIME_BUFFER VALUES(l_day);
                END IF;
       END IF;
        EXCEPTION
            WHEN NO_DATA_FOUND THEN
                INSERT INTO HIST_DATE_TIME_BUFFER VALUES(l_day);
        END;
       
       l_day:= l_day+1;

    END LOOP;
    COMMIT;
   
   
   
   IF p_area_type='EA' THEN
    
     insert into TM_DATA_BUFFER(date_time, mins, c_data, lane_id, cl1, cl2, cl3, cl4, cl5)
      select getDate, to_char(getTime, 'hh24:mi')||' - '||to_char(getTime + p_inv/1440, 'hh24:mi'), 
       case 
       when getCalcData is null then 0
       else getCalcData
       end as getCalcData, 
      lane_id,
      case
      when clsum1 is null then 0
       else clsum1
      end as clsum1,
      case
      when clsum2 is null then 0
       else clsum2
      end as clsum2, 
      case
      when clsum3 is null then 0
       else clsum3
      end as clsum3,
      case
      when clsum4 is null then 0
       else clsum4
      end as clsum4, 
      case
      when clsum5 is null then 0
       else clsum5
      end as clsum5
      from(
          select t.getDate as getDate, t.getTime as getTime, v.getCalcData as getCalcData, v.lane_id as lane_id, v.clsum1, v.clsum2, v.clsum3, v.clsum4, v.clsum5
          from
          (
              select getDate, getTime, getCalcData, lane_id, clsum1, clsum2, clsum3, clsum4, clsum5
              from (
                select lane_id, trunc(getTime) as getDate, trunc(getTime,'hh24') + (trunc((to_char(getTime,'mi')-1)/p_inv)*p_inv)/1440 as getTime,
                case
                  when p_report_type ='Count' then sum(fetchData) --round((avg(fetchData))*p_inv)
                  else round(avg(fetchData),2)
                end as getCalcData,
                case
                  when p_report_type ='Count' and p_veh_type = 'C' then sum(cl1) --round((avg(cl1))*p_inv)
                end as clsum1,
                case
                  when p_report_type ='Count' and p_veh_type = 'C' then sum(cl2) --round((avg(cl2))*p_inv)
                end as clsum2,
                case
                  when p_report_type ='Count' and p_veh_type = 'C' then sum(cl3)--round((avg(cl3))*p_inv) --sum(cl3)
                end as clsum3,
                case
                  when p_report_type ='Count' and p_veh_type = 'C' then sum(cl4)--round((avg(cl4))*p_inv) --sum(cl4)
                end as clsum4,
                case
                  when p_report_type ='Count' and p_veh_type = 'C' then sum(cl5)--round((avg(cl5))*p_inv) --sum(cl5)
                end as clsum5                
                from (  
                        select case
                          when to_char(date_time,'hh24mi') = '0000' then date_time-1/1440
                          else date_time
                          end as getTime, 
                          case 
                            when p_report_type ='Speed' then speed 
                            when p_report_type ='Occupancy' then occ 
                            when p_report_type ='Headway' then headway 
                            when p_report_type ='Count' and p_veh_type = 'G' then class1+class2+class3+class4+class5
                          end as fetchData, lane_id,
                            case
                              when p_report_type ='Count' and p_veh_type = 'C' then class1
                            end as cl1,
                            case
                              when p_report_type ='Count' and p_veh_type = 'C' then class2
                            end as cl2,
                            case
                              when p_report_type ='Count' and p_veh_type = 'C' then class3
                            end as cl3,
                            case
                              when p_report_type ='Count' and p_veh_type = 'C' then class4
                            end as cl4,
                            case
                              when p_report_type ='Count' and p_veh_type = 'C' then class5
                            end as cl5
                        from (select /*+index(HIST_EAC_TRAFFIC_MEASURE INDX_HIST_EAC_TRAFFIC_MEASURE)*/ * from hist_eac_traffic_measure
                                       where date_time between (SELECT min(date_time) FROM HIST_DATE_TIME_BUFFER) and (SELECT max(date_time)+1 FROM HIST_DATE_TIME_BUFFER)) 
                        where to_char(date_time,'hh24mi') >= p_st
                          and to_char(date_time,'hh24mi') <= p_et
                          and measure_type = p_mtype 
                          and trim(equip_id)=trim(p_equip_id)
                          and ((p_type = 'ALL' and lane_id = 0 and lane_type = 9) 
                                or (p_type='ONE' and lane_id <> 0 and lane_type <> 9))
                      )
                  where trunc(getTime) IN (SELECT trunc(getTime) FROM HIST_DATE_TIME_BUFFER)
                  and to_char(getTime,'hh24mi') >= p_st
                  and to_char(getTime,'hh24mi') <= p_et
                  group by lane_id, trunc(getTime), trunc(getTime,'hh24') + (trunc((to_char(getTime,'mi')-1)/p_inv)*p_inv)/1440,'hh24mi'
                  order by 2,3 asc
              ) getData order by 1, 2 asc
        ) v 
        partition by (v.lane_id)
        RIGHT OUTER join
         (select trunc(date_time) as getDate, trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/p_inv)*p_inv)/1440 as getTime,
         to_char(trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/p_inv)*p_inv)/1440,'hh24mi') as getVarTime
        from 
          (
            select to_date(b.getData||a.var_time,'dd-MON-rrhh24mi') as date_time
            from hist_date_time a, (select to_char(date_time,'dd-MON-rr') as getData from HIST_DATE_TIME_BUFFER) b
          )
        where to_char(date_time,'hh24mi') >= p_st
        and to_char(date_time,'hh24mi') <= p_et
        group by trunc(date_time), trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/p_inv)*p_inv)/1440, 
        to_char(trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/p_inv)*p_inv)/1440,'hh24mi')) t 
        ON (v.getTime = t.getTime and v.getDate = t.getDate)
        order by 2 asc
      ) overAllData;
      COMMIT;
    
   ELSIF p_area_type='WVT' THEN
   
      insert into TM_DATA_BUFFER(date_time, mins, c_data, lane_id, cl1, cl2, cl3, cl4, cl5)
      select getDate, to_char(getTime, 'hh24:mi')||' - '||to_char(getTime + p_inv/1440, 'hh24:mi'), 
       case 
       when getCalcData is null then 0
       else getCalcData
       end as getCalcData, 
      lane_id,
      case
      when clsum1 is null then 0
       else clsum1
      end as clsum1,
      case
      when clsum2 is null then 0
       else clsum2
      end as clsum2, 
      case
      when clsum3 is null then 0
       else clsum3
      end as clsum3,
      case
      when clsum4 is null then 0
       else clsum4
      end as clsum4, 
      case
      when clsum5 is null then 0
       else clsum5
      end as clsum5
      from(
          select t.getDate as getDate, t.getTime as getTime, v.getCalcData as getCalcData, v.lane_id as lane_id, v.clsum1, v.clsum2, v.clsum3, v.clsum4, v.clsum5
          from
          (
              select getDate, getTime, getCalcData, lane_id, clsum1, clsum2, clsum3, clsum4, clsum5
              from (
                select lane_id, trunc(getTime) as getDate, trunc(getTime,'hh24') + (trunc((to_char(getTime,'mi')-1)/p_inv)*p_inv)/1440 as getTime,
                case
                  when p_report_type ='Count' then round((avg(fetchData))*p_inv) --sum(fetchData)
                  else round(avg(fetchData),2) 
                end as getCalcData,
                case
                  when p_report_type ='Count' and p_veh_type = 'C' then round((avg(cl1))*p_inv) --sum(cl1)
                end as clsum1,
                case
                  when p_report_type ='Count' and p_veh_type = 'C' then round((avg(cl2))*p_inv) --sum(cl2)
                end as clsum2,
                case
                  when p_report_type ='Count' and p_veh_type = 'C' then round((avg(cl3))*p_inv) --sum(cl3)
                end as clsum3,
                case
                  when p_report_type ='Count' and p_veh_type = 'C' then round((avg(cl4))*p_inv) --sum(cl4)
                end as clsum4,
                case
                  when p_report_type ='Count' and p_veh_type = 'C' then round((avg(cl5))*p_inv) --sum(cl5)
                end as clsum5 
                from (  
                        select case
                          when to_char(date_time,'hh24mi') = '0000' then date_time-1/1440
                          else date_time
                          end as getTime, 
                          case 
                            when p_report_type ='Speed' then (speed)
                            when p_report_type ='Occupancy' then (occupancy)
                            when p_report_type ='Headway' then (headway/60)
                            when p_report_type ='Count' and p_veh_type = 'G' then (flow1/60)+(flow2/60)+(flow3/60)+(flow4/60)+(flow5/60)
                          end as fetchData, lane_id,
                            case
                              when p_report_type ='Count' and p_veh_type = 'C' then (flow1/60)
                            end as cl1,
                            case
                              when p_report_type ='Count' and p_veh_type = 'C' then (flow2/60)
                            end as cl2,
                            case
                              when p_report_type ='Count' and p_veh_type = 'C' then (flow3/60)
                            end as cl3,
                            case
                              when p_report_type ='Count' and p_veh_type = 'C' then (flow4/60)
                            end as cl4,
                            case
                              when p_report_type ='Count' and p_veh_type = 'C' then (flow5/60)
                            end as cl5
                        from hist_st_traffic_measure
                        where trunc(date_time) IN (SELECT trunc(date_time) FROM HIST_DATE_TIME_BUFFER)
                          and to_char(date_time,'hh24mi') >= p_st
                          and to_char(date_time,'hh24mi') <= p_et
                          and interval = p_mtype 
                          and link_id=(select link_id from st_equip_mapping where equip_id=p_equip_id)
                          and ((p_type = 'ALL' and lane_id ='-99') or (p_type = 'ONE' and lane_id <> '-99'))
                      )
                  where trunc(getTime) IN (SELECT trunc(getTime) FROM HIST_DATE_TIME_BUFFER)
                  and to_char(getTime,'hh24mi') >= p_st
                  and to_char(getTime,'hh24mi') <= p_et
                  group by lane_id, trunc(getTime), trunc(getTime,'hh24') + (trunc((to_char(getTime,'mi')-1)/p_inv)*p_inv)/1440,'hh24mi'
                  order by 2,3 asc
              ) getData order by 1, 2 asc
        ) v 
        partition by (v.lane_id)
        RIGHT OUTER join
         (select trunc(date_time) as getDate, trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/p_inv)*p_inv)/1440 as getTime,
         to_char(trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/p_inv)*p_inv)/1440,'hh24mi') as getVarTime
        from 
          (
            select to_date(b.getData||a.var_time,'dd-MON-rrhh24mi') as date_time
            from hist_date_time a, (select to_char(date_time,'dd-MON-rr') as getData from HIST_DATE_TIME_BUFFER) b
          )
        where to_char(date_time,'hh24mi') >= p_st
        and to_char(date_time,'hh24mi') <= p_et
        group by trunc(date_time), trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/p_inv)*p_inv)/1440, 
        to_char(trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/p_inv)*p_inv)/1440,'hh24mi')) t 
        ON (v.getTime = t.getTime and v.getDate = t.getDate)
        order by 2 asc
      ) overAllData;
      COMMIT;

   
   END IF;
   
  -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_TM_DATA','Inserting Data to TM_DATA_BUFFER','Checking the overall performance of the Stored Procedure', perfStart, perfTotal);
  COMMIT;
    
  -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;
    
  for ldt in (select distinct lane_id from TM_DATA_BUFFER) loop   
      begin
          insert into TM_DATA_FUNCTIONS(mins, percent15, percent85, averagecalcdata, lane_id, avg_cl1, tot_cl1, avg_cl2, tot_cl2, avg_cl3, tot_cl3, avg_cl4, tot_cl4, avg_cl5, tot_cl5)
          select distinct getTime,
          round(percent15,2), round(percent85,2), 
          case
            when p_report_type ='Count' then round(averageData)
            else round(averageData,2)
          end, lane_id, round(clavg1), 
          clsum1, round(clavg2), clsum2, round(clavg3), clsum3, round(clavg4), clsum4, round(clavg5), clsum5 
          from(
              select lane_id, getTime, 
              percentile_cont(0.15) within group (order by getData.getCalcData ASC) over (partition by getData.getTime) as percent15, 
              percentile_cont(0.85) within group (order by getData.getCalcData ASC) over (partition by getData.getTime) as percent85,
              case
                when p_report_type = 'Count' and p_veh_type = 'G' then avg(getData.getCalcData) over (partition by getData.getTime)
                when p_report_type <>'Count' then avg(getData.getCalcData) over (partition by getData.getTime)
              end as averageData,
              case
                when p_report_type ='Count' and p_veh_type = 'C' then avg(cl1) over (partition by getData.getTime)
              end as clavg1,
              case
                when p_report_type ='Count' and p_veh_type = 'C' then sum(cl1) over (partition by getData.getTime)
                else sum(getCalcData) over (partition by getData.getTime)
              end as clsum1,
              case
                when p_report_type ='Count' and p_veh_type = 'C' then avg(cl2) over (partition by getData.getTime)
              end as clavg2,
              case
                when p_report_type ='Count' and p_veh_type = 'C' then sum(cl2) over (partition by getData.getTime)
              end as clsum2,
              case
                when p_report_type ='Count' and p_veh_type = 'C' then avg(cl3) over (partition by getData.getTime)
              end as clavg3,
              case
                when p_report_type ='Count' and p_veh_type = 'C' then sum(cl3) over (partition by getData.getTime)
              end as clsum3,
              case
                when p_report_type ='Count' and p_veh_type = 'C' then avg(cl4) over (partition by getData.getTime)
              end as clavg4,
              case
                when p_report_type ='Count' and p_veh_type = 'C' then sum(cl4) over (partition by getData.getTime)
              end as clsum4,
              case
                when p_report_type ='Count' and p_veh_type = 'C' then avg(cl5) over (partition by getData.getTime)
              end as clavg5,
              case
                when p_report_type ='Count' and p_veh_type = 'C' then sum(cl5) over (partition by getData.getTime)
              end as clsum5
              from (
                select mins as getTime, c_data as getCalcData, lane_id, cl1, cl2, cl3, cl4, cl5 from TM_DATA_BUFFER
              ) getData 
              where lane_id=ldt.lane_id
              order by 1, 2 asc
          ) overAllData;
          COMMIT;    
      end;
      end loop; 
  
      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_TM_DATA','SP:Traffic Management Functions for EA  for Veh Count, Headway, Occupancy and Speed','PARAMETERS: Start Date:'||p_sd||', End Date:'||p_ed||', Day: '||p_day||', Holiday: '||p_holiday||', Interval: '||p_inv||', Measure Type: '||p_mtype||', Type: '||p_type||', Equip: '||p_equip_id||', Start Time: '||p_st||', End Time: '||p_et||', Report Type:'||p_report_type||', Area Type:'||p_area_type||', Vehicle Type:'||p_veh_type, perfStart, perfTotal);
    COMMIT;
    
  	EXCEPTION
    WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_TM_DATA','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
      
END SP_TM_DATA;

/
--------------------------------------------------------
--  DDL for Procedure SP_TM_LOS
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_TM_LOS" 
( p_ds IN VARCHAR2
, p_eway IN VARCHAR2
, p_sdate IN DATE
, p_edate IN DATE
, p_day IN VARCHAR2
, p_holiday IN NUMBER
, p_stime IN VARCHAR2
, p_etime IN VARCHAR2
, p_inv IN NUMBER
, p_user IN VARCHAR2
) 
 IS

l_day  DATE;  l_ed  DATE; l_flag  NUMBER; l_str VARCHAR2(2000); l_eway_interval VARCHAR2(50); 
l_eway_tab VARCHAR2(50);  days varchar2(10); l_dir_desc  VARCHAR2(200); wrong_parameter  EXCEPTION; err_num NUMBER; err_msg VARCHAR2(300);
  perfStart       TIMESTAMP;
  perfTotal       TIMESTAMP;
  
BEGIN
        
              -- Get Start Log Time
        perfStart := LOCALTIMESTAMP;
        
        
        IF p_sdate>p_edate THEN
          RAISE  wrong_parameter;
        END IF;
    
        /* get valid dates into temporary table*/
        l_day:= p_sdate;
    
         /* delete old data */
        EXECUTE IMMEDIATE 'truncate table HIST_DATE_TIME_BUFFER';  
        EXECUTE IMMEDIATE 'truncate table TM_DATA_BUFFER_LOS';  
        EXECUTE IMMEDIATE 'truncate table TM_DATA_BUFFER_LOS_PRE'; 
      
        LOOP
          BEGIN
    
           IF l_day > p_edate THEN
              EXIT;
           END IF;
           
        -- Checks if dates are in the public holidays or selected
          l_flag := 0;
           IF CHECKDATE(p_day,l_day)= '1' THEN 
                    IF p_holiday = 0 THEN 
                      SELECT 1 INTO l_flag FROM HOLIDAY WHERE str_date=TO_CHAR(l_day,'yyyy')||'.'||TO_CHAR(l_day,'mm')||'.'||TO_CHAR(l_day,'dd');
                    ELSE 
                      INSERT INTO HIST_DATE_TIME_BUFFER VALUES(l_day);
                    END IF;
           END IF;
            EXCEPTION
                WHEN NO_DATA_FOUND THEN
                    INSERT INTO HIST_DATE_TIME_BUFFER VALUES(l_day);
            END;
           
           l_day:= l_day+1;
  
      END LOOP;
      COMMIT;
      
      
      IF p_ds='WVT' THEN
              INSERT INTO TM_DATA_BUFFER_LOS_PRE(date_time, speed, link_id)
              SELECT  CASE
                      WHEN to_char(date_time,'hh24mi') = '0000' then date_time-1/1440
                      ELSE date_time
              END date_time, SPEED, link_id
              FROM hist_st_traffic_measure 
              WHERE interval=1
                AND date_time >=p_sdate and date_time<p_edate
                AND EXISTS ( --Gets the date specific for this query
                            SELECT 1 
                            FROM HIST_DATE_TIME_BUFFER B 
                            WHERE TRUNC(date_time)= B.date_time
                            );
              COMMIT;
              
      ELSIF p_ds='KPE' THEN
              INSERT INTO TM_DATA_BUFFER_LOS_PRE(date_time, speed, link_id)
              SELECT  CASE
                      WHEN to_char(date_time,'hh24mi') = '0000' then date_time-1/1440
                      ELSE date_time
              END date_time, SPEED, link_id
              FROM HIST_KPE_TRAFFIC_MEASURE 
              WHERE date_time >=p_sdate and date_time<p_edate
                AND EXISTS ( --Gets the date specific for this query
                            SELECT 1 
                            FROM HIST_DATE_TIME_BUFFER B 
                            WHERE TRUNC(date_time)= B.date_time
                            );
              COMMIT;
              
      ELSIF p_ds='ERP' THEN
              INSERT INTO TM_DATA_BUFFER_LOS_PRE(date_time, speed, link_id)
              SELECT  CASE
                      WHEN to_char(date_time,'hh24mi') = '0000' then date_time-1/1440
                      ELSE date_time
              END date_time, SPEED, link_id
              FROM HIST_ERP_TRAFFIC_MEASURE 
              WHERE date_time >=p_sdate and date_time<p_edate
                AND EXISTS ( --Gets the date specific for this query
                            SELECT 1 
                            FROM HIST_DATE_TIME_BUFFER B 
                            WHERE TRUNC(date_time)= B.date_time
                            );
              COMMIT;
              
      ELSIF p_ds='EMAS' THEN
              INSERT INTO TM_DATA_BUFFER_LOS_PRE(date_time, speed, link_id)
              SELECT  CASE
                      WHEN to_char(date_time,'hh24mi') = '0000' then date_time-1/1440
                      ELSE date_time
              END date_time, SPEED, link_id
              FROM HIST_EMAS_TRAFFIC_MEASURE 
              WHERE date_time >=p_sdate and date_time<p_edate
                AND EXISTS ( --Gets the date specific for this query
                            SELECT 1 
                            FROM HIST_DATE_TIME_BUFFER B 
                            WHERE TRUNC(date_time)= B.date_time
                            );
              COMMIT;
              
      ELSIF p_ds='i-transport' THEN
              INSERT INTO TM_DATA_BUFFER_LOS_PRE(date_time, speed, link_id)
              SELECT  CASE
                      WHEN to_char(date_time,'hh24mi') = '0000' then date_time-1/1440
                      ELSE date_time
              END date_time, SPEED, link_id
              FROM HIST_LINK_DATA 
              WHERE date_time >=p_sdate and date_time<p_edate
                AND EXISTS ( --Gets the date specific for this query
                            SELECT 1 
                            FROM HIST_DATE_TIME_BUFFER B 
                            WHERE TRUNC(date_time)= B.date_time
                            );
              COMMIT;
              
      ELSIF p_ds='TS' THEN
              INSERT INTO TM_DATA_BUFFER_LOS_PRE(date_time, speed, link_id)
              SELECT  /*+index(HIST_TS_TRAFFIC_MEASURE INDX_HIST_TS_TRAFFIC_DATE)*/ CASE
                      WHEN to_char(date_time,'hh24mi') = '0000' then date_time-1/1440
                      ELSE date_time
              END date_time, SPEED, link_id
              FROM HIST_TS_TRAFFIC_MEASURE 
              WHERE date_time >=p_sdate and date_time<p_edate
                AND EXISTS ( --Gets the date specific for this query
                            SELECT 1 
                            FROM HIST_DATE_TIME_BUFFER B 
                            WHERE TRUNC(date_time)= B.date_time
                            );
              COMMIT;              
      END IF;
      

      
      /* Loops for each stretch in expressway */
      FOR curStretch IN (SELECT stretch, dir_id, seq_no FROM TM55_EWAY_STRETCH WHERE eway_name=p_eway) LOOP  
          BEGIN
               SELECT dir_desc INTO l_dir_desc
               FROM IR_DIR
               WHERE eway_name =p_eway AND dir_id=curStretch.dir_id;

               EXCEPTION
                WHEN NO_DATA_FOUND THEN
                  l_dir_desc:=NULL;
          END;
          /*
           p_sdate - start date
           p_edate - end date
           p_stime - start time
           p_etime - end time
           p_eway - expressway 
           trim(curStretch.stretch) - stretch
          */
          INSERT INTO TM_DATA_BUFFER_LOS(TRUNCDATE,INTERVALTIME,EWAY_NAME,STRETCH,MINS,SPEED,DIR,SEQ_NO)
          SELECT distinct getDate, intervalTime, eway_name, stretch, getTime, getSpeed, DIR_ID, SEQ_NO
          FROM
          (
                SELECT  HIST_DATE_TIME_DIR_SEQ.getDate AS getDate, 
                        HIST_DATE_TIME_DIR_SEQ.intervalTime AS intervalTime,
                        p_eway AS eway_name, 
                        l_dir_desc AS stretch, --HIST_DATE_TIME_DIR_SEQ.stretch AS stretch,
                        HIST_DATE_TIME_DIR_SEQ.getTime AS getTime, 
                        /*CASE
                          WHEN HIST_DATA.getSpeed IS NULL THEN 0
                          ELSE HIST_DATA.getSpeed 
                        END*/HIST_DATA.getSpeed AS getSpeed, 
                        curStretch.DIR_ID AS DIR_ID, 
                        curStretch.seq_no AS SEQ_NO  
                FROM 
                (
                  SELECT  trunc(origDate) as truncDate,  
                  trunc(origDate,'hh24') + (trunc((to_char(origDate,'mi')-1)/p_inv)*p_inv)/1440 intervalTime, eway_name, stretch, dir, seq_no,
                  to_char(trunc(origDate,'hh24') + (trunc((to_char(origDate,'mi')-1)/p_inv)*p_inv)/1440,'hh24mi') AS getTime, round(avg(speed),2) AS getSpeed
                  FROM
                  (
                        -- Get all data from the filtered tables. Data will be filtered for date computation
                        SELECT to_date('01-JAN-97'||to_char(TM_FETCH_DATA.date_time,'hh24mi'),'dd-MON-rrhh24mi') as origDate, 
                        to_char(TM_FETCH_DATA.date_time,'hh24mi') AS strTime,
                        p_eway AS eway_name, 
                        trim(curStretch.stretch) AS stretch, 
                        TM_FETCH_DATA.speed AS speed,
                        curStretch.dir_id AS dir,
                        curStretch.seq_no AS seq_no
                        FROM TM_DATA_BUFFER_LOS_PRE TM_FETCH_DATA,
                        (SELECT column_value link_id FROM TABLE(
                                                                SELECT link_id 
                                                                FROM TM55_EWAY_STRETCH 
                                                                WHERE stretch=curStretch.stretch AND eway_name=p_eway AND dir_id=curStretch.dir_id and seq_no=curStretch.seq_no)
                                                                ) STRETCH_LINK
                        WHERE TM_FETCH_DATA.date_time >=p_sdate and TM_FETCH_DATA.date_time<p_edate
                           AND EXISTS (SELECT 1 FROM HIST_DATE_TIME_BUFFER B WHERE TRUNC(TM_FETCH_DATA.date_time)= B.date_time)
                           AND to_char(TM_FETCH_DATA.date_time,'hh24mi')>=p_stime
                           AND to_char(TM_FETCH_DATA.date_time,'hh24mi')<=p_etime
                           AND TM_FETCH_DATA.link_id IN STRETCH_LINK.link_id 
                        ORDER BY 1, 2 ASC
                  )
                  GROUP BY trunc(origDate),  
                           trunc(origDate,'hh24') + (trunc((to_char(origDate,'mi')-1)/p_inv)*p_inv)/1440, 
                           eway_name, 
                           stretch, dir, seq_no
                  ORDER BY 1, 2 ASC
                ) HIST_DATA
                RIGHT OUTER join
                (
                  -- Gets all the date, time from history and direction and sequence no from eway_stretch
                   SELECT trunc(GET_HIST_DATE.date_time) as getDate, 
                           to_char(trunc(GET_HIST_DATE.date_time,'hh24') + (trunc((to_char(GET_HIST_DATE.date_time,'mi')-1)/p_inv)*p_inv)/1440,'hh24mi') AS getTime,
                           trunc(GET_HIST_DATE.date_time,'hh24') + (trunc((to_char(GET_HIST_DATE.date_time,'mi')-1)/p_inv)*p_inv)/1440 AS intervalTime,
                           GET_STRETCH_DIR_SEQ.dir_id, GET_STRETCH_DIR_SEQ.seq_no, GET_STRETCH_DIR_SEQ.stretch
                    FROM 
                      (
                       SELECT to_date('01-JAN-97'||TMP_HIST_DATE.var_time,'dd-MON-rrhh24mi') as date_time
                        FROM hist_date_time TMP_HIST_DATE, (SELECT to_char(date_time,'dd-MON-rr') AS getData FROM HIST_DATE_TIME_BUFFER) TMP_LOS_HIST_DATE
                      ) GET_HIST_DATE, 
                      (
                        SELECT distinct dir_id, seq_no, stretch FROM TM55_EWAY_STRETCH WHERE stretch=trim(curStretch.stretch) AND eway_name=p_eway  AND dir_id=curStretch.dir_id
                      ) GET_STRETCH_DIR_SEQ
                      WHERE to_char(GET_HIST_DATE.date_time,'hh24mi')>=p_stime
                      AND to_char(GET_HIST_DATE.date_time,'hh24mi')<=p_etime
                    GROUP BY trunc(date_time), to_char(trunc(date_time,'hh24') + (trunc((to_char(date_time,'mi')-1)/p_inv)*p_inv)/1440,'hh24mi'),
                             trunc(GET_HIST_DATE.date_time,'hh24') + (trunc((to_char(GET_HIST_DATE.date_time,'mi')-1)/p_inv)*p_inv)/1440, 
                             GET_STRETCH_DIR_SEQ.dir_id, GET_STRETCH_DIR_SEQ.seq_no, GET_STRETCH_DIR_SEQ.stretch
                ) HIST_DATE_TIME_DIR_SEQ 
                ON (HIST_DATA.getTime = HIST_DATE_TIME_DIR_SEQ.getTime and HIST_DATA.truncDate = HIST_DATE_TIME_DIR_SEQ.getDate)
                ORDER BY 1, 5 ASC
          ) GET_ALL_DATA;
          COMMIT;

      END LOOP;
      
              
      /* Update the table when speed > 65 kph*/
      UPDATE TM_DATA_BUFFER_LOS
      SET LOS = 'A-C', CLASS_TYPE='xl28'
      WHERE speed > 65;
      COMMIT;
      
      /* Update the table when speed <= 65 and speed >= 4 kph*/
      UPDATE TM_DATA_BUFFER_LOS
      SET LOS = 'D-E', CLASS_TYPE='xl29'
      WHERE speed <= 65 and speed >= 4;
      COMMIT;
      
      /* Update the table when speed < 45 and speed > 0 kph*/
      UPDATE TM_DATA_BUFFER_LOS
      SET LOS = 'F', CLASS_TYPE='xl30'
      WHERE speed < 45 and speed > 0;
      COMMIT;
      
      /* Update the table when speed = 0 kph*/
      UPDATE TM_DATA_BUFFER_LOS
      SET LOS = '', CLASS_TYPE='xl31'
      WHERE speed = 0;
      COMMIT;

      -- Get End Log Time
    perfTotal := LOCALTIMESTAMP;
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_TM_LOS','SP: Traffic Management LOS','PARAMETERS: Expressway: '||p_eway||', Start Date: '||p_sdate||', End Date: '||p_edate||', Days: '||p_day||', Holiday: '||p_holiday||', Start Time: '||p_stime||', End Time: '||p_etime||', Interval: '||p_inv||', User: '||p_user||', DS: '||p_ds, perfStart, perfTotal);
    COMMIT;

    
    EXCEPTION
    WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_TM_LOS','Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
      
      COMMIT;
      
END SP_TM_LOS;

/
--------------------------------------------------------
--  DDL for Procedure SP_TP_MIDBLOCK_TRAFFIC_COUNT
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_TP_MIDBLOCK_TRAFFIC_COUNT" (
p_equip_id IN VARCHAR2,
p_gantry_id IN VARCHAR2,
p_site_id IN VARCHAR2,
p_dir IN VARCHAR2,
p_sdate IN DATE,
p_edate IN DATE,
p_d_selected IN VARCHAR2,
p_cate IN VARCHAR2,
P_ewaylab IN VARCHAR2) IS

l_car			NUMBER;
l_taxi			NUMBER;
l_car_taxi		NUMBER;
l_motorcycle	NUMBER;
l_lgv			NUMBER;
l_hgv			NUMBER;
l_bus			NUMBER;
l_bus_hgv		NUMBER;
l_vhgv			NUMBER;
l_speed			NUMBER;

l_str			VARCHAR2(400);

l_start_pos		INT;
l_end_pos		INT;

l_routecode		VARCHAR2(5);
l_err_num		NUMBER;
l_err_msg 		VARCHAR2(300);

l_link_id		NUMBER(9);
l_time			INT;
l_stime_period	VARCHAR2(5);
l_etime_period	VARCHAR2(5);

l_stime			VARCHAR2(5);
l_etime			VARCHAR2(5);

l_zone			VARCHAR2(10);
l_eff_date1 	DATE;
l_eff_date2 	DATE;

l_car_rate			 NUMBER;
l_taxi_rate			 NUMBER;
l_car_taxi_rate		 NUMBER;
l_motorcycle_rate 	 NUMBER;
l_lgv_rate			 NUMBER;
l_hgv_rate			 NUMBER;
l_bus_rate			 NUMBER;
l_bus_hgv_rate		 NUMBER;
l_vhgv_rate			 NUMBER;

l_day				 DATE;
l_channels			 VARCHAR2(10);
l_st_ch 			 NUMBER;
l_end_ch			 NUMBER;

err_num NUMBER; 
err_msg VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

    -- Get Start Log Time
perfStart := LOCALTIMESTAMP;


EXECUTE IMMEDIATE 'truncate table tm_data_buffer3';
EXECUTE IMMEDIATE 'truncate table TM_BUFFER_DATA1';
EXECUTE IMMEDIATE 'truncate table TP_EAC_DATA_BUFFER1';
EXECUTE IMMEDIATE 'truncate table TP_MIDBLOCK_TRAFFIC_COUNT';
EXECUTE IMMEDIATE 'truncate table TP_MIDBLOCK_TRAFFIC_ERP';

--get wanted date into tm_data_buffer3
l_day:=p_sdate;

WHILE (l_day BETWEEN p_sdate AND p_edate) LOOP
 	IF ERP.VERIFY_DAY(l_day,NULL,p_d_selected)=TRUE THEN
	   INSERT INTO TM_DATA_BUFFER3(date_time) VALUES(l_day);
	END IF;
	l_day:=l_day+1;
END LOOP;

COMMIT;

--for EMAS
IF p_equip_id IS NOT NULL THEN 

      IF p_cate = 'EMAS' THEN 
      
            --get link id by p_equip_id
    
            if P_ewaylab in ('WVT','FCT') then 
                SELECT link_id INTO l_link_id
                FROM ST_EQUIP_MAPPING
                WHERE equip_id=p_equip_id;

                --fetch useful data into temporary data buffer for speeding up calculation
                INSERT /* +append */ INTO TM_BUFFER_DATA1(link_id,date_time,cl1,cl2,cl3,cl4,cl5,speed)
                SELECT	link_id,date_time,flow1,flow2,flow3,flow4,flow5,speed
                FROM 	HIST_ST_TRAFFIC_MEASURE A
                WHERE	link_id=l_link_id
--                AND		date_time<=p_edate+1
--                AND		date_time >p_sdate
                AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
                              WHERE TRUNC(A.date_time)= B.date_time);
        
                COMMIT;              
            elsif P_ewaylab = 'KPE' then 
                SELECT link_id INTO l_link_id
                FROM KPE_EQUIP_MAPPING 
                WHERE equip_id=p_equip_id;

                --fetch useful data into temporary data buffer for speeding up calculation
                INSERT /* +append */ INTO TM_BUFFER_DATA1(link_id,date_time,cl1,cl2,cl3,cl4,cl5,speed)
                SELECT	link_id,date_time,flow1,flow2,flow3,flow4,flow5,speed
                FROM 	HIST_KPE_TRAFFIC_MEASURE A
                WHERE	link_id=l_link_id
--                AND		date_time<=p_edate+1
--                AND		date_time >p_sdate
                AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
                                WHERE TRUNC(A.date_time)= B.date_time);
        
                COMMIT; 
            else
                SELECT link_id INTO l_link_id
                FROM EMAS_EQUIP_MAPPING
                WHERE equip_id=p_equip_id;

                --fetch useful data into temporary data buffer for speeding up calculation
                INSERT /* +append */ INTO TM_BUFFER_DATA1(link_id,date_time,cl1,cl2,cl3,cl4,cl5,speed)
                SELECT	link_id,date_time,flow1,flow2,flow3,flow4,flow5,speed
                FROM 	HIST_EMAS_TRAFFIC_MEASURE A
                WHERE	link_id=l_link_id
--                AND		date_time<=p_edate+1
--                AND		date_time >p_sdate
                AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
                                WHERE TRUNC(A.date_time)= B.date_time);
        
                COMMIT;           
             end if;

                FOR l_time IN 0..95 LOOP

                    l_stime_period:=LPAD(TRUNC(l_time/4),2,0)||':'||LPAD(MOD(l_time*15,60),2,0);
                    l_etime_period:=LPAD(TRUNC((l_time+1)/4),2,0)||':'||LPAD(MOD((l_time+1)*15,60),2,0);

                    IF l_time=95 THEN
                        SELECT	SUM(cl1)/12/COUNT(DISTINCT TRUNC(date_time)),
                                SUM(cl2)/12/COUNT(DISTINCT TRUNC(date_time)),
                                SUM(cl3)/12/COUNT(DISTINCT TRUNC(date_time)),
                                SUM(cl4)/12/COUNT(DISTINCT TRUNC(date_time)),
                                SUM(cl5)/12/COUNT(DISTINCT TRUNC(date_time)),
                                AVG(speed)
                        INTO 	l_motorcycle,l_car_taxi,l_lgv,l_bus_hgv,l_vhgv,l_speed
                        FROM 	TM_BUFFER_DATA1
                        WHERE	TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
                        OR		TO_CHAR(date_time,'hh24:mi:ss')='00:00:00';

                    ELSE

                        SELECT	SUM(cl1)/12/COUNT(DISTINCT TRUNC(date_time)),
                                SUM(cl2)/12/COUNT(DISTINCT TRUNC(date_time)),
                                SUM(cl3)/12/COUNT(DISTINCT TRUNC(date_time)),
                                SUM(cl4)/12/COUNT(DISTINCT TRUNC(date_time)),
                                SUM(cl5)/12/COUNT(DISTINCT TRUNC(date_time)),
                                AVG(speed)
                        INTO 	l_motorcycle,l_car_taxi,l_lgv,l_bus_hgv,l_vhgv,l_speed
                        FROM 	TM_BUFFER_DATA1
                        WHERE	TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
                        AND		TO_CHAR(date_time,'hh24:mi:ss')<=l_etime_period||':00';

                    END IF;

                    --no data from database for the four fields
                    l_car:=NULL;
                    l_taxi:=NULL;
                    l_hgv:=NULL;
                    l_bus:=NULL;

                    INSERT INTO TP_MIDBLOCK_TRAFFIC_COUNT(time_period,car,taxi,car_taxi,motorcycle,
                    lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no)
                    VALUES(l_stime_period||'-'||l_etime_period,NULL,NULL,l_car_taxi,
                    l_motorcycle,l_lgv,NULL,NULL,l_bus_hgv,l_vhgv,l_speed,l_time+1);
                    
                    COMMIT;
                
                END LOOP;

                    
      ELSIF p_cate = 'EA' THEN 
    
        INSERT /* +append */ INTO TP_EAC_DATA_BUFFER1(equip_id,date_time,cl1,cl2,cl3,cl4,cl5,speed)
        SELECT	/*+index(HIST_EAC_TRAFFIC_MEASURE INDX_HIST_EAC_TRAFFIC_MEASURE)*/ equip_id,date_time,class1,class2,class3,class4,class5,speed
        FROM 	HIST_EAC_TRAFFIC_MEASURE A
--        WHERE	date_time >p_sdate
--        AND		date_time<=p_edate+1
        WHERE		trim(equip_id)=trim(p_equip_id)  
        AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
                WHERE TRUNC(A.date_time)= B.date_time);
    
        COMMIT;
                    
        FOR l_time IN 0..95 LOOP
    
          l_stime_period:=LPAD(TRUNC(l_time/4),2,0)||':'||LPAD(MOD(l_time*15,60),2,0);
          l_etime_period:=LPAD(TRUNC((l_time+1)/4),2,0)||':'||LPAD(MOD((l_time+1)*15,60),2,0);
    
    
          IF l_time=95 THEN
          
            SELECT	SUM(cl1)/12/COUNT(DISTINCT TRUNC(date_time)),
                SUM(cl2)/12/COUNT(DISTINCT TRUNC(date_time)),
                SUM(cl3)/12/COUNT(DISTINCT TRUNC(date_time)),
                SUM(cl4)/12/COUNT(DISTINCT TRUNC(date_time)),
                SUM(cl5)/12/COUNT(DISTINCT TRUNC(date_time)),
                AVG(speed)
            INTO 	l_motorcycle,l_car_taxi,l_lgv,l_bus_hgv,l_vhgv,l_speed
            FROM 	TP_EAC_DATA_BUFFER1
            WHERE	TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
            OR		TO_CHAR(date_time,'hh24:mi:ss')='00:00:00';
    
          ELSE
    
            SELECT	SUM(cl1)/12/COUNT(DISTINCT TRUNC(date_time)),
                SUM(cl2)/12/COUNT(DISTINCT TRUNC(date_time)),
                SUM(cl3)/12/COUNT(DISTINCT TRUNC(date_time)),
                SUM(cl4)/12/COUNT(DISTINCT TRUNC(date_time)),
                SUM(cl5)/12/COUNT(DISTINCT TRUNC(date_time)),
                AVG(speed)
            INTO 	l_motorcycle,l_car_taxi,l_lgv,l_bus_hgv,l_vhgv,l_speed
            FROM 	TP_EAC_DATA_BUFFER1
            WHERE	TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
            AND		TO_CHAR(date_time,'hh24:mi:ss')<=l_etime_period||':00';
    
          END IF;
    
          --no data from database for the four fields
          l_car:=NULL;
          l_taxi:=NULL;
          l_hgv:=NULL;
          l_bus:=NULL;
    
          INSERT INTO TP_MIDBLOCK_TRAFFIC_COUNT(time_period,car,taxi,car_taxi,motorcycle,
          lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no)
          VALUES(l_stime_period||'-'||l_etime_period,NULL,NULL,l_car_taxi,
          l_motorcycle,l_lgv,NULL,NULL,l_bus_hgv,l_vhgv,l_speed,l_time+1);

        END LOOP;
    
        COMMIT;

      END IF;
      
--for ERP
ELSIF p_gantry_id IS NOT NULL THEN 

	BEGIN
		--get link id by p_equip_id
		SELECT link_id INTO l_link_id
		FROM ERP_LINK_MAPPING
		WHERE os_id=p_gantry_id;

		--the data may be retrieved first into temporary table before doing below calculation
		--from table hist_erp_count
		FOR l_time IN 0..95 LOOP

			l_stime_period:=LPAD(TRUNC(l_time/4),2,0)||':'||LPAD(MOD(l_time*15,60),2,0);
			l_etime_period:=LPAD(TRUNC((l_time+1)/4),2,0)||':'||LPAD(MOD((l_time+1)*15,60),2,0);

			IF l_time=95 THEN

				SELECT	SUM(motor_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(car_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(taxi_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(lgv_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(bus_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(hgv_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(vhgv_count)/COUNT(DISTINCT TRUNC(date_time))
				INTO 	l_motorcycle,l_car,l_taxi,l_lgv,l_bus,l_hgv,l_vhgv
				FROM 	HIST_ERP_COUNT A
				WHERE 	link_id=l_link_id
				AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
									WHERE TRUNC(A.date_time)= B.date_time)
				AND		(	date_time >=p_sdate
							AND TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
 						OR	date_time >p_sdate
							AND	TO_CHAR(date_time,'hh24:mi:ss')='00:00:00')
				AND		date_time<=p_edate+1;

				SELECT	AVG(speed)
				INTO 	l_speed
				FROM 	HIST_ERP_TRAFFIC_MEASURE A
				WHERE	link_id=l_link_id
				AND 	(	date_time>=p_sdate
							AND TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
						OR	date_time>p_sdate
							AND	TO_CHAR(date_time,'hh24:mi:ss')='00:00:00')
				AND 	date_time<=p_edate+1
				AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
									WHERE TRUNC(A.date_time)= B.date_time);

			ELSE

				SELECT	SUM(motor_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(car_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(taxi_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(lgv_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(bus_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(hgv_count)/COUNT(DISTINCT TRUNC(date_time)),
						SUM(vhgv_count)/COUNT(DISTINCT TRUNC(date_time))
				INTO 	l_motorcycle,l_car,l_taxi,l_lgv,l_bus,l_hgv,l_vhgv
				FROM 	HIST_ERP_COUNT A
				WHERE 	link_id=l_link_id
				AND 	date_time>=p_sdate
				AND 	date_time<=p_edate+1
				AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
									WHERE TRUNC(A.date_time)= B.date_time)
				AND 	TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
				AND		TO_CHAR(date_time,'hh24:mi:ss')<=l_etime_period||':00';

				SELECT	AVG(speed)
				INTO 	l_speed
				FROM 	HIST_ERP_TRAFFIC_MEASURE A
				WHERE	link_id=l_link_id
				AND 	date_time>=p_sdate
				AND 	date_time<=p_edate+1
				AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
									WHERE TRUNC(A.date_time)= B.date_time)
				AND 	TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
				AND		TO_CHAR(date_time,'hh24:mi:ss')<=l_etime_period||':00';


			END IF;

			INSERT INTO TP_MIDBLOCK_TRAFFIC_COUNT(time_period,car,taxi,car_taxi,motorcycle,
			lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no)
			VALUES(l_stime_period||'-'||l_etime_period,l_car,l_taxi,NULL,
			l_motorcycle,l_lgv,l_hgv,l_bus,NULL,l_vhgv,l_speed,l_time+1);

		END LOOP;

		EXCEPTION
		WHEN NO_DATA_FOUND THEN
		NULL;

	END;

--for Arterial Road
ELSIF p_site_id IS NOT NULL THEN

	BEGIN
		IF p_dir=1 THEN
			SELECT channels1 INTO l_channels
			FROM TP42_COUNT_SITES
			WHERE site_id=p_site_id;
		ELSIF p_dir=2 THEN
			SELECT channels2 INTO l_channels
			FROM TP42_COUNT_SITES
			WHERE site_id=p_site_id;
		END IF;

		EXCEPTION
		WHEN NO_DATA_FOUND THEN
		l_channels:=NULL;

	END;

	l_st_ch:=SUBSTR(l_channels,3,1);

	--SELECT	DECODE(SUBSTR(l_channels,6,1),NULL,l_st_ch)

	SELECT	SUBSTR(l_channels,6,1) --,NULL,l_st_ch)
	INTO	l_end_ch
	FROM	dual;

	IF l_end_ch IS NULL THEN
	   l_end_ch:=l_st_ch;
	END IF;

	--dbms_output.put_line(l_st_ch);
	--dbms_output.put_line(l_end_ch);


	FOR l_time IN 0..95 LOOP

		l_stime_period:=LPAD(TRUNC(l_time/4),2,0)||':'||LPAD(MOD(l_time*15,60),2,0);
		l_etime_period:=LPAD(TRUNC((l_time+1)/4),2,0)||':'||LPAD(MOD((l_time+1)*15,60),2,0);

		l_stime:=LPAD(TRUNC(l_time/4),2,0)||LPAD(MOD(l_time*15,60),2,0);
		l_etime:=LPAD(TRUNC((l_time+1)/4),2,0)||LPAD(MOD((l_time+1)*15,60),2,0);

		--the class data in table tm_survey_class must not be null,
		--otherwise this select sentence has to be modified (refer to above code)
		IF l_time=95 THEN

			SELECT
			SUM(cl1)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
			SUM(cl2)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
			SUM(cl3)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
			SUM(cl4)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
			SUM(cl5+cl6+cl7+cl8+cl9+cl10+cl11+cl12+cl13)/
			COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr')))
			INTO	l_motorcycle,l_car_taxi,l_lgv,l_bus,l_hgv
			FROM	TM_SURVEY_CLASS	A
			WHERE	site_id=p_site_id
			AND		CHANNEL BETWEEN l_st_ch AND l_end_ch
			AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
							WHERE	TRUNC(TO_DATE(A.startrec,'hh24:mi dd/mm/rr'))= B.date_time)
			AND 	TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))>=p_sdate
			AND		TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))<=p_edate
			AND		(hhmm>l_stime OR hhmm='0000');

		ELSE

			SELECT
			SUM(cl1)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
			SUM(cl2)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
			SUM(cl3)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
			SUM(cl4)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
			SUM(cl5+cl6+cl7+cl8+cl9+cl10+cl11+cl12+cl13)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr')))
			INTO	l_motorcycle,l_car_taxi,l_lgv,l_bus,l_hgv
			FROM	TM_SURVEY_CLASS	A
			WHERE	site_id=p_site_id
			AND		TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))>=p_sdate
			AND		TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))<=p_edate
			AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
								WHERE	TRUNC(TO_DATE(A.startrec,'hh24:mi dd/mm/rr'))= B.date_time)
			AND		hhmm> l_stime
			AND		hhmm<=l_etime
			AND		CHANNEL BETWEEN l_st_ch AND l_end_ch;

		END IF;

        --speed??? is it from TM_SURVEY_SPEED?

		INSERT INTO TP_MIDBLOCK_TRAFFIC_COUNT(time_period,car,taxi,car_taxi,
		motorcycle,lgv,hgv,bus,bus_hgv,vhgv,seq_no)
		VALUES(l_stime_period||'-'||l_etime_period,NULL,NULL,l_car_taxi,
		l_motorcycle,l_lgv,l_hgv,l_bus,NULL,NULL,l_time+1);

	END LOOP;

END IF;

--summarize the count
--0700-900
INSERT INTO TP_MIDBLOCK_TRAFFIC_COUNT(time_period,car,taxi,car_taxi,motorcycle,
lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no)
SELECT '07:00-09:00',SUM(car),SUM(taxi),SUM(car_taxi),SUM(motorcycle),
SUM(lgv),SUM(hgv),SUM(bus),SUM(bus_hgv),SUM(vhgv),AVG(speed),97
FROM TP_MIDBLOCK_TRAFFIC_COUNT
WHERE time_period BETWEEN '07:00' AND '09:00';
--WHERE substr(time_period,1,5) >= '07:00' AND substr(time_period,7,11) <= '09:00';

COMMIT;
--0900-1700
INSERT INTO TP_MIDBLOCK_TRAFFIC_COUNT(time_period,car,taxi,car_taxi,motorcycle,
lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no)
SELECT '09:00-17:00',SUM(car),SUM(taxi),SUM(car_taxi),SUM(motorcycle),
SUM(lgv),SUM(hgv),SUM(bus),SUM(bus_hgv),SUM(vhgv),AVG(speed),98
FROM TP_MIDBLOCK_TRAFFIC_COUNT
WHERE time_period BETWEEN '09:00' AND '17:00';

COMMIT;

--1700-1900
INSERT INTO TP_MIDBLOCK_TRAFFIC_COUNT(time_period,car,taxi,car_taxi,motorcycle,
lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no)
SELECT '17:00-19:00',SUM(car),SUM(taxi),SUM(car_taxi),SUM(motorcycle),
SUM(lgv),SUM(hgv),SUM(bus),SUM(bus_hgv),SUM(vhgv),AVG(speed),99
FROM TP_MIDBLOCK_TRAFFIC_COUNT
WHERE time_period BETWEEN '17:00' AND '19:00';

COMMIT;

--1900-2200
INSERT INTO TP_MIDBLOCK_TRAFFIC_COUNT(time_period,car,taxi,car_taxi,motorcycle,
lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no)
SELECT '19:00-22:00',SUM(car),SUM(taxi),SUM(car_taxi),SUM(motorcycle),
SUM(lgv),SUM(hgv),SUM(bus),SUM(bus_hgv),SUM(vhgv),AVG(speed),100
FROM TP_MIDBLOCK_TRAFFIC_COUNT
WHERE time_period BETWEEN '19:00' AND '22:00';

COMMIT;

--0000-2400
INSERT INTO TP_MIDBLOCK_TRAFFIC_COUNT(time_period,car,taxi,car_taxi,motorcycle,
lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no)
SELECT '00:00-24:00',SUM(car),SUM(taxi),SUM(car_taxi),SUM(motorcycle),
SUM(lgv),SUM(hgv),SUM(bus),SUM(bus_hgv),SUM(vhgv),AVG(speed),101
FROM TP_MIDBLOCK_TRAFFIC_COUNT
WHERE (time_period BETWEEN '00:00' AND '24:00')
AND time_period NOT IN ('07:00-09:00','09:00-17:00','17:00-19:00','19:00-22:00');

COMMIT;

--for ERP Rate Calculation 
IF p_gantry_id IS NOT NULL THEN 

    BEGIN
        --get zone
        SELECT ZONE INTO l_zone
        FROM ERP_OSTN
        WHERE ostn_id=p_gantry_id;

        --determine rate effective date in table ERP_TABLE or OLD_ERP_RATE

        SELECT	MAX(eff_start_date) INTO l_eff_date1
        FROM	ERP_RATE
        WHERE	day_type_id=1
        AND 	ZONE=l_zone
        AND 	eff_start_date<=p_edate;

        IF l_eff_date1 IS NULL THEN
            SELECT MAX(eff_start_date) INTO l_eff_date2
            FROM OLD_ERP_RATE
            WHERE day_type_id=1
            AND ZONE=l_zone
            AND eff_start_date<=p_edate
            AND eff_end_date>=p_edate;
        END IF;

        FOR l_time IN 0..95 LOOP

            l_stime_period:=LPAD(TRUNC(l_time/4),2,0)||':'||LPAD(MOD(l_time*15,60),2,0);
            l_etime_period:=LPAD(TRUNC((l_time+1)/4),2,0)||':'||LPAD(MOD((l_time+1)*15,60),2,0);

            l_car_rate:=NULL;
            l_lgv_rate:=NULL;
            l_taxi_rate:=NULL;
            l_motorcycle_rate:=NULL;
            l_hgv_rate:=NULL;
            l_vhgv_rate:=NULL;

            IF l_eff_date1 IS NOT NULL THEN
                    FOR cAmt IN (SELECT vcc,chrg_amt
                                FROM	ERP_RATE
                                WHERE 	l_time*15+7>TO_CHAR(start_time,'hh24')*60+TO_CHAR(start_time,'mi')
                                AND 	l_time*15+7<TO_CHAR(end_time,'hh24')*60+TO_CHAR(end_time,'mi')
                                AND 	day_type_id=1
                                AND		ZONE=l_zone) LOOP

                            IF cAmt.vcc=102 THEN
                                l_car_rate:=cAmt.chrg_amt;
                            ELSIF cAmt.vcc=104 THEN
                                l_lgv_rate:=cAmt.chrg_amt;
                            ELSIF cAmt.vcc=105 THEN
                                l_taxi_rate:=cAmt.chrg_amt;
                            ELSIF cAmt.vcc=107 THEN
                                l_motorcycle_rate:=cAmt.chrg_amt;
                            ELSIF cAmt.vcc=151 THEN
                                l_hgv_rate:=cAmt.chrg_amt;
                            ELSIF cAmt.vcc=201 THEN
                                l_vhgv_rate:=cAmt.chrg_amt;
                            END IF;
                    END LOOP;

                ELSIF l_eff_date2 IS NOT NULL THEN

                        FOR cAmt IN (SELECT vcc,chrg_amt
                                    FROM	old_erp_rate
                                    WHERE 	l_time*15+7>TO_CHAR(start_time,'hh24')*60+TO_CHAR(start_time,'mi')
                                    AND 	l_time*15+7<TO_CHAR(end_time,'hh24')*60+TO_CHAR(end_time,'mi')
                                    AND 	day_type_id=1
                                    AND		ZONE=l_zone
                                    AND	 	eff_start_date=l_eff_date2) LOOP

                            IF cAmt.vcc=102 	THEN
                                l_car_rate:=cAmt.chrg_amt;
                            ELSIF cAmt.vcc=104 THEN
                                l_lgv_rate:=cAmt.chrg_amt;
                            ELSIF cAmt.vcc=105 THEN
                                l_taxi_rate:=cAmt.chrg_amt;
                            ELSIF cAmt.vcc=107 THEN
                                l_motorcycle_rate:=cAmt.chrg_amt;
                            ELSIF cAmt.vcc=151 THEN
                                l_hgv_rate:=cAmt.chrg_amt;
                            ELSIF cAmt.vcc=201 THEN
                                l_vhgv_rate:=cAmt.chrg_amt;
                            END IF;

                        END LOOP;

                END IF;

                INSERT INTO TP_MIDBLOCK_TRAFFIC_ERP(time_period,car,taxi,car_taxi,motorcycle,lgv,hgv,bus,bus_hgv,vhgv)
                VALUES(l_stime_period||'-'||l_etime_period,l_car_rate,l_taxi_rate,NULL,l_motorcycle_rate,
                l_lgv_rate,l_hgv_rate,NULL,NULL,l_vhgv_rate);

        END LOOP;

        EXCEPTION
        WHEN NO_DATA_FOUND THEN
        NULL;

    END;

END IF; 

COMMIT;

  -- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_TP_MIDBLOCK_TRAFFIC_COUNT','SP: Traffic Planning Count','PARAMETERS: Euip: '||p_equip_id||', Gantry: '||p_gantry_id||', Site ID: '||p_site_id||', Dir: '||p_dir||', Start Date: '||p_sdate||', End Date: '||p_edate||', Data Source: '||p_d_selected, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN OTHERS THEN
  err_num := SQLCODE;
    err_msg := SUBSTR(SQLERRM, 1, 300);

  INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
  VALUES('SP_TP_MIDBLOCK_TRAFFIC_COUNT','Runtime Error',' Err Number:'||TO_CHAR(err_num)||
  ' Error Message:'||err_msg,SYSDATE);
  
  COMMIT;
  
END SP_TP_MIDBLOCK_TRAFFIC_COUNT; 

/
--------------------------------------------------------
--  DDL for Procedure SP_TP42_TRAFFICOUNT
--------------------------------------------------------
set define off;

  CREATE OR REPLACE PROCEDURE "DBO"."SP_TP42_TRAFFICOUNT" (
p_equip_id	 	IN 	VARCHAR2,
p_gantry_id		IN	VARCHAR2,
p_site_id		IN 	VARCHAR2,
p_dir			IN 	VARCHAR2,
p_sdate	  	 	IN	DATE,
p_edate			IN	DATE,
p_d_selected 	IN 	VARCHAR2) IS

/******************************************************************************
   NAME:       SP_TP42_TRAFFICOUNT
   PURPOSE:    Traffic Count Information

   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        01/02/2004  Liu Dong Shan    Create this procedure for calling by .
   			  			  	  	   		   by user report		  	   			 
   
   PARAMETERS:
   INPUT:
   OUTPUT:
   CALLED BY:
   CALLS:
   EXAMPLE USE:  
   LIMITATIONS:
   ALGORITHM:
   NOTES:


*********************************************************************************/

l_car			NUMBER;
l_taxi			NUMBER;
l_car_taxi		NUMBER;
l_motorcycle	NUMBER;
l_lgv			NUMBER;
l_hgv			NUMBER;
l_bus			NUMBER;
l_bus_hgv		NUMBER;
l_vhgv			NUMBER;
l_speed			NUMBER;

l_str			VARCHAR2(400);	

l_start_pos		INT;
l_end_pos		INT;

l_routecode		VARCHAR2(5);
l_err_num		NUMBER;
l_err_msg 		VARCHAR2(300);

l_link_id		NUMBER(9);
l_time			INT;
l_stime_period	VARCHAR2(5);
l_etime_period	VARCHAR2(5);

l_stime			VARCHAR2(5);
l_etime			VARCHAR2(5);

l_zone			VARCHAR2(10);
l_eff_date1 	DATE;
l_eff_date2 	DATE;
			
l_car_rate			 NUMBER;
l_taxi_rate			 NUMBER;
l_car_taxi_rate		 NUMBER;
l_motorcycle_rate 	 NUMBER;
l_lgv_rate			 NUMBER;
l_hgv_rate			 NUMBER;
l_bus_rate			 NUMBER;
l_bus_hgv_rate		 NUMBER;
l_vhgv_rate			 NUMBER;

l_day				 DATE;	
l_channels			 VARCHAR2(10);
l_st_ch 			 NUMBER;
l_end_ch			 NUMBER;
err_num NUMBER; 
err_msg VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
BEGIN

perfStart := LOCALTIMESTAMP;

EXECUTE IMMEDIATE 'truncate table tm_data_buffer1';
EXECUTE IMMEDIATE 'truncate table tm_data_buffer3';

--get wanted date into tm_data_buffer3
l_day:=p_sdate;
WHILE (l_day BETWEEN p_sdate AND p_edate) LOOP
 	IF Erp.VERIFY_DAY(l_day,NULL,p_d_selected)=TRUE THEN
	   INSERT INTO TM_DATA_BUFFER3(date_time) VALUES(l_day);
	END IF;
	l_day:=l_day+1;
END LOOP;

commit;
									   

  --for EMAS  
  IF p_equip_id IS NOT NULL THEN
  
    BEGIN
      --get link id by p_equip_id
      SELECT link_id INTO l_link_id
      FROM EMAS_EQUIP_MAPPING
      WHERE equip_id=p_equip_id;

      --fetch useful data into temporary data buffer for speeding up calculation 
      INSERT /* +append */ INTO TM_DATA_BUFFER1(link_id,date_time,cl1,cl2,cl3,cl4,cl5,speed) 
      SELECT	link_id,date_time,flow1,flow2,flow3,flow4,flow5,speed 
      FROM 	HIST_EMAS_TRAFFIC_MEASURE A
      WHERE	date_time >p_sdate
      AND		date_time<=p_edate+1
      AND		link_id=l_link_id
      AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B 
              WHERE TRUNC(A.date_time)= B.date_time);
      
      COMMIT;
  
      
      FOR l_time IN 0..95 LOOP  
  
        l_stime_period:=LPAD(TRUNC(l_time/4),2,0)||':'||LPAD(MOD(l_time*15,60),2,0);
        l_etime_period:=LPAD(TRUNC((l_time+1)/4),2,0)||':'||LPAD(MOD((l_time+1)*15,60),2,0);	
                
        IF l_time=95 THEN
          SELECT	SUM(cl1)/12/COUNT(DISTINCT TRUNC(date_time)),
              SUM(cl2)/12/COUNT(DISTINCT TRUNC(date_time)),
              SUM(cl3)/12/COUNT(DISTINCT TRUNC(date_time)),
              SUM(cl4)/12/COUNT(DISTINCT TRUNC(date_time)),
              SUM(cl5)/12/COUNT(DISTINCT TRUNC(date_time)),
              AVG(speed)
          INTO 	l_motorcycle,l_car_taxi,l_lgv,l_bus_hgv,l_vhgv,l_speed
          FROM 	TM_DATA_BUFFER1
          WHERE	TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
          OR		TO_CHAR(date_time,'hh24:mi:ss')='00:00:00';
                  
        ELSE
        
          SELECT	SUM(cl1)/12/COUNT(DISTINCT TRUNC(date_time)),
              SUM(cl2)/12/COUNT(DISTINCT TRUNC(date_time)),
              SUM(cl3)/12/COUNT(DISTINCT TRUNC(date_time)),
              SUM(cl4)/12/COUNT(DISTINCT TRUNC(date_time)),
              SUM(cl5)/12/COUNT(DISTINCT TRUNC(date_time)),
              AVG(speed)
          INTO 	l_motorcycle,l_car_taxi,l_lgv,l_bus_hgv,l_vhgv,l_speed
          FROM 	TM_DATA_BUFFER1
          WHERE	TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
          AND		TO_CHAR(date_time,'hh24:mi:ss')<=l_etime_period||':00';
        
        END IF;
        
        --no data from database for the four fields	
        l_car:=NULL;
        l_taxi:=NULL;
        l_hgv:=NULL;
        l_bus:=NULL;
        
        INSERT INTO TP42(time_period,car,taxi,car_taxi,motorcycle,
        lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no) 
        VALUES(l_stime_period||'-'||l_etime_period,NULL,NULL,l_car_taxi,
        l_motorcycle,l_lgv,NULL,NULL,l_bus_hgv,l_vhgv,l_speed,l_time+1);
  
      END LOOP;
      
      EXCEPTION
      WHEN NO_DATA_FOUND THEN
      NULL;
      
    END;
  
  --for ERP  
  ELSIF p_gantry_id IS NOT NULL THEN
  
    BEGIN
      --get link id by p_equip_id
      SELECT link_id INTO l_link_id
      FROM ERP_LINK_MAPPING
      WHERE os_id=p_gantry_id;
      
      /*
      --fetch useful data into temporary data buffer for speeding up calculation 
      INSERT INTO TM_DATA_BUFFER2(link_id,date_time,speed) 
      SELECT	link_id,date_time,speed 
      FROM 	HIST_ERP_TRAFFIC_MEASURE A
      WHERE	link_id=l_link_id
      AND		date_time >p_sdate
      AND		date_time<=p_edate+1
      AND 	NOT EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B 
                  WHERE TRUNC(A.date_time)= B.date_time);
      */
                  
      --the data may be retrieved first into temporary table before doing below calculation
      --from table hist_erp_count		
      FOR l_time IN 0..95 LOOP  
  
        l_stime_period:=LPAD(TRUNC(l_time/4),2,0)||':'||LPAD(MOD(l_time*15,60),2,0);
        l_etime_period:=LPAD(TRUNC((l_time+1)/4),2,0)||':'||LPAD(MOD((l_time+1)*15,60),2,0);	
  
        IF l_time=95 THEN
                
          SELECT	SUM(motor_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(car_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(taxi_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(lgv_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(bus_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(hgv_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(vhgv_count)/COUNT(DISTINCT TRUNC(date_time))
          INTO 	l_motorcycle,l_car,l_taxi,l_lgv,l_bus,l_hgv,l_vhgv
          FROM 	HIST_ERP_COUNT A
          WHERE 	link_id=l_link_id	
          AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B 
                    WHERE TRUNC(A.date_time)= B.date_time)
          AND		(	date_time >=p_sdate	
                AND TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
              OR	date_time >p_sdate
                AND	TO_CHAR(date_time,'hh24:mi:ss')='00:00:00')
          AND		date_time<=p_edate+1;
    
          SELECT	AVG(speed)
          INTO 	l_speed
          FROM 	HIST_ERP_TRAFFIC_MEASURE A
          WHERE	link_id=l_link_id
          AND 	(	date_time>=p_sdate	
                AND TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
              OR	date_time>p_sdate	
                AND	TO_CHAR(date_time,'hh24:mi:ss')='00:00:00')
          AND 	date_time<=p_edate+1							  
          AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B 
                    WHERE TRUNC(A.date_time)= B.date_time);
   
        ELSE
  
          SELECT	SUM(motor_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(car_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(taxi_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(lgv_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(bus_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(hgv_count)/COUNT(DISTINCT TRUNC(date_time)),
              SUM(vhgv_count)/COUNT(DISTINCT TRUNC(date_time))
          INTO 	l_motorcycle,l_car,l_taxi,l_lgv,l_bus,l_hgv,l_vhgv
          FROM 	HIST_ERP_COUNT A
          WHERE 	link_id=l_link_id
          AND 	date_time>=p_sdate
          AND 	date_time<=p_edate+1
          AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B 
                    WHERE TRUNC(A.date_time)= B.date_time)
          AND 	TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
          AND		TO_CHAR(date_time,'hh24:mi:ss')<=l_etime_period||':00';
    
          SELECT	AVG(speed)
          INTO 	l_speed
          FROM 	HIST_ERP_TRAFFIC_MEASURE A
          WHERE	link_id=l_link_id
          AND 	date_time>=p_sdate
          AND 	date_time<=p_edate+1							  
          AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B 
                    WHERE TRUNC(A.date_time)= B.date_time)
          AND 	TO_CHAR(date_time,'hh24:mi:ss')>l_stime_period||':00'
          AND		TO_CHAR(date_time,'hh24:mi:ss')<=l_etime_period||':00';
        
        
        END IF;
          
        INSERT INTO TP42(time_period,car,taxi,car_taxi,motorcycle,
        lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no) 
        VALUES(l_stime_period||'-'||l_etime_period,l_car,l_taxi,NULL,
        l_motorcycle,l_lgv,l_hgv,l_bus,NULL,l_vhgv,l_speed,l_time+1);
  
      END LOOP;
  
      EXCEPTION
      WHEN NO_DATA_FOUND THEN
      NULL;
      
    END;
  
  --for Arterial Road
  ELSIF p_site_id IS NOT NULL THEN
    
    BEGIN
      IF p_dir=1 THEN
        SELECT channels1 INTO l_channels 
        FROM TP42_COUNT_SITES
        WHERE site_id=p_site_id;
      ELSIF p_dir=2 THEN
        SELECT channels2 INTO l_channels 
        FROM TP42_COUNT_SITES
        WHERE site_id=p_site_id;
      END IF;
      
      EXCEPTION
      WHEN NO_DATA_FOUND THEN
      l_channels:=NULL;
  
    END;
        
    l_st_ch:=SUBSTR(l_channels,3,1);
    
    --SELECT	DECODE(SUBSTR(l_channels,6,1),NULL,l_st_ch)
  
    SELECT	SUBSTR(l_channels,6,1) --,NULL,l_st_ch)
    INTO	l_end_ch
    FROM	dual;
    
    IF l_end_ch IS NULL THEN
       l_end_ch:=l_st_ch;
    END IF;
    
    --dbms_output.put_line(l_st_ch);
    --dbms_output.put_line(l_end_ch);
    
    
    FOR l_time IN 0..95 LOOP  
  
      l_stime_period:=LPAD(TRUNC(l_time/4),2,0)||':'||LPAD(MOD(l_time*15,60),2,0);
      l_etime_period:=LPAD(TRUNC((l_time+1)/4),2,0)||':'||LPAD(MOD((l_time+1)*15,60),2,0);	
      
      l_stime:=LPAD(TRUNC(l_time/4),2,0)||LPAD(MOD(l_time*15,60),2,0);
      l_etime:=LPAD(TRUNC((l_time+1)/4),2,0)||LPAD(MOD((l_time+1)*15,60),2,0);	
          
      --the class data in table tm_survey_class must not be null,
      --otherwise this select sentence has to be modified (refer to above code) 
      IF l_time=95 THEN
      
        SELECT	
        SUM(cl1)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
        SUM(cl2)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
        SUM(cl3)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
        SUM(cl4)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
        SUM(cl5+cl6+cl7+cl8+cl9+cl10+cl11+cl12+cl13)/
        COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr')))
        INTO	l_motorcycle,l_car_taxi,l_lgv,l_bus,l_hgv
        FROM	TM_SURVEY_CLASS	A
        WHERE	site_id=p_site_id
        AND		CHANNEL BETWEEN l_st_ch AND l_end_ch 
        AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B 
                WHERE	TRUNC(TO_DATE(A.startrec,'hh24:mi dd/mm/rr'))= B.date_time)
        AND 	TO_DATE(startrec,'hh24:mi dd/mm/rr')>=p_sdate 
        AND		TO_DATE(startrec,'hh24:mi dd/mm/rr')<=p_edate 
        AND		(hhmm>l_stime OR hhmm='0000');
  
      ELSE
        
        SELECT	
        SUM(cl1)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
        SUM(cl2)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
        SUM(cl3)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
        SUM(cl4)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr'))),
        SUM(cl5+cl6+cl7+cl8+cl9+cl10+cl11+cl12+cl13)/COUNT(DISTINCT TRUNC(TO_DATE(startrec,'hh24:mi dd/mm/rr')))
        INTO	l_motorcycle,l_car_taxi,l_lgv,l_bus,l_hgv
        FROM	TM_SURVEY_CLASS	A
        WHERE	site_id=p_site_id
        AND		TO_DATE(startrec,'hh24:mi dd/mm/rr')>=p_sdate 
        AND		TO_DATE(startrec,'hh24:mi dd/mm/rr')<=p_edate 
        AND 	EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B 
                  WHERE	TRUNC(TO_DATE(A.startrec,'hh24:mi dd/mm/rr'))= B.date_time)
        AND		hhmm> l_stime
        AND		hhmm<=l_etime
        AND		CHANNEL BETWEEN l_st_ch AND l_end_ch; 
  
      END IF;
        
          --speed??? is it from TM_SURVEY_SPEED?
                
      INSERT INTO TP42(time_period,car,taxi,car_taxi,
      motorcycle,lgv,hgv,bus,bus_hgv,vhgv,seq_no) 
      VALUES(l_stime_period||'-'||l_etime_period,NULL,NULL,l_car_taxi,
      l_motorcycle,l_lgv,l_hgv,l_bus,NULL,NULL,l_time+1);
  
    END LOOP;
  
  END IF;

--summarize the count
--0700-900
INSERT INTO TP42(time_period,car,taxi,car_taxi,motorcycle,
lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no) 
SELECT '07:00-09:00',SUM(car),SUM(taxi),SUM(car_taxi),SUM(motorcycle),
SUM(lgv),SUM(hgv),SUM(bus),SUM(bus_hgv),SUM(vhgv),AVG(speed),97
FROM TP42 
WHERE time_period BETWEEN '07:00' AND '09:00';
		
--0900-1700
INSERT INTO TP42(time_period,car,taxi,car_taxi,motorcycle,
lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no) 
SELECT '09:00-17:00',SUM(car),SUM(taxi),SUM(car_taxi),SUM(motorcycle),
SUM(lgv),SUM(hgv),SUM(bus),SUM(bus_hgv),SUM(vhgv),AVG(speed),98
FROM TP42 
WHERE time_period BETWEEN '09:00' AND '17:00';

--1700-1900
INSERT INTO TP42(time_period,car,taxi,car_taxi,motorcycle,
lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no) 
SELECT '17:00-19:00',SUM(car),SUM(taxi),SUM(car_taxi),SUM(motorcycle),
SUM(lgv),SUM(hgv),SUM(bus),SUM(bus_hgv),SUM(vhgv),AVG(speed),99
FROM TP42 
WHERE time_period BETWEEN '17:00' AND '19:00';

--1900-2200
INSERT INTO TP42(time_period,car,taxi,car_taxi,motorcycle,
lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no) 
SELECT '19:00-22:00',SUM(car),SUM(taxi),SUM(car_taxi),SUM(motorcycle),
SUM(lgv),SUM(hgv),SUM(bus),SUM(bus_hgv),SUM(vhgv),AVG(speed),100
FROM TP42 
WHERE time_period BETWEEN '19:00' AND '22:00';

--0000-2400
INSERT INTO TP42(time_period,car,taxi,car_taxi,motorcycle,
lgv,hgv,bus,bus_hgv,vhgv,speed,seq_no) 
SELECT '00:00-24:00',SUM(car),SUM(taxi),SUM(car_taxi),SUM(motorcycle),
SUM(lgv),SUM(hgv),SUM(bus),SUM(bus_hgv),SUM(vhgv),AVG(speed),101
FROM TP42 
WHERE (time_period BETWEEN '00:00' AND '24:00')
AND time_period NOT IN ('07:00-09:00','09:00-17:00','17:00-19:00','19:00-22:00');


--for ERP Rate Calculation

BEGIN		
	--get zone
	SELECT ZONE INTO l_zone
	FROM ERP_OSTN
	WHERE ostn_id=p_gantry_id;
 			
	--determine rate effective date in table ERP_TABLE or OLD_ERP_RATE
			
	SELECT	MAX(eff_start_date) INTO l_eff_date1 
	FROM	ERP_RATE 
	WHERE	day_type_id=1 
	AND 	ZONE=l_zone
	AND 	eff_start_date<=p_edate;
						
	IF l_eff_date1 IS NULL THEN
		SELECT MAX(eff_start_date) INTO l_eff_date2
		FROM OLD_ERP_RATE
		WHERE day_type_id=1 
		AND ZONE=l_zone
		AND eff_start_date<=p_edate
		AND eff_end_date>=p_edate;
	END IF;
			
	FOR l_time IN 0..95 LOOP  

		l_stime_period:=LPAD(TRUNC(l_time/4),2,0)||':'||LPAD(MOD(l_time*15,60),2,0);
		l_etime_period:=LPAD(TRUNC((l_time+1)/4),2,0)||':'||LPAD(MOD((l_time+1)*15,60),2,0);	

		l_car_rate:=NULL;
		l_lgv_rate:=NULL;
		l_taxi_rate:=NULL;
		l_motorcycle_rate:=NULL;
		l_hgv_rate:=NULL;
		l_vhgv_rate:=NULL;
		
		IF l_eff_date1 IS NOT NULL THEN
				FOR cAmt IN (SELECT vcc,chrg_amt 
							FROM	ERP_RATE
							WHERE 	l_time*15+7>TO_CHAR(start_time,'hh24')*60+TO_CHAR(start_time,'mi') 
							AND 	l_time*15+7<TO_CHAR(end_time,'hh24')*60+TO_CHAR(end_time,'mi')
							AND 	day_type_id=1
							AND		ZONE=l_zone) LOOP
				
						IF cAmt.vcc=102 THEN
							l_car_rate:=cAmt.chrg_amt;
						ELSIF cAmt.vcc=104 THEN
							l_lgv_rate:=cAmt.chrg_amt;
						ELSIF cAmt.vcc=105 THEN
							l_taxi_rate:=cAmt.chrg_amt;
						ELSIF cAmt.vcc=107 THEN
							l_motorcycle_rate:=cAmt.chrg_amt;
						ELSIF cAmt.vcc=151 THEN
							l_hgv_rate:=cAmt.chrg_amt;
						ELSIF cAmt.vcc=201 THEN
							l_vhgv_rate:=cAmt.chrg_amt;
						END IF;
				END LOOP;
											
			ELSIF l_eff_date2 IS NOT NULL THEN
				
					FOR cAmt IN (SELECT vcc,chrg_amt 
								FROM	old_erp_rate
								WHERE 	l_time*15+7>TO_CHAR(start_time,'hh24')*60+TO_CHAR(start_time,'mi') 
								AND 	l_time*15+7<TO_CHAR(end_time,'hh24')*60+TO_CHAR(end_time,'mi')
								AND 	day_type_id=1
								AND		ZONE=l_zone
								AND	 	eff_start_date=l_eff_date2) LOOP
					
						IF cAmt.vcc=102 	THEN
							l_car_rate:=cAmt.chrg_amt;
						ELSIF cAmt.vcc=104 THEN
							l_lgv_rate:=cAmt.chrg_amt;
						ELSIF cAmt.vcc=105 THEN
							l_taxi_rate:=cAmt.chrg_amt;
						ELSIF cAmt.vcc=107 THEN
							l_motorcycle_rate:=cAmt.chrg_amt;
						ELSIF cAmt.vcc=151 THEN
							l_hgv_rate:=cAmt.chrg_amt;
						ELSIF cAmt.vcc=201 THEN
							l_vhgv_rate:=cAmt.chrg_amt;
						END IF;

					END LOOP;

			END IF;	
			
			INSERT INTO TP42_ERP(time_period,car,taxi,car_taxi,motorcycle,lgv,hgv,bus,bus_hgv,vhgv) 
			VALUES(l_stime_period||'-'||l_etime_period,l_car_rate,l_taxi_rate,NULL,l_motorcycle_rate,
			l_lgv_rate,l_hgv_rate,NULL,NULL,l_vhgv_rate);
			
			--WHEN OTHERS THEN
			--dbms_output.put_line(l_zone);
			--dbms_output.put_line(l_time);
			
			--INSERT INTO TP42_ERP(time_period,car,taxi,car_taxi,
			--motorcycle,lgv,hgv,bus,bus_hgv,vhgv) 
			--VALUES(l_stime_period||'-'||l_etime_period,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);
					
				
	END LOOP; 
	
	EXCEPTION
	WHEN NO_DATA_FOUND THEN
	NULL;	  
	
END;

--COMMIT; 

  -- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('Sp_Tp42_Trafficount','SP: Traffic Planning Count','PARAMETERS: Euip: '||p_equip_id||', Gantry: '||p_gantry_id||', Site ID: '||p_site_id||', Dir: '||p_dir||', Start Date: '||p_sdate||', End Date: '||p_edate||', Data Source: '||p_d_selected, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN OTHERS THEN
  err_num := SQLCODE;
    err_msg := SUBSTR(SQLERRM, 1, 300);

  INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
  VALUES('Sp_Tp42_Trafficount','Runtime Error',' Err Number:'||TO_CHAR(err_num)||
  ' Error Message:'||err_msg,SYSDATE);
  
  COMMIT;
  
END Sp_Tp42_Trafficount;

/
