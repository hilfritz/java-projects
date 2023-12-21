# Microsoft Developer Studio Project File - Name="IW" - Package Owner=<4>
# Microsoft Developer Studio Generated Build File, Format Version 6.00
# ** DO NOT EDIT **

# TARGTYPE "Win32 (x86) Application" 0x0101

CFG=IW - WIN32 DEBUG
!MESSAGE This is not a valid makefile. To build this project using NMAKE,
!MESSAGE use the Export Makefile command and run
!MESSAGE 
!MESSAGE NMAKE /f "IW.mak".
!MESSAGE 
!MESSAGE You can specify a configuration when running NMAKE
!MESSAGE by defining the macro CFG on the command line. For example:
!MESSAGE 
!MESSAGE NMAKE /f "IW.mak" CFG="IW - WIN32 DEBUG"
!MESSAGE 
!MESSAGE Possible choices for configuration are:
!MESSAGE 
!MESSAGE "IW - Win32 Release" (based on "Win32 (x86) Application")
!MESSAGE "IW - Win32 Debug" (based on "Win32 (x86) Application")
!MESSAGE "IW - Win32 KPE Release" (based on "Win32 (x86) Application")
!MESSAGE "IW - Win32 KPE Debug" (based on "Win32 (x86) Application")
!MESSAGE "IW - Win32 UnitTest" (based on "Win32 (x86) Application")
!MESSAGE 

# Begin Project
# PROP AllowPerConfigDependencies 0
# PROP Scc_ProjName ""$/IW", BAAAAAAA"
# PROP Scc_LocalPath "."
CPP=cl.exe
MTL=midl.exe
RSC=rc.exe

!IF  "$(CFG)" == "IW - Win32 Release"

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
# ADD CPP /nologo /MD /Gi /GR /GX /ZI /I "C:\bes\include" /I "C:\bes\include\stubs" /I "C:\Program Files\HTML Help Workshop\include" /I ".\stub\\" /I ".\include" /I ".\include\haru\win32" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /D "_AFXDLL" /D _WIN32_WINNT=0x500 /D "_CCM_ERS" /D BUFFERSIZE=16777216 /Fr"Debug/" /Fp"Debug/IW.pch" /Yu"stdafx.h" /Fo"Debug/" /Fd"Debug/" /FD /GZ /Zm300 /c
# ADD BASE MTL /nologo /D "NDEBUG" /mktyplib203 /win32
# ADD MTL /nologo /D "NDEBUG" /mktyplib203 /win32
# ADD BASE RSC /l 0x409 /d "NDEBUG" /d "_AFXDLL"
# ADD RSC /l 0x409 /d "NDEBUG" /d "_AFXDLL"
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LINK32=link.exe
# ADD BASE LINK32 /nologo /subsystem:windows /machine:I386
# ADD LINK32 Ws2_32.lib htmlhelp.lib cosnotify.lib useuntypeevent.lib winmm.lib libhpdf.lib libpng.lib zlib.lib curllib.lib /nologo /stack:0x7a1200 /subsystem:windows /incremental:yes /machine:I386 /out:"C:\tt0103\CCM\IW.exe" /libpath:"C:\bes\lib" /libpath:"C:\Program Files\HTML Help Workshop\lib\\" /libpath:"lib\haru" /libpath:"lib\b64" /libpath:"lib\curl" /verbose:lib
# SUBTRACT LINK32 /pdb:none
# Begin Special Build Tool
SOURCE="$(InputPath)"
PostBuild_Desc=Remember to:
PostBuild_Cmds=echo - Update version number in About box as well as VS_VERSION_INFO in IW.rc	echo - Switch to unit test configuration and run tests before deployment	copy /b Login.cpp +,,
# End Special Build Tool

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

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
# ADD CPP /nologo /MD /W3 /GR /GX /ZI /Od /I "C:\bes\include" /I "C:\bes\include\stubs" /I "C:\Program Files\HTML Help Workshop\include" /I ".\stub\\" /I ".\include" /I ".\include\haru\win32" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /D "_AFXDLL" /D _WIN32_WINNT=0x500 /D "_CCM_ERS" /D BUFFERSIZE=16777216 /Fr /Yu"stdafx.h" /FD /GZ /Zm300 /c
# ADD BASE MTL /nologo /D "_DEBUG" /mktyplib203 /win32
# ADD MTL /nologo /D "_DEBUG" /mktyplib203 /win32
# ADD BASE RSC /l 0x409 /d "_DEBUG" /d "_AFXDLL"
# ADD RSC /l 0x409 /d "_DEBUG" /d "_AFXDLL" /d "_CCM_ERS"
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LINK32=link.exe
# ADD BASE LINK32 /nologo /subsystem:windows /debug /machine:I386 /pdbtype:sept
# ADD LINK32 Ws2_32.lib htmlhelp.lib cosnotify.lib useuntypeevent.lib winmm.lib libhpdf.lib libpng.lib zlib.lib curllib.lib /nologo /stack:0x7a1200 /subsystem:windows /debug /machine:I386 /out:"C:\tt0103\CCM\IW_Debug.exe" /libpath:"C:\bes\lib" /libpath:"C:\Program Files\HTML Help Workshop\lib\\" /libpath:"lib\haru" /libpath:"lib\b64" /libpath:"lib\curl"
# SUBTRACT LINK32 /pdb:none
# Begin Special Build Tool
SOURCE="$(InputPath)"
PostBuild_Desc=Touch Login.cpp
PostBuild_Cmds=copy /b Login.cpp +,,
# End Special Build Tool

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

# PROP BASE Use_MFC 6
# PROP BASE Use_Debug_Libraries 0
# PROP BASE Output_Dir "IW___Win32_KPE_Release0"
# PROP BASE Intermediate_Dir "IW___Win32_KPE_Release0"
# PROP BASE Ignore_Export_Lib 0
# PROP BASE Target_Dir ""
# PROP Use_MFC 6
# PROP Use_Debug_Libraries 0
# PROP Output_Dir "IW___Win32_KPE_Release"
# PROP Intermediate_Dir "IW___Win32_KPE_Release"
# PROP Ignore_Export_Lib 0
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MD /GR /GX /O2 /I "C:\bes\include" /I "C:\bes\include\stubs" /I "C:\Program Files\HTML Help Workshop\include" /I ".\stub\\" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /D "NDEBUG" /D "_AFXDLL" /D _WIN32_WINNT=0x500 /Yu"stdafx.h" /FD /c
# ADD CPP /nologo /MD /GR /GX /O2 /I "C:\bes\include" /I "C:\bes\include\stubs" /I "C:\Program Files\HTML Help Workshop\include" /I ".\stub\\" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /D "NDEBUG" /D "_AFXDLL" /D _WIN32_WINNT=0x500 /D "_CCM_KPE" /FR /Yu"stdafx.h" /FD /c
# ADD BASE MTL /nologo /D "NDEBUG" /mktyplib203 /win32
# ADD MTL /nologo /D "NDEBUG" /mktyplib203 /win32
# ADD BASE RSC /l 0x409 /d "NDEBUG" /d "_AFXDLL"
# ADD RSC /l 0x409 /d "NDEBUG" /d "_AFXDLL" /d "_CCM_KPE"
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LINK32=link.exe
# ADD BASE LINK32 htmlhelp.lib /nologo /subsystem:windows /machine:I386 /out:"C:\tt0103\CCM\IW.exe" /libpath:"C:\bes\lib" /libpath:"C:\Program Files\HTML Help Workshop\lib\\"
# ADD LINK32 htmlhelp.lib cosnotify.lib useuntypeevent.lib winmm.lib /nologo /subsystem:windows /machine:I386 /out:"C:\tt0103\CCM\IW_KPE.exe" /libpath:"C:\bes\lib" /libpath:"C:\Program Files\HTML Help Workshop\lib\\"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# PROP BASE Use_MFC 6
# PROP BASE Use_Debug_Libraries 1
# PROP BASE Output_Dir "IW___Win32_KPE_Debug0"
# PROP BASE Intermediate_Dir "IW___Win32_KPE_Debug0"
# PROP BASE Ignore_Export_Lib 0
# PROP BASE Target_Dir ""
# PROP Use_MFC 6
# PROP Use_Debug_Libraries 1
# PROP Output_Dir "IW___Win32_KPE_Debug"
# PROP Intermediate_Dir "IW___Win32_KPE_Debug"
# PROP Ignore_Export_Lib 0
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MD /Gm /Gi /GR /GX /ZI /I "C:\bes\include" /I "C:\bes\include\stubs" /I "C:\BES\include\visinotify" /I "C:\Program Files\HTML Help Workshop\include" /I ".\stub\\" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /D "_AFXDLL" /D _WIN32_WINNT=0x500 /D "_CCM_UMH" /FR /Yu"stdafx.h" /FD /GZ /Zm300 /c
# ADD CPP /nologo /MD /Gm /Gi /GR /GX /ZI /I "C:\bes\include" /I "C:\bes\include\stubs" /I "C:\BES\include\visinotify" /I "C:\Program Files\HTML Help Workshop\include" /I ".\stub\\" /I ".\\" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /D "_AFXDLL" /D _WIN32_WINNT=0x500 /D "_CCM_KPE" /FR /Yu"stdafx.h" /FD /GZ /Zm300 /c
# ADD BASE MTL /nologo /D "_DEBUG" /mktyplib203 /win32
# ADD MTL /nologo /D "_DEBUG" /mktyplib203 /win32
# ADD BASE RSC /l 0x409 /d "_AFXDLL" /d "_CCM_UMH"
# ADD RSC /l 0x409 /d "_AFXDLL" /d "_CCM_KPE"
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LINK32=link.exe
# ADD BASE LINK32 htmlhelp.lib cosnotify.lib useuntypeevent.lib /nologo /subsystem:windows /debug /machine:I386 /out:"C:\tt0103\CCM\IW_Debug.exe" /libpath:"C:\BES\lib"
# SUBTRACT BASE LINK32 /profile
# ADD LINK32 htmlhelp.lib cosnotify.lib useuntypeevent.lib winmm.lib /nologo /subsystem:windows /debug /machine:I386 /out:"C:\tt0103\CCM\IW_KPE_Debug.exe" /libpath:"C:\BES\lib"
# SUBTRACT LINK32 /profile /incremental:no

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# PROP BASE Use_MFC 6
# PROP BASE Use_Debug_Libraries 0
# PROP BASE Output_Dir "IW___Win32_UnitTest"
# PROP BASE Intermediate_Dir "IW___Win32_UnitTest"
# PROP BASE Ignore_Export_Lib 0
# PROP BASE Target_Dir ""
# PROP Use_MFC 6
# PROP Use_Debug_Libraries 0
# PROP Output_Dir "IW___Win32_UnitTest"
# PROP Intermediate_Dir "IW___Win32_UnitTest"
# PROP Ignore_Export_Lib 0
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MD /GR /GX /O2 /I "C:\bes\include" /I "C:\bes\include\stubs" /I "C:\Program Files\HTML Help Workshop\include" /I ".\stub\\" /I ".\include" /I ".\include\haru\win32" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /D "NDEBUG" /D "_AFXDLL" /D _WIN32_WINNT=0x500 /D BUFFERSIZE=16777216 /FR /Yu"stdafx.h" /FD /c
# ADD CPP /nologo /MD /GR /GX /O2 /I "C:\bes\include" /I "C:\bes\include\stubs" /I "C:\Program Files\HTML Help Workshop\include" /I ".\stub\\" /I ".\include" /I ".\include\haru\win32" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /D "NDEBUG" /D _WIN32_WINNT=0x500 /D BUFFERSIZE=16777216 /D "_AFXDLL" /D "_TESTING" /Fr /Yu"stdafx.h" /FD /c
# ADD BASE MTL /nologo /D "NDEBUG" /mktyplib203 /win32
# ADD MTL /nologo /D "NDEBUG" /mktyplib203 /win32
# ADD BASE RSC /l 0x409 /d "NDEBUG" /d "_AFXDLL"
# ADD RSC /l 0x409 /d "NDEBUG" /d "_AFXDLL"
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LINK32=link.exe
# ADD BASE LINK32 Ws2_32.lib htmlhelp.lib cosnotify.lib useuntypeevent.lib winmm.lib libhpdf.lib libpng.lib zlib.lib libb64.lib curllib.lib /nologo /subsystem:windows /incremental:yes /machine:I386 /out:"C:\tt0103\CCM\IW.exe" /libpath:"C:\bes\lib" /libpath:"C:\Program Files\HTML Help Workshop\lib\\" /libpath:"lib\haru" /libpath:"lib\b64" /libpath:"lib\curl" /verbose:lib
# SUBTRACT BASE LINK32 /pdb:none
# ADD LINK32 Ws2_32.lib htmlhelp.lib cosnotify.lib useuntypeevent.lib winmm.lib libhpdf.lib libpng.lib zlib.lib curllib.lib /nologo /subsystem:windows /incremental:yes /machine:I386 /out:"C:\tt0103\CCM\IW_Unit_Test.exe" /libpath:"C:\bes\lib" /libpath:"C:\Program Files\HTML Help Workshop\lib\\" /libpath:"lib\haru" /libpath:"lib\b64" /libpath:"lib\curl" /libpath:"lib\cppunit" /verbose:lib
# SUBTRACT LINK32 /pdb:none

