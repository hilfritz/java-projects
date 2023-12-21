--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package Body STM_EMAS27_WEEKLY
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE BODY "DBO"."STM_EMAS27_WEEKLY" AS

--add OTC ir towing type for SP_STM_EMAS2726 and 2mas2727 on 2-sep-04

PROCEDURE SP_STM_EMAS27_WEEKLY IS

l_month	  		CHAR(6);
l_week			CHAR(6);

BEGIN

	--SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO l_month FROM dual;
	SELECT TO_CHAR(SYSDATE,'W') INTO l_week FROM dual;
		IF l_week = 1 THEN
		    l_week:=4;
		ELSIF l_week = 5 THEN
			  	 l_week := 3;
		ELSE		 	 
		    l_week:= l_week-1;
		END IF;
			   	  
		 
--	SP_STM_EMAS271(l_month); --consider to execute separately due TO taking longer TIME (more than half hour)
	SP_STM_EMAS2721_WEEKLY(l_week);
	SP_STM_EMAS2722_WEEKLY(l_week);
	SP_STM_EMAS2723_WEEKLY(l_week);
	SP_STM_EMAS2724_WEEKLY(l_week);
	
	SP_STM_EMAS2725_WEEKLY(l_week);
	SP_STM_EMAS2726_WEEKLY(l_week);
	SP_STM_EMAS2727_WEEKLY(l_week);
	
	SP_STM_EMAS2731_WEEKLY(l_week);
	SP_STM_EMAS2732_WEEKLY(l_week);
	SP_STM_EMAS2733_WEEKLY(l_week);
	SP_STM_EMAS2734_WEEKLY(l_week);
	SP_STM_EMAS2735_WEEKLY(l_week);
	SP_STM_EMAS2736_WEEKLY(l_week);

END SP_STM_EMAS27_WEEKLY;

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

FUNCTION GETSEQNO(p_eway_name IN VARCHAR2) RETURN NUMBER IS
BEGIN

IF p_eway_name='AYE' THEN
	RETURN 1;
ELSIF p_eway_name='CTE' THEN
	RETURN 2;
ELSIF p_eway_name='TUN' THEN
	RETURN 3;
ELSIF p_eway_name='ECP' THEN
	RETURN 4;
ELSIF p_eway_name='PIE' THEN
	RETURN 5;
ELSIF p_eway_name='BKE' THEN
	RETURN 6;
ELSIF p_eway_name='KJE' THEN
	RETURN 7;
ELSIF p_eway_name='SLE' THEN
	RETURN 8;
ELSIF p_eway_name='TPE' THEN
	RETURN 9;
ELSIF p_eway_name='KPE' THEN
	RETURN 10;	
END IF;

RETURN NULL;
END;
  
  
  
PROCEDURE Delete_Week_Data(p_week IN VARCHAR2,p_tablename IN VARCHAR2) IS

l_count NUMBER;
l_str	VARCHAR2(100);

BEGIN

	l_str:='select count(*) from '||p_tablename||' where week_no='||p_week;

	EXECUTE IMMEDIATE l_str INTO l_count;

	IF l_count>0 THEN
   	 	l_str:='delete from '||p_tablename||' where week_no='||p_week;
   		EXECUTE IMMEDIATE l_str;
	END IF;

END;
 

  
PROCEDURE Delete_Day_Data(p_day IN VARCHAR2,p_tablename IN VARCHAR2) IS

l_count NUMBER;
l_str	VARCHAR2(100);

BEGIN

	l_str:='select count(*) from '||p_tablename||' where yyyymmdd='||p_day;

	EXECUTE IMMEDIATE l_str INTO l_count;

	IF l_count>0 THEN
   	 	l_str:='delete from '||p_tablename||' where yyyymmdd='||p_day;
   		EXECUTE IMMEDIATE l_str;
	END IF;

END;  
  

PROCEDURE SP_STM_EMAS2721_WEEKLY(p_week IN VARCHAR2) IS

--Accident Statistic

l_start_date	 	DATE;
l_end_date 			DATE;

l_no_fatal			NUMBER;
l_no_injury			NUMBER;
l_no_minor			NUMBER;

l_road_name			VARCHAR2(3);
l_count				NUMBER;

BEGIN

--delete the data of this month from the table  
Delete_week_Data(p_week,'STM_EMAS_2721_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;
--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name:=NULL;


FOR c IN (SELECT a.road_name,b.fatal_no,b.serious_no,b.slight_no 
			FROM	HIST_IR a, HIST_IR_ACC b
  			WHERE	a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG)
			AND		a.ir_id=b.ir_id
			AND		a.start_time>=l_start_date
			AND		a.start_time<l_end_date
			ORDER BY a.road_name) LOOP

  IF l_road_name IS NOT NULL AND l_road_name<>c.road_name THEN
	INSERT INTO STM_EMAS_2721_WEEKLY(date_time,week_no,eway_name,no_fatal,no_injury,no_minor,s_no)
	VALUES(SYSDATE,p_week,l_road_name,l_no_fatal,l_no_injury,l_no_minor,getseqno(l_road_name));	
				
  END IF;
			
  IF NVL(l_road_name,' ')<>c.road_name THEN
		l_road_name:=c.road_name;
		l_no_fatal:=0;
		l_no_injury:=0;
		l_no_minor:=0;
  END IF;			
  
  
  IF c.fatal_no<>0 THEN
		l_no_fatal:=l_no_fatal+1;
  ELSIF (c.serious_no<>0 OR c.slight_no<>0) THEN
		l_no_injury:=l_no_injury+1;
  ELSE
		l_no_minor:=l_no_minor+1;
  END IF;
    
END LOOP;

--insert into last record
IF l_road_name IS NOT NULL THEN
	INSERT INTO STM_EMAS_2721_WEEKLY(date_time,week_no,eway_name,no_fatal,no_injury,no_minor,s_no)
	VALUES(SYSDATE,p_week,l_road_name,l_no_fatal,l_no_injury,l_no_minor,getseqno(l_road_name));	
END IF;

FOR c IN (SELECT eway_lab FROM EWAY_CONFIG) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2721_WEEKLY
	WHERE eway_name=c.eway_lab AND week_no=p_week;

    IF l_count=0 THEN						  
		INSERT INTO STM_EMAS_2721_WEEKLY(date_time,week_no,eway_name,no_fatal,no_injury,no_minor,s_no)
		VALUES(SYSDATE,p_week,c.eway_lab,0,0,0,getseqno(c.eway_lab));	
	END IF;

