--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package Body EMAS24
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE BODY "DBO"."EMAS24" AS

PROCEDURE SP_EMAS24 IS--start all the procedures for emas report 24
last_month			CHAR(6);

BEGIN

SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO last_month FROM dual;
SP_EMAS241(last_month);
SP_EMAS242(last_month);
SP_EMAS243(last_month);
SP_EMAS244(last_month);
SP_EMAS245(last_month);
SP_EMAS246(last_month);
SP_EMAS247(last_month);
SP_EMAS248(last_month);

END SP_EMAS24;

FUNCTION WEEKDAY(mdate IN DATE) RETURN BOOLEAN IS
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
END WEEKDAY;


--etwcs_1622	103048174
--etwcs_1621	103064495
--etwcs_1644	103068043
--etwcs_1641	103068042
--etwcs_1648	103114035
--etwcs_1648b	103114036
--etwcs_1647	103064742
--etwcs_1604	103065470
--etwcs_1601	103103039
--etwcs_1616	103067999
--etwcs_1611	103103878
PROCEDURE SP_EMAS241(last_mon IN VARCHAR2) IS--prepare data for emas 241
dummyDate DATE;
LINK	  NUMBER(9);
start_date DATE;
end_date DATE;
ms_date DATE;
me_date DATE;
mc  NUMBER;
avg_cs_daily		NUMBER;
avg_kj_daily		NUMBER;
temp_count			NUMBER;
i					NUMBER(1);
max_hour			DATE;
max_count		NUMBER;
total_am_cs_sb_count   NUMBER;
total_pm_cs_sb_count   NUMBER;
total_am_kj_sb_count   NUMBER;
total_pm_kj_sb_count   NUMBER;
total_am_cs_nb_count   NUMBER;
total_pm_cs_nb_count   NUMBER;
total_am_kj_nb_count   NUMBER;
total_pm_kj_nb_count   NUMBER;
weekday_count			   NUMBER;
cs_count_hour7				   NUMBER;
cs_count_hour8				   NUMBER;
cs_count_hour9				   NUMBER;
cs_count_hour17			   NUMBER;
cs_count_hour18			   NUMBER;
cs_count_hour19			   NUMBER;
kj_count_hour7				   NUMBER;
kj_count_hour8				   NUMBER;
kj_count_hour9				   NUMBER;
kj_count_hour17			   NUMBER;
kj_count_hour18			   NUMBER;
kj_count_hour19			   NUMBER;
am_peak					   VARCHAR2(20);
pm_peak					   VARCHAR2(20);
avg_am_nb			   NUMBER;
avg_am_sb			   NUMBER;
avg_pm_nb			   NUMBER;
avg_pm_sb			   NUMBER;
i					   NUMBER;
BEGIN
--delete data from table: EAMS241_TEMP
EXECUTE IMMEDIATE 'truncate table EMAS241_TEMP';
dbms_output.put_line('table emas241_temp truncated');
COMMIT;

--delete the data of this month from the table  
Delete_Month_Data(last_mon,'emas241');

weekday_count:=0;
dummyDate:=TO_DATE('1971','YYYY');
start_date:=TO_DATE(last_mon||'01 000000','YYYYMMDD HH24MISS');
end_date:=ADD_MONTHS(start_date,1);
ms_date:=start_date;
--calculate one hour traffic count for each selected detector for weekdays in the whole month
WHILE ms_date<end_date LOOP
  --calculate one hour traffic count for each selected detector for 7-9 and 17-19
  IF WEEKDAY(ms_date) THEN--weekday
    weekday_count:=weekday_count+1;
    FOR cLINK IN (SELECT link_id FROM EMAS241_EQUIP_MAPPING) LOOP
	  me_date:=ms_date+6/24;
	  FOR i IN 0..2 LOOP
        IF cLINK.link_id= 103114035 THEN--CD1648 must be added with CB1648B
	    --SELECT NVL(SUM(ROUND(vol/12)),0) INTO mc FROM HIST_EMAS_TRAFFIC_MEASURE
		--Changed by ChunHua on 140504 to cater for missing ponit of selected detector camera  
		  SELECT NVL(AVG(ROUND(vol)),0) INTO mc FROM HIST_EMAS_TRAFFIC_MEASURE
	        WHERE date_time>(me_date+i/24) AND date_time<=(me_date+(1+i)/24) AND link_id IN (cLINK.link_id,103114036);
	    ELSE
		--Changed by ChunHua on 140504 to cater for missing ponit of selected detector camera
        --  SELECT NVL(SUM(ROUND(vol/12)),0) INTO mc FROM HIST_EMAS_TRAFFIC_MEASURE
		   SELECT NVL(AVG(ROUND(vol)),0) INTO mc FROM HIST_EMAS_TRAFFIC_MEASURE
	    	WHERE date_time>(me_date+i/24) AND date_time<=(me_date+(1+i)/24) AND link_id=cLINK.link_id;
	    END IF;
	    INSERT INTO EMAS241_TEMP(date_time,LINK,traffic_count) VALUES (me_date+(1+i)/24,cLINK.link_id,mc);
      END LOOP;
	  me_date:=ms_date+16/24;
	  FOR i IN 0..2 LOOP
        IF cLINK.link_id= 103114035 THEN--CD1648 must be added with CB1648B
	      --Changed by ChunHua on 140504 to cater for missing ponit of selected detector camera
		  --SELECT NVL(SUM(ROUND(vol/12)),0) INTO mc FROM HIST_EMAS_TRAFFIC_MEASURE
	  		SELECT NVL(AVG(ROUND(vol)),0) INTO mc FROM HIST_EMAS_TRAFFIC_MEASURE
	        WHERE date_time>(me_date+i/24) AND date_time<=(me_date+(1+i)/24) AND link_id IN (cLINK.link_id,103114036);
	    ELSE
		 --Changed by ChunHua on 140504 to cater for missing ponit of selected detector camera
         -- SELECT NVL(SUM(ROUND(vol/12)),0) INTO mc FROM HIST_EMAS_TRAFFIC_MEASURE
           SELECT NVL(AVG(ROUND(vol)),0) INTO mc FROM HIST_EMAS_TRAFFIC_MEASURE
	        WHERE date_time>(me_date+i/24) AND date_time<=(me_date+(1+i)/24) AND link_id=cLINK.link_id;
	    END IF;
	    INSERT INTO EMAS241_TEMP(date_time,LINK,traffic_count) VALUES (me_date+(1+i)/24,cLINK.link_id,mc);
      END LOOP;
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
dbms_output.put_line('temp_count='||temp_count);
dbms_output.put_line('avg_cs_daily='||avg_cs_daily);

