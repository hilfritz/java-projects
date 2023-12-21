rem Chen Gang, May 21, 2003
rem create cpp and header files from idl
rem with insert into any
rem idl2cpp -no_tie -type_code_info -corba_style -src_suffix cpp -hdr_suffix h oi_emas2_interface.idl 
rem without insert into any
rem idl2cpp -no_tie -src_suffix cpp -hdr_suffix h oi_emas2_interface.idl


rem d:
rem set path=C:\BES\jdk\bin;C:\Program Files\Microsoft Visual Studio\VC98\Bin;%path%
rem d:

CD ..\stub
idl2cpp -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\oi_emas2_data.idl
idl2cpp -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\oi_emas_data.idl
idl2cpp -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\oi_glide_data.idl
idl2cpp -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\itransportIDL.idl
idl2cpp -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\itransportIDL_ea.idl
idl2cpp -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\oi_iw_data.idl
idl2cpp -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\oi_umh_data.idl

idl2cpp -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\oi_kpe_data.idl

idl2cpp -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\oi_je3_data.idl

idl2cpp -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\oi_st_data.idl

idl2cpp -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\oi_ers_data.idl

idl2cpp -namespace -no_pretty_print -no_stdstream -src_suffix cpp -hdr_suffix h -no_boa ..\IDL\oi_iw_interface.idl

pause