!ENDIF 

# Begin Target

# Name "IW - Win32 Release"
# Name "IW - Win32 Debug"
# Name "IW - Win32 KPE Release"
# Name "IW - Win32 KPE Debug"
# Name "IW - Win32 UnitTest"
# Begin Group "Source Files"

# PROP Default_Filter "cpp;c;cxx;rc;def;r;odl;idl;hpj;bat"
# Begin Group "IDL Stub"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\stub\itransportIDL_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\itransportIDL_ea_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\itransportIDL_ea_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\itransportIDL_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_emas2_data_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_emas2_data_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_emas_data_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_emas_data_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_ers_data_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_ers_data_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_glide_data_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_glide_data_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_iw_data_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /nologo /Gm /Gi /Yu
# SUBTRACT CPP /O<none>

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_iw_data_p2_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_iw_data_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_iw_interface_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_iw_interface_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_je3_data_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_je3_data_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_kpe_data_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_kpe_data_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_st_data_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_st_data_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_umh_data_c.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\stub\oi_umh_data_s.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W1
# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# ADD CPP /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# End Group
# Begin Group "ActionPlan"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\ActionPlanDelayDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\ActionPlanDetailDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\ActionPlanOIInterface.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\ActionPlanScheduleDetailDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\ActionPlanScheduleDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\ActionPlanSearchDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\ActionPlanView.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# End Group
# Begin Group "UMH"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\72HourWorkOrderView.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\EAOPEStatuView.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\EMasOPEFilterDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\EMASOPEStatuView.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\HistWorkOrderView.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\UMHandling.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\UMHCallInDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\UMHDuplicateAlarmDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\UMHSelEA.cpp
# End Source File
# Begin Source File

SOURCE=.\UMHSeleGLIDESiteID.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\UMHSelEquipment.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\UMHSelFCT.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\UMHSelItpt.cpp
# End Source File
# Begin Source File

SOURCE=.\UMHSelJeye.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\UMHSelSGT.cpp
# End Source File
# Begin Source File

SOURCE=.\UMHSelWVI.cpp
# End Source File
# Begin Source File

SOURCE=.\WorkOrderDetailDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\WorkOrderFilterDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\WorkOrderView.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# End Group
# Begin Group "Configuration"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\AvalancheDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbHandler.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsEmasEptMap.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsEwayCfg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsFaxTempl.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsFireareaPlanCfg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRAccType.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRBreakdown.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRBreakdownType.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRDangerType.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRDir.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIREntrance.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRExit.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRIfmApStatus.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRLaneBlockage.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRLocCode.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRLocType.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRObstacleType.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIROpinion.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRPartnerType.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRRoadState.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRRoadworkType.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRSource.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRTowingType.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRTpClearance.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRTrafficState.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRType.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRVehCat.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRVeriState.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRVisibility.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRWeatherDetail.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRWeatherEvent.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIWFunc.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIWProfile.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIWProfileFuncMap.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsIWUser.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsPictogram.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsPtzCameraLock.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsRecipient.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsRecipientGrp.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsRecipientGrpMap.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsRegion.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsSasiDetMap.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsVmsCate.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsZone.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\LocDbRsZoneCoverage.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\OIAvalancheFilterCfg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\OIDataBackup.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\OIExtPartner.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\OIPictogramCfg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\OIPtzCameraLock.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\OITtdThresholdCfg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\OIUserProfileCfg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\OIVmsDefaultCfg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\OIVmsLibConfig.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\TtdThresholdDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\VmsDefaultDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\VMSDialog.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\VmsLibCateDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\VMSLibControlDialog.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\VmsLibDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\VmsLibImport.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# End Group
# Begin Group "IR"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\Els1AccidentDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1DiversionDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1FireDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1MiscellaneousDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1ObstacleDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1PlantFailureDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1ReverseFlowDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1RoadBlockDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1Roadworks.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1SlowTrafficDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1UnattendedVehiclesDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1VehBreakdownDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els1WeatherDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els2Dlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els3Dlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els3JunctionDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els4Dlg.cpp
# End Source File
# Begin Source File

SOURCE=.\ElsAllView.cpp
# End Source File
# Begin Source File

SOURCE=.\ElsArterialBaseDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\ElsChildFrame.cpp
# End Source File
# Begin Source File

SOURCE=.\ElsExpressBaseDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\ELSID2IRID.cpp
# End Source File
# Begin Source File

SOURCE=.\ElsListView.cpp
# End Source File
# Begin Source File

SOURCE=.\IRHandling.cpp
# End Source File
# Begin Source File

SOURCE=.\IRHis.cpp
# End Source File
# Begin Source File

SOURCE=.\IRHISTListFilterDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\IRLabelCfg.cpp
# End Source File
# Begin Source File

SOURCE=.\IRListFilterDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\PartnerDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TowInfoDlg.cpp
# End Source File
# End Group
# Begin Group "IW CORBA"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\CorbaIW.cpp
# End Source File
# Begin Source File

SOURCE=.\CorbaIwClient.cpp
# End Source File
# Begin Source File

SOURCE=.\CorbaIwServer.cpp
# End Source File
# Begin Source File

SOURCE=.\CorbaIwServerImpl.cpp
# End Source File
# Begin Source File

SOURCE=.\PullView.cpp
# End Source File
# Begin Source File

SOURCE=.\PullView_PMCS.cpp
# End Source File
# Begin Source File

SOURCE=.\PullView_RT.cpp
# End Source File
# Begin Source File

SOURCE=.\PushView.cpp
# End Source File
# Begin Source File

SOURCE=.\PushView_PMCS.cpp
# End Source File
# Begin Source File

SOURCE=.\PushView_RT.cpp
# End Source File
# Begin Source File

SOURCE=.\PushViewBase.cpp
# End Source File
# Begin Source File

SOURCE=.\UseUntypedPull.cpp
# End Source File
# End Group
# Begin Group "Fax, Print, SMS"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\FaxContactDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\FaxEventEditDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\FaxEventInfoDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\FaxGroupContactDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\FaxHTTPManager.cpp
# End Source File
# Begin Source File

SOURCE=.\FaxPdfWriter.cpp
# End Source File
# Begin Source File

SOURCE=.\FaxRecipient.cpp
# End Source File
# Begin Source File

SOURCE=.\FaxRecipientAddrBkDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\FaxTemplateDoc.cpp
# End Source File
# Begin Source File

SOURCE=.\FaxTemplateForm.cpp
# End Source File
# Begin Source File

SOURCE=.\MessagingSvcDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\PrntReport.cpp
# End Source File
# Begin Source File

SOURCE=.\PrntScreen.cpp
# End Source File
# End Group
# Begin Group "GLIDE"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\GlideActionListDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideAPSplitDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideBlank.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideCurrentStatusDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideCycTimeDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideHandling.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideLinkPlanDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideMDPlanDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideOffsetPlanDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideOIInterface.cpp
# End Source File
# Begin Source File

