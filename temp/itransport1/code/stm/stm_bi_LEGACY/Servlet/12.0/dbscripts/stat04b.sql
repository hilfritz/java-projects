rem -------------------------------------------------------------------------
rem  Name          : stat04b.log
rem  Author        : Suharman
rem  Creation Date : 21/09/2011
rem  Description   : This script is used to grant execute on all PROCEDURES for DBO 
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

spool stat04b.log

select 	'Log of stat04b.sql run in : ' script_file,global_name||' on ' database,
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
PROMPT GRANTING EXECUTE PERMISSION statadmin .......

declare
	cursor c1 is
		select object_name from all_objects 
			where owner = 'DBO'
                        and object_type = 'PROCEDURE'
			order by object_name;

	stmt varchar2(1000);
begin
	for rec in c1 
	loop
		stmt := '';
		stmt := stmt || ' GRANT EXECUTE ON ' || rec.object_name || ' TO STATADMIN WITH GRANT OPTION ';
		
		--DBMS_OUTPUT.PUT_LINE(stmt);
		
		execute immediate stmt;
	end loop;
end;
/

spool off
