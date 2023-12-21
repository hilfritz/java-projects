package itransport.oim.intf.simints.corba.servant;

import org.apache.log4j.Logger;
import org.omg.CORBA.IntHolder;
import org.omg.CORBA.ShortHolder;
import org.omg.CORBA.StringHolder;

import SCATS.AlarmMgrAlarmStruct;
import SCATS.AlarmMgrAlarmStructSeqHolder;
import SCATS.GreenWindowReqStruct;
import SCATS.InterGreenPhaseStructSeqHolder;
import SCATS.LKSIStructSeqHolder;
import SCATS.LampState;
import SCATS.LinkPlanStructSeqHolder;
import SCATS.OctetSeqHolder;
import SCATS.SACongestionStructSeqHolder;
import SCATS.SASIStructSeqHolder;
import SCATS.SCATSUserPrivilegesDTO;
import SCATS.SCATSUserPrivilegesDTOHolder;
import SCATS.SCATS_6_CORBA_InterfacePOA;
import SCATS.SIDetStructSeqHolder;
import SCATS.SMStructHolder;
import SCATS.SSCyclePlanStructHolder;
import SCATS.SSOffsetPlanStructSeqHolder;
import SCATS.ServerConfigHolder;
import SCATS.SiDetectorCongestionStructSeqHolder;
import SCATS.SiteAlarmStatusStruct;
import SCATS.SiteAlarmStatusStructSeqHolder;
import SCATS.SiteArrayStructSeqHolder;
import SCATS.SiteCongestionIndexStructSeqHolder;
import SCATS.SiteFlagsStatusStructSeqHolder;
import SCATS.SiteFullStatusStruct;
import SCATS.SiteFullStatusStructSeqHolder;
import SCATS.SiteInventStructHolder;
import SCATS.SiteLayoutArmStructSeqHolder;
import SCATS.SiteLayoutCoordinatesStructHolder;
import SCATS.SiteLayoutDetectorStructSeqHolder;
import SCATS.SiteLayoutLocationStructHolder;
import SCATS.SiteLayoutPhaseStructSeqHolder;
import SCATS.SiteLayoutSigGrpStructSeqHolder;
import SCATS.SiteLayoutStreetStructSeqHolder;
import SCATS.SiteOffsetPlanStructSeqHolder;
import SCATS.SitePhaseStatusDurationStructSeqHolder;
import SCATS.SitePhaseStatusStruct;
import SCATS.SitePhaseStatusStructSeqHolder;
import SCATS.SitePlanStatusStruct;
import SCATS.SitePlanStatusStructSeqHolder;
import SCATS.SiteSSStructSeqHolder;
import SCATS.SiteSignalGroupStatusStructSeqHolder;
import SCATS.SiteSplitPlanStructHolder;
import SCATS.SiteSubSystemStatusStructHolder;
import SCATS.SiteSummaryStatusStruct;
import SCATS.SiteSummaryStatusStructSeqHolder;
import SCATS.SiteUnusualCongestionStructSeqHolder;
import SCATS.StringSeqHolder;
import SCATS.UCDStructSeqHolder;
import SCATS.UserRegionPrivilegeLevelDTO;
import SCATS.WordSeqHolder;

public class CorbaServantGlide extends SCATS_6_CORBA_InterfacePOA {
    
    private final Logger log = Logger.getLogger(this.getClass());
    
    @Override
    public short refreshCache(int modules) {
        log.info("refreshCache(" + modules + ")");
        this._this();
        return 0;
    }
    