--calculate for the whole month traffic volume for kg java tunnel
--CD1604 and CD1601
SELECT SUM(ROUND(vol/12)) INTO temp_count FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>start_date
  AND date_time<=end_date AND link_id IN (103065470,103103039);
avg_kj_daily:=ROUND(temp_count/(end_date-start_date));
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
--for each day
WHILE ms_date<end_date LOOP
  --get morning peak volume
  --choose the maximum value for chin swee tunnel;
  --(south bound)CD1621, CD1641, CD1647
  FOR cMAX IN (SELECT date_time,traffic_count FROM EMAS241_TEMP
	WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
	AND LINK IN (103064495,103068042,103064742)
	AND traffic_count=(SELECT MAX(traffic_count) FROM EMAS241_TEMP
	WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
    AND LINK IN (103064495,103068042,103064742)) ORDER BY date_time) LOOP
	max_count:=cMAX.traffic_count;
	max_hour:=cMAX.date_time;
	--dbms_output.put_line(max_count);
	--dbms_output.put_line(to_char(max_hour,'YYYMMDD HH24'));
	total_am_cs_sb_count:=total_am_cs_sb_count+max_count;
	--(north bound)CD1622, CD1644, CD1648
	SELECT MAX(traffic_count) INTO max_count FROM EMAS241_TEMP
	  WHERE date_time=max_hour AND LINK IN (103048174,103068043,103114035);
	--dbms_output.put_line(max_count);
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
	
  --choose the maximum value for kg java tunnel;
  --(south bound)CD1601, CD1611
  FOR cMAX IN (SELECT date_time,traffic_count FROM EMAS241_TEMP
	WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
	AND LINK IN (103103039,103103878)
	AND traffic_count=(SELECT MAX(traffic_count) FROM EMAS241_TEMP
	WHERE date_time>=(ms_date+7/24) AND date_time<=(ms_date+9/24)
    AND LINK IN (103103039,103103878)) ORDER BY date_time) LOOP
	max_count:=cMAX.traffic_count;
	max_hour:=cMAX.date_time;
	--dbms_output.put_line(max_count);
	--dbms_output.put_line(to_char(max_hour,'YYYMMDD HH24'));
	total_am_kj_sb_count:=total_am_kj_sb_count+max_count;
	--(north bound)CD1604, CD1616
	SELECT MAX(traffic_count) INTO max_count FROM EMAS241_TEMP
	  WHERE date_time=max_hour AND LINK IN (103065470,103067999);
	--dbms_output.put_line(max_count);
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
	
  --get afternoon peak volume
  --choose the maximum value for chin swee tunnel;
  --(north bound)CD1622, CD1644, CD1648 
  FOR cMAX IN (SELECT date_time,traffic_count FROM EMAS241_TEMP
	WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24)
	AND LINK IN (103048174,103068043,103114035)
	AND traffic_count=(SELECT MAX(traffic_count) FROM EMAS241_TEMP
	WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24)
    AND LINK IN (103048174,103068043,103114035)) ORDER BY date_time) LOOP
	max_hour:=cMAX.date_time;
	max_count:=cMAX.traffic_count;
	--dbms_output.put_line(max_count);
	--dbms_output.put_line(to_char(max_hour,'YYYMMDD HH24'));
	total_pm_cs_nb_count:=total_pm_cs_nb_count+max_count;
	--(south bound)CD1621 CD1641 CD1647
	SELECT MAX(traffic_count) INTO max_count FROM EMAS241_TEMP
	  WHERE date_time=max_hour AND LINK IN (103064495,103068042,103064742);
	--dbms_output.put_line(max_count);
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
	
  --choose the maximum value for kg java tunnel;
  --(north bound)CD1604, CD1616
  FOR cMAX4 IN (SELECT date_time,traffic_count FROM EMAS241_TEMP
	WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24)
	AND LINK IN (103065470,103067999)
	AND traffic_count=(SELECT MAX(traffic_count) FROM EMAS241_TEMP
	WHERE date_time>=(ms_date+17/24) AND date_time<=(ms_date+19/24)
    AND LINK IN (103065470,103067999)) ORDER BY date_time) LOOP
	max_hour:=cMAX4.date_time;
	max_count:=cMAX4.traffic_count;
	dbms_output.put_line(max_count);
	dbms_output.put_line(TO_CHAR(max_hour,'YYYMMDD HH24'));
	total_pm_kj_nb_count:=total_pm_kj_nb_count+max_count;
	--(south bound)CD1601, CD1611
	SELECT MAX(traffic_count) INTO max_count FROM EMAS241_TEMP
	  WHERE date_time=max_hour AND LINK IN (103103039,103103878);
	--dbms_output.put_line(max_count);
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
  ms_date:=ms_date+1;
  --dbms_output.put_line('current date:'||TO_CHAR(ms_date,'YYYYMMDD'));
