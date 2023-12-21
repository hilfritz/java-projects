@ECHO OFF

REM :: Use PING time-outs to create the delay
PING 127.0.0.1 -n %1 -w 1000 >NUL

