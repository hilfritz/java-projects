export PATH=/usr/java5_64/bin:$PATH
/usr/local/BES/bin/vbj -DVbroker.agent.enableLocator=false -DORBInitRef=NameService=corbaloc::192.168.30.10:21000/NameService -J-verbose:gc -Xms128m -Xmx1024m -XX:MaxPermSize=128m -classpath lib/commons-codec-1.3.jar:lib/jakarta-regexp-1.5.jar:UMHIntf.jar:. UMHIntf
