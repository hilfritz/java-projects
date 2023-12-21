@echo off
PROMPT ADT-$P$G
@echo Generating war file......
cd\
cd %JSPADMIN_HOME%
del acadmin.war
jar -cf acadmin.war *
@echo DONE
@echo The %JSPADMIN_HOME%\acadmin.war is ready to deploy.....Enjoy :)