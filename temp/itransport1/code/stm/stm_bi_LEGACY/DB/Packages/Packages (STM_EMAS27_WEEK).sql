--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package Body STM_EMAS27_WEEK
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE BODY "DBO"."STM_EMAS27_WEEK" AS

--add OTC ir towing type for SP_STM_EMAS2726 and 2mas2727 on 2-sep-04

PROCEDURE SP_STM_EMAS27_WEEK(sdate in date, edate in date) IS 
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

--	SP_STM_EMAS271(l_month); --consider to execute separately due TO taking longer TIME (more than half hour)
	SP_STM_EMAS2721_WEEK(sdate, edate);
	SP_STM_EMAS2722_WEEK(sdate, edate);
	SP_STM_EMAS2723_WEEK(sdate, edate);
	SP_STM_EMAS2724_WEEK(sdate, edate);

	SP_STM_EMAS2725_WEEK(sdate, edate);
	SP_STM_EMAS2726_WEEK(sdate, edate);
	SP_STM_EMAS2727_WEEK(sdate, edate);

	SP_STM_EMAS2731_WEEK(sdate, edate);
	SP_STM_EMAS2732_WEEK(sdate, edate);
	SP_STM_EMAS2733_WEEK(sdate, edate);
	SP_STM_EMAS2734_WEEK(sdate, edate);
	SP_STM_EMAS2735_WEEK(sdate, edate);
	SP_STM_EMAS2736_WEEK(sdate, edate);
  
-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS27_WEEK','SP:EMAS Report Weekly Job','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS27_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END SP_STM_EMAS27_WEEK;


PROCEDURE SP_STM_EMAS27_WEEK_JOB IS

str_date DATE;
end_date DATE;

BEGIN

	str_date:=TO_DATE(TO_CHAR(SYSDATE,'YYYYMMDD HH24MISS'),'YYYYMMDD HH24MISS');
	end_date:=TO_DATE(TO_CHAR(SYSDATE+7,'YYYYMMDD HH24MISS'),'YYYYMMDD HH24MISS');

  SP_STM_EMAS27_WEEK(str_date,end_date);

END SP_STM_EMAS27_WEEK_JOB;


PROCEDURE SP_STM_EMAS27_WEEK1 IS

str_date DATE;
end_date DATE;

BEGIN

	str_date:=TO_DATE(TO_CHAR(SYSDATE,'YYYYMM')||'01 000000','YYYYMMDD HH24MISS');
	end_date:=TO_DATE(TO_CHAR(SYSDATE,'YYYYMM')||'08 000000','YYYYMMDD HH24MISS');

   	SP_STM_EMAS27_WEEK(str_date,end_date);

END SP_STM_EMAS27_WEEK1;


PROCEDURE SP_STM_EMAS27_WEEK2 IS

str_date DATE;
end_date DATE;

BEGIN

	str_date:=TO_DATE(TO_CHAR(SYSDATE,'YYYYMM')||'08 000000','YYYYMMDD HH24MISS');
	end_date:=TO_DATE(TO_CHAR(SYSDATE,'YYYYMM')||'15 000000','YYYYMMDD HH24MISS');

    SP_STM_EMAS27_WEEK(str_date,end_date);

END SP_STM_EMAS27_WEEK2;


PROCEDURE SP_STM_EMAS27_WEEK3 IS

str_date DATE;
end_date DATE;

BEGIN

	str_date:=TO_DATE(TO_CHAR(SYSDATE,'YYYYMM')||'15 000000','YYYYMMDD HH24MISS');
	end_date:=TO_DATE(TO_CHAR(SYSDATE,'YYYYMM')||'22 000000','YYYYMMDD HH24MISS');

   	SP_STM_EMAS27_WEEK(str_date,end_date);

END SP_STM_EMAS27_WEEK3;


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


PROCEDURE Delete_Week_Data(p_week in number, p_tablename IN VARCHAR2) IS

l_count NUMBER;
l_str	VARCHAR2(100);

BEGIN

	l_str:='select count(*) from '||p_tablename||' where week_no>='||p_week;

	EXECUTE IMMEDIATE l_str INTO l_count;

	IF l_count>0 THEN
   	 	l_str:='delete from '||p_tablename||' where week_no>='||p_week;
   		EXECUTE IMMEDIATE l_str;
	END IF;

END;



