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

/* CONSTANTS DEFINITIONS ********************************************/
#define L_EQInst_LEN	21	/* EQ Instance len */
#define L_Date_LEN	20	/* Date & time len */

/* DATA STRUCTURES DEFINITIONS **************************************/
typedef char L_EQInst[L_EQInst_LEN]; /* EQ Instance */
typedef char L_Date[L_Date_LEN]; /* Date & time */

/* DATA STRUCTURES FOR MEASURES *************************************/

/* Traffic Measures */
typedef struct S_TrafMeasures /* MEASURES */ {
    L_EQInst Instance;
    L_Date MeasureDT;
    int Flow;
    int Rate;
    int Speed;
    int Head;
    int Delay;
    int Length;
    int Flow1;
    int Flow2;
    int Flow3;
    int Flow4;
    int Flow5;
    struct S_TrafMeasures *Next;
} T_TrafficMeasures;

/* TT187 Lane Traffic Measures */
typedef struct S_LaneTrafMeasures /* LANE MEASURES */ {
    L_EQInst Instance;
    L_Date MeasureDT;
    int LaneID;
    int Flow;
    int Rate;
    int Speed;
    int Head;
    int Delay;
    int Length;
    int Flow1;
    int Flow2;
    int Flow3;
    int Flow4;
    int Flow5;
    struct S_LaneTrafMeasures *Next;
} T_LaneTrafficMeasures;

/* PMCS measures */
typedef struct S_PMCS /* PMCS_MEASURES */ {
    L_EQInst Instance;
    L_Date PMCSDT;
    int PMCSType;
    float PMCSValue;
    struct S_PMCS *Next;
} T_PMCS;

/* Past traffic alerts */
typedef struct S_PastAlerts /* JALE */ {
    L_EQInst Instance;
    char Attribute[3 + 1];
    L_Date TriggerDT;
    L_Date AckDT;
    char Description[256 + 1];
    long ELSID;
    struct S_PastAlerts *Next;
} T_PastAlerts;

/* Current traffic alerts */
typedef struct S_CurrentAlerts /* LALE */ {
    L_EQInst Instance;
    char Attribute[3 + 1];
    L_Date AlertDT;
    char Description[256 + 1];
    int Priority;
    struct S_CurrentAlerts *Next;
} T_CurrentAlerts;

/* Past techincal alarms */
typedef struct S_PastAlarms /* JALA */ {
    L_EQInst Instance;
    char Attribute[3 + 1];
    L_Date TriggerDT;
    L_Date AckDT;
    L_Date DisappearDT;
    char Description[256 + 1];
    struct S_PastAlarms *Next;
} T_PastAlarms;

/* Current techincal alarms */
typedef struct S_CurrentAlarms /* LALA */ {
    L_EQInst Instance;
    char Attribute[3 + 1];
    L_Date TriggerDT;
    L_Date AckDT;
    L_Date DisappearDT;
    char Description[256 + 1];
    int Priority;
    struct S_CurrentAlarms *Next;
} T_CurrentAlarms;

/* Status changes */
typedef struct S_StatusChanges /* LEVT U JEVT */ {
    L_EQInst Instance;
    char Attribute[3 + 1];
    L_Date ChangeDT;
    char Description[256 + 1];
    struct S_StatusChanges *Next;
} T_StatusChanges;

/* DATA STRUCTURES FOR ELS ******************************************/

typedef struct S_ELS_VehInfo {
    long ELSID;
    L_Date VehNotify;
    L_Date VehArrive;
    L_Date VehDepart;
    char VehOffname[50 + 1];
    char VehIdTowed[10 + 1];
    char VehIdTowing[10 + 1];
    int VehCatTowed;
    int VehCatTowing;
    char VehTowingCom[30 + 1];
    char VehEmasTCReport[10 + 1];
    char VehCPBLLOT[100 + 1];
    int VehTowingType;
    struct S_ELS_VehInfo *Next;
} T_ELS_VehInfo;

typedef struct S_ELS_Partners /* ELS_PARTNERS_BUF */ {
    long ELSID;
    int Type;
    char Vehicle[10 + 1];
    char Name[50 + 1];
    L_Date NotifyDT;
    L_Date ArriveDT;
    L_Date DepartDT;
    struct S_ELS_Partners *Next;
} T_ELS_Partners;

/* ELS */
typedef struct S_ELS /* ELS */ {
    long ELSID;
    int Detector;
    char OtherDetector[32 + 1];
    int Direction;
    L_Date StartDT;
    L_Date EndDT;
    float UpstreamRP;
    float DownstreamRP;
    float KBUpstreamRP;
    float KBDownstreamRP;
    char Comments[2000 + 1];
    int SHD1;
    int L1D1;
    int L2D1;
    int L3D1;
    int L4D1;
    int L5D1;
    int L6D1;
    int L7D1;
    int SHD2;
    int L1D2;
    int L2D2;
    int L3D2;
    int L4D2;
    int L5D2;
    int L6D2;
    int L7D2;
    int EventType;
    int EventQualif;
    int ExCode;
    long CauseELS;
    int LocType;
    char LocEquip[15 + 1];
    char LocCode[15 + 1];
    int Simulated;
    char ImageCaptured[20 + 1];
    char PTZ[15 + 1];
    int Zone_ID;
    int IR_ID;
    float St_Pt_X;
    float End_Pt_X;
    float St_Pt_Y;
    float End_Pt_Y;
    void *Detail;
    T_ELS_Partners *Partners;
    T_ELS_VehInfo *Vehicles;
    struct S_ELS *Next;

} T_ELS;

