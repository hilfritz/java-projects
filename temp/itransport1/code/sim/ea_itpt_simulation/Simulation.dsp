# Microsoft Developer Studio Project File - Name="Simulation" - Package Owner=<4>
# Microsoft Developer Studio Generated Build File, Format Version 6.00
# ** DO NOT EDIT **

# TARGTYPE "Win32 (x86) Application" 0x0101

CFG=Simulation - Win32 Debug
!MESSAGE This is not a valid makefile. To build this project using NMAKE,
!MESSAGE use the Export Makefile command and run
!MESSAGE 
!MESSAGE NMAKE /f "Simulation.mak".
!MESSAGE 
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

# Begin Project
# PROP AllowPerConfigDependencies 0
# PROP Scc_ProjName ""$/Simulation", ILAAAAAA"
# PROP Scc_LocalPath "."
CPP=cl.exe
MTL=midl.exe
RSC=rc.exe

!IF  "$(CFG)" == "Simulation - Win32 Release"

# PROP BASE Use_MFC 6
# PROP BASE Use_Debug_Libraries 0
# PROP BASE Output_Dir "Release"
# PROP BASE Intermediate_Dir "Release"
# PROP BASE Target_Dir ""
# PROP Use_MFC 6
# PROP Use_Debug_Libraries 0
# PROP Output_Dir "Release"
# PROP Intermediate_Dir "Release"
# PROP Ignore_Export_Lib 0
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MD /W3 /GX /O2 /D "WIN32" /D "NDEBUG" /D "_WINDOWS" /D "_AFXDLL" /Yu"stdafx.h" /FD /c
# ADD CPP /nologo /MD /W3 /GX /O2 /I "C:\BES\include" /I "C:\BES\include\stubs" /D "WIN32" /D "NDEBUG" /D "_WINDOWS" /D "_AFXDLL" /D "_MBCS" /FD /c
# SUBTRACT CPP /YX /Yc /Yu
# ADD BASE MTL /nologo /D "NDEBUG" /mktyplib203 /win32
# ADD MTL /nologo /D "NDEBUG" /mktyplib203 /win32
# ADD BASE RSC /l 0x409 /d "NDEBUG" /d "_AFXDLL"
# ADD RSC /l 0x409 /d "NDEBUG" /d "_AFXDLL"
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LINK32=link.exe
# ADD BASE LINK32 /nologo /subsystem:windows /machine:I386
# ADD LINK32 imagehlp.lib /nologo /subsystem:windows /machine:I386 /libpath:"C:\BES\lib"

!ELSEIF  "$(CFG)" == "Simulation - Win32 Debug"

# PROP BASE Use_MFC 6
# PROP BASE Use_Debug_Libraries 1
# PROP BASE Output_Dir "Debug"
# PROP BASE Intermediate_Dir "Debug"
# PROP BASE Target_Dir ""
# PROP Use_MFC 6
# PROP Use_Debug_Libraries 1
# PROP Output_Dir "Debug"
# PROP Intermediate_Dir "Debug"
# PROP Ignore_Export_Lib 0
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MDd /W3 /Gm /GX /ZI /Od /D "WIN32" /D "_DEBUG" /D "_WINDOWS" /D "_AFXDLL" /Yu"stdafx.h" /FD /GZ /c
# ADD CPP /nologo /MDd /GX /ZI /Od /I "C:\BES\include" /I "C:\BES\include\stubs" /D "WIN32" /D "_DEBUG" /D "_WINDOWS" /D "_MBCS" /D "_AFXDLL" /FR /FD /GZ /c
# SUBTRACT CPP /YX /Yc /Yu
# ADD BASE MTL /nologo /D "_DEBUG" /mktyplib203 /win32
# ADD MTL /nologo /D "_DEBUG" /mktyplib203 /win32
# ADD BASE RSC /l 0x409 /d "_DEBUG" /d "_AFXDLL"
# ADD RSC /l 0x409 /d "_DEBUG" /d "_AFXDLL"
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LINK32=link.exe
# ADD BASE LINK32 /nologo /subsystem:windows /debug /machine:I386 /pdbtype:sept
# ADD LINK32 imagehlp.lib /nologo /subsystem:windows /incremental:no /debug /machine:I386 /out:"Simulation.exe" /pdbtype:sept /libpath:"C:\BES\lib"