END LOOP;

--save all records
COMMIT;

END;


PROCEDURE SP_STM_EMAS2722_weekly(p_week IN VARCHAR2) IS
--Breakdown Statistic

l_start_date	 	DATE;
l_end_date 			DATE;

l_road_name			VARCHAR2(3);
l_count				NUMBER;

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2722_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;

--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

FOR c IN (SELECT road_name, COUNT(*) cnt 
			FROM	HIST_IR 
  			WHERE	road_name IN (SELECT eway_lab FROM EWAY_CONFIG)
			AND		start_time>=l_start_date
			AND		start_time<l_end_date 
			AND		TYPE IN (3,14)
			GROUP BY road_name) LOOP
			
	INSERT INTO STM_EMAS_2722_WEEKLY(date_time,week_no,eway_name,no_bd,s_no)
	VALUES(SYSDATE,p_week,c.road_name,c.cnt,getseqno(c.road_name));	
    
END LOOP;


FOR c IN (SELECT eway_lab FROM EWAY_CONFIG) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2722_WEEKLY
	WHERE eway_name=c.eway_lab AND week_no=p_week;

    IF l_count=0 THEN						  
		INSERT INTO STM_EMAS_2722_WEEKLY(date_time,week_no,eway_name,no_bd,s_no)
		VALUES(SYSDATE,p_week,c.eway_lab,0,getseqno(c.eway_lab));	
	END IF;

END LOOP;

--save all records
COMMIT;

END;

PROCEDURE SP_STM_EMAS2723_weekly(p_week IN VARCHAR2) IS 
--Miscellaneous statistic

l_start_date	 	DATE;
l_end_date 			DATE;

l_road_name			VARCHAR2(3);
l_count				NUMBER;

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2723_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;

--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

FOR c IN (SELECT  a.road_name,COUNT(DISTINCT a.ir_id) cnt 
			FROM	HIST_IR a,HIST_TOW b 
  			WHERE	a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG)
			AND		a.start_time>=l_start_date
			AND		a.start_time<l_end_date 
			AND		a.TYPE IN (1,5,9)
			AND		a.ir_id=b.ir_id	
			AND		b.towing_type IN (0,1)
			AND		b.notify_date>TO_DATE('1971','yyyy')
			AND		b.arri_date>TO_DATE('1971','yyyy')
			AND		b.depart_date>TO_DATE('1971','yyyy')
			GROUP BY road_name) LOOP
			
	INSERT INTO STM_EMAS_2723_WEEKLY(date_time,week_no,eway_name,no_mis,s_no)
	VALUES(SYSDATE,p_week,c.road_name,c.cnt,getseqno(c.road_name));	
    
END LOOP;

FOR c IN (SELECT eway_lab FROM EWAY_CONFIG) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2723_WEEKLY
	WHERE eway_name=c.eway_lab AND week_no=p_week;

    IF l_count=0 THEN						  
		INSERT INTO STM_EMAS_2723_WEEKLY(date_time,week_no,eway_name,no_mis,s_no)
		VALUES(SYSDATE,p_week,c.eway_lab,0,getseqno(c.eway_lab));	
	END IF;

END LOOP;

--save all records
COMMIT;

END;

PROCEDURE SP_STM_EMAS2724_weekly(p_week IN VARCHAR2) IS 
--Total Statistic

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2724_weekly');
			
INSERT INTO STM_EMAS_2724_WEEKLY(date_time,week_no,eway_name,no_total,s_no)
SELECT SYSDATE,p_week,STM_EMAS_2721_WEEKLY.eway_name,
STM_EMAS_2721_WEEKLY.no_fatal+STM_EMAS_2721_WEEKLY.no_injury+STM_EMAS_2721_WEEKLY.no_minor+STM_EMAS_2722_WEEKLY.no_bd+STM_EMAS_2723_WEEKLY.no_mis,
STM_EMAS_2721_WEEKLY.s_no
FROM	STM_EMAS_2721_WEEKLY,STM_EMAS_2722_WEEKLY,STM_EMAS_2723_WEEKLY
WHERE	STM_EMAS_2721_WEEKLY.week_no=p_week
AND		STM_EMAS_2722_WEEKLY.week_no=p_week
AND		STM_EMAS_2723_WEEKLY.week_no=p_week
AND		STM_EMAS_2721_WEEKLY.eway_name=STM_EMAS_2722_WEEKLY.eway_name
AND		STM_EMAS_2721_WEEKLY.eway_name=STM_EMAS_2723_WEEKLY.eway_name;

--save all records
COMMIT;

END;


PROCEDURE SP_STM_EMAS2725_weekly(p_week IN VARCHAR2) IS 

--SOS Statistic

l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;
l_percent			NUMBER;

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2725_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;

--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

FOR c IN (SELECT road_name, COUNT(*) cnt 
			FROM	HIST_IR 
			-- Commented by ChunHua as requested in CR55, only TUN and KPE is required
  		--	WHERE	road_name IN (SELECT eway_lab FROM EWAY_CONFIG)
			WHERE	road_name IN ('TUN', 'KPE')
			AND		start_time>=l_start_date
			AND		start_time<l_end_date 
			AND		TYPE IN (0,1,3,5,9,14)
			AND		source=0
			GROUP BY road_name) LOOP
 	BEGIN
		SELECT 	no_total 
		INTO 	l_count 
		FROM 	STM_EMAS_2724_WEEKLY
		WHERE 	week_no=p_week
		AND 	eway_name=c.road_name;
		EXCEPTION
		WHEN NO_DATA_FOUND THEN
		l_count:=0;
	END;

	IF l_count=0 THEN
		l_percent:=0;
	ELSE
		l_percent:=c.cnt/l_count*100;
	END IF;
							
	INSERT INTO STM_EMAS_2725_WEEKLY(date_time,week_no,eway_name,sos_case,sos_percent,s_no)
	VALUES(SYSDATE,p_week,c.road_name,c.cnt,l_percent,getseqno(c.road_name));	
    
END LOOP;


