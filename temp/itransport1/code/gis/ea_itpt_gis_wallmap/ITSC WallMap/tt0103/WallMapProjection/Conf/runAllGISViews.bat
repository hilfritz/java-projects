REM title GIS Wall Map Projection

ECHO Clear ArcMap Application......
@ECHO OFF
taskkill /F /IM ArcMap.exe /IM ArcROT.exe
CAll SLEEP 2

Copy "C:\tt0103\WallMapProjection\Lib\Normal.mxt" "C:\Documents and Settings\IW9 Administrator\Application Data\ESRI\ArcMap\Templates"
Copy "C:\tt0103\WallMapProjection\Lib\Normal.mxt" "C:\Documents and Settings\IW9 Operator\Application Data\ESRI\ArcMap\Templates"
REM ECHO Start WallMapProjection View1 Application......
@ECHO OFF
Start /MIN run1
CAll SLEEP 30
REM ECHO Start WallMapProjection View2 Application......
@ECHO OFF
Start /MIN run2
Exit
