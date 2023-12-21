package itransport.sysaw.app;

import itransport.oim.oie.corba.SYSAW_OI_Interface;
import itransport.oim.oie.corba.SYSAW_OI_InterfaceHelper;
import itransport.oim.oie.corba.SystemSetting;
import itransport.oim.oie.corba.SystemSettingListHolder;
import itransport.sysaw.utils.SYSAWPpty;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;
import org.apache.log4j.Logger;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;

/**
 * <p>Title: SYSAW OIE - Corba Client</p>
 * <p>Description: SYSAW OIE CORBA client</p>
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
public class OieCorbaClient {

    private static final Logger LOG = Logger.getLogger(OieCorbaClient.class);
    private static OieCorbaClient instance;
    public boolean ready;
    private SYSAW_OI_Interface oieServant;
    ORB orb = null;

    private OieCorbaClient() {
    }

    public static OieCorbaClient getInstance() {
        if (instance == null) {
            instance = new OieCorbaClient();
        }
        return instance;
    }

    public boolean init() {
        String nullStrArray[] = null;
        return init(nullStrArray);
    }

    public boolean getCorbaStatus() {
        try {
            oieServant.SYSAW_OIE_CORBA_Status_Check();
            return true;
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
            LOG.info("OIE FullContextName: " + getFullContextName());
            obj = ctx.resolve_str(getFullContextName());
            oieServant = SYSAW_OI_InterfaceHelper.narrow(obj);
            oieServant.SYSAW_OIE_CORBA_Status_Check();
            ready = true;
        } catch (Exception e) {
            ready = false;
            LOG.error("Init OIE corba failed", e);
        } finally {
            return ready;
        }
    }

    public HashMap<String, String> getSystemSettings(String system, List<String> settingNames) {
        HashMap<String, String> results = new HashMap<String, String>();

        if (validateCorbaStatus()) {
            try {
                SystemSetting[] systemSettings = new SystemSetting[settingNames.size()];
                for (int i = 0; i < settingNames.size(); i++) {
                    String settingName = settingNames.get(i);
                    systemSettings[i] = new SystemSetting(settingName, "", 0);
                }
                SystemSettingListHolder systemSettingListHolder = new SystemSettingListHolder(systemSettings);

                int result = oieServant.SYSAW_OI_SystemSettings_Get(system, systemSettingListHolder);
                if (result == 0) {
                    for (SystemSetting systemSetting : systemSettingListHolder.value) {
                        if (systemSetting.result == 0) {
                            results.put(systemSetting.settingName, systemSetting.settingValue);
                            LOG.debug(system + " System Setting returned: " + systemSetting.settingName + ":" + systemSetting.settingValue);
                        } else {
                            LOG.warn("Unsuccessful result returned from OIE (SYSAW_OI_SystemSettings_Get), system=" + system
                                    + ", systemSetting.settingName=" + systemSetting.settingName
                                    + ", systemSetting.result=" + systemSetting.result);
                        }
                    }
                } else {
                    LOG.warn("Unsuccessful result returned from OIE (SYSAW_OI_SystemSettings_Get), system=" + system + ", result=" + result);
                }
            } catch (Exception ex) {
                results.clear();
                LOG.error("Error in getSystemSettings", ex);
            }
        }

        return results;
    }

    public HashMap<String, String> setSystemSettings(String system, HashMap<String, String> updatedSettings) {
        HashMap<String, String> results = new HashMap<String, String>();

        if (validateCorbaStatus()) {
            try {
                SystemSetting[] systemSettings = new SystemSetting[updatedSettings.size()];

                Set<Entry<String, String>> updatedSettingsEntrySet = updatedSettings.entrySet();
                int i = 0;
                for (Entry<String, String> updatedSetting : updatedSettingsEntrySet) {
                    systemSettings[i] = new SystemSetting(updatedSetting.getKey(), updatedSetting.getValue(), 0);
                    i++;
                }

                SystemSettingListHolder systemSettingListHolder = new SystemSettingListHolder(systemSettings);

                int result = oieServant.SYSAW_OI_SystemSettings_Set(system, systemSettingListHolder);
                if (result == 0) {
                    for (SystemSetting systemSetting : systemSettingListHolder.value) {
                        if (systemSetting.result == 0) {
                            results.put(systemSetting.settingName, systemSetting.settingName);
                            LOG.debug(system + " Set System Setting result: " + systemSetting.settingName + ":" + systemSetting.result);
                        } else {
                            LOG.warn("Unsuccessful result returned from OIE (SYSAW_OI_SystemSettings_Get), system=" + system
                                    + ", systemSetting.settingName=" + systemSetting.settingName
                                    + ", systemSetting.settingValue=" + systemSetting.settingValue
                                    + ", systemSetting.result=" + systemSetting.result);
                        }
                    }
                } else {
                    LOG.warn("Unsuccessful result returned from OIE (SYSAW_OI_SystemSettings_Set), system=" + system + ", result=" + result);
                }
            } catch (Exception ex) {
                results.clear();
                LOG.error("Error in setSystemSettings", ex);
            }
        }

        return results;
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
            corbaReady = OieCorbaClient.getInstance().init();
            LOG.info("OIE Corba server not ready. Trying to re-connect to Corba server...");
        }
        if (!corbaReady) {
            LOG.error("SYSAW can not connect to OIE Corba server.");
        }
        return corbaReady;
    }

    private String getFullContextName() {
        return SYSAWPpty.nsNamingContext + "/" + SYSAWPpty.oieNamingContext + "/" + SYSAWPpty.sysOieObjectName;
    }
}
