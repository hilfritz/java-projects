/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * MODULE  : XEDI
 * File : XDYDI.H
 **********************************************************************
 * DESCRIPTION :
 *
 * This file contains all the structures defined for XEDI modules.
 *
 **********************************************************************
 * HISTORY
 * VERSION DATE     AUTHOR MODIF   DESCRIPTION
 * 1.0     13-09-02 TOH            Creation
 * 1.0.1	  07-02-03 TOH		  Modified ELS related structures to
 * 			          match PT109 requirement.
 * 1.1     29-04-03 TOH            Preparation for submission.
 * 2.0.1   09-05-03 TOH		  Modified the structure of the these
 *				  * XEDIT_ELS_VEHINFO
 *				  * XEDIT_ELS_Roadwork
 *				  * XEDIT_ELS_VehicleBreakdown
 *				  * XEDIT_ELS_UnattendedVehicle
 *				  * XEDIT_ELS_Obstacle
 *				  * XEDIT_ELS_SlowTraffic
 * 2.0.2	  07-07-03 TOH            Added a next ptr to partners info.
 * 2.0.3   12-08-03 TOH		  Renamed EQID to Instance.
 *                                 Removed AlertID, AlarmID, StatusId.
 *                                 Renamed StatusDT to ChangeDT.
 *                                 Renamed ScnId to SCNID.
 *                                 Renamed ProgId to PROGID.
 * 2.0.4   16-02-04 TOH            Added DTRemShd to
 *                                 T_ELS_VehicleBreakdown and
 *                                 T_ELS_UnattendedVehicle and
 *                                 T_ELS_Accident.
 * 2.1.0   09-06-04 TOH            Change L_Date_LEN to 20
 * 2.2.0   28-10-04 GLB            ADC14 related work
 *********************************************************************/

#ifndef xdydi
#define xdydi

/***********************************************************************
 * +++MODIFIED: 2003-04-29, TOH+++                                      *
 * Change the name of the structure types to make it compatible with    *
 * those defined in ICD document.                                       *
 ***********************************************************************/
#define	XEDIL_EQID L_EQInst
#define XEDIL_DATE L_Date
#define XEDIT_TrafficMeasures T_TrafficMeasures
#define XEDIT_PMCS T_PMCS
#define XEDIT_PastAlerts T_PastAlerts
#define XEDIT_CurrentAlerts T_CurrentAlerts
#define XEDIT_PastAlarms T_PastAlarms
#define XEDIT_CurrentAlarms T_CurrentAlarms
#define XEDIT_StatusChanges T_StatusChanges
#define XEDIT_ELS_VehInfo T_ELS_VehInfo
#define XEDIT_ELS_Partners T_ELS_Partners
#define XEDIT_ELS T_ELS
#define XEDIT_ELS_Accident T_ELS_Accident
#define XEDIT_ELS_Roadwork T_ELS_Roadwork
#define XEDIT_ELS_VehicleBreakdown T_ELS_VehicleBreakdown
#define XEDIT_ELS_UnattendedVehicle T_ELS_UnattendedVehicle
#define XEDIT_ELS_Weather T_ELS_Weather
#define XEDIT_ELS_Obstacle T_ELS_Obstacle
#define XEDIT_ELS_SlowTraffic T_ELS_SlowTraffic
#define XEDIT_ELS_Roadblock T_ELS_Roadblock
#define XEDIT_ELS_Misc T_ELS_Misc
#define XEDIT_ELS_Diversion T_ELS_Diversion
#define XEDIT_TID T_TID
#define XEDIT_TMD T_TMD
#define XEDIT_TED T_TED
#define XEDIT_TTD T_TTD
#define XEDIT_VMS_FG T_VMS_FG
#define XEDIT_CMD T_CMD
#define XEDIT_SCN T_SCN
#define XEDIT_SCN_PROG T_SCN_PROG
#define XEDIT_LABEL T_LABEL
#define XEDIT_RECIPIENT T_RECIPIENT

/* CONSTANTS DEFINITIONS ********************************************/
#define XEDIL_EQID_LEN	21	/* EQ Instance len */
#define XEDIL_DATE_LEN	20	/* Date & time len */

