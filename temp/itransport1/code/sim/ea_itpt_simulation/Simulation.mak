# Microsoft Developer Studio Generated NMAKE File, Based on Simulation.dsp
!IF "$(CFG)" == ""
CFG=Simulation - Win32 Debug
!MESSAGE No configuration specified. Defaulting to Simulation - Win32 Debug.
!ENDIF 

!IF "$(CFG)" != "Simulation - Win32 Release" && "$(CFG)" != "Simulation - Win32 Debug"
!MESSAGE Invalid configuration "$(CFG)" specified.
!MESSAGE You can specify a configuration when running NMAKE
!MESSAGE by defining the macro CFG on the command line. For example:
!MESSAGE 
!MESSAGE NMAKE /f "Simulation.mak" CFG="Simulation - Win32 Debug"
!MESSAGE 
!MESSAGE Possible choices for configuration are:
!MESSAGE 
!MESSAGE "Simulation - Win32 Release" (based on "Win32 (x86) Application")
!MESSAGE "Simulation - Win32 Debug" (based on "Win32 (x86) Application")
!MESSAGE 
!ERROR An invalid configuration is specified.
!ENDIF 

!IF "$(OS)" == "Windows_NT"
NULL=
!ELSE 
NULL=nul
!ENDIF 

!IF  "$(CFG)" == "Simulation - Win32 Release"

OUTDIR=.\Release
INTDIR=.\Release
# Begin Custom Macros
OutDir=.\Release
# End Custom Macros

ALL : "$(OUTDIR)\Simulation.exe"


CLEAN :
	-@erase "$(INTDIR)\AddActionValue.obj"
	-@erase "$(INTDIR)\Calibration.obj"
	-@erase "$(INTDIR)\ChgPasswd.obj"
	-@erase "$(INTDIR)\ChildFrm.obj"
	-@erase "$(INTDIR)\CoolDialogBar.obj"
	-@erase "$(INTDIR)\CorbaClientIFM.obj"
	-@erase "$(INTDIR)\CorbaClientSIM.obj"
	-@erase "$(INTDIR)\CorbaServerDEM.obj"
	-@erase "$(INTDIR)\CorbaServerDEMImpl.obj"
	-@erase "$(INTDIR)\CorbaServerIFM.obj"
	-@erase "$(INTDIR)\CorbaServerIFMImpl.obj"
	-@erase "$(INTDIR)\CorbaSIM.obj"
	-@erase "$(INTDIR)\Crypto.obj"
	-@erase "$(INTDIR)\DataForCalib.obj"
	-@erase "$(INTDIR)\DataForOD.obj"
	-@erase "$(INTDIR)\DayCatParam.obj"
	-@erase "$(INTDIR)\DBConnect.obj"
	-@erase "$(INTDIR)\DBDlg.obj"
	-@erase "$(INTDIR)\dem_simIDL_c.obj"
	-@erase "$(INTDIR)\dem_simIDL_s.obj"
	-@erase "$(INTDIR)\DetData.obj"
	-@erase "$(INTDIR)\DirDialog.obj"
	-@erase "$(INTDIR)\DlgActionMap.obj"
	-@erase "$(INTDIR)\DlgActionValue.obj"
	-@erase "$(INTDIR)\EngineControl.obj"
	-@erase "$(INTDIR)\ErpZone.obj"
	-@erase "$(INTDIR)\GetOffset.obj"
	-@erase "$(INTDIR)\GlideSite.obj"
	-@erase "$(INTDIR)\ifm_simIDL_c.obj"
	-@erase "$(INTDIR)\ifm_simIDL_s.obj"
	-@erase "$(INTDIR)\IPAction.obj"
	-@erase "$(INTDIR)\IPCmd.obj"
	-@erase "$(INTDIR)\itransportIDL_c.obj"
	-@erase "$(INTDIR)\itransportIDL_s.obj"
	-@erase "$(INTDIR)\LinkData.obj"
	-@erase "$(INTDIR)\LinkDataCalib.obj"
	-@erase "$(INTDIR)\Logger.obj"
	-@erase "$(INTDIR)\MainFrm.obj"
	-@erase "$(INTDIR)\ReportCtrl.obj"
	-@erase "$(INTDIR)\sim_ifmIDL_c.obj"
	-@erase "$(INTDIR)\sim_ifmIDL_s.obj"
	-@erase "$(INTDIR)\SIMDevEngine.obj"
	-@erase "$(INTDIR)\SimEnv.obj"
	-@erase "$(INTDIR)\SimIP.obj"
	-@erase "$(INTDIR)\SimIR.obj"
	-@erase "$(INTDIR)\SimLog.obj"
	-@erase "$(INTDIR)\SIMOpeEngine.obj"
	-@erase "$(INTDIR)\SIMOpeSecEngine.obj"
	-@erase "$(INTDIR)\SimPty.obj"
	-@erase "$(INTDIR)\SimRequest.obj"
	-@erase "$(INTDIR)\Simulation.obj"
	-@erase "$(INTDIR)\Simulation.pch"
	-@erase "$(INTDIR)\Simulation.res"
	-@erase "$(INTDIR)\SimulationDoc.obj"
	-@erase "$(INTDIR)\SimulationView.obj"
	-@erase "$(INTDIR)\SocketClient.obj"
	-@erase "$(INTDIR)\SocketReceiver.obj"
	-@erase "$(INTDIR)\SocketServer.obj"
	-@erase "$(INTDIR)\StdAfx.obj"
	-@erase "$(INTDIR)\vc60.idb"
	-@erase "$(OUTDIR)\Simulation.exe"