--PROCEDURE Delete_Day_Data(p_day IN VARCHAR2,p_tablename IN VARCHAR2) IS
--
--l_count NUMBER;
--l_str	VARCHAR2(100);
--
--BEGIN
--
--	l_str:='select count(*) from '||p_tablename||' where yyyymmdd='||p_day;
--
--	EXECUTE IMMEDIATE l_str INTO l_count;
--
--	IF l_count>0 THEN
--   	 	l_str:='delete from '||p_tablename||' where yyyymmdd='||p_day;
--   		EXECUTE IMMEDIATE l_str;
--	END IF;
--
--END;


PROCEDURE SP_STM_EMAS2721_WEEK(sdate in date, edate in date) IS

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
p_week				number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2721_weekly';  
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2721_weekly');
END IF;
COMMIT;

l_start_date:=sdate;
l_end_date:=edate+1;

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
  			WHERE a.ir_id = b.ir_id AND a.ir_id = t.ir_id(+)      	--AND a.loc_type in (0,1) 
                        AND a.type = 0    
                        AND a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1))    
			AND		a.start_time>=l_start_date 
			AND		a.start_time<l_end_date 
			ORDER BY a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) ) LOOP 
                                             
  IF l_road_name IS NOT NULL AND (l_road_name<>c.road_name or l_loc_type <> c.loc_type) THEN 
	INSERT INTO STM_EMAS_2721_WEEKLY(date_time,week_no,eway_name,no_fatal,no_injury,no_minor,s_no,no_fatal_assist,no_injury_assist,no_minor_assist,
        no_fatal_moveoff,no_injury_moveoff,no_minor_moveoff,loc_type,no_fatal_assist_moveoff,no_injury_assist_moveoff,no_minor_assist_moveoff)
	VALUES(sdate,p_week,l_road_name,l_no_fatal,l_no_injury,l_no_minor,getseqno(l_road_name,l_loc_type),l_no_fatal_assist,l_no_injury_assist,l_no_minor_assist,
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
	INSERT INTO STM_EMAS_2721_WEEKLY(date_time,week_no,eway_name,no_fatal,no_injury,no_minor,s_no,no_fatal_assist,no_injury_assist,no_minor_assist,
        no_fatal_moveoff,no_injury_moveoff,no_minor_moveoff,loc_type,no_fatal_assist_moveoff,no_injury_assist_moveoff,no_minor_assist_moveoff)
	VALUES(sdate,p_week,l_road_name,l_no_fatal,l_no_injury,l_no_minor,getseqno(l_road_name,l_loc_type),l_no_fatal_assist,l_no_injury_assist,l_no_minor_assist,
        l_no_fatal_moveoff,l_no_injury_moveoff,l_no_minor_moveoff,l_loc_type,l_no_fatal_assist_moveoff,l_no_injury_assist_moveoff,l_no_minor_assist_moveoff);
END IF;

FOR c IN (SELECT eway_lab, loc_type FROM EWAY_CONFIG where loc_type in (0,1) union select 'MCE' as eway_lab, 0 as loc_type from dual union select 'KPE' as eway_lab, 1 as loc_type from dual ) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2721_WEEKLY 
	WHERE eway_name=c.eway_lab AND loc_type = c.loc_type AND date_time=sdate; 

    IF l_count=0 THEN
        INSERT INTO STM_EMAS_2721_WEEKLY(date_time,week_no,eway_name,no_fatal,no_injury,no_minor,s_no,no_fatal_assist,no_injury_assist,no_minor_assist,
        no_fatal_moveoff,no_injury_moveoff,no_minor_moveoff,loc_type,no_fatal_assist_moveoff,no_injury_assist_moveoff,no_minor_assist_moveoff)
        VALUES(sdate,p_week,c.eway_lab,0,0,0,getseqno(c.eway_lab,c.loc_type),0,0,0,0,0,0,c.loc_type,0,0,0); 
    END IF;

END LOOP;

--save all records
COMMIT;


-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2721_WEEK','SP:EMAS Report Weekly 1','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2721_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2722_week(sdate in date, edate in date) IS
--Breakdown Statistic

l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;
p_week				number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;


p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2722_weekly'; 
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2722_weekly');
END IF;
COMMIT;

l_start_date:=sdate;
l_end_date:=edate+1;

FOR c IN (SELECT a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) as loc_type, 
COUNT(*) as cnt, sum(nvl(b.assist,0)) as cnt_assist, 
                        sum(nvl(b.moveoff,0)) as cnt_moveoff, sum(nvl(b.assist_moveoff,0)) as cnt_assist_moveoff                       
			FROM	HIST_IR a, 
                        (select ir_id, max(case when towing_type = 1 then 1 else 0 end) as assist, 
                        Max(case when towing_type = 3 then 1 else 0 end) as moveoff, 
                        max(case when towing_type = 1 or towing_type = 3 then 1 else 0 end) as assist_moveoff      
                        from HIST_TOW  --where  --towing_type in (1,3)   --notify_date>TO_DATE('1971','yyyy') --AND arri_date>TO_DATE('1971','yyyy')  --AND depart_date>TO_DATE('1971','yyyy')  
                        group by ir_id ) b       
  			WHERE	a.ir_id = b.ir_id(+)  --AND a.loc_type in (0,1)   
                        AND a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1)) 
			AND		a.start_time>=l_start_date 
			AND		a.start_time<l_end_date 
			AND		a.TYPE IN (3,14)      
			GROUP BY a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) ) LOOP  

	INSERT INTO STM_EMAS_2722_WEEKLY(date_time,week_no,eway_name,no_bd,s_no,no_bd_assist,no_bd_moveoff,loc_type,no_bd_assist_moveoff)
	VALUES(sdate,p_week,c.road_name,c.cnt,getseqno(c.road_name,c.loc_type),c.cnt_assist,c.cnt_moveoff,c.loc_type,c.cnt_assist_moveoff);