/* DATA STRUCTURES DEFINITIONS **************************************/
typedef char XEDIL_EQID[XEDIL_EQID_LEN]; /* EQ Instance */
typedef char XEDIL_DATE[XEDIL_DATE_LEN]; /* Date & time */

/* DATA STRUCTURES FOR MEASURES *************************************/

/* Traffic Measures */
typedef struct S_TrafMeasures /* MEASURES */ {
    XEDIL_EQID Instance; /* FELS_CODE+EQT_CODE+EQI_CODE */
    XEDIL_DATE MeasureDT; /* MEAS_DATE */
    int Flow; /* MEAS_FLOW */
    int Rate; /* MEAS_OCCRATE */
    int Speed; /* MEAS_SPEED */
    int Head; /* MEAS_HEAD */
    int Delay; /* MEAS_DELAY */
    int Length; /* MEAS_VLENGTH */
    int Flow1; /* MEAS_FLOW1 */
    int Flow2; /* MEAS_FLOW2 */
    int Flow3; /* MEAS_FLOW3 */
    int Flow4; /* MEAS_FLOW4 */
    int Flow5; /* MEAS_FLOW5 */
    struct S_TrafMeasures *Next;
} XEDIT_TrafficMeasures;

/* TT187 Lane Traffic Measures */
typedef struct S_LaneTrafMeasures /* LANE MEASURES */ {
    XEDIL_EQID Instance; /* FELS_CODE+EQT_CODE+EQI_CODE */
    XEDIL_DATE MeasureDT; /* MEAS_DATE */
    int LaneID; /* LANE_ID */
    int Flow; /* MEAS_FLOW */
    int Rate; /* MEAS_OCCRATE */
    int Speed; /* MEAS_SPEED */
    int Head; /* MEAS_HEAD */
    int Delay; /* MEAS_DELAY */
    int Length; /* MEAS_VLENGTH */
    int Flow1; /* MEAS_FLOW1 */
    int Flow2; /* MEAS_FLOW2 */
    int Flow3; /* MEAS_FLOW3 */
    int Flow4; /* MEAS_FLOW4 */
    int Flow5; /* MEAS_FLOW5 */
    struct S_LaneTrafMeasures *Next;
} XEDIT_LaneTrafficMeasures;

/* PMCS measures */
typedef struct S_PMCS /* PMCS_MEASURES */ {
    XEDIL_EQID Instance; /* FELS_CODE+EQT_CODE+EQI_CODE */
    XEDIL_DATE PMCSDT; /* MEAS_DATE */
    int PMCSType; /* MEAS_TYPE */
    float PMCSValue; /* MEAS_VALUE */
    struct S_PMCS *Next;
} XEDIT_PMCS;

/* Past traffic alerts */
typedef struct S_PastAlerts /* JALE */ {
    XEDIL_EQID Instance; /* FELS_CODE+EQT_CODE+EQI_CODE */
    char Attribute[3 + 1]; /* AT_CODE */
    XEDIL_DATE TriggerDT; /* JALE_TDATE */
    XEDIL_DATE AckDT; /* JALE_ADATE */
    char Description[256 + 1]; /* JALE_LAB */
    long ELSID; /* JALE_ELS */
    struct S_PastAlerts *Next;
} XEDIT_PastAlerts;

/* Current traffic alerts */
typedef struct S_CurrentAlerts /* LALE */ {
    XEDIL_EQID Instance; /* FELS_CODE+EQT_CODE+EQI_CODE */
    char Attribute[3 + 1]; /* AT_CODE */
    XEDIL_DATE AlertDT; /* LALE_DATE */
    char Description[256 + 1]; /* LALE_LAB */
    int Priority; /* AT_PRIO */
    struct S_CurrentAlerts *Next;
} XEDIT_CurrentAlerts;

/* Past techincal alarms */
typedef struct S_PastAlarms /* JALA */ {
    XEDIL_EQID Instance; /* FELS_CODE+EQT_CODE+EQI_CODE */
    char Attribute[3 + 1]; /* AT_CODE */
    XEDIL_DATE TriggerDT; /* JALA_TDATE */
    XEDIL_DATE AckDT; /* JALA_ADATE */
    XEDIL_DATE DisappearDT; /* JALA_DISDATE */
    char Description[256 + 1]; /* JALA_LAB */
    struct S_PastAlarms *Next;
} XEDIT_PastAlarms;