"$(OUTDIR)" :
    if not exist "$(OUTDIR)/$(NULL)" mkdir "$(OUTDIR)"

CPP=cl.exe
CPP_PROJ=/nologo /MD /W3 /GX /O2 /D "WIN32" /D "NDEBUG" /D "_WINDOWS" /D "_AFXDLL" /D "_MBCS" /Fp"$(INTDIR)\Simulation.pch" /Yu"stdafx.h" /Fo"$(INTDIR)\\" /Fd"$(INTDIR)\\" /FD /c 

.c{$(INTDIR)}.obj::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

.cpp{$(INTDIR)}.obj::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

.cxx{$(INTDIR)}.obj::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

.c{$(INTDIR)}.sbr::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

.cpp{$(INTDIR)}.sbr::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

.cxx{$(INTDIR)}.sbr::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

MTL=midl.exe
MTL_PROJ=/nologo /D "NDEBUG" /mktyplib203 /win32 
RSC=rc.exe
RSC_PROJ=/l 0x409 /fo"$(INTDIR)\Simulation.res" /d "NDEBUG" /d "_AFXDLL" 
BSC32=bscmake.exe
BSC32_FLAGS=/nologo /o"$(OUTDIR)\Simulation.bsc" 
BSC32_SBRS= \
	
LINK32=link.exe
LINK32_FLAGS=/nologo /subsystem:windows /incremental:no /pdb:"$(OUTDIR)\Simulation.pdb" /machine:I386 /out:"$(OUTDIR)\Simulation.exe" 
LINK32_OBJS= \
	"$(INTDIR)\dem_simIDL_c.obj" \
	"$(INTDIR)\dem_simIDL_s.obj" \
	"$(INTDIR)\ifm_simIDL_c.obj" \
	"$(INTDIR)\ifm_simIDL_s.obj" \
	"$(INTDIR)\itransportIDL_c.obj" \
	"$(INTDIR)\itransportIDL_s.obj" \
	"$(INTDIR)\sim_ifmIDL_c.obj" \
	"$(INTDIR)\sim_ifmIDL_s.obj" \
	"$(INTDIR)\AddActionValue.obj" \
	"$(INTDIR)\Calibration.obj" \
	"$(INTDIR)\ChgPasswd.obj" \
	"$(INTDIR)\ChildFrm.obj" \
	"$(INTDIR)\CoolDialogBar.obj" \
	"$(INTDIR)\CorbaClientIFM.obj" \
	"$(INTDIR)\CorbaClientSIM.obj" \
	"$(INTDIR)\CorbaServerDEM.obj" \
	"$(INTDIR)\CorbaServerDEMImpl.obj" \
	"$(INTDIR)\CorbaServerIFM.obj" \
	"$(INTDIR)\CorbaServerIFMImpl.obj" \
	"$(INTDIR)\CorbaSIM.obj" \
	"$(INTDIR)\Crypto.obj" \
	"$(INTDIR)\DataForCalib.obj" \
	"$(INTDIR)\DataForOD.obj" \
	"$(INTDIR)\DayCatParam.obj" \
	"$(INTDIR)\DBConnect.obj" \
	"$(INTDIR)\DBDlg.obj" \
	"$(INTDIR)\DetData.obj" \
	"$(INTDIR)\DirDialog.obj" \
	"$(INTDIR)\DlgActionMap.obj" \
	"$(INTDIR)\DlgActionValue.obj" \
	"$(INTDIR)\EngineControl.obj" \
	"$(INTDIR)\ErpZone.obj" \
	"$(INTDIR)\GetOffset.obj" \
	"$(INTDIR)\GlideSite.obj" \
	"$(INTDIR)\IPAction.obj" \
	"$(INTDIR)\IPCmd.obj" \
	"$(INTDIR)\LinkData.obj" \
	"$(INTDIR)\LinkDataCalib.obj" \
	"$(INTDIR)\Logger.obj" \
	"$(INTDIR)\MainFrm.obj" \
	"$(INTDIR)\ReportCtrl.obj" \
	"$(INTDIR)\SIMDevEngine.obj" \
	"$(INTDIR)\SimEnv.obj" \
	"$(INTDIR)\SimIP.obj" \
	"$(INTDIR)\SimIR.obj" \
	"$(INTDIR)\SimLog.obj" \
	"$(INTDIR)\SIMOpeEngine.obj" \
	"$(INTDIR)\SIMOpeSecEngine.obj" \
	"$(INTDIR)\SimPty.obj" \
	"$(INTDIR)\SimRequest.obj" \
	"$(INTDIR)\Simulation.obj" \
	"$(INTDIR)\SimulationDoc.obj" \
	"$(INTDIR)\SimulationView.obj" \
	"$(INTDIR)\SocketClient.obj" \
	"$(INTDIR)\SocketReceiver.obj" \
	"$(INTDIR)\SocketServer.obj" \
	"$(INTDIR)\StdAfx.obj" \
	"$(INTDIR)\Simulation.res"

