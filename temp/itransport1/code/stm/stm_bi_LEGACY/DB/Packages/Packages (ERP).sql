--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package Body ERP
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE BODY "DBO"."ERP" AS  -- body

 FUNCTION VERIFY_DAY(p_day IN DATE,
	p_d_unwanted	IN VARCHAR2,
	p_d_selected	IN VARCHAR2) RETURN BOOLEAN IS

	l_unwanted_cnt PLS_INTEGER;
	l_ret		   BOOLEAN;
 BEGIN
	-- determine whether the day is among what the user selects
	-- p_d_selected format: abcd (string):
	-- a: weekday  b:saturday  c:sunday  d:all days
 	-- examples: 1000(weekdays), 0001(all days), 1100(weekdays and saturdays)

	l_ret:=FALSE;

	IF SUBSTR(p_d_selected,1,1)=1 THEN
	   	IF NOT (TO_CHAR(p_day,'d')=1 OR TO_CHAR(p_day,'d')=7) THEN  -- weekday
		    l_ret:=TRUE;
		END IF;
	END IF;

	IF SUBSTR(p_d_selected,2,1)=1 THEN
	   IF TO_CHAR(p_day,'d')=7 THEN  --saturday
	   	  L_ret:=TRUE;
	   END IF;
	END IF;

	IF SUBSTR(p_d_selected,3,1)=1 THEN
	   IF TO_CHAR(p_day,'d')=1 THEN  --sunday
	   	  l_ret:=TRUE;
	   END IF;
	END IF;

	IF SUBSTR(p_d_selected,4,1)=1 THEN
	   l_ret:=TRUE;
	END IF;

	IF l_ret=FALSE THEN
	   RETURN FALSE;
	END IF;

	 -- determine whether the day is the day which the user does not want to choose
	 -- p_d_unwanted format: 'dd/mm/yyyy','dd/mm/yyyy','dd/mm/yyyy', ......
	 l_unwanted_cnt:=1;
	 WHILE l_unwanted_cnt<NVL(LENGTH(p_d_unwanted),0) LOOP
		 	IF	TO_CHAR(p_day,'dd/mm/yyyy')=SUBSTR(p_d_unwanted,l_unwanted_cnt,10) THEN
				RETURN FALSE;
			ELSE
				l_unwanted_cnt:=l_unwanted_cnt+11;
			END IF;
	 END LOOP;
	 RETURN TRUE;
 END VERIFY_DAY;




