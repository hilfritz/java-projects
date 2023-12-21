REM ---------------------------------------------------------------------
REM NAME          : stat05a.sql
REM Author        : Suharman Djaja
REM Creation Date : 06-10-2011
REM Description   : Create STAT ACM Procedures on secondary database schema ITRHIS/ITRDEV.
REM Run By        : DBO
REM ---------------------------------------------------------------------

rem ***  Environment Setup ***

column script_file format a30
column run_date format a20
column database format a22
column username format a15
SET pagesize 66
SET linesize 100
SET feedback off
SET scan off

SPOOL stat05a.log

select 	'Log of stat05a.sql run in : ' script_file,global_name||' on ' database,
	 to_char(sysdate, 'dd-Mon-yyyy hh:mi A.M.') run_date, ' by '||user username
	 from	global_name;

SET heading  on
SET feedback on
SET echo on
SET linesize 2500
SET trimspool on
SET trim on
SET time on

CREATE OR REPLACE PACKAGE DBO.PKG_STAT_ACM AUTHID CURRENT_USER
AS
    PROCEDURE CREATE_ROLE(p_role_name IN VARCHAR2);
    PROCEDURE DELETE_ROLE(p_role_name IN VARCHAR2);
    PROCEDURE GRANT_ROLE_TO_ROLE(p_group IN VARCHAR2, p_role IN VARCHAR2, p_obj_owner IN VARCHAR2);
    PROCEDURE REVOKE_ROLE_FROM_ROLE(p_group IN VARCHAR2, p_role IN VARCHAR2);
    PROCEDURE GRANT_ROLE_TO_USER(p_user IN VARCHAR2, p_role IN VARCHAR2, p_is_admin IN VARCHAR2);
    PROCEDURE REVOKE_ROLE_FROM_USER(p_user IN VARCHAR2, p_role IN VARCHAR2);

    PROCEDURE CREATE_USER(p_user_name IN VARCHAR2);
    PROCEDURE DELETE_USER(p_user_name IN VARCHAR2);
    PROCEDURE GRANT_ADMIN_USER(p_user_name IN VARCHAR2);
    
    PROCEDURE GRANT_PRIVILEGES_TO_USER(p_user IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2);
    PROCEDURE REVOKE_PRIVILEGE_FROM_USER(p_user IN VARCHAR2, p_privilege IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2);
    PROCEDURE REVOKE_PRIVILEGES_FROM_USER(p_user IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2);
    
    PROCEDURE GRANT_PRIVILEGES_TO_ROLE(p_role IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2);
    PROCEDURE REVOKE_PRIVILEGES_FROM_ROLE(p_role IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2);
    PROCEDURE REVOKE_PRIVILEGE_FROM_ROLE(p_role IN VARCHAR2, p_privilege IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2);
end PKG_STAT_ACM;
/