"$(OUTDIR)\Simulation.exe" : "$(OUTDIR)" $(DEF_FILE) $(LINK32_OBJS)
    $(LINK32) @<<
  $(LINK32_FLAGS) $(LINK32_OBJS)
<<

!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"

OUTDIR=.\Debug
INTDIR=.\Debug
# Begin Custom Macros
OutDir=.\Debug
# End Custom Macros

ALL : ".\Simulation.exe" "$(OUTDIR)\Simulation.pch" "$(OUTDIR)\Simulation.bsc"


CLEAN :
	-@erase "$(INTDIR)\AddActionValue.obj"
	-@erase "$(INTDIR)\AddActionValue.sbr"
	-@erase "$(INTDIR)\Calibration.obj"
	-@erase "$(INTDIR)\Calibration.sbr"
	-@erase "$(INTDIR)\ChgPasswd.obj"
	-@erase "$(INTDIR)\ChgPasswd.sbr"
	-@erase "$(INTDIR)\ChildFrm.obj"
	-@erase "$(INTDIR)\ChildFrm.sbr"
	-@erase "$(INTDIR)\CoolDialogBar.obj"
	-@erase "$(INTDIR)\CoolDialogBar.sbr"
	-@erase "$(INTDIR)\CorbaClientIFM.obj"
	-@erase "$(INTDIR)\CorbaClientIFM.sbr"
	-@erase "$(INTDIR)\CorbaClientSIM.obj"
	-@erase "$(INTDIR)\CorbaClientSIM.sbr"
	-@erase "$(INTDIR)\CorbaServerDEM.obj"
	-@erase "$(INTDIR)\CorbaServerDEM.sbr"
	-@erase "$(INTDIR)\CorbaServerDEMImpl.obj"
	-@erase "$(INTDIR)\CorbaServerDEMImpl.sbr"
	-@erase "$(INTDIR)\CorbaServerIFM.obj"
	-@erase "$(INTDIR)\CorbaServerIFM.sbr"
	-@erase "$(INTDIR)\CorbaServerIFMImpl.obj"
	-@erase "$(INTDIR)\CorbaServerIFMImpl.sbr"
	-@erase "$(INTDIR)\CorbaSIM.obj"
	-@erase "$(INTDIR)\CorbaSIM.sbr"
	-@erase "$(INTDIR)\Crypto.obj"
	-@erase "$(INTDIR)\Crypto.sbr"
	-@erase "$(INTDIR)\DataForCalib.obj"
	-@erase "$(INTDIR)\DataForCalib.sbr"
	-@erase "$(INTDIR)\DataForOD.obj"
	-@erase "$(INTDIR)\DataForOD.sbr"
	-@erase "$(INTDIR)\DayCatParam.obj"
	-@erase "$(INTDIR)\DayCatParam.sbr"
	-@erase "$(INTDIR)\DBConnect.obj"
	-@erase "$(INTDIR)\DBConnect.sbr"
	-@erase "$(INTDIR)\DBDlg.obj"
	-@erase "$(INTDIR)\DBDlg.sbr"
	-@erase "$(INTDIR)\dem_simIDL_c.obj"
	-@erase "$(INTDIR)\dem_simIDL_c.sbr"
	-@erase "$(INTDIR)\dem_simIDL_s.obj"
	-@erase "$(INTDIR)\dem_simIDL_s.sbr"
	-@erase "$(INTDIR)\DetData.obj"
	-@erase "$(INTDIR)\DetData.sbr"
	-@erase "$(INTDIR)\DirDialog.obj"
	-@erase "$(INTDIR)\DirDialog.sbr"
	-@erase "$(INTDIR)\DlgActionMap.obj"
	-@erase "$(INTDIR)\DlgActionMap.sbr"
	-@erase "$(INTDIR)\DlgActionValue.obj"
	-@erase "$(INTDIR)\DlgActionValue.sbr"
	-@erase "$(INTDIR)\EngineControl.obj"
	-@erase "$(INTDIR)\EngineControl.sbr"
	-@erase "$(INTDIR)\ErpZone.obj"
	-@erase "$(INTDIR)\ErpZone.sbr"
	-@erase "$(INTDIR)\GetOffset.obj"
	-@erase "$(INTDIR)\GetOffset.sbr"
	-@erase "$(INTDIR)\GlideSite.obj"
	-@erase "$(INTDIR)\GlideSite.sbr"
	-@erase "$(INTDIR)\ifm_simIDL_c.obj"
	-@erase "$(INTDIR)\ifm_simIDL_c.sbr"
	-@erase "$(INTDIR)\ifm_simIDL_s.obj"
	-@erase "$(INTDIR)\ifm_simIDL_s.sbr"
	-@erase "$(INTDIR)\IPAction.obj"
	-@erase "$(INTDIR)\IPAction.sbr"
	-@erase "$(INTDIR)\IPCmd.obj"
	-@erase "$(INTDIR)\IPCmd.sbr"
	-@erase "$(INTDIR)\itransportIDL_c.obj"
	-@erase "$(INTDIR)\itransportIDL_c.sbr"
	-@erase "$(INTDIR)\itransportIDL_s.obj"
	-@erase "$(INTDIR)\itransportIDL_s.sbr"
	-@erase "$(INTDIR)\LinkData.obj"
	-@erase "$(INTDIR)\LinkData.sbr"
	-@erase "$(INTDIR)\LinkDataCalib.obj"
	-@erase "$(INTDIR)\LinkDataCalib.sbr"
	-@erase "$(INTDIR)\Logger.obj"
	-@erase "$(INTDIR)\Logger.sbr"
	-@erase "$(INTDIR)\MainFrm.obj"
	-@erase "$(INTDIR)\MainFrm.sbr"
	-@erase "$(INTDIR)\ReportCtrl.obj"
	-@erase "$(INTDIR)\ReportCtrl.sbr"
	-@erase "$(INTDIR)\sim_ifmIDL_c.obj"
	-@erase "$(INTDIR)\sim_ifmIDL_c.sbr"
	-@erase "$(INTDIR)\sim_ifmIDL_s.obj"
	-@erase "$(INTDIR)\sim_ifmIDL_s.sbr"
	-@erase "$(INTDIR)\SIMDevEngine.obj"
	-@erase "$(INTDIR)\SIMDevEngine.sbr"
	-@erase "$(INTDIR)\SimEnv.obj"
	-@erase "$(INTDIR)\SimEnv.sbr"
	-@erase "$(INTDIR)\SimIP.obj"
	-@erase "$(INTDIR)\SimIP.sbr"
	-@erase "$(INTDIR)\SimIR.obj"
	-@erase "$(INTDIR)\SimIR.sbr"
	-@erase "$(INTDIR)\SimLog.obj"
	-@erase "$(INTDIR)\SimLog.sbr"
	-@erase "$(INTDIR)\SIMOpeEngine.obj"
	-@erase "$(INTDIR)\SIMOpeEngine.sbr"
	-@erase "$(INTDIR)\SIMOpeSecEngine.obj"
	-@erase "$(INTDIR)\SIMOpeSecEngine.sbr"
	-@erase "$(INTDIR)\SimPty.obj"
	-@erase "$(INTDIR)\SimPty.sbr"
	-@erase "$(INTDIR)\SimRequest.obj"
	-@erase "$(INTDIR)\SimRequest.sbr"
	-@erase "$(INTDIR)\Simulation.obj"
	-@erase "$(INTDIR)\Simulation.pch"
	-@erase "$(INTDIR)\Simulation.res"
	-@erase "$(INTDIR)\Simulation.sbr"
	-@erase "$(INTDIR)\SimulationDoc.obj"
	-@erase "$(INTDIR)\SimulationDoc.sbr"
	-@erase "$(INTDIR)\SimulationView.obj"
	-@erase "$(INTDIR)\SimulationView.sbr"
	-@erase "$(INTDIR)\SocketClient.obj"
	-@erase "$(INTDIR)\SocketClient.sbr"
	-@erase "$(INTDIR)\SocketReceiver.obj"
	-@erase "$(INTDIR)\SocketReceiver.sbr"
	-@erase "$(INTDIR)\SocketServer.obj"
	-@erase "$(INTDIR)\SocketServer.sbr"
	-@erase "$(INTDIR)\StdAfx.obj"
	-@erase "$(INTDIR)\StdAfx.sbr"
	-@erase "$(INTDIR)\vc60.idb"
	-@erase "$(INTDIR)\vc60.pdb"
	-@erase "$(OUTDIR)\Simulation.bsc"
	-@erase "$(OUTDIR)\Simulation.pdb"
	-@erase ".\Simulation.exe"