    @Override
    public short getSiteInterGreenTime(short siteId, InterGreenPhaseStructSeqHolder siteStatus) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteInventoryData(short siteId, SiteInventStructHolder data) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getUnusualCongestion(String regionName, UCDStructSeqHolder ucdData) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getRegionLKs(String regionName, LKSIStructSeqHolder lkDefs) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getRegionSAs(String regionName, SASIStructSeqHolder saDefs) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getRegionSIs(String regionName, SIDetStructSeqHolder siDefs) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteOffsetPlans(short siteId, SiteOffsetPlanStructSeqHolder plans) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSSCyclePlans(String regionName, short ssNo, SSCyclePlanStructHolder plans) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSSOffsetPlans(String regionName, short ssNo, SSOffsetPlanStructSeqHolder plans) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSSLinkPlans(String regionName, short ssNo, LinkPlanStructSeqHolder plans) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteSplitPlans(short siteId, SiteSplitPlanStructHolder plan) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short readScatsVSFile(String regionName, String dateStr, int offset, short length, OctetSeqHolder data,
            IntHolder osErrorCode) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short readScatsSMFile(String regionName, String dateStr, int offset, short length, OctetSeqHolder data,
            IntHolder osErrorCode) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short readScatsHistoryFile(String regionName, String dateStr, int offset, short length, OctetSeqHolder data,
            IntHolder osErrorCode) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short readScatsEventLogFile(String dateStr, int offset, short length, OctetSeqHolder data,
            IntHolder osErrorCode) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteLayoutDetector(short siteId, SiteLayoutDetectorStructSeqHolder detectors) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteLayoutStreets(short siteId, SiteLayoutStreetStructSeqHolder streets) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteLayoutPhases(short siteId, SiteLayoutPhaseStructSeqHolder phases) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteLayoutSignalGroups(short siteId, SiteLayoutSigGrpStructSeqHolder sigGrps) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteLayoutArms(short siteId, SiteLayoutArmStructSeqHolder arms) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteLayoutCoordinates(short siteId, SiteLayoutCoordinatesStructHolder coordinates) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteLayoutLocation(short siteId, SiteLayoutLocationStructHolder location) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteCycleTimeStatus(short siteId, ShortHolder nomCl, ShortHolder reqCl) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteSignalGroupStatus(short[] siteIds, SiteSignalGroupStatusStructSeqHolder siteStatus,
            WordSeqHolder missingSiteIds) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteFlagsStatus(short[] siteIds, SiteFlagsStatusStructSeqHolder siteStatus,
            WordSeqHolder missingSiteIds) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSitePlanStatus(short[] siteIds, SitePlanStatusStructSeqHolder siteStatus,
            WordSeqHolder missingSiteIds) {
        siteStatus.value = new SitePlanStatusStruct[0];
        missingSiteIds.value = new short[0];
        return 0;
    }
    
    @Override
    public short getSitePhaseStatus(short[] siteIds, SitePhaseStatusStructSeqHolder siteStatus,
            WordSeqHolder missingSiteIds) {
        siteStatus.value = new SitePhaseStatusStruct[0];
        missingSiteIds.value = new short[0];
        return 0;
    }
    
    @Override
    public short getSiteAlarmStatus(short[] siteIds, SiteAlarmStatusStructSeqHolder siteStatus,
            WordSeqHolder missingSiteIds) {
        siteStatus.value = new SiteAlarmStatusStruct[0];
        missingSiteIds.value = new short[0];
        return 0;
    }
    
    @Override
    public short getSiteSummaryStatus(short[] siteIds, SiteSummaryStatusStructSeqHolder siteStatus,
            WordSeqHolder missingSiteIds) {
        siteStatus.value = new SiteSummaryStatusStruct[0];
        missingSiteIds.value = new short[0];
        return 0;
    }
    
    @Override
    public short getSiteFullStatus(short[] siteIds, SiteFullStatusStructSeqHolder siteStatus,
            WordSeqHolder missingSiteIds) {
        siteStatus.value = new SiteFullStatusStruct[0];
        missingSiteIds.value = new short[0];
        return 0;
    }
    
