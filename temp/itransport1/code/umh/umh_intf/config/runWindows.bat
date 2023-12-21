C:\Borland\VisiBroker\bin\vbj -Dborland.enterprise.licenseDir=C:\Borland\VisiBroker\license\ -Dvbroker.se.iiop_tp.scm.iiop_tp.listener.port=21000 -DORBInitRef=NameService=corbaloc:iiop:127.0.0.1:21000/NameService com.inprise.vbroker.naming.ExtFactory

C:\Borland\VisiBroker\bin\vbj -Dvbroker.agent.enableLocator=false -Dvbroker.se.iiop_tp.host=127.0.0.1 -DORBDefaultInitRef=corbaloc::127.0.0.1:21000 Server

C:\Borland\VisiBroker\bin\vbj -DVbroker.agent.enableLocator=false -DORBInitRef=NameService=corbaloc::127.0.0.1:21000/NameService -J-verbose:gc -Xms128m -Xmx1024m -XX:MaxPermSize=128m UMHIntf