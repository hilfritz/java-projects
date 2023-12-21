package itransport.sysaw.app;

import itransport.sysaw.corba.DissemAlarmSeqHolder;
import itransport.sysaw.corba.DissemIRSeqHolder;
import itransport.sysaw.corba.SysawDissemTechAlarm;
import itransport.OctetListHolder;
import itransport.StringListHolder;
import itransport.SysInfo;
import itransport.SysInfoHolder;
import itransport.sysaw.corba.DissemUser;
import itransport.sysaw.corba.DissemUserHolder;
import itransport.sysaw.corba.SysawDissemIR;
import itransport.sysaw.corba.SysawTimInterface;
import itransport.sysaw.corba.SysawTimInterfaceHelper;
import itransport.sysaw.utils.SYSAWPpty;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Properties;
import org.apache.log4j.Logger;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;

/**
 * <p>Title: SYSAW TIM - Corba Client</p>
 * <p>Description: SYSAW TIM CORBA client</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100912  HG     Initial creation
 * 0.2      20110603  YL     Adding EA and ITPT system settings control
 */
public class TimCorbaClient {

    private static final Logger LOG = Logger.getLogger(TimCorbaClient.class);
    private static TimCorbaClient instance;
    public boolean ready;
    private SysawTimInterface timServant;
    ORB orb = null;

    private TimCorbaClient() {
    }

    public static TimCorbaClient getInstance() {
        if (instance == null) {
            instance = new TimCorbaClient();
        }
        return instance;
    }

    public boolean init() {
        String nullStrArray[] = null;
        return init(nullStrArray);
    }

    public boolean getCorbaStatus() {
        try {
            return timServant.SYSAW_TIM_CORBA_Status_Check();
        } catch (Exception ex) {
            return false;
        }
    }

    private synchronized boolean init(String args[]) {
        try {
            if (orb == null) {
                orb = initOrb(args);
            }

            org.omg.CORBA.Object obj = orb.resolve_initial_references(SYSAWPpty.nameService);
            NamingContextExt ctx = NamingContextExtHelper.narrow(obj);
            LOG.info("TIM FullContextName: " + getFullContextName());
            obj = ctx.resolve_str(getFullContextName());
            timServant = SysawTimInterfaceHelper.narrow(obj);
            ready = timServant.SYSAW_TIM_CORBA_Status_Check();
        } catch (Exception e) {
            ready = false;
            LOG.error("Init TIM corba failed", e);
        } finally {
            return ready;
        }
    }

    public String downloadPptyFile(String module, String fileName) {
        String filePath = null;
        try {
            OctetListHolder pptyFileHolder = new OctetListHolder();
            boolean result = timServant.SYSAW_TIM_PropertiesFile_Get(module, fileName, pptyFileHolder);
            if (result && pptyFileHolder.value.length != 0) {
                filePath = FileMgr.saveBytesToFile(pptyFileHolder.value, SYSAWPpty.pptyInDir + "/" + FileMgr.today(), fileName + FileMgr.now());
            } else {
                filePath = null;
                LOG.error("Fatal error while downloading file:" + fileName + " File length is:" + pptyFileHolder.value.length);
            }
        } catch (Exception ex) {
            LOG.error("Error in downloadPptyFile", ex);
        }
        return filePath;
    }

    public short uploadPptyFile(String module, String fileName, byte data[]) {
        ShortHolder status = new ShortHolder();

        try {
            boolean result = timServant.SYSAW_TIM_Properties_Reload(module, fileName, data, status);
            if (!result) {
                LOG.error("Fatal error while uploading file:" + fileName + "File length is " + data.length
                        + ". Status code:" + status.value);
            }
        } catch (Exception ex) {
            LOG.error("Error in uploadPptyFile", ex);
            status.value = SYSAWPpty.corbaFileTansferFailure_Common;
        }
        return status.value;
    }

    public boolean upgradeApplication(String module, String dest, byte data[]) {
        if (validateCorbaStatus()) {
            boolean result = timServant.SYSAW_TIM_AppUpgrade(module, dest, data);
            if (!result) {
                LOG.error("Fatal error while upgrading:" + module);
            }
            return true;
        }
        return false;
    }

    public SysInfo getSysStateInfo(String module) {
        if (validateCorbaStatus()) {
            SysInfoHolder sysInfoHolder = new SysInfoHolder();
            boolean result = false;//= timServant.SYSAW_TIM_SYSStatus_Get(module, SYSAWPpty.sysInfoRetrievalInterval, sysInfoHolder);
            if (!result) {
                LOG.error("Fatal error while getting system information for module:" + module);
            } else {
                return sysInfoHolder.value;
            }
        }
        return null;
    }

