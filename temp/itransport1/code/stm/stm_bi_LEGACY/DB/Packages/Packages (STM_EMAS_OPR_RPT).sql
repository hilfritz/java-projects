--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package Body STM_EMAS_OPR_RPT
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE BODY "DBO"."STM_EMAS_OPR_RPT" AS

PROCEDURE SP_STM_EMAS_23_JOB IS--start all the procedures for emas report 23
last_month			CHAR(6);

BEGIN

SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO last_month FROM dual;
SP_STM_EMAS_231(last_month);
SP_STM_EMAS_232(last_month);
--SP_STM_EMAS_233(RptMonth);
SP_STM_EMAS_234(last_month);
SP_STM_EMAS_235(last_month);
SP_STM_EMAS_236(last_month);
SP_STM_EMAS_237(last_month);
SP_STM_EMAS_238(last_month);
SP_STM_EMAS_239(last_month);

END SP_STM_EMAS_23_JOB;

PROCEDURE SP_STM_EMAS_23 (Rpt_Mon IN VARCHAR2) IS --start all the procedures for emas report 23 
/*
PROCEDURE SP_STM_EMAS_23 (SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, Rpt_Mon IN VARCHAR2) IS --start all the procedures for emas report 23 */
--Rpt_Month			CHAR(6);
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
BEGIN
  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO RptMonth FROM dual;
SP_STM_EMAS_231(Rpt_Mon);
SP_STM_EMAS_232(Rpt_Mon);
--SP_STM_EMAS_233(RptMonth);
SP_STM_EMAS_234(Rpt_Mon);
SP_STM_EMAS_235(Rpt_Mon);
SP_STM_EMAS_236(Rpt_Mon);
SP_STM_EMAS_237(Rpt_Mon);
SP_STM_EMAS_238(Rpt_Mon);
SP_STM_EMAS_239(Rpt_Mon);

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_23','SP:EMAS Operational Report JOB','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_23','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;
/*
SP_STM_EMAS_234(SDN1, EDN1, SDN2, EDN2, SDN3, EDN3, SDN4, EDN4, SDN5, EDN5, RspTime1, ClrTime1, RspTime2, ClrTime2, RspTime3 , ClrTime3, RspTime4, ClrTime4, RspTime5, ClrTime5, Rpt_Mon);
SP_STM_EMAS_235(SDN1, EDN1, SDN2, EDN2, SDN3, EDN3, SDN4, EDN4, SDN5, EDN5, RspTime1, ClrTime1, RspTime2, ClrTime2, RspTime3 , ClrTime3, RspTime4, ClrTime4, RspTime5, ClrTime5, Rpt_Mon);
SP_STM_EMAS_236(SDN1, EDN1, SDN2, EDN2, SDN3, EDN3, SDN4, EDN4, SDN5, EDN5, RspTime1, ClrTime1, RspTime2, ClrTime2, RspTime3 , ClrTime3, RspTime4, ClrTime4, RspTime5, ClrTime5, Rpt_Mon);
SP_STM_EMAS_237(SDN1, EDN1, SDN2, EDN2, SDN3, EDN3, SDN4, EDN4, SDN5, EDN5, RspTime1, ClrTime1, RspTime2, ClrTime2, RspTime3 , ClrTime3, RspTime4, ClrTime4, RspTime5, ClrTime5, Rpt_Mon);
SP_STM_EMAS_238(SDN1, EDN1, SDN2, EDN2, SDN3, EDN3, SDN4, EDN4, SDN5, EDN5, RspTime1, ClrTime1, RspTime2, ClrTime2, RspTime3 , ClrTime3, RspTime4, ClrTime4, RspTime5, ClrTime5, Rpt_Mon);
SP_STM_EMAS_239(SDN1, EDN1, SDN2, EDN2, SDN3, EDN3, SDN4, EDN4, SDN5, EDN5, RspTime1, ClrTime1, RspTime2, ClrTime2, RspTime3 , ClrTime3, RspTime4, ClrTime4, RspTime5, ClrTime5, Rpt_Mon);
*/
END SP_STM_EMAS_23;
------------------------------------------------------------------------------------------------------------------

PROCEDURE SP_STM_EMAS_231(Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 231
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
Delete_Month_Data(Rpt_Mon,'EMAS_OPR_RPRT1');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);

