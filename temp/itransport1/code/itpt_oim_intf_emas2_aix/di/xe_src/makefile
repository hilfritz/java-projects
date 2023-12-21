#STERIA * Projet Traffic Expert
######################################################################
#
#  Ce fichier est dependant des variables d'environnement :
#  $HOME, $LINT, $ORACLE_HOME, $RTHOME
#
######################################################################
# HISTORY
# VERSION DATE     AUTHOR MODIF   DESCRIPTION
# 1.1     19/12/02 TOH            Creation.
######################################################################
# Inhibition de l'echo des commandes
#
.SILENT:
#
# Ajout du suffixe des fichiers PRO*C ORACLE
#
.SUFFIXES: .pc
#
######################################################################

# USERID = PSLTAG109/itORAdbi@emas
USERID = emas/emas@emas

# @@PORTAGE@@ : Portage PRO*C 2.1 -> 2.2
include ../admin/files/env_precomp.mk
#include /usr/local/oracle_9i/precomp/lib/env_precomp.mk

#
# chemins d'acces aux applications

#
HOME =/home/itptapp/itpt_oim_intf_emas2/tt187/itpt_oim_intf_emas2_aix
AC = $(HOME)/ac
BL = $(HOME)/bl
CO = $(HOME)/co
CG = $(HOME)/cg
LS = $(HOME)/ls
HI = $(HOME)/hi
MC = $(HOME)/mc
SY = $(HOME)/sy
SU = $(HOME)/su
RC = $(HOME)/rc
DI = $(HOME)/di
#
#
# le repertoire de mon application
APPLI=$(DI)
#
#
# definitions des chemins d'acces
#
DIRINC = $(APPLI)/inc
DIRXISRC = $(APPLI)/xi_src
DIRXIINC = $(APPLI)/xi_inc
DIRXILIB = $(APPLI)/xi_lib
DIRXESRC = $(APPLI)/xe_src
DIRXEINC = $(APPLI)/xe_inc
DIRXELIB = $(APPLI)/xe_lib
DIRSH  = $(DIRXESRC)/
#
# repertoires des services externes du bus logiciel
DIRBUSINC = $(BL)/xe_inc
BUSHORLIB = $(BL)/xe_lib/lxeblhor.a
BUSSCGLIB = $(BL)/xe_lib/lxeblscg.a
BUSSUPLIB = $(BL)/xe_lib/lxeblsup.a
BUSSYSLIB = $(BL)/xe_lib/lxeblsys.a
BUSTIMLIB = $(BL)/xe_lib/lxebltim.a
BUSTRALIB = $(BL)/xe_lib/lxebltra.a
BUSORALIB = $(BL)/xe_lib/lxeblora.a
BUSLIB = $(BUSHORLIB) $(BUSSCGLIB) $(BUSSUPLIB) $(BUSSYSLIB) $(BUSTIMLIB) $(BUSTRALIB) $(BUSORALIB)
#
# repertoires des services externes de l'application Acquisition
DIRACINC = $(AC)/xe_inc
DIRACLIB = $(AC)/xe_lib
ACLIB = $(AC)/xe_lib/lxeac.a
#
# repertoires des services externes de l'application Listes
DIRLSINC = $(LS)/xe_inc
DIRLSLIB = $(LS)/xe_lib
LSLIB = $(LS)/xe_lib/lxels.a
#
# repertoires des services externes de l'application Historiques
DIRHIINC = $(HI)/xe_inc
DIRHILIB = $(HI)/xe_lib
HILIB = $(HI)/xe_lib/lxehi.a
#
# repertoires des services externes de l'application Main Courante
DIRMCINC = $(MC)/xe_inc
DIRMCLIB = $(MC)/xe_lib
MCLIB = $(MC)/xe_lib/lxemc.a
#
# repertoires des services externes de l'application Synoptiques
DIRSYINC = $(SY)/xe_inc
DIRSYLIB = $(SY)/xe_lib
SYLIB = $(SY)/xe_lib/lxesy.a
#
# repertoires des services externes de l'application Communication
DIRCOINC = $(CO)/xe_inc
DIRCOLIB = $(CO)/xe_lib
COLIB = $(CO)/xe_lib/lxeco.a
#
# repertoires des services externes de l'application Configuration
DIRCGINC = $(CG)/xe_inc
DIRCGLIB = $(CG)/xe_lib
CGLIB = $(CG)/xe_lib/lxecg.a
#
# repertoires des services externes de l'application Supervision Informatique
DIRSUINC = $(SU)/xe_inc
DIRSULIB = $(SU)/xe_lib
SULIB = $(SU)/xe_lib/lxesu.a
#
# repertoires des services externes de l'application Remote Control
DIRRCINC = $(RC)/xe_inc
DIRRCLIB = $(RC)/xe_lib
RCLIB = $(RC)/xe_lib/lxesu.a
#
# definition des outils de generation
#
CC = cc
#CC =xlC_r
#CC=insight
PCC = $(ORACLE_HOME)/bin/proc
RTLINK = $(RTLINKER)
#
# Definition des options du verificateur syntaxique
#
LINT = RIEN
#LINT = lint
#

