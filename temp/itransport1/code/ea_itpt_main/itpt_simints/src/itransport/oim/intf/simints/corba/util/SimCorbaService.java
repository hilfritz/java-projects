package itransport.oim.intf.simints.corba.util;

import itransport.utils.NamingService;
import itransport.utils.PropertiesUtil;
import itransport.utils.exception.IORServiceException;
import itransport.utils.exception.NamingServiceException;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;

import org.apache.commons.beanutils.MethodUtils;
import org.omg.PortableServer.Servant;

public class SimCorbaService extends NamingService {
    
    private String serverName = null;
    
    public SimCorbaService(String serverName) throws NamingServiceException, ClassNotFoundException {
        super(CorbaUtil.getOrbNaming(), "NameService");
        this.serverName = serverName;
    }
    
    @Override
    public void register() throws Exception {
        
        Servant servant = (Servant) Class.forName(
                PropertiesUtil.getApplicationProperty("servant." + serverName + ".class")).newInstance();
        this.m_root_poa.activate_object(servant);
        
        org.omg.CORBA.Object dist_servant = (org.omg.CORBA.Object) MethodUtils.invokeMethod(servant, "_this",
                new Object[] { CorbaUtil.getOrbNaming() });
        
        String contextName = PropertiesUtil.getApplicationProperty("servant." + serverName + ".contextName");
        if (contextName != null) {
            this.register(contextName, dist_servant);
        }
        
        String ior = PropertiesUtil.getApplicationProperty("servant." + serverName + ".ior");
        if (ior != null) {
            try {
                PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(ior)));
                writer.println(m_orb.object_to_string(dist_servant));
                writer.flush();
                writer.close();
            } catch (Exception ex) {
                throw new IORServiceException(ex);
            }
        }
    }
    
    @Override
    public void destroy() throws Exception {
        // TODO or useless ???
    }
}
