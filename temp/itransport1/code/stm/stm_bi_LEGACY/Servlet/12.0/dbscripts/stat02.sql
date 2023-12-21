rem -------------------------------------------------------------------------
rem  Name          : stat02.log
rem  Author        : Suharman
rem  Creation Date : 21/09/2011
rem  Description   : This script is used to create oracle connection user for DBO 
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

spool stat02.log

select 	'Log of stat02.sql run in : ' script_file,global_name||' on ' database,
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

PROMPT Creating STAT_SYS_ROLE role .....
drop role STAT_SYS_ROLE;
CREATE ROLE STAT_SYS_ROLE NOT IDENTIFIED;

declare
	cursor c1 is
		select table_name from all_tables
			where owner = 'DBO'
			order by table_name;
	stmt varchar2(1000);
begin
	for rec in c1 
	loop
		stmt := '';
		stmt := stmt || ' GRANT INSERT, SELECT, DELETE, UPDATE ON ' || rec.table_name || ' TO STAT_SYS_ROLE';
		
		--DBMS_OUTPUT.PUT_LINE(stmt);
		
		execute immediate stmt;
	end loop;
end;
/

PROMPT CREATING USER stat_ora_conn .......
DROP USER stat_ora_conn;
CREATE USER stat_ora_conn IDENTIFIED BY stat_ora_conn DEFAULT TABLESPACE users QUOTA UNLIMITED ON users;
GRANT CONNECT, RESOURCE TO stat_ora_conn;
GRANT CREATE SESSION TO stat_ora_conn;

spool off