END LOOP;


FOR c IN (SELECT eway_lab, loc_type FROM EWAY_CONFIG where loc_type in (0,1) union select 'MCE' as eway_lab, 0 as loc_type from dual union select 'KPE' as eway_lab, 1 as loc_type from dual) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2722_WEEKLY
	WHERE eway_name=c.eway_lab AND loc_type = c.loc_type AND date_time=sdate;

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2722_WEEKLY(date_time,week_no,eway_name,no_bd,s_no,no_bd_assist,no_bd_moveoff,loc_type,no_bd_assist_moveoff)
		VALUES(sdate,p_week,c.eway_lab,0,getseqno(c.eway_lab,c.loc_type),0,0,c.loc_type,0);
	END IF;

END LOOP;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2722_WEEK','SP:EMAS Report Weekly 2','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2722_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;

PROCEDURE SP_STM_EMAS2723_week(sdate in date, edate in date) IS

--Miscellaneous statistic

l_start_date	 	DATE;
l_end_date 			DATE;

l_road_name			VARCHAR2(3);
l_count				NUMBER;
p_week				number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2723_weekly';  
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2723_weekly');
END IF;
COMMIT;

l_start_date:=sdate;
l_end_date:=edate+1;

FOR c IN (SELECT  a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) as loc_type, 
count(*) cnt    --COUNT(DISTINCT a.ir_id) cnt
			FROM	HIST_IR a , HIST_TOW b
  			WHERE	a.ir_id=b.ir_id  AND  --a.loc_type in (0,1) AND  
                        a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1)) 
			AND		a.start_time>=l_start_date 
			AND		a.start_time<l_end_date 
			AND		a.TYPE IN (1,5,9) 		
			AND		b.towing_type IN (0,1) 
			AND		b.notify_date>TO_DATE('1971','yyyy') 
			AND		b.arri_date>TO_DATE('1971','yyyy') 
			AND		b.depart_date>TO_DATE('1971','yyyy') 
			GROUP BY a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) ) LOOP 

	INSERT INTO STM_EMAS_2723_WEEKLY(date_time,week_no,eway_name,no_mis,s_no,loc_type)
	VALUES(sdate,p_week,c.road_name,c.cnt,getseqno(c.road_name,c.loc_type),c.loc_type);

END LOOP;

FOR c IN (SELECT eway_lab, loc_type FROM EWAY_CONFIG where loc_type in (0,1) union select 'MCE' as eway_lab, 0 as loc_type from dual union select 'KPE' as eway_lab, 1 as loc_type from dual) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2723_WEEKLY
	WHERE eway_name=c.eway_lab and loc_type = c.loc_type AND date_time=sdate;

        IF l_count=0 THEN
		INSERT INTO STM_EMAS_2723_WEEKLY(date_time,week_no,eway_name,no_mis,s_no,loc_type)
		VALUES(sdate,p_week,c.eway_lab,0,getseqno(c.eway_lab,c.loc_type),c.loc_type);
	END IF;