    @Override
    public short getStrategicMonitorData(String regionName, short ssNo, SMStructHolder sm) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSACongestionIndex(String regionName, SACongestionStructSeqHolder values) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short deleteAlarm(int alarmId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short clearAlarm(int alarmId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short unhideAlarm(int alarmId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short hideAlarm(int alarmId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short ackAlarm(int alarmId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getAlarmAreaNames(StringHolder names) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getAlarms(AlarmMgrAlarmStructSeqHolder alarms) {
        alarms.value = new AlarmMgrAlarmStruct[0];
        return 0;
    }
    
    @Override
    public short clearSiteDwell(short siteId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short requestSiteDwell(short siteId, short preferredPhase, short altPhaseMask, short dwellTime) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short requestGreenWindow(GreenWindowReqStruct[] requests) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short scheduleActionList(String regionName, short actionListNo, int triggerTime, byte dayMask) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short deleteActionList(String regionName, short actionListNo) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short implementActionList(String regionName, short actionListNo) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short setActionList(String regionName, short actionListNo, short newFlag, String[] commands) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getActionList(String regionName, short actionListNo, StringSeqHolder commands) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getRegionActionLists(String regionName, WordSeqHolder actionListNos) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getRegionList(StringSeqHolder regionNames) {
        regionNames.value = new String[0];
        return 0;
    }
    
    @Override
    public short sendTextMsgToEventLog(short flags, short alarmId, short extAlarmId, String text) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short clearOffsetPlanLock(short siteId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short setOffsetPlanLock(short siteId, short offsetPlan, short lockTime) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short clearActivePhaseSplitLock(short siteId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short clearMarriageDivorceLock(short siteId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short setMarriageDivorceLock(short siteId, short select, short lockTime) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short clearLinkPlanLock(short siteId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short setLinkPlanLock(short siteId, short linkPlan, short offset, short lockTime) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short clearSplitPlanLock(short siteId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short setSplitPlanLock(short siteId, short splitPlan, short lockTime) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short clearCycleTimeLock(short siteId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short setCycleTimeLock(short siteId, short cycleTime, short lockTime) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short validateLicense(String licenseString, ShortHolder protocolVersion, ShortHolder hostVersion) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short saveSiteNotes(short siteId, String[] notes, StringHolder scatsErrorMsg) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short extendSiteNotesLock(short siteId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short unlockSiteNotes(short siteId) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short lockSiteNotes(short siteId, StringSeqHolder headings, StringSeqHolder notes, StringHolder scatsErrorMsg) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteNotes(short siteId, StringSeqHolder headings, StringSeqHolder notes, StringHolder scatsErrorMsg) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short setSiteMessage2(short siteId, String message) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short setSiteMessage1(short siteId, String message) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short enableLiveData(short siteId, short duration) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short setLampState(short siteId, LampState theLampState) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getConfiguration(ServerConfigHolder config) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteSubSystemStatus(short siteId, SiteSubSystemStatusStructHolder siteSubSystemStatus) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteUnusualCongestion(short[] siteIds, SiteUnusualCongestionStructSeqHolder ucdData,
            WordSeqHolder missingSites) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getRegionSiteLayoutCoordinates(String regionName, SiteArrayStructSeqHolder coordinates,
            WordSeqHolder missingSiteIds) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSitesWithCongestionIndex(short congestionIndex,
            SiteCongestionIndexStructSeqHolder congestionIndexData) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteCongestionIndex(short[] siteIds, SiteCongestionIndexStructSeqHolder congestionIndexData,
            WordSeqHolder missingSiteIds) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getAllSitesCongestionIndex(SiteCongestionIndexStructSeqHolder congestionIndexData) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiDetectorCongestionData(short[] siteIds, SiDetectorCongestionStructSeqHolder siDetectorCongestion,
            WordSeqHolder missingSiteIds) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSiteRegionDetails(short siteId, StringHolder regionName, ShortHolder ssNo, ShortHolder regionNo,
            StringHolder ipAddress, IntHolder ipPort) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSitePhaseStatusDuration(short siteId, short numOfPhases,
            SitePhaseStatusDurationStructSeqHolder siteStatus) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getSitePhaseStatusHistory(short siteId, short numOfPhases, SitePhaseStatusStructSeqHolder siteStatus) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short getRegionDetails(String regionName, ShortHolder regionNo, ShortHolder scatsVersion,
            ShortHolder licenseOptions, StringHolder ipAddress, IntHolder ipPort, SiteSSStructSeqHolder regionSites) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short setActivePhaseSplitLock(short siteId, char phaseId, short splitChange, short changeType,
            short lockTime, short phaseState, short adjustMethod) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short logout() {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short refreshUserPrivileges(short userId, SCATSUserPrivilegesDTOHolder userPrivileges) {
        // TODO Auto-generated method stub
        return 0;
    }
    
    @Override
    public short validateUser(short userId, String password, SCATSUserPrivilegesDTOHolder userPrivileges) {
        log.info("UserId " + userId + " is connecting with Password: " + password);
        userPrivileges.value = new SCATSUserPrivilegesDTO();
        userPrivileges.value.cmPrivilegeLevel = 1;
        userPrivileges.value.regionDefaultPrivilegeLevel = 2;
        userPrivileges.value.userId = 3;
        userPrivileges.value.regionPrivileges = new UserRegionPrivilegeLevelDTO[0];
        
        return 1;
    }
    
}