SOURCE=.\GlideSplitPlanDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\JunctionCtrlDlg.cpp
# End Source File
# End Group
# Begin Group "Main"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\BeaconDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\ChildFrm.cpp
# End Source File
# Begin Source File

SOURCE=.\FixedChildFrm.cpp
# End Source File
# Begin Source File

SOURCE=.\FrontPageDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\GISWaitingPage.cpp
# End Source File
# Begin Source File

SOURCE=.\GlobeVar.cpp
# End Source File
# Begin Source File

SOURCE=.\IW.cpp
# End Source File
# Begin Source File

SOURCE=.\IWDoc.cpp
# End Source File
# Begin Source File

SOURCE=.\IWView.cpp
# End Source File
# Begin Source File

SOURCE=.\MainFrm.cpp
# End Source File
# End Group
# Begin Group "History"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\EquipmentStatusHis.cpp
# End Source File
# Begin Source File

SOURCE=.\OprCmdHis.cpp
# End Source File
# End Group
# Begin Group "Tech Alarm"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\TechAlarmCfgDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TechAlarmHis.cpp
# End Source File
# Begin Source File

SOURCE=.\TechAlarmShareData.cpp
# End Source File
# Begin Source File

SOURCE=.\TechAlarmView.cpp
# End Source File
# Begin Source File

SOURCE=.\TechnicalAlarmHandling.cpp
# End Source File
# End Group
# Begin Group "Reading Alarm"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\EnvironMeasureListDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\ReadingAlarmHandling.cpp
# End Source File
# Begin Source File

SOURCE=.\ReadingAlarmHis.cpp
# End Source File
# Begin Source File

SOURCE=.\ReadingView.cpp
# End Source File
# End Group
# Begin Group "Traffic Alert"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\TrafficAlertCfgDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TrafficAlertHandling.cpp
# End Source File
# Begin Source File

SOURCE=.\TrafficAlertHis.cpp
# End Source File
# Begin Source File

SOURCE=.\TrafficAlertSnapshot.cpp
# End Source File
# Begin Source File

SOURCE=.\TrafficAlertView.cpp
# End Source File
# End Group
# Begin Group "Socket"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\ProtocolRx.cpp
# End Source File
# Begin Source File

SOURCE=.\Socket.cpp
# End Source File
# Begin Source File

SOURCE=.\SocketDx.cpp
# End Source File
# Begin Source File

SOURCE=.\SocketRx.cpp
# End Source File
# Begin Source File

SOURCE=.\SocketTx.cpp
# End Source File
# Begin Source File

SOURCE=.\SvrConnectedSock.cpp
# End Source File
# Begin Source File

SOURCE=.\SvrListenSock.cpp
# End Source File
# Begin Source File

SOURCE=.\UDPConSock.cpp
# End Source File
# End Group
# Begin Group "Misc"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\BDialog.cpp
# End Source File
# Begin Source File

SOURCE=.\CateEdit.cpp
# End Source File
# Begin Source File

SOURCE=.\ChangeUserPwdDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\ChosePlanDialog.cpp
# End Source File
# Begin Source File

SOURCE=.\CntrItem.cpp
# End Source File
# Begin Source File

SOURCE=.\commondialog.cpp
# End Source File
# Begin Source File

SOURCE=.\ConfigFile.cpp
# End Source File
# Begin Source File

SOURCE=.\ConfirmModeSwitchDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\ControllableDialog.cpp
# End Source File
# Begin Source File

SOURCE=.\Crypto.cpp
# End Source File
# Begin Source File

SOURCE=.\DIB.CPP
# End Source File
# Begin Source File

SOURCE=.\ForceUserLogout.cpp
# End Source File
# Begin Source File

SOURCE=.\FunctionControl.cpp
# End Source File
# Begin Source File

SOURCE=.\GdiplusHelperFunctions.cpp
# End Source File
# Begin Source File

SOURCE=.\ImageArea.cpp
# End Source File
# Begin Source File

SOURCE=.\InPlaceCombo.cpp
# End Source File
# Begin Source File

SOURCE=.\IpFrame.cpp
# End Source File
# Begin Source File

SOURCE=.\hlp\IW.hpj

!IF  "$(CFG)" == "IW - Win32 Release"

# PROP Ignore_Default_Tool 1
USERDEP__IW_HP="hlp\AfxCore.rtf"	"hlp\AfxPrint.rtf"	"hlp\$(TargetName).hm"	
# Begin Custom Build - Making help file...
OutDir=.\Release
TargetName=IW
InputPath=.\hlp\IW.hpj
InputName=IW

"$(OutDir)\$(InputName).hlp" : $(SOURCE) "$(INTDIR)" "$(OUTDIR)"
	start /wait hcw /C /E /M "hlp\$(InputName).hpj" 
	if errorlevel 1 goto :Error 
	if not exist "hlp\$(InputName).hlp" goto :Error 
	copy "hlp\$(InputName).hlp" $(OutDir) 
	goto :done 
	:Error 
	echo hlp\$(InputName).hpj(1) : error: 
	type "hlp\$(InputName).log" 
	:done 
	
# End Custom Build

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# PROP Ignore_Default_Tool 1
USERDEP__IW_HP="hlp\AfxCore.rtf"	"hlp\AfxPrint.rtf"	"hlp\$(TargetName).hm"	
# Begin Custom Build - Making help file...
OutDir=.\Debug
TargetName=IW_Debug
InputPath=.\hlp\IW.hpj
InputName=IW

"$(OutDir)\$(InputName).hlp" : $(SOURCE) "$(INTDIR)" "$(OUTDIR)"
	start /wait hcw /C /E /M "hlp\$(InputName).hpj" 
	if errorlevel 1 goto :Error 
	if not exist "hlp\$(InputName).hlp" goto :Error 
	copy "hlp\$(InputName).hlp" $(OutDir) 
	goto :done 
	:Error 
	echo hlp\$(InputName).hpj(1) : error: 
	type "hlp\$(InputName).log" 
	:done 
	
# End Custom Build

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

# PROP BASE Ignore_Default_Tool 1
# PROP Ignore_Default_Tool 1
USERDEP__IW_HP="hlp\AfxCore.rtf"	"hlp\AfxPrint.rtf"	"hlp\$(TargetName).hm"	
# Begin Custom Build - Making help file...
OutDir=.\IW___Win32_KPE_Release
TargetName=IW_KPE
InputPath=.\hlp\IW.hpj
InputName=IW

"$(OutDir)\$(InputName).hlp" : $(SOURCE) "$(INTDIR)" "$(OUTDIR)"
	start /wait hcw /C /E /M "hlp\$(InputName).hpj" 
	if errorlevel 1 goto :Error 
	if not exist "hlp\$(InputName).hlp" goto :Error 
	copy "hlp\$(InputName).hlp" $(OutDir) 
	goto :done 
	:Error 
	echo hlp\$(InputName).hpj(1) : error: 
	type "hlp\$(InputName).log" 
	:done 
	
# End Custom Build

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# PROP BASE Ignore_Default_Tool 1
# PROP Ignore_Default_Tool 1
USERDEP__IW_HP="hlp\AfxCore.rtf"	"hlp\AfxPrint.rtf"	"hlp\$(TargetName).hm"	
# Begin Custom Build - Making help file...
OutDir=.\IW___Win32_KPE_Debug
TargetName=IW_KPE_Debug
InputPath=.\hlp\IW.hpj
InputName=IW

"$(OutDir)\$(InputName).hlp" : $(SOURCE) "$(INTDIR)" "$(OUTDIR)"
	start /wait hcw /C /E /M "hlp\$(InputName).hpj" 
	if errorlevel 1 goto :Error 
	if not exist "hlp\$(InputName).hlp" goto :Error 
	copy "hlp\$(InputName).hlp" $(OutDir) 
	goto :done 
	:Error 
	echo hlp\$(InputName).hpj(1) : error: 
	type "hlp\$(InputName).log" 
	:done 
	
# End Custom Build

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# PROP BASE Ignore_Default_Tool 1
# PROP Ignore_Default_Tool 1
USERDEP__IW_HP="hlp\AfxCore.rtf"	"hlp\AfxPrint.rtf"	"hlp\$(TargetName).hm"	
# Begin Custom Build - Making help file...
OutDir=.\IW___Win32_UnitTest
TargetName=IW_Unit_Test
InputPath=.\hlp\IW.hpj
InputName=IW

"$(OutDir)\$(InputName).hlp" : $(SOURCE) "$(INTDIR)" "$(OUTDIR)"
	start /wait hcw /C /E /M "hlp\$(InputName).hpj" 
	if errorlevel 1 goto :Error 
	if not exist "hlp\$(InputName).hlp" goto :Error 
	copy "hlp\$(InputName).hlp" $(OutDir) 
	goto :done 
	:Error 
	echo hlp\$(InputName).hpj(1) : error: 
	type "hlp\$(InputName).log" 
	:done 
	
# End Custom Build

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\IW.rc
# End Source File
# Begin Source File

SOURCE=.\IWErrorLog.cpp
# End Source File
# Begin Source File

SOURCE=.\IWErrorMsgDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\IWPwdPolicyDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\KeystrokeEngine.cpp
# End Source File
# Begin Source File

SOURCE=.\Login.cpp
# End Source File
# Begin Source File

SOURCE=.\MappingBuffer.cpp
# End Source File
# Begin Source File

SOURCE=.\MiscHandling.cpp
# End Source File
# Begin Source File

SOURCE=.\ModeSwitchDialog.cpp
# End Source File
# Begin Source File

SOURCE=.\PasswordError.cpp
# End Source File
# Begin Source File

SOURCE=.\ProfileConfig.cpp
# End Source File
# Begin Source File

SOURCE=.\ProgressTimeToComplete.cpp
# End Source File
# Begin Source File

SOURCE=.\ProgressWnd.cpp
# End Source File
# Begin Source File

SOURCE=.\pugixml.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\pugixpath.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT BASE CPP /YX /Yc /Yu
# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\ReportCtrl.cpp
# End Source File
# Begin Source File

SOURCE=.\ReportUnSort.cpp
# End Source File
# Begin Source File

SOURCE=.\ResizableFormView.cpp
# End Source File
# Begin Source File

