--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package Body STM_EMAS27
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE BODY "DBO"."STM_EMAS27" AS 

PROCEDURE SP_STM_EMAS27_JOB IS

l_month			CHAR(6);

BEGIN

	SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-13),'YYYYMM') INTO l_month FROM dual;
	SP_STM_EMAS2721(l_month);
	SP_STM_EMAS2722(l_month);
	SP_STM_EMAS2723(l_month);
	SP_STM_EMAS2724(l_month);
	SP_STM_EMAS2725(l_month);
	SP_STM_EMAS2726(l_month);
	SP_STM_EMAS2727(l_month);
	SP_STM_EMAS2731(l_month);
	SP_STM_EMAS2732(l_month);
	SP_STM_EMAS2733(l_month);
	SP_STM_EMAS2734(l_month);
	SP_STM_EMAS2735(l_month);
	SP_STM_EMAS2736(l_month);

END SP_STM_EMAS27_JOB;

--add OTC ir towing type for SP_STM_EMAS2726 and 2mas2727 on 2-sep-04

PROCEDURE SP_STM_EMAS27(p_mon IN VARCHAR2) IS 
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

    -- Get Start Log Time
  perfStart := LOCALTIMESTAMP;

	--SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO l_month FROM dual;
	--SP_STM_EMAS271(p_mon); --consider to execute separately due TO taking longer TIME (more than half hour)
	SP_STM_EMAS2721(p_mon);
	SP_STM_EMAS2722(p_mon);
	SP_STM_EMAS2723(p_mon);
	SP_STM_EMAS2724(p_mon);
	SP_STM_EMAS2725(p_mon);
	SP_STM_EMAS2726(p_mon);
	SP_STM_EMAS2727(p_mon);
	SP_STM_EMAS2731(p_mon);
	SP_STM_EMAS2732(p_mon);
	SP_STM_EMAS2733(p_mon);
	SP_STM_EMAS2734(p_mon);
	SP_STM_EMAS2735(p_mon);
	SP_STM_EMAS2736(p_mon);
  
  -- Get End Log Time
  perfTotal := LOCALTIMESTAMP;
  
  -- For Performance Checking. 
  INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
  VALUES('SP_STM_EMAS27','SP:EMAS Report Job','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
  COMMIT;
  
  EXCEPTION
  WHEN NO_DATA_FOUND THEN
  NULL;
  WHEN OTHERS THEN
  err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);
  
  INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
  VALUES('SP_STM_EMAS27','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
  ' Error Message:'||err_msg,SYSDATE);
  
  COMMIT;

END SP_STM_EMAS27;

FUNCTION WEEKDAY(p_date IN DATE) RETURN BOOLEAN IS
l_holiday CHAR(10);
BEGIN
	IF TO_CHAR(p_date,'d') IN (7,1) THEN -- 7 (Saturday) 1 (Sunday)
	  RETURN FALSE;
	ELSE
	  SELECT str_date INTO l_holiday FROM HOLIDAY WHERE str_date=TO_CHAR(p_date,'YYYY.MM.DD');
	  RETURN FALSE;
	END IF;
	EXCEPTION
	WHEN NO_DATA_FOUND THEN
	RETURN TRUE;
END WEEKDAY;

FUNCTION GETSEQNO(p_eway_name IN VARCHAR2, p_loc_type IN NUMBER) RETURN NUMBER IS
BEGIN

IF p_eway_name='AYE' and p_loc_type = 0 THEN
	RETURN 1;
ELSIF p_eway_name='ECP' and p_loc_type = 0 THEN
        RETURN 2;
ELSIF p_eway_name='CTE' and p_loc_type = 0 THEN
	RETURN 3;
ELSIF p_eway_name='KPE' and p_loc_type = 0 THEN 
	RETURN 4; 
ELSIF p_eway_name='MCE' and p_loc_type = 0 THEN    
	RETURN 5;
ELSIF p_eway_name='PIE' and p_loc_type = 0 THEN 
	RETURN 6;
ELSIF p_eway_name='BKE' and p_loc_type = 0 THEN 
	RETURN 7;
ELSIF p_eway_name='KJE' and p_loc_type = 0 THEN 
	RETURN 8;
ELSIF p_eway_name='SLE' and p_loc_type = 0 THEN 
	RETURN 9;
ELSIF p_eway_name='TPE' and p_loc_type = 0 THEN 
	RETURN 10;
ELSIF (p_eway_name='TUN' or p_eway_name='CTE') and p_loc_type = 1 THEN   -- CTE TUNNEL 
	RETURN 11;
ELSIF p_eway_name='KPE' and p_loc_type = 1 THEN   -- KPE TUNNEL  
	RETURN 12;
ELSIF p_eway_name='MCE' and p_loc_type = 1 THEN   -- MCE TUNNEL 
	RETURN 13;
ELSIF p_eway_name='FCT' and p_loc_type = 1 THEN   -- FCT TUNNEL 
	RETURN 14;
ELSIF (p_eway_name='WVT') and p_loc_type = 1 THEN    -- WSV TUNNEL  
	RETURN 15;
END IF;

RETURN NULL;
END;

PROCEDURE Delete_Month_Data(p_mon IN VARCHAR2,p_tablename IN VARCHAR2) IS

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

