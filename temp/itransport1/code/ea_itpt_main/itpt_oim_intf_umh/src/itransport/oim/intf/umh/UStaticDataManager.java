package itransport.oim.intf.umh;

import org.omg.CORBA.SystemException;

/**
 * <p>Title: UMH Interface - UStaticDataManager</p>
 * <p>Description: Handle scheduled and ad-hoc mapping of data to/from the database tables</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050301  TMY       Added mapping of GLIDE tech alarm data from UMH to ITPT
 * 5.2        20050426  TMY       Log exception stack trace to file
 * 5.4        20050507  TMY       Removed handling of ClassNotFoundException in ITPT_UMH_mapStaticData(), UMH_ITPT_mapStaticData() & UMH_ITPT_mapGLAlarmStaticData(), as it is no longer thrown by UDBConnector
 * 5.4        20050507  TMY       Perform rollback from StaticDataManager when SQLException occur when mapping static data to UMH
 * 5.4        20050507  TMY       Added methods UMH_ITPTFB_mapStaticData() & UMH_ITPTFB_mapGLAlarmStaticData() for performing mapping static data & GLIDE tech alarm description to itpt fallback db
 * 5.5        20050511  TMY       Throw exception to caller when exception is encountered in startManager() & stopManager()
 * 6.1.1      20051209  TMY       Use new implementation of UDBMapper that support connection pooling
 * 6.3.1      20060129  TMY       use common handler for all exceptions within run()
 */

public class UStaticDataManager {
    private static ULogger _log = ULogger.getLogger(UStaticDataManager.class);
    private static ULocator _locator = null;
    private static UTimer_StaticData _timer = null;

    public static final int TIMERTASKTYPE_READ_STG_TABLES  = 1; // reading from tables on staging server
    public static final int TIMERTASKTYPE_WRITE_STG_TABLES = 2; // writing to tables on staging server

    // Index of the schedule specifications in the specifications array
    public static final int SPECS_IDX_READ_ONESHOT = 0;
    public static final int SPECS_IDX_READ_REPS    = 1;
    public static final int SPECS_IDX_WRITE_REPS   = 2;

    public UStaticDataManager(ULocator locator) {
        _locator = locator;
        _timer = new UTimer_StaticData(_locator);
//        _dbMapper_Old = new UDBMapper_Old(_locator);
    }

    // [20050511] TMY: throw exception to caller when exception is encountered
    public void startManager() throws Exception {
        _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_START_START);
        try {
            int i = 0;
            UTimerSchSpecs[] specs = new UTimerSchSpecs[3];

            i = SPECS_IDX_READ_ONESHOT;
            specs[i] = new UTimerSchSpecs();
            specs[i].delay = UConfigs.getStaticDataReadSchDelay();
            specs[i].taskType = TIMERTASKTYPE_READ_STG_TABLES;

            i = SPECS_IDX_READ_REPS;
            specs[i] = new UTimerSchSpecs();
            specs[i].dayOfWeek = UConfigs.getStaticDataReadSchDayOfWk();
            specs[i].hourOfDay = UConfigs.getStaticDataReadSchHrOfDay();
            specs[i].min = UConfigs.getStaticDataReadSchMin();
            specs[i].sec = UConfigs.getStaticDataReadSchSec();
            specs[i].period = UConfigs.getStaticDataReadSchPeriod();
            specs[i].taskType = TIMERTASKTYPE_READ_STG_TABLES;

            i = SPECS_IDX_WRITE_REPS;
            specs[i] = new UTimerSchSpecs();
            specs[i].dayOfWeek = UConfigs.getStaticDataWriteSchDayOfWk();
            specs[i].hourOfDay = UConfigs.getStaticDataWriteSchHrOfDay();
            specs[i].min = UConfigs.getStaticDataWriteSchMin();
            specs[i].sec = UConfigs.getStaticDataWriteSchSec();
            specs[i].period = UConfigs.getStaticDataWriteSchPeriod();
            specs[i].taskType = TIMERTASKTYPE_WRITE_STG_TABLES;

            startTimer(specs);
            _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_START_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_STATICDATAMGR_START_FAIL);

            // [20050426] TMY: log exception stack trace
            //_log.exception(ex);

            throw ex;
        }

        // start ITPT to UMH data mapping
//        ITPT_UMH_mapStaticData();
        mapStaticData_ITPT2UMH();
    }

    // [20050511] TMY: throw exception to caller when exception is encountered
    public void stopManager() throws Exception {
        _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_STOP_START);
        try {
            stopTimer();
            _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_STATICDATAMGR_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            //_log.exception(ex);

            throw ex;
        }
    }

    private UTimer_StaticData getTimer() {
        if (_timer == null)
            _timer = new UTimer_StaticData(_locator);
        return _timer;
    }

    private void startTimer(UTimerSchSpecs[] specs) {
        getTimer().startTimer(specs);
    }

    private void stopTimer() {
        if (_timer != null)
            _timer.stopTimer();
    }