"$(OUTDIR)" :
    if not exist "$(OUTDIR)/$(NULL)" mkdir "$(OUTDIR)"

CPP=cl.exe
CPP_PROJ=/nologo /MDd /GX /ZI /Od /I "C:\BES\include" /I "C:\BES\include\stubs" /D "WIN32" /D "_DEBUG" /D "_WINDOWS" /D "_MBCS" /D "_AFXDLL" /FR"$(INTDIR)\\" /Fo"$(INTDIR)\\" /Fd"$(INTDIR)\\" /FD /GZ /c 

.c{$(INTDIR)}.obj::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

.cpp{$(INTDIR)}.obj::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

.cxx{$(INTDIR)}.obj::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

.c{$(INTDIR)}.sbr::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

.cpp{$(INTDIR)}.sbr::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

.cxx{$(INTDIR)}.sbr::
   $(CPP) @<<
   $(CPP_PROJ) $< 
<<

MTL=midl.exe
MTL_PROJ=/nologo /D "_DEBUG" /mktyplib203 /win32 
RSC=rc.exe
RSC_PROJ=/l 0x409 /fo"$(INTDIR)\Simulation.res" /d "_DEBUG" /d "_AFXDLL" 
BSC32=bscmake.exe
BSC32_FLAGS=/nologo /o"$(OUTDIR)\Simulation.bsc" 
BSC32_SBRS= \
	"$(INTDIR)\dem_simIDL_c.sbr" \
	"$(INTDIR)\dem_simIDL_s.sbr" \
	"$(INTDIR)\ifm_simIDL_c.sbr" \
	"$(INTDIR)\ifm_simIDL_s.sbr" \
	"$(INTDIR)\itransportIDL_c.sbr" \
	"$(INTDIR)\itransportIDL_s.sbr" \
	"$(INTDIR)\sim_ifmIDL_c.sbr" \
	"$(INTDIR)\sim_ifmIDL_s.sbr" \
	"$(INTDIR)\AddActionValue.sbr" \
	"$(INTDIR)\Calibration.sbr" \
	"$(INTDIR)\ChgPasswd.sbr" \
	"$(INTDIR)\ChildFrm.sbr" \
	"$(INTDIR)\CoolDialogBar.sbr" \
	"$(INTDIR)\CorbaClientIFM.sbr" \
	"$(INTDIR)\CorbaClientSIM.sbr" \
	"$(INTDIR)\CorbaServerDEM.sbr" \
	"$(INTDIR)\CorbaServerDEMImpl.sbr" \
	"$(INTDIR)\CorbaServerIFM.sbr" \
	"$(INTDIR)\CorbaServerIFMImpl.sbr" \
	"$(INTDIR)\CorbaSIM.sbr" \
	"$(INTDIR)\Crypto.sbr" \
	"$(INTDIR)\DataForCalib.sbr" \
	"$(INTDIR)\DataForOD.sbr" \
	"$(INTDIR)\DayCatParam.sbr" \
	"$(INTDIR)\DBConnect.sbr" \
	"$(INTDIR)\DBDlg.sbr" \
	"$(INTDIR)\DetData.sbr" \
	"$(INTDIR)\DirDialog.sbr" \
	"$(INTDIR)\DlgActionMap.sbr" \
	"$(INTDIR)\DlgActionValue.sbr" \
	"$(INTDIR)\EngineControl.sbr" \
	"$(INTDIR)\ErpZone.sbr" \
	"$(INTDIR)\GetOffset.sbr" \
	"$(INTDIR)\GlideSite.sbr" \
	"$(INTDIR)\IPAction.sbr" \
	"$(INTDIR)\IPCmd.sbr" \
	"$(INTDIR)\LinkData.sbr" \
	"$(INTDIR)\LinkDataCalib.sbr" \
	"$(INTDIR)\Logger.sbr" \
	"$(INTDIR)\MainFrm.sbr" \
	"$(INTDIR)\ReportCtrl.sbr" \
	"$(INTDIR)\SIMDevEngine.sbr" \
	"$(INTDIR)\SimEnv.sbr" \
	"$(INTDIR)\SimIP.sbr" \
	"$(INTDIR)\SimIR.sbr" \
	"$(INTDIR)\SimLog.sbr" \
	"$(INTDIR)\SIMOpeEngine.sbr" \
	"$(INTDIR)\SIMOpeSecEngine.sbr" \
	"$(INTDIR)\SimPty.sbr" \
	"$(INTDIR)\SimRequest.sbr" \
	"$(INTDIR)\Simulation.sbr" \
	"$(INTDIR)\SimulationDoc.sbr" \
	"$(INTDIR)\SimulationView.sbr" \
	"$(INTDIR)\SocketClient.sbr" \
	"$(INTDIR)\SocketReceiver.sbr" \
	"$(INTDIR)\SocketServer.sbr" \
	"$(INTDIR)\StdAfx.sbr"