END LOOP;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2723_WEEK','SP:EMAS Report Weekly 3','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2723_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;

PROCEDURE SP_STM_EMAS2724_week(sdate in date, edate in date) IS
--Total Statistic
p_week	 number;
err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;
BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);
--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2724_weekly'; 
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2724_weekly');
END IF;
COMMIT; 

INSERT INTO STM_EMAS_2724_WEEKLY(date_time,week_no,eway_name,no_total,s_no,loc_type)   
SELECT sdate,p_week,STM_EMAS_2721_WEEKLY.eway_name,
STM_EMAS_2721_WEEKLY.no_fatal+STM_EMAS_2721_WEEKLY.no_injury+STM_EMAS_2721_WEEKLY.no_minor+STM_EMAS_2722_WEEKLY.no_bd+STM_EMAS_2723_WEEKLY.no_mis,
STM_EMAS_2721_WEEKLY.s_no, STM_EMAS_2721_WEEKLY.loc_type   
FROM	STM_EMAS_2721_WEEKLY,STM_EMAS_2722_WEEKLY,STM_EMAS_2723_WEEKLY     
WHERE	STM_EMAS_2721_WEEKLY.DATE_TIME=sdate   
AND		STM_EMAS_2722_WEEKLY.DATE_TIME=sdate  
AND		STM_EMAS_2723_WEEKLY.DATE_TIME=sdate   
AND		STM_EMAS_2721_WEEKLY.eway_name=STM_EMAS_2722_WEEKLY.eway_name AND STM_EMAS_2721_WEEKLY.LOC_TYPE=STM_EMAS_2722_WEEKLY.LOC_TYPE   
AND		STM_EMAS_2721_WEEKLY.eway_name=STM_EMAS_2723_WEEKLY.eway_name AND STM_EMAS_2721_WEEKLY.LOC_TYPE=STM_EMAS_2723_WEEKLY.LOC_TYPE;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2724_WEEK','SP:EMAS Report Weekly 4','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN 
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2724_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2725_week(sdate in date, edate in date) IS

--SOS Statistic

l_start_date	 	DATE;
l_end_date 			DATE;

l_count				NUMBER;
l_percent			NUMBER;
p_week				number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2725_weekly';  
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2725_weekly');
END IF;
COMMIT;

l_start_date:=sdate;
l_end_date:=edate+1;

FOR c IN (
SELECT road_name,  COUNT(*) cnt   
			FROM	HIST_IR  
  			WHERE loc_type = 1 AND 
                        road_name IN ('TUN','KPE')  --(SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1)) 
			AND		start_time>=l_start_date
			AND		start_time<l_end_date
			AND		TYPE IN (0,1,3,5,9,14)  
			AND		source=0 
			GROUP BY road_name) LOOP  
 	BEGIN
		SELECT 	no_total 
		INTO 	l_count
		FROM 	STM_EMAS_2724_weekly
		WHERE 	date_time=sdate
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

	INSERT INTO STM_EMAS_2725_weekly(date_time,week_no,eway_name,sos_case,sos_percent,s_no,loc_type)
	VALUES(sdate,p_week,c.road_name,c.cnt,l_percent,getseqno(c.road_name,1),1);

END LOOP;

FOR c IN (SELECT eway_lab, loc_type FROM EWAY_CONFIG where eway_lab in('TUN','KPE')) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2725_weekly
	WHERE eway_name=c.eway_lab AND loc_type = c.loc_type AND date_time=sdate;

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2725_weekly(date_time,week_no,eway_name,sos_case,sos_percent,s_no)
		VALUES(sdate,p_week,c.eway_lab,0,0,getseqno(c.eway_lab,1));
	END IF;

END LOOP;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2725_WEEK','SP:EMAS Report Weekly 5','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2725_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2726_week(sdate in date, edate in date) IS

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

p_week				number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2726_weekly'; 
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2726_weekly');
END IF;
COMMIT;

l_start_date:=sdate;
l_end_date:=edate+1;

l_road_name:=NULL; 
l_loc_type := NULL;


 -- Added by lsp on 4 Mar 05, refer to CRF No. 72, date: 21 Feb 05
