--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Package Body GLIDE
--------------------------------------------------------

  CREATE OR REPLACE PACKAGE BODY "DBO"."GLIDE" AS  -- body

FUNCTION EXTRACT_REPEAT_STRING(p_str VARCHAR2) RETURN VARCHAR2 IS

l_st_pos	 		NUMBER;
l_end_pos	 		NUMBER;
l_st_pos1	 		NUMBER;
l_end_pos1	 		NUMBER;

l_str_init	 		VARCHAR2(300);
l_str		 		VARCHAR2(300);
l_str1		 		VARCHAR2(300);

l_str_last	 	 	VARCHAR2(300);
l_str_last_bef	 	VARCHAR2(300);

BEGIN 
	
	--add '/' at last of p_str
	l_str:=p_str||'/';
	
	l_str_last:=l_str;

	l_st_pos:=1;
	l_end_pos:=INSTR(l_str,'/',1);		 

	WHILE(l_end_pos>0) LOOP 

		l_str:=SUBSTR(l_str_last,l_st_pos,l_end_pos-l_st_pos);
		l_st_pos1:=l_end_pos+1;
		l_end_pos1:=INSTR(l_str_last,'/',l_st_pos1);
		
		WHILE(l_end_pos1>0) LOOP
			l_str1:=SUBSTR(l_str_last,l_st_pos1,l_end_pos1-l_st_pos1);
			IF l_str1<>l_str THEN
		   		l_st_pos1:=l_end_pos1+1;
		   		l_end_pos1:=INSTR(l_str_last,'/',l_st_pos1);
			ELSE
				l_str_last:=SUBSTR(l_str_last,1,l_st_pos1-2)||SUBSTR(l_str_last,l_end_pos1);
				l_st_pos:=1;
				l_end_pos:=INSTR(l_str_last,'/',1);
				EXIT;
			END IF;				
		END LOOP;

		IF l_str_last<>l_str_last_bef THEN
			l_str_last_bef:=l_str_last;
			l_st_pos:=1;
			l_end_pos:=INSTR(l_str_last,'/',1);
		ELSE	
			l_st_pos:=l_end_pos+1;
			l_end_pos:=INSTR(l_str_last,'/',l_st_pos);
		END IF;

	END LOOP;
	
	--take away the last letter '/' 
	l_str_last:=SUBSTR(l_str_last,1,LENGTH(l_str_last)-1);
	
	RETURN(l_str_last);
END; --extract_repeat_string		




PROCEDURE Sp_Glide32(p_selecteddate IN DATE)
IS

l_fault_type VARCHAR2(2);
l_start_time VARCHAR2(5);
l_end_time   VARCHAR2(5);
l_min		 NUMBER(4);
l_duration   VARCHAR2(5);
l_isToday	 BOOLEAN;

BEGIN 

