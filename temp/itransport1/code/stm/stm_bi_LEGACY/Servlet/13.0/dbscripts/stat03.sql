rem -------------------------------------------------------------------------
rem  Name          : statsequence.log
rem  Author        : Suharman
rem  Creation Date : 21/09/2011
rem  Description   : This script is used to create proxy user for DBO 
rem                  database schema. 
rem                  Run by SYSTEM
rem -------------------------------------------------------------------------
rem  Change History :
rem  Change By      :
rem  Date           :
rem  Remarks        :
rem -------------------------------------------------------------------------


rem ***  Environment Setup ***

column script_file format a30
column run_date format a20
column database format a22
column username format a15
set pagesize 66
set linesize 100
set feedback on
set serveroutput on format wrapped

spool statsequence.log

select 	'Log of statsequence.sql run in : ' script_file,global_name||' on ' database,
	 to_char(sysdate, 'dd-Mon-yyyy hh:mi A.M.') run_date, ' by '||user username
	 from	global_name;

set heading  on
set feedback off
set echo on
set linesize 2500
set trimspool on
set trim on
set time on

rem ***  The Main Program  ***

grant select on STATADMINFUNC_SEQ to STAT_SYS_ROLE;
grant select on STATFUNC_SEQ to STAT_SYS_ROLE;
grant select on STATGROUP_SEQ to STAT_SYS_ROLE;
grant select on STATUSER_SEQ to STAT_SYS_ROLE;

spool off