FOR c IN (SELECT  a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) as loc_type, 
b.towed_veh_cat, COUNT(distinct a.ir_id) cnt      --COUNT(*) cnt
			FROM	HIST_IR a,HIST_TOW b 
  			WHERE	--a.loc_type in (0,1)  AND 
                        a.road_name IN (SELECT eway_lab FROM EWAY_CONFIG where loc_type in (0,1))                            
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
			GROUP BY a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end), b.towed_veh_cat) LOOP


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

		INSERT INTO STM_EMAS_2726_WEEKLY(date_time,week_no,eway_name,v0,v1,v2,v3,v4,v5,s_no,loc_type)
		VALUES(sdate,p_week,l_road_name,l_v0,l_v1,l_v2,l_v3,l_v4,l_v5,getseqno(l_road_name,l_loc_type),l_loc_type);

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

	INSERT INTO STM_EMAS_2726_WEEKLY(date_time,week_no,eway_name,v0,v1,v2,v3,v4,v5,s_no,loc_type)
	VALUES(sdate,p_week,l_road_name,l_v0,l_v1,l_v2,l_v3,l_v4,l_v5,getseqno(l_road_name,l_loc_type),l_loc_type);

END IF;

FOR c IN (SELECT eway_lab, loc_type FROM EWAY_CONFIG where loc_type in (0,1) union select 'MCE' as eway_lab, 0 as loc_type from dual union select 'KPE' as eway_lab, 1 as loc_type from dual) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2726_WEEKLY
	WHERE eway_name=c.eway_lab and loc_type = c.loc_type AND date_time=sdate;

      IF l_count=0 THEN
		INSERT INTO STM_EMAS_2726_WEEKLY(date_time,week_no,eway_name,v0,v1,v2,v3,v4,v5,s_no,loc_type)
		VALUES(sdate,p_week,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab,c.loc_type),c.loc_type);
	END IF;

END LOOP;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2726_WEEK','SP:EMAS Report Weekly 6','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2726_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2727_week(sdate in date, edate in date) IS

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
p_week				number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2727_weekly'; 
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2727_weekly');
END IF;
COMMIT;

l_start_date:=sdate;
l_end_date:=edate+1;

l_road_name:=NULL;
l_loc_type := NULL;

 -- Added by lsp on 4 Mar 05, refer to CRF No. 72, date: 21 Feb 05
FOR c IN (SELECT  a.road_name, (case when a.road_name in('FCT','WVT','TUN') or (a.road_name in('MCE','KPE') and a.loc_type = 1) then 1 else 0 end) as loc_type, 
c.breakdown_type, COUNT(distinct a.ir_id) cnt    --COUNT(*) cnt
			FROM	HIST_IR a,HIST_TOW b, HIST_IR_BREAKDOWN c
  			WHERE	--a.loc_type in (0,1)   AND 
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

		INSERT INTO STM_EMAS_2727_weekly(date_time,week_no,eway_name,me,ft,np,acc,unattend,oth,s_no,loc_type)
		VALUES(sdate,p_week,l_road_name,l_me,l_ft,l_np,l_acc,l_unattend,l_oth,getseqno(l_road_name,l_loc_type),l_loc_type);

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

   INSERT INTO STM_EMAS_2727_weekly(date_time,week_no,eway_name,me,ft,np,acc,unattend,oth,s_no,loc_type)
   VALUES(sdate,p_week,l_road_name,l_me,l_ft,l_np,l_acc,l_unattend,l_oth,getseqno(l_road_name,l_loc_type),l_loc_type);

END IF;

--insert a record for other ways exception for already existed ways
FOR c IN (SELECT eway_lab, loc_type FROM EWAY_CONFIG where loc_type in (0,1) union select 'MCE' as eway_lab, 0 as loc_type from dual union select 'KPE' as eway_lab, 1 as loc_type from dual) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2727_weekly
	WHERE eway_name=c.eway_lab AND loc_type = c.loc_type AND date_time=sdate;

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2727_weekly(date_time,week_no,eway_name,me,ft,np,acc,unattend,oth,s_no,loc_type)
		VALUES(sdate,p_week,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab,c.loc_type),c.loc_type);
	END IF;