/*************************************************************************************
    NAME:           ERP_TRAFCON_NEW
    PURPOSE:        To calculate volume entering the restricted zone for the user
                    specified two months and operation time.
    PARAMETERS:
    (INPUT)
    1.    p_ds (data source for ERP, or fused data from i-transport.
    2.    p_sdate1 and p_edate1: start date and end date of month 1
    3.    p_sdate2 and p_edate2: start date and end date of month 2
    4.    p_day: sunday,monday,tuesday,wednesday,thursday,friday,saturday
    5.    p_stime: start time for the calculation (such as 07:30)
    6.    P_etime: end time for the calculation (such as 20:00)
    7.    p_inv: interval time (eg.15 mins, 30 mins, 60 mins)
    8.    holiday: public holiday
    9.    p_mptime1 and p_mptime2: morning peak start time and end time
   10.    p_optime1 and p_optime2: off peak start time and end time
   11.    p_eptime1 and p_eptime2: evening peak start time and end time
   12.    p_zone: selected zone
   13.    p_user: log in user

    CALLED BY: ERP traffic condition report

    NOTES:

*********************************************************************************/
PROCEDURE ERP_TRAFCON_NEW(p_configdate IN DATE,
    p_ds IN VARCHAR2,
    p_sdate1 IN DATE,p_edate1 IN DATE,
    p_sdate2 IN DATE,p_edate2 IN DATE,
    p_day    IN VARCHAR2,
    holiday IN NUMBER,
    p_stime            IN VARCHAR2,
    P_etime            IN VARCHAR2,
    p_inv            IN NUMBER,
    p_mptime1 IN VARCHAR2,
    p_mptime2 IN VARCHAR2,
    p_optime1 IN VARCHAR2,
    p_optime2 IN VARCHAR2,
    p_eptime1 IN VARCHAR2,
    p_eptime2 IN VARCHAR2,
    p_zone IN VARCHAR2,p_user  IN VARCHAR2) IS
    
    --voutput varchar(2000);
    l_slot_stime    PLS_INTEGER;
    l_slot_etime    PLS_INTEGER;
    l_slot_mtime    PLS_INTEGER;
    
    l_slot_pstime    PLS_INTEGER;
    l_slot_petime    PLS_INTEGER;
    
    l_day            DATE;
    
    --l_eway_tab        VARCHAR2(50);
    --l_mroad_tab        VARCHAR2(50);
    
    l_str            VARCHAR2(2000);
    
    l_gantry_id        PLS_INTEGER;
    l_day_vol        NUMBER;
    
    l_mon_vol        NUMBER;
    l_mon_vol_sum    NUMBER;
    
    l_day_vol_cnt    PLS_INTEGER;
    l_mon_cnt        PLS_INTEGER;
    l_mon_cnt_sum   PLS_INTEGER;
    
    l_sdate            DATE;
    l_edate            DATE;
    
    l_currRoute        VARCHAR2(50);
    l_ver            PLS_INTEGER;
    l_rz_route        VARCHAR2(50);
    
    l_slot_stime_c    VARCHAR2(5);
    l_slot_etime_c    VARCHAR2(5);
    
    l_is_null        BOOLEAN;
    
    l_err_num        PLS_INTEGER;
    l_err_msg        VARCHAR2(300);
    
    p_vol_inv        PLS_INTEGER;
    days            varchar2(10);
    
    err_num 		    NUMBER;
    err_msg 		    VARCHAR2(300);
    perfStart       TIMESTAMP;
    perfTotal       TIMESTAMP;

BEGIN

  -- Get Start Log Time
perfStart := LOCALTIMESTAMP;

p_vol_inv:=60/p_inv;
/*
CASE p_ds  -- Major road
 WHEN    'ERP'    THEN l_mroad_tab := 'HIST_ERP_TRAFFIC_MEASURE';
 --WHEN    'TS'    THEN l_mroad_tab := 'HIST_TS_TRAFFIC_MEASURE';
 ELSE l_mroad_tab := 'HIST_LINK_DATA';
END CASE;
*/

EXECUTE IMMEDIATE 'truncate table tm_trafcond_data_buffer'; --EXECUTE IMMEDIATE 'truncate table tm_data_buffer2';
EXECUTE IMMEDIATE 'truncate table HIST_DATE_TIME_BUFFER'; --EXECUTE IMMEDIATE 'truncate table tm_data_buffer3';

--fetch data into data buffer for speeding up calculation
--FOR Major road 