--for all the open expressways
  FOR cEWAY IN (SELECT distinct eway_lab FROM EWAY_CONFIG WHERE loc_type IN(0,1)) LOOP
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

	FOR cIR IN (SELECT ir_id,TYPE FROM HIST_IR WHERE  
                    hist_ir.start_time>=start_date AND hist_ir.start_time<end_date AND hist_ir.TYPE IN (0,3,14) 
                    AND hist_ir.road_name = cEWAY.eway_lab 
                    --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (hist_ir.road_name = 'KPE' and hist_ir.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type)) 
                    ) LOOP  
		IF cIR.TYPE=0 THEN--accident
		   FOR cCOUNT IN (SELECT towed_veh_cat FROM HIST_TOW WHERE ir_id=cIR.ir_id) LOOP 

		   /* Refer to CRF72, dated 21 Feb 05, added by lsp on 5 Mar 05
 FOR cCOUNT IN (SELECT DISTINCT towed_veh_cat  FROM HIST_TOW WHERE ir_id=cIR.ir_id AND (towing_type IN (0,1,2)
AND notify_date > TO_DATE('1971','RRRR') AND arri_date>TO_DATE('1971','RRRR') AND depart_date > TO_DATE('1971','RRRR') OR
towing_type =3 AND notify_date > TO_DATE('1971','RRRR')) ) LOOP */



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


		   /* Refer to CRF72, dated 21 Feb 05, added by lsp on 5 Mar 05
 FOR cCOUNT IN (SELECT a.towed_veh_cat,b.breakdown_type FROM HIST_TOW a,HIST_IR_BREAKDOWN b
WHERE b.ir_id=cIR.ir_id AND b.ir_id=a.ir_id AND (towing_type IN (0,1,2)
AND notify_date > TO_DATE('1971','RRRR') AND arri_date>TO_DATE('1971','RRRR') AND depart_date > TO_DATE('1971','RRRR') OR
towing_type =3 AND notify_date > TO_DATE('1971','RRRR')) ) LOOP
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
		   FOR cCOUNT IN (SELECT towed_veh_cat FROM HIST_TOW WHERE ir_id=cIR.ir_id) LOOP

 /* Refer to CRF72, dated 21 Feb 05, added by lsp on 5 Mar 05
 FOR cCOUNT IN (SELECT towed_veh_cat FROM HIST_TOW WHERE ir_id=cIR.ir_id AND (towing_type IN (0,1,2)
AND notify_date > TO_DATE('1971','RRRR') AND arri_date>TO_DATE('1971','RRRR') AND depart_date > TO_DATE('1971','RRRR') OR
towing_type =3 AND notify_date > TO_DATE('1971','RRRR')) ) LOOP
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
	INSERT INTO EMAS_OPR_RPRT1 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat,loc_type)
	   VALUES (Rpt_Mon,cEWAY.eway_lab,m_me,m_ft,m_np,m_acc,m_una,m_oth,0,null);
	--car/taxi record
	INSERT INTO EMAS_OPR_RPRT1 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat,loc_type)
	   VALUES (Rpt_Mon,cEWAY.eway_lab,c_me,c_ft,c_np,c_acc,c_una,c_oth,1,null);
	--van(goods) record
	INSERT INTO EMAS_OPR_RPRT1 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat,loc_type)
	   VALUES (Rpt_Mon,cEWAY.eway_lab,v_me,v_ft,v_np,v_acc,v_una,v_oth,2,null);
	--pickup records
	INSERT INTO EMAS_OPR_RPRT1 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat,loc_type)
	   VALUES (Rpt_Mon,cEWAY.eway_lab,p_me,p_ft,p_np,p_acc,p_una,p_oth,3,null);
	--heavy truck record
	INSERT INTO EMAS_OPR_RPRT1 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat,loc_type)
	   VALUES (Rpt_Mon,cEWAY.eway_lab,t_me,t_ft,t_np,t_acc,t_una,t_oth,4,null);
	--bus record
	INSERT INTO EMAS_OPR_RPRT1 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat,loc_type)
	   VALUES (Rpt_Mon,cEWAY.eway_lab,b_me,b_ft,b_np,b_acc,b_una,b_oth,5,null);

	COMMIT;
END LOOP;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_231','SP:EMAS Operational Report 1','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_231','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_231;
-----------------------------------------------------------------------------------------------

PROCEDURE SP_STM_EMAS_232(Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 232
start_date			DATE;
end_date			DATE;
no_bkdn_case		 NUMBER;
no_acc_case			 NUMBER;
no_minor			 NUMBER;
no_injury			 NUMBER;
no_fatal			 NUMBER;

ms_date				DATE;
me_date				DATE;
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

i				NUMBER;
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
Delete_Month_Data(Rpt_Mon,'EMAS_OPR_RPRT2');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
--for all the open expressways
FOR cEWAY IN (SELECT distinct eway_lab FROM EWAY_CONFIG WHERE loc_type in (0,1)) LOOP
  --initialize for each open expressway
  no_minor:=0;
  no_injury:=0;
  no_fatal:=0;
  no_bkdn_case:=0;no_acc_case:=0;
  
  --total number of breakdown and unattend vehicle cases for each open expressway
  SELECT COUNT(*) INTO no_bkdn_case FROM HIST_IR WHERE  
      hist_ir.road_name=cEWAY.eway_lab   
      --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (hist_ir.road_name = 'KPE' and hist_ir.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))  
      and hist_ir.start_time>=start_date AND hist_ir.start_time<end_date AND hist_ir.TYPE IN (3,14); 
      
  --total number of accident cases for each open expressway
  SELECT COUNT(*) INTO no_acc_case FROM HIST_IR WHERE  
      hist_ir.road_name = cEWAY.eway_lab   
      --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (hist_ir.road_name = 'KPE' and hist_ir.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type)) 
      and hist_ir.start_time>=start_date AND hist_ir.start_time<end_date AND hist_ir.TYPE=0;
    
  FOR cACC IN (SELECT b.fatal_no,b.serious_no,b.slight_no FROM HIST_IR a, HIST_IR_ACC b  
    WHERE a.ir_id=b.ir_id AND a.road_name=cEWAY.eway_lab  
    --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (a.road_name = 'KPE' and a.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))   
    and a.start_time>=start_date AND a.start_time<end_date AND a.TYPE=0  ) LOOP 
	IF cACC.fatal_no<>0 THEN
	  no_fatal:=no_fatal+1;
	ELSIF (cACC.serious_no<>0 OR cACC.slight_no<>0) THEN
	  no_injury:=no_injury+1;
	ELSE
	  no_minor:=no_minor+1;
	END IF;
  END LOOP;
  
    mil_km_travelled:=0;acc_rate:=0;bkdn_rate:=0;total_daily_count:=0;week_count:=0;
      
    IF cEWAY.eway_lab in ('FCT','WVT') THEN    
        total_daily_count:=0;
        SELECT NVL(SUM(ROUND(volume/12)),0) INTO total_daily_count FROM HIST_ST_TRAFFIC_MEASURE   
        WHERE date_time>=start_date AND date_time<end_date  
        AND lane_id = -99   
        AND   link_id IN (SELECT distinct link_id FROM ST_EQUIP_MAPPING 
        WHERE (cEWAY.eway_lab = 'FCT' and (equip_id like '%\_00\_%' escape '\')) or (cEWAY.eway_lab in ( 'WVT') and (equip_id like '%\_01\_%' escape '\')));
        
        mil_km_travelled:=total_daily_count/1000000*365;	
     
       
    ELSIF cEWAY.eway_lab = 'KPE' THEN 
    /*
        total_daily_count:=0;
        SELECT NVL(SUM(ROUND(vol/12)),0) INTO total_daily_count FROM HIST_KPE_TRAFFIC_MEASURE      
        WHERE date_time>=start_date AND date_time<end_date  
        AND   link_id IN (SELECT distinct link_id FROM kpe_equip_mapping );    
        
        mil_km_travelled:=total_daily_count/1000000*365;	  
    */      
        mil_km_travelled:=null;
          
    ELSIF cEWAY.eway_lab = 'TUN' THEN  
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
          ms_date:=ms_date+7;
        END LOOP;
        
        mil_km_travelled:=((((cd1648b_daily_count+cd1644_daily_count+cd1641_daily_count+slipm_daily_count+
          slipg_daily_count+slipc_daily_count+slipl_daily_count+slipn_daily_count+sliph_daily_count+
          slipd_daily_count)/week_count)/1000000)*365)/12;
        
    ELSE 
    /*
        total_daily_count:=0;
        SELECT NVL(SUM(ROUND(vol/12)),0) INTO total_daily_count FROM HIST_EMAS_TRAFFIC_MEASURE          
        WHERE date_time>=start_date AND date_time<end_date  
        AND   link_id IN (SELECT distinct link_id  from emas_equip_mapping a, gis_fels_traffic_attr b, eway_config c  
              where a.equip_id = b.eqt_id and b.eway_code = c.eway_code and c.eway_lab = cEWAY.eway_lab );    
        
        mil_km_travelled:=total_daily_count/1000000*365;	
     */     
        mil_km_travelled:=null;
        
    END IF;   
    
    if mil_km_travelled is null then 
          bkdn_rate:=null;
          acc_rate:=null;        
    else 
        IF (mil_km_travelled<>0) THEN
          bkdn_rate:=ROUND((no_bkdn_case/mil_km_travelled),2);
          acc_rate:=ROUND((no_acc_case/mil_km_travelled),2);
        ELSE
          bkdn_rate:=0;
          acc_rate:=0;
        END IF;
    end if;
  
  
  INSERT INTO EMAS_OPR_RPRT2 (yyyymm,eway_name,no_bkdn,no_acc,no_fatal,no_injury,no_minor,loc_type,bkdn_rate,acc_rate)
    VALUES (Rpt_Mon,cEWAY.eway_lab,no_bkdn_case,no_acc_case,no_fatal,no_injury,no_minor,null,bkdn_rate,acc_rate);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_232','SP:EMAS Operational Report 2','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_232','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_232;
------------------------------------------------------------------------------------------------------
/*
PROCEDURE SP_STM_EMAS_233(Rpt_Mon IN VARCHAR2) IS--prepare data from emas report 233
start_date			DATE;
end_date			DATE;
no_sos_case			 NUMBER;
no_case				 NUMBER;
sos_percent			 NUMBER(4,1);
BEGIN

--delete the data of this month from the table
Delete_Month_Data(Rpt_Mon,'EMAS_OPR_RPRT3');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
--for all the open expressways
FOR cEWAY IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=0) LOOP
  SELECT COUNT(*) INTO no_case FROM HIST_IR WHERE start_time>=start_date
    AND start_time<end_date AND road_name=cEWAY.eway_lab AND TYPE IN (0,3,14);
  SELECT COUNT(*) INTO no_sos_case FROM HIST_IR WHERE start_time>=start_date
    AND start_time<end_date AND road_name=cEWAY.eway_lab AND TYPE IN (0,3,14) AND source=0;
  IF no_case=0 THEN
    sos_percent:=0;
  ELSE
    sos_percent:=ROUND((no_sos_case/no_case)*100,1);
  END IF;
  INSERT INTO EMAS_OPR_RPRT3(yyyymm,eway_name,sos_case,sos_percent) VALUES (Rpt_Mon,cEWAY.eway_lab,no_sos_case,sos_percent);
END LOOP;
COMMIT;
END SP_STM_EMAS_233;
*/
--------------------------------------------------------------------------------------------------------------------
/*
PROCEDURE SP_STM_EMAS_234(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, Rpt_Mon in VarChar2) IS--prepare data for emas report 234 */

