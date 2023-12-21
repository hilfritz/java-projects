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

# @@PORTAGE@@ : Portage PRO*C 2.1 -> 2.2
USERID = emas/emas@emas

include ../admin/files/env_precomp.mk

HOME =/home/itptapp/itpt_oim_intf_emas2/tt187/itpt_oim_intf_emas2_aix
ORACLE_HOME=/usr/local/oracle_9i
#
# chemins d'acces aux applications
#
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
DIRSRC = $(APPLI)/tst
DIRINC = $(APPLI)/inc
DIREXE = $(APPLI)/tst
DIRXISRC = $(APPLI)/xi_src
DIRXIINC = $(APPLI)/xi_inc
DIRXILIB = $(APPLI)/xi_lib
DIRXESRC = $(APPLI)/xe_src
DIRXEINC = $(APPLI)/xe_inc
DIRXELIB = $(APPLI)/xe_lib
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
# repertoires des services externes de l'application Remote Control
DIRDIINC = $(DI)/xe_inc
DIRDILIB = $(DI)/xe_lib
DILIB = $(DI)/xe_lib/lxedi.a
#
# definition des outils de generation
#
CC = cc
#CC=insight
PCC = $(ORACLE_HOME)/bin/proc
RTLINK =rtlink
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
CFLAGS = -g \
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

#PROLDLIBS= $(OCISHAREDLIBS)
PROLDLIBS=-lclntsh -lpthread -lpthreads -lthread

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
      $(DIRSRC)/tester_di.h

SRC1 = $(DIRSRC)/tester_di_mea.c $(DIRSRC)/tester_di.c
SRC2 = $(DIRSRC)/tester_di_els.c $(DIRSRC)/tester_di.c
SRC3 = $(DIRSRC)/tester_di_vms.c $(DIRSRC)/tester_di.c
SRC4 = $(DIRSRC)/tester_di_scn.c $(DIRSRC)/tester_di.c
SRC5 = $(DIRSRC)/tester_di_lab.c $(DIRSRC)/tester_di.c
SRC6 = $(DIRSRC)/tester_di_mt.c \
       $(DIRSRC)/tester_CreateNewLabel.c \
       $(DIRSRC)/tester_DeleteELS.c \
       $(DIRSRC)/tester_DeleteLabel.c \
       $(DIRSRC)/tester_DeleteScenario.c \
       $(DIRSRC)/tester_DeleteScheduledScn.c \
       $(DIRSRC)/tester_DeleteVMSCategory.c \
       $(DIRSRC)/tester_GetCurrentAlarms.c \
       $(DIRSRC)/tester_GetCurrentAlerts.c \
       $(DIRSRC)/tester_GetELS.c \
       $(DIRSRC)/tester_GetPastAndCurrentELS.c \
       $(DIRSRC)/tester_GetPastPMCSMeasures.c \
       $(DIRSRC)/tester_GetPastStatusChanges.c \
       $(DIRSRC)/tester_GetPastTechnicalAlarms.c \
       $(DIRSRC)/tester_GetPastTrafficAlerts.c \
       $(DIRSRC)/tester_GetPastTrafficMeasures.c \
       $(DIRSRC)/tester_GetScenario.c \
       $(DIRSRC)/tester_GetScheduledScenario.c \
       $(DIRSRC)/tester_GetVMS.c \
       $(DIRSRC)/tester_InsertNewELS.c \
       $(DIRSRC)/tester_InsertScenario.c \
       $(DIRSRC)/tester_InsertVMSCategory.c \
       $(DIRSRC)/tester_ModifyLabel.c \
       $(DIRSRC)/tester_ReadLabels.c \
       $(DIRSRC)/tester_ReadRecipients.c \
       $(DIRSRC)/tester_SetScheduledScn.c \
       $(DIRSRC)/tester_SetVMSLibrary.c \
       $(DIRSRC)/tester_UpdateELS.c \
       $(DIRSRC)/tester_UpdateScenario.c \
       $(DIRSRC)/tester_UpdateVMSCategory.c


# librairie
#
XELIB = $(DIRXELIB)/lxedi.a

EXE1 = $(DIREXE)/tester_di_mea.x
EXE2 = $(DIREXE)/tester_di_els.x
EXE3 = $(DIREXE)/tester_di_vms.x
EXE4 = $(DIREXE)/tester_di_scn.x
EXE5 = $(DIREXE)/tester_di_lab.x
EXE6 = $(DIREXE)/tester_di_mt.x

#
# DEFINITION DES REGLES DE GENERATION
#
# Premiere regle il faut tout faire
#
all: $(EXE1) $(EXE2) $(EXE3) $(EXE4) $(EXE5) $(EXE6)

clean:
	@echo "Cleaning up object, archive and executable files"
	rm -f $(DIRSRC)/*.o \
	$(EXE1) $(EXE2) $(EXE3) $(EXE4) $(EXE5) $(EXE6)

#
# Executables

$(EXE1): $(SRC1) $(XELIB)
	@echo "Generation de l'executable "$@
	$(CC) $(CFLAGS) $(SRC1) $(XELIB) -L$(LIBHOME) $^ $(PROLDLIBS) -o $@
	@size $@
	@echo Executable $@ a jour.

$(EXE2): $(SRC2) $(XELIB)
	@echo "Generation de l'executable "$@
	$(CC) $(CFLAGS) $(SRC2) $(XELIB) -L$(LIBHOME) $^ $(PROLDLIBS) -o $@
	@size $@
	@echo Executable $@ a jour.

$(EXE3): $(SRC3) $(XELIB)
	@echo "Generation de l'executable "$@
	$(CC) $(CFLAGS) $(SRC3) $(XELIB) -L$(LIBHOME) $^ $(PROLDLIBS) -o $@
	@size $@
	@echo Executable $@ a jour.

$(EXE4): $(SRC4) $(XELIB)
	@echo "Generation de l'executable "$@
	$(CC) $(CFLAGS) $(SRC4) $(XELIB) -L$(LIBHOME) $^ $(PROLDLIBS) -o $@
	@size $@
	@echo Executable $@ a jour.

$(EXE5): $(SRC5) $(XELIB)
	@echo "Generation de l'executable "$@
	$(CC) $(CFLAGS) $(SRC5) $(XELIB) -L$(LIBHOME) $^ $(PROLDLIBS) -o $@
	@size $@
	@echo Executable $@ a jour.

$(EXE6): $(SRC6) $(XELIB)
	@echo "Generation de l'executable "$@
	$(CC) $(CFLAGS) $(SRC6) $(XELIB) -L$(LIBHOME) $^ $(PROLDLIBS) -o $@
	@size $@
	@echo Executable $@ a jour.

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
	echo "compilation du fichier "   $<
	echo " "
	$(CC)   $(CFLAGS) -c $<

#
# Redefinition de la regles de construction d'un .a a partir d'un .o
#
.o.a :
	echo "   "
	echo "CREATION DE LIBRAIRIE "$@.a
	ar rv $@.a $<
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
	echo " "
	$(CC)   $(CFLAGS) -c $*.c
	echo "MISE A JOUR DE LIBRAIRIE :"$@
	ar r $@ $*.o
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
	ar r $@ $*.o
#	rm -f $*.c
#	rm -f $*.o