    public SysawDissemIR[] getAllDissemIRs() {
        if (validateCorbaStatus()) {
            DissemIRSeqHolder irSeqHolder = new DissemIRSeqHolder();
            boolean result = timServant.SYSAW_TIM_GetAllDissemIRs(irSeqHolder);
            if (!result) {
                LOG.error("Fatal error while retrieving active IRs from Dissem.");
            }
            return irSeqHolder.value;
        }
        return null;
    }

    public boolean changeDissemIRStatus(int id, boolean newStatus) {
        if (validateCorbaStatus()) {
            boolean result = timServant.SYSAW_TIM_ChangeDissemIRStatus(id, newStatus);
            if (!result) {
                LOG.error("Fatal error while retrieving active IRs from Dissem.");
            }
            return result;
        }
        return false;
    }

    public SysawDissemTechAlarm[] getAllDissemAlarms() {
        if (validateCorbaStatus()) {
            DissemAlarmSeqHolder alarmSeqHolder = new DissemAlarmSeqHolder();
            boolean result = timServant.SYSAW_TIM_GetAllDissemAlarm(alarmSeqHolder);
            if (!result) {
                LOG.error("Fatal error while retrieving active IRs from Dissem.");
            }
            return alarmSeqHolder.value;
        }
        return null;
    }

    public boolean changeDissemAlarmStatus(String id, boolean newStatus) {
        if (validateCorbaStatus()) {
            boolean result = timServant.SYSAW_TIM_ChangeDissemTechAlarmsStatus(id, newStatus);
            if (!result) {
                LOG.error("Fatal error while retrieving active tech alarms from Dissem.");
            }
            return result;
        }
        return false;
    }

    public boolean getDissemPullUserConfigs(ArrayList<String> dataTypes, ArrayList<String> cameraIds, ArrayList<String> staticFiles) {
        boolean status = false;
        if (validateCorbaStatus()) {
            try {
                StringListHolder dataTypesReturned = new StringListHolder();
                StringListHolder cameraIdsReturned = new StringListHolder();
                StringListHolder staticFilesReturned = new StringListHolder();
                status = timServant.SYSAW_TIM_GetDissemPullUserConfigs(dataTypesReturned, cameraIdsReturned, staticFilesReturned);

                if (status == true) {
                    LOG.info("SYSAW_TIM_GetDissemPullUserConfigs return=" + status);

                    if (dataTypesReturned.value != null) {
                        Collections.addAll(dataTypes, dataTypesReturned.value);
                    }

                    if (cameraIdsReturned.value != null) {
                        Collections.addAll(cameraIds, cameraIdsReturned.value);
                    }

                    if (staticFilesReturned.value != null) {
                        Collections.addAll(staticFiles, staticFilesReturned.value);
                    }
                } else {
                    LOG.error("SYSAW_TIM_GetDissemPullUserConfigs return=" + status);
                }
            } catch (Exception ex) {
                status = false;
                LOG.error("Error in getDissemPullUserConfigs", ex);
            }
        }

        return status;
    }

    public boolean getDissemPushUserConfigs(ArrayList<String> dataTypes, ArrayList<String> cameraIds, ArrayList<String> staticFiles) {
        boolean status = false;
        if (validateCorbaStatus()) {
            try {
                StringListHolder dataTypesReturned = new StringListHolder();
                StringListHolder cameraIdsReturned = new StringListHolder();
                StringListHolder staticFilesReturned = new StringListHolder();
                status = timServant.SYSAW_TIM_GetDissemPushUserConfigs(dataTypesReturned, cameraIdsReturned, staticFilesReturned);

                if (status == true) {
                    LOG.info("SYSAW_TIM_GetDissemPushUserConfigs return=" + status);

                    if (dataTypesReturned.value != null) {
                        Collections.addAll(dataTypes, dataTypesReturned.value);
                    }

                    if (cameraIdsReturned.value != null) {
                        Collections.addAll(cameraIds, cameraIdsReturned.value);
                    }

                    if (staticFilesReturned.value != null) {
                        Collections.addAll(staticFiles, staticFilesReturned.value);
                    }
                } else {
                    LOG.error("SYSAW_TIM_GetDissemPushUserConfigs return=" + status);
                }
            } catch (Exception ex) {
                status = false;
                LOG.error("Error in getDissemPushUserConfigs", ex);
            }
        }

        return status;
    }

    public boolean getDissemTmcUserConfigs(ArrayList<String> dataTypes) {
        boolean status = false;
        if (validateCorbaStatus()) {
            try {
                StringListHolder dataTypesReturned = new StringListHolder();
                status = timServant.SYSAW_TIM_GetDissemTmcUserConfigs(dataTypesReturned);

                if (status == true) {
                    LOG.info("SYSAW_TIM_GetDissemTmcUserConfigs return=" + status);

                    if (dataTypesReturned.value != null) {
                        Collections.addAll(dataTypes, dataTypesReturned.value);
                    }
                } else {
                    LOG.error("SYSAW_TIM_GetDissemTmcUserConfigs return=" + status);
                }
            } catch (Exception ex) {
                status = false;
                LOG.error("Error in getDissemTmcUserConfigs", ex);
            }
        }

        return status;
    }