/* Current techincal alarms */
typedef struct S_CurrentAlarms /* LALA */ {
    XEDIL_EQID Instance; /* FELS_CODE+EQT_CODE+EQI_CODE */
    char Attribute[3 + 1]; /* AT_CODE */
    XEDIL_DATE TriggerDT; /* LALA_DATE */
    XEDIL_DATE AckDT; /* LALA_ACKDATE */
    XEDIL_DATE DisappearDT; /* LALA_DISDATE */
    char Description[256 + 1]; /* LALA_LAB */
    int Priority; /* AT_PRIO */
    struct S_CurrentAlarms *Next;
} XEDIT_CurrentAlarms;

/* Status changes */
typedef struct S_StatusChanges /* LEVT U JEVT */ {
    XEDIL_EQID Instance; /* FELS_CODE+EQT_CODE+EQI_CODE */
    char Attribute[3 + 1]; /* AT_CODE */
    XEDIL_DATE ChangeDT; /* LEVT_DATE, JEVT_DATE */
    char Description[256 + 1]; /* LEVT_LAB, JEVT_DESC */
    struct S_StatusChanges *Next;
} XEDIT_StatusChanges;

/* DATA STRUCTURES FOR ELS ******************************************/

typedef struct S_ELS_VehInfo {
    long ELSID; /* ELS_NUM+ */
    XEDIL_DATE VehNotify; /* VEH_NOT+ */
    XEDIL_DATE VehArrive; /* VEH_ARR+ */
    XEDIL_DATE VehDepart; /* VEH_DEP+ */
    char VehOffname[50 + 1]; /* VEH_OFFNAME+ */
    char VehIdTowed[10 + 1]; /* VEH_IDTOWED+ */
    char VehIdTowing[10 + 1]; /* VEH_IDTOWING+ */
    int VehCatTowed; /* VEH_CATTOWED+ */
    int VehCatTowing; /* VEH_CATTOWING+ */
    char VehTowingCom[30 + 1]; /* VEH_TOWINGCOM+ */
    char VehEmasTCReport[10 + 1]; /* VEH_EMASTCREPORT+ */
    char VehCPBLLOT[100 + 1]; /* VEH_CPBLLOT+ */
    int VehTowingType; /* VEH_TOWINGTYPE+ */
    struct S_ELS_VehInfo *Next;
} XEDIT_ELS_VehInfo;

typedef struct S_ELS_Partners /* ELS_PARTNERS_BUF */ {
    long ELSID; /* ELS_NUM */
    int Type; /* ELS_PARTNERS_TYPE+ */
    char Vehicle[10 + 1]; /* ELS_PARTNERS_VEH+ */
    char Name[50 + 1]; /* ELS_PARTNERS_NAME+ */
    XEDIL_DATE NotifyDT; /* ELS_PARTNERS_NOT+ */
    XEDIL_DATE ArriveDT; /* ELS_PARTNERS_ARR+ */
    XEDIL_DATE DepartDT; /* ELS_PARTNERS_DEP+ */
    struct S_ELS_Partners *Next;
} XEDIT_ELS_Partners;

