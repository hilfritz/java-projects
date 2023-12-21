--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package Body EA_OPE
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE BODY "DBO"."EA_OPE" AS

PROCEDURE SP_EA_OPE_JOB IS --start all the procedures 
Rpt_Mon CHAR(6);
BEGIN

SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO Rpt_Mon FROM dual;
SP_EA_OPE01(Rpt_Mon);
SP_EA_OPE02(Rpt_Mon);
SP_EA_OPE03(Rpt_Mon);
SP_EA_OPE04(Rpt_Mon);
SP_EA_OPE05(Rpt_Mon);
SP_EA_OPE06(Rpt_Mon);
SP_EA_OPE07(Rpt_Mon); 
SP_EA_OPE08(Rpt_Mon);

END SP_EA_OPE_JOB; 

PROCEDURE SP_EA_OPE (Rpt_Mon IN VARCHAR2) IS --start all the procedures 
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
BEGIN

-- Get Start Log Time
perfStart := LOCALTIMESTAMP;

SP_EA_OPE01(Rpt_Mon);
SP_EA_OPE02(Rpt_Mon);
SP_EA_OPE03(Rpt_Mon);
SP_EA_OPE04(Rpt_Mon);
SP_EA_OPE05(Rpt_Mon);
SP_EA_OPE06(Rpt_Mon);
SP_EA_OPE07(Rpt_Mon); 
SP_EA_OPE08(Rpt_Mon);

perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_EA_OPE','SP:EMAS Arterial Operational JOB','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
 WHEN NO_DATA_FOUND THEN
 NULL;
 WHEN OTHERS THEN
  err_num := SQLCODE;
    err_msg := SUBSTR(SQLERRM, 1, 300);

  INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
  VALUES('SP_EA_OPE','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
  ' Error Message:'||err_msg,SYSDATE);

  COMMIT;

END SP_EA_OPE;
------------------------------------------------------------------------------------------------------------------

PROCEDURE SP_EA_OPE01(Rpt_Mon IN VARCHAR2) IS--prepare data 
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
Delete_Month_Data(Rpt_Mon,'EA_OPE01');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);

--for each corridor
  FOR cEWAY IN (SELECT distinct eac_desc, eac_id FROM eac_config) LOOP
	--initialize for each open expressway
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

	FOR cIR IN (SELECT hist_ir.ir_id,hist_ir.TYPE     
              FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a  
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
               AND hist_ir.start_time>=start_date 
                    AND hist_ir.start_time<end_date 
                    AND hist_ir.TYPE IN (0,3,14) 
                    ) LOOP

		IF cIR.TYPE=0 THEN--accident
		   FOR cCOUNT IN (SELECT towed_veh_cat FROM HIST_TOW WHERE ir_id=cIR.ir_id) LOOP 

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
		   FOR cCOUNT IN (SELECT a.towed_veh_cat,b.breakdown_type FROM HIST_TOW a,HIST_IR_BREAKDOWN b
		   	   WHERE b.ir_id=cIR.ir_id AND b.ir_id=a.ir_id) LOOP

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
		   FOR cCOUNT IN (SELECT towed_veh_cat FROM HIST_TOW WHERE ir_id=cIR.ir_id) LOOP
       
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
	INSERT INTO EA_OPE01 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (Rpt_Mon,cEWAY.eac_desc,m_me,m_ft,m_np,m_acc,m_una,m_oth,0);
	--car/taxi record
	INSERT INTO EA_OPE01 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (Rpt_Mon,cEWAY.eac_desc,c_me,c_ft,c_np,c_acc,c_una,c_oth,1);
	--van(goods) record
	INSERT INTO EA_OPE01 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (Rpt_Mon,cEWAY.eac_desc,v_me,v_ft,v_np,v_acc,v_una,v_oth,2);
	--pickup records
	INSERT INTO EA_OPE01 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (Rpt_Mon,cEWAY.eac_desc,p_me,p_ft,p_np,p_acc,p_una,p_oth,3);
	--heavy truck record
	INSERT INTO EA_OPE01 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (Rpt_Mon,cEWAY.eac_desc,t_me,t_ft,t_np,t_acc,t_una,t_oth,4);
	--bus record
	INSERT INTO EA_OPE01 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (Rpt_Mon,cEWAY.eac_desc,b_me,b_ft,b_np,b_acc,b_una,b_oth,5);

	COMMIT;