PROCEDURE SP_STM_EMAS_234(Rpt_Mon in VarChar2) IS--prepare data for emas report 234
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
/*
resp_percent_count_1	 NUMBER;
resp_percent_1		 NUMBER(6,1);
clear_percent_count_1	 NUMBER;
clear_percent_1		 NUMBER(6,1);
resp_percent_count_2	 NUMBER;
resp_percent_2		 NUMBER(6,1);
clear_percent_count_2	 NUMBER;
clear_percent_2		 NUMBER(6,1);
resp_percent_count_3	 NUMBER;
resp_percent_3		 NUMBER(6,1);
clear_percent_count_3	 NUMBER;
clear_percent_3		 NUMBER(6,1);
resp_percent_count_4	 NUMBER;
resp_percent_4		 NUMBER(6,1);
clear_percent_count_4	 NUMBER;
clear_percent_4		 NUMBER(6,1);
resp_percent_count_5	 NUMBER;
resp_percent_5		 NUMBER(6,1);
clear_percent_count_5	 NUMBER;
clear_percent_5		 NUMBER(6,1);
reco_percent		 NUMBER(6,1);
reco_percent_count	 NUMBER;
*/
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
Delete_Month_Data(Rpt_Mon,'EMAS_OPR_RPRT4');


start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each open expressway
FOR cEWAY IN (SELECT distinct eway_lab  FROM EWAY_CONFIG WHERE loc_type in(0,1)) LOOP
  --select total number of vehicle attended
  SELECT COUNT(a.ir_id) INTO no_veh_towed FROM HIST_TOW a, HIST_IR b   
      WHERE b.start_time>=start_date 
      AND b.start_time<end_date 
      AND b.TYPE IN (0,3,14) 
      AND b.ir_id=a.ir_id 
      AND b.road_name=cEWAY.eway_lab  
      --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (b.road_name = 'KPE' and b.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))  
      AND a.towing_type = 0;  
  -- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested
  --by lsp, ngbc on 8 Oct 04
      --AND a.depart_date>TO_DATE('1971','yyyy');

  --select total number of vehicle towed
    SELECT COUNT(a.ir_id) INTO no_veh_assist FROM HIST_TOW a, HIST_IR b   
      WHERE b.start_time>=start_date 
      AND b.start_time<end_date 
      AND b.TYPE IN (0,3,14) 
      AND b.ir_id=a.ir_id 
      AND       b.road_name=cEWAY.eway_lab 
      AND a.towing_type = 1; 
      --AND a.depart_date>TO_DATE('1971','yyyy')  
      --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (b.road_name = 'KPE' and b.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))    
      

    no_veh := no_veh_towed + no_veh_assist;

  --init for each expressway
  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0;
  --clear_percent_count_1:=0;clear_percent_count_2:=0;clear_percent_count_3:=0;clear_percent_count_4:=0;clear_percent_count_5:=0;
  --resp_percent_count_1:=0;resp_percent_count_2:=0;resp_percent_count_3:=0;resp_percent_count_4:=0;resp_percent_count_5:=0;
  --reco_percent_count:=0;
  --resp_percent_1:=0.0;resp_percent_2:=0.0;resp_percent_3:=0.0;resp_percent_4:=0.0;resp_percent_5:=0.0;
  --clear_percent_1:=0.0;clear_percent_2:=0.0;clear_percent_3:=0.0;clear_percent_4:=0.0;clear_percent_5:=0.0;
  --reco_percent:=0.0;
  
  FOR cIR IN (SELECT ir_id, dn_point FROM HIST_IR WHERE  
        hist_ir.road_name=cEWAY.eway_lab  
        --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (hist_ir.road_name = 'KPE' and hist_ir.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))   
        and hist_ir.START_TIME>=start_date AND hist_ir.START_TIME<end_date AND hist_ir.TYPE IN (0,3,14)) LOOP   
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
/*
          -- Segment 1
	  IF resp_time <= RspTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    resp_percent_count_1:=resp_percent_count_1+1;
	  END IF;
          -- Segment 2
	  IF resp_time <= RspTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    resp_percent_count_2:=resp_percent_count_2+1;
	  END IF;
          -- Segment 3
	  IF resp_time <= RspTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    resp_percent_count_3:=resp_percent_count_3+1;
	  END IF;          
          -- Segment 4
	  IF resp_time <= RspTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    resp_percent_count_4:=resp_percent_count_4+1;
	  END IF;   
          -- Segment 5
	  IF resp_time <= RspTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    resp_percent_count_5:=resp_percent_count_5+1;
	  END IF;
*/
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
          
/*	  IF clear_time<=ClrTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    clear_percent_count_1:=clear_percent_count_1+1;
	  END IF;
          IF clear_time<=ClrTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    clear_percent_count_2:=clear_percent_count_2+1;
	  END IF;
	  IF clear_time<=ClrTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    clear_percent_count_3:=clear_percent_count_3+1;
	  END IF;
	  IF clear_time<=ClrTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    clear_percent_count_4:=clear_percent_count_4+1;
	  END IF;
	  IF clear_time<=ClrTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    clear_percent_count_5:=clear_percent_count_5+1;
	  END IF;
*/
                    
--	  IF (resp_time+clear_time)<= (RspTime1+ClrTime1) and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;
        END IF;
        
        if resp_flag or clear_flag then             
            INSERT INTO EMAS_OPR_RPRT4(yyyymm,eway_name,loc_type,resp_time,clear_time,dn_point) 
            VALUES (Rpt_Mon,cEWAY.eway_lab,null,resp_time,clear_time,cIR.dn_point);
        end if;
  END LOOP;
  
  IF no_resp<>0 THEN
  /*
    resp_percent_1:=ROUND((resp_percent_count_1/no_resp)*100,1);
    resp_percent_2:=ROUND((resp_percent_count_2/no_resp)*100,1);
    resp_percent_3:=ROUND((resp_percent_count_3/no_resp)*100,1);
    resp_percent_4:=ROUND((resp_percent_count_4/no_resp)*100,1);
    resp_percent_5:=ROUND((resp_percent_count_5/no_resp)*100,1);
  */	
    avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  IF no_clear<>0 THEN 
  /*
    clear_percent_1:=ROUND((clear_percent_count_1/no_clear)*100,1);
    clear_percent_2:=ROUND((clear_percent_count_2/no_clear)*100,1);
    clear_percent_3:=ROUND((clear_percent_count_3/no_clear)*100,1);
    clear_percent_4:=ROUND((clear_percent_count_4/no_clear)*100,1);
    clear_percent_5:=ROUND((clear_percent_count_5/no_clear)*100,1);
    
    --reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
    */
    avg_clear:=ROUND(total_clear_time/no_clear,1);
    
  END IF;
  
  INSERT INTO EMAS_OPR_RPRT4(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,
    --resp_percent,clear_percent,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3, 
    --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5, 
    no_resp,no_clear,loc_type) 
  VALUES (Rpt_Mon,cEWAY.eway_lab,no_veh,no_veh_towed,avg_resp,avg_clear,
  --resp_percent_1,clear_percent_1,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3,
  --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5,
  no_resp,no_clear,null);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_234','SP:EMAS Operational Report 4','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_234','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_234;
-----------------------------------------------------------------------------------------------------------------
/*
PROCEDURE SP_STM_EMAS_235(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 235 */ 