# @@PORTAGE@@ : Portage PRO*C 2.1 -> 2.2
LFLAGS = -I$(DIRINC) $(CFLAGS)\
-I$(DIRXIINC)\
-I$(DIRXEINC)\
-I$(RTHOME)/include\
-I$(ORACLE_HOME)/precomp/public
#-D_HPUX_SOURCE
#
# Definition des options de compilation C
#
# @@PORTAGE@@ : Portage PRO*C 2.1 -> 2.2
CFLAGS = -g -qdfp -q64\
-I$(DIRINC) \
-I$(DIRXIINC)\
-I$(DIRXEINC)\
-I$(RTHOME)/include\
-I$(ORACLE_HOME)/precomp/public
#-D_HPUX_SOURCE
#
# Definition des options de generation
#
LDOPTS="-Wl,-a,archive -lV3"
#
# Definition des options du precompilateur ORACLE V7
#
# acces aux librairies oracle
#
LIBHOME=$(ORACLE_HOME)/lib
#Portage Oracle 7.3.4 vers Oracle8
OCISHAREDLIBS=$(TTLIBS) $(LLIBTHREAD)

PROLDLIBS= $(OCISHAREDLIBS)

PROC=$(ORACLE_HOME)/bin/proc

PROCOBJS=$(ORACLE_HOME)/proc/lib/main.o \
        $(ORACLE_HOME)/proc/lib/pcdsfv.o \
        $(ORACLE_HOME)/proc/lib/pcdlut.o

# @@PORTAGE@@ : Portage PRO*C 2.1 -> 2.2
PCCFLAGS =sqlcheck=full\
userid=$(USERID)\
include=$(DIRINC)\
include=$(DIRXEINC)\
include=$(RTHOME)/include\
code=ansi_c\
mode=oracle\
define=_OSF_SOURCE\
include=/$(ORACLE_HOME)/precomp/public\
threads=yes
#cpool=yes\
#cmax=100\
#cmin=2\
#cincr=1\
#ctimeout=5


#USERID = sys/change_on_install
#
###############################################################
########### Zone a modifier par le developpeur ################
###############################################################
#VVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVVV
#
# DEFINITION DES SOURCES D'UNE  TACHE
#
# includes de la librairie
#
INC = $(DIRXEINC)/xdcdi.h \
      $(DIRXEINC)/xdydi.h \
      $(DIRXEINC)/xediora.h \
      $(DIRXEINC)/xeditra.h \
      $(DIRXEINC)/xedi.h \
      $(DIRXEINC)/xediscn.h \
      $(DIRXEINC)/xedivms.h

SRC = $(DIRXESRC)/xedi.c \
      $(DIRXESRC)/xeditra.c \
      $(DIRXESRC)/xediora.pc \
      $(DIRXESRC)/xedimea.pc \
      $(DIRXESRC)/xediels.pc \
      $(DIRXESRC)/xedivms.pc \
      $(DIRXESRC)/xediscn.pc \
      $(DIRXESRC)/xedilab.pc