FOR c1 IN (SELECT GLIDE_DAILY_FAULTS.RC_NO, 
	   	  		  GLIDE_DAILY_FAULTS.BOX_NO,GLIDE_DAILY_FAULTS.FAULT_TYPE, 
				  GIS_INTERSECTION.LOC_DESC,
				  LPAD(GLIDE_DAILY_FAULTS.TIME_RPT_CONTRS,5,0) Time_contrs
				  FROM GLIDE_DAILY_FAULTS, GIS_GLIDE_SITE, GIS_INTERSECTION
				  WHERE GLIDE_DAILY_FAULTS.REP_DATE = p_selecteddate
				  AND (UPPER(GLIDE_DAILY_FAULTS.FAULT_TYPE) LIKE 'BO%' OR UPPER(GLIDE_DAILY_FAULTS.FAULT_TYPE) LIKE 'FY%')
				  AND GLIDE_DAILY_FAULTS.BOX_NO = GIS_GLIDE_SITE.CTRLBOX_ID
				  AND GIS_GLIDE_SITE.NODE_ID = GIS_INTERSECTION.NODE_ID) LOOP
			
				  l_isToday:=FALSE;
				  	  
				  BEGIN
					   
					  SELECT --DECODE(alarm_type,2,'BO',13,'FY'),
					  		 TO_CHAR(START_TIME, 'hh24:mi'),   
					  		 TO_CHAR(END_TIME, 'hh24:mi'), 
							 ROUND((TRUNC(END_TIME,'mi')-TRUNC(START_TIME,'mi'))*1440) 
					  INTO   l_start_time,l_end_time,l_min
					  FROM 	 HIST_GLIDE_TECHNICAL_ALARM 
					  WHERE  alarm_type IN (2,13)
					  AND	 TRUNC(START_TIME) = p_selecteddate
					  AND	 TO_DATE(TO_CHAR(p_selecteddate,'DD/MM/YYYY')||c1.time_contrs,'DD/MM/YYYY HH24:MI') BETWEEN START_TIME AND   
					  		 END_TIME
					  AND	 ROUND((TRUNC(END_TIME,'mi')-TRUNC(START_TIME,'mi'))*1440)>=5
					  AND	 c1.RC_NO = HIST_GLIDE_TECHNICAL_ALARM.GLIDE_SOURCE_ID		 
	 		 		  AND	 SUBSTR(c1.time_contrs,1,2)*60+SUBSTR(c1.time_contrs,4,2)-
					  		 TO_CHAR(START_TIME, 'hh24')*60 - TO_CHAR(START_TIME, 'mi') = 
							 (SELECT MIN(SUBSTR(c1.time_contrs,1,2)*60+SUBSTR(c1.time_contrs,4,2)-
					  		  TO_CHAR(START_TIME, 'hh24')*60 - TO_CHAR(START_TIME, 'mi')) 
							  FROM 	 HIST_GLIDE_TECHNICAL_ALARM
							  WHERE  TO_DATE(TO_CHAR(p_selecteddate,'DD/MM/YYYY')||c1.time_contrs,'DD/MM/YYYY HH24:MI') BETWEEN START_TIME AND 
					  		  		 END_TIME
							  AND	 ROUND((TO_DATE(TO_CHAR(END_TIME,'dd/mm/yyyy hh24mi'),'dd/mm/yyyy hh24mi')-
							  		 TO_DATE(TO_CHAR(START_TIME,'dd/mm/yyyy hh24mi'),'dd/mm/yyyy hh24mi'))*1440)>=5
			 				  AND	 TRUNC(START_TIME)  = p_selecteddate
							  AND	 alarm_type IN (2,13) 
							  AND 	 c1.RC_NO = HIST_GLIDE_TECHNICAL_ALARM.GLIDE_SOURCE_ID);
					 
					l_isToday:=TRUE;
				   
					INSERT INTO GLIDE32(int_no,box_no,loc_desc,fault_type,time_rep,start_time,end_time,duration)
					VALUES(c1.rc_no,c1.box_no,EXTRACT_REPEAT_STRING(C1.LOC_DESC),c1.fault_type,c1.time_contrs,l_start_time,l_end_time,
					LPAD(TRUNC(l_min/60)||':'||(l_min-TRUNC(l_min/60)*60),5,0));
				
					EXCEPTION
					WHEN NO_DATA_FOUND THEN
						NULL; 
						--INSERT INTO GLIDE32(int_no,box_no,loc_desc,fault_type,time_rep,start_time,end_time,duration)
						--VALUES(c1.rc_no,c1.box_no,Common.EXTRACT_REPEAT_STRING(C1.LOC_DESC),c1.fault_type,c1.time_contrs,NULL,NULL,NULL);
				END;	

				IF l_isToday=FALSE THEN
				
				   BEGIN
					   
						SELECT --DECODE(alarm_type,6,'ST',14,'NC'),
						  		 TO_CHAR(START_TIME, 'hh24:mi'),   
						  		 TO_CHAR(END_TIME, 'hh24:mi'), 
							 	 ROUND((TRUNC(END_TIME,'mi')-TRUNC(START_TIME,'mi'))*1440) 
						INTO   l_start_time,l_end_time,l_min
						FROM 	 HIST_GLIDE_TECHNICAL_ALARM 
						WHERE  alarm_type IN (6,14)
						AND	 TRUNC(START_TIME) = p_selecteddate
						AND	 TO_DATE(TO_CHAR(p_selecteddate,'DD/MM/YYYY')||c1.time_contrs,'DD/MM/YYYY HH24:MI') BETWEEN START_TIME AND   
						  		 END_TIME
						AND	 ROUND((TRUNC(END_TIME,'mi')-TRUNC(START_TIME,'mi'))*1440)>=5
						AND	 c1.RC_NO = HIST_GLIDE_TECHNICAL_ALARM.GLIDE_SOURCE_ID		 
		 		 		AND	 SUBSTR(c1.time_contrs,1,2)*60+SUBSTR(c1.time_contrs,4,2)-
							 TO_CHAR(START_TIME, 'hh24')*60 - TO_CHAR(START_TIME, 'mi') = 
							 (SELECT MIN(SUBSTR(c1.time_contrs,1,2)*60+SUBSTR(c1.time_contrs,4,2)-
						  	 		 TO_CHAR(START_TIME, 'hh24')*60 - TO_CHAR(START_TIME, 'mi')) 
							  FROM 	 HIST_GLIDE_TECHNICAL_ALARM
							  WHERE  TO_DATE(TO_CHAR(p_selecteddate,'DD/MM/YYYY')||c1.time_contrs,'DD/MM/YYYY HH24:MI') BETWEEN START_TIME AND 
						  	  		 END_TIME
							  AND	 ROUND((TRUNC(END_TIME,'mi')-TRUNC(START_TIME,'mi'))*1440)>=5
				 			  AND	 TRUNC(START_TIME)  = p_selecteddate
							  AND	 alarm_type IN (6,14)
							  AND 	 c1.RC_NO = HIST_GLIDE_TECHNICAL_ALARM.GLIDE_SOURCE_ID);
						
						INSERT INTO GLIDE32(int_no,box_no,loc_desc,fault_type,time_rep,start_time,end_time,duration)
						VALUES(c1.rc_no,c1.box_no,EXTRACT_REPEAT_STRING(C1.LOC_DESC),c1.fault_type,c1.time_contrs,l_start_time,l_end_time,
						LPAD(TRUNC(l_min/60)||':'||(l_min-TRUNC(l_min/60)*60),5,0));
					
						EXCEPTION
						WHEN NO_DATA_FOUND THEN
							 
						INSERT INTO GLIDE32(int_no,box_no,loc_desc,fault_type,time_rep,start_time,end_time,duration)
						VALUES(c1.rc_no,c1.box_no,EXTRACT_REPEAT_STRING(C1.LOC_DESC),c1.fault_type,c1.time_contrs,NULL,NULL,NULL);
					END;	
				
				END IF;
				  
				