--PROCEDURE SP_STM_EMAS271(p_mon IN VARCHAR2) IS
--
----Traffic Statistic
--
--l_vol					NUMBER;
--l_eb_max_day_vol		NUMBER;
--l_wb_max_day_vol		NUMBER;
--
--l_sum_eb_max_day_vol	NUMBER;
--l_sum_wb_max_day_vol	NUMBER;
--
--l_max_day_vol 			NUMBER;
--
--l_str					VARCHAR2(500);
--l_link_ids				VARCHAR2(100);
--l_link_ids1				VARCHAR2(100);
--
--l_peak_vol				NUMBER;
--l_max_eb_am_peak_vol	NUMBER;
--l_max_wb_am_peak_vol	NUMBER;
--l_max_eb_pm_peak_vol	NUMBER;
--l_max_wb_pm_peak_vol	NUMBER;
--
--l_day					DATE;
--l_st_peak_hour			VARCHAR2(8);
--l_ed_peak_hour			VARCHAR2(8);
--
--l_am_st_peak_hour		VARCHAR2(8);
--l_am_ed_peak_hour		VARCHAR2(8);
--
--l_pm_st_peak_hour		VARCHAR2(8);
--l_pm_ed_peak_hour		VARCHAR2(8);
--
--l_days					NUMBER;
--
--l_i						NUMBER;
--l_link_cnt1				NUMBER;
--l_link_cnt2				NUMBER;
--l_link_cnt3				NUMBER;
--l_link_cnt4				NUMBER;
--l_link_cnt5				NUMBER;
--
--l_max_cnt				NUMBER;
--l_max_i			   		NUMBER;
--
--l_day_count				NUMBER;
--
--TYPE day_count_arr IS TABLE OF NUMBER(2) INDEX BY BINARY_INTEGER;
--
--eb_daycount 			day_count_arr;
--wb_daycount 			day_count_arr;
--
--
--BEGIN
--
--
--	--delete the data of this month from the table
--	Delete_Month_Data(p_mon,'STM_EMAS_271');
--
--    EXECUTE IMMEDIATE 'truncate table tm_data_buffer1';
--	--EXECUTE IMMEDIATE 'truncate table tm_data_buffer2';
--	EXECUTE IMMEDIATE 'truncate table tm_data_buffer3';
--
--    --Retrieve all link IDs FROM STM_EMAS_271_EWAY_LINK_MAPPING
--	/* replace below function by table emas271_linkid on 20080926 to speed up
--	FOR c IN (SELECT link_ids_1,link_ids_2,link_ids_3,link_ids_4,link_ids_5
--	FROM STM_EMAS_271_EWAY_LINK_MAPPING) LOOP
--
--		IF c.link_ids_1 IS NOT NULL THEN
--			INSERT INTO TM_DATA_BUFFER2(link_id)
--			SELECT * FROM TABLE(cast (Numtotable(c.link_ids_1) AS numtabtype));
--		END IF;
--
--		IF c.link_ids_2 IS NOT NULL THEN
--			INSERT INTO TM_DATA_BUFFER2(link_id)
--			SELECT * FROM TABLE(cast (Numtotable(c.link_ids_2) AS numtabtype));
--		END IF;
--
--		IF c.link_ids_3 IS NOT NULL THEN
--			INSERT INTO TM_DATA_BUFFER2(link_id)
--			SELECT * FROM TABLE(cast (Numtotable(c.link_ids_3) AS numtabtype));
--		END IF;
--
--		IF c.link_ids_4 IS NOT NULL THEN
--			INSERT INTO TM_DATA_BUFFER2(link_id)
--			SELECT * FROM TABLE(cast (Numtotable(c.link_ids_4) AS numtabtype));
--		END IF;
--
--		IF c.link_ids_5 IS NOT NULL THEN
--			INSERT INTO TM_DATA_BUFFER2(link_id)
--			SELECT * FROM TABLE(cast (Numtotable(c.link_ids_5) AS numtabtype));
--		END IF;
--
--	END LOOP;
--
--	INSERT INTO STM_EMAS_271_LINKID SELECT link_id FROM TM_DATA_BUFFER2;
--
--	COMMIT;
--	*/
--
--	INSERT /* +append */ INTO TM_DATA_BUFFER1(link_id,date_time,vol)
--    SELECT	a.link_id,a.date_time,a.vol
--    FROM	HIST_EMAS_TRAFFIC_MEASURE A, EMAS271_LINKID B
--	WHERE   date_time>TO_DATE(p_mon||'01','yyyymmdd')
--    AND		date_time<LAST_DAY(TO_DATE(p_mon,'yyyymm'))+1
--	AND		A.link_id =B.link_id;
--
--	INSERT INTO TEST_271(comments) VALUES('aaa');
--
--   COMMIT;
--
--	--get all weekdays into temporary table
--	l_day:=	TO_DATE(p_mon,'yyyymm');  --first day of this month
--	WHILE l_day<=LAST_DAY(TO_DATE(p_mon,'yyyymm')) LOOP
--		IF weekday(l_day)=TRUE THEN
--			INSERT INTO TM_DATA_BUFFER3(date_time) VALUES(l_day);
--		END IF;
--		l_day:=l_day+1;
--	END LOOP;
--
--	--get weekdays count of this month
--	SELECT COUNT(*) INTO l_days FROM TM_DATA_BUFFER3;
--
--	--loop for each way and each directory
--	FOR C IN (	SELECT s_no,eway_name,dir,link_ids_1,
--				link_ids_2,link_ids_3,link_ids_4,link_ids_5
--  				FROM STM_EMAS_271_EWAY_LINK_MAPPING
--				ORDER BY s_no,dir) LOOP
--
--		--loop for each group link ids
--  		FOR i IN 1..5 LOOP
--			IF i=1 THEN
--				l_link_ids:=c.link_ids_1;
--			ELSIF i=2 THEN
--				l_link_ids:=c.link_ids_2;
--			ELSIF i=3 THEN
--				l_link_ids:=c.link_ids_3;
--			ELSIF i=4 THEN
--				l_link_ids:=c.link_ids_4;
--			ELSIF i=5 THEN
--				l_link_ids:=c.link_ids_5;
--			END IF;
--
--			IF l_link_ids IS NOT NULL THEN
--
--				--Calculating weekday peak hour volume
--				/*
--				l_str:= ' INSERT INTO STM_EMAS_271_data_temp(date1,time1,link_ids,vol,eway_name,dir) '||
--						' SELECT trunc(date_time),:1,'''||l_link_ids||''',avg(vol),'''||
--						c.eway_name||''','''||c.dir||''''||
--		  				' FROM	TM_DATA_BUFFER1'||
--	  					' WHERE	trunc(date_time) in (select date_time from tm_data_buffer3)'||
--						' and vol IS NOT NULL AND link_id IN ('||l_link_ids||')'||
--						' and to_char(date_time,''hh24:MI:SS'')>:2 '||
--						' and to_char(date_time,''hh24:MI:SS'')<=:3 '||
--						' GROUP BY trunc(date_time)';
--				*/
--
--				FOR pt IN 1..6 LOOP
--					IF pt=1 THEN
--						l_st_peak_hour:='06:00:00';
--						l_ed_peak_hour:='07:00:00';
--					ELSIF pt=2 THEN
--						l_st_peak_hour:='07:00:00';
--						l_ed_peak_hour:='08:00:00';
--					ELSIF pt=3 THEN
--						l_st_peak_hour:='08:00:00';
--						l_ed_peak_hour:='09:00:00';
--					ELSIF pt=4 THEN
--						l_st_peak_hour:='16:00:00';
--						l_ed_peak_hour:='17:00:00';
--					ELSIF pt=5 THEN
--						l_st_peak_hour:='17:00:00';
--						l_ed_peak_hour:='18:00:00';
--					ELSIF pt=6 THEN
--						l_st_peak_hour:='18:00:00';
--						l_ed_peak_hour:='19:00:00';
--					END IF;
--
--				 INSERT INTO STM_EMAS_271_DATA_TEMP(date1,time1,link_ids,vol,eway_name,dir)
--				 SELECT 	TRUNC(date_time),l_st_peak_hour,l_link_ids,ROUND(AVG(vol)),c.eway_name,c.dir
--		  		 FROM		TM_DATA_BUFFER1	A
--	  			 WHERE		EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
--				 			WHERE TRUNC(A.date_time)=B.date_time)
--				 AND 		vol IS NOT NULL
--				 AND 		link_id IN (SELECT * FROM TABLE(cast (Numtotable(l_link_ids) AS numtabtype)))
--				 AND 		TO_CHAR(date_time,'hh24:MI:SS')>l_st_peak_hour
--				 AND 		TO_CHAR(date_time,'hh24:MI:SS')<=l_ed_peak_hour
--				 GROUP BY 	TRUNC(date_time);
--
--
--				 --	EXECUTE IMMEDIATE l_str
--				 --	USING l_st_peak_hour,l_st_peak_hour,l_ed_peak_hour;
--
--				END LOOP; --time period
--
--			END IF;
--
--		END LOOP; --link_ids
--
--	END LOOP; --for each way, each directory
--
--  --Calculate daily traffic volume
--
--  --loop for each way and each directory
--  FOR C IN (	SELECT s_no,eway_name,dir,link_ids_1,
--				link_ids_2,link_ids_3,link_ids_4,link_ids_5
--  				FROM STM_EMAS_271_EWAY_LINK_MAPPING
--				ORDER BY s_no,dir) LOOP
--
--		--initialize variables
--
--		IF c.dir='EB' THEN --North/EastBound
--			l_sum_eb_max_day_vol:=0;
--			eb_daycount(c.s_no):=0;
--			wb_daycount(c.s_no):=0;
--
--		ELSE
-- 			l_sum_wb_max_day_vol:=0;
--			wb_daycount(c.s_no):=0;
--		END IF;
--
--		--initialize count of link ids
--		l_link_cnt1:=0;
--		l_link_cnt2:=0;
--		l_link_cnt3:=0;
--		l_link_cnt4:=0;
--		l_link_cnt5:=0;
--
--		--Summarize Maximal Daily Traffic Volume
--
--		l_day:=	TO_DATE(p_mon,'yyyymm');  --first day of this month
--
--		WHILE l_day<=LAST_DAY(TO_DATE(p_mon,'yyyymm')) LOOP
--
--			IF c.dir='EB' THEN --North/EastBound
--				l_eb_max_day_vol:=0;
--			ELSE
--				l_wb_max_day_vol:=0;
--			END IF;
--
--			--init link id sequence counter
--			l_i:=0;
--
--		  	--get maximal daily volume by comparing each group link IDs
--
--		   	--loop for each group link ids
--	  	   	FOR i IN 1..5 LOOP
--
--				IF i=1 THEN
--					l_link_ids:=c.link_ids_1;
--				END IF;
--
--
--				IF i IN (2,3,4,5) AND c.eway_name IN ('CHIN SWEE','KG JAVA') THEN
--				    l_link_ids:=NULL;
--
--				ELSIF i=2 THEN
--					l_link_ids:=c.link_ids_2;
--				ELSIF i=3 THEN
--					l_link_ids:=c.link_ids_3;
--				ELSIF i=4 THEN
--					l_link_ids:=c.link_ids_4;
--				ELSIF i=5 THEN
--					l_link_ids:=c.link_ids_5;
--
--				END IF;
--
--				IF l_link_ids IS NOT NULL THEN
--
--				--formula for daily volume summary of the particular link IDs
--
--
--				  SELECT	ROUND(AVG(vol))
--				  INTO		l_vol
--				  FROM	 	TM_DATA_BUFFER1
--	  	  		  WHERE 	vol IS NOT NULL
--				  AND 		date_time>l_day
--				  AND 		date_time<=l_day+1
--				  AND 		link_id IN (SELECT * FROM TABLE(cast(Numtotable(l_link_ids) AS numtabtype)));
--
--
--			   	  IF c.dir='EB' THEN
--			   	   	  IF l_vol>l_eb_max_day_vol THEN
--			   	  	  	 l_eb_max_day_vol:=l_vol;
--
--						 l_i:=i;
--
--				  	  END IF;
--			   	  ELSE
--			   	  	  IF l_vol>l_wb_max_day_vol THEN
--			   	  	  	 l_wb_max_day_vol:=l_vol;
--
--						 l_i:=i;
--
--				  	  END IF;
--			   	  END IF;
--
--				END IF;
--
--			END LOOP; --for each group link ids
--
--			IF c.dir='EB' AND l_eb_max_day_vol>0 THEN --North/EastBound
--			    l_sum_eb_max_day_vol:=l_sum_eb_max_day_vol+l_eb_max_day_vol;
--				eb_daycount(c.s_no):=eb_daycount(c.s_no)+1;
--				--IF c.eway_name='CHIN SWEE' THEN
--				--   dbms_output.put_line('eb='||TO_CHAR(l_sum_eb_max_day_vol));
--				--END IF;
--			ELSIF c.dir='WB' AND l_wb_max_day_vol>0 THEN
-- 				l_sum_wb_max_day_vol:=l_sum_wb_max_day_vol+l_wb_max_day_vol;
--				wb_daycount(c.s_no):=wb_daycount(c.s_no)+1;
--
--				--IF c.eway_name='CHIN SWEE' THEN
--				--   dbms_output.put_line('wb='||TO_CHAR(l_sum_wb_max_day_vol));
--				--END IF;
--
--			END IF;
--
--			IF l_i=1 THEN
--			   l_link_cnt1:=l_link_cnt1+1;
--			ELSIF l_i=2 THEN
--			   l_link_cnt2:=l_link_cnt2+1;
--			ELSIF l_i=3 THEN
--			   l_link_cnt3:=l_link_cnt3+1;
--			ELSIF l_i=4 THEN
--			   l_link_cnt4:=l_link_cnt4+1;
--			ELSIF l_i=5 THEN
--			   l_link_cnt5:=l_link_cnt5+1;
--			END IF;
--
--			l_day:=l_day+1;
--
--		END LOOP; --for each day
--
--		l_max_cnt:=0;
--		l_max_i:=0;
--		IF l_link_cnt1>l_max_cnt THEN
--		   l_max_cnt:=l_link_cnt1;
--		   l_max_i:=1;
--		END IF;
--		IF l_link_cnt2>l_max_cnt THEN
--		   l_max_cnt:=l_link_cnt2;
--		   l_max_i:=2;
--		END IF;
--		IF l_link_cnt3>l_max_cnt THEN
--		   l_max_cnt:=l_link_cnt3;
--		   l_max_i:=3;
--		END IF;
--		IF l_link_cnt4>l_max_cnt THEN
--		   l_max_cnt:=l_link_cnt4;
--		   l_max_i:=4;
--		END IF;
--		IF l_link_cnt5>l_max_cnt THEN
--		   l_max_cnt:=l_link_cnt5;
--		   l_max_i:=5;
--		END IF;
--
--		BEGIN
--			SELECT DECODE(l_max_i,1,link_ids_1,2,link_ids_2,3,link_ids_3,4,link_ids_4,link_ids_5)
--			INTO   l_link_ids
--			FROM   EMAS271_EWAY_LINK_MAPPING
--			WHERE  eway_name=c.eway_name
--			AND	   dir=c.dir;
--
--			INSERT INTO STM_EMAS_271_LINKID_TEMP(eway_name,link_ids,dir)
--			VALUES(c.eway_name,l_link_ids,c.dir);
--			EXCEPTION
--			WHEN OTHERS THEN
--			NULL;
--		END;
--
--		IF c.dir='WB' THEN --update daily traffic volume
--
--			--l_max_day_vol:=(l_sum_eb_max_day_vol+l_sum_wb_max_day_vol)/
--			--				TO_CHAR(LAST_DAY(TO_DATE(p_mon,'yyyymm')),'dd');
--
--			--get the maximal day count (compare west bound and east bound) in which there is volume
--			IF eb_daycount(c.s_no)>wb_daycount(c.s_no) THEN
--				wb_daycount(c.s_no):=eb_daycount(c.s_no);
--			END IF;
--
--			IF wb_daycount(c.s_no)>0 THEN
--				l_max_day_vol:=ROUND((l_sum_eb_max_day_vol+l_sum_wb_max_day_vol)/wb_daycount(c.s_no)*24);
--			ELSE
--				l_max_day_vol:=0;
--			END IF;
--
--			--INSERT INTO STM_EMAS_271(s_no,road_name,yyyymm,traffic_vol)
--			--VALUES(c.s_no,c.eway_name,p_mon,NVL(l_max_day_vol,0));
--
--			--multiply 24 to get the daily volume
--			INSERT INTO STM_EMAS_271(s_no,road_name,yyyymm,traffic_vol)
--			VALUES(c.s_no,c.eway_name,p_mon,l_max_day_vol);
--
--		END IF;
--
--  END LOOP;
--
--  --Calculate Peak Hour Volume
--
--
--
-- --loop for each way and each directory for expressways
-- --FOR C IN (	SELECT s_no,eway_name,dir
-- -- 			FROM STM_EMAS_271_EWAY_LINK_MAPPING
-- --				WHERE eway_name NOT IN ('CHIN SWEE','KG JAVA')
-- --				ORDER BY s_no,dir) LOOP
--
-- FOR C IN (	SELECT s_no,eway_name,dir
--  				FROM STM_EMAS_271_EWAY_LINK_MAPPING
--				ORDER BY s_no,dir) LOOP
--
--
--		--for AM peak hour
--		--for SLE,TPE, the major bound is EastBound	in AM peak hour,
--		--and for other ways, it is WestBound in AM peak hour
--
--		SELECT	link_ids
--		INTO 	L_link_ids
--		FROM 	STM_EMAS_271_LINKID_TEMP
--		WHERE 	eway_name=c.eway_name
--		AND		dir=c.dir;
--
--		IF c.dir='EB' THEN
--			SELECT 	COUNT(DISTINCT date1)
--			INTO	l_days
--			FROM	EMAS271_DATA_TEMP
--			WHERE  	eway_name=c.eway_name
--			AND	   	dir='EB'
--			AND	   	time1 IN ('06:00:00','07:00:00','08:00:00')
--			AND	   	link_ids = l_link_ids
--			AND		vol>0;
--		ELSE
--			SELECT 	COUNT(DISTINCT date1)
--			INTO	l_days
--			FROM	EMAS271_DATA_TEMP
--			WHERE  	eway_name=c.eway_name
--			AND	   	dir='WB'
--			AND	   	time1 IN ('06:00:00','07:00:00','08:00:00')
--			AND	   	link_ids = l_link_ids
--			AND		vol>0;
--
--		END IF;
--
--		IF c.eway_name IN ('SLE','TPE') THEN
--
--		   	IF c.dir='EB' AND l_days>0 THEN
--
--			 	UPDATE EMAS271
--				SET am_peak_nb=(SELECT NVL(ROUND(SUM(x)/l_days),0)
--								FROM   (SELECT MAX(vol) x
--									   FROM   EMAS271_DATA_TEMP
--									   WHERE  eway_name=c.eway_name
--									   AND	   dir='EB'
--									   AND	   time1 IN ('06:00:00','07:00:00','08:00:00')
--									   AND	   link_ids = l_link_ids
--									  GROUP BY date1))
--				WHERE road_name=c.eway_name
--				AND	  yyyymm=p_mon;
--
--			ELSIF l_days>0 THEN
--
--			    SELECT	link_ids
--			    INTO 	L_link_ids1
--			    FROM 	STM_EMAS_271_LINKID_TEMP
--			    WHERE 	eway_name=c.eway_name
--			    AND		dir='EB';
--
--				UPDATE EMAS271
--				SET	   am_peak_sb=(SELECT NVL(ROUND(SUM(x)/l_days),0)
--					   			  FROM (SELECT  MAX(vol) x
--										FROM  	EMAS271_DATA_TEMP a
--										WHERE 	eway_name=c.eway_name
--										AND	  	dir='WB'
--										AND	    link_ids =l_link_ids
--										AND	    time1=(
--														SELECT MIN(time1)
--														FROM   EMAS271_DATA_TEMP b
--														WHERE  eway_name=c.eway_name
--														AND	   dir='EB'
--														AND	   time1 IN ('06:00:00','07:00:00','08:00:00')
--														AND	   b.date1=a.date1
--														AND	   link_ids =l_link_ids1
--										   				AND	   vol=(SELECT MAX(vol)
--																	FROM   EMAS271_DATA_TEMP d
--																	WHERE  eway_name=c.eway_name
--																	AND	   dir='EB'
--																	AND	   link_ids =l_link_ids1
--																	AND	   time1 IN ('06:00:00','07:00:00','08:00:00')
--																	AND	   d.date1=b.date1))
--										GROUP BY date1))
--				WHERE	road_name=c.eway_name
--				AND	  yyyymm=p_mon;
--
--			END IF;
--
--		ELSE
--
--		   	IF c.dir='WB' AND l_days>0 THEN
--
--				UPDATE EMAS271
--				SET	   am_peak_sb=(SELECT NVL(ROUND(SUM(x)/l_days),0)
--					   				FROM   (SELECT MAX(vol) x
--										   FROM   EMAS271_DATA_TEMP
--										   WHERE  eway_name=c.eway_name
--										   AND	   dir='WB'
--										   AND	   time1 IN ('06:00:00','07:00:00','08:00:00')
--										   AND	   link_ids = l_link_ids
--									   		GROUP BY date1))
--				WHERE	road_name=c.eway_name
--				AND		yyyymm=p_mon;
--
--			ELSIF l_days>0 THEN
--
--				SELECT	link_ids
--			    INTO 	L_link_ids1
--			    FROM 	STM_EMAS_271_LINKID_TEMP
--			    WHERE 	eway_name=c.eway_name
--			    AND		dir='WB';
--
--				UPDATE EMAS271
--				SET	   am_peak_nb=(SELECT NVL(ROUND(SUM(x)/l_days),0)
--					   				FROM (SELECT  MAX(vol) x
--											FROM  EMAS271_DATA_TEMP a
--											WHERE eway_name=c.eway_name
--											AND	  dir='EB'
--											AND	  link_ids =l_link_ids
--											AND	  time1=(
--														SELECT MIN(time1)
--														FROM STM_EMAS_271_DATA_TEMP b
--														WHERE eway_name=c.eway_name
--														AND	   dir='WB'
--														AND	   time1 IN ('06:00:00','07:00:00','08:00:00')
--														AND	   b.date1=a.date1
--														AND	   link_ids =l_link_ids1
--						   								AND	   vol=(SELECT MAX(vol)
--																FROM   EMAS271_DATA_TEMP d
--																WHERE  eway_name=c.eway_name
--																AND	   dir='WB'
--																AND	   link_ids =l_link_ids1
--																AND	   time1 IN ('06:00:00','07:00:00','08:00:00')
--																AND	   d.date1=b.date1))
--										  GROUP BY date1))
--				WHERE	road_name=c.eway_name
--				AND		yyyymm=p_mon;
--
--			END IF;
--
--		END IF;
--
--		--for PM peak hour
--		--for SLE,TPE, the major bound is WestBound	in PM peak hour,
--		--and for other ways, it is EastBound in AM peak hour
--
--		IF c.dir='EB' THEN
--			SELECT 	COUNT(DISTINCT date1)
--			INTO	l_days
--			FROM	EMAS271_DATA_TEMP
--			WHERE  	eway_name=c.eway_name
--			AND	   	dir='EB'
--			AND	   	time1 IN ('16:00:00','17:00:00','18:00:00')
--			AND	   	link_ids = l_link_ids
--			AND		vol>0;
--		ELSE
--			SELECT 	COUNT(DISTINCT date1)
--			INTO	l_days
--			FROM	EMAS271_DATA_TEMP
--			WHERE  	eway_name=c.eway_name
--			AND	   	dir='WB'
--			AND	   	time1 IN ('16:00:00','17:00:00','18:00:00')
--			AND	   	link_ids = l_link_ids
--			AND		vol>0;
--
--		END IF;
--
--		IF c.eway_name IN ('SLE','TPE') THEN
--
--		   	IF c.dir='WB' AND l_days>0 THEN
--
--				UPDATE EMAS271
--				SET pm_peak_sb=(SELECT NVL(ROUND(SUM(x)/l_days),0)
--								FROM   (SELECT MAX(vol) x
--									   FROM   EMAS271_DATA_TEMP
--									   WHERE  eway_name=c.eway_name
--									   AND	   dir='WB'
--									   AND	   link_ids=l_link_ids
--								   	   AND	   time1 IN ('16:00:00','17:00:00','18:00:00')
--								   	   GROUP BY date1))
--				WHERE	road_name=c.eway_name
--				AND		yyyymm=p_mon;
--
--			 ELSIF l_days>0 THEN
--
--				SELECT	link_ids
--			    INTO 	L_link_ids1
--			    FROM 	STM_EMAS_271_LINKID_TEMP
--			    WHERE 	eway_name=c.eway_name
--			    AND		dir='WB';
--
--				UPDATE EMAS271
--				SET pm_peak_nb=(SELECT NVL(ROUND(SUM(x)/l_days),0)
--								FROM (SELECT  MAX(vol) x
--										FROM  EMAS271_DATA_TEMP a
--										WHERE eway_name=c.eway_name
--										AND	  dir='EB'
--										AND	  link_ids=l_link_ids
--										AND	  time1=(
--											  SELECT MIN(time1)
--											  FROM STM_EMAS_271_DATA_TEMP b
--											  WHERE eway_name=c.eway_name
--											  AND	   dir='WB'
--											  AND	   link_ids=l_link_ids1
--											  AND	   time1 IN ('16:00:00','17:00:00','18:00:00')
--											  AND	   b.date1=a.date1
--		   									  AND	   vol=(SELECT MAX(vol)
--													   		FROM   EMAS271_DATA_TEMP d
--															WHERE  eway_name=c.eway_name
--															AND	   dir='WB'
--															AND	   link_ids=l_link_ids1
--															AND	   time1 IN ('16:00:00','17:00:00','18:00:00')
--															AND	   d.date1=b.date1))
--								       GROUP BY date1))
--				WHERE	road_name=c.eway_name
--				AND		yyyymm=p_mon;
--
--			END IF;
--
--		ELSE
--
--		   	IF c.dir='EB' AND l_days>0 THEN
--
--				UPDATE EMAS271
--				SET pm_peak_nb=(SELECT NVL(ROUND(SUM(x)/l_days),0)
--								FROM   (SELECT MAX(vol) x
--									   FROM   EMAS271_DATA_TEMP
--									   WHERE  eway_name=c.eway_name
--									   AND	  dir='EB'
--									   AND	   link_ids=l_link_ids
--									   AND	  time1 IN ('16:00:00','17:00:00','18:00:00')
--									   GROUP BY date1))
--				WHERE	road_name=c.eway_name
--				AND		yyyymm=p_mon;
--
--			ELSIF l_days>0 THEN
--
--				SELECT	link_ids
--			    INTO 	L_link_ids1
--			    FROM 	STM_EMAS_271_LINKID_TEMP
--			    WHERE 	eway_name=c.eway_name
--			    AND		dir='EB';
--
--				UPDATE EMAS271
--				SET pm_peak_sb=(SELECT NVL(ROUND(SUM(x)/l_days),0)
--								FROM   (SELECT  MAX(vol) x
--									   FROM  EMAS271_DATA_TEMP a
--									   WHERE eway_name=c.eway_name
--									   AND	  dir='WB'
--									   AND	  link_ids=L_link_ids
--			  						   AND	  time1=(
--											  			SELECT MIN(time1)
--														FROM STM_EMAS_271_DATA_TEMP b
--														WHERE eway_name=c.eway_name
--														AND	   dir='EB'
--														AND	  link_ids=L_link_ids1
--														AND	   time1 IN ('16:00:00','17:00:00','18:00:00')
--														AND	   b.date1=a.date1
--		   												AND	   vol=(SELECT MAX(vol)
--															   		FROM   EMAS271_DATA_TEMP d
--															   		WHERE  eway_name=c.eway_name
--																	AND	   dir='EB'
--																	AND	  link_ids=L_link_ids1
--																	AND	   time1 IN ('16:00:00','17:00:00','18:00:00')
--																	AND	   d.date1=b.date1))
--								        GROUP BY date1))
--				 WHERE	road_name=c.eway_name
--				 AND	yyyymm=p_mon;
--
--			END IF;
--
--		END IF;
--
-- END LOOP;
--
----COMMIT;
--
--END; 


