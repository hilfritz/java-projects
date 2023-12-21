#include ../di/admin/files/env_precomp.mk
VBROKERDIR=/usr/local/BES
ORACLE_HOME=/usr/local/oracle_9i

include ./stdmk

SRC =	EMASInterface2.cpp \
	cgMutex.cpp

OBJ =	oi_emas2_data_s.o \
	oi_emas2_data_c.o \
	oi_emas2_interface_s.o \
	oi_emas2_interface_c.o \
	cgMutex.o \
	EMASInterface2.o

XEDILIB = ../di/xe_lib/lxedi.a
#ORALIB = -L$(ORACLE_HOME)/lib -lclntsh  -lld -lm /lib/crt0_64.o -ldl -lc -lm -lpthreads -lodm -lbsd_r -lld -lperfstat  -lm  -lc_r -lpthreads
#ORASYSLIB = /lib/crt0_64.o -ldl -lc -lm -lpthreads -lodm -lbsd_r -lld -lperfstat

EXE = emas2

all: $(OBJ) $(SRC) $(EXE)

clean :
	rm -f *.hh *.cc $(OBJ) $(EXE)

# GENERATE FROM IDLs
oi_emas2_data_s.cc : oi_emas2_data.idl
	@echo "generating oi_emas2_data.idl server ..."
	$(ORBCC) -namespace -type_code_info -no_boa oi_emas2_data.idl

oi_emas2_data_c.cc : oi_emas2_data.idl
	@echo "generating oi_emas2_data.idl client ..."
	$(ORBCC) -namespace -type_code_info -no_boa oi_emas2_data.idl

oi_emas2_interface_s.cc : oi_emas2_interface.idl
	@echo "generating oi_emas2_interface.idl server ..."
	$(ORBCC) -namespace -no_boa oi_emas2_interface.idl

oi_emas2_interface_c.cc : oi_emas2_interface.idl
	@echo "generating oi_emas2_interface.idl client ..."
	$(ORBCC) -namespace  -no_boa oi_emas2_interface.idl

#BUILD BINARY FILE
$(EXE) : $(OBJ) $(XEDILIB)
	echo "Creating exe : $(EXE)..."
	$(CC) $(OBJ) $(XEDILIB)  -o $@ $(LIBPATH) $(LIBORB) $(STDCC_LIBS) $(LIBCOSNM) $(LIBORA) -lpthread -lpthreads -lthread