END LOOP;
				  
END Sp_Glide32;

PROCEDURE Sp_GLIDE33
IS

l_month	  VARCHAR2(6);

BEGIN

--DELETE FROM GLIDE33_LIGHTS WHERE YYYYMM < TO_CHAR(ADD_MONTHS(SYSDATE,-100),'YYYYMM');

SELECT TO_CHAR(ADD_MONTHS(SYSDATE,-1),'YYYYMM') INTO l_month FROM dual;

DELETE FROM GLIDE33_LIGHTS WHERE YYYYMM = l_month;

INSERT INTO GLIDE33_LIGHTS(YYYYMM,No_of_light) SELECT l_month, COUNT(1) FROM GIS_GLIDE_SITE;  
COMMIT;

END SP_GLIDE33;

PROCEDURE Sp_Glide35 (p_month IN VARCHAR2)
IS

BEGIN 
	
   --EXECUTE IMMEDIATE 'truncate table glide35'; 
   -- Retrieve those service time records from user uploaded data
   FOR c1 IN (SELECT RC_NO,TIME_SHUTDOWN,TIME_BOOTUP
   	   	  	 		 FROM GLIDE_DAILY_FAULTS
					 WHERE TO_CHAR(TIME_SHUTDOWN,'YYYYMM') = p_month 
					 AND (UPPER(RC_NO ) IN ('SCMS','VAX') OR UPPER(RC_NO) LIKE 'RC%' )
					 AND TIME_SHUTDOWN > TO_DATE('1/1/1970','dd/mm/yyyy')
					 AND TIME_BOOTUP > TO_DATE('1/1/1970','dd/mm/yyyy')) LOOP
	INSERT INTO GLIDE35(REGION,STR_DATE,WEEK_DAY,FROM_TO,SERVICE)
	VALUES(UPPER(c1.RC_NO),TO_CHAR(c1.TIME_SHUTDOWN,'DD-Mon'),
	SUBSTR(TO_CHAR(c1.TIME_SHUTDOWN,'DAY'),1,3),
	TO_CHAR(c1.TIME_SHUTDOWN,'HH24:MI')||'-'||TO_CHAR(c1.TIME_BOOTUP,'HH24:MI'),
	ROUND((c1.TIME_BOOTUP-c1.TIME_SHUTDOWN)*24,2));
   END LOOP;
   
 /*  -- Retrieve those fault time records from user uploaded data with 'unreachable' in fault_type and value in time_report_contractor, eg RC6
   FOR c1 IN (SELECT RC_NO,REP_DATE,TIME_RPT_CONTRS,TIME_CLEARED
   	   	  	 		 FROM GLIDE_DAILY_FAULTS
					 WHERE TO_CHAR(REP_DATE,'YYYYMM') = p_month 
					 AND UPPER(RC_NO) LIKE 'RC%' 
					 AND UPPER(FAULT_TYPE) = 'UNREACHABLE'
					 AND TIME_RPT_CONTRS IS NOT NULL) LOOP
	INSERT INTO GLIDE35(REGION,STR_DATE,WEEK_DAY,FROM_TO,FAULT)
	VALUES(UPPER(c1.RC_NO),TO_CHAR(c1.REP_DATE,'DD-Mon'),
	SUBSTR(TO_CHAR(c1.REP_DATE,'DAY'),1,3),
	c1.TIME_RPT_CONTRS||'-'||TO_CHAR(c1.TIME_CLEARED,'HH24:MI'),
	ROUND((TO_DATE(c1.TIME_CLEARED,'DD/MM/YYYY HH24:MI')-TO_DATE(c1.REP_DATE||' '||c1.TIME_RPT_CONTRS,'DD/MM/YYYY HH24:MI'))*24,2));
   END LOOP;
   */
   -- Retrieve those fault time records from system
   FOR c1 IN (SELECT SYS_ID,DOWN_TIME,UP_TIME
   	   	  	 		 FROM HIST_HEALTH_STATUS
					 WHERE TO_CHAR(DOWN_TIME,'YYYYMM') = p_month 
					 AND (UPPER(SYS_ID) IN ('SCMS','VAX') OR UPPER(SYS_ID) LIKE 'RC%' )
					 AND DOWN_TIME > TO_DATE('1/1/1970','dd/mm/yyyy')
					 AND UP_TIME > TO_DATE('1/1/1970','dd/mm/yyyy')) LOOP
	INSERT INTO GLIDE35(REGION,STR_DATE,WEEK_DAY,FROM_TO,FAULT)
	VALUES(UPPER(c1.SYS_ID),TO_CHAR(c1.DOWN_TIME,'DD-Mon'),SUBSTR(TO_CHAR(c1.DOWN_TIME,'DAY'),1,3),
	TO_CHAR(c1.DOWN_TIME,'HH24:MI')||'-'||TO_CHAR(c1.UP_TIME,'HH24:MI'),
	ROUND((c1.UP_TIME-c1.DOWN_TIME)*24,2));
   END LOOP;