PROCEDURE SP_STM_EMAS_235(Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 235
no_veh	  			 NUMBER;
resp_time			 NUMBER(9,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER(9,1);
clear_time			 NUMBER(9,1);
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER(9,1);
/*
resp_percent_count_1	 NUMBER;
resp_percent_1		 NUMBER(4,1);
clear_percent_count_1	 NUMBER;
clear_percent_1		 NUMBER(4,1);
resp_percent_count_2	 NUMBER;
resp_percent_2		 NUMBER(4,1);
clear_percent_count_2	 NUMBER;
clear_percent_2		 NUMBER(4,1);
resp_percent_count_3	 NUMBER;
resp_percent_3		 NUMBER(4,1);
clear_percent_count_3	 NUMBER;
clear_percent_3		 NUMBER(4,1);
resp_percent_count_4	 NUMBER;
resp_percent_4		 NUMBER(4,1);
clear_percent_count_4	 NUMBER;
clear_percent_4		 NUMBER(4,1);
resp_percent_count_5	 NUMBER;
resp_percent_5		 NUMBER(4,1);
clear_percent_count_5	 NUMBER;
clear_percent_5		 NUMBER(4,1);
reco_percent		 NUMBER(4,1);
reco_percent_count	 NUMBER;
*/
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
Delete_Month_Data(Rpt_Mon,'EMAS_OPR_RPRT5');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each open expressway
FOR cEWAY IN (SELECT distinct eway_lab FROM EWAY_CONFIG WHERE loc_type in(0,1)) LOOP
  --select total number of vehicle attended
  
  SELECT COUNT(a.ir_id) INTO no_veh FROM HIST_TOW a, HIST_IR b   
      WHERE b.start_time>=start_date AND b.start_time<end_date  
      AND b.TYPE IN (0,3,14) AND b.ir_id=a.ir_id   
      AND       b.road_name=cEWAY.eway_lab 
      --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (b.road_name = 'KPE' and b.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))   
      AND a.towing_type=2; 
  -- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested
  --by lsp, ngbc on 8 Oct 04
      --AND a.depart_date>TO_DATE('1971','yyyy');

  --init for each expressway
  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0;
 
 /* 
  clear_percent_count_1:=0;clear_percent_count_2:=0;clear_percent_count_3:=0;clear_percent_count_4:=0;clear_percent_count_5:=0;
  resp_percent_count_1:=0;resp_percent_count_2:=0;resp_percent_count_3:=0;resp_percent_count_4:=0;resp_percent_count_5:=0;
  reco_percent_count:=0;
  resp_percent_1:=0.0;resp_percent_2:=0.0;resp_percent_3:=0.0;resp_percent_4:=0.0;resp_percent_5:=0.0;
  clear_percent_1:=0.0;clear_percent_2:=0.0;clear_percent_3:=0.0;clear_percent_4:=0.0;clear_percent_5:=0.0;
  reco_percent:=0.0;
  */
  
  FOR cIR IN (SELECT ir_id, dn_point FROM HIST_IR  WHERE   
        hist_ir.road_name=cEWAY.eway_lab 
        --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (hist_ir.road_name = 'KPE' and hist_ir.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))   
        and hist_ir.START_TIME>=start_date AND hist_ir.START_TIME<end_date AND hist_ir.TYPE IN (0,3,14)) LOOP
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
   /*       
          -- Segment 1
	  IF resp_time <= RspTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    resp_percent_count_1:=resp_percent_count_1+1;
	  END IF;
          -- Segment 2
	  IF resp_time <= RspTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    resp_percent_count_2:=resp_percent_count_2+1;
	  END IF;
          -- Segment 3
	  IF resp_time <= RspTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    resp_percent_count_3:=resp_percent_count_3+1;
	  END IF;          
          -- Segment 4
	  IF resp_time <= RspTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    resp_percent_count_4:=resp_percent_count_4+1;
	  END IF;   
          -- Segment 5
	  IF resp_time <= RspTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    resp_percent_count_5:=resp_percent_count_5+1;
	  END IF;
     */     
	  EXIT;
	END LOOP;
	--select clear time (the earliest notify date or the earliest arrival date if notify date is the same
	--the maximum of depart date for each IR)
	i:=0;
	clear_flag:=FALSE;
	m_depart_date:=dummyDate;
        
	FOR cCLEAR IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE FROM HIST_TOW
	  WHERE IR_ID=cIR.IR_ID AND DEPART_DATE>dummyDate
	  AND ARRI_DATE>dummyDate AND TOWING_TYPE=2 ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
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
    /*      
	  IF clear_time<=ClrTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    clear_percent_count_1:=clear_percent_count_1+1;
	  END IF;
          IF clear_time<=ClrTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    clear_percent_count_2:=clear_percent_count_2+1;
	  END IF;
	  IF clear_time<=ClrTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    clear_percent_count_3:=clear_percent_count_3+1;
	  END IF;
	  IF clear_time<=ClrTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    clear_percent_count_4:=clear_percent_count_4+1;
	  END IF;
	  IF clear_time<=ClrTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    clear_percent_count_5:=clear_percent_count_5+1;
	  END IF;
                    
--	  IF (resp_time+clear_time)<= (RspTime1+ClrTime1) and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;
*/
	END IF;
        
        if resp_flag or clear_flag then 
            INSERT INTO EMAS_OPR_RPRT5(yyyymm,eway_name,loc_type,resp_time,clear_time,dn_point) 
            VALUES (Rpt_Mon,cEWAY.eway_lab,null,resp_time,clear_time,cIR.dn_point);
        end if;
        
  END LOOP;
  
  IF no_resp<>0 THEN
    /*  resp_percent_1:=ROUND((resp_percent_count_1/no_resp)*100,1);
      resp_percent_2:=ROUND((resp_percent_count_2/no_resp)*100,1);
      resp_percent_3:=ROUND((resp_percent_count_3/no_resp)*100,1);
      resp_percent_4:=ROUND((resp_percent_count_4/no_resp)*100,1);
      resp_percent_5:=ROUND((resp_percent_count_5/no_resp)*100,1); */

      avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  
  IF no_clear<>0 THEN
    /*  clear_percent_1:=ROUND((clear_percent_count_1/no_clear)*100,1);
      clear_percent_2:=ROUND((clear_percent_count_2/no_clear)*100,1);
      clear_percent_3:=ROUND((clear_percent_count_3/no_clear)*100,1);
      clear_percent_4:=ROUND((clear_percent_count_4/no_clear)*100,1);
      clear_percent_5:=ROUND((clear_percent_count_5/no_clear)*100,1);   */
  
      avg_clear:=ROUND(total_clear_time/no_clear,1);
  
--      reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
  END IF;
  
  INSERT INTO EMAS_OPR_RPRT5(yyyymm,eway_name,no_veh,avg_resp_time,avg_clear_time,
    --resp_percent,clear_percent,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3, 
    --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5,
    no_resp,no_clear,loc_type) 
  VALUES (Rpt_Mon,cEWAY.eway_lab,no_veh,avg_resp,avg_clear,
  --resp_percent_1,clear_percent_1,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3,
  --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5,
  no_resp,no_clear,null);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_235','SP:EMAS Operational Report 5','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_235','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_235;
--------------------------------------------------------------------------------------------------------------
/*
PROCEDURE SP_STM_EMAS_236(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 236  */