END LOOP;
--dbms_output.put_line('weekday_count:'||weekday_count);
--dbms_output.put_line('total_am_cs_nb_count:'||total_am_cs_nb_count);
--dbms_output.put_line('total_am_cs_sb_count:'||total_am_cs_sb_count);
--dbms_output.put_line('total_pm_cs_nb_count:'||total_pm_cs_nb_count);
--dbms_output.put_line('total_pm_cs_sb_count:'||total_pm_cs_sb_count);
avg_am_nb:=ROUND(total_am_cs_nb_count/weekday_count);
avg_am_sb:=ROUND(total_am_cs_sb_count/weekday_count);
avg_pm_nb:=ROUND(total_pm_cs_nb_count/weekday_count);
avg_pm_sb:=ROUND(total_pm_cs_sb_count/weekday_count);

dbms_output.put_line('avg_cs_daily='||avg_cs_daily);

INSERT INTO EMAS241 (traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb,seg_name,
  count_hour7,count_hour8,count_hour9,count_hour17,count_hour18,count_hour19,yyyymm)
  VALUES(avg_cs_daily,avg_am_nb,avg_am_sb,avg_pm_nb,avg_pm_sb,'CS',
  cs_count_hour7,cs_count_hour8,cs_count_hour9,cs_count_hour17,cs_count_hour18,cs_count_hour19,last_mon);
--dbms_output.put_line('total_am_kj_nb_count:'||total_am_kj_nb_count);
--dbms_output.put_line('total_am_kj_sb_count:'||total_am_kj_sb_count);
--dbms_output.put_line('total_pm_kj_nb_count:'||total_pm_kj_nb_count);
--dbms_output.put_line('total_pm_kj_sb_count:'||total_pm_kj_sb_count);

dbms_output.put_line('avg_cs_daily='||avg_cs_daily);
dbms_output.put_line('avg_pm_nb='||avg_pm_nb);
dbms_output.put_line('last_mon='||last_mon);


avg_am_nb:=ROUND(total_am_kj_nb_count/weekday_count);
avg_am_sb:=ROUND(total_am_kj_sb_count/weekday_count);
avg_pm_nb:=ROUND(total_pm_kj_nb_count/weekday_count);
avg_pm_sb:=ROUND(total_pm_kj_sb_count/weekday_count);
INSERT INTO EMAS241 (traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb,seg_name,
  count_hour7,count_hour8,count_hour9,count_hour17,count_hour18,count_hour19,yyyymm)
  VALUES(avg_kj_daily,avg_am_nb,avg_am_sb,avg_pm_nb,avg_pm_sb,'KJ',
  kj_count_hour7,kj_count_hour8,kj_count_hour9,kj_count_hour17,kj_count_hour18,kj_count_hour19,last_mon);

--added by Liu dong shan on 11-aug-2004 for keeping data consistence with table EMAS271  
UPDATE 	EMAS241 
SET 	(traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb)=
		(SELECT 	traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb 
		FROM		EMAS271 
  		WHERE 		road_name IN ('KG JAVA') 
		AND 		yyyymm=last_mon)	
WHERE	seg_name='KJ'
AND		yyyymm=last_mon;
   
UPDATE 	EMAS241 
SET 	(traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb)=
		(SELECT 	traffic_vol,am_peak_nb,am_peak_sb,pm_peak_nb,pm_peak_sb 
		FROM		EMAS271 
  		WHERE 		road_name IN ('CHIN SWEE') 
		AND 		yyyymm=last_mon)	
WHERE	seg_name='CS'
AND		yyyymm=last_mon;

COMMIT;


END SP_EMAS241;

