rem Chen Gang, May 21, 2003
rem create cpp and header files from idl
rem with insert into any
rem idl2cpp -no_tie -type_code_info -corba_style -src_suffix cpp -hdr_suffix h oi_emas2_interface.idl 
rem without insert into any
rem idl2cpp -no_tie -src_suffix cpp -hdr_suffix h oi_emas2_interface.idl


idl2cpp -retain_comments -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa .\itransportIDL.idl
idl2cpp -retain_comments -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa .\sim_ifmIDL.idl
idl2cpp -retain_comments -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa .\dem_simIDL.idl
idl2cpp -retain_comments -namespace -no_pretty_print -no_stdstream -type_code_info -src_suffix cpp -hdr_suffix h -no_boa .\ifm_simIDL.idl



pause