PROCEDURE SP_STM_EMAS2721(p_mon IN VARCHAR2) IS

--Accident Statistic

l_start_date	 	DATE;
l_end_date 			DATE;

l_no_fatal			NUMBER;
l_no_injury			NUMBER;
l_no_minor			NUMBER;

l_no_fatal_assist		NUMBER;
l_no_injury_assist		NUMBER;
l_no_minor_assist		NUMBER;

l_no_fatal_moveoff		NUMBER;
l_no_injury_moveoff		NUMBER;
l_no_minor_moveoff		NUMBER;

l_no_fatal_assist_moveoff		NUMBER;
l_no_injury_assist_moveoff		NUMBER;
l_no_minor_assist_moveoff		NUMBER;

l_road_name			VARCHAR2(3); 
l_loc_type                      NUMBER;
l_count				NUMBER; 
l_tow_cnt                       NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2721');


l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name:=NULL;
l_loc_type := NULL;
l_no_fatal:=0;
l_no_injury:=0;
l_no_minor:=0;
l_no_fatal_assist:=0;
l_no_injury_assist:=0;
l_no_minor_assist:=0;
l_no_fatal_moveoff:=0;
l_no_injury_moveoff:=0;
l_no_minor_moveoff:=0;
l_no_fatal_assist_moveoff:=0;
l_no_injury_assist_moveoff:=0;
l_no_minor_assist_moveoff:=0;


FOR c IN (SELECT a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) as loc_type, 
b.fatal_no, b.serious_no, b.slight_no, nvl(t.assist,0) assist, nvl(t.moveoff, 0) moveoff         
			FROM	HIST_IR a, HIST_IR_ACC b, 
                        (select ir_id, max(case when towing_type = 1 then 1 else 0 end) as assist, 
                        Max(case when towing_type = 3 then 1 else 0 end) as moveoff     
                        from HIST_TOW  
                        --where towing_type in (1,3)  
                        group by ir_id ) t             
  			WHERE a.ir_id = b.ir_id AND a.ir_id = t.ir_id(+)      	
                        AND a.type = 0  --AND a.loc_type in (0,1) 
                        AND a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1))    
			AND		a.start_time>=l_start_date 
			AND		a.start_time<l_end_date 
			ORDER BY a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) ) LOOP 
                                             
  IF l_road_name IS NOT NULL AND (l_road_name<>c.road_name or l_loc_type <> c.loc_type) THEN
	INSERT INTO STM_EMAS_2721(yyyymm,eway_name,no_fatal,no_injury,no_minor,s_no,no_fatal_assist,no_injury_assist,no_minor_assist,
        no_fatal_moveoff,no_injury_moveoff,no_minor_moveoff,loc_type,no_fatal_assist_moveoff,no_injury_assist_moveoff,no_minor_assist_moveoff)
	VALUES(p_mon,l_road_name,l_no_fatal,l_no_injury,l_no_minor,getseqno(l_road_name,l_loc_type),l_no_fatal_assist,l_no_injury_assist,l_no_minor_assist,
        l_no_fatal_moveoff,l_no_injury_moveoff,l_no_minor_moveoff,l_loc_type,l_no_fatal_assist_moveoff,l_no_injury_assist_moveoff,l_no_minor_assist_moveoff);

  END IF;

  IF NVL(l_road_name,' ')<>c.road_name or l_loc_type <> c.loc_type THEN
        l_road_name:=c.road_name;
        l_loc_type := c.loc_type;
        l_no_fatal:=0;
        l_no_injury:=0;
        l_no_minor:=0;
        l_no_fatal_assist:=0;
        l_no_injury_assist:=0;
        l_no_minor_assist:=0;
        l_no_fatal_moveoff:=0;
        l_no_injury_moveoff:=0;
        l_no_minor_moveoff:=0;
        l_no_fatal_assist_moveoff:=0;
        l_no_injury_assist_moveoff:=0;
        l_no_minor_assist_moveoff:=0;
  END IF;


  IF c.fatal_no<>0 THEN
      l_no_fatal:=l_no_fatal+1; 
      IF c.assist >= 1 or  c.moveoff >= 1   THEN 
          l_no_fatal_assist_moveoff := l_no_fatal_assist_moveoff + 1; 
          IF c.assist >= 1  THEN           
              l_no_fatal_assist :=  l_no_fatal_assist + 1;  
          END IF;
          IF c.moveoff >= 1 THEN  
              l_no_fatal_moveoff := l_no_fatal_moveoff + 1;
          END IF;
      END IF; 
  ELSIF (c.serious_no<>0 OR c.slight_no<>0) THEN 
      l_no_injury:=l_no_injury+1; 
      IF c.assist >= 1 or  c.moveoff >= 1   THEN  
          l_no_injury_assist_moveoff := l_no_injury_assist_moveoff + 1;
          IF c.assist >= 1 THEN           
              l_no_injury_assist :=  l_no_injury_assist + 1;  
          END IF;
          IF c.moveoff >= 1 THEN  
              l_no_injury_moveoff := l_no_injury_moveoff + 1;
          END IF; 
      END IF;
  ELSE
      l_no_minor:=l_no_minor+1;   
      IF c.assist >= 1 or  c.moveoff >= 1   THEN  
          l_no_minor_assist_moveoff := l_no_minor_assist_moveoff + 1; 
          IF c.assist >= 1 THEN           
              l_no_minor_assist :=  l_no_minor_assist + 1;  
          END IF;
          IF c.moveoff >= 1 THEN  
              l_no_minor_moveoff := l_no_minor_moveoff + 1;
          END IF;  
      END IF;
  END IF;
  
--  l_tow_cnt := 0 ;
--  select count(*) into l_tow_cnt  from hist_tow where ir_id = c.ir_id and  towing_type = 1;  
  
--  if l_tow_cnt > 0 then 
--      	INSERT INTO STM_EMAS_2721(yyyymm,eway_name,no_fatal,no_injury,no_minor,s_no)
--	VALUES(p_mon,l_road_name,l_no_fatal,l_no_injury,l_no_minor,getseqno(l_road_name));
--  end if;
  

END LOOP;

--insert into last record
IF l_road_name IS NOT NULL THEN
	INSERT INTO STM_EMAS_2721(yyyymm,eway_name,no_fatal,no_injury,no_minor,s_no,no_fatal_assist,no_injury_assist,no_minor_assist,
        no_fatal_moveoff,no_injury_moveoff,no_minor_moveoff,loc_type,no_fatal_assist_moveoff,no_injury_assist_moveoff,no_minor_assist_moveoff)
	VALUES(p_mon,l_road_name,l_no_fatal,l_no_injury,l_no_minor,getseqno(l_road_name,l_loc_type),l_no_fatal_assist,l_no_injury_assist,l_no_minor_assist,
        l_no_fatal_moveoff,l_no_injury_moveoff,l_no_minor_moveoff,l_loc_type,l_no_fatal_assist_moveoff,l_no_injury_assist_moveoff,l_no_minor_assist_moveoff);
END IF;