typedef struct S_ELS_Accident /* ACC_BUF */ {
    long ELSID;
    int RoadState;
    int AccType;
    char AccTypeOther[20 + 1];
    int NumKilled;
    int NumSeriousInjury;
    int NumSlightInjury;
    char DamageGov[50 + 1];
    int AccDangerType;
    char AccDangerOther[50 + 1];
    L_Date DTRemShd;
} T_ELS_Accident;

typedef struct S_ELS_Roadwork /* CHA_BUF */ {
    long ELSID;
    char Permit[20 + 1];
    char Contractor[50 + 1];
    char Supervisor[50 + 1];
    char Handphone[10 + 1];
    int RoadworkType;
    char MaintComment[50 + 1];
    char RepairComment[50 + 1];
    char TypeOther[50 + 1];
} T_ELS_Roadwork;

typedef struct S_ELS_VehicleBreakdown /* BRK_BUF */ {
    long ELSID;
    int BreakType;
    char BreakTypeOther[50 + 1];
    int DangerType;
    char DangerTypeOther[50 + 1];
    char DamageVeh[50 + 1];
    L_Date DTRemShd;
} T_ELS_VehicleBreakdown;

typedef struct S_ELS_UnattendedVehicle /* UNA_BUF+ */ {
    long ELSID;
    char Valuables[50 + 1];
    int Clearance;
    char TPID[50 + 1];
    int DangerType;
    char DangerTypeOther[50 + 1];
    char Others[50 + 1];
    char DamGov[50 + 1];
    L_Date DTRemShd;
} T_ELS_UnattendedVehicle;

typedef struct S_ELS_Weather /* WEA_BUF */ {
    long ELSID;
    int Condition;
    int Event;
    int Opinion;
    int Visibility;
} T_ELS_Weather;

typedef struct S_ELS_Obstacle /* OBS_BUF */ {
    long ELSID;
    int ObjectType;
    L_Date RemovalDT;
    char Other[50 + 1];
} T_ELS_Obstacle;

typedef struct S_ELS_SlowTraffic /* HVTRAFF_BUF */ {
    long ELSID;
    int TrafficState;
    int CongestionLength;
} T_ELS_SlowTraffic;

typedef struct S_ELS_Roadblock /* RD_BLOCK_BUF+ */ {
    long ELSID;
} T_ELS_Roadblock;

typedef struct S_ELS_Misc /* MISC_BUF+ */ {
    long ELSID;
} T_ELS_Misc;

typedef struct S_ELS_Diversion /* DIV_BUF+ */ {
    long ELSID;
} T_ELS_Diversion;

/* DATA STRUCTURES FOR VMS ******************************************/

/* TID */
typedef struct S_TID /* MSG_TID */ {
    char VMSType[3 + 1];
    int Inhibition;
    char Line1[18 + 1];
    char Line2[18 + 1];
    char Line1A[18 + 1];
    char Line2A[18 + 1];
    int GraphicCode;
    int Flashing;
    struct S_TID *Next;
} T_TID;

/* TMD */
typedef struct S_TMD /* MSG_TMD */ {
    char VMSType[3 + 1];
    int Inhibition;
    char Line1[18 + 1];
    char Line2[18 + 1];
    char Line1A[18 + 1];
    char Line2A[18 + 1];
    int GraphicCode;
    int Flashing;
    struct S_TMD *Next;
} T_TMD;

/* TED */
typedef struct S_TED /* MSG_TED */ {
    char VMSType[3 + 1];
    int Inhibition;
    char Line1[6 + 1];
    char Line2[6 + 1];
    char Line3[6 + 1];
    char Line1A[6 + 1];
    char Line2A[6 + 1];
    char Line3A[6 + 1];
    struct S_TED *Next;
} T_TED;

/* TTD */
typedef struct S_TTD /* MSG_TTD */ {
    char VMSType[3 + 1];
    int Inhibition;
    char Line1[15 + 1];
    char Line1A[15 + 1];
    char Line1B[15 + 1];
    struct S_TTD *Next;
} T_TTD;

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
} T_VMS_FG;


/* DATA STRUCTURES FOR SCENARIO *************************************/

/* Scenario commands */
typedef struct S_CMD /* CMD */ {
    int SCNID;
    L_EQInst Instance;
    char AttrCode[3 + 1];
    char AttrValue[100 + 1];
    int Delay;
    int Confirm;
    struct S_CMD *Next;
} T_CMD;

/* Scenarios */
typedef struct S_SCN /* SCENARIO */ {
    int SCNID;
    char Description[64 + 1];
    int Inhibition;
    int Fire;
    int Deactivation;
    T_CMD *Cmds;
    struct S_SCN *Next;
} T_SCN;

/* Scenario schedules */
typedef struct S_SCN_PROG /* SCN_PROG */ {
    int PROGID;
    int SCNID;
    L_Date ScheduledDT;
    int FreqType;
    int Freq;
    struct S_SCN_PROG *Next;
} T_SCN_PROG;

typedef struct S_LABEL /* LABEL */ {
    int LabelID;
    char Label[64 + 1];
    struct S_LABEL *Next;
} T_LABEL;

typedef struct S_RECIPIENT /* RECIPIENTS */ {
    int MR;
    char Name[15 + 1];
    char FName[15 + 1];
    char NBFax[15 + 1];
    char NBPager[15 + 1];
    char NBTel1[15 + 1];
    char NBTel2[15 + 1];
    char NBTel3[15 + 1];
    char GrpLabel[24 + 1];
    char DifLabel[24 + 1];
    struct S_RECIPIENT *Next;
} T_RECIPIENT;

#endif /* xdydi */