/* ELS */
typedef struct S_ELS /* ELS */ {
    long ELSID; /* ELS_NUM */
    int Detector; /* ELS_ORI */
    char OtherDetector[32 + 1]; /* ELS_ORI_OTHER */
    int Direction; /* ELS_DIR */
    XEDIL_DATE StartDT; /* ELS_SDT */
    XEDIL_DATE EndDT; /* ELS_EDT */
    float UpstreamRP; /* ELS_UPRP */
    float DownstreamRP; /* ELS_DWRP */
    float KBUpstreamRP; /* ELS_KBUPRP */
    float KBDownstreamRP; /* ELS_KBDWRP */
    char Comments[2000 + 1]; /* ELS_COM */
    int SHD1; /* ELS_SHD1 */
    int L1D1; /* ELS_L1D1 */
    int L2D1; /* ELS_L2D1 */
    int L3D1; /* ELS_L3D1 */
    int L4D1; /* ELS_L4D1 */
    int L5D1; /* ELS_L5D1 */
    int L6D1; /* ELS_L6D1 */
    int L7D1; /* ELS_L7D1 */
    int SHD2; /* ELS_SHD2 */
    int L1D2; /* ELS_L1D2 */
    int L2D2; /* ELS_L2D2 */
    int L3D2; /* ELS_L3D2 */
    int L4D2; /* ELS_L4D2 */
    int L5D2; /* ELS_L5D2 */
    int L6D2; /* ELS_L6D2 */
    int L7D2; /* ELS_L7D2 */
    int EventType; /* LACO_EVTTYPE */
    int EventQualif; /* LACO_EVTQUALIF */
    int ExCode; /* EX_CODE */
    long CauseELS; /* ELS_CNUM */
    int LocType; /* ELS_LOC_TYP */
    char LocEquip[15 + 1]; /* ELS_LOC_EQT */
    char LocCode[15 + 1]; /* ELS_LOC_COD */
    int Simulated; /* ELS_SIM */
    char ImageCaptured[20 + 1]; /* ELS_IMAGE_CAPTURED */
    char PTZ[15 + 1]; /* ELS_PTZ */
    int Zone_ID; /* ELS_ZONE_ID */
    int IR_ID; /* ELS_IR_ID */
    float St_Pt_X; /* ELS_ST_PT_X */
    float End_Pt_X; /* ELS_END_PT_X */
    float St_Pt_Y; /* ELS_ST_PT_Y */
    float End_Pt_Y; /* ELS_END_PT_Y */
    void *Detail;
    XEDIT_ELS_Partners *Partners;
    XEDIT_ELS_VehInfo *Vehicles;
    struct S_ELS *Next;

} XEDIT_ELS;

typedef struct S_ELS_Accident /* ACC_BUF */ {
    long ELSID; /* ELS_NUM */
    int RoadState; /* LACO_ACCSTATE */
    int AccType; /* LACO_ACCTYPE */
    char AccTypeOther[20 + 1]; /* ACC_TYPE_OTHER+ */
    int NumKilled; /* ACC_KILL */
    int NumSeriousInjury; /* ACC_SEINJ */
    int NumSlightInjury; /* ACC_SLINJ */
    char DamageGov[50 + 1]; /* ACC_DAM_GOV */
    int AccDangerType; /* ACC_DANGERTYPE+ */
    char AccDangerOther[50 + 1]; /* ACC_DANGEROTHER+ */
    L_Date DTRemShd;
} XEDIT_ELS_Accident;

typedef struct S_ELS_Roadwork /* CHA_BUF */ {
    long ELSID; /* ELS_NUM */
    char Permit[20 + 1]; /* CHA_PERMIT+ */
    char Contractor[50 + 1]; /* CHA_CONTRACTOR+ */
    char Supervisor[50 + 1]; /* CHA_SUPERVISOR++ */
    char Handphone[10 + 1]; /* CHA_SUPHP+ */
    int RoadworkType; /* CHA_TYPE+ */
    char MaintComment[50 + 1]; /* CHA_MAINTCOM+ */
    char RepairComment[50 + 1]; /* CHA_REPAIRCOM+ */
    char TypeOther[50 + 1]; /* CHA_TYPEOTHER+ */
} XEDIT_ELS_Roadwork;

typedef struct S_ELS_VehicleBreakdown /* BRK_BUF */ {
    long ELSID; /* ELS_NUM */
    int BreakType; /* BRK_TYPE+ */
    char BreakTypeOther[50 + 1]; /* BRK_TYPEOTHER+ */
    int DangerType; /* BRK_DANGERTYPE+ */
    char DangerTypeOther[50 + 1]; /* BRK_DANGEROTHER+ */
    char DamageVeh[50 + 1]; /* BRK_DAMVEH */
    L_Date DTRemShd;
} XEDIT_ELS_VehicleBreakdown;