PROCEDURE SP_EMAS242(last_mon IN VARCHAR2) IS--prepare data for emas report 242
start_date			DATE;
end_date			DATE;
m_acc				NUMBER;--motor count for accident
c_acc				NUMBER;--car count for accident
v_acc				NUMBER;--van count for accident
p_acc				NUMBER;--pickup count for accident
t_acc				NUMBER;--heavy truck count for accident
b_acc				NUMBER;--bus count for accident
m_me				NUMBER;--motor count for breakdown (M&E)
m_ft				NUMBER;--motor count for breakdown (FT)
m_np				NUMBER;--motor count for breakdown (NP)
m_oth				NUMBER;--motor count for breakdown (OTH)
c_me				NUMBER;--car count for breakdown (M&E)
c_ft				NUMBER;--car count for breakdown (FT)
c_np				NUMBER;--car count for breakdown (NP)
c_oth				NUMBER;--car count for breakdown (OTH)
v_me				NUMBER;--van count for breakdown (M&E)
v_ft				NUMBER;--van count for breakdown (FT)
v_np				NUMBER;--van count for breakdown (NP)
v_oth				NUMBER;--van count for breakdown (OTH)
p_me				NUMBER;--pickup count for breakdown (M&E)
p_ft				NUMBER;--pickup count for breakdown (FT)
p_np				NUMBER;--pickup count for breakdown (NP)
p_oth				NUMBER;--pickup count for breakdown (OTH)
t_me				NUMBER;--heavy truct count for breakdown (M&E)
t_ft				NUMBER;--heavy truct count for breakdown (FT)
t_np				NUMBER;--heavy truct count for breakdown (NP)
t_oth				NUMBER;--heavy truct count for breakdown (OTH)
b_me				NUMBER;--bus count for breakdown (M&E)
b_ft				NUMBER;--bus count for breakdown (FT)
b_np				NUMBER;--bus count for breakdown (NP)
b_oth				NUMBER;--bus count for breakdown (OTH)
m_una				NUMBER;--motor count for unattend vehicle
c_una				NUMBER;--car count for unattend vehicle
v_una				NUMBER;--van count for unattend vehicle
p_una				NUMBER;--pickup count for unattend vehicle
t_una				NUMBER;--heavy truck count for unattend vehicle
b_una				NUMBER;--bus count for unattend vehicle

BEGIN
 
--delete the data of this month from the table  
Delete_Month_Data(last_mon,'emas242');

start_date := TO_DATE(last_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);

--for all the tunnel expressways
FOR cEWAY IN (SELECT eway_lab FROM eway_config WHERE loc_type=1) LOOP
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
		AND start_time<end_date AND road_name=cEWAY.eway_lab AND TYPE IN (0,3,14)) LOOP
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
			   ELSIF cCOUNT.breakdown_type=2 THEN--M&E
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
	INSERT INTO EMAS242 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (last_mon,cEWAY.eway_lab,m_me,m_ft,m_np,m_acc,m_una,m_oth,0);
	--car/taxi record
	INSERT INTO EMAS242 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (last_mon,cEWAY.eway_lab,c_me,c_ft,c_np,c_acc,c_una,c_oth,1);
	--van(goods) record
	INSERT INTO EMAS242 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (last_mon,cEWAY.eway_lab,v_me,v_ft,v_np,v_acc,v_una,v_oth,2);
	--pickup records
	INSERT INTO EMAS242 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (last_mon,cEWAY.eway_lab,p_me,p_ft,p_np,p_acc,p_una,p_oth,3);
	--heavy truck record
	INSERT INTO EMAS242 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (last_mon,cEWAY.eway_lab,t_me,t_ft,t_np,t_acc,t_una,t_oth,4);
	--bus record
	INSERT INTO EMAS242 (yyyymm,eway_name,me,ft,np,acc,unattend,oth,veh_cat)
	   VALUES (last_mon,cEWAY.eway_lab,b_me,b_ft,b_np,b_acc,b_una,b_oth,5);
	
	COMMIT;
END LOOP;
END SP_EMAS242;

PROCEDURE SP_EMAS243(last_mon IN VARCHAR2) IS--prepare data for emas report 243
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
mon_day				 DATE;
temp_count1			 NUMBER;
temp_count2			 NUMBER;
i					 NUMBER;
week_count			 NUMBER;
mil_km_travelled	 NUMBER(9,2);

BEGIN

--delete the data of this month from the table  
Delete_Month_Data(last_mon,'emas243');

--This report is only for CTE Tunnle
start_date := TO_DATE(last_mon||'01 000000','YYYYMMDD HH24MISS');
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

--total number of breakdown and unattend vehicle cases for CTE tunnel 
SELECT COUNT(*) INTO no_bkdn_case FROM HIST_IR WHERE start_time>=start_date
  AND start_time<end_date AND road_name='TUN' AND TYPE IN (3,14);

