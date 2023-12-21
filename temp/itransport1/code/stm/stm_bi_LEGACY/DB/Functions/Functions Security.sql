--------------------------------------------------------
--  File created - Wednesday-October-24-2012   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Function PWDDECRYPTION
--------------------------------------------------------

  CREATE OR REPLACE FUNCTION "DBO"."PWDDECRYPTION" (p_pwd_encryted IN VARCHAR2) RETURN varchar2 IS
/******************************************************************************
 
   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        09-JUL-2004   Liu Dong Shan    1. Created this procedure.

******************************************************************************/
encrypted_raw 		raw(2048);
raw_key				raw(128);
decrypted_raw 		raw(2048);
decrypted_string    varchar2(30);

BEGIN
	
    dbms_obfuscation_toolkit.DESDecrypt( input_string=>p_pwd_encryted, key_string=>'LTACETSTATSPWD', decrypted_string=>decrypted_string );
    decrypted_string := rtrim( decrypted_string, chr(195) );
    
    RETURN decrypted_string;
  
    --encrypted_raw:=utl_raw.cast_to_raw(p_pwd_encryted);
    --raw_key:=utl_raw.cast_to_raw('LTACETSTATSPWD');

    --dbms_obfuscation_toolkit.DESDecrypt(input=>encrypted_raw,key=>raw_key,decrypted_data=>decrypted_raw);

    --RETURN replace(utl_raw.cast_to_varchar2(decrypted_raw),chr(195),null);

    exception
    when others then
    dbms_output.put_line('Error: '||SUBSTR(SQLERRM, 1, 300));
    return('error');													 
END;

/
--------------------------------------------------------
--  DDL for Function PWDDECRYPTION_OLD
--------------------------------------------------------

  CREATE OR REPLACE FUNCTION "DBO"."PWDDECRYPTION_OLD" (p_pwd_encryted IN VARCHAR2) RETURN varchar2 IS
/******************************************************************************
 
   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        09-JUL-2004   Liu Dong Shan    1. Created this procedure.

******************************************************************************/
encrypted_raw 		raw(2048);
raw_key				raw(128);
decrypted_raw 		raw(2048);

BEGIN
	
	encrypted_raw:=utl_raw.cast_to_raw(p_pwd_encryted);
	raw_key:=utl_raw.cast_to_raw('LTACETSTATSPWD');

	dbms_obfuscation_toolkit.DESDecrypt(input=>encrypted_raw,key=>raw_key,decrypted_data=>decrypted_raw);
			  
	RETURN replace(utl_raw.cast_to_varchar2(decrypted_raw),chr(195),null);
	
	exception
	when others then
	dbms_output.put_line('Error: '||SUBSTR(SQLERRM, 1, 300));
	return('error');														 
END;

/
--------------------------------------------------------
--  DDL for Function PWDENCRYPTION
--------------------------------------------------------

  CREATE OR REPLACE FUNCTION "DBO"."PWDENCRYPTION" (p_pwd IN VARCHAR2) RETURN varchar2 IS
/******************************************************************************
 
   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        09-JUL-2004   Liu Dong Shan    1. Created this function.
   2.0        14-JUN-2012   Harvy Torres     1. To Support the new STM

******************************************************************************/
raw_input			raw(128);
raw_key				raw(128);

encrypted_raw 		raw(2048);
encrypted_string	varchar2(2048);

remainder	  		varchar2(22);

encoded_pwd			varchar2(8);
encoded_pwd_string  varchar2(30);

char1				char:=chr(195);	
BEGIN							   
	
	    encoded_pwd_string := rpad( p_pwd, (trunc(length(p_pwd)/8)+1)*8, chr(195) );
   dbms_obfuscation_toolkit.DESEncrypt( input_string=>encoded_pwd_string , key_string=>'LTACETSTATSPWD', encrypted_string=>encrypted_string );

    RETURN encrypted_string;



    exception
    when others then
    dbms_output.put_line('Error: '||SUBSTR(SQLERRM, 1, 300));
    return 'error';

	
END;

/
--------------------------------------------------------
--  DDL for Function PWDENCRYPTION_OLD
--------------------------------------------------------

  CREATE OR REPLACE FUNCTION "DBO"."PWDENCRYPTION_OLD" (p_pwd IN VARCHAR2) RETURN varchar2 IS
/******************************************************************************
 
   REVISIONS:
   Ver        Date        Author           Description
   ---------  ----------  ---------------  ------------------------------------
   1.0        09-JUL-2004   Liu Dong Shan    1. Created this function.

******************************************************************************/
raw_input			raw(128);
raw_key				raw(128);

encrypted_raw 		raw(2048);
encrypted_string	varchar2(2048);

remainder	  		varchar2(22);

encoded_pwd			varchar2(8);
	
char1				char:=chr(195);	
BEGIN							   
	
	
	encoded_pwd:=rpad(p_pwd,8,chr(195));
	
	raw_input:=utl_raw.cast_to_raw(encoded_pwd);
	
	raw_key:=utl_raw.cast_to_raw('LTACETSTATSPWD');
	
	dbms_output.put_line(utl_raw.cast_to_varchar2(raw_key));
							
	dbms_obfuscation_toolkit.DESEncrypt(input=>raw_input,key=>raw_key,encrypted_data=>encrypted_raw);
	
	RETURN utl_raw.cast_to_varchar2(encrypted_raw)||remainder;
	
	--utl_raw.cast_to_varchar2(encrypted_raw);
	
	exception
	when others then
	dbms_output.put_line('Error: '||SUBSTR(SQLERRM, 1, 300));
	return 'error';
	
END;

/
