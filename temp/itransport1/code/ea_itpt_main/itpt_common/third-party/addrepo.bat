call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=vbcdev -Dpackaging=jar -Dversion=8.0 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker8.0/vbcdev.jar -DgeneratePom=true
call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=vbdev -Dpackaging=jar -Dversion=8.0 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker8.0/vbdev.jar -DgeneratePom=true
call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=vbjdev -Dpackaging=jar -Dversion=8.0 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker8.0/vbjdev.jar -DgeneratePom=true
call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=vbjorb -Dpackaging=jar -Dversion=8.0 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker8.0/vbjorb.jar -DgeneratePom=true
call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=vbsec -Dpackaging=jar -Dversion=8.0 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker8.0/vbsec.jar -DgeneratePom=true

call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=vbcdev -Dpackaging=jar -Dversion=5.2 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker5.2/vbcdev.jar -DgeneratePom=true
call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=vbdev -Dpackaging=jar -Dversion=5.2 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker5.2/vbdev.jar -DgeneratePom=true
call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=vbjdev -Dpackaging=jar -Dversion=5.2 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker5.2/vbjdev.jar -DgeneratePom=true
call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=vbjorb -Dpackaging=jar -Dversion=5.2 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker5.2/vbjorb.jar -DgeneratePom=true
call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=vbsec -Dpackaging=jar -Dversion=5.2 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker5.2/vbsec.jar -DgeneratePom=true
call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=lm -Dpackaging=jar -Dversion=5.2 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker5.2/lm-nolicense.jar -DgeneratePom=true
call mvn install:install-file -DgroupId=com.borland.visibroker -DartifactId=jce1_2_1 -Dpackaging=jar -Dversion=5.2 -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker5.2/jce1_2_1.jar -DgeneratePom=true

call mvn install:install-file -DgroupId=com.borland.jbuilder -DartifactId=jbcl -Dpackaging=jar -Dversion=X.X -Dfile=%ITPT_HOME%/itpt_common/third-party/jbcl.jar -DgeneratePom=true

call mvn install:install-file -DgroupId=com.oracle -DartifactId=ojdbc  -Dpackaging=jar -Dversion=14-10.2.0.3.0 -Dfile=%ITPT_HOME%/itpt_common/third-party/ojdbc14-10.2.0.3.0.jar -DgeneratePom=true
call mvn install:install-file -DgroupId=com.oracle -DartifactId=ojdbc  -Dpackaging=jar -Dversion=6-11.2.0.3.0 -Dfile=%ITPT_HOME%/itpt_common/third-party/ojdbc6-11.2.0.3.0.jar -DgeneratePom=true

call mvn install:install-file -DgroupId=com.esri -DartifactId=jsde_sdk  -Dpackaging=jar -Dversion=8.3 -Dfile=%ITPT_HOME%/itpt_common/third-party/jsde83_sdk.jar -DgeneratePom=true

call mvn install:install-file -DgroupId=org.codehaus.mojo -DartifactId=visibroker-maven-plugin  -Dpackaging=jar -Dversion=1.0-alpha-1-STERIA -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker-maven-plugin-1.0-alpha-1-STERIA.jar -DgeneratePom=false
call mvn install:install-file -DgroupId=org.codehaus.mojo -DartifactId=visibroker-maven-plugin  -Dpackaging=pom -Dversion=1.0-alpha-1-STERIA -Dfile=%ITPT_HOME%/itpt_common/third-party/visibroker-maven-plugin-1.0-alpha-1-STERIA.pom

call mvn install:install-file -DgroupId=log4j -DartifactId=log4j-rolling-appender -Dpackaging=jar -Dversion=20110725-1953-1.2.15 -Dfile=%ITPT_HOME%/itpt_common/third-party/log4j-rolling-appender-20110725-1953-1.2.15.jar -DgeneratePom=true

call mvn install:install-file -DgroupId=au.gov.nsw.rta -DartifactId=Glide-SCATS -Dpackaging=jar -Dversion=1.0 -Dfile=%ITPT_HOME%/itpt_common/third-party/Glide/SCATS.jar -DgeneratePom=true

call mvn install:install-file -DgroupId=com.jcraft.jsch -DartifactId=jsch -Dpackaging=jar -Dversion=0.1.50 -Dfile=%ITPT_HOME%/itpt_common/third-party/jsch-0.1.50.jar -DgeneratePom=true
