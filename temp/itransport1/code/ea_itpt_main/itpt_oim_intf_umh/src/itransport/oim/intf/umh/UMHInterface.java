package itransport.oim.intf.umh;

import java.util.HashMap;
import java.util.Map;

import winstone.Launcher;
import winstone.WinstoneResponse;

/**
 * <p>Title: UMH Interface - UMHInterfaceMain</p>
 * <p>Description: Handle startup of UMH Interface and initialisation of the logging facilities, internal directory service and manager classes</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 5.2        20050421  TMY       Added logging of exception stack trace
 * 5.4        20050504  TMY       Log failure to successfully execute UEventManager.startUMHIntf()
 * 5.5        20050511  TMY       Add logging for starting of security manager, buffer manager, socket manager & event manager
 * 5.5        20050511  TMY       Modify logging sequence for starting & intialisation of UMHIntf (start before initialisation)
 * 5.5        20050511  TMY       Invoke startManager() for buffer manager, event manager, security manager, & socket manager
 * 6.1.1      20051209  TMY       Use singleton instance of ULocator
 */

public class UMHInterface {
    private static String _propFilename = "";

    private static UConfigs _configs = null;
    private static ULogger _logger = null;

    private static ULocator _locator = null;

    private static UBufferManager _bufferManager = null;
    private static UCorbaManager _corbaManager = null;
    private static UEventDrivenTaskManager _eventDrivenTaskManager = null;
    private static UEventManager _eventManager = null;
    private static UPeriodicTaskManager _periodicTaskManager = null;
    private static USecurityManager _securityManager = null;
    private static USocketManager _socketManager = null;
    private static UStaticDataManager _staticDataManager = null;
    private static UFTPFileManager _ftpFileManager = null;

    private static Launcher _httpListeningManager = null;
    
    private UMHInterface() {
    }

    private static void getNames() {
        // get package & class name for UMHInterfaceMain for logging purposes
        UMHInterface umhInterfaceMain = new UMHInterface();
    }

    /**
     * @param args the command line arguments
     * @param args[0] - full path for property file
     */
    // [20051209] TMY: use singleton instance of ULocator
    public static void main(String[] args) {
        // Get class & package names for logging purposes
        getNames();

        try {
            _locator = ULocator.getInstance();

            // Check main class arguments
            if (args.length != 1) {
                String allArgs = "";
                if (args.length > 0) {
                    for (int i = 0; i < args.length; i++)
                        allArgs = allArgs + args[i];
                }
                System.err.println("Error, wrong arguments!!!");
                System.exit(UConsts.RES_FAILURE);
            }

            // Get property file name
            _propFilename = args[0];

            // [20050511] TMY: modified logging sequence for starting & initialisation of UMHIntf (start before initialisation)
            _configs = new UConfigs();
            _configs.init(_propFilename);
            UCodeMapper.init();
            _logger = ULogger.getLogger(UMHInterface.class);
            _logger.info("", "", UConsts.ERRCODE_UMHINTFMAIN_RUN_START);
            _logger.info("", "", UConsts.ERRCODE_UMHINTFMAIN_INIT_START);

            
            
            // Create managers
            _securityManager = new USecurityManager(_locator);
            _securityManager.startManager();

            UDBConnectionManager.initInstance();

            _bufferManager = new UBufferManager(_locator);
            _bufferManager.startManager();

            _corbaManager = new UCorbaManager(_locator);
            _corbaManager.startManager(true);

            _eventDrivenTaskManager = new UEventDrivenTaskManager(_locator);
            _eventDrivenTaskManager.startManager();

            _eventManager = new UEventManager(_locator);
            _eventManager.startManager();

            _periodicTaskManager = new UPeriodicTaskManager(_locator);
            _periodicTaskManager.startManager();

            _socketManager = new USocketManager(_locator);
            _socketManager.startManager();

            _staticDataManager = new UStaticDataManager(_locator);

            _ftpFileManager = new UFTPFileManager(_locator);

            // Register managers with locator
            _locator.bufferManager = _bufferManager;
            _locator.corbaManager = _corbaManager;
            _locator.eventDrivenTaskManager = _eventDrivenTaskManager;
            _locator.eventManager = _eventManager;
            _locator.periodicTaskManager = _periodicTaskManager;
            _locator.securityManager = _securityManager;
            _locator.socketManager = _socketManager;
            _locator.staticDataManager = _staticDataManager;
            _locator.ftpFileManager = _ftpFileManager;
            
            // Start Winstone Http Server
            _logger.info("","Starting Winstone HTTP server on port "+ UConfigs.getWinstone_HttpListeningPort(),0);
			Map<String,String> winstoneargs = new HashMap<String,String>();
			winstoneargs.put("webroot",  UConfigs.getWinstone_Webroot());
			winstoneargs.put("ajp13Port", "-1");
			winstoneargs.put("debug", "9");
			winstoneargs.put("httpPort", UConfigs.getWinstone_HttpListeningPort());
			Launcher.initLogger(winstoneargs);
		
			_httpListeningManager = new Launcher(winstoneargs); // spawns threads, so your application doesn't block
			_logger.info("","Winstone HTTP server started",0);
            
            _logger.info("", "", UConsts.ERRCODE_UMHINTFMAIN_INIT_DONE);
            
        }
        catch (Exception ex) {
            // initialisation failed
            if (_logger != null) {
                _logger.error(ex.toString(), "", UConsts.ERRCODE_UMHINTFMAIN_INIT_FAIL);
                // [20050511] TMY: log failure to start UMHIntf
                _logger.error(ex.toString(), "", UConsts.ERRCODE_UMHINTFMAIN_RUN_FAIL);

                // [20050421] TMY: log exception stack trace to file
                _logger.exception(ex);

            } else {
                ex.printStackTrace();
            }
             System.exit(UConsts.RES_FAILURE);
        }

        try {
            // [20060129] TMY: startup application from ULinkManager
            ULinkManager.getInstance().startApplication();
            _logger.info("", "", UConsts.ERRCODE_UMHINTFMAIN_RUN_DONE);
        }
        catch (Exception ex) {
            _logger.error(ex.toString(), "", UConsts.ERRCODE_UMHINTFMAIN_RUN_FAIL);

            // [20050421] TMY: log exception stack trace to file
            _logger.exception(ex);

            System.exit(UConsts.RES_FAILURE);
        }
    }
}