PROCEDURE SP_STM_EMAS_236(Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 236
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
/*
resp_percent_count_1	 NUMBER;
resp_percent_1		 NUMBER(4,1);
clear_percent_count_1	 NUMBER;
clear_percent_1		 NUMBER(4,1);
resp_percent_count_2	 NUMBER;
resp_percent_2		 NUMBER(4,1);
clear_percent_count_2	 NUMBER;
clear_percent_2		 NUMBER(4,1);
resp_percent_count_3	 NUMBER;
resp_percent_3		 NUMBER(4,1);
clear_percent_count_3	 NUMBER;
clear_percent_3		 NUMBER(4,1);
resp_percent_count_4	 NUMBER;
resp_percent_4		 NUMBER(4,1);
clear_percent_count_4	 NUMBER;
clear_percent_4		 NUMBER(4,1);
resp_percent_count_5	 NUMBER;
resp_percent_5		 NUMBER(4,1);
clear_percent_count_5	 NUMBER;
clear_percent_5		 NUMBER(4,1);
reco_percent		 NUMBER(4,1);
reco_percent_count	 NUMBER;
*/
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
Delete_Month_Data(Rpt_Mon,'EMAS_OPR_RPRT6');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each open expressway
FOR cEWAY IN (SELECT distinct eway_lab FROM EWAY_CONFIG WHERE loc_type in(0,1)) LOOP
  --select total number of vehicle attended
  
  SELECT COUNT(a.ir_id) INTO no_veh_assist FROM HIST_TOW a, HIST_IR b   
      WHERE b.start_time>=start_date AND b.start_time<end_date  
      AND b.TYPE IN (3,14) AND b.ir_id=a.ir_id  
      AND       b.road_name=cEWAY.eway_lab 
      --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (b.road_name = 'KPE' and b.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))   
      AND a.towing_type = 1  
      AND a.towed_veh_cat IN (1,2,3,4);
  -- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested
  --by lsp, ngbc on 8 Oct 04
      --AND a.depart_date>TO_DATE('1971','yyyy');

  --select total number of vehicle towed
  SELECT COUNT(a.ir_id) INTO no_veh_towed FROM HIST_TOW a, HIST_IR b  
      WHERE b.start_time>=start_date AND b.start_time<end_date  
      AND b.TYPE IN (3,14) AND b.ir_id=a.ir_id  
      AND       b.road_name=cEWAY.eway_lab 
      --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (b.road_name = 'KPE' and b.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))    
      AND a.towing_type = 0   
      AND a.towed_veh_cat IN (1,2,3,4); 
      --AND a.depart_date>TO_DATE('1971','yyyy'); 
      
      no_veh := no_veh_assist + no_veh_towed;
      
  --init for each expressway
  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0; 
  /*
  clear_percent_count_1:=0;clear_percent_count_2:=0;clear_percent_count_3:=0;clear_percent_count_4:=0;clear_percent_count_5:=0;
  resp_percent_count_1:=0;resp_percent_count_2:=0;resp_percent_count_3:=0;resp_percent_count_4:=0;resp_percent_count_5:=0;
  reco_percent_count:=0;
  resp_percent_1:=0.0;resp_percent_2:=0.0;resp_percent_3:=0.0;resp_percent_4:=0.0;resp_percent_5:=0.0;
  clear_percent_1:=0.0;clear_percent_2:=0.0;clear_percent_3:=0.0;clear_percent_4:=0.0;clear_percent_5:=0.0;
  reco_percent:=0.0;
  */
  
  FOR cIR IN (SELECT ir_id, dn_point FROM HIST_IR WHERE  
        hist_ir.road_name=cEWAY.eway_lab 
        --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (hist_ir.road_name = 'KPE' and hist_ir.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))    
        and hist_ir.START_TIME>=start_date AND hist_ir.START_TIME<end_date AND hist_ir.TYPE IN (3,14)) LOOP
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
 /*         
          -- Segment 1
	  IF resp_time <= RspTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    resp_percent_count_1:=resp_percent_count_1+1;
	  END IF;
          -- Segment 2
	  IF resp_time <= RspTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    resp_percent_count_2:=resp_percent_count_2+1;
	  END IF;
          -- Segment 3
	  IF resp_time <= RspTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    resp_percent_count_3:=resp_percent_count_3+1;
	  END IF;          
          -- Segment 4
	  IF resp_time <= RspTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    resp_percent_count_4:=resp_percent_count_4+1;
	  END IF;   
          -- Segment 5
	  IF resp_time <= RspTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    resp_percent_count_5:=resp_percent_count_5+1;
	  END IF;
 */         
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
 /*         
	  IF clear_time<=ClrTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    clear_percent_count_1:=clear_percent_count_1+1;
	  END IF;
          IF clear_time<=ClrTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    clear_percent_count_2:=clear_percent_count_2+1;
	  END IF;
	  IF clear_time<=ClrTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    clear_percent_count_3:=clear_percent_count_3+1;
	  END IF;
	  IF clear_time<=ClrTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    clear_percent_count_4:=clear_percent_count_4+1;
	  END IF;
	  IF clear_time<=ClrTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    clear_percent_count_5:=clear_percent_count_5+1;
	  END IF;
                    
--	  IF (resp_time+clear_time)<= (RspTime1+ClrTime1) and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;    
*/
	END IF;
        
        if resp_flag or clear_flag then 
            INSERT INTO EMAS_OPR_RPRT6(yyyymm,eway_name,loc_type,resp_time,clear_time,dn_point) 
            VALUES (Rpt_Mon,cEWAY.eway_lab,null,resp_time,clear_time,cIR.dn_point);  
        end if;
        
  END LOOP;
  
  IF no_resp<>0 THEN
/*    resp_percent_1:=ROUND((resp_percent_count_1/no_resp)*100,1);
    resp_percent_2:=ROUND((resp_percent_count_2/no_resp)*100,1);
    resp_percent_3:=ROUND((resp_percent_count_3/no_resp)*100,1);
    resp_percent_4:=ROUND((resp_percent_count_4/no_resp)*100,1);
    resp_percent_5:=ROUND((resp_percent_count_5/no_resp)*100,1); */
    
    avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  
  IF no_clear<>0 THEN
/*    clear_percent_1:=ROUND((clear_percent_count_1/no_clear)*100,1);
    clear_percent_2:=ROUND((clear_percent_count_2/no_clear)*100,1);
    clear_percent_3:=ROUND((clear_percent_count_3/no_clear)*100,1);
    clear_percent_4:=ROUND((clear_percent_count_4/no_clear)*100,1);
    clear_percent_5:=ROUND((clear_percent_count_5/no_clear)*100,1); */
    
    avg_clear:=ROUND(total_clear_time/no_clear,1);
--    reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
  END IF;
  
  INSERT INTO EMAS_OPR_RPRT6(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,
    --resp_percent,clear_percent,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3, 
    --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5,
    no_resp,no_clear,loc_type) 
  VALUES (Rpt_Mon,cEWAY.eway_lab,no_veh,no_veh_towed,avg_resp,avg_clear,
  --resp_percent_1,clear_percent_1,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3,
  --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5,
    no_resp,no_clear,null);
END LOOP;
COMMIT;


-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_236','SP:EMAS Operational Report 6','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_236','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_236;
-----------------------------------------------------------------------------------------------------------------------
/*
PROCEDURE SP_STM_EMAS_237(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 237 */

PROCEDURE SP_STM_EMAS_237(Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 237
no_veh	  			 NUMBER;
resp_time			 NUMBER(9,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER(9,1);
clear_time			 NUMBER(9,1);
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER(9,1);
/*
resp_percent_count_1	 NUMBER;
resp_percent_1		 NUMBER(4,1);
clear_percent_count_1	 NUMBER;
clear_percent_1		 NUMBER(4,1);
resp_percent_count_2	 NUMBER;
resp_percent_2		 NUMBER(4,1);
clear_percent_count_2	 NUMBER;
clear_percent_2		 NUMBER(4,1);
resp_percent_count_3	 NUMBER;
resp_percent_3		 NUMBER(4,1);
clear_percent_count_3	 NUMBER;
clear_percent_3		 NUMBER(4,1);
resp_percent_count_4	 NUMBER;
resp_percent_4		 NUMBER(4,1);
clear_percent_count_4	 NUMBER;
clear_percent_4		 NUMBER(4,1);
resp_percent_count_5	 NUMBER;
resp_percent_5		 NUMBER(4,1);
clear_percent_count_5	 NUMBER;
clear_percent_5		 NUMBER(4,1);
reco_percent		 NUMBER(4,1);
reco_percent_count	 NUMBER;
*/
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
Delete_Month_Data(Rpt_Mon,'EMAS_OPR_RPRT7');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each open expressway
FOR cEWAY IN (SELECT distinct eway_lab FROM EWAY_CONFIG WHERE loc_type in(0,1)) LOOP
  --select total number of vehicle attended
  SELECT COUNT(a.ir_id) INTO no_veh FROM HIST_TOW a, HIST_IR b   
      WHERE b.start_time>=start_date AND b.start_time<end_date  
      AND b.TYPE IN (3,14)  AND b.ir_id=a.ir_id  
      AND       b.road_name=cEWAY.eway_lab 
      --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (b.road_name = 'KPE' and b.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))   
      AND a.towing_type=2 
      AND a.towed_veh_cat IN (1,2,3,4);   
  -- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested
  --by lsp, ngbc on 8 Oct 04
      --AND a.depart_date>TO_DATE('1971','yyyy'); 
  
  --init for each expressway
  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0;
  /*
  clear_percent_count_1:=0;clear_percent_count_2:=0;clear_percent_count_3:=0;clear_percent_count_4:=0;clear_percent_count_5:=0;
  resp_percent_count_1:=0;resp_percent_count_2:=0;resp_percent_count_3:=0;resp_percent_count_4:=0;resp_percent_count_5:=0;
  reco_percent_count:=0;
  resp_percent_1:=0.0;resp_percent_2:=0.0;resp_percent_3:=0.0;resp_percent_4:=0.0;resp_percent_5:=0.0;
  clear_percent_1:=0.0;clear_percent_2:=0.0;clear_percent_3:=0.0;clear_percent_4:=0.0;clear_percent_5:=0.0;
  reco_percent:=0.0;  */
  
  FOR cIR IN (SELECT ir_id, dn_point FROM HIST_IR  WHERE  
        hist_ir.road_name=cEWAY.eway_lab 
        --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (hist_ir.road_name = 'KPE' and hist_ir.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))    
        and hist_ir.START_TIME>=start_date AND hist_ir.START_TIME<end_date AND hist_ir.TYPE IN (3,14)) LOOP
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
          /*
          -- Segment 1
	  IF resp_time <= RspTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    resp_percent_count_1:=resp_percent_count_1+1;
	  END IF;
          -- Segment 2
	  IF resp_time <= RspTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    resp_percent_count_2:=resp_percent_count_2+1;
	  END IF;
          -- Segment 3
	  IF resp_time <= RspTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    resp_percent_count_3:=resp_percent_count_3+1;
	  END IF;          
          -- Segment 4
	  IF resp_time <= RspTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    resp_percent_count_4:=resp_percent_count_4+1;
	  END IF;   
          -- Segment 5
	  IF resp_time <= RspTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    resp_percent_count_5:=resp_percent_count_5+1;
	  END IF;
          */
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
          /*
	  IF clear_time<=ClrTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    clear_percent_count_1:=clear_percent_count_1+1;
	  END IF;
          IF clear_time<=ClrTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    clear_percent_count_2:=clear_percent_count_2+1;
	  END IF;
	  IF clear_time<=ClrTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    clear_percent_count_3:=clear_percent_count_3+1;
	  END IF;
	  IF clear_time<=ClrTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    clear_percent_count_4:=clear_percent_count_4+1;
	  END IF;
	  IF clear_time<=ClrTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    clear_percent_count_5:=clear_percent_count_5+1;
	  END IF;
                */    
