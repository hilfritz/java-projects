package itransport.library.corba;

import itransport.utils.StringUtil;
import itransport.utils.exception.NamingServiceException;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Policy;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NamingContextHelper;
import org.omg.CosNaming.NamingContextPackage.AlreadyBound;
import org.omg.PortableServer.LifespanPolicyValue;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * Abstract of Name Server
 * <p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET Singapore Technologies
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.0
 */

public abstract class NamingService implements RemoteService {
    
    private boolean isAvailable = false;
    protected ORB m_orb = null;
    protected String m_initial_reference = null;
    protected POA m_root_poa = null;
    protected NamingContextExt m_rootContext = null;
    private final static Logger log = Logger.getLogger(NamingService.class);
    protected final static String UNSUPPORTED_OPERATION = "Unsupported Operation";
    
    /**
     * construct a <code>NamingService</code> without any parameters
     * <p>
     * */
    /*
     * public NamingService() throws NamingServiceException{ this.m_initial_reference = "NameService"; this.m_orb =
     * ITTSUtil.initORB(); this.m_rootContext = this.getRootNamingContextExt(); this.m_root_poa = this.getRootPOA(); }
     */

    /**
     * construct a <code>NamingService</code> with the specified
     * <p>
     * orb.
     * 
     * @param _orb
     *            ORB
     * @param _initial_reference
     *            String
     * @exception NamingServiceException
     * */
    public NamingService(ORB _orb, String _initial_reference) throws NamingServiceException {
        this.m_orb = _orb;
        this.m_initial_reference = _initial_reference;
        this.startUp();
    }
    
    /**
     * start up service and initialize the root Context and root POA
     * 
     * @exception Exception
     * */
    @Override
    public void startUp() throws NamingServiceException {
        this.m_rootContext = this.getRootNamingContextExt();
        this.m_root_poa = this.getRootPOA();
    }
    
    /**
     * remote service is available or not
     * 
     * @return boolean
     * */
    @Override
    public synchronized boolean isUp() {
        return this.isAvailable;
    }
    
    /**
     * shutdown remote service
     * 
     * @exception Exception
     * */
    @Override
    public void shutdown() throws Exception {
        this.m_rootContext = null;
        this.destoryRootPOA();
        this.setStatus(false);
    }
    
    /**
     * destroy the service.
     * 
     * @exception Exception
     * */
    /*
     * public void destroy() throws Exception{ this.shutdown(); this.m_orb.shutdown(false); this.m_orb.destroy();
     * this.m_orb = null; }
     */

    /**
     * run the naming service
     * 
     * @exception Exception
     * */
    @Override
    public void run() throws Exception {
        m_root_poa.the_POAManager().activate();
        this.m_orb.run();
    }
    
    /**
     * set the naming server status
     * 
     * @param upOrNot
     *            boolean
     * */
    @Override
    public synchronized void setStatus(boolean upOrNot) {
        this.isAvailable = upOrNot;
    }
    
    /**
     * lookup object based on the name passed in. If any exception thrown the naming
     * <p>
     * service will be thought down already. we can use this method to judge whether
     * <p>
     * the naming service is up or not.
     * 
     * @param name
     *            String full name of the object reference inside the naming service
     * @return org.omg.CORBA.Object
     * @exception NamingServiceException
     * */
    @Override
    public org.omg.CORBA.Object lookup(String name) throws NamingServiceException {
        try {
            org.omg.CORBA.Object object = this.resolve(name);
            this.setStatus(true);
            return object;
        } catch (Exception ex) {
            this.setStatus(false);
            throw new NamingServiceException(ex);
        }
    }
    
    /**
     * resolve the corba object reference in the naming server
     * 
     * @param name
     *            String
     * @return org.omg.CORBA.Object
     * @exception Exception
     * */
    protected org.omg.CORBA.Object resolve(String name) throws Exception {
        log.info("[---->]Resolve Object Started : name = " + name);
        org.omg.CORBA.Object object = m_rootContext.resolve_str(name);
        log.info("Resolve Object End [<----]");
        return object;
    }
    
    /**
     * get root POA
     * 
     * @return POA
     * @exception NamingServiceException
     * */
    private POA getRootPOA() throws NamingServiceException {
        try {
            return POAHelper.narrow(m_orb.resolve_initial_references("RootPOA"));
        } catch (Exception ex) {
            log.debug("CORBA Error", ex);
            throw new NamingServiceException("getRootPOA Error", ex);
        }
    }
    
    /**
     * get root naming context
     * 
     * @return NamingContextExt
     * @exception NamingServiceException
     * */
    private NamingContextExt getRootNamingContextExt() throws NamingServiceException {
        try {
            org.omg.CORBA.Object obj = m_orb.resolve_initial_references(m_initial_reference);
            NamingContextExt ext = NamingContextExtHelper.narrow(obj);
            this.setStatus(true);
            return ext;
        } catch (Exception ex) {
            this.setStatus(false);
            log.debug("getRootNamingContextExt Error, m_initial_reference = " + m_initial_reference, ex);
            throw new NamingServiceException("getRootNamingContextExt Error", ex);
        }
    }
    
    /**
     * get NameComponent[] based on the string passed in
     * 
     * @param name
     *            String
     * @return NameComponent[]
     * @exception Exception
     * */
    protected NameComponent[] getNameComponent(String name) throws Exception {
        return m_rootContext.to_name(name);
    }
    
