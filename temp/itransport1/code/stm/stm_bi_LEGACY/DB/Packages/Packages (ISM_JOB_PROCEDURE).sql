--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package Body ISM_JOB_PROCEDURE
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE BODY "DBO"."ISM_JOB_PROCEDURE" AS
  
  PROCEDURE SP_EA_LTM_RESP_JOB IS

--last_mon		  CHAR(6);
  SDate     DATE;
    EDate     DATE;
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
          
        SELECT trunc(SYSDATE-1) INTO SDate FROM dual;
     
        SELECT trunc(SYSDATE) INTO EDate FROM dual;
        
        DELETE FROM EA_LTM_RESP WHERE date_time >= SDate and date_time < EDate;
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
      VALUES('SP_EA_LTM_RESP_JOB','Package:EMAS Arterial LTM Overall Performance Report','PARAMETERS: Start Date: '||SDate||', End Date: '||EDate, perfStart, perfTotal);
      COMMIT;
      
     EXCEPTION
       WHEN NO_DATA_FOUND THEN
       NULL;
       WHEN OTHERS THEN
        err_num := SQLCODE;
          err_msg := SUBSTR(SQLERRM, 1, 300);
      
        INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
        VALUES('SP_EA_LTM_RESP_JOB','Package: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
        ' Error Message:'||err_msg,SYSDATE);
  
        COMMIT;
          
  END SP_EA_LTM_RESP_JOB;
  
  
  PROCEDURE SP_EMAS_LTM_RESP_JOB IS 
  --PROCEDURE SP_EMAS_LTM_RESP(CdrName in VarChar2, SDate in date, EDate in date, Dir in Number) IS 
  
  --last_mon		  CHAR(6);
  SDate     DATE;
  EDate     DATE;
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
  
        SELECT trunc(SYSDATE-1) INTO SDate FROM dual;
     
        SELECT trunc(SYSDATE) INTO EDate FROM dual;
        
      --execute immediate 'truncate TABLE EMAS_LTM_RESP';
      DELETE FROM EMAS_LTM_RESP WHERE date_time >= SDate and date_time < EDate;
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
    VALUES('SP_EMAS_LTM_RESP','Package:Expressway LTM Response','PARAMETERS: Start Date: '||SDate||', End Date: '||EDate, perfStart, perfTotal);
    COMMIT;
    
  
    EXCEPTION
    WHEN OTHERS THEN
    dbms_output.put_line(SUBSTR(SQLERRM, 1, 300));
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EMAS_LTM_RESP','Package: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
  
      COMMIT;
      
  END SP_EMAS_LTM_RESP_JOB;
  
  
  PROCEDURE SP_EA_LATE_RESP_JOB IS 
  
  --last_mon		  CHAR(6);
  Rpt_Mon       VARCHAR2(6);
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
      
    SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO Rpt_Mon FROM dual;  
      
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
    VALUES('SP_EA_LATE_RESP_JOB','Package:EMAS Arterial Late Response','PARAMETERS: Month: '||Rpt_Mon, perfStart, perfTotal);
    COMMIT;
    
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EA_LATE_RESP_JOB','Package: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
  
      COMMIT;
  
  END SP_EA_LATE_RESP_JOB;
  
  
  PROCEDURE SP_EMAS_LATE_RESP_JOB IS 
  
  --last_mon		  CHAR(6);
  Rpt_Mon       VARCHAR2(10);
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
    
  SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO Rpt_Mon FROM dual;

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
    VALUES('SP_EMAS_LATE_RESP','Package:Executing Log','PARAMETERS: Month: '||Rpt_Mon, perfStart, perfTotal);
    COMMIT;
    
    EXCEPTION
    WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EMAS_LATE_RESP','Package:Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
  
      COMMIT;
      
  END SP_EMAS_LATE_RESP_JOB; 


  PROCEDURE SP_EA_NUM_BKDN_VEH_JOB IS 
  
  --Breakdown Statistic
  p_mon           VARCHAR2(6);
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
      
    /*
    For i in 0..12 LOOP
    l_curmon:=to_char(ADD_MONTHS(to_date(p_mon,'yyyymm'),i*(-1)),'yyyymm');
    */
    
    SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO p_mon FROM dual;
  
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
    
    -- For Performance Checking. 
    INSERT INTO STM_SP_PERFORMANCE_LOG(SP_REPORT, TYPE, MESSAGE, STARTLOG, ENDLOG)
    VALUES('SP_EA_NUM_BKDN_VEH_JOB','Package:EMAS Arterial Number of Breakdown Vehicles','PARAMETERS: Month: '||p_mon, perfStart, perfTotal);
    COMMIT;
    
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EA_NUM_BKDN_VEH_JOB','Package: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
  
      COMMIT;
  
  END SP_EA_NUM_BKDN_VEH_JOB; 
  
  
  PROCEDURE SP_EA_ELS_OTHERINFO_JOB IS 
  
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
      SELECT trunc(SYSDATE-1) INTO str_date FROM dual;
     
      SELECT trunc(SYSDATE) INTO end_date FROM dual;
      
     --DELETE FROM EA_ELS_OTH_INFO WHERE TO_CHAR(date_time,'YYYYMM') = p_mon; 
      DELETE FROM EA_ELS_OTH_INFO WHERE date_time >= str_date and date_time < end_date;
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
    VALUES('SP_EA_ELS_OTHERINFO_JOB','Package:EMAS Arterial ELS Other Information','PARAMETERS: Start Date: '||str_date||', End Date: '||end_date, perfStart, perfTotal);
    COMMIT;
    
     EXCEPTION
       WHEN NO_DATA_FOUND THEN
       NULL;
       WHEN OTHERS THEN
        err_num := SQLCODE;
          err_msg := SUBSTR(SQLERRM, 1, 300);
      
        INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
        VALUES('SP_EA_ELS_OTHERINFO_JOB','Package: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
        ' Error Message:'||err_msg,SYSDATE);
  
        COMMIT;
  
  
  END SP_EA_ELS_OTHERINFO_JOB;


  PROCEDURE SP_EMAS_ELS_OTHERINFO_JOB IS
    str_date        DATE;
    end_date        DATE;
    dumyDate        DATE;
    m_notify        DATE;
    m_arri          DATE;
    m_depart        DATE;
    resp_time       NUMBER;
    clear_time      NUMBER;
    flag            BOOLEAN;
    i               NUMBER;
    err_num 		    NUMBER;
    err_msg 		    VARCHAR2(300);
    perfStart       TIMESTAMP;
    perfTotal       TIMESTAMP;

  BEGIN
  
      -- Get Start Log Time
    perfStart := LOCALTIMESTAMP;
    
    SELECT trunc(SYSDATE-1) INTO str_date FROM dual;
   
    SELECT trunc(SYSDATE) INTO end_date FROM dual;
    
    dumyDate := TO_DATE('1971','YYYY'); 
    DELETE FROM EMAS_ELS_OTHERINFO WHERE date_time >= str_date and date_time < end_date; 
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
    VALUES('SP_EMAS_ELS_OTHERINFO','Package: Exway ELS Other Information','PARAMETERS: Start Date:'||str_date||', End Date:'||end_date, perfStart, perfTotal);
    COMMIT;
       
     EXCEPTION
       WHEN NO_DATA_FOUND THEN
         INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
              VALUES('SP_EMAS_ELS_OTHERINFO','Package:Runtime Error',' No Data Error',SYSDATE);
              COMMIT;
       WHEN OTHERS THEN
        err_num := SQLCODE;
          err_msg := SUBSTR(SQLERRM, 1, 300);
      
        INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
        VALUES('SP_EMAS_ELS_OTHERINFO','Package:Runtime Error',' Err Number:'||TO_CHAR(err_num)||
        ' Error Message:'||err_msg,SYSDATE);
        COMMIT;

    NULL;
  END SP_EMAS_ELS_OTHERINFO_JOB;
  
   
  PROCEDURE SP_EA_OVR_PER_RECO_CRW_JOB IS 
  
  p_mon           VARCHAR2(6);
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
  
  SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO p_mon FROM dual;
  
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
    VALUES('SP_EA_OVR_PER_RECO_CRW_JOB','Package:EMAS Arterial Overall Performance of Recovery Crew','PARAMETERS: Month:'||p_mon, perfStart, perfTotal);
    COMMIT;
    
   EXCEPTION
     WHEN NO_DATA_FOUND THEN
     NULL;
     WHEN OTHERS THEN
      err_num := SQLCODE;
        err_msg := SUBSTR(SQLERRM, 1, 300);
    
      INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
      VALUES('SP_EA_OVR_PER_RECO_CRW_JOB','Package: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
      ' Error Message:'||err_msg,SYSDATE);
  
      COMMIT;
  
  END SP_EA_OVR_PER_RECO_CRW_JOB; 
  
  
  PROCEDURE SP_EA_ACC_BKDW_MONTHLY_JOB IS 
  
  st_date   DATE;
  end_date  DATE;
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
    
    SELECT trunc(SYSDATE-1) INTO st_date FROM dual;
   
    SELECT trunc(SYSDATE) INTO end_date FROM dual;
    
  -- Get last month --SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'yyyymm') INTO l_yyyymm FROM dual; --l_yyyymm := '200408';  --TO_CHAR(date_time,'RRRRMM')= l_yyyymm
  
      DELETE FROM EA_ACC_BKDW_MONTHLY WHERE date_time >= st_date and date_time < end_date; 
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
      VALUES('SP_EA_ACC_BKDW_MONTHLY_JOB','Package:EMAS Arterial All Accident and Breakdwon Details','PARAMETERS: Start Date: '||st_date||', End Date: '||end_date, perfStart, perfTotal);
      COMMIT;
      
     EXCEPTION
       WHEN NO_DATA_FOUND THEN
       NULL;
       WHEN OTHERS THEN
        err_num := SQLCODE;
          err_msg := SUBSTR(SQLERRM, 1, 300);
      
        INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
        VALUES('SP_EA_ACC_BKDW_MONTHLY_JOB','Package: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
        ' Error Message:'||err_msg,SYSDATE);
  
        COMMIT;
  
  END SP_EA_ACC_BKDW_MONTHLY_JOB;


  PROCEDURE SP_STM_EMAS_ACC_BKDW_MTH_JOB IS 
  
  st_date   DATE;
  end_date  DATE;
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
      SELECT trunc(SYSDATE-1) INTO st_date FROM dual;
   
      SELECT trunc(SYSDATE) INTO end_date FROM dual;
    
      DELETE FROM STM_EMAS_ACC_BKDW_MONTHLY WHERE date_time >= st_date and date_time < end_date;  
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
      VALUES('SP_STM_EMAS_ACC_BKDW_Monthly','Package:Expressway Accident and Breakdown Details','PARAMETERS: Start Date: '||st_date||', End Date: '||end_date, perfStart, perfTotal);
      COMMIT;
      
  EXCEPTION
   WHEN NO_DATA_FOUND THEN
   NULL;
   WHEN OTHERS THEN
        err_num := SQLCODE;
          err_msg := SUBSTR(SQLERRM, 1, 300);
      
        INSERT INTO STM_SP_BLAME_LOG(NAME,TYPE,message,log_date)
        VALUES('SP_STM_EMAS_ACC_BKDW_Monthly','Package: Runtime Error',' Err Number:'||TO_CHAR(err_num)||
        ' Error Message:'||err_msg,SYSDATE);
  
        COMMIT;
   
  END SP_STM_EMAS_ACC_BKDW_MTH_JOB; 


END ISM_JOB_PROCEDURE;

/