FOR c IN (SELECT eway_lab, loc_type FROM EWAY_CONFIG where loc_type in (0,1) union select 'MCE' as eway_lab, 0 as loc_type from dual union select 'KPE' as eway_lab, 1 as loc_type from dual ) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2721 
	WHERE eway_name=c.eway_lab AND loc_type = c.loc_type AND yyyymm=p_mon; 

    IF l_count=0 THEN
        INSERT INTO STM_EMAS_2721(yyyymm,eway_name,no_fatal,no_injury,no_minor,s_no,no_fatal_assist,no_injury_assist,no_minor_assist,
        no_fatal_moveoff,no_injury_moveoff,no_minor_moveoff,loc_type,no_fatal_assist_moveoff,no_injury_assist_moveoff,no_minor_assist_moveoff)
        VALUES(p_mon,c.eway_lab,0,0,0,getseqno(c.eway_lab,c.loc_type),0,0,0,0,0,0,c.loc_type,0,0,0); 
    END IF;

END LOOP;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2721','SP:EMAS Report 1','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2721','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2722(p_mon IN VARCHAR2) IS
--Breakdown Statistic

l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2722');


l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

--FOR c IN (SELECT a.road_name, loc_type, 
--FOR c IN (SELECT a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) as loc_type, 
FOR c IN (SELECT a.road_name, a.loc_type, 
COUNT(*) as cnt, sum(nvl(b.assist,0)) as cnt_assist, 
                        sum(nvl(b.moveoff,0)) as cnt_moveoff, sum(nvl(b.assist_moveoff,0)) as cnt_assist_moveoff                       
			FROM	HIST_IR a, 
                        (select ir_id, max(case when towing_type = 1 then 1 else 0 end) as assist, 
                        Max(case when towing_type = 3 then 1 else 0 end) as moveoff, 
                        max(case when towing_type = 0 or towing_type = 1 or towing_type = 3 then 1 else 0 end) as assist_moveoff   
                        from HIST_TOW  --where  --towing_type in (1,3)   --notify_date>TO_DATE('1971','yyyy') --AND arri_date>TO_DATE('1971','yyyy')  --AND depart_date>TO_DATE('1971','yyyy')  
                        group by ir_id ) b       
  			WHERE	a.ir_id = b.ir_id(+)  --AND a.loc_type in (0,1)   
                        AND a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1)) 
			AND		a.start_time>=l_start_date 
			AND		a.start_time<l_end_date 
			AND		a.TYPE IN (3,14)      
      GROUP BY a.road_name, a.loc_type) LOOP  
			--GROUP BY a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end)) LOOP  

	INSERT INTO STM_EMAS_2722(yyyymm,eway_name,no_bd,s_no,no_bd_assist,no_bd_moveoff,loc_type,no_bd_assist_moveoff)
	VALUES(p_mon,c.road_name,c.cnt,getseqno(c.road_name,c.loc_type),c.cnt_assist,c.cnt_moveoff,c.loc_type,c.cnt_assist_moveoff);

END LOOP;


FOR c IN (SELECT eway_lab, loc_type FROM EWAY_CONFIG where loc_type in (0,1) union select 'MCE' as eway_lab, 0 as loc_type from dual union select 'KPE' as eway_lab, 1 as loc_type from dual) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2722
	WHERE eway_name=c.eway_lab AND loc_type = c.loc_type AND yyyymm=p_mon;

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2722(yyyymm,eway_name,no_bd,s_no,no_bd_assist,no_bd_moveoff,loc_type,no_bd_assist_moveoff)
		VALUES(p_mon,c.eway_lab,0,getseqno(c.eway_lab,c.loc_type),0,0,c.loc_type,0);
	END IF;

END LOOP;

--save all records
COMMIT;


-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2722','SP:EMAS Report 2','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2722','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;

PROCEDURE SP_STM_EMAS2723(p_mon IN VARCHAR2) IS
--Miscellaneous statistic

l_start_date	 	DATE;
l_end_date 			DATE;

l_road_name			VARCHAR2(3);
l_count				NUMBER;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2723');

l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

FOR c IN (SELECT  a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) as loc_type, 
COUNT(DISTINCT a.ir_id) cnt   
			FROM	HIST_IR a, HIST_TOW b
  			WHERE	a.ir_id=b.ir_id  AND  --a.loc_type in (0,1)                          
                        a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1)) 
			AND		a.start_time>=l_start_date 
			AND		a.start_time<l_end_date 
			AND		a.TYPE IN (1,5,9) 		
			AND		b.towing_type IN (0,1) 
			AND		b.notify_date>TO_DATE('1971','yyyy') 
			AND		b.arri_date>TO_DATE('1971','yyyy') 
			AND		b.depart_date>TO_DATE('1971','yyyy') 
			GROUP BY a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) ) LOOP 

	INSERT INTO STM_EMAS_2723(yyyymm,eway_name,no_mis,s_no,loc_type)
	VALUES(p_mon,c.road_name,c.cnt,getseqno(c.road_name,c.loc_type),c.loc_type);

END LOOP;

FOR c IN (SELECT eway_lab, loc_type FROM EWAY_CONFIG where loc_type in (0,1) union select 'MCE' as eway_lab, 0 as loc_type from dual union select 'KPE' as eway_lab, 1 as loc_type from dual) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2723
	WHERE eway_name=c.eway_lab and loc_type = c.loc_type AND yyyymm=p_mon;

        IF l_count=0 THEN
		INSERT INTO STM_EMAS_2723(yyyymm,eway_name,no_mis,s_no,loc_type)
		VALUES(p_mon,c.eway_lab,0,getseqno(c.eway_lab,c.loc_type),c.loc_type);
	END IF;

END LOOP;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2723','SP:EMAS Report 3','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2723','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2724(p_mon IN VARCHAR2) IS
--Total Statistic
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2724');

INSERT INTO STM_EMAS_2724(yyyymm,eway_name,no_total,s_no,loc_type)  
SELECT p_mon,STM_EMAS_2721.eway_name,
STM_EMAS_2721.no_fatal+STM_EMAS_2721.no_injury+STM_EMAS_2721.no_minor+STM_EMAS_2722.no_bd+STM_EMAS_2723.no_mis,
STM_EMAS_2721.s_no, STM_EMAS_2721.loc_type    
FROM	STM_EMAS_2721,STM_EMAS_2722,STM_EMAS_2723
WHERE	STM_EMAS_2721.YYYYMM=p_mon
AND		STM_EMAS_2722.yyyymm=p_mon
AND		STM_EMAS_2723.yyyymm=p_mon
AND		STM_EMAS_2721.eway_name=STM_EMAS_2722.eway_name AND STM_EMAS_2721.loc_type=STM_EMAS_2722.loc_type      
AND		STM_EMAS_2721.eway_name=STM_EMAS_2723.eway_name AND STM_EMAS_2721.loc_type=STM_EMAS_2723.loc_type;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2724','SP:EMAS Report 4','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2724','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2725(p_mon IN VARCHAR2) IS

--SOS Statistic

l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;
l_percent			NUMBER;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2725');

l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

FOR c IN (SELECT road_name,  COUNT(*) cnt   
			FROM	HIST_IR  
  			WHERE loc_type = 1 AND 
                        road_name IN ('TUN','KPE')  --(SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1)) 
			AND		start_time>=l_start_date
			AND		start_time<l_end_date
			AND		TYPE IN (0,1,3,5,9,14)  
			AND		source=0 
			GROUP BY road_name ) LOOP  
 	BEGIN
		SELECT 	no_total
		INTO 	l_count
		FROM 	STM_EMAS_2724
		WHERE 	yyyymm=p_mon
		AND 	eway_name=c.road_name and loc_type = 1;
		EXCEPTION
		WHEN NO_DATA_FOUND THEN
		l_count:=0;
	END;

	IF l_count=0 THEN
		l_percent:=0;
	ELSE
		l_percent:=c.cnt/l_count*100;
	END IF;

	INSERT INTO STM_EMAS_2725(yyyymm,eway_name,sos_case,sos_percent,s_no)
	VALUES(p_mon,c.road_name,c.cnt,l_percent,getseqno(c.road_name,1));

END LOOP;


FOR c IN (SELECT distinct eway_lab FROM EWAY_CONFIG where eway_lab in('TUN','KPE')) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2725
	WHERE eway_name=c.eway_lab AND yyyymm=p_mon; 

        IF l_count=0 THEN
		INSERT INTO STM_EMAS_2725(yyyymm,eway_name,sos_case,sos_percent,s_no)
		VALUES(p_mon,c.eway_lab,0,0,getseqno(c.eway_lab,1));
	END IF;

END LOOP;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2725','SP:EMAS Report 5','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2725','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;

PROCEDURE SP_STM_EMAS2726(p_mon IN VARCHAR2) IS

l_start_date	 	DATE;
l_end_date 			DATE;

l_road_name			VARCHAR2(3);
l_loc_type                      NUMBER;
l_count				NUMBER;

l_v0				NUMBER;
l_v1				NUMBER;
l_v2				NUMBER;
l_v3				NUMBER;
l_v4				NUMBER;
l_v5				NUMBER;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2726');

l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name:=NULL; 
l_loc_type := NULL;

/*
FOR c IN (SELECT  a.road_name,b.towed_veh_cat,COUNT(*) cnt
			FROM	HIST_IR a,HIST_TOW b
  			WHERE	a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG)
			AND		a.start_time>=l_start_date
			AND		a.start_time<l_end_date
			AND		a.TYPE IN (0,3,14)
			AND		a.ir_id=b.ir_id
			--AND		b.towed_veh_cat IN (1,2,3,4,5,6)
			AND		b.towing_type IN (0,1,2,3)	-- Need take out number 3 as it is implemented below
			AND 	b.towed_veh_cat < 7 -- added by lsp on 4 Mar 05 to filter out unknow veh
			AND		b.notify_date>TO_DATE('1971','yyyy')
			AND		b.arri_date>TO_DATE('1971','yyyy')
			AND		b.depart_date>TO_DATE('1971','yyyy')
			GROUP BY road_name,b.towed_veh_cat) LOOP
*/

 -- Added by lsp on 4 Mar 05, refer to CRF No. 72, date: 21 Feb 05
FOR c IN (SELECT  a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) as loc_type, 
b.towed_veh_cat, COUNT(distinct a.ir_id) cnt      --COUNT(*) cnt
			FROM	HIST_IR a,HIST_TOW b 
  			WHERE	--a.loc_type in (0,1)  
                        a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1) )                            
			AND		a.start_time>=l_start_date
			AND		a.start_time<l_end_date
			AND		a.TYPE IN (0,3,14) 
			AND		a.ir_id=b.ir_id 
			AND 	b.towed_veh_cat < 7  
			AND
			(
			 		  ( b.towing_type IN (0,1,2)
			AND		b.notify_date>TO_DATE('1971','RRRR')
			AND		b.arri_date>TO_DATE('1971','RRRR')
			AND		b.depart_date>TO_DATE('1971','RRRR'))
			 OR
			   		   (b.towing_type = 3
			AND		b.notify_date>TO_DATE('1971','RRRR'))
			)
			GROUP BY a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) , b.towed_veh_cat) LOOP


	IF l_road_name IS NULL THEN
		l_road_name:=c.road_name; 
                l_loc_type := c.loc_type;
		l_v0:=0;
		l_v1:=0;
		l_v2:=0;
		l_v3:=0;
		l_v4:=0;
		l_v5:=0;

	ELSIF l_road_name<>c.road_name or l_loc_type <> c.loc_type THEN

--dbms_output.put_line(p_mon||l_road_name||l_v0||','||l_v1||','||l_v2||','||l_v3||','||l_v4||','||l_v5);

		INSERT INTO STM_EMAS_2726(yyyymm,eway_name,v0,v1,v2,v3,v4,v5,s_no,loc_type)
		VALUES(p_mon,l_road_name,l_v0,l_v1,l_v2,l_v3,l_v4,l_v5,getseqno(l_road_name,l_loc_type),l_loc_type);

		l_road_name:=c.road_name;
                l_loc_type := c.loc_type;
		l_v0:=0;
		l_v1:=0;
		l_v2:=0;
		l_v3:=0;
		l_v4:=0;
		l_v5:=0;

	END IF;

	IF c.towed_veh_cat=1 THEN
		l_v0:=c.cnt+l_v0;
	ELSIF c.towed_veh_cat=2 THEN
		l_v1:=c.cnt+l_v1;
	ELSIF c.towed_veh_cat=3 THEN
		l_v2:=c.cnt+l_v2;
	ELSIF c.towed_veh_cat=4 THEN
		l_v3:=c.cnt+l_v3;
	ELSIF c.towed_veh_cat=5 THEN
		l_v4:=c.cnt+l_v4;
	ELSIF c.towed_veh_cat=6 THEN
		l_v5:=c.cnt+l_v5;
	END IF;

END LOOP;

IF l_road_name IS NOT NULL THEN

	INSERT INTO STM_EMAS_2726(yyyymm,eway_name,v0,v1,v2,v3,v4,v5,s_no,loc_type)
	VALUES(p_mon,l_road_name,l_v0,l_v1,l_v2,l_v3,l_v4,l_v5,getseqno(l_road_name,l_loc_type),l_loc_type);

END IF;

FOR c IN (SELECT eway_lab, loc_type FROM EWAY_CONFIG where loc_type in (0,1) union select 'MCE' as eway_lab, 0 as loc_type from dual union select 'KPE' as eway_lab, 1 as loc_type from dual) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2726
	WHERE eway_name=c.eway_lab and loc_type = c.loc_type AND yyyymm=p_mon;

      IF l_count=0 THEN
		INSERT INTO STM_EMAS_2726(yyyymm,eway_name,v0,v1,v2,v3,v4,v5,s_no,loc_type)
		VALUES(p_mon,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab,c.loc_type),c.loc_type);
	END IF;

