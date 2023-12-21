package itransport.oim.intf.umh;

import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextExt;

/**
 * <p>Title: UMH Interface - UCorbaUtils</p>
 * <p>Description: CORBA utility functions</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.2
 */

public final class UCorbaUtils {
	
	private static ULogger _log = ULogger.getLogger(UCorbaUtils.class);
	
    private UCorbaUtils() {
    }

//////////////////////Stacking-bind///////////////////////////////////
    /**
     * Bind the specified context name to the parent context
     * @param callerClassName Class name of the caller
     * @param parentContext Parent context for binding
     * @param parentContextName Parent context name for binding
     * @param contextName Context name to bind to the parent context
     * @return Name context after binding the specified context name to the parent context
     */
    // [20050516] TMY: modified bindContext() to accept additional parameter for the parent context name
    // [20050516] TMY: log resolving/binding process to file
    public static org.omg.CosNaming.NamingContext bindContext(
        String callerClassName,
        org.omg.CosNaming.NamingContext parentContext,
        String parentContextName,
        String contextName) {

        String contextInfo = "ContextName=" + parentContextName + contextName;
        NameComponent[] ns_name = {new NameComponent(contextName, "")};
        int count = 3; //we will try 3 times to bind or resolve a context
        while (count-- > 0) {
            _log.debug("", contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_EXISTCONTXT_START);
            try {
                org.omg.CORBA.Object obj = parentContext.resolve(ns_name);
                _log.debug("", contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_EXISTCONTXT_DONE);
                return org.omg.CosNaming.NamingContextHelper.narrow(obj);
            }
            catch (Exception e) { //don't care
                _log.warn(e.toString(), contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_EXISTCONTXT_FAIL,e);
            }

            //the context not exists, so we need to bind a new one
            _log.debug("", contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_NEWCONTXT_START);
            NamingContext newContext = null;
            try {
                newContext = parentContext.bind_new_context(ns_name);
                _log.debug("", contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_NEWCONTXT_DONE);
                return newContext;
            }
            catch (Exception e) {
                if (count > 0) {
                    _log.warn(e.toString(), contextInfo + " Retrying...", UConsts.ERRCODE_CORBAMGR_BIND_NEWCONTXT_FAIL,e);
                }
                else {
                    _log.warn(e.toString(), contextInfo, UConsts.ERRCODE_CORBAMGR_BIND_NEWCONTXT_FAIL,e);
                }
            }

            pause(10000);
        } //while
        //log("bindContext() failed, program exit. " + contextInfo);
        // System.exit(0);
        return null;
    }

    /**
     * Look up the object reference for the specified name context
     * @param rootNameContextExt Root name context for the object on the name server
     * @param name Full context name of the object to resolve
     * @return the object reference, or null if the object corresponding to the context name cannot be resolved
     * @throws Exception
     */
    public static org.omg.CORBA.Object resolveObjRef(NamingContextExt rootNameContextExt, String name) throws Exception {
        try {
            return rootNameContextExt.resolve_str(name);
        }
        catch (Exception ex) {
            throw ex;
        }
    }

    private static void pause(long duration) {
        try {
            Thread.currentThread();
			Thread.sleep(duration);
        }
        catch (InterruptedException ex) {
        }
    }
}