/*
    public void UMH_ITPT_mapStaticData() {
        // Map static data from UMH tables to ITPT tables
        _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUI_START);
        if (_dbMapper_Old.mapStaticDataToITPT())
            _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUI_DONE);
        else
            _log.error( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUI_FAIL);
    }

    // [20050507] TMY: added method for performing mapping static data to itpt fallback db
    public void UMH_ITPTFB_mapStaticData() {
        // Map static data from UMH tables to ITPT tables
        _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUIFB_START);
        if (_dbMapper_Old.mapStaticDataToITPTFB())
            _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUIFB_DONE);
        else
            _log.error( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUIFB_FAIL);
    }

    public void ITPT_UMH_mapStaticData() {
        _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPIU_START);
        try {
            // Map static data from ITPT tables to UMH tables
            _dbMapper_Old.mapStaticDataToUMH();
            _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPIU_DONE);
        }
        catch (SQLException ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_STATICDATAMGR_MAPIU_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            // [20050507] TMY: perform rollback from StaticDataManager if SQLException occur when mapping static data
            _dbMapper_Old.rollbackStg();
        }
    }

    public void UMH_ITPT_mapGLAlarmStaticData() {
        _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUI_GLALARM_START);
        if (_dbMapper_Old.mapGLTechAlarmDesc())
            _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUI_GLALARM_DONE);
        else
            _log.error( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUI_GLALARM_FAIL);
    }

    // [20050507] TMY: added method for performing mapping GLIDE tech alarm to itpt fallback db
    public void UMH_ITPTFB_mapGLAlarmStaticData() {
        _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUIFB_GLALARM_START);
        if (_dbMapper_Old.mapGLTechAlarmDescFB())
            _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUIFB_GLALARM_DONE);
        else
            _log.error( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUIFB_GLALARM_FAIL);
    }
*/

    public void mapStaticData_UMH2ITPT() {
        _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUI_START);
        if (UDBMapper.getInstance().mapStaticDataToITPT())
            _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUI_DONE);
        else
            _log.warn( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPUI_FAIL);
    }

    public void mapStaticData_ITPT2UMH() {
        _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPIU_START);
        if (UDBMapper.getInstance().mapStaticDataToUMH())
            _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPIU_DONE);
        else
            _log.warn( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPIU_FAIL);
    }

    public void mapStaticData_GLTechAlarmDesc() {
        _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPGLALARMDESC_START);
        if (UDBMapper.getInstance().mapGLTechAlarmDesc())
            _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPGLALARMDESC_DONE);
        else
            _log.warn( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPGLALARMDESC_FAIL);
    }

//    @Deprecated
//    public void mapStaticData_OPE2FB() {
//        _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPOPEFB_START);
//        if (UDBMapper.getInstance().mapOPEToFB())
//            _log.info( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPOPEFB_DONE);
//        else
//            _log.warn( "", "", UConsts.ERRCODE_STATICDATAMGR_MAPOPEFB_FAIL);
//    }
}


class UTimer_StaticData extends java.util.Timer {
	   private static ULogger _log = ULogger.getLogger(UTimer_StaticData.class);
	       private ULocator _locator = null;

    private UTimerTask_StaticData _timerTaskReadDataOneShot = null;
    private UTimerTask_StaticData _timerTaskReadDataReps = null;
    private UTimerTask_StaticData _timerTaskWriteDataReps = null;

    private UTimerSchSpecs[] _specs = null;

    public UTimer_StaticData(ULocator locator) {
        super(true);
        _locator = locator;
    }

    public void startTimer(UTimerSchSpecs[] specs) {
        _log.debug( "", "", UConsts.ERRCODE_STATICDATAMGR_TIMER_START_START);
        try {
            int i = 0;
            java.util.Date firstSchDate = null;
            if ( (specs != null) && (specs.length == 3)) {
                // Add a one-time timer task for mapping static data from UMH to ITPT after a specified delay following UMHIntf startup
                i = UStaticDataManager.SPECS_IDX_READ_ONESHOT;
                _timerTaskReadDataOneShot = new UTimerTask_StaticData(_locator, specs[i].taskType);
                super.schedule(_timerTaskReadDataOneShot, specs[i].delay);

                // Add a timer task for periodically mapping static data from UMH to ITPT
                i = UStaticDataManager.SPECS_IDX_READ_REPS;
                _timerTaskReadDataReps = new UTimerTask_StaticData(_locator, specs[i].taskType);
                firstSchDate = UTimers.getNextScheduledDate(specs[i].dayOfWeek, specs[i].hourOfDay,
                    specs[i].min, specs[i].sec, specs[i].msec, specs[i].period);
                super.scheduleAtFixedRate(_timerTaskReadDataReps, firstSchDate, specs[i].period);

                // Add a timer task for periodically mapping static data from ITPT to UMH
                i = UStaticDataManager.SPECS_IDX_WRITE_REPS;
                _timerTaskWriteDataReps = new UTimerTask_StaticData(_locator, specs[i].taskType);
                firstSchDate = UTimers.getNextScheduledDate(specs[i].dayOfWeek, specs[i].hourOfDay,
                    specs[i].min, specs[i].sec, specs[i].msec, specs[i].period);
                super.scheduleAtFixedRate(_timerTaskWriteDataReps, firstSchDate, specs[i].period);
            }
            _log.debug( "", "", UConsts.ERRCODE_STATICDATAMGR_TIMER_START_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_STATICDATAMGR_TIMER_START_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);
        }
    }