SOURCE=.\ScatsAccess.cpp
# End Source File
# Begin Source File

SOURCE=.\SetTimeDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SrvrItem.cpp
# End Source File
# Begin Source File

SOURCE=.\StatusControl.cpp
# End Source File
# Begin Source File

SOURCE=.\StatusStatic.cpp
# End Source File
# Begin Source File

SOURCE=.\StdAfx.cpp
# ADD CPP /Yc"stdafx.h"
# End Source File
# Begin Source File

SOURCE=.\StringUtil.cpp
# End Source File
# Begin Source File

SOURCE=.\T3ConfirmDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\T3InfoDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TaggedEquipmentDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TaggingDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\ThreadSafeTime.cpp
# End Source File
# Begin Source File

SOURCE=.\thumbnailDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\UnblockUserDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\UserCheckDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\UserConfig.cpp
# End Source File
# Begin Source File

SOURCE=.\UserProfileDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WindowEngine.cpp
# End Source File
# Begin Source File

SOURCE=.\XTabCtrl.cpp
# End Source File
# Begin Source File

SOURCE=.\ZoneManager.cpp
# End Source File
# End Group
# Begin Group "KPE"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\KpeOPEFilterDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\KPEOPEStatuView.cpp
# End Source File
# Begin Source File

SOURCE=.\RecommendedAction.cpp
# End Source File
# End Group
# Begin Group "FCT"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\STAirConControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STBeaconLightingControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STBVMSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STBVMSDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STBVMSLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STCameraControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STCBControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STEVMSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STEVMSLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STFAFControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STGenControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STJetFanControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STJFNGControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STLUSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STNESControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STNLTControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STPreviewRBBI.cpp
# End Source File
# Begin Source File

SOURCE=.\STRBBIControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STSVMSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STSVMSDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STSVMSLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STTunnelLightingControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\UMHSelST.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVConstant.cpp
# End Source File
# End Group
# Begin Group "WVT"

# PROP Default_Filter "*.cpp"
# Begin Source File

SOURCE=.\AVMSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\AVMSDefault.cpp
# End Source File
# Begin Source File

SOURCE=.\AVMSLibraryDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\ConfirmDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\CongestionEndPtDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Els3MultiCongEndPtDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\FBServerSelDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\MessageLogDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\MessengerDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\MessengerHandling.cpp
# End Source File
# Begin Source File

SOURCE=.\RBIWControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTAVMSLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTEVMSLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STColorVMSCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STColorVMSDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STColorVMSLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\STEVMSCtl.cpp
# End Source File
# Begin Source File

SOURCE=.\STEVMSDefault.cpp
# End Source File
# Begin Source File

SOURCE=.\STEVMSLib.cpp
# End Source File
# Begin Source File

SOURCE=.\STPreviewRBIS.cpp
# End Source File
# Begin Source File

SOURCE=.\STPreviewRBIW.cpp
# End Source File
# Begin Source File

SOURCE=.\STTSDControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\Telnet.cpp
# End Source File
# Begin Source File

SOURCE=.\VMSSaveSelection.cpp
# End Source File
# Begin Source File

SOURCE=.\VmsTemplateLoaderDB.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVACMControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVBEAControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVCameraCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVDCTControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVDORControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVDRTMControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVDSVControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVELDRControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVERBGControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVFAFControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVFEDRControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVFOPControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVGENControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVIASCControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVITDRControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVJetFanCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVJFNGControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVLSCControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVLUSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVMVFControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVTLSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVTSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\WSVWWFLControlDlg.cpp
# End Source File
# End Group
# Begin Group "Equipment Control"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\AirConControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\BlankDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\CameraCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\CameraExpresswayDetection.cpp
# End Source File
# Begin Source File

SOURCE=.\CameraExpresswaySurveillance.cpp
# End Source File
# Begin Source File

SOURCE=.\CameraKPESurveillance.cpp
# End Source File
# Begin Source File

SOURCE=.\CameraListDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\CVMSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\CVMSDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\CVMSLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\DnSESFanCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\DnSPdsDoorCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\DnSPressFanCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\DnSVehicleDoorCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\DrainageCPumpCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\DrainageCSumpCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\DrainageDWPump.cpp
# End Source File
# Begin Source File

SOURCE=.\DrainageDWSumpCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\DrainageMainPump.cpp
# End Source File
# Begin Source File

SOURCE=.\DrainageMainSump.cpp
# End Source File
# Begin Source File

SOURCE=.\EaOpeFilterDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\EAVMSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\EMASVMSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\EMASVMSDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\EMASVMSLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\EmasVmsStatus.cpp
# End Source File
# Begin Source File

SOURCE=.\EquipControlAllDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\EquipCtrlSubDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\EquipEditCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\EquipmentControlUtil.cpp
# End Source File
# Begin Source File

SOURCE=.\ITSEquipCtrl.cpp
# End Source File
# Begin Source File

SOURCE=.\LightBoostCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\LightBoostGroupDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\LightLineLightSwitchCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\LightNTunnelCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\LightPhotometerCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\LightSTunnelCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\LUSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\MonitorDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\MonitorList.cpp
# End Source File
# Begin Source File

SOURCE=.\PgsVMSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\PictogramSelectionDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\PMCSDialog.cpp
# End Source File
# Begin Source File

SOURCE=.\PowerDieselGeneratorCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\PowerMDBFeederCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\RVMSControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\RVMSDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\RVMSLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\StrategyControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\StrobeLightsDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TEDControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TEDDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TEDLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TEPControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TEPDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TEPLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TEPStatusDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TICControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TICStatusDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TIDControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TIDDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TIDLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TIPControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TIPDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TIPLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TIPStatusDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TMDControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TMDDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TMDLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TSDControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TSDDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TSDLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TSPControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TSPStatusDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TTDControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TTDDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TTDLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TTPControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TTPDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TTPLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\TTPStatusDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\VenJetFanCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\VenTunnelSectionCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\VenVisMeterCtlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\VMS1ControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\VMS2ControlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\VmsHandling.cpp
# End Source File
# End Group
# Begin Group "Common GUIs"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\ColorEditBox.cpp
# End Source File
# Begin Source File

SOURCE=.\ColorPopupMenu.cpp
# End Source File
# End Group
# Begin Group "EAVMS"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\ColorEditBoxPalette.cpp
# End Source File
# Begin Source File

SOURCE=.\CvmsStatusDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\EAVMSDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\EAVMSLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\EaVmsStatus.cpp
# End Source File
# Begin Source File

SOURCE=.\EquipIdParser.cpp
# End Source File
# Begin Source File

SOURCE=.\PgsVMSDefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\PgsVMSLibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\PictoUtil.cpp
# End Source File
# Begin Source File

SOURCE=.\RvmsStatusDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\VMS1DefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\VMS1LibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\VMS2DefaultDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\VMS2LibDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\VMSBitmap.cpp
# End Source File
# Begin Source File

SOURCE=.\VmsContainer.cpp
# End Source File
# Begin Source File

SOURCE=.\VmsPage.cpp
# End Source File
# Begin Source File

SOURCE=.\VMSShape.cpp
# End Source File
# Begin Source File

SOURCE=.\VmsTemplate.cpp
# End Source File
# Begin Source File

SOURCE=.\VmsTemplateLoader.cpp
# End Source File
# Begin Source File

SOURCE=.\VMSTextLine.cpp
# End Source File
# Begin Source File

SOURCE=.\VmsUtil.cpp
# End Source File
# Begin Source File

SOURCE=.\VmsViewerCtrl.cpp
# End Source File
# End Group
# Begin Group "UnitTest"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\EVMSTest.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# PROP Exclude_From_Build 1

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# PROP Exclude_From_Build 1

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\SimpleTest.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

# PROP Exclude_From_Build 1

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# PROP Exclude_From_Build 1

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# End Group
# Begin Group "Lib"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\src\b64\cdecode.c

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\src\b64\cencode.c

!IF  "$(CFG)" == "IW - Win32 Release"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# SUBTRACT CPP /YX /Yc /Yu

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# SUBTRACT CPP /YX /Yc /Yu

!ENDIF 

# End Source File
# End Group
# Begin Group "SGT"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\SGTACMCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTAVMSCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTBEACtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTCALCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTDDRCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTDORCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTDRTMCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTDSVCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTEDRCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTELDRCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTERBGCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTEVMSCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTFAFCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTFEDRCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTFOPCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTGENCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTIASCCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTITDRCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTJetFanCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTJFNGCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTLSCCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTLUSCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTMVFCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTRBIWCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTSTECtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTTLSCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTTSCtrlDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\SGTWWCPCtrlDlg.cpp
# End Source File
# End Group
# Begin Source File

SOURCE=.\src\GUI\CCMStatusBar.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\NoAttrListFilterDlg.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\NoRTStatusView.cpp

!IF  "$(CFG)" == "IW - Win32 Release"

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# ADD CPP /W4

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

!ENDIF 

# End Source File
# End Group
# Begin Group "Header Files"

# PROP Default_Filter "h;hpp;hxx;hm;inl"
# Begin Group "IDL Stub.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\stub\itransportIDL_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\itransportIDL_ea_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\itransportIDL_ea_s.h
# End Source File
# Begin Source File

SOURCE=.\stub\itransportIDL_s.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_emas2_data_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_emas2_data_s.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_emas_data_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_emas_data_s.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_ers_data_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_ers_data_s.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_glide_data_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_glide_data_s.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_iw_data_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_iw_data_s.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_iw_interface_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_iw_interface_s.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_je3_data_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_je3_data_s.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_kpe_data_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_kpe_data_s.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_st_data_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_st_data_s.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_umh_data_c.h
# End Source File
# Begin Source File

SOURCE=.\stub\oi_umh_data_s.h
# End Source File
# End Group
# Begin Group "ActionPlan.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\ActionPlanDelayDlg.h
# End Source File
# Begin Source File

SOURCE=.\ActionPlanDetailDlg.h
# End Source File
# Begin Source File

SOURCE=.\ActionPlanOIInterface.h
# End Source File
# Begin Source File

SOURCE=.\ActionPlanScheduleDetailDlg.h
# End Source File
# Begin Source File