--	  IF (resp_time+clear_time)<= (RspTime1+ClrTime1) and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;
	END IF;
        
        if resp_flag or clear_flag then 
            INSERT INTO EMAS_OPR_RPRT7(yyyymm,eway_name,loc_type,resp_time,clear_time,dn_point) 
            VALUES (Rpt_Mon,cEWAY.eway_lab,null,resp_time,clear_time,cIR.dn_point);
        end if;
  END LOOP;
  
  IF no_resp<>0 THEN 
  /*
    resp_percent_1:=ROUND((resp_percent_count_1/no_resp)*100,1);
    resp_percent_2:=ROUND((resp_percent_count_2/no_resp)*100,1);
    resp_percent_3:=ROUND((resp_percent_count_3/no_resp)*100,1);
    resp_percent_4:=ROUND((resp_percent_count_4/no_resp)*100,1);
    resp_percent_5:=ROUND((resp_percent_count_5/no_resp)*100,1);
  */	
    avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  
  IF no_clear<>0 THEN 
  /*
    clear_percent_1:=ROUND((clear_percent_count_1/no_clear)*100,1);
    clear_percent_2:=ROUND((clear_percent_count_2/no_clear)*100,1);
    clear_percent_3:=ROUND((clear_percent_count_3/no_clear)*100,1);
    clear_percent_4:=ROUND((clear_percent_count_4/no_clear)*100,1);
    clear_percent_5:=ROUND((clear_percent_count_5/no_clear)*100,1);
  */  
    avg_clear:=ROUND(total_clear_time/no_clear,1);
--    reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
  END IF;
  
  INSERT INTO EMAS_OPR_RPRT7(yyyymm,eway_name,no_veh,avg_resp_time,avg_clear_time,
    --resp_percent,clear_percent,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3, 
    --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5, 
    no_resp,no_clear,loc_type) 
  VALUES (Rpt_Mon,cEWAY.eway_lab,no_veh,avg_resp,avg_clear,
    --resp_percent_1,clear_percent_1,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3,
    --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5,
    no_resp,no_clear,null);
END LOOP;
COMMIT;


-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_237','SP:EMAS Operational Report 7','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_237','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_237;
-----------------------------------------------------------------------------------------------------------------
/*
PROCEDURE SP_STM_EMAS_238(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 238 */

PROCEDURE SP_STM_EMAS_238(Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 238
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
/*
resp_percent_count_1	 NUMBER;
resp_percent_1		 NUMBER(4,1);
clear_percent_count_1	 NUMBER;
clear_percent_1		 NUMBER(4,1);
resp_percent_count_2	 NUMBER;
resp_percent_2		 NUMBER(4,1);
clear_percent_count_2	 NUMBER;
clear_percent_2		 NUMBER(4,1);
resp_percent_count_3	 NUMBER;
resp_percent_3		 NUMBER(4,1);
clear_percent_count_3	 NUMBER;
clear_percent_3		 NUMBER(4,1);
resp_percent_count_4	 NUMBER;
resp_percent_4		 NUMBER(4,1);
clear_percent_count_4	 NUMBER;
clear_percent_4		 NUMBER(4,1);
resp_percent_count_5	 NUMBER;
resp_percent_5		 NUMBER(4,1);
clear_percent_count_5	 NUMBER;
clear_percent_5		 NUMBER(4,1);
reco_percent		 NUMBER(4,1);
reco_percent_count	 NUMBER;
*/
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
Delete_Month_Data(Rpt_Mon,'EMAS_OPR_RPRT8');


start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each open expressway
FOR cEWAY IN (SELECT distinct eway_lab  FROM EWAY_CONFIG WHERE loc_type in (0,1)) LOOP
  --select total number of vehicle attended
  SELECT COUNT(a.ir_id) INTO no_veh_assist FROM HIST_TOW a, HIST_IR b   
      WHERE b.start_time>=start_date AND b.start_time<end_date  
      AND ((b.TYPE=0 AND b.ir_id=a.ir_id AND a.towing_type=1 )  
      OR (b.TYPE IN (3,14) AND b.ir_id=a.ir_id AND a.towing_type=1 AND a.towed_veh_cat IN (5,6)))  
      AND       b.road_name=cEWAY.eway_lab;  
      --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (b.road_name = 'KPE' and b.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))   
  -- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested
  --by lsp, ngbc on 8 Oct 04
      --AND a.depart_date>TO_DATE('1971','yyyy');

  --select total number of vehicle towed
  SELECT COUNT(a.ir_id) INTO no_veh_towed FROM HIST_TOW a, HIST_IR b   
      WHERE b.start_time>=start_date AND b.start_time<end_date  
      AND ((b.TYPE=0 AND b.ir_id=a.ir_id AND a.towing_type=0 ) 
      OR (b.TYPE IN (3,14) AND b.ir_id=a.ir_id AND a.towing_type=0 AND a.towed_veh_cat IN (5,6)))  
      --AND a.depart_date>TO_DATE('1971','yyyy') 
      AND       b.road_name=cEWAY.eway_lab ;
      --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (b.road_name = 'KPE' and b.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))  ; 
      
  no_veh := no_veh_assist + no_veh_towed;    
  
  --init for each expressway
  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0;
  /*
  clear_percent_count_1:=0;clear_percent_count_2:=0;clear_percent_count_3:=0;clear_percent_count_4:=0;clear_percent_count_5:=0;
  resp_percent_count_1:=0;resp_percent_count_2:=0;resp_percent_count_3:=0;resp_percent_count_4:=0;resp_percent_count_5:=0;
  reco_percent_count:=0;
  resp_percent_1:=0.0;resp_percent_2:=0.0;resp_percent_3:=0.0;resp_percent_4:=0.0;resp_percent_5:=0.0;
  clear_percent_1:=0.0;clear_percent_2:=0.0;clear_percent_3:=0.0;clear_percent_4:=0.0;clear_percent_5:=0.0;
  reco_percent:=0.0;  */
  
  --for accident
  FOR cIR IN (SELECT ir_id, dn_point FROM HIST_IR  WHERE  
        hist_ir.road_name=cEWAY.eway_lab  
        --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (hist_ir.road_name = 'KPE' and hist_ir.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))   
        and hist_ir.START_TIME>=start_date AND hist_ir.START_TIME<end_date AND hist_ir.TYPE=0) LOOP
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
          /*
          -- Segment 1
	  IF resp_time <= RspTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    resp_percent_count_1:=resp_percent_count_1+1;
	  END IF;
          -- Segment 2
	  IF resp_time <= RspTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    resp_percent_count_2:=resp_percent_count_2+1;
	  END IF;
          -- Segment 3
	  IF resp_time <= RspTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    resp_percent_count_3:=resp_percent_count_3+1;
	  END IF;          
          -- Segment 4
	  IF resp_time <= RspTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    resp_percent_count_4:=resp_percent_count_4+1;
	  END IF;   
          -- Segment 5
	  IF resp_time <= RspTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    resp_percent_count_5:=resp_percent_count_5+1;
	  END IF; */
          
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
          /*
	  IF clear_time<=ClrTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    clear_percent_count_1:=clear_percent_count_1+1;
	  END IF;
          IF clear_time<=ClrTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    clear_percent_count_2:=clear_percent_count_2+1;
	  END IF;
	  IF clear_time<=ClrTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    clear_percent_count_3:=clear_percent_count_3+1;
	  END IF;
	  IF clear_time<=ClrTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    clear_percent_count_4:=clear_percent_count_4+1;
	  END IF;
	  IF clear_time<=ClrTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    clear_percent_count_5:=clear_percent_count_5+1;
	  END IF; */
                    