END LOOP;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_EA_OPE01','SP:EMAS Arterial Operational Report 1','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_EA_OPE01','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;
      
END SP_EA_OPE01;
-----------------------------------------------------------------------------------------------

PROCEDURE SP_EA_OPE02(Rpt_Mon IN VARCHAR2) IS--prepare data 
start_date			DATE;
end_date			DATE;
no_bkdn_case		 NUMBER;
no_acc_case			 NUMBER;
no_minor			 NUMBER;
no_injury			 NUMBER;
no_fatal			 NUMBER;

ms_date				DATE;
me_date				DATE;
--bkdn_rate			 NUMBER(5,2);
--acc_rate			 NUMBER(5,2);
--mon_day				 DATE;

i				NUMBER;
--week_count			 NUMBER;
--mil_km_travelled	 NUMBER(9,2);
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(Rpt_Mon,'EA_OPE02');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
--for each corridor
FOR cEWAY IN (SELECT distinct eac_desc, eac_id FROM eac_config) LOOP
  --initialize for each open expressway
  no_minor:=0;
  no_injury:=0;
  no_fatal:=0;
  no_bkdn_case:=0;no_acc_case:=0;
  
  SELECT COUNT(*) INTO no_bkdn_case FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a  
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
              and hist_ir.start_time>=start_date AND hist_ir.start_time<end_date AND hist_ir.TYPE IN (3,14); 
      
  --total number of accident cases for each open expressway
  SELECT COUNT(*) INTO no_acc_case FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a  
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
              and hist_ir.start_time>=start_date AND hist_ir.start_time<end_date AND hist_ir.TYPE=0;
    
  FOR cACC IN (SELECT b.fatal_no,b.serious_no,b.slight_no FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a,  
              HIST_IR_ACC b  
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
                    AND hist_ir.ir_id=b.ir_id  
                    AND hist_ir.start_time>=start_date 
                    AND hist_ir.start_time<end_date 
                    AND hist_ir.TYPE=0 ) LOOP 
	IF cACC.fatal_no<>0 THEN
	  no_fatal:=no_fatal+1;
	ELSIF (cACC.serious_no<>0 OR cACC.slight_no<>0) THEN
	  no_injury:=no_injury+1;
	ELSE
	  no_minor:=no_minor+1;
	END IF;
  END LOOP;
  /*
    mil_km_travelled:=0;acc_rate:=0;bkdn_rate:=0;total_daily_count:=0;week_count:=0;
     
    SELECT NVL(SUM(ROUND(vol)),0) INTO total_daily_count FROM hist_eac_traffic_measure a, gis_ea_fels_attr b              
    WHERE trim(a.equip_id) = trim(b.eqt_id)    
    AND a.date_time>start_date AND a.date_time<=end_date  
    AND a.measure_type = 2  -- 5 minutes data 
    AND a.lane_id = 0 AND a.lane_type = 9   -- for carriageway 
    AND b.eqt_type = 'det'  
    AND b.eac_code = cEWAY.eac_id;  
  
    mil_km_travelled:=total_daily_count/1000000*365;	  
    
    IF (mil_km_travelled<>0) THEN
      bkdn_rate:=ROUND((no_bkdn_case/mil_km_travelled),2);
      acc_rate:=ROUND((no_acc_case/mil_km_travelled),2);
    ELSE
      bkdn_rate:=0;
      acc_rate:=0;
    END IF;
  
  INSERT INTO EA_OPE02 (yyyymm,eway_name,no_bkdn,no_acc,no_fatal,no_injury,no_minor,bkdn_rate,acc_rate)
    VALUES (Rpt_Mon,cEWAY.eac_desc,no_bkdn_case,no_acc_case,no_fatal,no_injury,no_minor,bkdn_rate,acc_rate); 
    */
  INSERT INTO EA_OPE02 (yyyymm,eway_name,no_bkdn,no_acc,no_fatal,no_injury,no_minor,bkdn_rate,acc_rate)
    VALUES (Rpt_Mon,cEWAY.eac_desc,no_bkdn_case,no_acc_case,no_fatal,no_injury,no_minor,null,null); 
