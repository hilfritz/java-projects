package itransport.oim.intf.umh;

/**
 * <p>Title: UMH Interface - ULocator</p>
 * <p>Description: Internal directory service for locating the ULogger class and the manager classes</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 6.0.1      20050819  TMY       Added buffer lock for synchronized access to eqpstatus send buffer
 * 6.1.1      20051209  TMY       Implement ULocator class using the singleton pattern
 */

public class ULocator {
    private ULogger _logger = null;

    public UBufferManager bufferManager = null;
    public USocketManager socketManager = null;
    public UCorbaManager corbaManager = null;
    public USecurityManager securityManager = null;
    public UPeriodicTaskManager periodicTaskManager = null;
    public UEventDrivenTaskManager eventDrivenTaskManager = null;
    public UStaticDataManager staticDataManager = null;
    public UFTPFileManager ftpFileManager = null;

    public UEventManager eventManager = null;

    public UFTPRequestListener ftpRequestListener = null; // only used for FTP request listener

    // [20050819] TMY: added buffer lock for synchronized access to eqpstatus send buffer
    public static final Object bufferLockOutEqpStatus = new Object();

    private static ULocator _locator = null;
    private static final Object _lockLocatorInstance = new Object();




    private ULocator() {
    }

    public static ULocator getInstance() {
        synchronized(_lockLocatorInstance) {
            if (_locator == null)
                _locator = new ULocator();
        }
        return _locator;
    }
}