"$(OUTDIR)\Simulation.bsc" : "$(OUTDIR)" $(BSC32_SBRS)
    $(BSC32) @<<
  $(BSC32_FLAGS) $(BSC32_SBRS)
<<

LINK32=link.exe
LINK32_FLAGS=imagehlp.lib /nologo /subsystem:windows /incremental:no /pdb:"$(OUTDIR)\Simulation.pdb" /debug /machine:I386 /out:"Simulation.exe" /pdbtype:sept /libpath:"C:\BES\lib" 
LINK32_OBJS= \
	"$(INTDIR)\dem_simIDL_c.obj" \
	"$(INTDIR)\dem_simIDL_s.obj" \
	"$(INTDIR)\ifm_simIDL_c.obj" \
	"$(INTDIR)\ifm_simIDL_s.obj" \
	"$(INTDIR)\itransportIDL_c.obj" \
	"$(INTDIR)\itransportIDL_s.obj" \
	"$(INTDIR)\sim_ifmIDL_c.obj" \
	"$(INTDIR)\sim_ifmIDL_s.obj" \
	"$(INTDIR)\AddActionValue.obj" \
	"$(INTDIR)\Calibration.obj" \
	"$(INTDIR)\ChgPasswd.obj" \
	"$(INTDIR)\ChildFrm.obj" \
	"$(INTDIR)\CoolDialogBar.obj" \
	"$(INTDIR)\CorbaClientIFM.obj" \
	"$(INTDIR)\CorbaClientSIM.obj" \
	"$(INTDIR)\CorbaServerDEM.obj" \
	"$(INTDIR)\CorbaServerDEMImpl.obj" \
	"$(INTDIR)\CorbaServerIFM.obj" \
	"$(INTDIR)\CorbaServerIFMImpl.obj" \
	"$(INTDIR)\CorbaSIM.obj" \
	"$(INTDIR)\Crypto.obj" \
	"$(INTDIR)\DataForCalib.obj" \
	"$(INTDIR)\DataForOD.obj" \
	"$(INTDIR)\DayCatParam.obj" \
	"$(INTDIR)\DBConnect.obj" \
	"$(INTDIR)\DBDlg.obj" \
	"$(INTDIR)\DetData.obj" \
	"$(INTDIR)\DirDialog.obj" \
	"$(INTDIR)\DlgActionMap.obj" \
	"$(INTDIR)\DlgActionValue.obj" \
	"$(INTDIR)\EngineControl.obj" \
	"$(INTDIR)\ErpZone.obj" \
	"$(INTDIR)\GetOffset.obj" \
	"$(INTDIR)\GlideSite.obj" \
	"$(INTDIR)\IPAction.obj" \
	"$(INTDIR)\IPCmd.obj" \
	"$(INTDIR)\LinkData.obj" \
	"$(INTDIR)\LinkDataCalib.obj" \
	"$(INTDIR)\Logger.obj" \
	"$(INTDIR)\MainFrm.obj" \
	"$(INTDIR)\ReportCtrl.obj" \
	"$(INTDIR)\SIMDevEngine.obj" \
	"$(INTDIR)\SimEnv.obj" \
	"$(INTDIR)\SimIP.obj" \
	"$(INTDIR)\SimIR.obj" \
	"$(INTDIR)\SimLog.obj" \
	"$(INTDIR)\SIMOpeEngine.obj" \
	"$(INTDIR)\SIMOpeSecEngine.obj" \
	"$(INTDIR)\SimPty.obj" \
	"$(INTDIR)\SimRequest.obj" \
	"$(INTDIR)\Simulation.obj" \
	"$(INTDIR)\SimulationDoc.obj" \
	"$(INTDIR)\SimulationView.obj" \
	"$(INTDIR)\SocketClient.obj" \
	"$(INTDIR)\SocketReceiver.obj" \
	"$(INTDIR)\SocketServer.obj" \
	"$(INTDIR)\StdAfx.obj" \
	"$(INTDIR)\Simulation.res"