END LOOP;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2726','SP:EMAS Report 6','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2726','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;

PROCEDURE SP_STM_EMAS2727(p_mon IN VARCHAR2) IS
l_start_date	 	DATE;
l_end_date 			DATE;

l_road_name			VARCHAR2(3);
l_loc_type                      NUMBER;
l_count				NUMBER;

l_me				NUMBER;
l_ft				NUMBER;
l_np				NUMBER;
l_acc				NUMBER;
l_unattend			NUMBER;
l_oth				NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2727');

l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name:=NULL;
l_loc_type := NULL;

/*--for Breakdown of M Fault,Flat Tyre, Out of Fuel, others case
FOR c IN (SELECT  a.road_name,c.breakdown_type,COUNT(*) cnt
			FROM	HIST_IR a, HIST_TOW b, HIST_IR_BREAKDOWN c
  			WHERE	a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG)
			AND		a.start_time>=l_start_date
			AND		a.start_time<l_end_date
			AND		a.ir_id=b.ir_id
			AND		a.ir_id=c.ir_id
			AND		a.TYPE=3
			AND		c.breakdown_type IN (0,1,2,3)
			AND 	b.towed_veh_cat < 7
			AND		b.towing_type IN (0,1,2,3) --Need take out No 3 when uncomment below code block
			AND		b.notify_date>TO_DATE('1971','yyyy')
			AND		b.arri_date>TO_DATE('1971','yyyy')
			AND		b.depart_date>TO_DATE('1971','yyyy')
			GROUP BY a.road_name,c.breakdown_type) LOOP
*/

 -- Added by lsp on 4 Mar 05, refer to CRF No. 72, date: 21 Feb 05
FOR c IN (SELECT  a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) as loc_type, 
c.breakdown_type, COUNT(distinct a.ir_id) cnt    --COUNT(*) cnt
			FROM	HIST_IR a,HIST_TOW b, HIST_IR_BREAKDOWN c
  			WHERE	--a.loc_type in (0,1)   
                        a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1))                           
			AND		a.start_time>=l_start_date 
			AND		a.start_time<l_end_date 
			AND		a.TYPE =3 
			AND		a.ir_id=b.ir_id 
			AND		a.ir_id=c.ir_id 
			AND 	b.towed_veh_cat < 7 
			AND		c.breakdown_type IN (0,1,2,3)  
			AND
			(
						(b.towing_type IN (0,1,2) 
			AND		b.notify_date>TO_DATE('1971','RRRR') 
			AND		b.arri_date>TO_DATE('1971','RRRR') 
			AND		b.depart_date>TO_DATE('1971','RRRR')) 
			 OR
			 		   (b.towing_type = 3 
 			AND		b.notify_date>TO_DATE('1971','RRRR')) 
			)
			GROUP BY a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end), c.breakdown_type) LOOP 



	IF l_road_name IS NULL THEN
                l_road_name:=c.road_name;
                l_loc_type := c.loc_type;
		l_me:=0;
		l_ft:=0;
		l_np:=0;
		l_acc:=0;
		l_unattend:=0;
		l_oth:=0;
	ELSIF l_road_name<>c.road_name THEN

		INSERT INTO STM_EMAS_2727(yyyymm,eway_name,me,ft,np,acc,unattend,oth,s_no,loc_type)
		VALUES(p_mon,l_road_name,l_me,l_ft,l_np,l_acc,l_unattend,l_oth,getseqno(l_road_name,l_loc_type),l_loc_type);

                l_road_name:=c.road_name; 
                l_loc_type := c.loc_type;
		l_me:=0;
		l_ft:=0;
		l_np:=0;
		l_acc:=0;
		l_unattend:=0;
		l_oth:=0;
	END IF;

	IF c.breakdown_type=0 THEN
		l_np:=c.cnt+l_np;
	ELSIF c.breakdown_type=1 THEN
		l_ft:=c.cnt+l_ft;
	ELSIF c.breakdown_type=2 THEN
		l_me:=c.cnt+l_me;
	ELSIF c.breakdown_type=3 THEN
		l_oth:=c.cnt+l_oth;
	END IF;


END LOOP;

IF l_road_name IS NOT NULL THEN

   INSERT INTO STM_EMAS_2727(yyyymm,eway_name,me,ft,np,acc,unattend,oth,s_no,loc_type)
   VALUES(p_mon,l_road_name,l_me,l_ft,l_np,l_acc,l_unattend,l_oth,getseqno(l_road_name,l_loc_type),l_loc_type);

END IF;

--insert a record for other ways exception for already existed ways
FOR c IN (SELECT eway_lab, loc_type FROM EWAY_CONFIG where loc_type in (0,1) union select 'MCE' as eway_lab, 0 as loc_type from dual union select 'KPE' as eway_lab, 1 as loc_type from dual) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2727
	WHERE eway_name=c.eway_lab AND loc_type = c.loc_type AND yyyymm=p_mon;

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2727(yyyymm,eway_name,me,ft,np,acc,unattend,oth,s_no,loc_type)
		VALUES(p_mon,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab,c.loc_type),c.loc_type);
	END IF;

END LOOP;
/*
--for accident,unattended
FOR c IN (SELECT a.road_name,a.TYPE, COUNT(*) cnt
			FROM	HIST_IR a,HIST_TOW b
  			WHERE	a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG)
			AND		a.start_time>=l_start_date
			AND		a.start_time<l_end_date
			AND		a.TYPE IN (0,14)
			AND		a.ir_id=b.ir_id
			AND 	b.towed_veh_cat < 7
			AND		b.towing_type IN (0,1,2,3) -- Need take out No 3 when implementing below code
			AND		b.notify_date>TO_DATE('1971','yyyy')
			AND		b.arri_date>TO_DATE('1971','yyyy')
			AND		b.depart_date>TO_DATE('1971','yyyy')
			GROUP BY a.road_name,a.TYPE) LOOP
*/

 -- Added by lsp on 4 Mar 05, refer to CRF No. 72, date: 21 Feb 05
FOR c IN (SELECT  a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) as loc_type, 
a.TYPE, COUNT(distinct a.ir_id) cnt     --COUNT(*) cnt
			FROM	HIST_IR a, HIST_TOW b 
  			WHERE a.ir_id=b.ir_id  --AND  a.loc_type in (0,1)  
                        AND a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1))                           
			AND		a.start_time>=l_start_date
			AND		a.start_time<l_end_date
			AND		a.TYPE IN (0,14) 					
			AND 	b.towed_veh_cat < 7
			AND
			(
			 		   (b.towing_type IN (0,1,2)
			AND		b.notify_date>TO_DATE('1971','RRRR')
			AND		b.arri_date>TO_DATE('1971','RRRR')
			AND		b.depart_date>TO_DATE('1971','RRRR'))
			OR
			  		   (b.towing_type = 3
	 		AND		b.notify_date>TO_DATE('1971','RRRR')) 
			)
			GROUP BY road_name,(case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end),a.TYPE) LOOP



	IF c.TYPE=0 THEN --accident
		UPDATE 	STM_EMAS_2727
		SET 	acc=c.cnt+acc
		WHERE	yyyymm=p_mon
		AND		eway_name=c.road_name and loc_type=c.loc_type;
	ELSIF c.TYPE=14 THEN --unattended
		UPDATE 	STM_EMAS_2727
		SET 	unattend=c.cnt+unattend
		WHERE	yyyymm=p_mon
		AND		eway_name=c.road_name and loc_type = c.loc_type;
	END IF;

END LOOP;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2727','SP:EMAS Report 7','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2727','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


-- overall incident management performance - open expressway 
PROCEDURE SP_STM_EMAS2731(p_mon IN VARCHAR2) IS

l_start_date	 	DATE;
l_end_date 		DATE;

l_count			NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

--l_no_resp15		NUMBER;--l_no_cleared12		NUMBER;--l_no_recov27		NUMBER;

l_resp_time		NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

l_resp_percent		NUMBER;
l_clear_percent		NUMBER;
l_reco_percent		NUMBER;

l_road_name		VARCHAR2(3);

L_arri_date		DATE;
l_depart_date		DATE; 

flag			BOOLEAN;
i		        NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2731');

l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name :=NULL;

FOR cIR IN (SELECT  	a.road_name,a.ir_id
			FROM		HIST_IR a 
  			WHERE a.road_name not in ('KPE','MCE','TUN','FCT','WVT')  AND     		
                        a.road_name IN (SELECT	eway_lab FROM	EWAY_CONFIG 
										WHERE	loc_type=0)                                                                                  
			AND			a.start_time>=l_start_date 
			AND			a.start_time<l_end_date
			AND			a.TYPE IN (0,3,14)
			ORDER BY	a.road_name) LOOP   
                        
        flag := FALSE;
        i := 0;

	IF l_road_name IS NULL THEN

		l_road_name:=cIR.road_name;

	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;

		l_no_case_resp:=0;
		l_no_case_cleared:=0;

		--l_no_resp15:=0;l_no_cleared12:=0;l_no_recov27:=0;

		l_total_resp_time:=0;
		l_avg_resp_time:=0;

		l_total_clear_time:=0;
		l_avg_clear_time:=0;

		--l_resp_percent:=0;--l_clear_percent:=0;--l_reco_percent:=0;

	ELSIF l_road_name<>cIR.road_name THEN  --new road name got from above loop

	   	IF l_no_case_resp>0 THEN
			l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
			--l_resp_percent:=l_no_resp15/l_no_case_resp*100;
		END IF;

		IF l_no_case_cleared>0 THEN
			l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
	   		--l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
                        --l_reco_percent:=l_no_recov27/l_no_case_cleared*100;
		END IF;

		INSERT INTO STM_EMAS_2731(yyyymm,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time
					)
		VALUES(p_mon,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,
					l_avg_resp_time,l_avg_clear_time
					);

		l_road_name:=cIR.road_name;

	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;

		l_no_case_resp:=0;
		l_no_case_cleared:=0;

		--l_no_resp15:=0;l_no_cleared12:=0;l_no_recov27:=0;

		l_total_resp_time:=0;
		l_avg_resp_time:=0;

		l_total_clear_time:=0;
		l_avg_clear_time:=0;

		--l_resp_percent:=0;--l_clear_percent:=0;--l_reco_percent:=0;

	END IF;

	--No of vehicles attended
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		TOWING_TYPE IN (0,1)
	--AND		arri_date>TO_DATE('1971','yyyy')
	-- uncommented below line as requested by lsp + ngbc on 8 Oct 04
	AND		depart_date>TO_DATE('1971','yyyy');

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
	l_arri_date:=NULL;
	l_depart_date:=NULL;
        l_resp_time:= null;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time, 
                      NOTIFY_DATE,ARRI_DATE,DEPART_DATE    
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID
					AND		TOWING_TYPE IN (0,1)
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
                flag:=TRUE;
                
                IF i = 0 THEN 
                    l_resp_time:=cRESP.resp_time;
                    l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
                    l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed  
                    i := i+1;
                END IF;
                
                IF cRESP.DEPART_DATE>TO_DATE('1971','yyyy') THEN 
                    IF l_arri_date IS NULL THEN
                        l_arri_date:=cRESP.ARRI_DATE;
                    END IF;
    
                    IF l_depart_date IS NULL OR l_depart_date<cRESP.DEPART_DATE THEN
                    l_depart_date:=cRESP.DEPART_DATE;
                    END IF;
                END IF;

--		IF cRESP.resp_time<=15 THEN
--			l_no_resp15:=l_no_resp15+1;
--		END IF;

		--EXIT;

	END LOOP;
        l_clear_time:=null;
	IF l_arri_date IS NOT NULL AND  l_depart_date > TO_DATE('1971','yyyy')  THEN	--existing record in table hist_tow for this ir_id
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;
		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

--		IF l_clear_time<=12 THEN
--			l_no_cleared12:=l_no_cleared12+1;
--		END IF;

		--No of cases recovered <=27 mins
--		IF l_resp_time+l_clear_time<=27 THEN
--			l_no_recov27:=l_no_recov27+1;
--		END IF;

	END IF;
        
        
        if (flag) then    
            INSERT INTO STM_EMAS_2731(yyyymm,eway_name, response, clearance, detail_flag)
            VALUES(p_mon,l_road_name,l_resp_time,l_clear_time,'Y'); 
        end if;

	--select clear time (the earliest notify date
	--OR the earliest arrival DATE IF notify DATE IS the same
	--the maximum of depart date for each IR)

--	l_arri_date:=NULL;
--	l_depart_date:=NULL;
--
--	FOR cARRI IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE
--				FROM	HIST_TOW
--				WHERE	IR_ID=cIR.IR_ID
--				AND		notify_date>TO_DATE('1971','yyyy')
--				AND		ARRI_DATE>TO_DATE('1971','yyyy')
--				AND		DEPART_DATE>TO_DATE('1971','yyyy')
--				AND		TOWING_TYPE IN (0,1)
--				ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
--
--		IF l_arri_date IS NULL THEN
--		    l_arri_date:=cARRI.ARRI_DATE;
--		END IF;
--
--		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
--	    	l_depart_date:=cARRI.DEPART_DATE;
--		END IF;
--
--	END LOOP;



END LOOP;

