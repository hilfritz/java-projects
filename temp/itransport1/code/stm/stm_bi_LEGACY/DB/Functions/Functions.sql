--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Function CHECKDATE
--------------------------------------------------------

  CREATE OR REPLACE FUNCTION "DBO"."CHECKDATE" (p_days IN VARCHAR2, p_date DATE) RETURN VARCHAR2
IS
BEGIN
  return SUBSTR(p_days, TO_CHAR(p_date,'d'), 1);
END CHECKDATE; 
/
--------------------------------------------------------
--  DDL for Function GETLONG
--------------------------------------------------------

  CREATE OR REPLACE FUNCTION "DBO"."GETLONG" ( p_tname in varchar2,
                                         p_cname in varchar2,
                                         p_rowid in rowid ) return varchar2
   as
        l_cursor    integer default dbms_sql.open_cursor;
        l_n         number;
        l_long_val  varchar2(4000);
        l_long_len  number;
        l_buflen    number := 4000;
       l_curpos    number := 0;
   begin
       dbms_sql.parse( l_cursor,'select ' || p_cname || ' from ' || p_tname ||' where rowid = :x',dbms_sql.native );
       dbms_sql.bind_variable( l_cursor, ':x', p_rowid ); 
       dbms_sql.define_column_long(l_cursor, 1);
       l_n := dbms_sql.execute(l_cursor);
 
       if (dbms_sql.fetch_rows(l_cursor)>0)
       then
          dbms_sql.column_value_long(l_cursor, 1, l_buflen, l_curpos ,
                                     l_long_val, l_long_len );
      end if;
      dbms_sql.close_cursor(l_cursor);
      return l_long_val;
   end getlong;
   
/
--------------------------------------------------------
--  DDL for Function HHMMSS
--------------------------------------------------------

  CREATE OR REPLACE FUNCTION "DBO"."HHMMSS" (date_time IN DATE) RETURN VARCHAR2 
deterministic
IS
/******************************************************************************
 
   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        4/13/2004   Liu Dong Shan    1. Created this function.

******************************************************************************/

BEGIN
	RETURN TO_CHAR(date_time,'hh24:mi:ss');
END;

/
--------------------------------------------------------
--  DDL for Function NUMTOTABLE
--------------------------------------------------------

  CREATE OR REPLACE FUNCTION "DBO"."NUMTOTABLE" (p_str IN VARCHAR2) RETURN NumTabType IS
/******************************************************************************
 
   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        4/13/2004   Liu Dong Shan    1. Created this procedure.

******************************************************************************/
l_str	LONG DEFAULT p_str||',';
l_n		NUMBER;
l_data	Numtabtype:=Numtabtype();

BEGIN
	LOOP
		l_n:=INSTR(l_str,',');
		EXIT WHEN (NVL(l_n,0)=0);
		l_data.extend;
		l_data(l_data.COUNT):=LTRIM(RTRIM(SUBSTR(l_str,1,l_n-1)));
		l_str:=SUBSTR(l_str,l_n+1);
	END LOOP;		
	RETURN l_data;
END;

/
--------------------------------------------------------
--  DDL for Function STRTOTABLE
--------------------------------------------------------

  CREATE OR REPLACE FUNCTION "DBO"."STRTOTABLE" (p_str IN VARCHAR2) RETURN StrTabType IS
/******************************************************************************
 
   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        4/13/2004   Liu Dong Shan    1. Created this procedure.

******************************************************************************/
l_str	LONG DEFAULT p_str||',';
l_n		NUMBER;
l_data	strtabtype:=strtabtype();

BEGIN
	LOOP
		l_n:=INSTR(l_str,',');
		EXIT WHEN (NVL(l_n,0)=0);
		l_data.extend;
		l_data(l_data.COUNT):=LTRIM(RTRIM(SUBSTR(l_str,1,l_n-1)));
		l_str:=SUBSTR(l_str,l_n+1);
	END LOOP;		
	RETURN l_data;
END;

/