!ENDIF 

# Begin Target

# Name "Simulation - Win32 Release"
# Name "Simulation - Win32 Debug"
# Begin Group "Source Files"

# PROP Default_Filter "cpp;c;cxx;rc;def;r;odl;idl;hpj;bat"
# Begin Group "Corba"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\dem_simIDL_c.cpp
# End Source File
# Begin Source File

SOURCE=.\dem_simIDL_s.cpp
# End Source File
# Begin Source File

SOURCE=.\ifm_simIDL_c.cpp
# End Source File
# Begin Source File

SOURCE=.\ifm_simIDL_s.cpp
# End Source File
# Begin Source File

SOURCE=.\itransportIDL_c.cpp
# End Source File
# Begin Source File

SOURCE=.\itransportIDL_s.cpp
# End Source File
# Begin Source File

SOURCE=.\sim_ifmIDL_c.cpp
# End Source File
# Begin Source File

SOURCE=.\sim_ifmIDL_s.cpp
# End Source File
# End Group
# Begin Source File

SOURCE=.\AddActionValue.cpp
# End Source File
# Begin Source File

SOURCE=.\AddVMSActionMap.cpp
# End Source File
# Begin Source File

SOURCE=.\Calibration.cpp
# End Source File
# Begin Source File

SOURCE=.\Centroid.cpp
# End Source File
# Begin Source File

SOURCE=.\ChgPasswd.cpp
# End Source File
# Begin Source File

SOURCE=.\ChildFrm.cpp
# End Source File
# Begin Source File

SOURCE=.\CoolDialogBar.cpp
# End Source File
# Begin Source File

SOURCE=.\CoolDialogBar.h
# End Source File
# Begin Source File

SOURCE=.\CorbaClientIFM.cpp
# End Source File
# Begin Source File

SOURCE=.\CorbaClientSIM.cpp
# End Source File
# Begin Source File

SOURCE=.\CorbaServerDEM.cpp
# End Source File
# Begin Source File

SOURCE=.\CorbaServerDEMImpl.cpp
# End Source File
# Begin Source File

SOURCE=.\CorbaServerIFM.cpp
# End Source File
# Begin Source File

SOURCE=.\CorbaServerIFMImpl.cpp
# End Source File
# Begin Source File

SOURCE=.\CorbaSIM.cpp
# End Source File
# Begin Source File

SOURCE=.\Crypto.cpp
# End Source File
# Begin Source File

SOURCE=.\DataForCalib.cpp
# End Source File
# Begin Source File

SOURCE=.\DataForOD.cpp
# End Source File
# Begin Source File

SOURCE=.\DayCatParam.cpp
# End Source File
# Begin Source File

SOURCE=.\DBConnect.cpp
# End Source File
# Begin Source File

SOURCE=.\DBDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\DetData.cpp
# End Source File
# Begin Source File

SOURCE=.\DirDialog.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgActionValue.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgFilterCentroids.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgMainActionMap.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgSetSignalCP.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgUpdateNetwork.cpp
# End Source File
# Begin Source File

SOURCE=.\EngineControl.cpp
# End Source File
# Begin Source File

SOURCE=.\ErpZone.cpp
# End Source File
# Begin Source File

SOURCE=.\GetOffset.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideSite.cpp
# End Source File
# Begin Source File

SOURCE=.\IPAction.cpp
# End Source File
# Begin Source File

SOURCE=.\IPActionMap.cpp
# End Source File
# Begin Source File

SOURCE=.\IPCmd.cpp
# End Source File
# Begin Source File

SOURCE=.\LinkData.cpp
# End Source File
# Begin Source File

SOURCE=.\LinkDataCalib.cpp
# End Source File
# Begin Source File

SOURCE=.\Logger.cpp
# End Source File
# Begin Source File

SOURCE=.\MainFrm.cpp
# End Source File
# Begin Source File