--insert into one record for last road data
IF l_road_name IS NOT NULL THEN

   	IF l_no_case_resp>0 THEN
		l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
		--l_resp_percent:=l_no_resp15/l_no_case_resp*100;
	END IF;

	IF l_no_case_cleared>0 THEN
		l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
   		--l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
                --l_reco_percent:=l_no_recov27/l_no_case_cleared*100;
	END IF;


	INSERT INTO STM_EMAS_2731(yyyymm,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
	VALUES(p_mon,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,
					l_avg_resp_time,l_avg_clear_time);

END IF;

--insert a record for other ways except existed ways in table emas2731
FOR c IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=0 and eway_lab not in ('KPE','MCE','TUN','FCT','WVT')  ) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2731
	WHERE eway_name=c.eway_lab AND yyyymm=p_mon;    --AND (detail_flag is null or detail_flag <> 'Y') 

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2731(yyyymm,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
		VALUES(p_mon,c.eway_lab,getseqno(c.eway_lab,0),0,0,0,0,0,0);
	END IF;

END LOOP;

COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2731','SP:EMAS Overall Performance Report 1','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2731','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


-- incident management performance (breakdown vehicles)- open expressway  
PROCEDURE SP_STM_EMAS2732(p_mon IN VARCHAR2) IS
l_start_date	 	DATE;
l_end_date 		DATE;

l_count			NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

--l_no_resp15			NUMBER;--l_no_cleared12		NUMBER;--l_no_recov27		NUMBER;

l_resp_time		NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

l_resp_percent		NUMBER;
l_clear_percent		NUMBER;
l_reco_percent		NUMBER;

l_road_name		VARCHAR2(3);

L_arri_date		DATE;
l_depart_date		DATE;

flag			BOOLEAN;
i		        NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2732');

l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name :=NULL;

FOR cIR IN (SELECT  	a.road_name,a.ir_id 
			FROM		HIST_IR a 
  			WHERE a.road_name not in ('CTE','KPE','MCE','TUN','FCT','WVT')    		
                        AND a.road_name IN (SELECT	eway_lab FROM	EWAY_CONFIG
										WHERE	loc_type=0)
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date
			AND			a.TYPE IN (3,14)  
			ORDER BY	a.road_name) LOOP 
                        
        flag := FALSE;
        i := 0;

	IF l_road_name IS NULL THEN

		l_road_name:=cIR.road_name;

	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;

		l_no_case_resp:=0;
		l_no_case_cleared:=0;

		--l_no_resp15:=0;l_no_cleared12:=0;l_no_recov27:=0;

		l_total_resp_time:=0;
		l_avg_resp_time:=0;

		l_total_clear_time:=0;
		l_avg_clear_time:=0;

		--l_resp_percent:=0;l_clear_percent:=0;l_reco_percent:=0;

	ELSIF l_road_name<>cIR.road_name THEN  --new road name got from above loop

	   	IF l_no_case_resp>0 THEN
			l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
			--l_resp_percent:=l_no_resp15/l_no_case_resp*100;
		END IF;

		IF l_no_case_cleared>0 THEN
			l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
	   		--l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
                        --l_reco_percent:=l_no_recov27/l_no_case_cleared*100;
		END IF;

		INSERT INTO STM_EMAS_2732(yyyymm,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
		VALUES(p_mon,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,
					l_avg_resp_time,l_avg_clear_time);

		l_road_name:=cIR.road_name;

	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;

		l_no_case_resp:=0;
		l_no_case_cleared:=0;

		--l_no_resp15:=0;l_no_cleared12:=0;l_no_recov27:=0;

		l_total_resp_time:=0;
		l_avg_resp_time:=0;

		l_total_clear_time:=0;
		l_avg_clear_time:=0;

		--l_resp_percent:=0;l_clear_percent:=0;l_reco_percent:=0;

	END IF;

	--No of vehicles attended
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		towed_veh_cat IN (1,2,3,4)
	AND		TOWING_TYPE IN (0,1)
	--AND		arri_date>TO_DATE('1971','yyyy')
	-- uncommented below line as requested by lsp + ngbc on 8 Oct 04
	AND		depart_date>TO_DATE('1971','yyyy');

	l_no_veh_attend:=l_no_veh_attend+l_count;

	--No of vehicles towed
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		towed_veh_cat IN (1,2,3,4)
	AND		TOWING_TYPE=0;
	--AND		arri_date>TO_DATE('1971','yyyy')
	--AND		depart_date>TO_DATE('1971','yyyy');

	l_no_veh_towed:=l_no_veh_towed+l_count;

	--respnse time (minimal notify_date or arri_date)
        l_arri_date:=NULL;
	l_depart_date:=NULL;
        l_resp_time:= NULL;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time, 
                      NOTIFY_DATE,ARRI_DATE,DEPART_DATE      
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID
					AND		TOWING_TYPE IN (0,1)
					AND		towed_veh_cat IN (1,2,3,4)
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP

               flag:=TRUE;
                
                IF i = 0 THEN 
                    l_resp_time:=cRESP.resp_time;
                    l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
                    l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed 
                    i := i+1;
                END IF;
                
                IF cRESP.DEPART_DATE>TO_DATE('1971','yyyy') THEN 
                    IF l_arri_date IS NULL THEN
                        l_arri_date:=cRESP.ARRI_DATE;
                    END IF;
    
                    IF l_depart_date IS NULL OR l_depart_date<cRESP.DEPART_DATE THEN
                        l_depart_date:=cRESP.DEPART_DATE;
                    END IF;
                END IF;

	END LOOP;

	--select clear time (the earliest notify date
	--OR the earliest arrival DATE IF notify DATE IS the same
	--the maximum of depart date for each IR)

--	FOR cARRI IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE
--				FROM	HIST_TOW
--				WHERE	IR_ID=cIR.IR_ID
--				AND		notify_date>TO_DATE('1971','yyyy')
--				AND		ARRI_DATE>TO_DATE('1971','yyyy')
--				AND		DEPART_DATE>TO_DATE('1971','yyyy')
--				AND		TOWING_TYPE=0
--				AND		towed_veh_cat IN (1,2,3,4)
--				ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
--
--		IF l_arri_date IS NULL THEN
--		    l_arri_date:=cARRI.ARRI_DATE;
--		END IF;
--
--		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
--	    	l_depart_date:=cARRI.DEPART_DATE;
--		END IF;
--
--	END LOOP;


        l_clear_time:=NULL;
	IF l_arri_date IS NOT NULL AND  l_depart_date > TO_DATE('1971','yyyy')  THEN	--existing record in table hist_tow for this ir_id
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;
		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

--		IF l_clear_time<=12 THEN
--			l_no_cleared12:=l_no_cleared12+1;
--		END IF;
--
--		--No of cases recovered <=27 mins
--		IF l_resp_time+l_clear_time<=27 THEN
--			l_no_recov27:=l_no_recov27+1;
--		END IF;
	END IF;
           
        if (flag) then    
            INSERT INTO STM_EMAS_2732(yyyymm,eway_name, response, clearance, detail_flag)
            VALUES(p_mon,l_road_name,l_resp_time,l_clear_time,'Y'); 
        end if;

END LOOP;

--insert into one record for last road data
IF l_road_name IS NOT NULL THEN

   	IF l_no_case_resp>0 THEN
		l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
		--l_resp_percent:=l_no_resp15/l_no_case_resp*100;
	END IF;

	IF l_no_case_cleared>0 THEN
		l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
   		--l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
                --l_reco_percent:=l_no_recov27/l_no_case_cleared*100;
	END IF;

	INSERT INTO STM_EMAS_2732(yyyymm,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
	VALUES(p_mon,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,
					l_avg_resp_time,l_avg_clear_time);

END IF;

--insert a record for other ways except existed ways in table emas2731
FOR c IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=0 and eway_lab not in ('CTE','KPE','MCE','TUN','FCT','WVT')  ) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2732
	WHERE eway_name=c.eway_lab AND yyyymm=p_mon;

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2732(yyyymm,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
		VALUES(p_mon,c.eway_lab,getseqno(c.eway_lab,0),0,0,0,0,0,0);
	END IF;

END LOOP;


COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2732','SP:EMAS Overall Performance Report 2','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2732','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;
END;

-- incident management performance (accident and class 5 vehicles) . open expressway 
PROCEDURE SP_STM_EMAS2733(p_mon IN VARCHAR2) IS  

l_start_date	 	DATE;
l_end_date 		DATE;

l_count			NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

--l_no_resp15		NUMBER;l_no_cleared12		NUMBER;l_no_recov27		NUMBER;

l_resp_time		NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

--l_resp_percent		NUMBER;l_clear_percent		NUMBER;l_reco_percent		NUMBER;

l_road_name		VARCHAR2(3);

L_arri_date		DATE;
l_depart_date		DATE; 
flag			BOOLEAN;
i		        NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2733');

l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name :=NULL;

FOR cIR IN (SELECT  	a.road_name,a.TYPE,a.ir_id   
			FROM		HIST_IR a  
  			WHERE a.road_name not in ('CTE','KPE','MCE','TUN','FCT','WVT')            		
                        AND a.road_name IN (SELECT	eway_lab FROM	EWAY_CONFIG  
										WHERE	loc_type=0) 
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date
			AND			a.TYPE IN (0,3,14)
			ORDER BY	a.road_name) LOOP  
                        
        flag := FALSE; 
        i := 0;

	IF l_road_name IS NULL THEN

		l_road_name:=cIR.road_name;

	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;

		l_no_case_resp:=0;
		l_no_case_cleared:=0;

		--l_no_resp15:=0;l_no_cleared12:=0;l_no_recov27:=0;

		l_total_resp_time:=0;
		l_avg_resp_time:=0;

		l_total_clear_time:=0;
		l_avg_clear_time:=0;

		--l_resp_percent:=0;l_clear_percent:=0;l_reco_percent:=0;

	ELSIF l_road_name<>cIR.road_name THEN  --new road name got from above loop

		IF l_no_case_resp>0 THEN
			l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
			--l_resp_percent:=l_no_resp15/l_no_case_resp*100;
		END IF;

		IF l_no_case_cleared>0 THEN
			l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
	   		--l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
                        --l_reco_percent:=l_no_recov27/l_no_case_cleared*100;
		END IF;

		INSERT INTO STM_EMAS_2733(yyyymm,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
                                        avg_resp_time,avg_clear_time)
		VALUES(p_mon,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,
					l_avg_resp_time,l_avg_clear_time);

		l_road_name:=cIR.road_name;

	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;

		l_no_case_resp:=0;
		l_no_case_cleared:=0;

		--l_no_resp15:=0;l_no_cleared12:=0;l_no_recov27:=0;

		l_total_resp_time:=0;
		l_avg_resp_time:=0;

		l_total_clear_time:=0;
		l_avg_clear_time:=0;

		--l_resp_percent:=0;l_clear_percent:=0;l_reco_percent:=0;

	END IF;

	--No of vehicles attended
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		((cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6))  
			OR cIR.TYPE=0)
	AND		TOWING_TYPE IN (0,1)  
	--AND		arri_date>TO_DATE('1971','yyyy')
	-- uncommented below line as requested by lsp + ngbc on 8 Oct 04
	AND		depart_date>TO_DATE('1971','yyyy');

	l_no_veh_attend:=l_no_veh_attend+l_count;

	--No of vehicles towed
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		((cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6))   
			OR cIR.TYPE=0)
	AND		TOWING_TYPE=0;
	--AND		arri_date>TO_DATE('1971','yyyy')
	--AND		depart_date>TO_DATE('1971','yyyy');

	l_no_veh_towed:=l_no_veh_towed+l_count;

	--respnse time (minimal notify_date or arri_date)

	l_arri_date:=NULL;
	l_depart_date:=NULL;
        l_resp_time:= NULL;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time, 
                      NOTIFY_DATE,ARRI_DATE,DEPART_DATE    
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID
					AND		TOWING_TYPE IN (0,1)
					AND		((cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6))  
							OR cIR.TYPE=0)
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP

               flag:=TRUE;
                
                IF i = 0 THEN 
                    l_resp_time:=cRESP.resp_time;
                    l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
                    l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed
                    i := i+1;
                END IF;
                
                IF cRESP.DEPART_DATE>TO_DATE('1971','yyyy') THEN 
                    IF l_arri_date IS NULL THEN
                        l_arri_date:=cRESP.ARRI_DATE;
                    END IF;
    
                    IF l_depart_date IS NULL OR l_depart_date<cRESP.DEPART_DATE THEN
                        l_depart_date:=cRESP.DEPART_DATE;
                    END IF;
                END IF;

--		IF cRESP.resp_time<=15 THEN
--			l_no_resp15:=l_no_resp15+1;
--		END IF;
--
--		EXIT;

	END LOOP;

	--select clear time (the earliest notify date
	--OR the earliest arrival DATE IF notify DATE IS the same
	--the maximum of depart date for each IR)

--	FOR cARRI IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE
--				FROM	HIST_TOW
--				WHERE	IR_ID=cIR.IR_ID
--				AND		notify_date>TO_DATE('1971','yyyy')
--				AND		ARRI_DATE>TO_DATE('1971','yyyy')
--				AND		DEPART_DATE>TO_DATE('1971','yyyy')
--				AND		TOWING_TYPE=0
--				AND		(cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6)
--						OR cIR.TYPE=0)
--				ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
--
--		IF l_arri_date IS NULL THEN
--		    l_arri_date:=cARRI.ARRI_DATE;
--		END IF;
--
--		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
--	    	l_depart_date:=cARRI.DEPART_DATE;
--		END IF;
--
--	END LOOP;

        l_clear_time:=NULL;
	IF l_arri_date IS NOT NULL AND  l_depart_date > TO_DATE('1971','yyyy')  THEN	--existing record in table hist_tow for this ir_id
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;
		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