ms_date:=TRUNC(start_date,'D')+1;--first monday;
WHILE (ms_date+6)<end_date LOOP
  --initial for every week
  temp_count1:=0;
  temp_count2:=0;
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
  dbms_output.put_line('DATE:'||TO_CHAR(ms_date,'YYYYMMDD'));
  --for CD 1648B
  SELECT NVL(SUM(ROUND(vol/12)),0) INTO cd1648b_weekly_count FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>ms_date
    AND date_time<=(ms_date+7) AND link_id=103114036;
  dbms_output.put_line('CD1648B:'||cd1648b_weekly_count);
  --for CD 1644
  SELECT NVL(SUM(ROUND(vol/12)),0) INTO cd1644_weekly_count FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>ms_date
    AND date_time<=(ms_date+7) AND link_id=103068043;
  dbms_output.put_line('CD1644:'||cd1644_weekly_count);
  --for CD 1641
  SELECT NVL(SUM(ROUND(vol/12)),0) INTO cd1641_weekly_count FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>ms_date
    AND date_time<=(ms_date+7) AND link_id=103068042;
  dbms_output.put_line('CD1641:'||cd1641_weekly_count);
  FOR i IN 0..6 LOOP
    --or Slip M (CD1622-CD1644)
    --CD1622
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count1 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103048174;
	--dbms_output.put_line('CD1622:'||temp_count1);
	--dbms_output.put_line(TO_CHAR(ms_date,'YYYYMMDD HH24MISS'));
	--CD1644
	SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count2 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103068043;
	--dbms_output.put_line('CD1644:'||temp_count2);
	slipm_weekly_count:=slipm_weekly_count+temp_count1-temp_count2;
	
	--for Slip G (CD1616-CD1622)
	--CD1616
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count1 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103067999;
	--CD1622
	SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count2 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103048174;
	slipg_weekly_count:=slipg_weekly_count+temp_count1-temp_count2;
	
	--for Slip C (CD1604-CD1616)
	--CD1604
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count1 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103065470;
	--CD1616
	SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count2 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103067999;
	slipc_weekly_count:=slipc_weekly_count+temp_count1-temp_count2;
	
	--for Slip L (CD1647-CD1641)
	--CD1647
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count1 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103064742;
	--CD1641
	SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count2 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103068042;
	slipl_weekly_count:=slipl_weekly_count+temp_count1-temp_count2;
	
	--for Slip N (CD1621-CD1641)
	--CD1621
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count1 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103064495;
	--CD1641
	SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count2 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103068042;
	slipn_weekly_count:=slipn_weekly_count+temp_count1-temp_count2;
	
	--for Slip H (CD1611-CD1621)
	--CD1611
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count1 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103103878;
	--CD1621
	SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count2 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103064495;
	sliph_weekly_count:=sliph_weekly_count+temp_count1-temp_count2;
	
	--for Slip D (CD1601-CD1611)
	--CD1601
    SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count1 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103103039;
	--CD1611
	SELECT NVL(SUM(ROUND(vol/12)),0) INTO temp_count2 FROM HIST_EMAS_TRAFFIC_MEASURE WHERE date_time>(ms_date+i)
      AND date_time<=(ms_date+1+i) AND link_id=103103878;
	slipd_weekly_count:=slipd_weekly_count+temp_count1-temp_count2;
  END LOOP;
  dbms_output.put_line('SlipM:'||slipm_weekly_count);
  dbms_output.put_line('SlipG:'||slipg_weekly_count);
  dbms_output.put_line('SlipC:'||slipc_weekly_count);
  dbms_output.put_line('SlipL:'||slipl_weekly_count);
  dbms_output.put_line('SlipN:'||slipn_weekly_count);
  dbms_output.put_line('SlipH:'||sliph_weekly_count);
  dbms_output.put_line('SlipD:'||slipd_weekly_count);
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
  dbms_output.put_line('CD1648B:'||cd1648b_daily_count);
  dbms_output.put_line('CD1644:'||cd1644_daily_count);
  dbms_output.put_line('CD1641:'||cd1641_daily_count);
  dbms_output.put_line('SlipM:'||slipm_daily_count);
  dbms_output.put_line('SlipG:'||slipg_daily_count);
  dbms_output.put_line('SlipC:'||slipc_daily_count);
  dbms_output.put_line('SlipL:'||slipl_daily_count);
  dbms_output.put_line('SlipN:'||slipn_daily_count);
  dbms_output.put_line('SlipH:'||sliph_daily_count);
  dbms_output.put_line('SlipD:'||slipd_daily_count);
  week_count:=week_count+1;
  dbms_output.put_line('week:'||week_count);
  ms_date:=ms_date+7;
END LOOP;
dbms_output.put_line('CD1648B:'||cd1648b_daily_count);
dbms_output.put_line('CD1644:'||cd1644_daily_count);
dbms_output.put_line('CD1641:'||cd1641_daily_count);
dbms_output.put_line('SlipM:'||slipm_daily_count);
dbms_output.put_line('SlipG:'||slipg_daily_count);
dbms_output.put_line('SlipC:'||slipc_daily_count);
dbms_output.put_line('SlipL:'||slipl_daily_count);
dbms_output.put_line('SlipN:'||slipn_daily_count);
dbms_output.put_line('SlipH:'||sliph_daily_count);
dbms_output.put_line('SlipD:'||slipd_daily_count);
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
INSERT INTO EMAS243 (yyyymm,eway_name,no_bkdn,bkdn_rate,no_fatal,no_injury,no_minor,acc_rate)
  VALUES (last_mon,'TUN',no_bkdn_case,bkdn_rate,no_fatal,no_injury,no_minor,acc_rate);