CREATE OR REPLACE PACKAGE BODY DBO.PKG_STAT_ACM
AS
	PROCEDURE CREATE_USER(p_user_name IN VARCHAR2) AS
		l_stmt varchar2(500);
		l_cnt number;
	--PRAGMA AUTONOMOUS_TRANSACTION;
	BEGIN
		l_stmt := 'CREATE USER ' || p_user_name || ' IDENTIFIED BY ' || p_user_name;
        l_stmt := l_stmt || ' default tablespace users temporary tablespace TEMP1';
        dbms_output.put_line('Query : ' || l_stmt);
        EXECUTE IMMEDIATE l_stmt;

        l_stmt := 'GRANT CREATE SESSION TO ' || p_user_name;
        dbms_output.put_line('Query : ' || l_stmt);
        EXECUTE IMMEDIATE l_stmt;
        
        --l_stmt := 'ALTER USER ' || p_user_name || ' GRANT CONNECT THROUGH STAT_ORA_CONN';
        --dbms_output.put_line('Query : ' || l_stmt);
        --EXECUTE IMMEDIATE l_stmt;
        
        --l_stmt := 'GRANT STAT_COM_ROLE TO ' || p_user_name || '';
        --dbms_output.put_line('Query : ' || l_stmt);
        --EXECUTE IMMEDIATE l_stmt;
    
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Creating Oracle User ' || SQLERRM);
    END;

    PROCEDURE GRANT_ADMIN_USER(p_user_name IN VARCHAR2) AS
        l_stmt varchar2(500);
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        l_stmt := 'GRANT CREATE USER, DROP USER, CREATE ROLE TO ' || p_user_name || ' WITH ADMIN OPTION';
        EXECUTE IMMEDIATE l_stmt;
            
        --l_stmt := 'GRANT EXECUTE ON DBO.PWDDEcryption TO ' || p_user_name || ' WITH GRANT OPTION';
        --EXECUTE IMMEDIATE l_stmt;
            
        --l_stmt := 'GRANT EXECUTE ON DBO.PWDEncryption TO ' || p_user_name || ' WITH GRANT OPTION';
        --EXECUTE IMMEDIATE l_stmt;

        --l_stmt := 'GRANT STAT_COM_ROLE TO ' || p_user_name || ' WITH ADMIN OPTION ';
        --EXECUTE IMMEDIATE l_stmt;
        
        --l_stmt := 'GRANT EXECUTE ON DBO.PKG_STAT_ACM TO ' || p_user_name || ' WITH GRANT OPTION';
        --EXECUTE IMMEDIATE l_stmt;
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Grant Admin User ' || SQLERRM);
    END;

    PROCEDURE REVOKE_ADMIN_USER(p_user_name IN VARCHAR2) AS
        l_stmt varchar2(500);
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        l_stmt := 'REVOKE CREATE USER, DROP USER, CREATE ROLE FROM ' || p_user_name || ' ';
        EXECUTE IMMEDIATE l_stmt;
            
        --l_stmt := 'REVOKE EXECUTE ON DBO.PWDDEcryption FROM ' || p_user_name || ' ';
        --EXECUTE IMMEDIATE l_stmt;
            
        --l_stmt := 'REVOKE EXECUTE ON DBO.PWDEncryption FROM ' || p_user_name || ' ';
        --EXECUTE IMMEDIATE l_stmt;

        --l_stmt := 'REVOKE STAT_COM_ROLE FROM ' || p_user_name || ' ';
        --EXECUTE IMMEDIATE l_stmt;
        
        --l_stmt := 'GRANT EXECUTE ON DBO.PKG_STAT_ACM TO ' || p_user_name || ' WITH GRANT OPTION';
        --EXECUTE IMMEDIATE l_stmt;
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Grant Admin User ' || SQLERRM);
    END;
    
    PROCEDURE DELETE_USER(p_user_name IN VARCHAR2) AS
        l_stmt varchar2(500);
        l_cnt number;
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        BEGIN
            SELECT count(1) into l_cnt FROM STM_USER@ITRHIS WHERE upper(USERNAME)=upper(p_user_name);
            
            l_stmt := 'DROP USER ' || p_user_name;
            dbms_output.put_line('Query : ' || l_stmt);
            EXECUTE IMMEDIATE l_stmt;

            EXCEPTION
            WHEN NO_DATA_FOUND THEN
                NULL;
        END;
        
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Deleting Oracle User ' || SQLERRM);
    END;
    
    PROCEDURE CREATE_ROLE(p_role_name IN VARCHAR2) AS
        l_stmt varchar2(500);
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        l_stmt := 'CREATE ROLE ' || replace(p_role_name, ' ', '_');
        dbms_output.put_line('Query : ' || l_stmt);
        EXECUTE IMMEDIATE l_stmt;

    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Creating Oracle Role ' || SQLERRM);
    END;

    PROCEDURE DELETE_ROLE(p_role_name IN VARCHAR2) AS
        l_stmt varchar2(500);
        l_cnt  number:=0;
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        SELECT count(*) into l_cnt FROM USER_ROLE_PRIVS WHERE upper(GRANTED_ROLE)=upper(replace(p_role_name, ' ', '_'));

        IF l_cnt > 0 THEN
           l_stmt := 'DROP ROLE ' || replace(p_role_name, ' ', '_');
           dbms_output.put_line('Query : ' || l_stmt);
           EXECUTE IMMEDIATE l_stmt;
        END IF;
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Deleting Oracle Role ' || SQLERRM);
    END;

    PROCEDURE GRANT_ROLE_TO_ROLE(p_group IN VARCHAR2, p_role IN VARCHAR2, p_obj_owner IN VARCHAR2) AS
        l_stmt varchar2(500);
        l_cnt number;
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        l_stmt := 'GRANT ' || replace(p_role, ' ', '_') || ' TO ' || replace(p_group, ' ', '_');
        dbms_output.put_line('Query : ' || l_stmt);
        EXECUTE IMMEDIATE l_stmt;
        
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Granting Oracle Role to Group ' || SQLERRM);
    END;

    PROCEDURE REVOKE_ROLE_FROM_ROLE(p_group IN VARCHAR2, p_role IN VARCHAR2) AS
        l_stmt varchar2(500);
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        l_stmt := 'REVOKE ' || replace(p_role, ' ', '_') || ' FROM ' || replace(p_group, ' ', '_');
        dbms_output.put_line('Query : ' || l_stmt);
        EXECUTE IMMEDIATE l_stmt;
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Revoking Oracle Role from Group ' || SQLERRM);
    END;

    PROCEDURE GRANT_ROLE_TO_USER(p_user IN VARCHAR2, p_role IN VARCHAR2, p_is_admin IN VARCHAR2) AS
        l_stmt varchar2(500);
        l_cnt number;
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        
        l_stmt := 'GRANT ' || replace(p_role, ' ', '_') || ' TO ' || replace(p_user, ' ', '_');
        IF (p_is_admin = 'Y') THEN
           l_stmt := l_stmt || ' WITH ADMIN OPTION ';
        END IF;
        dbms_output.put_line('Query : ' || l_stmt);
        EXECUTE IMMEDIATE l_stmt;
        
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Granting Oracle Role to User ' || SQLERRM);
    END;

    PROCEDURE REVOKE_ROLE_FROM_USER(p_user IN VARCHAR2, p_role IN VARCHAR2) AS
        l_stmt varchar2(500);
        l_cnt  number:=0;
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        SELECT count(*) into l_cnt FROM USER_ROLE_PRIVS WHERE upper(GRANTED_ROLE)=upper(replace(p_role, ' ', '_'));

        IF l_cnt > 0 THEN
            l_stmt := 'REVOKE ' || replace(p_role, ' ', '_') || ' FROM ' || replace(p_user, ' ', '_');
            dbms_output.put_line('Query : ' || l_stmt);
            EXECUTE IMMEDIATE l_stmt;
        END IF;
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Revoking Oracle Role from User ' || SQLERRM);
    END;
    
    PROCEDURE GRANT_PRIVILEGES_TO_USER(p_user IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2) AS
        l_stmt varchar2(500);
        l_cnt number;
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        
        l_stmt := 'GRANT ' || replace(p_privileges, ' ', '_') || ' ON ' || p_object || ' TO ' || replace(p_user, ' ', '_');
        IF (p_is_admin = 'Y') THEN
           l_stmt := l_stmt || ' WITH GRANT OPTION ';
        END IF;
        dbms_output.put_line('Query : ' || l_stmt);
        EXECUTE IMMEDIATE l_stmt;
        
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Granting Privileges to User ' || SQLERRM);
    END;
    
    PROCEDURE REVOKE_PRIVILEGE_FROM_USER(p_user IN VARCHAR2, p_privilege IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2) AS
        l_stmt varchar2(500);
        l_cnt number:= 0;
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        SELECT COUNT(*) INTO l_cnt FROM USER_TAB_PRIVS WHERE UPPER(GRANTEE) = UPPER(p_user) AND UPPER(PRIVILEGE) = UPPER(p_privilege) AND UPPER(TABLE_NAME)=UPPER(p_object);

        IF l_cnt > 0 THEN
           l_stmt := 'REVOKE ' || replace(p_privilege, ' ', '_') || ' ON ' || p_object || ' FROM ' || replace(p_user, ' ', '_');
           dbms_output.put_line('Query : ' || l_stmt);
           EXECUTE IMMEDIATE l_stmt;
        END IF;
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Revoke Privileges from User ' || SQLERRM);
    END;
    
    PROCEDURE REVOKE_PRIVILEGES_FROM_USER(p_user IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2) AS
        l_stmt varchar2(500);
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        l_stmt := 'REVOKE ' || replace(p_privileges, ' ', '_') || ' ON ' || p_object || ' FROM ' || replace(p_user, ' ', '_');
        dbms_output.put_line('Query : ' || l_stmt);
        EXECUTE IMMEDIATE l_stmt;
        
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Revoke Privileges from User ' || SQLERRM);
    END;

    PROCEDURE GRANT_PRIVILEGES_TO_ROLE(p_role IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2) AS
        l_stmt varchar2(500);
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        l_stmt := 'GRANT ' || replace(p_privileges, ' ', '_') || ' ON ' || p_object || ' TO ' || replace(p_role, ' ', '_');
        IF (p_is_admin = 'Y') THEN
           l_stmt := l_stmt || ' WITH GRANT OPTION ';
        END IF;
        dbms_output.put_line('Query : ' || l_stmt);
        EXECUTE IMMEDIATE l_stmt;
        
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Granting Privileges to Role ' || SQLERRM);
    END;
    
    PROCEDURE REVOKE_PRIVILEGES_FROM_ROLE(p_role IN VARCHAR2, p_privileges IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2) AS
        l_stmt varchar2(500);
        l_cnt number:= 0;
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        SELECT count(*) into l_cnt FROM USER_ROLE_PRIVS WHERE upper(GRANTED_ROLE)=upper(replace(p_role, ' ', '_'));

        IF l_cnt < 2 THEN
           l_stmt := 'REVOKE ' || replace(p_privileges, ' ', '_') || ' ON ' || p_object || ' FROM ' || replace(p_role, ' ', '_');
           dbms_output.put_line('Query : ' || l_stmt);
           EXECUTE IMMEDIATE l_stmt;
        END IF;
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Revoke Privileges from Role ' || SQLERRM);
    END;

    PROCEDURE REVOKE_PRIVILEGE_FROM_ROLE(p_role IN VARCHAR2, p_privilege IN VARCHAR2, p_object IN VARCHAR2, p_is_admin IN VARCHAR2) AS
        l_stmt varchar2(500);
        l_cnt number:= 0;
    --PRAGMA AUTONOMOUS_TRANSACTION;
    BEGIN
        SELECT count(*) into l_cnt FROM USER_ROLE_PRIVS WHERE upper(GRANTED_ROLE)=upper(replace(p_role, ' ', '_'));

        IF l_cnt > 0 THEN
           l_stmt := 'REVOKE ' || replace(p_privilege, ' ', '_') || ' ON ' || p_object || ' FROM ' || replace(p_role, ' ', '_');
           dbms_output.put_line('Query : ' || l_stmt);
           EXECUTE IMMEDIATE l_stmt;
        END IF;
    EXCEPTION
        WHEN others THEN
            RAISE_APPLICATION_ERROR(-20002, 'Error While Revoke Privileges from Role ' || SQLERRM);
    END;
END PKG_STAT_ACM;
/


show errors

SPOOL OFF