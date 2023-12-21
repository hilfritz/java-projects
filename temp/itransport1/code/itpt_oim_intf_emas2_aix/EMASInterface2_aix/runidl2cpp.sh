#Chen Gang, May 21, 2003
#create cpp and header files from idl
#with insert into any
#idl2cpp -no_tie -type_code_info -corba_style -src_suffix cpp -hdr_suffix h oi_emas2_interface.idl 
#without insert into any
#idl2cpp -no_tie -src_suffix cpp -hdr_suffix h oi_emas2_interface.idl
idl2cpp -namespace -type_code_info -src_suffix cpp -hdr_suffix h -no_boa ./oi_emas2_data.idl
idl2cpp -namespace -src_suffix cpp -hdr_suffix h -no_boa ./oi_emas2_interface.idl