COMMIT;
END SP_EMAS243;

PROCEDURE SP_EMAS244(last_mon IN VARCHAR2) IS--prepare data from emas report 244
start_date			DATE;
end_date			DATE;
no_sos_case			 NUMBER;
no_case				 NUMBER;
sos_percent			 NUMBER(4,1);
BEGIN

--delete the data of this month from the table  
Delete_Month_Data(last_mon,'emas244');

start_date := TO_DATE(last_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
--for all the tunnel expressways
FOR cEWAY IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=1) LOOP
  SELECT COUNT(*) INTO no_case FROM HIST_IR WHERE start_time>=start_date
    AND start_time<end_date AND road_name=cEWAY.eway_lab AND TYPE IN (0,3,14);
  SELECT COUNT(*) INTO no_sos_case FROM HIST_IR WHERE start_time>=start_date
    AND start_time<end_date AND road_name=cEWAY.eway_lab AND TYPE IN (0,3,14) AND source=0;
  IF no_case=0 THEN
    sos_percent:=0;
  ELSE
    sos_percent:=ROUND((no_sos_case/no_case)*100,1);
  END IF;
  INSERT INTO EMAS244(yyyymm,eway_name,sos_case,sos_percent) VALUES (last_mon,cEWAY.eway_lab,no_sos_case,sos_percent);
END LOOP;
COMMIT;
END SP_EMAS244;

PROCEDURE SP_EMAS245(last_mon IN VARCHAR2) IS--prepare data for emas report 245
no_veh	  			 NUMBER;
no_veh_towed	 	 NUMBER;
clear_time			 NUMBER(5,1);
resp_time			 NUMBER(5,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER(6,1);
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER(6,1);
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
BEGIN
 
--delete the data of this month from the table  
Delete_Month_Data(last_mon,'emas245');

start_date := TO_DATE(last_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each tunnel expressway
FOR cEWAY IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=1) LOOP
  --select total number of vehicle attended 
SELECT COUNT(a.ir_id) INTO no_veh 
FROM HIST_TOW a, HIST_IR b
WHERE b.start_time>=start_date 
AND b.start_time<end_date 
AND b.road_name=cEWAY.eway_lab
AND b.TYPE IN (0,3,14) 
AND b.ir_id=a.ir_id 
AND a.towing_type IN (0,1)
-- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested by lsp, ngbc on 8 Oct 04
AND a.depart_date>TO_DATE('1971','yyyy'); 

  --select total number of vehicle towed
  SELECT COUNT(a.ir_id) INTO no_veh_towed FROM HIST_TOW a, HIST_IR b
	WHERE b.start_time>=start_date AND b.start_time<end_date AND b.road_name=cEWAY.eway_lab
	AND b.TYPE IN (0,3,14) AND b.ir_id=a.ir_id AND a.towing_type=0;
  --init for each tunnel expressway
  no_clear:=0;
  no_resp:=0;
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
	AND road_name=cEWAY.EWAY_LAB AND TYPE IN (0,3,14)) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	resp_time:=0.0;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate AND notify_date>dummyDate
	  AND TOWING_TYPE IN (0,1) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  resp_time:=cRESP.rtime;
	  total_resp_time:=total_resp_time+resp_time;
	  no_resp:=no_resp+1;
	  IF resp_time<=10 THEN
	    resp_percent_count:=resp_percent_count+1;
	  END IF;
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
	IF clear_flag THEN
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  --dbms_output.put_line('clear time:'||clear_time);
	  total_clear_time:=total_clear_time+clear_time;
	  no_clear:=no_clear+1;
	  --dbms_output.put_line('no clear:'||no_clear);
	  IF clear_time<=8 THEN
	    clear_percent_count:=clear_percent_count+1;
	  END IF;
	  IF (resp_time+clear_time)<=18 THEN
	    reco_percent_count:=reco_percent_count+1;
	  END IF;
	END IF;
  END LOOP;
  IF no_resp<>0 THEN
    resp_percent:=ROUND((resp_percent_count/no_resp)*100,1);
	avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  IF no_clear<>0 THEN
    avg_clear:=ROUND(total_clear_time/no_clear,1);
    clear_percent:=ROUND((clear_percent_count/no_clear)*100,1);
	reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
  END IF;
  INSERT INTO EMAS245(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,
    resp_percent,clear_percent,reco_percent) VALUES (last_mon,cEWAY.eway_lab,no_veh,
	no_veh_towed,avg_resp,avg_clear,resp_percent,clear_percent,reco_percent);
END LOOP;
COMMIT;
END SP_EMAS245;