typedef struct S_ELS_UnattendedVehicle /* UNA_BUF+ */ {
    long ELSID; /* ELS_NUM+ */
    char Valuables[50 + 1]; /* UNA_VALUABLES+ */
    int Clearance; /* UNA_CLEARANCE+ */
    char TPID[50 + 1]; /* UNA_TPID+ */
    int DangerType; /* UNA_DANGERTYPE+ */
    char DangerTypeOther[50 + 1]; /* UNA_DANGEROTHER+ */
    char Others[50 + 1]; /* UNA_OTHERS+ */
    char DamGov[50 + 1]; /* UNA_DAMGOV+ */
    L_Date DTRemShd;
} XEDIT_ELS_UnattendedVehicle;

typedef struct S_ELS_Weather /* WEA_BUF */ {
    long ELSID; /* ELS_NUM */
    int Condition; /* LACO_WEACOND */
    int Event; /* LACO_WEAEVT */
    int Opinion; /* LACO_OPINION */
    int Visibility; /* LACO_VISIBILITY */
} XEDIT_ELS_Weather;

typedef struct S_ELS_Obstacle /* OBS_BUF */ {
    long ELSID; /* ELS_NUM */
    int ObjectType; /* OBS_TYPE */
    XEDIL_DATE RemovalDT; /* OBS_DATE */
    char Other[50 + 1]; /* OBS_OTHER+ */
} XEDIT_ELS_Obstacle;

typedef struct S_ELS_SlowTraffic /* HVTRAFF_BUF */ {
    long ELSID; /* ELS_NUM */
    int TrafficState; /* LACO_HVTSTATE */
    int CongestionLength; /* HVT_CUMLENGTH */
} XEDIT_ELS_SlowTraffic;

typedef struct S_ELS_Roadblock /* RD_BLOCK_BUF+ */ {
    long ELSID; /* ELS_NUM */
} XEDIT_ELS_Roadblock;

typedef struct S_ELS_Misc /* MISC_BUF+ */ {
    long ELSID; /* ELS_NUM */
} XEDIT_ELS_Misc;

typedef struct S_ELS_Diversion /* DIV_BUF+ */ {
    long ELSID; /* ELS_NUM */
} XEDIT_ELS_Diversion;

/* DATA STRUCTURES FOR VMS ******************************************/

/* TID */
typedef struct S_TID /* MSG_TID */ {
    char VMSType[3 + 1]; /* VMS_TYPE */
    int Inhibition; /* MSG_IST */
    char Line1[18 + 1]; /* LINE1 */
    char Line2[18 + 1]; /* LINE2 */
    char Line1A[18 + 1]; /* LINE1A */
    char Line2A[18 + 1]; /* LINE2A */
    int GraphicCode; /* GRAPHIC */
    int Flashing; /* FLASH */
    struct S_TID *Next;
} XEDIT_TID;

/* TMD */
typedef struct S_TMD /* MSG_TMD */ {
    char VMSType[3 + 1]; /* VMS_TYPE */
    int Inhibition; /* MSG_IST */
    char Line1[18 + 1]; /* LINE1 */
    char Line2[18 + 1]; /* LINE2 */
    char Line1A[18 + 1]; /* LINE1A */
    char Line2A[18 + 1]; /* LINE2A */
    int GraphicCode; /* GRAPHIC */
    int Flashing; /* FLASH */
    struct S_TMD *Next;
} XEDIT_TMD;

/* TED */
typedef struct S_TED /* MSG_TED */ {
    char VMSType[3 + 1]; /* VMS_TYPE */
    int Inhibition; /* MSG_IST */
    char Line1[6 + 1]; /* LINE1 */
    char Line2[6 + 1]; /* LINE2 */
    char Line3[6 + 1]; /* Line3 */
    char Line1A[6 + 1]; /* LINE1A */
    char Line2A[6 + 1]; /* LINE2A */
    char Line3A[6 + 1]; /* LINE3A */
    struct S_TED *Next;
} XEDIT_TED;

/* TTD */
typedef struct S_TTD /* MSG_TTD */ {
    char VMSType[3 + 1]; /* VMS_TYPE */
    int Inhibition; /* MSG_IST */
    char Line1[15 + 1]; /* LINE1 */
    char Line1A[15 + 1]; /* LINE1A */
    char Line1B[15 + 1]; /* LINE1B */
    struct S_TTD *Next;
} XEDIT_TTD;