".\Simulation.exe" : "$(OUTDIR)" $(DEF_FILE) $(LINK32_OBJS)
    $(LINK32) @<<
  $(LINK32_FLAGS) $(LINK32_OBJS)
<<

!ENDIF 


!IF "$(NO_EXTERNAL_DEPS)" != "1"
!IF EXISTS("Simulation.dep")
!INCLUDE "Simulation.dep"
!ELSE 
!MESSAGE Warning: cannot find "Simulation.dep"
!ENDIF 
!ENDIF 


!IF "$(CFG)" == "Simulation - Win32 Release" || "$(CFG)" == "Simulation - Win32 Debug"
SOURCE=.\dem_simIDL_c.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\dem_simIDL_c.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\dem_simIDL_c.obj"	"$(INTDIR)\dem_simIDL_c.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\dem_simIDL_s.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\dem_simIDL_s.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\dem_simIDL_s.obj"	"$(INTDIR)\dem_simIDL_s.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\ifm_simIDL_c.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\ifm_simIDL_c.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\ifm_simIDL_c.obj"	"$(INTDIR)\ifm_simIDL_c.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\ifm_simIDL_s.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\ifm_simIDL_s.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\ifm_simIDL_s.obj"	"$(INTDIR)\ifm_simIDL_s.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\itransportIDL_c.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\itransportIDL_c.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\itransportIDL_c.obj"	"$(INTDIR)\itransportIDL_c.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\itransportIDL_s.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\itransportIDL_s.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\itransportIDL_s.obj"	"$(INTDIR)\itransportIDL_s.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\sim_ifmIDL_c.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\sim_ifmIDL_c.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\sim_ifmIDL_c.obj"	"$(INTDIR)\sim_ifmIDL_c.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\sim_ifmIDL_s.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\sim_ifmIDL_s.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\sim_ifmIDL_s.obj"	"$(INTDIR)\sim_ifmIDL_s.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\AddActionValue.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\AddActionValue.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\AddActionValue.obj"	"$(INTDIR)\AddActionValue.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\Calibration.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\Calibration.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\Calibration.obj"	"$(INTDIR)\Calibration.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\ChgPasswd.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\ChgPasswd.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\ChgPasswd.obj"	"$(INTDIR)\ChgPasswd.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\ChildFrm.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\ChildFrm.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\ChildFrm.obj"	"$(INTDIR)\ChildFrm.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\CoolDialogBar.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\CoolDialogBar.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\CoolDialogBar.obj"	"$(INTDIR)\CoolDialogBar.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\CorbaClientIFM.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\CorbaClientIFM.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\CorbaClientIFM.obj"	"$(INTDIR)\CorbaClientIFM.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\CorbaClientSIM.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\CorbaClientSIM.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\CorbaClientSIM.obj"	"$(INTDIR)\CorbaClientSIM.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\CorbaServerDEM.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\CorbaServerDEM.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\CorbaServerDEM.obj"	"$(INTDIR)\CorbaServerDEM.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\CorbaServerDEMImpl.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\CorbaServerDEMImpl.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\CorbaServerDEMImpl.obj"	"$(INTDIR)\CorbaServerDEMImpl.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\CorbaServerIFM.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\CorbaServerIFM.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\CorbaServerIFM.obj"	"$(INTDIR)\CorbaServerIFM.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\CorbaServerIFMImpl.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\CorbaServerIFMImpl.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\CorbaServerIFMImpl.obj"	"$(INTDIR)\CorbaServerIFMImpl.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\CorbaSIM.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\CorbaSIM.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\CorbaSIM.obj"	"$(INTDIR)\CorbaSIM.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\Crypto.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\Crypto.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\Crypto.obj"	"$(INTDIR)\Crypto.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\DataForCalib.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\DataForCalib.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\DataForCalib.obj"	"$(INTDIR)\DataForCalib.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\DataForOD.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\DataForOD.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\DataForOD.obj"	"$(INTDIR)\DataForOD.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\DayCatParam.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\DayCatParam.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\DayCatParam.obj"	"$(INTDIR)\DayCatParam.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\DBConnect.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\DBConnect.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\DBConnect.obj"	"$(INTDIR)\DBConnect.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\DBDlg.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\DBDlg.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\DBDlg.obj"	"$(INTDIR)\DBDlg.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\DetData.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\DetData.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\DetData.obj"	"$(INTDIR)\DetData.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\DirDialog.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\DirDialog.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\DirDialog.obj"	"$(INTDIR)\DirDialog.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\DlgActionMap.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\DlgActionMap.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\DlgActionMap.obj"	"$(INTDIR)\DlgActionMap.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\DlgActionValue.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\DlgActionValue.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\DlgActionValue.obj"	"$(INTDIR)\DlgActionValue.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\EngineControl.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\EngineControl.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\EngineControl.obj"	"$(INTDIR)\EngineControl.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\ErpZone.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\ErpZone.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\ErpZone.obj"	"$(INTDIR)\ErpZone.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\GetOffset.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\GetOffset.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\GetOffset.obj"	"$(INTDIR)\GetOffset.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\GlideSite.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\GlideSite.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\GlideSite.obj"	"$(INTDIR)\GlideSite.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\IPAction.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\IPAction.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\IPAction.obj"	"$(INTDIR)\IPAction.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\IPCmd.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\IPCmd.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\IPCmd.obj"	"$(INTDIR)\IPCmd.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\LinkData.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\LinkData.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\LinkData.obj"	"$(INTDIR)\LinkData.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\LinkDataCalib.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\LinkDataCalib.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\LinkDataCalib.obj"	"$(INTDIR)\LinkDataCalib.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\Logger.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\Logger.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\Logger.obj"	"$(INTDIR)\Logger.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\MainFrm.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\MainFrm.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\MainFrm.obj"	"$(INTDIR)\MainFrm.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\ReportCtrl.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\ReportCtrl.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\ReportCtrl.obj"	"$(INTDIR)\ReportCtrl.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SIMDevEngine.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SIMDevEngine.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SIMDevEngine.obj"	"$(INTDIR)\SIMDevEngine.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SimEnv.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SimEnv.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SimEnv.obj"	"$(INTDIR)\SimEnv.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SimIP.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SimIP.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SimIP.obj"	"$(INTDIR)\SimIP.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SimIR.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SimIR.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SimIR.obj"	"$(INTDIR)\SimIR.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SimLog.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SimLog.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SimLog.obj"	"$(INTDIR)\SimLog.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SIMOpeEngine.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SIMOpeEngine.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SIMOpeEngine.obj"	"$(INTDIR)\SIMOpeEngine.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SIMOpeSecEngine.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SIMOpeSecEngine.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SIMOpeSecEngine.obj"	"$(INTDIR)\SIMOpeSecEngine.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SimPty.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SimPty.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SimPty.obj"	"$(INTDIR)\SimPty.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SimRequest.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SimRequest.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SimRequest.obj"	"$(INTDIR)\SimRequest.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\Simulation.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\Simulation.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\Simulation.obj"	"$(INTDIR)\Simulation.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SimulationDoc.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SimulationDoc.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SimulationDoc.obj"	"$(INTDIR)\SimulationDoc.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SimulationView.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SimulationView.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SimulationView.obj"	"$(INTDIR)\SimulationView.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SocketClient.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SocketClient.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SocketClient.obj"	"$(INTDIR)\SocketClient.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SocketReceiver.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SocketReceiver.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SocketReceiver.obj"	"$(INTDIR)\SocketReceiver.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\SocketServer.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"