PROCEDURE SP_EMAS246(last_mon IN VARCHAR2) IS--prepare data for emas report 246
no_veh	  			 NUMBER;
no_veh_towed	 	 NUMBER;
resp_time			 NUMBER(5,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER(6,1);
clear_time			 NUMBER(5,1);
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER(6,1);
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
						
BEGIN

--delete the data of this month from the table  
Delete_Month_Data(last_mon,'emas246');

start_date := TO_DATE(last_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each tunnel expressway
FOR cEWAY IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=1) LOOP
  --dbms_output.put_line(to_char(start_date,'YYYYMMDD HH24MISS'));
  --dbms_output.put_line(to_char(end_date,'YYYYMMDD HH24MISS'));
  --select total number of vehicle attended dbms_output.put_line('eway lab:'||cEWAY.eway_lab);
SELECT COUNT(a.ir_id) INTO no_veh 
FROM HIST_TOW a, HIST_IR b
WHERE b.start_time>=start_date 
AND b.start_time<end_date 
AND b.road_name=cEWAY.eway_lab
AND b.TYPE IN (3,14) 
AND b.ir_id=a.ir_id 
AND a.towing_type IN (0,1) 
AND a.towed_veh_cat IN (1,2,3,4)
-- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested by lsp, ngbc on 8 Oct 04
AND a.depart_date>TO_DATE('1971','yyyy'); 


  --dbms_output.put_line('no veh:'||no_veh);
  --select total number of vehicle towed
  SELECT COUNT(a.ir_id) INTO no_veh_towed FROM HIST_TOW a, HIST_IR b
	WHERE b.start_time>=start_date AND b.start_time<end_date AND b.road_name=cEWAY.eway_lab
	AND b.TYPE IN (3,14) AND b.ir_id=a.ir_id AND a.towing_type=0 AND a.towed_veh_cat IN (1,2,3,4);
  --dbms_output.put_line('no veh towed :'||no_veh_towed);
  --init for each expressway
  no_clear:=0;
  no_resp:=0;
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
	AND road_name=cEWAY.EWAY_LAB AND TYPE IN (3,14)) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	resp_time:=0.0;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate 
	  AND notify_date>dummyDate
	  AND TOWING_TYPE IN (0,1) AND towed_veh_cat IN (1,2,3,4) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  resp_time:=cRESP.rtime;
	  total_resp_time:=total_resp_time+resp_time;
	  no_resp:=no_resp+1;
	  IF resp_time<=10 THEN
	    resp_percent_count:=resp_percent_count+1;
	  END IF;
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
	IF clear_flag THEN
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clear_time;
	  no_clear:=no_clear+1;
	  IF clear_time<=8 THEN
	    clear_percent_count:=clear_percent_count+1;
	  END IF;
	  IF (resp_time+clear_time)<=18 THEN
	    reco_percent_count:=reco_percent_count+1;
	  END IF;
	END IF;
  END LOOP;
  IF no_resp<>0 THEN
    resp_percent:=ROUND((resp_percent_count/no_resp)*100,1);
	avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  IF no_clear<>0 THEN
    avg_clear:=ROUND(total_clear_time/no_clear,1);
    clear_percent:=ROUND((clear_percent_count/no_clear)*100,1);
	reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
  END IF;
  INSERT INTO EMAS246(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,
    resp_percent,clear_percent,reco_percent) VALUES (last_mon,cEWAY.eway_lab,no_veh,
	no_veh_towed,avg_resp,avg_clear,resp_percent,clear_percent,reco_percent);
END LOOP;
COMMIT;
END SP_EMAS246;

PROCEDURE SP_EMAS247(last_mon IN VARCHAR2) IS--prepare data for emas report 247
no_veh	  			 NUMBER;
no_veh_towed	 	 NUMBER;
resp_time			 NUMBER(5,1);
total_resp_time		NUMBER(9,1);
no_resp				 NUMBER;
avg_resp			 NUMBER(6,1);
clear_time			 NUMBER(5,1);
no_clear			 NUMBER;
total_clear_time	NUMBER(9,1);
avg_clear			 NUMBER(6,1);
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
BEGIN							  
--delete the data of this month from the table  
Delete_Month_Data(last_mon,'emas247');


start_date := TO_DATE(last_mon||'01 000000','YYYYMMDD HH24MISS');
end_date := ADD_MONTHS(start_date,1);
dummyDate := TO_DATE('1971','YYYY');

--for each tunnel expressway
FOR cEWAY IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=1) LOOP
  --select total number of vehicle attended
SELECT COUNT(a.ir_id) INTO no_veh 
FROM HIST_TOW a, HIST_IR b
WHERE b.start_time>=start_date 
AND b.start_time<end_date 
AND b.road_name=cEWAY.eway_lab
AND ((b.TYPE=0 AND b.ir_id=a.ir_id AND a.towing_type IN (0,1))
	OR (b.TYPE IN (3,14) AND b.ir_id=a.ir_id AND a.towing_type IN (0,1) AND a.towed_veh_cat IN (5,6)))