    public boolean getDissemTpegUserConfigs(ArrayList<String> dataTypes) {
        boolean status = false;
        if (validateCorbaStatus()) {
            try {
                StringListHolder dataTypesReturned = new StringListHolder();
                status = timServant.SYSAW_TIM_GetDissemTpegUserConfigs(dataTypesReturned);

                if (status == true) {
                    LOG.info("SYSAW_TIM_GetDissemTpegUserConfigs return=" + status);

                    if (dataTypesReturned.value != null) {
                        Collections.addAll(dataTypes, dataTypesReturned.value);
                    }
                } else {
                    LOG.error("SYSAW_TIM_GetDissemTpegUserConfigs return=" + status);
                }
            } catch (Exception ex) {
                status = false;
                LOG.error("Error in getDissemTpegUserConfigs", ex);
            }
        }

        return status;
    }

    public DissemUser getDissemUser(String service, String userName) {
        DissemUserHolder userHolder = new DissemUserHolder();
        DissemUser dissemUser = null;

        if (validateCorbaStatus()) {
            try {
                int result = timServant.SYSAW_TIM_GetDissemUserAccountInfo(userName.trim(), service, userHolder);

                if (result == 0) {
                    dissemUser = userHolder.value;
                    LOG.info("Dissem user info returned from Dissem: service=" + service + ", userName=" + userName + ", result=" + result);
                } else {
                    LOG.warn("No such dissem user info returned from Dissem: service=" + service + ", userName=" + userName + ", result=" + result);
                }
            } catch (Exception e) {
                LOG.error("Error in getDissemUser: service=" + service + ", userName=" + userName, e);
                dissemUser = null;
            }
        }
        return dissemUser;
    }

    public boolean addDissemUser(String service, DissemUser user) {
        boolean result = false;

        if (validateCorbaStatus()) {
            try {
                int dissemResult = timServant.SYSAW_TIM_CreateDissemUser(service, user);

                if (dissemResult == 0) {
                    result = true;
                    LOG.info("Successfully created Dissem user info in Dissem: service=" + service + ", user.name=" + user.name + ", result=" + result);
                } else {
                    result = false;
                    LOG.error("Failed to create dissem user in Dissem.");
                }
            } catch (Exception e) {
                LOG.error("Error in addDissemUser: service=" + service + ", user.name=" + user.name, e);
                result = false;
            }
        }
        return result;
    }

    public boolean updateDissemUser(String service, DissemUser user) {
        boolean result = false;

        if (validateCorbaStatus()) {
            try {
                int dissemResult = timServant.SYSAW_TIM_UpdateDissemUser(service, user);

                if (dissemResult == 0) {
                    result = true;
                    LOG.info("Successfully updated Dissem user info in Dissem: service=" + service + ", user.name=" + user.name + ", result=" + result);
                } else {
                    result = false;
                    LOG.error("Failed to update dissem user in Dissem.");
                }
            } catch (Exception e) {
                LOG.error("Error in updateDissemUser: service=" + service + ", user.name=" + user.name, e);
                result = false;
            }
        }
        return result;
    }

    public synchronized static ORB initOrb(String[] args) {
        Properties p = new Properties();
        p.put("org.omg.CORBA.ORBClass", "com.inprise.vbroker.orb.ORB");
        p.put("org.omg.CORBA.ORBSingletonClass", "com.inprise.vbroker.orb.ORBSingleton");
        //p.put("borland.enterprise.licenseDir", "/usr/local/BES/var/");
        String temp = "NameService=corbaloc:iiop:" + SYSAWPpty.nameServerAddress + ":"
                + SYSAWPpty.nameServerPort + "/NameService";
        p.put("ORBInitRef", temp);
        ORB orb = ORB.init(args, p);
        return orb;
    }

    private boolean validateCorbaStatus() {
        boolean corbaReady = true;
        if (!ready) {
            corbaReady = TimCorbaClient.getInstance().init();
            LOG.info("TIM Corba server not ready. Trying to re-connect to Corba server...");
        }
        if (!corbaReady) {
            LOG.error("SYSAW can not connect to TIM Corba server.");
        }
        return corbaReady;
    }

    private String getFullContextName() {
        return SYSAWPpty.nsNamingContext + "/" + SYSAWPpty.timNamingContext + "/" + SYSAWPpty.sysTimObjectName;
    }
}