INSERT INTO GLIDE35 (REGION,STR_DATE,WEEK_DAY,FROM_TO,SERVICE,FAULT)
SELECT DISTINCT region_name,NULL,NULL,NULL,NULL,NULL FROM region WHERE region_name NOT IN (SELECT region FROM GLIDE35);

INSERT INTO GLIDE35 (REGION,STR_DATE,WEEK_DAY,FROM_TO,SERVICE,FAULT)
SELECT DISTINCT 'SCMS',NULL,NULL,NULL,NULL,NULL FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM GLIDE35 WHERE region = 'SCMS');

INSERT INTO GLIDE35 (REGION,STR_DATE,WEEK_DAY,FROM_TO,SERVICE,FAULT)
SELECT DISTINCT 'VAX',NULL,NULL,NULL,NULL,NULL FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM GLIDE35 WHERE region = 'VAX');

    
END Sp_Glide35;



PROCEDURE Sp_Glide36
IS

l_quarter 			 VARCHAR2(7);

BEGIN 

	SELECT TO_CHAR(SYSDATE-70,'YYYY')||'-Q'||TO_CHAR(SYSDATE-70,'Q') INTO l_quarter FROM dual;
	--DELETE GLIDE36 WHERE QUARTER = l_quarter;
	COMMIT;
	
	FOR c1 IN (SELECT ALL SITE_INVENTORY.CTRL_BOX_NO, SITE_INVENTORY.TELE_LINE_NO, 
					REGION.REGION_NAME, COUNT(SITE_DETECTOR_CONFIG.DETECTOR_NO) no_of_detector, GIS_INTERSECTION.LOC_DESC, 
					SITE_INVENTORY.CTRL_TYPE, SITE_INVENTORY.SITE_ID
					--INTO l_box_no,l_tele_line,l_rc_no,l_no_of_det,l_loc,l_ctrl_type,l_int_no
					FROM REGION, SITE_DETECTOR_CONFIG, GIS_INTERSECTION, GIS_GLIDE_SITE, SITE_INVENTORY
					WHERE ((GIS_GLIDE_SITE.NODE_ID = GIS_INTERSECTION.NODE_ID)
					AND (REGION.SITE_ID = GIS_GLIDE_SITE.SITE_ID)
					AND (REGION.SITE_ID = SITE_INVENTORY.SITE_ID)
					AND (REGION.SITE_ID = SITE_DETECTOR_CONFIG.SITE_ID))
					GROUP BY  SITE_INVENTORY.SITE_ID, SITE_INVENTORY.CTRL_BOX_NO, SITE_INVENTORY.TELE_LINE_NO, 
							  REGION.REGION_NAME,  GIS_INTERSECTION.LOC_DESC, 
							  SITE_INVENTORY.CTRL_TYPE) LOOP
	
		INSERT INTO GLIDE36(QUARTER,RC_NO,INT_NO,BOX_NO,LOC_DESC,NO_OF_DET,TELE_LINE_NO,CTRL_TYPE)
		VALUES(l_quarter,c1.REGION_NAME,c1.SITE_ID,c1.CTRL_BOX_NO,c1.LOC_DESC,c1.no_of_detector,c1.TELE_LINE_NO,c1.CTRL_TYPE);	  
		
		COMMIT;
	END LOOP;

END Sp_Glide36;

END Glide;

/