SOURCE=.\ReportCtrl.cpp
# End Source File
# Begin Source File

SOURCE=.\SIMDevEngine.cpp
# End Source File
# Begin Source File

SOURCE=.\SimEnv.cpp
# End Source File
# Begin Source File

SOURCE=.\SimIP.cpp
# End Source File
# Begin Source File

SOURCE=.\SimIR.cpp
# End Source File
# Begin Source File

SOURCE=.\SimLog.cpp
# End Source File
# Begin Source File

SOURCE=.\SimLog.h
# End Source File
# Begin Source File

SOURCE=.\SIMOpeEngine.cpp
# End Source File
# Begin Source File

SOURCE=.\SIMOpeSecEngine.cpp
# End Source File
# Begin Source File

SOURCE=.\SimPty.cpp
# End Source File
# Begin Source File

SOURCE=.\SimRequest.cpp
# End Source File
# Begin Source File

SOURCE=.\Simulation.cpp
# End Source File
# Begin Source File

SOURCE=.\SimulationDoc.cpp
# End Source File
# Begin Source File

SOURCE=.\SimulationView.cpp
# End Source File
# Begin Source File

SOURCE=.\SocketAsyncServer.cpp
# End Source File
# Begin Source File

SOURCE=.\SocketClient.cpp
# End Source File
# Begin Source File

SOURCE=.\SocketReceiver.cpp
# End Source File
# Begin Source File

SOURCE=.\SocketServer.cpp
# End Source File
# Begin Source File

SOURCE=.\StdAfx.cpp
# ADD CPP /Yc"stdafx.h"
# End Source File
# End Group
# Begin Group "Header Files"

# PROP Default_Filter "h;hpp;hxx;hm;inl"
# Begin Group "Corba Header"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\dem_simIDL_c.h
# End Source File
# Begin Source File

SOURCE=.\dem_simIDL_s.h
# End Source File
# Begin Source File

SOURCE=.\ifm_simIDL_c.h
# End Source File
# Begin Source File

SOURCE=.\ifm_simIDL_s.h
# End Source File
# Begin Source File

SOURCE=.\itransportIDL_c.h
# End Source File
# Begin Source File

SOURCE=.\itransportIDL_s.h
# End Source File
# Begin Source File

SOURCE=.\sim_ifmIDL_c.h
# End Source File
# Begin Source File

SOURCE=.\sim_ifmIDL_s.h
# End Source File
# End Group
# Begin Source File

SOURCE=.\AddActionValue.h
# End Source File
# Begin Source File

SOURCE=.\AddVMSActionMap.h
# End Source File
# Begin Source File

SOURCE=.\Calibration.h
# End Source File
# Begin Source File

SOURCE=.\Centroid.h
# End Source File
# Begin Source File

SOURCE=.\ChgPasswd.h
# End Source File
# Begin Source File

SOURCE=.\ChildFrm.h
# End Source File
# Begin Source File

SOURCE=.\CorbaClientIFM.h
# End Source File
# Begin Source File

SOURCE=.\CorbaClientSIM.h
# End Source File
# Begin Source File

SOURCE=.\CorbaServerDEM.h
# End Source File
# Begin Source File

SOURCE=.\CorbaServerDEMImpl.h
# End Source File
# Begin Source File

SOURCE=.\CorbaServerIFM.h
# End Source File
# Begin Source File

SOURCE=.\CorbaServerIFMImpl.h
# End Source File
# Begin Source File

SOURCE=.\CorbaSIM.h
# End Source File
# Begin Source File

SOURCE=.\Crypto.h
# End Source File
# Begin Source File

SOURCE=.\DataForCalib.h
# End Source File
# Begin Source File

SOURCE=.\DataForOD.h
# End Source File
# Begin Source File

SOURCE=.\DayCatParam.h
# End Source File
# Begin Source File

SOURCE=.\DBConnect.h
# End Source File
# Begin Source File

SOURCE=.\DBDlg.h
# End Source File
# Begin Source File

SOURCE=.\DetData.h
# End Source File
# Begin Source File

