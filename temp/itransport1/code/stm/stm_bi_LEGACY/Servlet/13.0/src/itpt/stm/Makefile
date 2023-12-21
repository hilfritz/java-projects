ORACLE_HOME=/usr/oracle/bi
JAVAC=$(ORACLE_HOME)/jdk/bin/javac
CLASSPATH=$(ORACLE_HOME)/j2ee/home/default-web-app/WEB-INF/classes:$(ORACLE_HOME)/jdbc/lib/classes12.jar:$(ORACLE_HOME)/lib/servlet.jar:$(ORACLE_HOME)/j2ee/home/default-web-app/WEB-INF/lib/jxl.jar:$(ORACLE_HOME)/jdk/lib/tools.jar
.SUFFIXES: .java .class


sources = CheckFileDir.java \
	ChgPass.java \
	CopyBinaryFile.java \
	DboBean.java \
	DeleteFile.java \
	ExtGlide.java \
	ExtManual.java \
	GisusrBean.java \
	StatLogoff.java \
	StatLogon.java \
	NewUser.java \
	ResetPass.java \
	SMconstant.java \
	SqlDboBean.java \
	SqlGisDboBean.java \
	UserConfirmation.java
classes = $(sources:.java=.class)

all: $(classes)

clean:
	rm -f *.class

list:
	@echo $(classes)

.java.class:
	$(JAVAC) -classpath $(CLASSPATH) $*.java
	