--l_str:= 'insert /*+ append */ into tm_trafcond_data_buffer(link_id,date_time,mins,vol) '||
--        'select A.link_id,A.date_time,to_char(A.date_time,''SSSSS'')/60,A.vol from '||
--        l_mroad_tab||' A, (SELECT LNK.LINK_ID FROM TMZONE_LIST LST, ERP_LINK_MAPPING LNK '||
--                ' WHERE LST.OSTN_ID = LNK.OS_ID AND LST.user_name = '''||p_user||
--                ''' AND LST.SEGMENT = '||SUBSTR(nvl(p_zone,'-'),1,1)||') C WHERE '||
--                ' A.link_id = C.link_id'||
--                ' AND A.date_time >=:1 and A.date_time<:2 '||
--        ' AND EXISTS (SELECT top 1 b.date_time FROM HIST_DATE_TIME_BUFFER B '||
--        ' WHERE TRUNC(A.date_time)= B.date_time)'||
--        ' and to_char(A.date_time,''hh24:mi'')>=:3'||
--        ' and to_char(A.date_time,''hh24:mi'')<=:4';

days := p_day||to_char(holiday);    
--get valid dates (first month)
l_day:=p_sdate1;
WHILE (l_day BETWEEN p_sdate1 AND p_edate1) LOOP
     --IF VERIFY_DAY(l_day,NULL,p_d_selected)=FALSE THEN
  IF VERIFY_DAY_2(l_day,days)=TRUE THEN
       INSERT INTO HIST_DATE_TIME_BUFFER(date_time) VALUES(l_day);
  END IF;
    l_day:=l_day+1;
END LOOP;
COMMIT;
        
--EXECUTE IMMEDIATE l_str USING p_sdate1, p_edate1+1,p_stime,p_etime;
CASE p_ds  -- Major road
 WHEN    'ERP'    THEN   
    insert into tm_trafcond_data_buffer(link_id,date_time,mins,vol)  
    --insert into TM_testing_data(link_id,date_time,mins,vol)
        select A.link_id,A.date_time,to_char(A.date_time,'SSSSS')/60,A.vol from  
        (SELECT * FROM HIST_ERP_TRAFFIC_MEASURE WHERE date_time >= p_sdate1 AND date_time < p_edate1+1 ) A, 
        (SELECT LNK.LINK_ID FROM TMZONE_LIST LST, ERP_LINK_MAPPING@itopedb LNK  
                 WHERE LST.OSTN_ID = LNK.OS_ID AND LST.user_name = p_user 
                 AND LST.SEGMENT = SUBSTR(nvl(p_zone,'0'),1,1)) C WHERE  
                 A.link_id = C.link_id 
         AND EXISTS (SELECT 1 FROM HIST_DATE_TIME_BUFFER B 
         WHERE TRUNC(A.date_time)= B.date_time) 
         and to_char(A.date_time,'hh24:mi')>=p_stime 
         and to_char(A.date_time,'hh24:mi')<=p_etime;
 ELSE   
    insert into tm_trafcond_data_buffer(link_id,date_time,mins,vol)  
        select A.link_id,A.date_time,to_char(A.date_time,'SSSSS')/60,A.vol from  
        (SELECT * FROM HIST_LINK_DATA WHERE date_time >= p_sdate1 AND date_time < p_edate1+1 ) A, 
        (SELECT LNK.LINK_ID FROM TMZONE_LIST LST, ERP_LINK_MAPPING@itopedb LNK  
                 WHERE LST.OSTN_ID = LNK.OS_ID AND LST.user_name = p_user 
                 AND LST.SEGMENT = SUBSTR(nvl(p_zone,'0'),1,1)) C WHERE  
                 A.link_id = C.link_id 
         AND EXISTS (SELECT 1 FROM HIST_DATE_TIME_BUFFER B 
         WHERE TRUNC(A.date_time)= B.date_time) 
         and to_char(A.date_time,'hh24:mi')>=p_stime 
         and to_char(A.date_time,'hh24:mi')<=p_etime;
END CASE;

COMMIT;

--get valid dates (second month)
l_day:=p_sdate2;
WHILE (l_day BETWEEN p_sdate2 AND p_edate2) LOOP
     --IF VERIFY_DAY(l_day,NULL,p_d_selected)=FALSE THEN
  IF VERIFY_DAY_2(l_day,days)=TRUE THEN
       INSERT INTO HIST_DATE_TIME_BUFFER(date_time) VALUES(l_day);
       --voutput:='INSERT INTO HIST_DATE_TIME_BUFFER(date_time) VALUES('''||l_day||''')';
    END IF;
    l_day:=l_day+1;
END LOOP;
COMMIT;
--EXECUTE IMMEDIATE l_str USING p_sdate2, p_edate2+1,p_stime,p_etime;
CASE p_ds  -- Major road
 WHEN    'ERP'    THEN  
 
    insert into tm_trafcond_data_buffer(link_id,date_time,mins,vol)
    --insert into TM_testing_data(link_id,date_time,mins,vol)  
        select A.link_id,A.date_time,to_char(A.date_time,'SSSSS')/60,A.vol from  
        (SELECT * FROM HIST_ERP_TRAFFIC_MEASURE WHERE date_time >= p_sdate2 AND date_time < p_edate2+1 ) A, 
        (SELECT LNK.LINK_ID FROM TMZONE_LIST LST, ERP_LINK_MAPPING@itopedb LNK  
                 WHERE LST.OSTN_ID = LNK.OS_ID AND LST.user_name = p_user 
                 AND LST.SEGMENT = SUBSTR(nvl(p_zone,'0'),1,1)) C WHERE  
                 A.link_id = C.link_id 
         AND EXISTS (SELECT 1 FROM HIST_DATE_TIME_BUFFER B 
         WHERE TRUNC(A.date_time)= B.date_time) 
         and to_char(A.date_time,'hh24:mi')>=p_stime 
         and to_char(A.date_time,'hh24:mi')<=p_etime;
 ELSE   
    insert into tm_trafcond_data_buffer(link_id,date_time,mins,vol)  
        select A.link_id,A.date_time,to_char(A.date_time,'SSSSS')/60,A.vol from  
        (SELECT * FROM HIST_LINK_DATA WHERE date_time >= p_sdate2 AND date_time < p_edate2+1 ) A, 
        (SELECT LNK.LINK_ID FROM TMZONE_LIST LST, ERP_LINK_MAPPING@itopedb LNK  
                 WHERE LST.OSTN_ID = LNK.OS_ID AND LST.user_name = p_user 
                 AND LST.SEGMENT = SUBSTR(nvl(p_zone,'0'),1,1)) C WHERE  
                 A.link_id = C.link_id 
         AND EXISTS (SELECT 1 FROM HIST_DATE_TIME_BUFFER B 
         WHERE TRUNC(A.date_time)= B.date_time) 
         and to_char(A.date_time,'hh24:mi')>=p_stime 
         and to_char(A.date_time,'hh24:mi')<=p_etime;
END CASE;
COMMIT;

FOR curMon IN 1..2 LOOP

        IF curMon=1 THEN
            l_sdate:=p_sdate1;
            l_edate:=p_edate1;
        ELSE
            l_sdate:=p_sdate2;
            l_edate:=p_edate2;
        END IF;

        l_slot_stime:=SUBSTR(p_stime,1,2)*60+SUBSTR(p_stime,4,2);
        l_slot_etime:=SUBSTR(p_etime,1,2)*60+SUBSTR(p_etime,4,2);

        l_slot_mtime:=l_slot_stime+p_inv;

        --for each time slot in each day of the same month
        WHILE (l_slot_mtime<=l_slot_etime) LOOP
                  BEGIN 
            l_slot_stime_c:=LPAD(TRUNC((l_slot_mtime-p_inv)/60),2,0)||':'||
                              LPAD(MOD(l_slot_mtime-p_inv,60),2,0);

            l_slot_etime_c:=LPAD(TRUNC(l_slot_mtime/60),2,0)||':'||
                            LPAD(MOD(l_slot_mtime,60),2,0);
                        
            SELECT  AVG(vol)/p_vol_inv INTO l_mon_vol
            FROM    tm_trafcond_data_buffer A
            --FROM    TM_testing_data A 
            WHERE     (date_time BETWEEN l_sdate AND l_edate+1)
            --AND     NOT EXISTS (SELECT 1 FROM TM_DATA_BUFFER3 B
            --                    WHERE TRUNC(A.date_time)= B.date_time)
            AND        mins>(l_slot_mtime-p_inv)
            AND        mins<=l_slot_mtime;
            --AND        link_id IN (SELECT    link_id
            --                    FROM    ERP_LINK_MAPPING
            --                    WHERE    os_id>=1 AND os_id<=28);
                    EXCEPTION  
                    WHEN NO_DATA_FOUND THEN 
                        l_mon_vol:=null;
                    END;
            --save one record for one time slot, each month ---about volume info
            IF curMon=1 THEN
                    INSERT INTO TM_TRAFCON_DATA(time_period,vol_mon1)
                  VALUES(l_slot_stime_c||'-'||l_slot_etime_c,l_mon_vol);
            ELSE
                     UPDATE TM_TRAFCON_DATA SET vol_mon2=l_mon_vol
                  WHERE time_period=l_slot_stime_c||'-'||l_slot_etime_c;
            END IF;

            l_slot_mtime:=l_slot_mtime+p_inv;

        END LOOP; --for each time slot
                
                -- morning peak 
        l_slot_pstime:=SUBSTR(p_mptime1,1,2)*60+SUBSTR(p_mptime1,4,2);
        l_slot_petime:=SUBSTR(p_mptime2,1,2)*60+SUBSTR(p_mptime2,4,2);  
 
                BEGIN 
                  SELECT  AVG(vol)/p_vol_inv INTO l_mon_vol
                  FROM    tm_trafcond_data_buffer A 
                  --FROM    TM_testing_data A 
                  WHERE     (date_time BETWEEN l_sdate AND l_edate+1)
                  AND        mins>l_slot_pstime 
                  AND        mins<=l_slot_petime;
                EXCEPTION 
                WHEN NO_DATA_FOUND THEN 
                    l_mon_vol := null;
                END;
                IF curMon=1 THEN
                          INSERT INTO TM_TRAFCON_DATA(peak_period,vol_mon1,peak_desc)
                          VALUES(p_mptime1||'-'||p_mptime2,l_mon_vol,'Morning Peak');
                ELSE
                          UPDATE TM_TRAFCON_DATA SET vol_mon2=l_mon_vol
                          WHERE peak_period=p_mptime1||'-'||p_mptime2;
                END IF;
                
                -- off peak 
        l_slot_pstime:=SUBSTR(p_optime1,1,2)*60+SUBSTR(p_optime1,4,2);
        l_slot_petime:=SUBSTR(p_optime2,1,2)*60+SUBSTR(p_optime2,4,2);  

                BEGIN 
                  SELECT  AVG(vol)/p_vol_inv INTO l_mon_vol
                  FROM    tm_trafcond_data_buffer A 
                  --FROM    TM_testing_data A 
                  WHERE     (date_time BETWEEN l_sdate AND l_edate+1)
                  AND        mins>l_slot_pstime 
                  AND        mins<=l_slot_petime;
                EXCEPTION 
                WHEN NO_DATA_FOUND THEN 
                    l_mon_vol := null;
                END;
                IF curMon=1 THEN
                          INSERT INTO TM_TRAFCON_DATA(peak_period,vol_mon1,peak_desc)
                          VALUES(p_optime1||'-'||p_optime2,l_mon_vol,'Off Peak');
                ELSE
                          UPDATE TM_TRAFCON_DATA SET vol_mon2=l_mon_vol
                          WHERE peak_period=p_optime1||'-'||p_optime2;
                END IF;
                
                -- evening peak 
        l_slot_pstime:=SUBSTR(p_eptime1,1,2)*60+SUBSTR(p_eptime1,4,2);
        l_slot_petime:=SUBSTR(p_eptime2,1,2)*60+SUBSTR(p_eptime2,4,2);  

                BEGIN 
                  SELECT  AVG(vol)/p_vol_inv INTO l_mon_vol
                  FROM    tm_trafcond_data_buffer A
                  --FROM    TM_testing_data A 
                  WHERE     (date_time BETWEEN l_sdate AND l_edate+1)
                  AND        mins>l_slot_pstime 
                  AND        mins<=l_slot_petime; 
                EXCEPTION 
                WHEN NO_DATA_FOUND THEN 
                    l_mon_vol := null;
                END;
                IF curMon=1 THEN
                          INSERT INTO TM_TRAFCON_DATA(peak_period,vol_mon1,peak_desc)
                          VALUES(p_eptime1||'-'||p_eptime2,l_mon_vol,'Evening Peak');
                ELSE
                          UPDATE TM_TRAFCON_DATA SET vol_mon2=l_mon_vol
                          WHERE peak_period=p_eptime1||'-'||p_eptime2;
                END IF;
END LOOP; ----for each month

  -- Get End Log Time
perfTotal := LOCALTIMESTAMP;

-- For Performance Checking. 
INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
VALUES('ERP_TRAFCON_NEW','Package:Traffic Conditions in Restricted Zone','PARAMETERS: Start Date: '||p_sdate1||', End Date: '||p_sdate2||', Data Source: '||p_ds||', Days: '||p_day||', Holiday: '||holiday||', STime: '||p_stime||', ETime: '||P_etime||', Interval: '||p_inv||', Morning Peak: '||p_mptime1||'-'||p_mptime2||', Off Peak: '||p_optime1||'-'||p_optime2||', Night Peak: '||p_eptime1||'-'||p_eptime2||', Zone: '||p_zone, perfStart, perfTotal);
COMMIT;


EXCEPTION
 WHEN NO_DATA_FOUND THEN
 NULL;
 WHEN OTHERS THEN
  err_num := SQLCODE;
    err_msg := SUBSTR(SQLERRM, 1, 300);

  INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
  VALUES('ERP_TRAFCON_NEW','Package: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
  ' Error Message:'||err_msg,SYSDATE);

  COMMIT;
      
END ERP_TRAFCON_NEW;



 /*************************************************************************************
    NAME:          VERIFY_DAY_2   
    PURPOSE:        To check valid dates against the day selection (mon, tues, wed, thus, fri, sat, sun, public holiday)
***************************************************************************************/
 FUNCTION VERIFY_DAY_2(p_day IN DATE,
    p_d_selected    IN VARCHAR2) RETURN BOOLEAN IS 
    l_ret           BOOLEAN;
  l_holiday       CHAR(10);  
 BEGIN

    l_ret:=FALSE;

    IF ((SUBSTR(p_d_selected,1,1)=1 AND TO_CHAR(p_day,'d')=1) or (SUBSTR(p_d_selected,2,1)=1 AND TO_CHAR(p_day,'d')=2) 
        or (SUBSTR(p_d_selected,3,1)=1 AND TO_CHAR(p_day,'d')=3) or (SUBSTR(p_d_selected,4,1)=1 AND TO_CHAR(p_day,'d')=4)
        or (SUBSTR(p_d_selected,5,1)=1 AND TO_CHAR(p_day,'d')=5) or (SUBSTR(p_d_selected,6,1)=1 AND TO_CHAR(p_day,'d')=6)
        or (SUBSTR(p_d_selected,7,1)=1 AND TO_CHAR(p_day,'d')=7)) THEN
                 l_ret:=TRUE;
    END IF;
        
        l_holiday:=null;
        FOR CUR IN(SELECT str_date FROM HOLIDAY WHERE str_date=TO_CHAR(p_day,'yyyy')||'.'||TO_CHAR(p_day,'mm')||'.'||TO_CHAR(p_day,'dd') 
        and holiday_desc<>'Deepavali') LOOP   
          l_holiday:=CUR.str_date;
          exit;
        END LOOP;
         
        IF l_ret=TRUE THEN 
            IF SUBSTR(p_d_selected,8,1)=0 AND l_holiday is not null THEN  
               l_ret:=FALSE; 
               --dbms_output.put_line('return value = false');
            END IF;
        /*    
        ELSIF l_ret=FALSE THEN 
            IF SUBSTR(p_d_selected,8,1)=1 AND l_holiday is not null THEN  
               l_ret:=TRUE; 
               --dbms_output.put_line('return value = true');
            END IF;  
         */         
        END IF;
        --dbms_output.put_line(p_d_selected||', holiday '||l_holiday);
    IF l_ret=FALSE THEN
       RETURN FALSE;
    END IF;

        RETURN TRUE;
 END VERIFY_DAY_2;
 
END Erp;

/
