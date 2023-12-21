rem -------------------------------------------------------------------------
rem  Name          : stat04.log
rem  Author        : Suharman
rem  Creation Date : 21/09/2011
rem  Description   : This script is used to create statadmin proxy user for DBO 
rem                  database schema. This user is likely to have more privileges 
rem                  (like admin user).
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

spool stat04.log

select 	'Log of stat04.sql run in : ' script_file,global_name||' on ' database,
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
PROMPT CREATING USER statadmin .......
drop user statadmin;
CREATE USER statadmin IDENTIFIED BY RANDOM DEFAULT TABLESPACE users QUOTA UNLIMITED ON users;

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
		stmt := stmt || ' GRANT INSERT, SELECT, DELETE, UPDATE ON ' || rec.table_name || ' TO STATADMIN WITH GRANT OPTION ';
		
		--DBMS_OUTPUT.PUT_LINE(stmt);
		
		execute immediate stmt;
	end loop;
end;
/

PROMPT GRANTING the permission...
GRANT STAT_SYS_ROLE TO statadmin;
GRANT CREATE SESSION TO statadmin WITH ADMIN OPTION;

GRANT CREATE USER TO statadmin WITH ADMIN OPTION;
GRANT DROP USER TO statadmin WITH ADMIN OPTION;

GRANT CREATE ROLE TO statadmin WITH ADMIN OPTION;
GRANT ALTER USER TO statadmin WITH ADMIN OPTION;

GRANT EXECUTE ON PKG_STAT_ACM TO statadmin WITH GRANT OPTION;
GRANT EXECUTE ON DBO.PWDDEcryption TO statadmin WITH GRANT OPTION;
GRANT EXECUTE ON DBO.PWDEncryption TO statadmin WITH GRANT OPTION;

GRANT GRANT ANY OBJECT PRIVILEGE TO statadmin WITH ADMIN OPTION;

ALTER USER statadmin GRANT CONNECT THROUGH stat_ora_conn;

spool off