END LOOP;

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
		UPDATE 	STM_EMAS_2727_weekly
		SET 	acc=c.cnt+acc
		WHERE	date_time=sdate
		AND		eway_name=c.road_name and loc_type=c.loc_type;
	ELSIF c.TYPE=14 THEN --unattended
		UPDATE 	STM_EMAS_2727_weekly
		SET 	unattend=c.cnt+unattend
		WHERE	date_time=sdate
		AND		eway_name=c.road_name and loc_type = c.loc_type;
	END IF;

END LOOP;

--save all records
COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2727_WEEK','SP:EMAS Report Weekly 7','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2727_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2731_week(sdate in date, edate in date) IS 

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
p_week			number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2731_weekly'; 
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2731_weekly');
END IF;
COMMIT;

l_start_date:=sdate;
l_end_date:=edate+1;

l_road_name :=NULL;

FOR cIR IN (SELECT  	a.road_name,a.ir_id
			FROM		HIST_IR a
  			WHERE a.road_name not in ('CTE','KPE','MCE')     		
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

		INSERT INTO STM_EMAS_2731_weekly(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time
					)
		VALUES(sdate,p_week,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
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
            INSERT INTO STM_EMAS_2731_weekly(date_time,week_no,eway_name, response, clearance, detail_flag)
            VALUES(sdate,p_week,l_road_name,l_resp_time,l_clear_time,'Y'); 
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


	INSERT INTO STM_EMAS_2731_weekly(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
	VALUES(sdate,p_week,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,
					l_avg_resp_time,l_avg_clear_time);

END IF;

--insert a record for other ways except existed ways in table emas2731_weekly
FOR c IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=0 and eway_lab not in ('CTE','KPE','MCE') ) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2731_weekly
	WHERE eway_name=c.eway_lab AND date_time=sdate;    --AND (detail_flag is null or detail_flag <> 'Y') 

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2731_weekly(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
		VALUES(sdate,p_week,c.eway_lab,getseqno(c.eway_lab,0),0,0,0,0,0,0);
	END IF;

END LOOP;

COMMIT;
 
-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2731_WEEK','SP:EMAS Overall Performance Report Weekly 1','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2731_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2732_week(sdate in date, edate in date) IS 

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
p_week			number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2732_weekly';  
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2732_weekly');
END IF;
COMMIT;

l_start_date:=sdate;
l_end_date:=edate+1;

l_road_name :=NULL;

FOR cIR IN (SELECT  	a.road_name,a.ir_id 
			FROM		HIST_IR a 
  			WHERE a.road_name not in ('CTE','KPE','MCE')    		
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

		INSERT INTO STM_EMAS_2732_weekly(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
		VALUES(sdate,p_week,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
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
            INSERT INTO STM_EMAS_2732_weekly(date_time,week_no,eway_name, response, clearance, detail_flag)
            VALUES(sdate,p_week,l_road_name,l_resp_time,l_clear_time,'Y'); 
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

	INSERT INTO STM_EMAS_2732_weekly(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
	VALUES(sdate,p_week,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,
					l_avg_resp_time,l_avg_clear_time);

END IF;

--insert a record for other ways except existed ways in table emas2731
FOR c IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=0 and eway_lab not in ('CTE','KPE','MCE') ) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2732_weekly
	WHERE eway_name=c.eway_lab AND date_time=sdate;

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2732_weekly(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
		VALUES(sdate,p_week,c.eway_lab,getseqno(c.eway_lab,0),0,0,0,0,0,0);
	END IF;

END LOOP;


COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2732_WEEK','SP:EMAS Overall Performance Report Weekly 2','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2732_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2733_week(sdate in date, edate in date) IS 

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
p_week			number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2733_weekly';  
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2733_weekly');
END IF;
COMMIT;

l_start_date:=sdate;
l_end_date:=edate+1;

l_road_name :=NULL;

FOR cIR IN (SELECT  	a.road_name,a.TYPE,a.ir_id
			FROM		HIST_IR a
  			WHERE a.road_name not in ('CTE','KPE','MCE')           		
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

		INSERT INTO STM_EMAS_2733_weekly(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
                                        avg_resp_time,avg_clear_time)
		VALUES(sdate,p_week,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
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
            INSERT INTO STM_EMAS_2733_weekly(date_time,week_no,eway_name, response, clearance, detail_flag)
            VALUES(sdate,p_week,l_road_name,l_resp_time,l_clear_time,'Y'); 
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


	INSERT INTO STM_EMAS_2733_weekly(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
	VALUES(sdate,p_week,l_road_name,getseqno(l_road_name,0),l_no_veh_attend,l_no_veh_towed,
					l_no_case_resp,l_no_case_cleared,
					l_avg_resp_time,l_avg_clear_time);

END IF;

--insert a record for other ways except existed ways in table emas2731
FOR c IN (SELECT eway_lab FROM EWAY_CONFIG WHERE loc_type=0 and eway_lab not in ('CTE','KPE','MCE') ) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2733_weekly
	WHERE eway_name=c.eway_lab AND date_time=sdate;

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2733_weekly(date_time,week_no,eway_name,s_no,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time)
		VALUES(sdate,p_week,c.eway_lab,getseqno(c.eway_lab,0),0,0,0,0,0,0);
	END IF;

END LOOP;

COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2733_WEEK','SP:EMAS Overall Performance Report Weekly 3','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2733_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2734_week(sdate in date, edate in date) IS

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
p_week			number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2734_weekly'; 
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2734_weekly');
END IF;
COMMIT; 


l_start_date:=sdate;
l_end_date:=edate+1;


l_road_name :=NULL;

FOR cIR IN (SELECT  	decode(a.road_name,'TUN','CTE',a.road_name) as road_name,  a.ir_id   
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
			--l_resp_percent:=l_no_resp15/l_no_case_resp*100;
		END IF;

		IF l_no_case_cleared>0 THEN
			l_avg_clear_time:=l_total_clear_time/l_no_case_cleared;
	   		--l_clear_percent:=l_no_cleared12/l_no_case_cleared*100;
                        --l_reco_percent:=l_no_recov27/l_no_case_cleared*100;
		END IF;
                                        
                INSERT INTO STM_EMAS_2734_weekly(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
                                        no_case_resp,no_case_cleared,
                                        avg_resp_time,avg_clear_time,s_no)
                VALUES(sdate,p_week,l_road_name,l_no_veh_attend,l_no_veh_towed,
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
            INSERT INTO STM_EMAS_2734_weekly(date_time,week_no,eway_name, response, clearance, detail_flag) 
            VALUES(sdate,p_week,l_road_name,l_resp_time,l_clear_time,'Y'); 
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
      INSERT INTO STM_EMAS_2734_weekly(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
                              no_case_resp,no_case_cleared,
                              avg_resp_time,avg_clear_time,s_no)
      VALUES(sdate,p_week,l_road_name,l_no_veh_attend,l_no_veh_towed,
                              l_no_case_resp,l_no_case_cleared,
                              l_avg_resp_time,l_avg_clear_time,getseqno(l_road_name,1));
                                        
END IF;

--insert a record for other ways except existed ways in table emas2731
FOR c IN (SELECT decode(eway_lab,'TUN','CTE',eway_lab) as eway_lab FROM EWAY_CONFIG WHERE eway_lab in ('CTE','KPE','MCE','TUN','FCT','WVT')) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2734_weekly    
	WHERE eway_name=c.eway_lab AND date_time=sdate;

    IF l_count=0 THEN
		INSERT INTO STM_EMAS_2734_weekly(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
					no_case_resp,no_case_cleared,
					avg_resp_time,avg_clear_time,s_no)
		VALUES(sdate,p_week,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab,1));
    END IF;

END LOOP;

COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2734_WEEK','SP:EMAS Overall Performance Report Weekly 4','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2734_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2735_week(sdate in date, edate in date) IS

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
p_week			number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2735_weekly';  
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2735_weekly');
END IF;
COMMIT;

l_start_date:=sdate;
l_end_date:=edate+1;

l_road_name :=NULL;

FOR cIR IN (SELECT  	decode(a.road_name,'TUN','CTE',a.road_name) as road_name,  a.ir_id   
			FROM		HIST_IR a
  			WHERE	a.road_name in ('CTE','KPE','MCE','TUN','FCT','WVT')        		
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
                                        
                INSERT INTO STM_EMAS_2735_weekly(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
                                        no_case_resp,no_case_cleared,
                                        avg_resp_time,avg_clear_time,s_no)
                VALUES(sdate,p_week,l_road_name,l_no_veh_attend,l_no_veh_towed,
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
            INSERT INTO STM_EMAS_2735_weekly(date_time,week_no,eway_name, response, clearance, detail_flag) 
            VALUES(sdate,p_week,l_road_name,l_resp_time,l_clear_time,'Y'); 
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
      
      INSERT INTO STM_EMAS_2735_weekly(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
                              no_case_resp,no_case_cleared,
                              avg_resp_time,avg_clear_time,s_no)
      VALUES(sdate,p_week,l_road_name,l_no_veh_attend,l_no_veh_towed,
                              l_no_case_resp,l_no_case_cleared,
                              l_avg_resp_time,l_avg_clear_time,getseqno(l_road_name,1));                               
END IF;

--insert a record for other ways except existed ways in table emas2731
FOR c IN (SELECT decode(eway_lab,'TUN','CTE',eway_lab) as eway_lab FROM EWAY_CONFIG WHERE eway_lab in ('CTE','KPE','MCE','TUN','FCT','WVT')) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2735_weekly        
	WHERE eway_name=c.eway_lab AND date_time=sdate;

    IF l_count=0 THEN
        INSERT INTO STM_EMAS_2735_weekly(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
                                no_case_resp,no_case_cleared,
                                avg_resp_time,avg_clear_time,s_no)
        VALUES(sdate,p_week,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab,1));
    END IF;

END LOOP;

COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2735_WEEK','SP:EMAS Overall Performance Report Weekly 5','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2735_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


PROCEDURE SP_STM_EMAS2736_week(sdate in date, edate in date) IS 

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
p_week			number;

err_num 		    NUMBER;
err_msg 		    VARCHAR2(300);
perfStart       TIMESTAMP;
perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_week:=ceil(to_number(to_char(sdate, 'dd'))/7);

--delete the data of this month from the table
IF p_week = 1 THEN 
      EXECUTE IMMEDIATE 'TRUNCATE TABLE STM_EMAS_2736_weekly'; 
ELSE 
      Delete_week_Data(p_week,'STM_EMAS_2736_weekly');
END IF;
COMMIT; 


l_start_date:=sdate;
l_end_date:=edate+1;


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
                
                INSERT INTO STM_EMAS_2736_weekly(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
                                        no_case_resp,no_case_cleared,
                                        avg_resp_time,avg_clear_time,s_no)
                VALUES(sdate,p_week,l_road_name,l_no_veh_attend,l_no_veh_towed,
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
            INSERT INTO STM_EMAS_2736_weekly(date_time,week_no,eway_name, response, clearance, detail_flag) 
            VALUES(sdate,p_week,l_road_name,l_resp_time,l_clear_time,'Y'); 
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
      
      INSERT INTO STM_EMAS_2736_weekly(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
                              no_case_resp,no_case_cleared,
                              avg_resp_time,avg_clear_time,s_no)
      VALUES(sdate,p_week,l_road_name,l_no_veh_attend,l_no_veh_towed,
                              l_no_case_resp,l_no_case_cleared,
                              l_avg_resp_time,l_avg_clear_time,getseqno(l_road_name,1));
END IF;

--insert a record for other ways except existed ways in table emas2731
FOR c IN (SELECT decode(eway_lab,'TUN','CTE',eway_lab) as eway_lab FROM EWAY_CONFIG WHERE eway_lab in ('CTE','KPE','MCE','TUN','FCT','WVT')) LOOP

	SELECT COUNT(*) INTO l_count FROM STM_EMAS_2736_weekly       
	WHERE eway_name=c.eway_lab AND date_time=sdate;

    IF l_count=0 THEN
        INSERT INTO STM_EMAS_2736_weekly(date_time,week_no,eway_name,no_veh_attend,no_veh_towed,
                                no_case_resp,no_case_cleared,
                                avg_resp_time,avg_clear_time,s_no)
        VALUES(sdate,p_week,c.eway_lab,0,0,0,0,0,0,getseqno(c.eway_lab,1));
    END IF;

END LOOP;

COMMIT;

-- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('SP_STM_EMAS2736_WEEK','SP:EMAS Overall Performance Report Weekly 6','PARAMETERS: Start Date: '||sdate||', End Date:'||edate, perfStart, perfTotal);
COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN
NULL;
WHEN OTHERS THEN
err_num := SQLCODE;
  err_msg := SUBSTR(SQLERRM, 1, 300);

INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
VALUES('SP_STM_EMAS2736_WEEK','SP: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
' Error Message:'||err_msg,SYSDATE);

COMMIT;

END;


END STM_EMAS27_WEEK;

/