-- Add depart_date > to_char(depart_date,'YYYY') = '1971', requested by lsp, ngbc on 8 Oct 04
AND a.depart_date>TO_DATE('1971','yyyy'); 

  --select total number of vehicle towed
  SELECT COUNT(a.ir_id) INTO no_veh_towed FROM HIST_TOW a, HIST_IR b
	WHERE b.start_time>=start_date AND b.start_time<end_date AND b.road_name=cEWAY.eway_lab
	AND ((b.TYPE=0 AND b.ir_id=a.ir_id AND a.towing_type=0)
	OR (b.TYPE IN (3,14) AND b.ir_id=a.ir_id AND a.towing_type=0 AND a.towed_veh_cat IN (5,6)));
  --init for each tunnel expressway
  no_clear:=0;
  no_resp:=0;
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
	AND road_name=cEWAY.EWAY_LAB AND TYPE=0) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	resp_time:=0.0;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate 
	  AND notify_date>dummyDate
	  AND TOWING_TYPE IN (0,1) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  resp_time:=cRESP.rtime;
	  total_resp_time:=total_resp_time+resp_time;
	  no_resp:=no_resp+1;
	  IF resp_time<=10 THEN
	    resp_percent_count:=resp_percent_count+1;
	  END IF;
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
	IF clear_flag THEN
	  no_clear:=no_clear+1;
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clear_time;
	  IF clear_time<=8 THEN
	    clear_percent_count:=clear_percent_count+1;
	  END IF;
	  IF (resp_time+clear_time)<=18 THEN
	    reco_percent_count:=reco_percent_count+1;
	  END IF;
	END IF;
  END LOOP;
  --for breakdown and unattended of vehicle category 5,6
  FOR cIR IN (SELECT ir_id FROM HIST_IR WHERE START_TIME>=start_date AND START_TIME<end_date 
	AND road_name=cEWAY.EWAY_LAB AND TYPE IN (3,14)) LOOP
   	--select responsible time (the earliest notify date first, then the earliest arrival date)
	resp_flag:=FALSE;
	resp_time:=0.0;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) rtime
	  FROM HIST_TOW WHERE IR_ID=cIR.IR_ID AND ARRI_DATE>dummyDate 
	  AND notify_date>dummyDate
	  AND TOWING_TYPE IN (0,1) AND towed_veh_cat IN (5,6) ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	  resp_flag:=TRUE;
	  resp_time:=cRESP.rtime;
	  total_resp_time:=total_resp_time+resp_time;
	  no_resp:=no_resp+1;
	  IF resp_time<=10 THEN
	    resp_percent_count:=resp_percent_count+1;
	  END IF;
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
	IF clear_flag THEN
	  no_clear:=no_clear+1;
	  clear_time:=ROUND((TRUNC(m_depart_date,'mi')-TRUNC(m_arri_date,'mi'))*1440);
	  total_clear_time:=total_clear_time+clear_time;
	  IF clear_time<=8 THEN
	    clear_percent_count:=clear_percent_count+1;
	  END IF;
	  IF (resp_time+clear_time)<=18 THEN
	    reco_percent_count:=reco_percent_count+1;
	  END IF;
	END IF;
  END LOOP;
  IF no_resp<>0 THEN
    resp_percent:=ROUND((resp_percent_count/no_resp)*100,1);
	avg_resp:=ROUND(total_resp_time/no_resp,1);
  END IF;
  IF no_clear<>0 THEN
    avg_clear:=ROUND(total_clear_time/no_clear,1);
    clear_percent:=ROUND((clear_percent_count/no_clear)*100,1);
	reco_percent:=ROUND((reco_percent_count/no_clear)*100,1);
  END IF;
  INSERT INTO EMAS247(yyyymm,eway_name,no_veh,no_veh_towed,avg_resp_time,avg_clear_time,
    resp_percent,clear_percent,reco_percent) VALUES (last_mon,cEWAY.eway_lab,no_veh,
	no_veh_towed,avg_resp,avg_clear,resp_percent,clear_percent,reco_percent);
END LOOP;
COMMIT;
END SP_EMAS247;

PROCEDURE SP_EMAS248(last_mon IN VARCHAR2) IS--prepare data for emas report 248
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

BEGIN							  

--delete the data of this month( namely last_mon) from the table  
	 
SELECT COUNT(*) INTO l_cnt FROM EMAS248 
WHERE SUBSTR(yyyymmdd,1,6)=last_mon;

IF l_cnt>0 THEN
   DELETE FROM EMAS248 
   WHERE SUBSTR(yyyymmdd,1,6)=last_mon;
END IF;
	
start_date := TO_DATE(last_mon||'01 000000','YYYYMMDD HH24MISS');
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
		  INSERT INTO EMAS248(yyyymmdd,kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to)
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
		  INSERT INTO EMAS248(yyyymmdd,kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to)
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
		  INSERT INTO EMAS248(yyyymmdd,kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to)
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
		  INSERT INTO EMAS248(yyyymmdd,kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to)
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
    INSERT INTO EMAS248(yyyymmdd,kjfrom,kjto,csfrom,csto,exit2from,exit2to,exit5from,exit5to)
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
END SP_EMAS248;



END Emas24;

/