# librairie
#
XELIB = $(DIRXELIB)/lxedi.a


#
# DEFINITION DES REGLES DE GENERATION
#
# Premiere regle il faut tout faire
#
all: tout

clean:
	@echo "Cleaning up object, archive and executable files"
	rm -f $(DIRXESRC)/*.o \
	      $(DIRXESRC)/xediora.c \
	      $(DIRXESRC)/xedimea.c \
	      $(DIRXESRC)/xediels.c \
	      $(DIRXESRC)/xedivms.c \
	      $(DIRXESRC)/xediscn.c \
	      $(DIRXESRC)/xedilab.c \
	      $(XELIB)

tout : $(XELIB) $(SRC)
	echo
	@echo LA LIBRAIRIE $(XELIB)\
	echo EST A JOUR.
	echo

#
# librairie

$(XELIB): $(DIRXESRC)/xedi.o \
	$(DIRXESRC)/xeditra.o \
	$(DIRXESRC)/xediora.o \
	$(DIRXESRC)/xedimea.o \
	$(DIRXESRC)/xediels.o \
	$(DIRXESRC)/xedivms.o \
	$(DIRXESRC)/xediscn.o \
	$(DIRXESRC)/xedilab.o
	echo "   "
	echo "CREATION DE LIBRAIRIE "$@
	ar -X64 -r -v $@ $?

#
# Regle liant les sources aux fichiers include communs et au makefile
#
$(SRC) : $(INC) makefile
	touch $@

#
#^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
######################################################################
########### Fin de zone a modifier par le developpeur ################
######################################################################
#
# Redefinition de la regles de construction d'un .o a partir d'un .c
#
#
.c.o :
	echo " "
	if test $(LINT) = lint;\
          then echo "PHASE DE VERIFICATION SYNTAXIQUE : "   $<;\
               $(LINT) $(CFLAGS) -c $<;\
        fi;
	echo
	echo "compilation du fichier " $(CC)   $<
	echo "c to o "
	echo $(CFLAGS)
	$(CC) $(CFLAGS) -c $<

#
# Redefinition de la regles de construction d'un .a a partir d'un .o
#
.o.a :
	echo "   "
	echo "CREATION DE LIBRAIRIE "$@.a
	ar -X64 -r -v $@.a $?
	cp $@.a /usr/local/itpt_oim_intf_emas2/EMASInterface2_sol/
#	rm -f $<

#
# Redefinition de la regles de construction d'un .a a partir d'un .c
#
.c.a :
	echo " "
	if test $(LINT) = lint;\
          then echo "PHASE DE VERIFICATION SYNTAXIQUE : "   $*.c;\
               $(LINT) $(LFLAGS) -c $*.c;\
        fi;
	echo
	echo "compilation du fichier : "   $*.c
	echo "c to a "
	$(CC) $(CFLAGS) -c $*.c
	echo "MISE A JOUR DE LIBRAIRIE :"$@
	ar -X64 -r -v $@ $*.o
#	rm -f $*.o

#
# Redefinition de la regles de construction d'un .o a partir d'un .pc
#
.pc.o :
	echo "PHASE DE PRECOMPILATION ORACLE : "   $<
	$(PCC) $(PCCFLAGS) iname=$*.pc userid=$(USERID)
	echo
	echo "PHASE DE COMPILATION             : "   $*.c
	echo
	$(CC)   $(CFLAGS) -c $*.c
#	rm -f $*.c

#
# Redefinition de la regle de construction d'un .a a partir d'un .pc
#
.pc.a :
	echo "PHASE DE PRECOMPILATION ORACLE : "   $<
	$(PCC) $(PCCFLAGS) iname=$*.pc userid=$(USERID)
	echo
	echo "PHASE DE COMPILATION             : "   $*.c
	echo
	$(CC) $(CFLAGS) -c $*.c
	echo "MISE A JOUR DE LIBRAIRIE :"$@
	ar -X64 -r -v $@ $*.o
#	rm -f $*.c
#	rm -f $*.o