SOURCE=.\ActionPlanScheduleDlg.h
# End Source File
# Begin Source File

SOURCE=.\ActionPlanSearchDlg.h
# End Source File
# Begin Source File

SOURCE=.\ActionPlanView.h
# End Source File
# End Group
# Begin Group "UMH.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\72HourWorkOrderView.h
# End Source File
# Begin Source File

SOURCE=.\UMHandling.h
# End Source File
# Begin Source File

SOURCE=.\UMHCallInDlg.h
# End Source File
# Begin Source File

SOURCE=.\UMHDuplicateAlarmDlg.h
# End Source File
# Begin Source File

SOURCE=.\UMHSelEA.h
# End Source File
# Begin Source File

SOURCE=.\UMHSeleGLIDESiteID.h
# End Source File
# Begin Source File

SOURCE=.\UMHSelEquipment.h
# End Source File
# Begin Source File

SOURCE=.\UMHSelFCT.h
# End Source File
# Begin Source File

SOURCE=.\UMHSelItpt.h
# End Source File
# Begin Source File

SOURCE=.\UMHSelJeye.h
# End Source File
# Begin Source File

SOURCE=.\UMHSelSGT.h
# End Source File
# Begin Source File

SOURCE=.\UMHSelWVI.h
# End Source File
# End Group
# Begin Group "EquipmentControl.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\AirConControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\CameraCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\CameraExpresswayDetection.h
# End Source File
# Begin Source File

SOURCE=.\CameraExpresswaySurveillance.h
# End Source File
# Begin Source File

SOURCE=.\CameraKPESurveillance.h
# End Source File
# Begin Source File

SOURCE=.\CameraListDlg.h
# End Source File
# Begin Source File

SOURCE=.\CVMSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\DnSESFanCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\DnSPdsDoorCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\DnSPressFanCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\DnSVehicleDoorCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\DrainageCPumpCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\DrainageCSumpCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\DrainageDWPump.h
# End Source File
# Begin Source File

SOURCE=.\DrainageDWSumpCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\DrainageMainPump.h
# End Source File
# Begin Source File

SOURCE=.\DrainageMainSump.h
# End Source File
# Begin Source File

SOURCE=.\EMASEquipCtrl.h
# End Source File
# Begin Source File

SOURCE=.\EMasOPEFilterDlg.h
# End Source File
# Begin Source File

SOURCE=.\EMASOPEStatuView.h
# End Source File
# Begin Source File

SOURCE=.\EMASVMSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\EMASVMSDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\EMASVMSLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\EmasVmsStatus.h
# End Source File
# Begin Source File

SOURCE=.\EquipControlAllDlg.h
# End Source File
# Begin Source File

SOURCE=.\EquipCtrlSubDlg.h
# End Source File
# Begin Source File

SOURCE=.\EquipEditCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\EquipmentStatusHis.h
# End Source File
# Begin Source File

SOURCE=.\ITSEquipCtrl.h
# End Source File
# Begin Source File

SOURCE=.\LightBoostCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\LightBoostGroupDlg.h
# End Source File
# Begin Source File

SOURCE=.\LightLineLightSwitchCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\LightNTunnelCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\LightPhotometerCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\LightSTunnelCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\LUSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\MonitorDlg.h
# End Source File
# Begin Source File

SOURCE=.\MonitorList.h
# End Source File
# Begin Source File

SOURCE=.\PMCSDialog.h
# End Source File
# Begin Source File

SOURCE=.\PowerDieselGeneratorCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\PowerMDBFeederCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\RVMSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\StrategyControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\StrobeLightsDlg.h
# End Source File
# Begin Source File

SOURCE=.\TEDControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\TEDDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\TEDLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\TEPControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\TEPDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\TEPLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\TEPStatusDlg.h
# End Source File
# Begin Source File

SOURCE=.\TICControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\TICStatusDlg.h
# End Source File
# Begin Source File

SOURCE=.\TIDControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\TIDDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\TIDLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\TIPControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\TIPDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\TIPLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\TIPStatusDlg.h
# End Source File
# Begin Source File

SOURCE=.\TMDControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\TMDDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\TMDLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\TSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\TSDControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\TSDDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\TSDLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\TSPControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\TSPStatusDlg.h
# End Source File
# Begin Source File

SOURCE=.\TTDControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\TTDDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\TTDLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\TTPControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\TTPDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\TTPLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\TTPStatusDlg.h
# End Source File
# Begin Source File

SOURCE=.\VenJetFanCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\VenTunnelSectionCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\VenVisMeterCtlDlg.h
# End Source File
# End Group
# Begin Group "Configuration.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\AvalancheDlg.h
# End Source File
# Begin Source File

SOURCE=.\LocDbHandler.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsEmasEptMap.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsEwayCfg.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsFaxTempl.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsFireareaPlanCfg.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRAccType.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRBreakdown.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRBreakdownType.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRDangerType.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRDir.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIREntrance.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRExit.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRIfmApStatus.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRLaneBlockage.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRLocCode.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRLocType.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRObstacleType.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIROpinion.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRPartnerType.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRRoadState.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRRoadworkType.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRSource.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRTowingType.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRTpClearance.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRTrafficState.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRType.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRVehCat.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRVeriState.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRVisibility.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRWeatherDetail.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIRWeatherEvent.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIWFunc.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIWProfile.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIWProfileFuncMap.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsIWUser.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsPictogram.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsPtzCameraLock.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsRecipient.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsRecipientGrp.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsRecipientGrpMap.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsRegion.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsSasiDetMap.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsVmsCate.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsZone.h
# End Source File
# Begin Source File

SOURCE=.\LocDbRsZoneCoverage.h
# End Source File
# Begin Source File

SOURCE=.\OIAvalancheFilterCfg.h
# End Source File
# Begin Source File

SOURCE=.\OIDataBackup.h
# End Source File
# Begin Source File

SOURCE=.\OIExtPartner.h
# End Source File
# Begin Source File

SOURCE=.\OIPictogramCfg.h
# End Source File
# Begin Source File

SOURCE=.\OIPtzCameraLock.h
# End Source File
# Begin Source File

SOURCE=.\OITtdThresholdCfg.h
# End Source File
# Begin Source File

SOURCE=.\OIUserProfileCfg.h
# End Source File
# Begin Source File

SOURCE=.\OIVmsDefaultCfg.h
# End Source File
# Begin Source File

SOURCE=.\OIVmsLibConfig.h
# End Source File
# Begin Source File

SOURCE=.\TtdThresholdDlg.h
# End Source File
# Begin Source File

SOURCE=.\VmsDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\VMSDialog.h
# End Source File
# Begin Source File

SOURCE=.\VmsLibCateDlg.h
# End Source File
# Begin Source File

SOURCE=.\VMSLibControlDialog.h
# End Source File
# Begin Source File

SOURCE=.\VmsLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\VmsLibImport.h
# End Source File
# End Group
# Begin Group "IR.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\Els1AccidentDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els1DiversionDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els1FireDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els1MiscellaneousDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els1ObstacleDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els1PlantFailureDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els1ReverseFlowDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els1RoadBlockDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els1Roadworks.h
# End Source File
# Begin Source File

SOURCE=.\Els1SlowTrafficDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els1UnattendedVehiclesDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els1VehBreakdownDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els1WeatherDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els2Dlg.h
# End Source File
# Begin Source File

SOURCE=.\Els3Dlg.h
# End Source File
# Begin Source File

SOURCE=.\Els4Dlg.h
# End Source File
# Begin Source File

SOURCE=.\ElsAllView.h
# End Source File
# Begin Source File

SOURCE=.\ElsArterialBaseDlg.h
# End Source File
# Begin Source File

SOURCE=.\ElsChildFrame.h
# End Source File
# Begin Source File

SOURCE=.\ElsExpressBaseDlg.h
# End Source File
# Begin Source File

SOURCE=.\ELSID2IRID.h
# End Source File
# Begin Source File

SOURCE=.\ElsListView.h
# End Source File
# Begin Source File

SOURCE=.\IRDataAccident.h
# End Source File
# Begin Source File

SOURCE=.\IRDataBase.h
# End Source File
# Begin Source File

SOURCE=.\IRHandling.h
# End Source File
# Begin Source File

SOURCE=.\IRHis.h
# End Source File
# Begin Source File

SOURCE=.\IRLabelCfg.h
# End Source File
# Begin Source File

SOURCE=.\IRListFilterDlg.h
# End Source File
# Begin Source File

SOURCE=.\PartnerDlg.h
# End Source File
# Begin Source File

SOURCE=.\TowInfoDlg.h
# End Source File
# End Group
# Begin Group "IW Corba.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\CorbaIW.h
# End Source File
# Begin Source File

SOURCE=.\CorbaIwClient.h
# End Source File
# Begin Source File

SOURCE=.\CorbaIwServer.h
# End Source File
# Begin Source File

SOURCE=.\CorbaIwServerImpl.h
# End Source File
# Begin Source File

SOURCE=.\PullView.h
# End Source File
# Begin Source File

SOURCE=.\PullView_PMCS.h
# End Source File
# Begin Source File

SOURCE=.\PullView_RT.h
# End Source File
# Begin Source File

SOURCE=.\PushView.h
# End Source File
# Begin Source File

SOURCE=.\PushView_PMCS.h
# End Source File
# Begin Source File

SOURCE=.\PushView_RT.h
# End Source File
# Begin Source File

SOURCE=.\PushViewBase.h
# End Source File
# Begin Source File

SOURCE=.\UseUntypedPull.h
# End Source File
# End Group
# Begin Group "FaxPrintSMS.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\FaxContactDlg.h
# End Source File
# Begin Source File

SOURCE=.\FaxEventEditDlg.h
# End Source File
# Begin Source File

SOURCE=.\FaxEventInfoDlg.h
# End Source File
# Begin Source File

SOURCE=.\FaxGroupContactDlg.h
# End Source File
# Begin Source File

SOURCE=.\FaxHTTPManager.h
# End Source File
# Begin Source File

SOURCE=.\FaxPdfWriter.h
# End Source File
# Begin Source File