SOURCE=.\DirDialog.h
# End Source File
# Begin Source File

SOURCE=.\DlgActionValue.h
# End Source File
# Begin Source File

SOURCE=.\DlgFilterCentroids.h
# End Source File
# Begin Source File

SOURCE=.\DlgMainActionMap.h
# End Source File
# Begin Source File

SOURCE=.\DlgSetSignalCP.h
# End Source File
# Begin Source File

SOURCE=.\DlgUpdateNetwork.h
# End Source File
# Begin Source File

SOURCE=.\EngineControl.h
# End Source File
# Begin Source File

SOURCE=.\ErpZone.h
# End Source File
# Begin Source File

SOURCE=.\GetExt.h
# End Source File
# Begin Source File

SOURCE=.\GetOffset.h
# End Source File
# Begin Source File

SOURCE=.\GlideSite.h
# End Source File
# Begin Source File

SOURCE=.\IPAction.h
# End Source File
# Begin Source File

SOURCE=.\IPActionMap.h
# End Source File
# Begin Source File

SOURCE=.\IPCmd.h
# End Source File
# Begin Source File

SOURCE=.\LinkData.h
# End Source File
# Begin Source File

SOURCE=.\LinkDataCalib.h
# End Source File
# Begin Source File

SOURCE=.\Logger.h
# End Source File
# Begin Source File

SOURCE=.\MainFrm.h
# End Source File
# Begin Source File

SOURCE=.\ReportCtrl.h
# End Source File
# Begin Source File

SOURCE=.\Resource.h
# End Source File
# Begin Source File

SOURCE=.\SIMDevEngine.h
# End Source File
# Begin Source File

SOURCE=.\SimEnv.h
# End Source File
# Begin Source File

SOURCE=.\SimIP.h
# End Source File
# Begin Source File

SOURCE=.\SimIR.h
# End Source File
# Begin Source File

SOURCE=.\SIMOpeEngine.h
# End Source File
# Begin Source File

SOURCE=.\SIMOpeSecEngine.h
# End Source File
# Begin Source File

SOURCE=.\SimPty.h
# End Source File
# Begin Source File

SOURCE=.\SimRequest.h
# End Source File
# Begin Source File

SOURCE=.\Simulation.h
# End Source File
# Begin Source File

SOURCE=.\SimulationDoc.h
# End Source File
# Begin Source File

SOURCE=.\SimulationView.h
# End Source File
# Begin Source File

SOURCE=.\SocketAsyncServer.h
# End Source File
# Begin Source File

SOURCE=.\SocketClient.h
# End Source File
# Begin Source File

SOURCE=.\SocketReceiver.h
# End Source File
# Begin Source File

SOURCE=.\SocketServer.h
# End Source File
# Begin Source File

SOURCE=.\StdAfx.h
# End Source File
# Begin Source File

SOURCE=.\VBSleepAPI.h
# End Source File
# End Group
# Begin Group "Resource Files"

# PROP Default_Filter "ico;cur;bmp;dlg;rc2;rct;bin;rgs;gif;jpg;jpeg;jpe"
# Begin Source File

SOURCE=.\res\iconsim.ico
# End Source File
# Begin Source File

SOURCE=.\res\SIM_Icon_car.gif
# End Source File
# Begin Source File

SOURCE=.\res\Simulation.ico
# End Source File
# Begin Source File

SOURCE=.\res\Simulation.rc2
# End Source File
# Begin Source File

SOURCE=.\res\SimulationDoc.ico
# End Source File
# Begin Source File

SOURCE=.\res\Toolbar.bmp
# End Source File
# Begin Source File

SOURCE=.\res\toolbar1.bmp
# End Source File
# End Group
# Begin Source File

SOURCE=.\startup\password.properties
# End Source File
# Begin Source File

SOURCE=.\ReadMe.txt
# End Source File
# Begin Source File

SOURCE=.\startup\sim.properties
# End Source File
# Begin Source File

SOURCE=.\Simulation.dsp
# End Source File
# Begin Source File

SOURCE=.\Simulation.rc
# End Source File
# End Target
# End Project
