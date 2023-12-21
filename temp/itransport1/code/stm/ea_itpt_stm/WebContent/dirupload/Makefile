ORACLE_HOME=/usr/oracle/bi

JAVAC=$(ORACLE_HOME)/jdk/bin/javac

CLASSPATH=$(ORACLE_HOME)/j2ee/home/default-web-app/WEB-INF/classes:$(ORACLE_HOME)/jdbc/lib/classes12.jar:$(ORACLE_HOME)/lib/servlet.jar:$(ORACLE_HOME)/j2ee/home/default-web-app/WEB-INF/lib/jxl.jar:$(ORACLE_HOME)/jdk/lib/tools.jar:$(ORACLE_HOME)/j2ee/home/default-web-app/itransport
.SUFFIXES: .java .class

#SOURCEPATH=$(ORACLE_HOME)/j2ee/home/default-web-app/WEB-INF/classes/itransport/stm:$(ORACLE_HOME)/j2ee/home/default-web-app/itransport/dirupload

sources = DirFileFilter.java\
	FileChooser.java\
	ListTableModel.java\
	UpLoadProcess.java \
	Servlet1.java


classes = $(sources:.java=.class)

all: $(classes)

clean:
	rm -f *.class

list:
	@echo $(classes)

.java.class:
	$(JAVAC) -classpath $(CLASSPATH) $<
	