SOURCE=.\FaxRecipient.h
# End Source File
# Begin Source File

SOURCE=.\FaxRecipientAddrBkDlg.h
# End Source File
# Begin Source File

SOURCE=.\FaxTemplateDoc.h
# End Source File
# Begin Source File

SOURCE=.\FaxTemplateForm.h
# End Source File
# Begin Source File

SOURCE=.\MessagingSvcDlg.h
# End Source File
# Begin Source File

SOURCE=.\PrntReport.h
# End Source File
# Begin Source File

SOURCE=.\PrntScreen.h
# End Source File
# End Group
# Begin Group "GLIDE.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\GlideActionListDlg.h
# End Source File
# Begin Source File

SOURCE=.\GlideAPSplitDlg.h
# End Source File
# Begin Source File

SOURCE=.\GlideBlank.h
# End Source File
# Begin Source File

SOURCE=.\GlideCurrentStatusDlg.h
# End Source File
# Begin Source File

SOURCE=.\GlideCycTimeDlg.h
# End Source File
# Begin Source File

SOURCE=.\GlideDlg.h
# End Source File
# Begin Source File

SOURCE=.\GlideHandling.h
# End Source File
# Begin Source File

SOURCE=.\GlideLinkPlanDlg.h
# End Source File
# Begin Source File

SOURCE=.\GlideMDPlanDlg.h
# End Source File
# Begin Source File

SOURCE=.\GlideOffsetPlanDlg.h
# End Source File
# Begin Source File

SOURCE=.\GlideOIInterface.h
# End Source File
# Begin Source File

SOURCE=.\GlideSplitPlanDlg.h
# End Source File
# Begin Source File

SOURCE=.\JunctionCtrlDlg.h
# End Source File
# End Group
# Begin Group "Main.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\BeaconDlg.h
# End Source File
# Begin Source File

SOURCE=.\BlankDlg.h
# End Source File
# Begin Source File

SOURCE=.\ChildFrm.h
# End Source File
# Begin Source File

SOURCE=.\FixedChildFrm.h
# End Source File
# Begin Source File

SOURCE=.\FrontPageDlg.h
# End Source File
# Begin Source File

SOURCE=.\GISWaitingPage.h
# End Source File
# Begin Source File

SOURCE=.\GlobeVar.h
# End Source File
# Begin Source File

SOURCE=.\IW.h
# End Source File
# Begin Source File

SOURCE=.\IWDoc.h
# End Source File
# Begin Source File

SOURCE=.\IWErrorLog.h
# End Source File
# Begin Source File

SOURCE=.\IWErrorMsgDlg.h
# End Source File
# Begin Source File

SOURCE=.\IWPwdPolicyDlg.h
# End Source File
# Begin Source File

SOURCE=.\IWView.h
# End Source File
# Begin Source File

SOURCE=.\MainFrm.h
# End Source File
# Begin Source File

SOURCE=.\StdAfx.h
# End Source File
# End Group
# Begin Group "ReadingAlarm.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\EnvironMeasureListDlg.h
# End Source File
# Begin Source File

SOURCE=.\ReadingAlarmHandling.h
# End Source File
# Begin Source File

SOURCE=.\ReadingAlarmHis.h
# End Source File
# Begin Source File

SOURCE=.\ReadingView.h
# End Source File
# End Group
# Begin Group "TrafficAlert.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\TrafficAlertCfgDlg.h
# End Source File
# Begin Source File

SOURCE=.\TrafficAlertHandling.h
# End Source File
# Begin Source File

SOURCE=.\TrafficAlertHis.h
# End Source File
# Begin Source File

SOURCE=.\TrafficAlertSnapshot.h
# End Source File
# Begin Source File

SOURCE=.\TrafficAlertView.h
# End Source File
# End Group
# Begin Group "Socket.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\ProtocolRx.h
# End Source File
# Begin Source File

SOURCE=.\Socket.h
# End Source File
# Begin Source File

SOURCE=.\SocketDx.h
# End Source File
# Begin Source File

SOURCE=.\SocketRx.h
# End Source File
# Begin Source File

SOURCE=.\SocketTx.h
# End Source File
# Begin Source File

SOURCE=.\SvrConnectedSock.h
# End Source File
# Begin Source File

SOURCE=.\SvrListenSock.h
# End Source File
# Begin Source File

SOURCE=.\UDPConSock.h
# End Source File
# End Group
# Begin Group "TechAlarm.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\TechAlarmCfgDlg.h
# End Source File
# Begin Source File

SOURCE=.\TechAlarmData.h
# End Source File
# Begin Source File

SOURCE=.\TechAlarmHis.h
# End Source File
# Begin Source File

SOURCE=.\TechAlarmShareData.h
# End Source File
# Begin Source File

SOURCE=.\TechAlarmView.h
# End Source File
# Begin Source File

SOURCE=.\TechnicalAlarmHandling.h
# End Source File
# End Group
# Begin Group "KPE.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\KpeOPEFilterDlg.h
# End Source File
# Begin Source File

SOURCE=.\KPEOPEStatuView.h
# End Source File
# Begin Source File

SOURCE=.\RecommendedAction.h
# End Source File
# End Group
# Begin Group "Misc.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\BDialog.h
# End Source File
# Begin Source File

SOURCE=.\CateEdit.h
# End Source File
# Begin Source File

SOURCE=.\CCMUMHData.h
# End Source File
# Begin Source File

SOURCE=.\ChangeUserPwdDlg.h
# End Source File
# Begin Source File

SOURCE=.\ChosePlanDialog.h
# End Source File
# Begin Source File

SOURCE=.\CntrItem.h
# End Source File
# Begin Source File

SOURCE=.\commondialog.h
# End Source File
# Begin Source File

SOURCE=.\ConfigFile.h
# End Source File
# Begin Source File

SOURCE=.\ConfirmModeSwitchDlg.h
# End Source File
# Begin Source File

SOURCE=.\ControllableDialog.h
# End Source File
# Begin Source File

SOURCE=.\Crypto.h
# End Source File
# Begin Source File

SOURCE=.\DIB.H
# End Source File
# Begin Source File

SOURCE=.\ForceUserLogout.h
# End Source File
# Begin Source File

SOURCE=.\FunctionControl.h
# End Source File
# Begin Source File

SOURCE=.\GdiplusHelperFunctions.h
# End Source File
# Begin Source File

SOURCE=.\GisProtocol.h
# End Source File
# Begin Source File

SOURCE=.\HistWorkOrderView.h
# End Source File
# Begin Source File

SOURCE=.\ImageArea.h
# End Source File
# Begin Source File

SOURCE=.\InPlaceCombo.h
# End Source File
# Begin Source File

SOURCE=.\IpFrame.h
# End Source File
# Begin Source File

SOURCE=.\KeystrokeEngine.h
# End Source File
# Begin Source File

SOURCE=.\Login.h
# End Source File
# Begin Source File

SOURCE=.\MappingBuffer.h
# End Source File
# Begin Source File

SOURCE=.\MiscHandling.h
# End Source File
# Begin Source File

SOURCE=.\ModeSwitchDialog.h
# End Source File
# Begin Source File

SOURCE=.\OprCmdHis.h
# End Source File
# Begin Source File

SOURCE=.\PasswordError.h
# End Source File
# Begin Source File

SOURCE=.\ProfileConfig.h
# End Source File
# Begin Source File

SOURCE=.\ProgressTimeToComplete.h
# End Source File
# Begin Source File

SOURCE=.\ProgressWnd.h
# End Source File
# Begin Source File

SOURCE=.\pugiconfig.hpp
# End Source File
# Begin Source File

SOURCE=.\pugixml.hpp
# End Source File
# Begin Source File

SOURCE=.\ReportCtrl.h
# End Source File
# Begin Source File

SOURCE=.\ReportUnSort.h
# End Source File
# Begin Source File

SOURCE=.\ResizableFormView.h
# End Source File
# Begin Source File

SOURCE=.\Resource.h

!IF  "$(CFG)" == "IW - Win32 Release"

# PROP Ignore_Default_Tool 1
# Begin Custom Build - Making help include file...
TargetName=IW
InputPath=.\Resource.h

"hlp\$(TargetName).hm" : $(SOURCE) "$(INTDIR)" "$(OUTDIR)"
	echo. >"hlp\$(TargetName).hm" 
	echo // Commands (ID_* and IDM_*) >>"hlp\$(TargetName).hm" 
	makehm ID_,HID_,0x10000 IDM_,HIDM_,0x10000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Prompts (IDP_*) >>"hlp\$(TargetName).hm" 
	makehm IDP_,HIDP_,0x30000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Resources (IDR_*) >>"hlp\$(TargetName).hm" 
	makehm IDR_,HIDR_,0x20000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Dialogs (IDD_*) >>"hlp\$(TargetName).hm" 
	makehm IDD_,HIDD_,0x20000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Frame Controls (IDW_*) >>"hlp\$(TargetName).hm" 
	makehm IDW_,HIDW_,0x50000 resource.h >>"hlp\$(TargetName).hm" 
	
# End Custom Build

!ELSEIF  "$(CFG)" == "IW - Win32 Debug"

# PROP Ignore_Default_Tool 1
# Begin Custom Build - Making help include file...
TargetName=IW_Debug
InputPath=.\Resource.h

"hlp\$(TargetName).hm" : $(SOURCE) "$(INTDIR)" "$(OUTDIR)"
	echo. >"hlp\$(TargetName).hm" 
	echo // Commands (ID_* and IDM_*) >>"hlp\$(TargetName).hm" 
	makehm ID_,HID_,0x10000 IDM_,HIDM_,0x10000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Prompts (IDP_*) >>"hlp\$(TargetName).hm" 
	makehm IDP_,HIDP_,0x30000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Resources (IDR_*) >>"hlp\$(TargetName).hm" 
	makehm IDR_,HIDR_,0x20000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Dialogs (IDD_*) >>"hlp\$(TargetName).hm" 
	makehm IDD_,HIDD_,0x20000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Frame Controls (IDW_*) >>"hlp\$(TargetName).hm" 
	makehm IDW_,HIDW_,0x50000 resource.h >>"hlp\$(TargetName).hm" 
	
# End Custom Build

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Release"