END LOOP;
COMMIT;


-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_EA_OPE02','SP:EMAS Arterial Operational Report 2','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_EA_OPE02','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_EA_OPE02;
------------------------------------------------------------------------------------------------------

PROCEDURE SP_EA_OPE03(Rpt_Mon in VarChar2) IS--prepare data 
no_veh	  			 NUMBER;
no_veh_towed	 	 NUMBER;
no_veh_assist	 	 NUMBER;
clear_time			 NUMBER(9,1);
resp_time			 NUMBER(9,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER;
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER;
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
Delete_Month_Data(Rpt_Mon,'EA_OPE03');


start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each corridor
FOR cEWAY IN (SELECT distinct eac_desc, eac_id FROM eac_config) LOOP  
  --select total number of vehicle attended
  SELECT COUNT(a.ir_id) INTO no_veh_towed  
  FROM HIST_TOW a, HIST_IR b, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a  
              WHERE b.DN_LINK_ID = lnk.LINK_ID AND lower(b.road_name)=lower(a.road_name)   
  AND a.ir_id=b.ir_id 
      AND b.start_time>=start_date 
      AND b.start_time<end_date 
      AND b.TYPE IN (0,3,14) 
      AND a.towing_type = 0 ; 
   
  --select total number of vehicle towed
  SELECT COUNT(a.ir_id) INTO no_veh_assist 
  FROM HIST_TOW a, HIST_IR b, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a  
              WHERE b.DN_LINK_ID = lnk.LINK_ID AND lower(b.road_name)=lower(a.road_name)   
  AND a.ir_id=b.ir_id 
      AND b.start_time>=start_date 
      AND b.start_time<end_date 
      AND b.TYPE IN (0,3,14)  
      AND a.towing_type = 1; 

    no_veh := no_veh_towed + no_veh_assist;

  --init for each expressway
  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0;
  
  FOR cIR IN (SELECT hist_ir.ir_id, hist_ir.dn_point FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a 
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
        AND hist_ir.start_time>=start_date 
        AND hist_ir.start_time<end_date 
        AND hist_ir.TYPE IN (0,3,14)) LOOP   
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	resp_time:=null;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate AND notify_date>dummyDate
	  AND TOWING_TYPE IN (0,1) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  resp_time:=cRESP.rtime;
	  total_resp_time:=total_resp_time+resp_time;
	  no_resp:=no_resp+1;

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
	  --Soon Peng Advised to add assist status on 7 Sep. 04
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
        
        clear_time:=null;
	IF clear_flag THEN
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clear_time;
	  no_clear:=no_clear+1;
          
  END IF;
        
  if resp_flag or clear_flag then             
      INSERT INTO EA_OPE03(yyyymm,eway_name,resp_time,clear_time,dn_point) 
      VALUES (Rpt_Mon,cEWAY.eac_desc,resp_time,clear_time,cIR.dn_point);
  end if;
  END LOOP;
  
  IF no_resp<>0 THEN
    avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  IF no_clear<>0 THEN 
    avg_clear:=ROUND(total_clear_time/no_clear,1);  
  END IF;
  
  INSERT INTO EA_OPE03(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,
    no_resp,no_clear) 
  VALUES (Rpt_Mon,cEWAY.eac_desc,no_veh,no_veh_towed,avg_resp,avg_clear,
  no_resp,no_clear);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_EA_OPE03','SP:EMAS Arterial Operational Report 3','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_EA_OPE03','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_EA_OPE03;
-----------------------------------------------------------------------------------------------------------------

PROCEDURE SP_EA_OPE04(Rpt_Mon IN VARCHAR2) IS--prepare data 
no_veh	  			 NUMBER;
resp_time			 NUMBER(9,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER(9,1);
clear_time			 NUMBER(9,1);
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER(9,1);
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
Delete_Month_Data(Rpt_Mon,'EA_OPE04');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each corridor
FOR cEWAY IN (SELECT distinct eac_desc, eac_id FROM eac_config) LOOP  
  --select total number of vehicle attended
      
  SELECT COUNT(a.ir_id) INTO no_veh 
  FROM HIST_TOW a, HIST_IR b, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a  
              WHERE b.DN_LINK_ID = lnk.LINK_ID AND lower(b.road_name)=lower(a.road_name)   
  AND a.ir_id=b.ir_id 
      AND b.start_time>=start_date 
      AND b.start_time<end_date 
      AND b.TYPE IN (0,3,14)  
      AND a.towing_type=2;

  --init for each expressway
  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0;
  
  FOR cIR IN (SELECT hist_ir.ir_id, hist_ir.dn_point   
              FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a  
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
        AND hist_ir.start_time>=start_date 
        AND hist_ir.start_time<end_date 
                  AND hist_ir.TYPE IN (0,3,14)) LOOP  
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
    resp_flag:=FALSE;
    resp_time:=null;
    FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
      FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate AND notify_date>dummyDate
      AND TOWING_TYPE=2 ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
      resp_flag:=TRUE;
      resp_time:=cRESP.rtime;
      total_resp_time:=total_resp_time+resp_time;
      no_resp:=no_resp+1;
     
      EXIT;
    END LOOP;
	--select clear time (the earliest notify date or the earliest arrival date if notify date is the same
	--the maximum of depart date for each IR)
	i:=0;
	clear_flag:=FALSE;
	m_depart_date:=dummyDate;
        
    FOR cCLEAR IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE FROM HIST_TOW
      WHERE IR_ID=cIR.IR_ID AND DEPART_DATE>dummyDate
      AND ARRI_DATE>dummyDate AND notify_date>dummyDate   
      AND TOWING_TYPE=2 ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
      clear_flag:=TRUE;
      IF i=0 THEN
        m_arri_date:=cCLEAR.ARRI_DATE;
        i:=i+1;
      END IF;
      IF m_depart_date<cCLEAR.DEPART_DATE THEN
         m_depart_date:=cCLEAR.DEPART_DATE;
      END IF;
    END LOOP;
        
        clear_time:=null;
	IF clear_flag THEN
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clear_time;
	  no_clear:=no_clear+1;
	END IF;
        
    if resp_flag or clear_flag then 
        INSERT INTO EA_OPE04(yyyymm,eway_name,resp_time,clear_time,dn_point) 
        VALUES (Rpt_Mon,cEWAY.eac_desc,resp_time,clear_time,cIR.dn_point);
    end if;
        
  END LOOP;
  
  IF no_resp<>0 THEN
      avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  
  IF no_clear<>0 THEN
      avg_clear:=ROUND(total_clear_time/no_clear,1);
  END IF;
  
  INSERT INTO EA_OPE04(yyyymm,eway_name,no_veh,avg_resp_time,avg_clear_time,
    no_resp,no_clear) 
  VALUES (Rpt_Mon,cEWAY.eac_desc,no_veh,avg_resp,avg_clear,
  no_resp,no_clear);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_EA_OPE04','SP:EMAS Arterial Operational Report 4','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_EA_OPE04','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;
END SP_EA_OPE04;
--------------------------------------------------------------------------------------------------------------

PROCEDURE SP_EA_OPE05(Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 236
no_veh	  			 NUMBER;
no_veh_towed	 	 NUMBER;
no_veh_assist	 	 NUMBER;
resp_time			 NUMBER(9,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER(9,1);
clear_time			 NUMBER(9,1);
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER(9,1);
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
Delete_Month_Data(Rpt_Mon,'EA_OPE05');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each corridor
FOR cEWAY IN (SELECT distinct eac_desc, eac_id FROM eac_config) LOOP  
  --select total number of vehicle attended
  
  SELECT COUNT(a.ir_id) INTO no_veh_assist 
  FROM HIST_TOW a, HIST_IR b, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a  
              WHERE b.DN_LINK_ID = lnk.LINK_ID AND lower(b.road_name)=lower(a.road_name)   
  AND a.ir_id=b.ir_id 
      AND b.start_time>=start_date 
      AND b.start_time<end_date 
      AND b.TYPE IN (3,14)   
      AND a.towing_type = 1  
      AND a.towed_veh_cat IN (1,2,3,4);

  --select total number of vehicle towed
  SELECT COUNT(a.ir_id) INTO no_veh_towed 
  FROM HIST_TOW a, HIST_IR b, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a  
              WHERE b.DN_LINK_ID = lnk.LINK_ID AND lower(b.road_name)=lower(a.road_name)   
  AND a.ir_id=b.ir_id 
      AND b.start_time>=start_date 
      AND b.start_time<end_date 
      AND b.TYPE IN (3,14)  
      AND a.towing_type = 0   
      AND a.towed_veh_cat IN (1,2,3,4);
      
      no_veh := no_veh_assist + no_veh_towed;
      
  --init for each expressway
  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0; 
  
  FOR cIR IN (SELECT hist_ir.ir_id, hist_ir.dn_point 
              FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a   
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
        AND hist_ir.start_time>=start_date  
        AND hist_ir.start_time<end_date 
                  AND hist_ir.TYPE IN (3,14)) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	resp_time:=null;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate AND notify_date>dummyDate
	  AND TOWING_TYPE IN (0,1) AND towed_veh_cat IN (1,2,3,4) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  resp_time:=cRESP.rtime;
	  total_resp_time:=total_resp_time+resp_time;
	  no_resp:=no_resp+1;       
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
        
        clear_time := null;
	IF clear_flag THEN
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clear_time;
	  no_clear:=no_clear+1;
	END IF;
        
  if resp_flag or clear_flag then 
      INSERT INTO EA_OPE05(yyyymm,eway_name,resp_time,clear_time,dn_point) 
      VALUES (Rpt_Mon,cEWAY.eac_desc,resp_time,clear_time,cIR.dn_point);  
  end if;
        
  END LOOP;
  
  IF no_resp<>0 THEN
    avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  
  IF no_clear<>0 THEN
    avg_clear:=ROUND(total_clear_time/no_clear,1);
  END IF;
  
  INSERT INTO EA_OPE05(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,
    no_resp,no_clear) 
  VALUES (Rpt_Mon,cEWAY.eac_desc,no_veh,no_veh_towed,avg_resp,avg_clear,
    no_resp,no_clear);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_EA_OPE05','SP:EMAS Arterial Operational Report 5','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_EA_OPE05','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_EA_OPE05;
-----------------------------------------------------------------------------------------------------------------------

PROCEDURE SP_EA_OPE06(Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 237
no_veh	  			 NUMBER;
resp_time			 NUMBER(9,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER(9,1);
clear_time			 NUMBER(9,1);
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER(9,1);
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
Delete_Month_Data(Rpt_Mon,'EA_OPE06');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each corridor
FOR cEWAY IN (SELECT distinct eac_desc, eac_id FROM eac_config) LOOP  
  --select total number of vehicle attended
  SELECT COUNT(a.ir_id) INTO no_veh FROM HIST_TOW a, HIST_IR b, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a  
              WHERE b.DN_LINK_ID = lnk.LINK_ID AND lower(b.road_name)=lower(a.road_name)   
  AND a.ir_id=b.ir_id 
      AND b.start_time>=start_date 
      AND b.start_time<end_date 
      AND b.TYPE IN (3,14) 
      AND a.towing_type=2 
      AND a.towed_veh_cat IN (1,2,3,4); 
  
  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0;
  
  FOR cIR IN (SELECT hist_ir.ir_id, hist_ir.dn_point 
              FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a   
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
        AND hist_ir.start_time>=start_date 
        AND hist_ir.start_time<end_date  
                  AND hist_ir.TYPE IN (3,14)) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	resp_time:=null;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate AND notify_date>dummyDate
	  AND TOWING_TYPE=2 AND towed_veh_cat IN (1,2,3,4) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  resp_time:=cRESP.rtime;
	  total_resp_time:=total_resp_time+resp_time;
	  no_resp:=no_resp+1;

	  EXIT;
	END LOOP;
	--select clear time (the earliest notify date or the earliest arrival date if notify date is the same
	--the maximum of depart date for each IR)
	i:=0;
	clear_flag:=FALSE;
	m_depart_date:=dummyDate;
        
	FOR cCLEAR IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE FROM HIST_TOW
	  WHERE IR_ID=cIR.IR_ID AND DEPART_DATE>dummyDate AND notify_date>dummyDate
	  AND ARRI_DATE>dummyDate AND TOWING_TYPE=2 AND towed_veh_cat IN (1,2,3,4)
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
        
        clear_time :=null;
	IF clear_flag THEN
	  no_clear:=no_clear+1;
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clear_time;
	END IF;
        
  if resp_flag or clear_flag then 
      INSERT INTO EA_OPE06(yyyymm,eway_name,resp_time,clear_time,dn_point) 
      VALUES (Rpt_Mon,cEWAY.eac_desc,resp_time,clear_time,cIR.dn_point);
  end if;
  END LOOP;
  
  IF no_resp<>0 THEN 
    avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  
  IF no_clear<>0 THEN 
    avg_clear:=ROUND(total_clear_time/no_clear,1);
  END IF;
  
  INSERT INTO EA_OPE06(yyyymm,eway_name,no_veh,avg_resp_time,avg_clear_time, 
    no_resp,no_clear) 
  VALUES (Rpt_Mon,cEWAY.eac_desc,no_veh,avg_resp,avg_clear,
    no_resp,no_clear);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_EA_OPE06','SP:EMAS Arterial Operational Report 6','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_EA_OPE06','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_EA_OPE06;
-----------------------------------------------------------------------------------------------------------------

PROCEDURE SP_EA_OPE07(Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 238
no_veh	  			 NUMBER;
no_veh_towed	 	 NUMBER;
no_veh_assist	 	 NUMBER;
resp_time			 NUMBER(9,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER(9,1);
clear_time			 NUMBER(9,1);
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER(9,1);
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
Delete_Month_Data(Rpt_Mon,'EA_OPE07');


start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each open expressway
FOR cEWAY IN (SELECT distinct eac_desc, eac_id FROM eac_config) LOOP  
  --select total number of vehicle attended
  SELECT COUNT(a.ir_id) INTO no_veh_assist FROM HIST_TOW a, HIST_IR b, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a   
              WHERE b.DN_LINK_ID = lnk.LINK_ID AND lower(b.road_name)=lower(a.road_name)   
  AND a.ir_id=b.ir_id 
      AND b.start_time>=start_date 
      AND b.start_time<end_date      
      AND ((b.TYPE=0 AND a.towing_type=1 )
      OR (b.TYPE IN (3,14) AND a.towing_type=1 AND a.towed_veh_cat IN (5,6)))  ;

  --select total number of vehicle towed
  SELECT COUNT(a.ir_id) INTO no_veh_towed FROM HIST_TOW a, HIST_IR b, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a   
              WHERE b.DN_LINK_ID = lnk.LINK_ID AND lower(b.road_name)=lower(a.road_name)   
  AND a.ir_id=b.ir_id 
      AND b.start_time>=start_date 
      AND b.start_time<end_date       
      AND ((b.TYPE=0 AND a.towing_type=0 )
      OR (b.TYPE IN (3,14) AND a.towing_type=0 AND a.towed_veh_cat IN (5,6)))  ; 
      
  no_veh := no_veh_assist + no_veh_towed;    
  
  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0;
  
  --for accident
  FOR cIR IN (SELECT hist_ir.ir_id, hist_ir.dn_point 
              FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a   
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
        AND hist_ir.start_time>=start_date 
        AND hist_ir.start_time<end_date  AND hist_ir.TYPE=0) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	resp_time:=null;
        
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate AND notify_date>dummyDate
	  AND TOWING_TYPE IN (0,1) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  resp_time:=cRESP.rtime;
	  total_resp_time:=total_resp_time+resp_time;
	  no_resp:=no_resp+1;
	  EXIT;
	END LOOP;
	--select clear time (the earliest notify date or the earliest arrival date if notify date is the same
	--the maximum of depart date for each IR)
	i:=0;
	clear_flag:=FALSE;
	m_depart_date:=dummyDate;
	FOR cCLEAR IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE FROM HIST_TOW
	  WHERE IR_ID=cIR.IR_ID AND DEPART_DATE>dummyDate AND notify_date>dummyDate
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
        
        clear_time :=null;
	IF clear_flag THEN
	  no_clear:=no_clear+1;
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clear_time;       
	END IF;
        
  if resp_flag or clear_flag then 
      INSERT INTO EA_OPE07(yyyymm,eway_name,resp_time,clear_time,dn_point) 
      VALUES (Rpt_Mon,cEWAY.eac_desc,resp_time,clear_time,cIR.dn_point);
  end if;
  END LOOP;
  
  --for breakdown and unattended of vehicle category 4,5
  FOR cIR IN (SELECT hist_ir.ir_id, hist_ir.dn_point   
              FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a   
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
        AND hist_ir.start_time>=start_date 
        AND hist_ir.start_time<end_date  AND hist_ir.TYPE IN (3,14)) LOOP  
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	resp_time:=null;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime 
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate AND notify_date>dummyDate 
	  AND TOWING_TYPE IN (0,1) AND towed_veh_cat IN (5,6) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP 
	  resp_flag:=TRUE;
	  resp_time:=cRESP.rtime;
	  total_resp_time:=total_resp_time+resp_time;
	  no_resp:=no_resp+1;
	  EXIT;
	END LOOP;
	--select clear time (the earliest notify date or the earliest arrival date if notify date is the same
	--the maximum of depart date for each IR)
	i:=0;
	clear_flag:=FALSE;
	m_depart_date:=dummyDate;
	FOR cCLEAR IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE FROM HIST_TOW
	  WHERE IR_ID=cIR.IR_ID AND DEPART_DATE>dummyDate AND notify_date>dummyDate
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
        
        clear_time:=null;
	IF clear_flag THEN
	  no_clear:=no_clear+1;
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clear_time;
	END IF;
        
  if resp_flag or clear_flag then 
      INSERT INTO EA_OPE07(yyyymm,eway_name,resp_time,clear_time,dn_point) 
      VALUES (Rpt_Mon,cEWAY.eac_desc,resp_time,clear_time,cIR.dn_point);
  end if;
  END LOOP;
  
  IF no_resp<>0 THEN 
    avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  
  IF no_clear<>0 THEN 
    avg_clear:=ROUND(total_clear_time/no_clear,1);
  END IF;
  
  INSERT INTO EA_OPE07(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,
    no_resp,no_clear) 
  VALUES (Rpt_Mon,cEWAY.eac_desc,no_veh,no_veh_towed,avg_resp,avg_clear,
  no_resp,no_clear);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_EA_OPE07','SP:EMAS Arterial Operational Report 7','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_EA_OPE07','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_EA_OPE07;
-------------------------------------------------------------------------------------------------------------

PROCEDURE SP_EA_OPE08(Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 239
no_veh	  			 NUMBER;
resp_time			 NUMBER(9,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER(9,1);
clear_time			 NUMBER(9,1);
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER(9,1);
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
Delete_Month_Data(Rpt_Mon,'EA_OPE08');


start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each corridor
FOR cEWAY IN (SELECT distinct eac_desc, eac_id FROM eac_config) LOOP  
  --select total number of vehicle attended 
  SELECT COUNT(a.ir_id) INTO no_veh FROM HIST_TOW a, HIST_IR b, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a   
              WHERE b.DN_LINK_ID = lnk.LINK_ID AND lower(b.road_name)=lower(a.road_name)   
  AND a.ir_id=b.ir_id 
      AND b.start_time>=start_date 
      AND b.start_time<end_date 
      AND ((b.TYPE=0 AND a.towing_type=2)
      OR (b.TYPE IN (3,14) AND a.towing_type=2 AND a.towed_veh_cat IN (5,6))) ;

  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0; 
  
  --for accident
  FOR cIR IN (SELECT hist_ir.ir_id, hist_ir.dn_point FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a   
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
        AND hist_ir.start_time>=start_date 
        AND hist_ir.start_time<end_date  AND hist_ir.TYPE=0) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	resp_time:=null;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate AND notify_date>dummyDate
	  AND TOWING_TYPE=2 ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  resp_time:=cRESP.rtime;
	  total_resp_time:=total_resp_time+resp_time;
	  no_resp:=no_resp+1;
          
	  EXIT;
	END LOOP;
	--select clear time (the earliest notify date or the earliest arrival date if notify date is the same
	--the maximum of depart date for each IR)
	i:=0;
	clear_flag:=FALSE;
	m_depart_date:=dummyDate;
	FOR cCLEAR IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE FROM HIST_TOW
	  WHERE IR_ID=cIR.IR_ID AND DEPART_DATE>dummyDate AND notify_date>dummyDate
	  AND ARRI_DATE>dummyDate AND TOWING_TYPE=2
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
        
        clear_time:=null;
	IF clear_flag THEN
	  no_clear:=no_clear+1;
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clear_time;
          
	END IF;

    if resp_flag or clear_flag then 
        INSERT INTO EA_OPE08(yyyymm,eway_name,resp_time,clear_time,dn_point) 
        VALUES (Rpt_Mon,cEWAY.eac_desc,resp_time,clear_time,cIR.dn_point);
    end if;
  END LOOP;
  
  --for breakdown and unattended of vehicle category 5,6
  FOR cIR IN (SELECT hist_ir.ir_id, hist_ir.dn_point FROM HIST_IR, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk, 
              (select distinct eac_road_config.ROAD_NAME from eac_road_config where eac_road_config.eac_id = cEWAY.eac_id and eac_road_config.road_type='EAC') a   
              WHERE hist_ir.DN_LINK_ID = lnk.LINK_ID AND lower(hist_ir.road_name)=lower(a.road_name)  
        AND hist_ir.start_time>=start_date 
        AND hist_ir.start_time<end_date  AND hist_ir.TYPE IN (3,14)) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	resp_time:=null;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate AND notify_date>dummyDate
	  AND TOWING_TYPE=2 AND towed_veh_cat IN (5,6) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  resp_time:=cRESP.rtime;
	  total_resp_time:=total_resp_time+resp_time;
	  no_resp:=no_resp+1;

	  EXIT;
	END LOOP;
	--select clear time (the earliest notify date or the earliest arrival date if notify date is the same
	--the maximum of depart date for each IR)
	i:=0;
	clear_flag:=FALSE;
	m_depart_date:=dummyDate;
	FOR cCLEAR IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE FROM HIST_TOW
	  WHERE IR_ID=cIR.IR_ID AND DEPART_DATE>dummyDate AND notify_date>dummyDate
	  AND ARRI_DATE>dummyDate AND TOWING_TYPE=2 AND towed_veh_cat IN (5,6)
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
        
        clear_time:=null;
	IF clear_flag THEN
	  no_clear:=no_clear+1;
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clear_time;       
	END IF;

    if resp_flag or clear_flag then 
        INSERT INTO EA_OPE08(yyyymm,eway_name,resp_time,clear_time,dn_point) 
        VALUES (Rpt_Mon,cEWAY.eac_desc,resp_time,clear_time,cIR.dn_point);
    end if;
  END LOOP;
  
  IF no_resp<>0 THEN 
    avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  
  IF no_clear<>0 THEN 
    avg_clear:=ROUND(total_clear_time/no_clear,1);
  END IF;
  
  INSERT INTO EA_OPE08(yyyymm,eway_name,no_veh,avg_resp_time,avg_clear_time,
    no_resp,no_clear) 
  VALUES (Rpt_Mon,cEWAY.eac_desc,no_veh,avg_resp,avg_clear,
  no_resp,no_clear);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_EA_OPE08','SP:EMAS Arterial Operational Report 8','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_EA_OPE08','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_EA_OPE08;
----------------------------------------------------------------------------------------------------------------
END EA_OPE;

/