--FOR c IN (SELECT eway_lab FROM EWAY_CONFIG WHERE EWAY_LAB IN ('TUN', 'KPE')) LOOP
/*
FOR c IN	(SELECT eway_naME,COUNT(*) cnt FROM STM_EMAS_2725_WEEKLY
	WHERE week_no=p_week AND eway_name IN ('TUN', 'KPE') GROUP BY EWAY_NAME)  LOOP

    IF c.cnt=NULL THEN						  
		INSERT INTO STM_EMAS_2725_WEEKLY(date_Time,week_no,eway_name,sos_case,sos_percent,s_no)
		VALUES(SYSDATE,p_week,c.eway_NAME,0,0,getseqno(c.eway_NAME));	
	END IF;

END LOOP;
*/

--save all records
COMMIT;

END;

PROCEDURE SP_STM_EMAS2726_weekly(p_week IN VARCHAR2) IS 

l_start_date	 	DATE;
l_end_date 			DATE;

l_road_name			VARCHAR2(3);
l_count				NUMBER;

l_v0				NUMBER;
l_v1				NUMBER;
l_v2				NUMBER;
l_v3				NUMBER;
l_v4				NUMBER;
l_v5				NUMBER;

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2726_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;

--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name:=NULL;
	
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
FOR c IN (SELECT  a.road_name,b.towed_veh_cat,COUNT(*) cnt 
			FROM	HIST_IR a,HIST_TOW b 
  			WHERE	a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG)
			AND		a.start_time>=l_start_date
			AND		a.start_time<l_end_date 
			AND		a.TYPE IN (0,3,14)
			AND		a.ir_id=b.ir_id		  
			AND 	b.towed_veh_cat < 7
			AND	
			(
			 		   b.towing_type IN (0,1,2)
			AND		b.notify_date>TO_DATE('1971','RRRR')
			AND		b.arri_date>TO_DATE('1971','RRRR')
			AND		b.depart_date>TO_DATE('1971','RRRR')
			 OR
			   		   b.towing_type = 3	
			AND		b.notify_date>TO_DATE('1971','RRRR')
			)
			GROUP BY road_name,b.towed_veh_cat) LOOP
			
			
	IF l_road_name IS NULL THEN		
		l_road_name:=c.road_name;
		l_v0:=0;
		l_v1:=0;
		l_v2:=0;
		l_v3:=0;
		l_v4:=0;
		l_v5:=0;
		
	ELSIF l_road_name<>c.road_name THEN
	
--dbms_output.put_line(p_mon||l_road_name||l_v0||','||l_v1||','||l_v2||','||l_v3||','||l_v4||','||l_v5);
		
		INSERT INTO STM_EMAS_2726_WEEKLY(date_time,week_no,eway_name,v0,v1,v2,v3,v4,v5,s_no)
		VALUES(SYSDATE,p_week,l_road_name,l_v0,l_v1,l_v2,l_v3,l_v4,l_v5,getseqno(l_road_name));	
	
		l_road_name:=c.road_name;  
	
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

	INSERT INTO STM_EMAS_2726_WEEKLY(date_time,week_no,eway_name,v0,v1,v2,v3,v4,v5,s_no)
	VALUES(SYSDATE,p_week,l_road_name,l_v0,l_v1,l_v2,l_v3,l_v4,l_v5,getseqno(l_road_name));	

END IF;

FOR c IN (SELECT eway_lab FROM EWAY_CONFIG) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2726_WEEKLY
	WHERE eway_name=c.eway_lab AND week_no=p_week;

    IF l_count=0 THEN						  
		INSERT INTO STM_EMAS_2726_WEEKLY(date_time,week_no,eway_name,v0,v1,v2,v3,v4,v5,s_no)
		VALUES(SYSDATE,p_week,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab));	
	END IF;

END LOOP;

--save all records
COMMIT;

END;

PROCEDURE SP_STM_EMAS2727_weekly(p_week IN VARCHAR2) IS 
l_start_date	 	DATE;
l_end_date 			DATE;

l_road_name			VARCHAR2(3);
l_count				NUMBER;

l_me				NUMBER;
l_ft				NUMBER;
l_np				NUMBER;
l_acc				NUMBER;
l_unattend			NUMBER;
l_oth				NUMBER;

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2727_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;

--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name:=NULL;