# PROP BASE Ignore_Default_Tool 1
# PROP Ignore_Default_Tool 1
# Begin Custom Build - Making help include file...
TargetName=IW_KPE
InputPath=.\Resource.h

"hlp\$(TargetName).hm" : $(SOURCE) "$(INTDIR)" "$(OUTDIR)"
	echo. >"hlp\$(TargetName).hm" 
	echo // Commands (ID_* and IDM_*) >>"hlp\$(TargetName).hm" 
	makehm ID_,HID_,0x10000 IDM_,HIDM_,0x10000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Prompts (IDP_*) >>"hlp\$(TargetName).hm" 
	makehm IDP_,HIDP_,0x30000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Resources (IDR_*) >>"hlp\$(TargetName).hm" 
	makehm IDR_,HIDR_,0x20000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Dialogs (IDD_*) >>"hlp\$(TargetName).hm" 
	makehm IDD_,HIDD_,0x20000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Frame Controls (IDW_*) >>"hlp\$(TargetName).hm" 
	makehm IDW_,HIDW_,0x50000 resource.h >>"hlp\$(TargetName).hm" 
	
# End Custom Build

!ELSEIF  "$(CFG)" == "IW - Win32 KPE Debug"

# PROP BASE Ignore_Default_Tool 1
# PROP Ignore_Default_Tool 1
# Begin Custom Build - Making help include file...
TargetName=IW_KPE_Debug
InputPath=.\Resource.h

"hlp\$(TargetName).hm" : $(SOURCE) "$(INTDIR)" "$(OUTDIR)"
	echo. >"hlp\$(TargetName).hm" 
	echo // Commands (ID_* and IDM_*) >>"hlp\$(TargetName).hm" 
	makehm ID_,HID_,0x10000 IDM_,HIDM_,0x10000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Prompts (IDP_*) >>"hlp\$(TargetName).hm" 
	makehm IDP_,HIDP_,0x30000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Resources (IDR_*) >>"hlp\$(TargetName).hm" 
	makehm IDR_,HIDR_,0x20000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Dialogs (IDD_*) >>"hlp\$(TargetName).hm" 
	makehm IDD_,HIDD_,0x20000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Frame Controls (IDW_*) >>"hlp\$(TargetName).hm" 
	makehm IDW_,HIDW_,0x50000 resource.h >>"hlp\$(TargetName).hm" 
	
# End Custom Build

!ELSEIF  "$(CFG)" == "IW - Win32 UnitTest"

# PROP BASE Ignore_Default_Tool 1
# PROP Ignore_Default_Tool 1
# Begin Custom Build - Making help include file...
TargetName=IW_Unit_Test
InputPath=.\Resource.h

"hlp\$(TargetName).hm" : $(SOURCE) "$(INTDIR)" "$(OUTDIR)"
	echo. >"hlp\$(TargetName).hm" 
	echo // Commands (ID_* and IDM_*) >>"hlp\$(TargetName).hm" 
	makehm ID_,HID_,0x10000 IDM_,HIDM_,0x10000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Prompts (IDP_*) >>"hlp\$(TargetName).hm" 
	makehm IDP_,HIDP_,0x30000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Resources (IDR_*) >>"hlp\$(TargetName).hm" 
	makehm IDR_,HIDR_,0x20000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Dialogs (IDD_*) >>"hlp\$(TargetName).hm" 
	makehm IDD_,HIDD_,0x20000 resource.h >>"hlp\$(TargetName).hm" 
	echo. >>"hlp\$(TargetName).hm" 
	echo // Frame Controls (IDW_*) >>"hlp\$(TargetName).hm" 
	makehm IDW_,HIDW_,0x50000 resource.h >>"hlp\$(TargetName).hm" 
	
# End Custom Build

!ENDIF 

# End Source File
# Begin Source File

SOURCE=.\ScatsAccess.h
# End Source File
# Begin Source File

SOURCE=.\SetTimeDlg.h
# End Source File
# Begin Source File

SOURCE=.\SrvrItem.h
# End Source File
# Begin Source File

SOURCE=.\StatusControl.h
# End Source File
# Begin Source File

SOURCE=.\StatusStatic.h
# End Source File
# Begin Source File

SOURCE=.\StringUtil.h
# End Source File
# Begin Source File

SOURCE=.\T3ConfirmDlg.h
# End Source File
# Begin Source File

SOURCE=.\T3InfoDlg.h
# End Source File
# Begin Source File

SOURCE=.\TaggedEquipmentDlg.h
# End Source File
# Begin Source File

SOURCE=.\TaggingDlg.h
# End Source File
# Begin Source File

SOURCE=.\ThreadSafeTime.h
# End Source File
# Begin Source File

SOURCE=.\thumbnailDlg.h
# End Source File
# Begin Source File

SOURCE=.\UnblockUserDlg.h
# End Source File
# Begin Source File

SOURCE=.\UserCheckDlg.h
# End Source File
# Begin Source File

SOURCE=.\UserConfig.h
# End Source File
# Begin Source File

SOURCE=.\UserProfileDlg.h
# End Source File
# Begin Source File

SOURCE=.\WindowEngine.h
# End Source File
# Begin Source File

SOURCE=.\WorkOrderDetailDlg.h
# End Source File
# Begin Source File

SOURCE=.\WorkOrderFilterDlg.h
# End Source File
# Begin Source File

SOURCE=.\WorkOrderView.h
# End Source File
# Begin Source File

SOURCE=.\XTabCtrl.h
# End Source File
# End Group
# Begin Group "FCT.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\STAirConControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STBeaconLightingControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STBVMSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STBVMSDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\STBVMSLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\STCameraControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STCBControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STFAFControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STGenControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STJetFanControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STJFNGControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STLUSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STNESControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STNLTControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STPreviewRBBI.h
# End Source File
# Begin Source File

SOURCE=.\STRBBIControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STSVMSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STSVMSDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\STSVMSLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\STTunnelLightingControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\UMHSelST.h
# End Source File
# End Group
# Begin Group "WVT.H"

# PROP Default_Filter "*.h"
# Begin Source File

SOURCE=.\AVMSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\AVMSDefault.h
# End Source File
# Begin Source File

SOURCE=.\AVMSLibraryDlg.h
# End Source File
# Begin Source File

SOURCE=.\ColorEditBoxPalette.h
# End Source File
# Begin Source File

SOURCE=.\ConfirmDlg.h
# End Source File
# Begin Source File

SOURCE=.\CongestionEndPtDlg.h
# End Source File
# Begin Source File

SOURCE=.\CSTVMSLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\CVMSDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\CVMSLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\CvmsStatusDlg.h
# End Source File
# Begin Source File

SOURCE=.\EaOpeFilterDlg.h
# End Source File
# Begin Source File

SOURCE=.\EAOPEStatuView.h
# End Source File
# Begin Source File

SOURCE=.\EAVMSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\EAVMSDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\EAVMSLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\EaVmsStatus.h
# End Source File
# Begin Source File

SOURCE=.\Els3BaseDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els3JunctionDlg.h
# End Source File
# Begin Source File

SOURCE=.\Els3MultiCongEndPtDlg.h
# End Source File
# Begin Source File

SOURCE=.\EquipIdParser.h
# End Source File
# Begin Source File

SOURCE=.\EVMSTest.h
# End Source File
# Begin Source File

SOURCE=.\FBServerSelDlg.h
# End Source File
# Begin Source File

SOURCE=.\MessageLogDlg.h
# End Source File
# Begin Source File

SOURCE=.\MessengerDlg.h
# End Source File
# Begin Source File

SOURCE=.\MessengerHandling.h
# End Source File
# Begin Source File

SOURCE=.\PgsVMSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\PgsVMSDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\PgsVMSLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\PictogramSelectionDlg.h
# End Source File
# Begin Source File

SOURCE=.\RBIWControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\RVMSDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\RVMSLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\RvmsStatusDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTAVMSLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\SimpleTest.h
# End Source File
# Begin Source File

SOURCE=.\STColorVMSCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\STColorVMSDefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\STColorVMSLibDlg.h
# End Source File
# Begin Source File

SOURCE=.\STEVMSCtl.h
# End Source File
# Begin Source File

SOURCE=.\STEVMSDefault.h
# End Source File
# Begin Source File

SOURCE=.\STEVMSLib.h
# End Source File
# Begin Source File

SOURCE=.\STPreviewRBIS.h
# End Source File
# Begin Source File

SOURCE=.\STPreviewRBIW.h
# End Source File
# Begin Source File

SOURCE=.\STTSDControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\Telnet.h
# End Source File
# Begin Source File

SOURCE=.\TestDlg.h
# End Source File
# Begin Source File

SOURCE=.\TestMain.h
# End Source File
# Begin Source File

SOURCE=.\TestMainWnd.h
# End Source File
# Begin Source File

SOURCE=.\TestWnd.h
# End Source File
# Begin Source File

SOURCE=.\VMS1ControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\VMS1DefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\VMS1LibDlg.h
# End Source File
# Begin Source File

SOURCE=.\VMS2ControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\VMS2DefaultDlg.h
# End Source File
# Begin Source File

SOURCE=.\VMS2DefaultDlg1.h
# End Source File
# Begin Source File

SOURCE=.\VmsHandling.h
# End Source File
# Begin Source File

SOURCE=.\VMSSaveSelection.h
# End Source File
# Begin Source File

SOURCE=.\VmsTemplateLoaderDB.h
# End Source File
# Begin Source File

SOURCE=.\WSVACMControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVBEAControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVCameraCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVDCTControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVDORControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVDRTMControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVDSVControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVELDRControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVERBGControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVFAFControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVFEDRControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVFOPControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVGENControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVIASCControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVITDRControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVJetFanCtlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVJFNGControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVLSCControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVLUSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVMVFControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVTLSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVTSControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WSVWWFLControlDlg.h
# End Source File
# Begin Source File

SOURCE=.\WVIConstant.h
# End Source File
# Begin Source File

SOURCE=.\ZoneManager.h
# End Source File
# End Group
# Begin Group "Common GUIs.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\ColorEditBox.h
# End Source File
# Begin Source File