--	  IF (resp_time+clear_time)<= (RspTime1+ClrTime1) and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;         
	END IF;
        
        if resp_flag or clear_flag then 
            INSERT INTO EMAS_OPR_RPRT8(yyyymm,eway_name,loc_type,resp_time,clear_time,dn_point) 
            VALUES (Rpt_Mon,cEWAY.eway_lab,null,resp_time,clear_time,cIR.dn_point);
        end if;
  END LOOP;
  
  --for breakdown and unattended of vehicle category 4,5
  FOR cIR IN (SELECT ir_id, dn_point FROM HIST_IR  WHERE  
        hist_ir.road_name=cEWAY.eway_lab 
        --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (hist_ir.road_name = 'KPE' and hist_ir.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))    
        and hist_ir.START_TIME>=start_date AND hist_ir.START_TIME<end_date AND hist_ir.TYPE IN (3,14)) LOOP  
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
          /*
          -- Segment 1
	  IF resp_time <= RspTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    resp_percent_count_1:=resp_percent_count_1+1;
	  END IF;
          -- Segment 2
	  IF resp_time <= RspTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    resp_percent_count_2:=resp_percent_count_2+1;
	  END IF;
          -- Segment 3
	  IF resp_time <= RspTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    resp_percent_count_3:=resp_percent_count_3+1;
	  END IF;          
          -- Segment 4
	  IF resp_time <= RspTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    resp_percent_count_4:=resp_percent_count_4+1;
	  END IF;   
          -- Segment 5
	  IF resp_time <= RspTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    resp_percent_count_5:=resp_percent_count_5+1;
	  END IF; */
          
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
          /*
	  IF clear_time<=ClrTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    clear_percent_count_1:=clear_percent_count_1+1;
	  END IF;
          IF clear_time<=ClrTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    clear_percent_count_2:=clear_percent_count_2+1;
	  END IF;
	  IF clear_time<=ClrTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    clear_percent_count_3:=clear_percent_count_3+1;
	  END IF;
	  IF clear_time<=ClrTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    clear_percent_count_4:=clear_percent_count_4+1;
	  END IF;
	  IF clear_time<=ClrTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    clear_percent_count_5:=clear_percent_count_5+1;
	  END IF; */
                    
--	  IF (resp_time+clear_time)<= (RspTime1+ClrTime1) and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;
          
	END IF;
        
        if resp_flag or clear_flag then 
            INSERT INTO EMAS_OPR_RPRT8(yyyymm,eway_name,loc_type,resp_time,clear_time,dn_point) 
            VALUES (Rpt_Mon,cEWAY.eway_lab,null,resp_time,clear_time,cIR.dn_point);
        end if;
  END LOOP;
  
  IF no_resp<>0 THEN 
  /*
    resp_percent_1:=ROUND((resp_percent_count_1/no_resp)*100,1);
    resp_percent_2:=ROUND((resp_percent_count_2/no_resp)*100,1);
    resp_percent_3:=ROUND((resp_percent_count_3/no_resp)*100,1);
    resp_percent_4:=ROUND((resp_percent_count_4/no_resp)*100,1);
    resp_percent_5:=ROUND((resp_percent_count_5/no_resp)*100,1);  
    */
    avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  
  IF no_clear<>0 THEN 
  /*
    clear_percent_1:=ROUND((clear_percent_count_1/no_clear)*100,1);
    clear_percent_2:=ROUND((clear_percent_count_2/no_clear)*100,1);
    clear_percent_3:=ROUND((clear_percent_count_3/no_clear)*100,1);
    clear_percent_4:=ROUND((clear_percent_count_4/no_clear)*100,1);
    clear_percent_5:=ROUND((clear_percent_count_5/no_clear)*100,1); 
    */
    
    avg_clear:=ROUND(total_clear_time/no_clear,1);
--    reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
  END IF;
  
  INSERT INTO EMAS_OPR_RPRT8(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,
    --resp_percent,clear_percent,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3, 
    --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5,
    no_resp,no_clear,loc_type) 
  VALUES (Rpt_Mon,cEWAY.eway_lab,no_veh,no_veh_towed,avg_resp,avg_clear,
  --resp_percent_1,clear_percent_1,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3,
  --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5,
  no_resp,no_clear,null);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_238','SP:EMAS Operational Report 8','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_238','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_238;
-------------------------------------------------------------------------------------------------------------
/*
PROCEDURE SP_STM_EMAS_239(SDN1 in Number, EDN1 in Number, SDN2 in Number, EDN2 in Number, SDN3 in Number, EDN3 in Number,
SDN4 in Number, EDN4 in Number, SDN5 in Number, EDN5 in Number, RspTime1 in Number, ClrTime1 in Number, 
RspTime2 in Number, ClrTime2 in Number, RspTime3 in Number, ClrTime3 in Number, RspTime4 in Number, ClrTime4 in Number, 
RspTime5 in Number, ClrTime5 in Number, Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 239 */