--		IF l_clear_time<=12 THEN
--			l_no_cleared12:=l_no_cleared12+1;
--		END IF;
--
--		--No of cases recovered <=27 mins
--		IF l_resp_time+l_clear_time<=27 THEN
--			l_no_recov27:=l_no_recov27+1;
--		END IF;
	END IF;
           
        if (flag) then    
            INSERT INTO STM_EMAS_2733(yyyymm,eway_name, response, clearance, detail_flag)
            VALUES(p_mon,l_road_name,l_resp_time,l_clear_time,'Y'); 
        end if;

END LOOP;

--insert into one record for last road data
IF l_road_name IS NOT NULL THEN

	IF l_no_case_resp>0 THEN
		l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
		--l_resp_percent:=l_no_resp15/l_no_case_resp*100;
	END IF;

	IF l_no_case_cleared>0 THEN
		l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
   		--l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
                --l_reco_percent:=l_no_recov27/l_no_case_cleared*100;
	END IF;


	INSERT INTO STM_EMAS_2733(yyyymm,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
	VALUES(p_mon,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,
					l_avg_resp_time,l_avg_clear_time);

END IF;

--insert a record for other ways except existed ways in table emas2731
FOR c IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=0 and eway_lab not in ('CTE','KPE','MCE','TUN','FCT','WVT')  ) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2733
	WHERE eway_name=c.eway_lab AND yyyymm=p_mon;

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2733(yyyymm,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
		VALUES(p_mon,c.eway_lab,getseqno(c.eway_lab,0),0,0,0,0,0,0);
	END IF;

END LOOP;

COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2733','SP:EMAS Overall Performance Report 3','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2733','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;

-- overall incident management performance - Tunnel  
PROCEDURE SP_STM_EMAS2734(p_mon IN VARCHAR2) IS
l_start_date	 	DATE;
l_end_date 		DATE;

l_count			NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

--l_no_resp10		NUMBER;l_no_cleared8		NUMBER;l_no_recov18		NUMBER;

l_resp_time		NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

--l_resp_percent		NUMBER;l_clear_percent		NUMBER;l_reco_percent		NUMBER;

l_road_name		VARCHAR2(3);

L_arri_date		DATE;
l_depart_date		DATE;
flag			BOOLEAN;
i		        NUMBER;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2734');

l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name :=NULL;

FOR cIR IN (SELECT  	decode(a.road_name,'TUN','CTE',a.road_name) as road_name,  a.ir_id   
			FROM		HIST_IR a
  			WHERE  --a.road_name = 'TUN' 
        a.road_name in ('CTE','KPE','MCE','TUN','FCT','WVT')       		
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date
			AND			a.TYPE IN (0,3,14)
                        ORDER BY	decode(a.road_name,'TUN','CTE',a.road_name)
                        ) LOOP    
                        
        flag := FALSE; 
        i := 0;

	IF l_road_name IS NULL THEN

		l_road_name:=cIR.road_name;

	  	--init all variables
                l_no_veh_attend:=0;
                l_no_veh_towed:=0;
                
                l_no_case_resp:=0;
                l_no_case_cleared:=0;
                
                --l_no_resp10:=0;l_no_cleared8:=0;l_no_recov18:=0;
                
                l_total_resp_time:=0;
                l_avg_resp_time:=0;
                
                l_total_clear_time:=0;
                l_avg_clear_time:=0;
                
                --l_resp_percent:=0;l_clear_percent:=0;l_reco_percent:=0;

	ELSIF l_road_name<>cIR.road_name THEN  --new road name got from above loop

		IF l_no_case_resp>0 THEN
			l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
			--l_resp_percent:=l_no_resp15/l_no_case_resp*100;
		END IF;

		IF l_no_case_cleared>0 THEN
			l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
	   		--l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
                        --l_reco_percent:=l_no_recov27/l_no_case_cleared*100;
		END IF;
                                        
                INSERT INTO STM_EMAS_2734(yyyymm,eway_name,no_veh_attend,no_veh_towed,
                                        no_case_resp,no_case_cleared,
                                        avg_resp_time,avg_clear_time,s_no)
                VALUES(p_mon,l_road_name,l_no_veh_attend,l_no_veh_towed,
                                        l_no_case_resp,l_no_case_cleared,
                                        l_avg_resp_time,l_avg_clear_time,getseqno(l_road_name,1));

		l_road_name:=cIR.road_name;

	  	--init all variables 
                l_no_veh_attend:=0;
                l_no_veh_towed:=0;
                
                l_no_case_resp:=0;
                l_no_case_cleared:=0;
                
                --l_no_resp10:=0;l_no_cleared8:=0;l_no_recov18:=0;
                
                l_total_resp_time:=0;
                l_avg_resp_time:=0;
                
                l_total_clear_time:=0;
                l_avg_clear_time:=0;
                
                --l_resp_percent:=0;l_clear_percent:=0;l_reco_percent:=0;

	END IF;


	--No of vehicles attended
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		TOWING_TYPE IN (0,1)
	--AND		arri_date>TO_DATE('1971','yyyy')
	-- uncommented below line as requested by lsp + ngbc on 8 Oct 04
	AND		depart_date>TO_DATE('1971','yyyy');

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
	l_arri_date:=NULL;
	l_depart_date:=NULL;
        l_resp_time:= null;

	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time, 
                      NOTIFY_DATE,ARRI_DATE,DEPART_DATE, towing_type        
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID
					AND		TOWING_TYPE IN (0,1)
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP

               flag:=TRUE;
                
                IF i = 0 THEN 
                    l_resp_time:=cRESP.resp_time;
                    l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
                    l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed
                    i := i+1;
                END IF;
                
                IF cRESP.DEPART_DATE>TO_DATE('1971','yyyy') and cRESP.towing_type = 0 THEN 
                    IF l_arri_date IS NULL THEN
                        l_arri_date:=cRESP.ARRI_DATE;
                    END IF;
    
                    IF l_depart_date IS NULL OR l_depart_date<cRESP.DEPART_DATE THEN  
                        l_depart_date:=cRESP.DEPART_DATE;
                    END IF;
                END IF;

--		IF cRESP.resp_time<=10 THEN
--			l_no_resp10:=l_no_resp10+1;
--		END IF;
--
--		EXIT;

	END LOOP;

	--select clear time (the earliest notify date
	--OR the earliest arrival DATE IF notify DATE IS the same
	--the maximum of depart date for each IR)

--	l_arri_date:=NULL;l_depart_date:=NULL;
--
--	FOR cARRI IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE
--				FROM	HIST_TOW
--				WHERE	IR_ID=cIR.IR_ID
--				AND		notify_date>TO_DATE('1971','yyyy')
--				AND		ARRI_DATE>TO_DATE('1971','yyyy')
--				AND		DEPART_DATE>TO_DATE('1971','yyyy')
--				AND		TOWING_TYPE=0
--				ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
--
--		IF l_arri_date IS NULL THEN
--		    l_arri_date:=cARRI.ARRI_DATE;
--		END IF;
--
--		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
--	    	l_depart_date:=cARRI.DEPART_DATE;
--		END IF;
--
--	END LOOP;
        
        
        l_clear_time:=null;
	IF l_arri_date IS NOT NULL AND  l_depart_date > TO_DATE('1971','yyyy')  THEN	--existing record in table hist_tow for this ir_id
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;
		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

--		IF l_clear_time<=8 THEN
--			l_no_cleared8:=l_no_cleared8+1;
--		END IF;
--
--		--No of cases recovered <=27 mins
--		IF l_resp_time+l_clear_time<=18 THEN
--			l_no_recov18:=l_no_recov18+1;
--		END IF;
	END IF;
           
        if (flag) then    
            INSERT INTO STM_EMAS_2734(yyyymm,eway_name, response, clearance, detail_flag) 
            VALUES(p_mon,l_road_name,l_resp_time,l_clear_time,'Y'); 
        end if;

END LOOP;

--insert into one record for last road data
IF l_road_name IS NOT NULL THEN
      IF l_no_case_resp>0 THEN
              l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
              --l_resp_percent:=l_no_resp10/l_no_case_resp*100;
      END IF;
      
      IF l_no_case_cleared>0 THEN
              l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
              --l_clear_percent:=l_no_cleared8/l_no_case_cleared*100;
              --l_reco_percent:=l_no_recov18/l_no_case_cleared*100;
      END IF;
      
      --dbms_output.put_line(l_total_clear_time);--dbms_output.put_line(l_no_case_cleared);
      INSERT INTO STM_EMAS_2734(yyyymm,eway_name,no_veh_attend,no_veh_towed,
                              no_case_resp,no_case_cleared,
                              avg_resp_time,avg_clear_time,s_no)
      VALUES(p_mon,l_road_name,l_no_veh_attend,l_no_veh_towed,
                              l_no_case_resp,l_no_case_cleared,
                              l_avg_resp_time,l_avg_clear_time,getseqno(l_road_name,1));
                                        
END IF;

--insert a record for other ways except existed ways in table emas2731
FOR c IN (SELECT decode(eway_lab,'TUN','CTE',eway_lab) as eway_lab FROM EWAY_CONFIG WHERE eway_lab in ('CTE','KPE','MCE','TUN','FCT','WVT')) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2734    
	WHERE eway_name=c.eway_lab AND yyyymm=p_mon;

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2734(yyyymm,eway_name,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time,s_no)
		VALUES(p_mon,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab,1));
    END IF;

END LOOP;

COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2734','SP:EMAS Overall Performance Report 4','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2734','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;

-- incident management performance (breakdown vehicles) - Tunnel 
PROCEDURE SP_STM_EMAS2735(p_mon IN VARCHAR2) IS
l_start_date	 	DATE;
l_end_date 		DATE;

l_count			NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

--l_no_resp10		NUMBER;l_no_cleared8		NUMBER;l_no_recov18		NUMBER;

l_resp_time		NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

--l_resp_percent		NUMBER;l_clear_percent		NUMBER;l_reco_percent		NUMBER;

l_road_name		VARCHAR2(3);

L_arri_date		DATE;
l_depart_date		DATE;
flag			BOOLEAN;
i		        NUMBER;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2735');

l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name :=NULL;

FOR cIR IN (SELECT  	decode(a.road_name,'TUN','CTE',a.road_name) as road_name ,  a.ir_id   
			FROM		HIST_IR a
  			WHERE	a.road_name in ('CTE','KPE','MCE','TUN','FCT','WST')         		
                        --AND a.road_name IN (SELECT	eway_lab FROM	EWAY_CONFIG  WHERE	loc_type=1) 
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date
			AND			a.TYPE IN (3,14)   
                        ORDER BY	decode(a.road_name,'TUN','CTE',a.road_name)) LOOP   

        flag := FALSE; 
        i := 0;

	IF l_road_name IS NULL THEN

		l_road_name:=cIR.road_name;

                --init all variables
                l_no_veh_attend:=0;
                l_no_veh_towed:=0;
                
                l_no_case_resp:=0;
                l_no_case_cleared:=0;
                
                --l_no_resp10:=0;l_no_cleared8:=0;l_no_recov18:=0;
                
                l_total_resp_time:=0;
                l_avg_resp_time:=0;
                
                l_total_clear_time:=0;
                l_avg_clear_time:=0;
                
                --l_resp_percent:=0;l_clear_percent:=0;l_reco_percent:=0;

	ELSIF l_road_name<>cIR.road_name THEN  --new road name got from above loop

                IF l_no_case_resp>0 THEN
                        l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
                        --l_resp_percent:=l_no_resp10/l_no_case_resp*100;
                END IF;
                
                IF l_no_case_cleared>0 THEN
                        l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
                        --l_clear_percent:=l_no_cleared8/l_no_case_cleared*100;
                        --l_reco_percent:=l_no_recov18/l_no_case_cleared*100;
                END IF;                                      
                                        
                INSERT INTO STM_EMAS_2735(yyyymm,eway_name,no_veh_attend,no_veh_towed,
                                        no_case_resp,no_case_cleared,
                                        avg_resp_time,avg_clear_time,s_no)
                VALUES(p_mon,l_road_name,l_no_veh_attend,l_no_veh_towed,
                                        l_no_case_resp,l_no_case_cleared,
                                        l_avg_resp_time,l_avg_clear_time,getseqno(l_road_name,1));

		l_road_name:=cIR.road_name;

                --init all variables
                l_no_veh_attend:=0;
                l_no_veh_towed:=0;
                
                l_no_case_resp:=0;
                l_no_case_cleared:=0;
                
                --l_no_resp10:=0;l_no_cleared8:=0;l_no_recov18:=0;
                
                l_total_resp_time:=0;
                l_avg_resp_time:=0;
                
                l_total_clear_time:=0;
                l_avg_clear_time:=0;
                
                --l_resp_percent:=0;l_clear_percent:=0;l_reco_percent:=0;

	END IF;

	--No of vehicles attended
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		towed_veh_cat IN (1,2,3,4)
	AND		TOWING_TYPE IN (0,1)
	--AND		arri_date>TO_DATE('1971','yyyy')
	-- uncommented below line as requested by lsp + ngbc on 8 Oct 04
	AND		depart_date>TO_DATE('1971','yyyy');

	l_no_veh_attend:=l_no_veh_attend+l_count;

	--No of vehicles towed
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		towed_veh_cat IN (1,2,3,4)
	AND		TOWING_TYPE=0;
	--AND		arri_date>TO_DATE('1971','yyyy')
	--AND		depart_date>TO_DATE('1971','yyyy');

	l_no_veh_towed:=l_no_veh_towed+l_count;

	--respnse time (minimal notify_date or arri_date)
	l_arri_date:=NULL;
	l_depart_date:=NULL;
        l_resp_time:= NULL;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time, 
                      NOTIFY_DATE,ARRI_DATE,DEPART_DATE  
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID
					AND		TOWING_TYPE IN (0,1)
					AND		towed_veh_cat IN (1,2,3,4)
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP  

               flag:=TRUE;
                
                IF i = 0 THEN 
                    l_resp_time:=cRESP.resp_time;
                    l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
                    l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed
                    i := i+1;
                END IF;
                
                IF cRESP.DEPART_DATE>TO_DATE('1971','yyyy') THEN 
                    IF l_arri_date IS NULL THEN
                        l_arri_date:=cRESP.ARRI_DATE;
                    END IF;
    
                    IF l_depart_date IS NULL OR l_depart_date<cRESP.DEPART_DATE THEN  
                        l_depart_date:=cRESP.DEPART_DATE;
                    END IF;
                END IF;