    /**
     * bind the full context name and the corba object using NamingConext
     * 
     * @param stringified
     *            String
     * @param servant
     *            org.omg.CORBA.Object
     * @exception Exception
     * */
    @Override
    public void register(String stringified, org.omg.CORBA.Object servant) throws Exception {
        String[] contextName = StringUtil.split(stringified, "/");
        NamingContext context = null;
        
        int count = 0;
        if (contextName != null)
            count = contextName.length;
        int latest = count - 1;
        
        if (latest == 0) {
            this.bindObject(m_rootContext, this.getNameComponent(contextName[0]), servant);
            return;
        }
        
        for (int i = 0; i < count; i++) {
            if (i == 0)
                context = this.bind_new_context(this.getNameComponent(contextName[i]));
            else if (i == latest)
                this.bindObject(context, this.getNameComponent(contextName[i]), servant);
            else
                context = this.bind_new_context(context, this.getNameComponent(contextName[i]));
        }
    }
    
    /**
     * bind object based on the context, name and object passed in
     * 
     * @param context
     *            NamingContext
     * @param name
     *            NameComponent[]
     * @param object
     *            org.omg.CORBA.Object
     * @exception Exception
     * */
    protected void bindObject(NamingContext context, NameComponent[] name, org.omg.CORBA.Object object)
            throws Exception {
        try {
            context.bind(name, object);
        } catch (Exception ex) {
            if (ex instanceof AlreadyBound) {
                // log.debug("AlreadyBound and rebind the object name = " + m_rootContext.to_string(name), ex);
                context.rebind(name, object);
                return;
            }
            throw new NamingServiceException(ex);
        }
    }
    
    /**
     * bind new context based on the context and name passed in
     * 
     * @param context
     *            NamingContext
     * @param name
     *            NameComponent[]
     * @return NamingContext
     * @exception Exception
     * */
    protected NamingContext bind_new_context(NamingContext context, NameComponent[] name) throws Exception {
        try {
            return context.bind_new_context(name);
        } catch (Exception ex) {
            if (ex instanceof AlreadyBound) {
                log.debug("AlreadyBound Warn : " + m_rootContext.to_string(name), ex);
                return this.getNamingContext(context, name);
            }
            
            throw new NamingServiceException(ex);
        }
    }
    
    /**
     * bind a new context using root NamingContext
     * 
     * @param name
     *            NameComponent[]
     * @return NamingContext
     * @exception Exception
     * */
    protected NamingContext bind_new_context(NameComponent[] name) throws Exception {
        try {
            return m_rootContext.bind_new_context(name);
        } catch (Exception ex) {
            if (ex instanceof AlreadyBound) {
                log.debug("AlreadyBound Warn : " + m_rootContext.to_string(name), ex);
                return this.getNamingContext(name);
            }
            throw new NamingServiceException(ex);
        }
    }
    
    /**
     * get naming context object based on the name component array object passed in
     * 
     * @param name
     *            NameComponent[]
     * @return NamingContext
     * @exception Exception
     * */
    protected NamingContext getNamingContext(NameComponent[] name) throws Exception {
        org.omg.CORBA.Object object = m_rootContext.resolve(name);
        return NamingContextExtHelper.narrow(object);
    }
    
    /**
     * get naming context object based on the name component array object and
     * <p>
     * naming context object passed in
     * 
     * @param context
     *            NamingContext
     * @param name
     *            NameComponent[]
     * @return NamingContext
     * @exception Exception
     * */
    protected NamingContext getNamingContext(NamingContext context, NameComponent[] name) throws Exception {
        org.omg.CORBA.Object object = context.resolve(name);
        return NamingContextHelper.narrow(object);
    }
    
    /**
     * rebind a NamingContext using root NamingContext and return the NamingContext
     * 
     * @param name
     *            NameComponent[]
     * @return NamingContext
     * @exception Exception
     * */
    protected NamingContext rebind_context(NameComponent[] name) throws Exception {
        try {
            NamingContext context = m_rootContext.new_context();
            m_rootContext.rebind_context(name, context);
            return context;
        } catch (Exception ex) {
            log.error("Rebind Error" + m_rootContext.to_string(name), ex);
            throw new NamingServiceException(ex);
        }
    }
    
    /**
     * destroy root poa
     * */
    protected void destoryRootPOA() {
        if (m_root_poa != null) {
            try {
                m_root_poa.the_POAManager()._release();
                m_root_poa = null;
            } catch (Exception ex) {
                m_root_poa = null;
            }
        }
    }
    
    /**
     * get policy array based on the lifespanpolicyvalue passed in
     * 
     * @param value
     *            LifespanPolicyValue
     * @return Policy[]
     * */
    protected Policy[] getPolicies(LifespanPolicyValue value) {
        try {
            Policy[] policies = { m_root_poa.create_lifespan_policy(value) };
            return policies;
        } catch (Exception ex) {
            log.debug("Create policies error, using default persistent policy!", ex);
            Policy[] policies = { m_root_poa.create_lifespan_policy(LifespanPolicyValue.PERSISTENT) };
            return policies;
        }
    }
    
    /**
     * get POA based on the _poa_name and lifespanpolicyvalue passed in
     * 
     * @param _poa_name
     *            String poa name
     * @param value
     *            LifespanPolicyValue
     * @return POA
     * @exception Exception
     * */
    protected POA getPOA(String _poa_name, LifespanPolicyValue value) throws Exception {
        POA _poa = m_root_poa.create_POA(_poa_name, m_root_poa.the_POAManager(), this.getPolicies(value));
        return _poa;
    }
}