"$(INTDIR)\SocketServer.obj" : $(SOURCE) "$(INTDIR)" "$(INTDIR)\Simulation.pch"


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"


"$(INTDIR)\SocketServer.obj"	"$(INTDIR)\SocketServer.sbr" : $(SOURCE) "$(INTDIR)"


!ENDIF 

SOURCE=.\StdAfx.cpp

!IF  "$(CFG)" == "Simulation - Win32 Release"

CPP_SWITCHES=/nologo /MD /W3 /GX /O2 /D "WIN32" /D "NDEBUG" /D "_WINDOWS" /D "_AFXDLL" /D "_MBCS" /Fp"$(INTDIR)\Simulation.pch" /Yc"stdafx.h" /Fo"$(INTDIR)\\" /Fd"$(INTDIR)\\" /FD /c 

"$(INTDIR)\StdAfx.obj"	"$(INTDIR)\Simulation.pch" : $(SOURCE) "$(INTDIR)"
	$(CPP) @<<
  $(CPP_SWITCHES) $(SOURCE)
<<


!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"

CPP_SWITCHES=/nologo /MDd /GX /ZI /Od /I "C:\BES\include" /I "C:\BES\include\stubs" /D "WIN32" /D "_DEBUG" /D "_WINDOWS" /D "_MBCS" /D "_AFXDLL" /FR"$(INTDIR)\\" /Fp"$(INTDIR)\Simulation.pch" /Yc"stdafx.h" /Fo"$(INTDIR)\\" /Fd"$(INTDIR)\\" /FD /GZ /c 

"$(INTDIR)\StdAfx.obj"	"$(INTDIR)\StdAfx.sbr"	"$(INTDIR)\Simulation.pch" : $(SOURCE) "$(INTDIR)"
	$(CPP) @<<
  $(CPP_SWITCHES) $(SOURCE)
<<


!ENDIF 

SOURCE=.\Simulation.rc

"$(INTDIR)\Simulation.res" : $(SOURCE) "$(INTDIR)"
	$(RSC) $(RSC_PROJ) $(SOURCE)



!ENDIF 