PROCEDURE SP_STM_EMAS_239(Rpt_Mon IN VARCHAR2) IS--prepare data for emas report 239
no_veh	  			 NUMBER;
resp_time			 NUMBER(9,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER(9,1);
clear_time			 NUMBER(9,1);
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER(9,1);
/*
resp_percent_count_1	 NUMBER;
resp_percent_1		 NUMBER(4,1);
clear_percent_count_1	 NUMBER;
clear_percent_1		 NUMBER(4,1);
resp_percent_count_2	 NUMBER;
resp_percent_2		 NUMBER(4,1);
clear_percent_count_2	 NUMBER;
clear_percent_2		 NUMBER(4,1);
resp_percent_count_3	 NUMBER;
resp_percent_3		 NUMBER(4,1);
clear_percent_count_3	 NUMBER;
clear_percent_3		 NUMBER(4,1);
resp_percent_count_4	 NUMBER;
resp_percent_4		 NUMBER(4,1);
clear_percent_count_4	 NUMBER;
clear_percent_4		 NUMBER(4,1);
resp_percent_count_5	 NUMBER;
resp_percent_5		 NUMBER(4,1);
clear_percent_count_5	 NUMBER;
clear_percent_5		 NUMBER(4,1);
reco_percent		 NUMBER(4,1);
reco_percent_count	 NUMBER;
*/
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
Delete_Month_Data(Rpt_Mon,'EMAS_OPR_RPRT9');

start_date := TO_DATE(Rpt_Mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each open expressway
FOR cEWAY IN (SELECT distinct eway_lab FROM EWAY_CONFIG WHERE loc_type in(0,1)) LOOP
  --select total number of vehicle attended 
  SELECT COUNT(a.ir_id) INTO no_veh FROM HIST_TOW a, HIST_IR b    
      WHERE b.start_time>=start_date AND b.start_time<end_date 
      AND ((b.TYPE=0 AND b.ir_id=a.ir_id AND a.towing_type=2)
      OR (b.TYPE IN (3,14) AND b.ir_id=a.ir_id AND a.towing_type=2 AND a.towed_veh_cat IN (5,6))) 
      AND       b.road_name=cEWAY.eway_lab ; 
      --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (b.road_name = 'KPE' and b.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))   
  -- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested
  --by lsp, ngbc on 8 Oct 04
      --AND a.depart_date>TO_DATE('1971','yyyy'); 

  --init for each expressway
  no_clear:=0;
  no_resp:=0;
  total_resp_time:=0.0;
  avg_resp:=0.0;
  total_clear_time:=0.0;
  avg_clear:=0.0; 
  /*
  clear_percent_count_1:=0;clear_percent_count_2:=0;clear_percent_count_3:=0;clear_percent_count_4:=0;clear_percent_count_5:=0;
  resp_percent_count_1:=0;resp_percent_count_2:=0;resp_percent_count_3:=0;resp_percent_count_4:=0;resp_percent_count_5:=0;
  reco_percent_count:=0;
  resp_percent_1:=0.0;resp_percent_2:=0.0;resp_percent_3:=0.0;resp_percent_4:=0.0;resp_percent_5:=0.0;
  clear_percent_1:=0.0;clear_percent_2:=0.0;clear_percent_3:=0.0;clear_percent_4:=0.0;clear_percent_5:=0.0;
  reco_percent:=0.0;  */
  
  --for accident
  FOR cIR IN (SELECT ir_id, dn_point FROM HIST_IR  WHERE  
        hist_ir.road_name=cEWAY.eway_lab 
        --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (hist_ir.road_name = 'KPE' and hist_ir.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))    
        and hist_ir.START_TIME>=start_date AND hist_ir.START_TIME<end_date AND hist_ir.TYPE=0) LOOP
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
          /*
          -- Segment 1
	  IF resp_time <= RspTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    resp_percent_count_1:=resp_percent_count_1+1;
	  END IF;
          -- Segment 2
	  IF resp_time <= RspTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    resp_percent_count_2:=resp_percent_count_2+1;
	  END IF;
          -- Segment 3
	  IF resp_time <= RspTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    resp_percent_count_3:=resp_percent_count_3+1;
	  END IF;          
          -- Segment 4
	  IF resp_time <= RspTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    resp_percent_count_4:=resp_percent_count_4+1;
	  END IF;   
          -- Segment 5
	  IF resp_time <= RspTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    resp_percent_count_5:=resp_percent_count_5+1;
	  END IF; */
          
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
          /*
	  IF clear_time<=ClrTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    clear_percent_count_1:=clear_percent_count_1+1;
	  END IF;
          IF clear_time<=ClrTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    clear_percent_count_2:=clear_percent_count_2+1;
	  END IF;
	  IF clear_time<=ClrTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    clear_percent_count_3:=clear_percent_count_3+1;
	  END IF;
	  IF clear_time<=ClrTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    clear_percent_count_4:=clear_percent_count_4+1;
	  END IF;
	  IF clear_time<=ClrTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    clear_percent_count_5:=clear_percent_count_5+1;
	  END IF; */
                    
--	  IF (resp_time+clear_time)<= (RspTime1+ClrTime1) and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;
          
	END IF;

        if resp_flag or clear_flag then 
            INSERT INTO EMAS_OPR_RPRT9(yyyymm,eway_name,loc_type,resp_time,clear_time,dn_point) 
            VALUES (Rpt_Mon,cEWAY.eway_lab,null,resp_time,clear_time,cIR.dn_point);
        end if;
  END LOOP;
  
  --for breakdown and unattended of vehicle category 5,6
  FOR cIR IN (SELECT ir_id, dn_point FROM HIST_IR  WHERE  
        hist_ir.road_name=cEWAY.eway_lab 
        --AND (cEWAY.eway_lab <> 'KPE' or (cEWAY.eway_lab = 'KPE' AND (case when (hist_ir.road_name = 'KPE' and hist_ir.loc_type = 1) then 1 else 0 end) = cEWAY.loc_type))    
        and hist_ir.START_TIME>=start_date AND hist_ir.START_TIME<end_date AND TYPE IN (3,14)) LOOP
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
          /*
          -- Segment 1
	  IF resp_time <= RspTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    resp_percent_count_1:=resp_percent_count_1+1;
	  END IF;
          -- Segment 2
	  IF resp_time <= RspTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    resp_percent_count_2:=resp_percent_count_2+1;
	  END IF;
          -- Segment 3
	  IF resp_time <= RspTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    resp_percent_count_3:=resp_percent_count_3+1;
	  END IF;          
          -- Segment 4
	  IF resp_time <= RspTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    resp_percent_count_4:=resp_percent_count_4+1;
	  END IF;   
          -- Segment 5
	  IF resp_time <= RspTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    resp_percent_count_5:=resp_percent_count_5+1;
	  END IF; */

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
          /*
	  IF clear_time<=ClrTime1 and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
	    clear_percent_count_1:=clear_percent_count_1+1;
	  END IF;
          IF clear_time<=ClrTime2 and (cIR.dn_point >= SDN2 and cIR.dn_point <= EDN2) THEN
	    clear_percent_count_2:=clear_percent_count_2+1;
	  END IF;
	  IF clear_time<=ClrTime3 and (cIR.dn_point >= SDN3 and cIR.dn_point <= EDN3) THEN
	    clear_percent_count_3:=clear_percent_count_3+1;
	  END IF;
	  IF clear_time<=ClrTime4 and (cIR.dn_point >= SDN4 and cIR.dn_point <= EDN4) THEN
	    clear_percent_count_4:=clear_percent_count_4+1;
	  END IF;
	  IF clear_time<=ClrTime5 and (cIR.dn_point >= SDN5 and cIR.dn_point <= EDN5) THEN
	    clear_percent_count_5:=clear_percent_count_5+1;
	  END IF; */
                    
--	  IF (resp_time+clear_time)<= (RspTime1+ClrTime1) and (cIR.dn_point >= SDN1 and cIR.dn_point <= EDN1) THEN
--	    reco_percent_count:=reco_percent_count+1;
--	  END IF;         
	END IF;

        if resp_flag or clear_flag then 
            INSERT INTO EMAS_OPR_RPRT9(yyyymm,eway_name,loc_type,resp_time,clear_time,dn_point) 
            VALUES (Rpt_Mon,cEWAY.eway_lab,null,resp_time,clear_time,cIR.dn_point);
        end if;
  END LOOP;
  
  IF no_resp<>0 THEN 
  /*
    resp_percent_1:=ROUND((resp_percent_count_1/no_resp)*100,1);
    resp_percent_2:=ROUND((resp_percent_count_2/no_resp)*100,1);
    resp_percent_3:=ROUND((resp_percent_count_3/no_resp)*100,1);
    resp_percent_4:=ROUND((resp_percent_count_4/no_resp)*100,1);
    resp_percent_5:=ROUND((resp_percent_count_5/no_resp)*100,1);
   */ 
    avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  
  IF no_clear<>0 THEN 
  /*
    clear_percent_1:=ROUND((clear_percent_count_1/no_clear)*100,1);
    clear_percent_2:=ROUND((clear_percent_count_2/no_clear)*100,1);
    clear_percent_3:=ROUND((clear_percent_count_3/no_clear)*100,1);
    clear_percent_4:=ROUND((clear_percent_count_4/no_clear)*100,1);
    clear_percent_5:=ROUND((clear_percent_count_5/no_clear)*100,1);
   */ 
    avg_clear:=ROUND(total_clear_time/no_clear,1);
--    reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
  END IF;
  
  INSERT INTO EMAS_OPR_RPRT9(yyyymm,eway_name,no_veh,avg_resp_time,avg_clear_time,
    --resp_percent,clear_percent,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3, 
    --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5,
    no_resp,no_clear,loc_type) 
  VALUES (Rpt_Mon,cEWAY.eway_lab,no_veh,avg_resp,avg_clear,
  --resp_percent_1,clear_percent_1,resp_percent_2,clear_percent_2,resp_percent_3,clear_percent_3,
  --resp_percent_4,clear_percent_4,resp_percent_5,clear_percent_5,
  no_resp,no_clear,null);
END LOOP;
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS_239','SP:EMAS Operational Report 8','PARAMETERS: Report Month: '||Rpt_Mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS_239','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS_239;
----------------------------------------------------------------------------------------------------------------
END STM_EMAS_OPR_RPT;

/