SOURCE=.\ColorPopupMenu.h
# End Source File
# End Group
# Begin Group "EAVMS.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\PictoUtil.h
# End Source File
# Begin Source File

SOURCE=.\VMS2LibDlg.h
# End Source File
# Begin Source File

SOURCE=.\VMSBitmap.h
# End Source File
# Begin Source File

SOURCE=.\VmsContainer.h
# End Source File
# Begin Source File

SOURCE=.\VmsException.h
# End Source File
# Begin Source File

SOURCE=.\VmsPage.h
# End Source File
# Begin Source File

SOURCE=.\VMSShape.h
# End Source File
# Begin Source File

SOURCE=.\VmsTemplate.h
# End Source File
# Begin Source File

SOURCE=.\VmsTemplateLoader.h
# End Source File
# Begin Source File

SOURCE=.\VMSTextLine.h
# End Source File
# Begin Source File

SOURCE=.\VmsUtil.h
# End Source File
# Begin Source File

SOURCE=.\VmsViewerCtrl.h
# End Source File
# End Group
# Begin Group "SGT.H"

# PROP Default_Filter ""
# Begin Source File

SOURCE=.\SGTACMCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTAVMSCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTBEACtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTCALCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTDDRCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTDORCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTDRTMCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTDSVCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTEDRCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTELDRCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTERBGCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTEVMSCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTFAFCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTFEDRCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTFOPCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTGENCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTIASCCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTITDRCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTJetFanCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTJFNGCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTLSCCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTLUSCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTMVFCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTRBIWCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTSTECtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTTLSCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTTSCtrlDlg.h
# End Source File
# Begin Source File

SOURCE=.\SGTWWCPCtrlDlg.h
# End Source File
# End Group
# Begin Source File

SOURCE=.\src\GUI\CCMStatusBar.h
# End Source File
# Begin Source File

SOURCE=.\IRHISTListFilterDlg.h
# End Source File
# Begin Source File

SOURCE=.\NoAttrListFilterDlg.h
# End Source File
# Begin Source File

SOURCE=.\NoRTStatusView.h
# End Source File
# End Group
# Begin Group "Resource Files"

# PROP Default_Filter "ico;cur;bmp;dlg;rc2;rct;bin;rgs;gif;jpg;jpeg;jpe"
# Begin Source File

SOURCE=.\res\Alarm.ico
# End Source File
# Begin Source File

SOURCE=.\res\b.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bitmap1.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bitmap2.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bitmap3.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bitmap4.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bitmap5.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bitmap6.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bitmap_a.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bitmap_f.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bitmap_n.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bitmap_s.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bm_amber.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bm_blank.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bm_cmd_h.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bm_exit_.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bm_lane_.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bm_lf_gr.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bm_login.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bm_login_disable.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bm_red_c.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bm_rt_gr.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00001.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00002.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00003.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00004.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00005.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00006.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00007.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00008.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00009.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00010.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00011.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00012.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00013.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00014.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00015.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00016.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00017.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00018.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00019.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00020.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00021.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00022.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00023.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00024.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00025.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00026.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00027.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00028.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00029.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp_rt_s.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bt_down1.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bt_down_.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bt_timed.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bt_timef.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bt_timeu.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bt_up1.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bt_up_do.bmp
# End Source File
# Begin Source File

SOURCE=.\res\camera_r.bmp
# End Source File
# Begin Source File

SOURCE=.\res\CameraRep.bmp
# End Source File
# Begin Source File

SOURCE=.\res\clouds.bmp
# End Source File
# Begin Source File

SOURCE=.\res\Connect.ico
# End Source File
# Begin Source File

SOURCE=.\res\Disconnect.ico
# End Source File
# Begin Source File

SOURCE=.\res\ElsReport.bmp
# End Source File
# Begin Source File

SOURCE=.\res\ElsReport1.bmp
# End Source File
# Begin Source File

SOURCE=.\res\exit.bmp
# End Source File
# Begin Source File

SOURCE=.\res\Help.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00001.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00002.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00003.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00004.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00005.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00006.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00007.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00008.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00009.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00010.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00011.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00012.ico
# End Source File
# Begin Source File

SOURCE=.\res\ico00013.ico
# End Source File
# Begin Source File

SOURCE=.\res\icon1.ico
# End Source File
# Begin Source File

SOURCE=.\res\icon2.ico
# End Source File
# Begin Source File

SOURCE=.\res\icon3.ico
# End Source File
# Begin Source File

SOURCE=.\res\icon4.ico
# End Source File
# Begin Source File

SOURCE=.\res\icon5.ico
# End Source File
# Begin Source File

SOURCE=.\res\icon7.ico
# End Source File
# Begin Source File

SOURCE=.\res\id_color.ico
# End Source File
# Begin Source File

SOURCE=.\res\idr_faxt.ico
# End Source File
# Begin Source File

SOURCE=.\idr_ir_h.ico
# End Source File
# Begin Source File

SOURCE=.\idr_ir_h.ico
# End Source File
# Begin Source File

SOURCE=.\res\idr_ir_h.ico
# End Source File
# Begin Source File

SOURCE=.\res\idr_opes.ico
# End Source File
# Begin Source File

SOURCE=.\res\idr_read.ico
# End Source File
# Begin Source File

SOURCE=.\res\idr_tech.ico
# End Source File
# Begin Source File

SOURCE=.\res\idr_traf.ico
# End Source File
# Begin Source File

SOURCE=.\res\idr_work.ico
# End Source File
# Begin Source File

SOURCE=.\res\IToolbar.bmp
# End Source File
# Begin Source File

SOURCE=.\res\iTransport.bmp
# End Source File
# Begin Source File

SOURCE=.\res\IW.ico
# End Source File
# Begin Source File

SOURCE=.\res\IW.rc2
# End Source File
# Begin Source File

SOURCE=.\res\IwBg1.bmp
# End Source File
# Begin Source File

SOURCE=.\res\IWDoc.ico
# End Source File
# Begin Source File

SOURCE=.\res\left_arr.ico
# End Source File
# Begin Source File

SOURCE=.\res\litebulb.bmp
# End Source File
# Begin Source File

SOURCE=.\res\Longin.bmp
# End Source File
# Begin Source File

SOURCE=.\res\LTALogo.bmp
# End Source File
# Begin Source File

SOURCE=.\res\mainfram.bmp
# End Source File
# Begin Source File

SOURCE=.\mdi.ico
# End Source File
# Begin Source File

SOURCE=.\res\Msgbox03.ico
# End Source File
# Begin Source File

SOURCE=.\res\newiTransport.bmp
# End Source File
# Begin Source File

SOURCE=.\res\PartnersReport.bmp
# End Source File
# Begin Source File

SOURCE=.\res\ServerConnect.ico
# End Source File
# Begin Source File

SOURCE=.\res\ServerDisconnect.ico
# End Source File
# Begin Source File

SOURCE=.\res\SgMap.bmp
# End Source File
# Begin Source File

SOURCE=.\res\STEE.bmp
# End Source File
# Begin Source File

SOURCE=.\res\tagged2.ico
# End Source File
# Begin Source File

SOURCE=.\res\Toolbar.bmp
# End Source File
# Begin Source File

SOURCE=.\res\TowReport.bmp
# End Source File
# Begin Source File

SOURCE=.\res\Traffic.ico
# End Source File
# Begin Source File

SOURCE=.\res\up_arrow.ico
# End Source File
# End Group
# Begin Group "Help Files"

# PROP Default_Filter "cnt;rtf"
# Begin Source File

SOURCE=.\hlp\CurHelp.bmp
# End Source File
# Begin Source File

SOURCE=.\hlp\EditCopy.bmp
# End Source File
# Begin Source File

SOURCE=.\hlp\FilePrnt.bmp
# End Source File
# Begin Source File

SOURCE=.\hlp\HlpSBar.bmp
# End Source File
# End Group
# Begin Source File

SOURCE=.\res\alarm.wav
# End Source File
# Begin Source File

SOURCE=.\res\FireAlarm.wav
# End Source File
# Begin Source File

SOURCE=.\IW.reg
# End Source File
# Begin Source File

SOURCE=.\PrevMode.cfg
# End Source File
# Begin Source File

SOURCE=.\ReadMe.txt
# End Source File
# Begin Source File

SOURCE=.\res\ringin.wav
# End Source File
# Begin Source File

SOURCE=.\Setting.cfg
# End Source File
# Begin Source File

SOURCE=.\SettingFB.cfg
# End Source File
# End Target
# End Project
# Section IW : {72ADFD54-2C39-11D0-9903-00A0C91BC942}
# 	1:17:CG_IDS_DIDYOUKNOW:312
# 	1:22:CG_IDS_TIPOFTHEDAYMENU:308
# 	1:18:CG_IDS_TIPOFTHEDAY:294
# 	1:22:CG_IDS_TIPOFTHEDAYHELP:315
# 	1:19:CG_IDP_FILE_CORRUPT:314
# 	1:7:IDD_TIP:266
# 	1:13:IDB_LIGHTBULB:260
# 	1:18:CG_IDS_FILE_ABSENT:313
# 	2:17:CG_IDS_DIDYOUKNOW:CG_IDS_DIDYOUKNOW
# 	2:7:CTipDlg:CTipDlg
# 	2:22:CG_IDS_TIPOFTHEDAYMENU:CG_IDS_TIPOFTHEDAYMENU
# 	2:18:CG_IDS_TIPOFTHEDAY:CG_IDS_TIPOFTHEDAY
# 	2:12:CTIP_Written:OK
# 	2:22:CG_IDS_TIPOFTHEDAYHELP:CG_IDS_TIPOFTHEDAYHELP
# 	2:2:BH:
# 	2:19:CG_IDP_FILE_CORRUPT:CG_IDP_FILE_CORRUPT
# 	2:7:IDD_TIP:IDD_TIP
# 	2:8:TipDlg.h:TipDlg.h
# 	2:13:IDB_LIGHTBULB:IDB_LIGHTBULB
# 	2:18:CG_IDS_FILE_ABSENT:CG_IDS_FILE_ABSENT
# 	2:10:TipDlg.cpp:TipDlg.cpp
# End Section