/* TT187 Full Graphic VMS */
typedef struct S_VMS_FG /* MSG_VMS_FG */ {
    char VMSType[3 + 1]; /* VMS_TYPE */
    int ExCode; /* Eway Code */
    int CategoryID; /* Category ID */
    int OperationMode; /* Operation Mode */
    int Inhibition; /* MSG_IST */
    int TemplateID; /* Template ID */
    char Line1[29 + 1]; /* LINE1 */
    char Line2[29 + 1]; /* LINE2 */
    char Line3[29 + 1]; /* LINE3 */
    char Line4[29 + 1]; /* LINE4 */
    char Line5[29 + 1]; /* LINE5 */
    char Line6[29 + 1]; /* LINE6 */
    char Line1Color[29 + 1]; /* LINE 1 Color */
    char Line2Color[29 + 1]; /* LINE 2 Color */
    char Line3Color[29 + 1]; /* LINE 3 Color */
    char Line4Color[29 + 1]; /* LINE 4 Color */
    char Line5Color[29 + 1]; /* LINE 5 Color */
    char Line6Color[29 + 1]; /* LINE 6 Color */
    int PictoCode1; /* Picto Code 1 */
    int PictoCode2; /* Picto Code 2 */
    int PictoCode3; /* Picto Code 3 */
    int PictoCode4; /* Picto Code 4 */
    int PictoCode5; /* Picto Code 5 */
    int Flashing; /* Flashing */
    int DisplayMode; /* Display Mode */
    int ToggleMode; /* Toggle Mode */
    struct S_VMS_FG *Next;
} XEDIT_VMS_FG;

/* DATA STRUCTURES FOR SCENARIO *************************************/

/* Scenario commands */
typedef struct S_CMD /* CMD */ {
    int SCNID; /* SCN_NUM */
    XEDIL_EQID Instance; /*  FELS_CODE+EQT_CODE+EQI_CODE */
    char AttrCode[3 + 1]; /* AT_CODE */
    char AttrValue[100 + 1]; /* CMD_VAL */
    int Delay; /* CMD_DELAY */
    int Confirm; /* CONFIRM */
    struct S_CMD *Next;
} XEDIT_CMD;

/* Scenarios */
typedef struct S_SCN /* SCENARIO */ {
    int SCNID; /* SCN_NUM */
    char Description[64 + 1]; /* SCN_LAB */
    int Inhibition; /* SCN_IST */
    int Fire; /* SCN_FIRE */
    int Deactivation; /* SCN_DESACTIVATION */
    XEDIT_CMD *Cmds;
    struct S_SCN *Next;
} XEDIT_SCN;

/* Scenario schedules */
typedef struct S_SCN_PROG /* SCN_PROG */ {
    int PROGID; /* SCN_PROG_NUM */
    int SCNID; /* SCN_NUM */
    XEDIL_DATE ScheduledDT; /* SCN_DATE */
    int FreqType; /* SCN_TYPE_FREQ */
    int Freq; /* SCN_FREQ */
    struct S_SCN_PROG *Next;
} XEDIT_SCN_PROG;

typedef struct S_LABEL /* LABEL */ {
    int LabelID; /* LBT_CODE */
    char Label[64 + 1]; /* LAB_LAB */
    struct S_LABEL *Next;
} XEDIT_LABEL;

typedef struct S_RECIPIENT /* RECIPIENTS */ {
    int MR; /* REC_MR */
    char Name[15 + 1]; /* REC_NAME */
    char FName[15 + 1]; /* REC_FNAME */
    char NBFax[15 + 1]; /* REC_NBFAX */
    char NBPager[15 + 1]; /* REC_NBPAG */
    char NBTel1[15 + 1]; /* REC_NBTEL1 */
    char NBTel2[15 + 1]; /* REC_NBTEL2 */
    char NBTel3[15 + 1]; /* REC_NBTEL3 */
    char GrpLabel[24 + 1]; /* PRO_GRP.GRP_LAB */
    char DifLabel[24 + 1]; /* DIF_GRP.DIF_LAB */
    struct S_RECIPIENT *Next;
} XEDIT_RECIPIENT;

#endif /* xdydi */