/*--for Breakdown of M&E Fault,Flat Tyre, Out of Fuel, others case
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
FOR c IN (SELECT  a.road_name,c.breakdown_type,COUNT(*) cnt 
			FROM	HIST_IR a,HIST_TOW b, HIST_IR_BREAKDOWN c 
  			WHERE	a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG)
			AND		a.start_time>=l_start_date
			AND		a.start_time<l_end_date 
			AND		a.TYPE =3
			AND		a.ir_id=b.ir_id		
			AND		a.ir_id=c.ir_id  
			AND 	b.towed_veh_cat < 7
			AND		c.breakdown_type IN (0,1,2,3)
			AND	
			(			
						b.towing_type IN (0,1,2)
			AND		b.notify_date>TO_DATE('1971','RRRR')
			AND		b.arri_date>TO_DATE('1971','RRRR')
			AND		b.depart_date>TO_DATE('1971','RRRR')
			 OR 
			 		   b.towing_type = 3	
 			AND		b.notify_date>TO_DATE('1971','RRRR')
			)
			GROUP BY road_name,c.breakdown_type) LOOP
			
			
			
	IF l_road_name IS NULL THEN		
	   l_road_name:=c.road_name;
		l_me:=0;
		l_ft:=0;
		l_np:=0;
		l_acc:=0;
		l_unattend:=0;
		l_oth:=0;
	ELSIF l_road_name<>c.road_name THEN
					
		INSERT INTO STM_EMAS_2727_WEEKLY(date_time,week_no,eway_name,me,ft,np,acc,unattend,oth,s_no)
		VALUES(SYSDATE,p_week,l_road_name,l_me,l_ft,l_np,l_acc,l_unattend,l_oth,getseqno(l_road_name));	

	    l_road_name:=c.road_name;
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

   INSERT INTO STM_EMAS_2727_WEEKLY(date_time,week_no,eway_name,me,ft,np,acc,unattend,oth,s_no)
   VALUES(SYSDATE,p_week,l_road_name,l_me,l_ft,l_np,l_acc,l_unattend,l_oth,getseqno(l_road_name));	

END IF;
   
--insert a record for other ways exception for already existed ways
FOR c IN (SELECT eway_lab FROM EWAY_CONFIG) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2727_WEEKLY
	WHERE eway_name=c.eway_lab AND week_no=p_week;

    IF l_count=0 THEN						  
		INSERT INTO STM_EMAS_2727_WEEKLY(date_time,week_no,eway_name,me,ft,np,acc,unattend,oth,s_no)
		VALUES(SYSDATE,p_week,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab));	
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
FOR c IN (SELECT  a.road_name,a.TYPE,COUNT(*) cnt 
			FROM	HIST_IR a,HIST_TOW b 
  			WHERE	a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG)
			AND		a.start_time>=l_start_date
			AND		a.start_time<l_end_date 
			AND		a.TYPE IN (0,14)
			AND		a.ir_id=b.ir_id		  
			AND 	b.towed_veh_cat < 7
			AND
			(
			 		   b.towing_type IN (0,1,2)
			AND		b.notify_date>TO_DATE('1971','RRRR')
			AND		b.arri_date>TO_DATE('1971','RRRR')
			AND		b.depart_date>TO_DATE('1971','RRRR')
			OR
			  		   b.towing_type = 3	
	 		AND		b.notify_date>TO_DATE('1971','RRRR')
			)
			GROUP BY road_name,a.TYPE) LOOP
		
			

	IF c.TYPE=0 THEN --accident
		UPDATE 	STM_EMAS_2727_WEEKLY
		SET 	acc=c.cnt+acc
		WHERE	week_no=p_week
		AND		eway_name=c.road_name;
	ELSIF c.TYPE=14 THEN --unattended
		UPDATE 	STM_EMAS_2727_WEEKLY
		SET 	unattend=c.cnt+unattend
		WHERE	week_no=p_week
		AND		eway_name=c.road_name;
	END IF;
    
END LOOP;

--save all records
COMMIT;

END;



PROCEDURE SP_STM_EMAS2731_weekly(p_week IN VARCHAR2) IS 

l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

l_no_resp15			NUMBER;
l_no_cleared12		NUMBER;
l_no_recov27		NUMBER;

l_resp_time			NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

l_resp_percent		NUMBER;
l_clear_percent		NUMBER;
l_reco_percent		NUMBER;

l_road_name			VARCHAR2(3);

L_arri_date			DATE;
l_depart_date		DATE;

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2731_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;

--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name :=NULL;

FOR cIR IN (SELECT  	a.road_name,a.ir_id
			FROM		HIST_IR a
  			WHERE		a.road_name IN (SELECT	eway_lab FROM	EWAY_CONFIG
										WHERE	loc_type=0)
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date 
			AND			a.TYPE IN (0,3,14)
			ORDER BY	a.road_name) LOOP
	
	IF l_road_name IS NULL THEN

		l_road_name:=cIR.road_name;

	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;
		
		l_no_case_resp:=0;
		l_no_case_cleared:=0;
		
		l_no_resp15:=0;
		l_no_cleared12:=0;
		l_no_recov27:=0;

		l_total_resp_time:=0;			
		l_avg_resp_time:=0;	  
		
		l_total_clear_time:=0;
		l_avg_clear_time:=0;
		
		l_resp_percent:=0;
		l_clear_percent:=0;
		l_reco_percent:=0;

	ELSIF l_road_name<>cIR.road_name THEN  --new road name got from above loop 
		
	   	IF l_no_case_resp>0 THEN
			l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
			l_resp_percent:=l_no_resp15/l_no_case_resp*100;
		END IF;
				
		IF l_no_case_cleared>0 THEN
			l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
	   		l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
	   	    l_reco_percent:=l_no_recov27/l_no_case_cleared*100;													 
		END IF;
		
		INSERT INTO STM_EMAS_2731_WEEKLY(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,no_resp15,no_cleared12,
					no_recov27,avg_resp_time,avg_clear_time,resp_percent,
					clear_percent,reco_percent)
		VALUES(SYSDATE,p_week,l_road_name,getseqno(l_road_name),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,l_no_resp15,l_no_cleared12,
					l_no_recov27,l_avg_resp_time,l_avg_clear_time,l_resp_percent,
					l_clear_percent,l_reco_percent);
		
		l_road_name:=cIR.road_name;
			
	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;
		
		l_no_case_resp:=0;
		l_no_case_cleared:=0;
		
		l_no_resp15:=0;
		l_no_cleared12:=0;
		l_no_recov27:=0;
		
		l_total_resp_time:=0;			
		l_avg_resp_time:=0;	  
		
		l_total_clear_time:=0;
		l_avg_clear_time:=0;
		
		l_resp_percent:=0;
		l_clear_percent:=0;
		l_reco_percent:=0;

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
	
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID 
					AND		TOWING_TYPE IN (0,1)
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP

		l_resp_time:=cRESP.resp_time;			
		l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
		l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed 
		
		IF cRESP.resp_time<=15 THEN
			l_no_resp15:=l_no_resp15+1;
		END IF;
			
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
	
		IF l_arri_date IS NULL THEN
		    l_arri_date:=cARRI.ARRI_DATE;
		END IF;
				
		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
	    	l_depart_date:=cARRI.DEPART_DATE;
		END IF;

	END LOOP;

	IF l_arri_date IS NOT NULL THEN	--existing record in table hist_tow for this ir_id
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;
		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

		IF l_clear_time<=12 THEN
			l_no_cleared12:=l_no_cleared12+1;
		END IF;
	
		--No of cases recovered <=27 mins
		IF l_resp_time+l_clear_time<=27 THEN
			l_no_recov27:=l_no_recov27+1;
		END IF;

	END IF;

END LOOP;

--insert into one record for last road data 
IF l_road_name IS NOT NULL THEN

   	IF l_no_case_resp>0 THEN
		l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
		l_resp_percent:=l_no_resp15/l_no_case_resp*100;
	END IF;
			
	IF l_no_case_cleared>0 THEN
		l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
   		l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
   	    l_reco_percent:=l_no_recov27/l_no_case_cleared*100;													 
	END IF;
	
		
	INSERT INTO STM_EMAS_2731_WEEKLY(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,no_resp15,no_cleared12,
					no_recov27,avg_resp_time,avg_clear_time,resp_percent,
					clear_percent,reco_percent)
	VALUES(SYSDATE,p_week,l_road_name,getseqno(l_road_name),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,l_no_resp15,l_no_cleared12,
					l_no_recov27,l_avg_resp_time,l_avg_clear_time,l_resp_percent,
					l_clear_percent,l_reco_percent);
	
END IF;

--insert a record for other ways except existed ways in table STM_EMAS_2731
FOR c IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=0) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2731_WEEKLY
	WHERE eway_name=c.eway_lab AND week_no=p_week;

    IF l_count=0 THEN						  
		INSERT INTO STM_EMAS_2731_WEEKLY(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,no_resp15,no_cleared12,
					no_recov27,avg_resp_time,avg_clear_time,resp_percent,
					clear_percent,reco_percent)
		VALUES(SYSDATE,p_week,c.eway_lab,getseqno(c.eway_lab),0,0,0,0,0,0,0,0,0,0,0,0);
	END IF;

END LOOP;


COMMIT;

END;

PROCEDURE SP_STM_EMAS2732_weekly(p_week IN VARCHAR2) IS 
l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

l_no_resp15			NUMBER;
l_no_cleared12		NUMBER;
l_no_recov27		NUMBER;

l_resp_time			NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

l_resp_percent		NUMBER;
l_clear_percent		NUMBER;
l_reco_percent		NUMBER;

l_road_name			VARCHAR2(3);

L_arri_date			DATE;
l_depart_date		DATE;

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2732_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;

--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name :=NULL;

FOR cIR IN (SELECT  	a.road_name,a.ir_id
			FROM		HIST_IR a
  			WHERE		a.road_name IN (SELECT	eway_lab FROM	EWAY_CONFIG
										WHERE	loc_type=0)
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date 
			AND			a.TYPE IN (3,14)
			ORDER BY	a.road_name) LOOP
	
	IF l_road_name IS NULL THEN

		l_road_name:=cIR.road_name;

	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;
		
		l_no_case_resp:=0;
		l_no_case_cleared:=0;
		
		l_no_resp15:=0;
		l_no_cleared12:=0;
		l_no_recov27:=0;

		l_total_resp_time:=0;			
		l_avg_resp_time:=0;	  
		
		l_total_clear_time:=0;
		l_avg_clear_time:=0;
		
		l_resp_percent:=0;
		l_clear_percent:=0;
		l_reco_percent:=0;

	ELSIF l_road_name<>cIR.road_name THEN  --new road name got from above loop 
		
	   	IF l_no_case_resp>0 THEN
			l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
			l_resp_percent:=l_no_resp15/l_no_case_resp*100;
		END IF;
			
		IF l_no_case_cleared>0 THEN
			l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
	   		l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
	   	    l_reco_percent:=l_no_recov27/l_no_case_cleared*100;													 
		END IF;
		
		INSERT INTO STM_EMAS_2732_WEEKLY(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,no_resp15,no_cleared12,
					no_recov27,avg_resp_time,avg_clear_time,resp_percent,
					clear_percent,reco_percent)
		VALUES(SYSDATE,p_week,l_road_name,getseqno(l_road_name),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,l_no_resp15,l_no_cleared12,
					l_no_recov27,l_avg_resp_time,l_avg_clear_time,l_resp_percent,
					l_clear_percent,l_reco_percent);
		
		l_road_name:=cIR.road_name;
			
	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;
		
		l_no_case_resp:=0;
		l_no_case_cleared:=0;
		
		l_no_resp15:=0;
		l_no_cleared12:=0;
		l_no_recov27:=0;
		
		l_total_resp_time:=0;			
		l_avg_resp_time:=0;	  
		
		l_total_clear_time:=0;
		l_avg_clear_time:=0;
		
		l_resp_percent:=0;
		l_clear_percent:=0;
		l_reco_percent:=0;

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
	
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID 
					AND		TOWING_TYPE IN (0,1)
					AND		towed_veh_cat IN (1,2,3,4)
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP

		l_resp_time:=cRESP.resp_time;			
		l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
		l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed 
		
		IF cRESP.resp_time<=15 THEN
			l_no_resp15:=l_no_resp15+1;
		END IF;
			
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
				AND		TOWING_TYPE=0
				AND		towed_veh_cat IN (1,2,3,4)
				ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	
		IF l_arri_date IS NULL THEN
		    l_arri_date:=cARRI.ARRI_DATE;
		END IF;
				
		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
	    	l_depart_date:=cARRI.DEPART_DATE;
		END IF;

	END LOOP;

	IF l_arri_date IS NOT NULL THEN	--existing record in table hist_tow for this ir_id
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;
		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

		IF l_clear_time<=12 THEN
			l_no_cleared12:=l_no_cleared12+1;
		END IF;
	
		--No of cases recovered <=27 mins
		IF l_resp_time+l_clear_time<=27 THEN
			l_no_recov27:=l_no_recov27+1;
		END IF;

	END IF;

END LOOP;

--insert into one record for last road data 
IF l_road_name IS NOT NULL THEN

   	IF l_no_case_resp>0 THEN
		l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
		l_resp_percent:=l_no_resp15/l_no_case_resp*100;
	END IF;
		
	IF l_no_case_cleared>0 THEN
		l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
   		l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
   	    l_reco_percent:=l_no_recov27/l_no_case_cleared*100;													 
	END IF;
			
	INSERT INTO STM_EMAS_2732_WEEKLY(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,no_resp15,no_cleared12,
					no_recov27,avg_resp_time,avg_clear_time,resp_percent,
					clear_percent,reco_percent)
	VALUES(SYSDATE,p_week,l_road_name,getseqno(l_road_name),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,l_no_resp15,l_no_cleared12,
					l_no_recov27,l_avg_resp_time,l_avg_clear_time,l_resp_percent,
					l_clear_percent,l_reco_percent);
	
END IF;

--insert a record for other ways except existed ways in table STM_EMAS_2731
FOR c IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=0) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2732_WEEKLY
	WHERE eway_name=c.eway_lab AND week_no=p_week;

    IF l_count=0 THEN						  
		INSERT INTO STM_EMAS_2732_WEEKLY(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,no_resp15,no_cleared12,
					no_recov27,avg_resp_time,avg_clear_time,resp_percent,
					clear_percent,reco_percent)
		VALUES(SYSDATE,p_week,c.eway_lab,getseqno(c.eway_lab),0,0,0,0,0,0,0,0,0,0,0,0);
	END IF;

END LOOP;


COMMIT;

END;

PROCEDURE SP_STM_EMAS2733_weekly(p_week IN VARCHAR2) IS 
l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

l_no_resp15			NUMBER;
l_no_cleared12		NUMBER;
l_no_recov27		NUMBER;

l_resp_time			NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

l_resp_percent		NUMBER;
l_clear_percent		NUMBER;
l_reco_percent		NUMBER;

l_road_name			VARCHAR2(3);

L_arri_date			DATE;
l_depart_date		DATE;

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2733_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;

--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

l_road_name :=NULL;

FOR cIR IN (SELECT  	a.road_name,a.TYPE,a.ir_id
			FROM		HIST_IR a
  			WHERE		a.road_name IN (SELECT	eway_lab FROM	EWAY_CONFIG
										WHERE	loc_type=0)
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date 
			AND			a.TYPE IN (0,3,14)
			ORDER BY	a.road_name) LOOP
	
	IF l_road_name IS NULL THEN

		l_road_name:=cIR.road_name;

	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;
		
		l_no_case_resp:=0;
		l_no_case_cleared:=0;
		
		l_no_resp15:=0;
		l_no_cleared12:=0;
		l_no_recov27:=0;

		l_total_resp_time:=0;			
		l_avg_resp_time:=0;	  
		
		l_total_clear_time:=0;
		l_avg_clear_time:=0;
		
		l_resp_percent:=0;
		l_clear_percent:=0;
		l_reco_percent:=0;

	ELSIF l_road_name<>cIR.road_name THEN  --new road name got from above loop 
		
		IF l_no_case_resp>0 THEN
			l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
			l_resp_percent:=l_no_resp15/l_no_case_resp*100;
		END IF;
		
		IF l_no_case_cleared>0 THEN
			l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
	   		l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
	   	    l_reco_percent:=l_no_recov27/l_no_case_cleared*100;													 
		END IF;
		
		INSERT INTO STM_EMAS_2733_WEEKLY(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,no_resp15,no_cleared12,
					no_recov27,avg_resp_time,avg_clear_time,resp_percent,
					clear_percent,reco_percent)
		VALUES(SYSDATE,p_week,l_road_name,getseqno(l_road_name),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,l_no_resp15,l_no_cleared12,
					l_no_recov27,l_avg_resp_time,l_avg_clear_time,l_resp_percent,
					l_clear_percent,l_reco_percent);
		
		l_road_name:=cIR.road_name;
			
	  	--init all variables
		l_no_veh_attend:=0;
		l_no_veh_towed:=0;
		
		l_no_case_resp:=0;
		l_no_case_cleared:=0;
		
		l_no_resp15:=0;
		l_no_cleared12:=0;
		l_no_recov27:=0;
		
		l_total_resp_time:=0;			
		l_avg_resp_time:=0;	  
		
		l_total_clear_time:=0;
		l_avg_clear_time:=0;
		
		l_resp_percent:=0;
		l_clear_percent:=0;
		l_reco_percent:=0;

	END IF;
	
	--No of vehicles attended
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		(cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6)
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
	AND		(cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6)
			OR cIR.TYPE=0)		  	
	AND		TOWING_TYPE=0;
	--AND		arri_date>TO_DATE('1971','yyyy')
	--AND		depart_date>TO_DATE('1971','yyyy');
	
	l_no_veh_towed:=l_no_veh_towed+l_count;
	
	--respnse time (minimal notify_date or arri_date)
	
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID 
					AND		TOWING_TYPE IN (0,1)
					AND		(cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6)
							OR cIR.TYPE=0)		  	
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP

		l_resp_time:=cRESP.resp_time;			
		l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
		l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed 
		
		IF cRESP.resp_time<=15 THEN
			l_no_resp15:=l_no_resp15+1;
		END IF;
			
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
				AND		TOWING_TYPE=0
				AND		(cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6)
						OR cIR.TYPE=0)		  	
				ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	
		IF l_arri_date IS NULL THEN
		    l_arri_date:=cARRI.ARRI_DATE;
		END IF;
				
		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
	    	l_depart_date:=cARRI.DEPART_DATE;
		END IF;

	END LOOP;

	IF l_arri_date IS NOT NULL THEN	--existing record in table hist_tow for this ir_id
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;
		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

		IF l_clear_time<=12 THEN
			l_no_cleared12:=l_no_cleared12+1;
		END IF;
	
		--No of cases recovered <=27 mins
		IF l_resp_time+l_clear_time<=27 THEN
			l_no_recov27:=l_no_recov27+1;
		END IF;

	END IF;
	

END LOOP;

--insert into one record for last road data 
IF l_road_name IS NOT NULL THEN

	IF l_no_case_resp>0 THEN
		l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
		l_resp_percent:=l_no_resp15/l_no_case_resp*100;
	END IF;
		
	IF l_no_case_cleared>0 THEN
		l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
   		l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
   	    l_reco_percent:=l_no_recov27/l_no_case_cleared*100;													 
	END IF;

		
	INSERT INTO STM_EMAS_2733_WEEKLY(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,no_resp15,no_cleared12,
					no_recov27,avg_resp_time,avg_clear_time,resp_percent,
					clear_percent,reco_percent)
	VALUES(SYSDATE,p_week,l_road_name,getseqno(l_road_name),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,l_no_resp15,l_no_cleared12,
					l_no_recov27,l_avg_resp_time,l_avg_clear_time,l_resp_percent,
					l_clear_percent,l_reco_percent);
	
END IF;

--insert a record for other ways except existed ways in table STM_EMAS_2731
FOR c IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=0) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2733_WEEKLY
	WHERE eway_name=c.eway_lab AND week_no=p_week;

    IF l_count=0 THEN						  
		INSERT INTO STM_EMAS_2733_WEEKLY(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,no_resp15,no_cleared12,
					no_recov27,avg_resp_time,avg_clear_time,resp_percent,
					clear_percent,reco_percent)
		VALUES(SYSDATE,p_week,c.eway_lab,getseqno(c.eway_lab),0,0,0,0,0,0,0,0,0,0,0,0);
	END IF;

END LOOP;


COMMIT;

END;


PROCEDURE SP_STM_EMAS2734_weekly(p_week IN VARCHAR2) IS
l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

l_no_resp10			NUMBER;
l_no_cleared8		NUMBER;
l_no_recov18		NUMBER;

l_resp_time			NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

l_resp_percent		NUMBER;
l_clear_percent		NUMBER;
l_reco_percent		NUMBER;

L_arri_date			DATE;
l_depart_date		DATE;

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2734_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;

--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

--init all variables
l_no_veh_attend:=0;
l_no_veh_towed:=0;
		
l_no_case_resp:=0;
l_no_case_cleared:=0;
		
l_no_resp10:=0;
l_no_cleared8:=0;
l_no_recov18:=0;

l_total_resp_time:=0;			
l_avg_resp_time:=0;	  
		
l_total_clear_time:=0;
l_avg_clear_time:=0;
		
l_resp_percent:=0;
l_clear_percent:=0;
l_reco_percent:=0;

FOR cIR IN (SELECT  	a.ir_id
			FROM		HIST_IR a
  			WHERE		a.road_name='TUN'
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date 
			AND			a.TYPE IN (0,3,14)) LOOP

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
	
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID 
					AND		TOWING_TYPE IN (0,1)
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP

		l_resp_time:=cRESP.resp_time;			
		l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
		l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed 
		
		IF cRESP.resp_time<=10 THEN
			l_no_resp10:=l_no_resp10+1;
		END IF;
			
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
				AND		TOWING_TYPE=0
				ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	
		IF l_arri_date IS NULL THEN
		    l_arri_date:=cARRI.ARRI_DATE;
		END IF;
				
		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
	    	l_depart_date:=cARRI.DEPART_DATE;
		END IF;

	END LOOP;

	IF l_arri_date IS NOT NULL THEN	--existing record in table hist_tow for this ir_id
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;

		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

		IF l_clear_time<=8 THEN
			l_no_cleared8:=l_no_cleared8+1;
		END IF;
	
		--No of cases recovered <=27 mins
		IF l_resp_time+l_clear_time<=18 THEN
			l_no_recov18:=l_no_recov18+1;
		END IF;

	END IF;

END LOOP;

IF l_no_case_resp>0 THEN
	l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
    l_resp_percent:=l_no_resp10/l_no_case_resp*100;

END IF;
		
IF l_no_case_cleared>0 THEN
	l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
    l_clear_percent:=l_no_cleared8/l_no_case_cleared*100;
    l_reco_percent:=l_no_recov18/l_no_case_cleared*100;													 

END IF;

dbms_output.put_line(l_total_clear_time);
dbms_output.put_line(l_no_case_cleared);
		
INSERT INTO STM_EMAS_2734_WEEKLY(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
			no_case_resp,no_case_cleared,no_resp10,no_cleared8,
			no_recov18,avg_resp_time,avg_clear_time,resp_percent,
			clear_percent,reco_percent)
VALUES(SYSDATE,p_week,'TUN',l_no_veh_attend,l_no_veh_towed,
			l_no_case_resp,l_no_case_cleared,l_no_resp10,l_no_cleared8,
			l_no_recov18,l_avg_resp_time,l_avg_clear_time,l_resp_percent,
			l_clear_percent,l_reco_percent);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2735_weekly(p_week IN VARCHAR2) IS 
l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

l_no_resp10			NUMBER;
l_no_cleared8		NUMBER;
l_no_recov18		NUMBER;

l_resp_time			NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

l_resp_percent		NUMBER;
l_clear_percent		NUMBER;
l_reco_percent		NUMBER;

L_arri_date			DATE;
l_depart_date		DATE;

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2735_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;

--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

--init all variables
l_no_veh_attend:=0;
l_no_veh_towed:=0;
		
l_no_case_resp:=0;
l_no_case_cleared:=0;
		
l_no_resp10:=0;
l_no_cleared8:=0;
l_no_recov18:=0;

l_total_resp_time:=0;			
l_avg_resp_time:=0;	  
		
l_total_clear_time:=0;
l_avg_clear_time:=0;
		
l_resp_percent:=0;
l_clear_percent:=0;
l_reco_percent:=0;

FOR cIR IN (SELECT  	a.ir_id
			FROM		HIST_IR a
  			WHERE		a.road_name='TUN'
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date 
			AND			a.TYPE IN (3,14)) LOOP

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
	
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID 
					AND		TOWING_TYPE IN (0,1)
					AND		towed_veh_cat IN (1,2,3,4)
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP

		l_resp_time:=cRESP.resp_time;			
		l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
		l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed 
		
		IF cRESP.resp_time<=10 THEN
			l_no_resp10:=l_no_resp10+1;
		END IF;
			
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
				AND		TOWING_TYPE=0
				AND		towed_veh_cat IN (1,2,3,4)
				ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	
		IF l_arri_date IS NULL THEN
		    l_arri_date:=cARRI.ARRI_DATE;
		END IF;
				
		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
	    	l_depart_date:=cARRI.DEPART_DATE;
		END IF;

	END LOOP;

	IF l_arri_date IS NOT NULL THEN	--existing record in table hist_tow for this ir_id
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;
		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

		IF l_clear_time<=8 THEN
			l_no_cleared8:=l_no_cleared8+1;
		END IF;
	
		--No of cases recovered <=27 mins
		IF l_resp_time+l_clear_time<=18 THEN
			l_no_recov18:=l_no_recov18+1;
		END IF;

	END IF;

END LOOP;

IF l_no_case_resp>0 THEN
	l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
    l_resp_percent:=l_no_resp10/l_no_case_resp*100;

END IF;
		
IF l_no_case_cleared>0 THEN
	l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
    l_clear_percent:=l_no_cleared8/l_no_case_cleared*100;
    l_reco_percent:=l_no_recov18/l_no_case_cleared*100;													 

END IF;
		
INSERT INTO STM_EMAS_2735_WEEKLY(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
			no_case_resp,no_case_cleared,no_resp10,no_cleared8,
			no_recov18,avg_resp_time,avg_clear_time,resp_percent,
			clear_percent,reco_percent)
VALUES(SYSDATE,p_week,'TUN',l_no_veh_attend,l_no_veh_towed,
			l_no_case_resp,l_no_case_cleared,l_no_resp10,l_no_cleared8,
			l_no_recov18,l_avg_resp_time,l_avg_clear_time,l_resp_percent,
			l_clear_percent,l_reco_percent);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2736_weekly(p_week IN VARCHAR2) IS 
l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;

l_no_veh_attend		NUMBER;
l_no_veh_towed		NUMBER;

l_no_case_resp		NUMBER;
l_no_case_cleared	NUMBER;

l_no_resp10			NUMBER;
l_no_cleared8		NUMBER;
l_no_recov18		NUMBER;

l_resp_time			NUMBER;
l_total_resp_time	NUMBER;
l_avg_resp_time		NUMBER;

l_clear_time		NUMBER;
l_total_clear_time	NUMBER;
l_avg_clear_time	NUMBER;

l_resp_percent		NUMBER;
l_clear_percent		NUMBER;
l_reco_percent		NUMBER;

L_arri_date			DATE;
l_depart_date		DATE;

BEGIN

--delete the data of this month from the table  
Delete_Week_Data(p_week,'STM_EMAS_2736_weekly');

IF p_week = 1 THEN
	l_start_date:=TRUNC(SYSDATE, 'MM');
	l_end_date:=l_start_date+7;
ELSIF p_week =2 THEN
 	l_start_date:=TRUNC(SYSDATE, 'MM')+7;
	l_end_date:=l_start_date+14;
ELSIF p_week=3 THEN
		 	l_start_date:=TRUNC(SYSDATE, 'MM')+14;
			l_end_date:=l_start_date+21;
ELSE
  		    l_start_date:=TRUNC(ADD_MONTHS(SYSDATE,-1), 'MM')+21;
			l_end_date:= TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,-1)))+1;
END IF;

--l_start_date:=TO_DATE(p_week,'yyyymm');
--l_end_date:=ADD_MONTHS(l_start_date,1);

--init all variables
l_no_veh_attend:=0;
l_no_veh_towed:=0;
		
l_no_case_resp:=0;
l_no_case_cleared:=0;
		
l_no_resp10:=0;
l_no_cleared8:=0;
l_no_recov18:=0;

l_total_resp_time:=0;			
l_avg_resp_time:=0;	  
		
l_total_clear_time:=0;
l_avg_clear_time:=0;
		
l_resp_percent:=0;
l_clear_percent:=0;
l_reco_percent:=0;

FOR cIR IN (SELECT  	a.ir_id,a.TYPE
			FROM		HIST_IR a
  			WHERE		a.road_name='TUN'
			AND			a.start_time>=l_start_date
			AND			a.start_time<l_end_date 
			AND			a.TYPE IN (0,3,14)) LOOP

	--No of vehicles attended
	SELECT COUNT(*)
	INTO	l_count
  	FROM	HIST_TOW
	WHERE	IR_ID=cIR.IR_ID
	AND		(cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6)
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
	AND		(cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6)
			OR cIR.TYPE=0)		  	
	AND		TOWING_TYPE=0;
	--AND		arri_date>TO_DATE('1971','yyyy')
	--AND		depart_date>TO_DATE('1971','yyyy');
	
	l_no_veh_towed:=l_no_veh_towed+l_count;
	
	--respnse time (minimal notify_date or arri_date)
	
	FOR cRESP IN (SELECT ROUND((TRUNC(ARRI_DATE,'mi')-TRUNC(NOTIFY_DATE,'mi'))*1440) resp_time
			  	  	FROM	HIST_TOW
					WHERE	IR_ID=cIR.IR_ID 
					AND		TOWING_TYPE IN (0,1)
					AND		(cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6)
							OR cIR.TYPE=0)
					AND		notify_date>TO_DATE('1971','yyyy')
					AND		arri_date>TO_DATE('1971','yyyy')
					ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP

		l_resp_time:=cRESP.resp_time;			
		l_total_resp_time:=l_total_resp_time+cRESP.resp_time;
		l_no_case_resp:=l_no_case_resp+1; --No. of cases responsed 
		
		IF cRESP.resp_time<=10 THEN
			l_no_resp10:=l_no_resp10+1;
		END IF;
			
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
				AND		TOWING_TYPE=0
				AND		(cIR.TYPE IN (3,14) AND towed_veh_cat IN (5,6)
						OR cIR.TYPE=0)		  	
				ORDER BY NOTIFY_DATE,ARRI_DATE) LOOP
	
		IF l_arri_date IS NULL THEN
		    l_arri_date:=cARRI.ARRI_DATE;
		END IF;
				
		IF l_depart_date IS NULL OR l_depart_date<cARRI.DEPART_DATE THEN
	    	l_depart_date:=cARRI.DEPART_DATE;
		END IF;

	END LOOP;

	IF l_arri_date IS NOT NULL THEN	--existing record in table hist_tow for this ir_id
		l_clear_time:=ROUND((TRUNC(l_depart_date,'mi')-TRUNC(l_arri_date,'mi'))*1440);
		l_total_clear_time:=l_total_clear_time+l_clear_time;
		l_no_case_cleared:=l_no_case_cleared+1; --No. of cases cleared

		IF l_clear_time<=8 THEN
			l_no_cleared8:=l_no_cleared8+1;
		END IF;
	
		--No of cases recovered <=18 mins
		IF l_resp_time+l_clear_time<=18 THEN
			l_no_recov18:=l_no_recov18+1;
		END IF;

	END IF;

END LOOP;

IF l_no_case_resp>0 THEN
	l_avg_resp_time:=l_total_resp_time/l_no_case_resp;
    l_resp_percent:=l_no_resp10/l_no_case_resp*100;	   

END IF;
		
IF l_no_case_cleared>0 THEN
	l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
    l_clear_percent:=l_no_cleared8/l_no_case_cleared*100;
    l_reco_percent:=l_no_recov18/l_no_case_cleared*100;													 

END IF;
		
INSERT INTO STM_EMAS_2736_WEEKLY(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
			no_case_resp,no_case_cleared,no_resp10,no_cleared8,
			no_recov18,avg_resp_time,avg_clear_time,resp_percent,
			clear_percent,reco_percent)
VALUES(SYSDATE,p_week,'TUN',l_no_veh_attend,l_no_veh_towed,
			l_no_case_resp,l_no_case_cleared,l_no_resp10,l_no_cleared8,
			l_no_recov18,l_avg_resp_time,l_avg_clear_time,l_resp_percent,
			l_clear_percent,l_reco_percent);

COMMIT;

END;

  
END STM_EMAS27_WEEKLY;

/
