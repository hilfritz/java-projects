rem -------------------------------------------------------------------------
rem  Name          : reset_motion_sequence.sql
rem  Author        : Suharman
rem  Creation Date : 16/04/2015
rem  Description   : This script is used to list roles granted to users.
rem                  Run by SYSTEM
rem -------------------------------------------------------------------------
rem  Change History :
rem  Change By      :
rem  Date           :
rem  Remarks        :
rem -------------------------------------------------------------------------


rem ***  Environment Setup ***
set define off;
column dt new_val timestring
set termout off
select to_char(sysdate, 'YYYYMMDD-HH24MISS') dt from dual;
set termout on

column script_file format a30
column run_date format a20
column database format a22
column username format a15
set pagesize 66
set linesize 100
set feedback on
set serveroutput on 

spool reset_motion_sequence&2_&timestring..log

PROMPT  Drop RPS Sequence .....
DROP SEQUENCE UMHINTERFACE.MOTION_AUTOKEY_SL_SEQ;

PROMPT  Create SL Sequence .....
CREATE SEQUENCE UMHINTERFACE.MOTION_AUTOKEY_SL_SEQ
  START WITH 0
  INCREMENT BY 2
  MAXVALUE 999999999999999999999999999
  MINVALUE 0
  NOCYCLE
  NOCACHE
  NOORDER;

PROMPT   Create Synonym for SL Sequence .....
CREATE PUBLIC SYNONYM MOTION_AUTOKEY_SL_SEQ FOR UMHINTERFACE.MOTION_AUTOKEY_SL_SEQ;

PROMPT   Grant for SL Sequence .
GRANT ALTER, SELECT ON UMHINTERFACE.MOTION_AUTOKEY_SL_SEQ TO USR_INT;

PROMPT  Drop RPS Sequence ....
DROP SEQUENCE UMHINTERFACE.MOTION_AUTOKEY_RPS_SEQ;

PROMPT  Create RPS Sequence .....
CREATE SEQUENCE UMHINTERFACE.MOTION_AUTOKEY_RPS_SEQ
  START WITH 0
  INCREMENT BY 2
  MAXVALUE 999999999999999999999999999
  MINVALUE 0
  NOCYCLE
  CACHE 20
  NOORDER;

PROMPT   Create Synonym for SL Sequence .....
CREATE PUBLIC SYNONYM MOTION_AUTOKEY_SL_SEQ FOR UMHINTERFACE.MOTION_AUTOKEY_RPS_SEQ;

PROMPT Grant for SL Sequence .....
GRANT ALTER, SELECT ON UMHINTERFACE.MOTION_AUTOKEY_RPS_SEQ TO USR_INT;

PROMPT Update SEED .....
UPDATE UMHINTERFACE.MOTION_AUTOKEY SET SEED='00000000', updated_dt=sysdate WHERE PREFIX='RPS/';
UPDATE UMHINTERFACE.MOTION_AUTOKEY SET SEED='00000000', updated_dt=sysdate WHERE PREFIX='SL/';

COMMIT;

spool off