    public void stopTimer() {
        _log.debug( "", "", UConsts.ERRCODE_STATICDATAMGR_TIMER_STOP_START);
        try {
            // Prevent timer tasks from being triggered again
            if (_timerTaskReadDataOneShot != null) {
                _timerTaskReadDataOneShot.cancel();
                _timerTaskReadDataOneShot = null;
            }
            if (_timerTaskReadDataReps != null) {
                _timerTaskReadDataReps.cancel();
                _timerTaskReadDataReps = null;
            }
            if (_timerTaskWriteDataReps != null) {
                _timerTaskWriteDataReps.cancel();
                _timerTaskWriteDataReps = null;
            }
            _log.debug( "", "", UConsts.ERRCODE_STATICDATAMGR_TIMER_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_STATICDATAMGR_TIMER_STOP_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);
        }
    }
}


class UTimerTask_StaticData extends java.util.TimerTask {
    private String _clName = "";
    private String _pkgName = "";
    private ULocator _locator = null;
    private int _taskType = 0;
	   private static ULogger _log = ULogger.getLogger(UTimerTask_StaticData.class);

    public UTimerTask_StaticData(ULocator locator, int taskType) {
        super();
        _clName = this.getClass().getName();
        _pkgName = this.getClass().getPackage().getName();
        _locator = locator;
        _taskType = taskType;
    }

    @Override
	public void run() {
        String id = _log.getFormattedIncidentID();
        _log.debug( "", id, UConsts.ERRCODE_STATICDATAMGR_TIMERTASK_START);
        try {
            switch (_taskType) {
                case UStaticDataManager.TIMERTASKTYPE_READ_STG_TABLES:
                    //_locator.staticDataManager.mapStaticData_UMH2ITPT();
                    //_locator.staticDataManager.mapStaticData_GLTechAlarmDesc();
                    //_locator.staticDataManager.mapStaticData_OPE2FB();

                    ULocator.getInstance().staticDataManager.mapStaticData_UMH2ITPT();
                    ULocator.getInstance().staticDataManager.mapStaticData_GLTechAlarmDesc();
//                    ULocator.getInstance().staticDataManager.mapStaticData_OPE2FB();

/*
                    _locator.staticDataManager.UMH_ITPT_mapStaticData();
                    // [20050301] TMY: Added mapping of GLIDE technical alarm data from UMH to ITPT
                    _locator.staticDataManager.UMH_ITPT_mapGLAlarmStaticData();

                    // [20050507] TMY: Added mapping of static data & GLIDE tech alarm data to itpt fallback db
                    _locator.staticDataManager.UMH_ITPTFB_mapStaticData();
                    _locator.staticDataManager.UMH_ITPTFB_mapGLAlarmStaticData();
*/

                    //_locator.corbaManager.corbaClientOIE.UO_Static_Data_Changed(id);
                    ULocator.getInstance().corbaManager.corbaClientOIE.UO_Static_Data_Changed(id);
                    break;
                case UStaticDataManager.TIMERTASKTYPE_WRITE_STG_TABLES:
                    //_locator.staticDataManager.mapStaticData_ITPT2UMH();
                    ULocator.getInstance().staticDataManager.mapStaticData_ITPT2UMH();

/*
                    _locator.staticDataManager.ITPT_UMH_mapStaticData();
*/
                    break;
                default:
                    break;
            }
            _log.debug( "", id, UConsts.ERRCODE_STATICDATAMGR_TIMERTASK_DONE);
        }
        // [20060129] TMY: use common handler for all exceptions
        /*
        catch (OIENotConnectedException ex) {
            _log.warn( ex.toString(), id, UConsts.ERRCODE_STATICDATAMGR_TIMERTASK_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        catch (SystemException ex) {
            _log.warn( ex.toString(), id, UConsts.ERRCODE_STATICDATAMGR_TIMERTASK_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(ex);

            if (! _locator.eventManager.handlingOIELinkFailure)
                _locator.eventManager.handleOIELinkFailure();
        }
        */
        catch (Exception ex) {
            _log.warn( ex.toString(), id, UConsts.ERRCODE_STATICDATAMGR_TIMERTASK_FAIL);
            _log.exception(ex);
            if (ex instanceof SystemException) {
                new Thread(new Runnable(){
                    @Override
					public void run() {
                        ULinkManager.getInstance().handleIntLinkFailure();
                    }
                }).start();
            }
            return;
        }
    }
}