--		l_resp_time:=cRESP.resp_time;
--		l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
--		l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed
--
--		IF cRESP.resp_time<=10 THEN
--			l_no_resp10:=l_no_resp10+1;
--		END IF;
--
--		EXIT;

	END LOOP;

	--select clear time (the earliest notify date
	--OR the earliest arrival DATE IF notify DATE IS the same
	--the maximum of depart date for each IR)

--	l_arri_date:=NULL;l_depart_date:=NULL;
--
--	FOR cARRI IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE
--				FROM	HIST_TOW
--				WHERE	IR_ID=cIR.IR_ID
--				AND		notify_date>TO_DATE('1971','yyyy')
--				AND		ARRI_DATE>TO_DATE('1971','yyyy')
--				AND		DEPART_DATE>TO_DATE('1971','yyyy')
--				AND		TOWING_TYPE=0
--				AND		towed_veh_cat IN (1,2,3,4)
--				ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
--
--		IF l_arri_date IS NULL THEN
--		    l_arri_date:=cARRI.ARRI_DATE;
--		END IF;
--
--		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
--	    	l_depart_date:=cARRI.DEPART_DATE;
--		END IF;
--
--	END LOOP;

        l_clear_time:=NULL;
	IF l_arri_date IS NOT NULL AND  l_depart_date > TO_DATE('1971','yyyy')  THEN	--existing record in table hist_tow for this ir_id               
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;
		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

--		IF l_clear_time<=8 THEN
--			l_no_cleared8:=l_no_cleared8+1;
--		END IF;
--
--		--No of cases recovered <=27 mins
--		IF l_resp_time+l_clear_time<=18 THEN
--			l_no_recov18:=l_no_recov18+1;
--		END IF;
	END IF;
           
        if (flag) then    
            INSERT INTO STM_EMAS_2735(yyyymm,eway_name, response, clearance, detail_flag) 
            VALUES(p_mon,l_road_name,l_resp_time,l_clear_time,'Y'); 
        end if;

END LOOP;

IF l_road_name IS NOT NULL THEN  
      IF l_no_case_resp>0 THEN
              l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
              --l_resp_percent:=l_no_resp10/l_no_case_resp*100;
      END IF;
      
      IF l_no_case_cleared>0 THEN
              l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
              --l_clear_percent:=l_no_cleared8/l_no_case_cleared*100;
              --l_reco_percent:=l_no_recov18/l_no_case_cleared*100;
      END IF;
      
      INSERT INTO STM_EMAS_2735(yyyymm,eway_name,no_veh_attend,no_veh_towed,
                              no_case_resp,no_case_cleared,
                              avg_resp_time,avg_clear_time,s_no)
      VALUES(p_mon,l_road_name,l_no_veh_attend,l_no_veh_towed,
                              l_no_case_resp,l_no_case_cleared,
                              l_avg_resp_time,l_avg_clear_time,getseqno(l_road_name,1));                               
END IF;

--insert a record for other ways except existed ways in table emas2731
FOR c IN (SELECT decode(eway_lab,'TUN','CTE',eway_lab) as eway_lab FROM EWAY_CONFIG WHERE eway_lab in ('CTE','KPE','MCE','TUN','FCT','WVT')) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2735        
	WHERE eway_name=c.eway_lab AND yyyymm=p_mon;

    IF l_count=0 THEN
        INSERT INTO STM_EMAS_2735(yyyymm,eway_name,no_veh_attend,no_veh_towed,
                                no_case_resp,no_case_cleared,
                                avg_resp_time,avg_clear_time,s_no)
        VALUES(p_mon,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab,1));
    END IF;

END LOOP;

COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2735','SP:EMAS Overall Performance Report 5','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2735','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;

-- incident management performance (accident and class 5 vehicles) - Tunnel 
PROCEDURE SP_STM_EMAS2736(p_mon IN VARCHAR2) IS
l_start_date	 	DATE;
l_end_date 		DATE;

l_count			NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

--l_no_resp10		NUMBER;l_no_cleared8		NUMBER;l_no_recov18		NUMBER;

l_resp_time		NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

--l_resp_percent		NUMBER;l_clear_percent		NUMBER;l_reco_percent		NUMBER;

l_road_name		VARCHAR2(3);

L_arri_date		DATE;
l_depart_date		DATE;
flag			BOOLEAN;
i		        NUMBER;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--delete the data of this month from the table
Delete_Month_Data(p_mon,'STM_EMAS_2736');

l_start_date:=TO_DATE(p_mon,'yyyymm');
l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name :=NULL;

FOR cIR IN (SELECT  	decode(a.road_name,'TUN','CTE',a.road_name) as road_name,a.ir_id,a.TYPE
			FROM		HIST_IR a  
  			WHERE	a.road_name in ('CTE','KPE','MCE','TUN','FCT','WVT')        		
                        --AND a.road_name IN (SELECT	eway_lab FROM	EWAY_CONFIG  WHERE	loc_type=1)  
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date
			AND			a.TYPE IN (0,3,14)
                        ORDER BY	decode(a.road_name,'TUN','CTE',a.road_name)) LOOP  
                        
        flag := FALSE; 
        i := 0;

	IF l_road_name IS NULL THEN

		l_road_name:=cIR.road_name;

                --init all variables
                l_no_veh_attend:=0;
                l_no_veh_towed:=0;
                
                l_no_case_resp:=0;
                l_no_case_cleared:=0;
                
                --l_no_resp10:=0;l_no_cleared8:=0;l_no_recov18:=0;
                
                l_total_resp_time:=0;
                l_avg_resp_time:=0;
                
                l_total_clear_time:=0;
                l_avg_clear_time:=0;
                
                --l_resp_percent:=0;l_clear_percent:=0;l_reco_percent:=0;

	ELSIF l_road_name<>cIR.road_name THEN  --new road name got from above loop

                IF l_no_case_resp>0 THEN
                        l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
                        --l_resp_percent:=l_no_resp10/l_no_case_resp*100;                
                END IF;
                
                IF l_no_case_cleared>0 THEN
                        l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
                        --l_clear_percent:=l_no_cleared8/l_no_case_cleared*100;
                        --l_reco_percent:=l_no_recov18/l_no_case_cleared*100;                
                END IF;
                
                INSERT INTO STM_EMAS_2736(yyyymm,eway_name,no_veh_attend,no_veh_towed,
                                        no_case_resp,no_case_cleared,
                                        avg_resp_time,avg_clear_time,s_no)
                VALUES(p_mon,l_road_name,l_no_veh_attend,l_no_veh_towed,
                                        l_no_case_resp,l_no_case_cleared,
                                        l_avg_resp_time,l_avg_clear_time,getseqno(l_road_name,1));
                                        
		l_road_name:=cIR.road_name;

                --init all variables
                l_no_veh_attend:=0;
                l_no_veh_towed:=0;
                
                l_no_case_resp:=0;
                l_no_case_cleared:=0;
                
                --l_no_resp10:=0;l_no_cleared8:=0;l_no_recov18:=0;
                
                l_total_resp_time:=0;
                l_avg_resp_time:=0;
                
                l_total_clear_time:=0;
                l_avg_clear_time:=0;
                
                --l_resp_percent:=0;l_clear_percent:=0;l_reco_percent:=0;

	END IF;

	--No of vehicles attended
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		((cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6))  
			OR cIR.TYPE=0)
	AND		TOWING_TYPE IN (0,1) 
	--AND		arri_date>TO_DATE('1971','yyyy')
	-- uncommented below line as requested by lsp + ngbc on 8 Oct 04
	AND		depart_date>TO_DATE('1971','yyyy');  

	l_no_veh_attend:=l_no_veh_attend+l_count;

	--No of vehicles towed
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		((cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6))    
			OR cIR.TYPE=0)  
	AND		TOWING_TYPE=0;  
	--AND		arri_date>TO_DATE('1971','yyyy')
	--AND		depart_date>TO_DATE('1971','yyyy');

	l_no_veh_towed:=l_no_veh_towed+l_count;

	--respnse time (minimal notify_date or arri_date)
	l_arri_date:=NULL;
	l_depart_date:=NULL;
        l_resp_time:= NULL;
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time, 
                      NOTIFY_DATE,ARRI_DATE,DEPART_DATE    
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID
					AND		TOWING_TYPE IN (0,1)
					AND		((cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6))    
							OR cIR.TYPE=0)
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP

               flag:=TRUE;
                
                IF i = 0 THEN 
                    l_resp_time:=cRESP.resp_time;
                    l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
                    l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed
                    i := i+1;
                END IF;
                
                IF cRESP.DEPART_DATE>TO_DATE('1971','yyyy') THEN 
                    IF l_arri_date IS NULL THEN
                        l_arri_date:=cRESP.ARRI_DATE;
                    END IF;
    
                    IF l_depart_date IS NULL OR l_depart_date<cRESP.DEPART_DATE THEN  
                        l_depart_date:=cRESP.DEPART_DATE;
                    END IF;
                END IF;

--		l_resp_time:=cRESP.resp_time;
--		l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
--		l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed
--
--		IF cRESP.resp_time<=10 THEN
--			l_no_resp10:=l_no_resp10+1;
--		END IF;
--
--		EXIT;

	END LOOP;

	--select clear time (the earliest notify date
	--OR the earliest arrival DATE IF notify DATE IS the same
	--the maximum of depart date for each IR)

--	l_arri_date:=NULL;	l_depart_date:=NULL;
--
--	FOR cARRI IN (SELECT NOTIFY_DATE,ARRI_DATE,DEPART_DATE
--				FROM	HIST_TOW
--				WHERE	IR_ID=cIR.IR_ID
--				AND		notify_date>TO_DATE('1971','yyyy')
--				AND		ARRI_DATE>TO_DATE('1971','yyyy')
--				AND		DEPART_DATE>TO_DATE('1971','yyyy')
--				AND		TOWING_TYPE=0
--				AND		(cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6)
--						OR cIR.TYPE=0)
--				ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
--
--		IF l_arri_date IS NULL THEN
--		    l_arri_date:=cARRI.ARRI_DATE;
--		END IF;
--
--		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
--	    	l_depart_date:=cARRI.DEPART_DATE;
--		END IF;
--
--	END LOOP;

        l_clear_time:=NULL;
	IF l_arri_date IS NOT NULL AND  l_depart_date > TO_DATE('1971','yyyy')  THEN	--existing record in table hist_tow for this ir_id
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;
		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

--		IF l_clear_time<=8 THEN
--			l_no_cleared8:=l_no_cleared8+1;
--		END IF;
--
--		--No of cases recovered <=18 mins
--		IF l_resp_time+l_clear_time<=18 THEN
--			l_no_recov18:=l_no_recov18+1;
--		END IF;
	END IF;
           
        if (flag) then    
            INSERT INTO STM_EMAS_2736(yyyymm,eway_name, response, clearance, detail_flag) 
            VALUES(p_mon,l_road_name,l_resp_time,l_clear_time,'Y'); 
        end if;

END LOOP;

--insert into one record for last road data
IF l_road_name IS NOT NULL THEN
      IF l_no_case_resp>0 THEN
              l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
              --l_resp_percent:=l_no_resp10/l_no_case_resp*100;                
      END IF;
      
      IF l_no_case_cleared>0 THEN
              l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
              --l_clear_percent:=l_no_cleared8/l_no_case_cleared*100;
              --l_reco_percent:=l_no_recov18/l_no_case_cleared*100;                
      END IF;
      
      INSERT INTO STM_EMAS_2736(yyyymm,eway_name,no_veh_attend,no_veh_towed,
                              no_case_resp,no_case_cleared,
                              avg_resp_time,avg_clear_time,s_no)
      VALUES(p_mon,l_road_name,l_no_veh_attend,l_no_veh_towed,
                              l_no_case_resp,l_no_case_cleared,
                              l_avg_resp_time,l_avg_clear_time,getseqno(l_road_name,1));
END IF;

--insert a record for other ways except existed ways in table emas2731
FOR c IN (SELECT decode(eway_lab,'TUN','CTE',eway_lab) as eway_lab FROM EWAY_CONFIG WHERE eway_lab in ('CTE','KPE','MCE','TUN','FCT','WVT')) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2736       
	WHERE eway_name=c.eway_lab AND yyyymm=p_mon;

    IF l_count=0 THEN
        INSERT INTO STM_EMAS_2736(yyyymm,eway_name,no_veh_attend,no_veh_towed,
                                no_case_resp,no_case_cleared,
                                avg_resp_time,avg_clear_time,s_no)
        VALUES(p_mon,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab,1));
    END IF;

END LOOP;

COMMIT;


-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2736','SP:EMAS Overall Performance Report 6','PARAMETERS: Report Month: '||p_mon, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2736','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


END STM_EMAS27;

/
