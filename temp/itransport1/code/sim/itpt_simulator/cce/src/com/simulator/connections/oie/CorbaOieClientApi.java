package com.simulator.connections.oie;

import com.inprise.vbroker.CORBA.BOA;
import com.inprise.vbroker.CORBA.BindOptions;
import com.inprise.vbroker.IOP.IOR;
import com.inprise.vbroker.IOP.IORValue;
import com.simulator.base.DatabaseImplement;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

import org.omg.CORBA.Any;
import org.omg.CORBA.AnyHolder; 
import org.omg.CORBA.BooleanHolder;
import org.omg.CORBA.ByteHolder;
import org.omg.CORBA.FloatHolder;
import org.omg.CORBA.IntHolder;
import org.omg.CORBA.ORB;
import org.omg.CORBA.ShortHolder;
import org.omg.CORBA.StringHolder;

import itransport.*;

import itransportEA.Tech_Alarm_EA;
import java.sql.SQLException;
import java.util.Date;
import org.apache.log4j.Logger;
import org.omg.CORBA.Context;
import org.omg.CORBA.ContextList;
import org.omg.CORBA.DomainManager;
import org.omg.CORBA.ExceptionList;
import org.omg.CORBA.InvalidPolicies;
import org.omg.CORBA.NVList;
import org.omg.CORBA.NamedValue;
import org.omg.CORBA.Object;
import org.omg.CORBA.Policy;
import org.omg.CORBA.PolicyListHolder;
import org.omg.CORBA.Request;
import org.omg.CORBA.SetOverrideType;
import system.properties.GlobalVariable;

public class CorbaOieClientApi {

    private static Logger log = Logger.getLogger(
            CorbaOieClientApi.class.getName());
    
    public ORB _orb() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public BOA _boa() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public String _object_name() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public String _repository_id() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public boolean _is_local() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public boolean _is_remote() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public boolean _is_bound() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public void _bind() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public void _vis_rebind(boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public IOR _ior() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public IORValue _ior_value() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public boolean _is_persistent() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public void _bind_options(BindOptions bo) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public BindOptions _bind_options() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public Object _resolve_reference(String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public Policy _get_client_policy(int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public Policy[] _get_policy_overrides(int[] ints) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public Object _set_policy_overrides(Policy[] policys, SetOverrideType sot) throws InvalidPolicies {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public boolean _validate_connection(PolicyListHolder plh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public boolean _vis_is_local() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public boolean _is_a(String repositoryIdentifier) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public boolean _is_equivalent(Object other) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public boolean _non_existent() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int _hash(int maximum) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public Object _duplicate() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public void _release() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public Object _get_interface_def() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public Request _request(String operation) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public Request _create_request(Context ctx, String operation, NVList arg_list, NamedValue result) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public Request _create_request(Context ctx, String operation, NVList arg_list, NamedValue result, ExceptionList exclist, ContextList ctxlist) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public Policy _get_policy(int policy_type) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public DomainManager[] _get_domain_managers() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public Object _set_policy_override(Policy[] policies, SetOverrideType set_add) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Restart_Visinotify(String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetVmsTemplateConfig(VmsTemplateSeqHolder vtsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Messenger_GetLog(String string, long l, long l1, MessengerLogItemSeqHolder mlish) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Messenger_SendMessage(String string, String[] strings, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Messenger_GetOnlineUserList(StringSeqHolder ssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_CallinAlarm_New_Itpt(String string, Tech_Alarm_Itpt tai, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetItptEquipmentList(String string, ItptEqtInfoStructSeqHolder ieissh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_EA_Default_VMSMSG_Set(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetEndPointCorridorID(String string, float f, short s, IntHolder ih) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetAlertSnapshot(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_EA_Remote_Ctrl_Tagging(String string, String string1, short s) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_EA_Remote_Ctrl(String string, String string1, EARemoteCtrlData earcd) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_SendEAAlarm(String string, Tech_Alarm_EA taea) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_CallinAlarm_New_EA(String string, Tech_Alarm_EA taea, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetEAEqtStatus(EAEqt_Status_SeqHolder eaessh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfigEAEquipMapping(EaEqtLinkMappingStructSeqHolder elmsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetPGSEquipmentList(String string, PGSEqtInfoStructSeqHolder pgsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetEAEquipmentList(String string, EAEqtInfoStructSeqHolder esh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_VMSDefMsg_By_RoadCode(String string, short s, StringListHolder slh, StringListHolder slh1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UpdateListRVMSLibrary(String string, short s, int i, T_RVMS[] t_rvmss) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UpdateListCVMSLibrary(String string, short s, int i, T_CVMS[] t_cvmss) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UpdateListVMS2Library(String string, short s, int i, T_VMS2[] t_vms2s) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UpdateListVMS1Library(String string, short s, int i, T_VMS1[] t_vms1s) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetRVMSLibrary(short s, int i, T_RVMS_SeqHolder trvmsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetCVMSLibrary(short s, int i, T_CVMS_SeqHolder tcvmsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetVMS2Library(short s, int i, T_VMS2_SeqHolder tvmssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetVMS1Library(short s, int i, T_VMS1_SeqHolder tvmssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetPgs_Config_VMS_Lib(String string, Pgs_Config_VMS_Lib_SeqHolder p) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetEac_Config_VMS_Lib(String string, Eac_Config_VMS_Lib_SeqHolder e) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetVMSTemplateList(String string, String string1, StringSeqHolder ssh, StringSeqHolder ssh1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_JunctionIR_Get(String string, int i, Itpt_IR_SeqHolder iirsh, BooleanHolder bh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_JunctionIR_Hist_Update(String string, Itpt_IR[] iirs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_JunctionIR_Closure(String string, Itpt_IR[] iirs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_JunctionIR_Update(String string, Itpt_IR[] iirs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_JunctionIR_New(String string, Itpt_IR[] iirs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_EMASNoRTAck(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetEMASNoRTStatus(EMAS_NoRT_StructSeqHolder e) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_FirePlans_ST(short s, short s1, PrdPlanStructSeqHolder ppssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_EwayVmsCate(short s, VMSLibGeneralStructSeqHolder v) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_ST_Default_Remote_Ctrl(String string, String string1, String string2, String string3) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_ST_Remote_Ctrl_Tagging(String string, String string1, String string2, String string3, short s, String string4) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_ST_Remote_Ctrl(String string, String string1, String string2, String string3, String string4) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IR_ClearFirePlan(String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_RBBIMessageList_ST(short s, RBBI_Message_StructSeqHolder rbmsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_TaggedEqtList_ST(EMASEqtInfoStructSeqHolder emsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UpdateList_VMSLibrary_ST(ST_VMS_Type stvmst, String string, short s, int i, T_ST_VMS[] tstvmss) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_VMSLibrary_ST(ST_VMS_Type stvmst, short s, int i, T_ST_VMS_SeqHolder t) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_EqtStatus_ST(String string, AnyHolder ah) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_EquipmentList(String string, String string1, EMASEqtInfoStructSeqHolder emsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Delete_ITSPicCode(String string, ITSPicCodeStruct itspcs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Modify_ITSPicCode(String string, ITSPicCodeStruct itspcs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Add_ITSPicCode(String string, ITSPicCodeStruct itspcs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_ITSPicCode(String string, String string1, ITSPicCodeStructSeqHolder i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetEMASTunnelVMSEqtList(StringSeqHolder ssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_SendSTReadingAlarm(String string, Reading_Alarm_ST rast) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_CallinAlarm_Update_ST(String string, Reading_Alarm_ST rast, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_SendSTAlarm(String string, Tech_Alarm_ST tast) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_CallinAlarm_New_ST(String string, Tech_Alarm_ST tast, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetIRIDByELSID_KPE(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetJEyeEquipmentList(String string, JEyeEquipment_SeqHolder jeesh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_SendExtLink(String string, Interface_Status_SeqHolder issh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Config_SendExtLink(String string, Interface_Status is) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_SendThresholdAlarm(String string, Tech_Alarm_TTDThreshold tattdt) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_SendFireAlarm(String string, Reading_Alarm_Fire raf) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_SendPMCSAlarm(String string, Reading_Alarm_PMCS rapmcs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_SendJEyeAlarm(String string, Tech_Alarm_JEYE tajeye) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_CallinAlarm_Update_Threshold(String string, Tech_Alarm_TTDThreshold tattdt, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_CallinAlarm_Update_Fire(String string, Reading_Alarm_Fire raf, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_CallinAlarm_Update_PMCS(String string, Reading_Alarm_PMCS rapmcs, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_CallinAlarm_New_JEye(String string, Tech_Alarm_JEYE tajeye, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_KPECamList(KPECamInfoStructSeqHolder kpcsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetKPEEqtStatus(KPEEqtStatusSeqHolder kpsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetDuplicate_Alarms(String string, UMH_Dup_Alarm_ListHolder umhdlh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_ConfirmDuplicate_Alarm(String string, int i, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_GLIDE_Tech_Alarm_Desc(String string, GLIDE_Tech_Alarm_Desc_SeqHolder g) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_Eway_Ent_Ext_Desc(String string, Eway_Ent_Ext_Desc_SeqHolder eeedsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_CallinAlarm_Get_CallerOrigin(String string, StringSeqHolder ssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_WO_Hierarchy(String string, UMH_WO_Hierarchy_SeqHolder u) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_WO_Priority(String string, UMH_WO_Priority_SeqHolder u) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_Get_WO_Status(String string, UMH_WO_Status_SeqHolder umhwsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_Get_Contractor(String string, UMH_Contractor_SeqHolder umhcsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_Get_LaborCode(String string, UMH_LaborCode_SeqHolder u) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_Get_SignalInv(String string, UMH_SignalInv_SeqHolder umhsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_Get_ProblemCode(String string, UMH_ProblemCode_SeqHolder u) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_Get_FailureClass(String string, UMH_FailureClass_SeqHolder u) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_CurrentOPEStatus(String string, OPE_Status_ListHolder opeslh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_HistWorkOrder(String string, long l, long l1, UMH_ITPT_WO_ListHolder u) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_AnyWorkOrder(String string, String string1, UMH_ITPT_WOHolder u) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_HistWorkOrder72hr(String string, UMH_ITPT_WO_ListHolder u) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_WorkOrderChildren(String string, String string1, UMH_ITPT_WO_ListHolder u) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_CurrentWorkOrder(String string, UMH_ITPT_WO_ListHolder u) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_CallinAlarm_Close(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_CallinAlarm_False(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_CallinAlarm_New_GLIDE(String string, Tech_Alarm_GLIDE tgld, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_CallinAlarm_New_EMAS(String string, Tech_Alarm_EMAS taemas, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_CancelSending(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_SendOPEAlarm(String string, ITPT_UMH_ITSAlarmOpen i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_SendGLIDEAlarm(String string, Tech_Alarm_GLIDE tgld) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UMH_SendEMASAlarm(String string, Tech_Alarm_EMAS taemas) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetLandmark(String string, Itpt_IR iir, StringListHolder slh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IW_MSG(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetEway_Config_VMS_Lib(String string, Eway_Config_VMS_Lib_SeqHolder e) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_WriteIWPwdPolicy(String string, int i, int i1, int i2) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetIWPwdPolicy(IntHolder ih, IntHolder ih1, IntHolder ih2) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetHistReadingAlarms(long l, long l1, Reading_Alarm_SeqHolder rash) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IP_Manual(String string, int i, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_AP_Activate(String string, int i, String string1, int i1, structAPCmd[] apcs, int i2, structAPCmd[] apcs1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_APCmdStatusRefresh(String string, int i, int i1, APCmdListHolder apclh, int i2, APCmdListHolder apclh1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_APCmdList(String string, int i, int i1, APCmdListHolder apclh, int i2, APCmdListHolder apclh1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_APList(String string, int i, AP_Struct_ListHolder apslh, AP_Struct_ListHolder apslh1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IPCmdStatusRefresh(String string, int i, int i1, IPCmdListHolder ipclh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_IPCmdList(String string, int i, int i1, IPCmdListHolder ipclh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_IPList(final String string, final int i, final String irStatus) {
        new Thread(new Runnable() {
          @Override
          public void run() {
                try {
                    DatabaseImplement db = new DatabaseImplement();
                    IP_Struct_ListHolder ipslh = new IP_Struct_ListHolder();

                    GlobalVariable.OBJ_OIE_INTERFACE.CO_Get_IPList("STERIA3", i, ipslh);

                    log.info("CorbaOieClientApi: Saving IP...");
                    
                    for(IP_Struct eachList:ipslh.value){

                        log.debug("Glide Flag"+eachList.glideRelatedIPFlag);
                        log.debug("IR ID"+eachList.ir_id);
                        log.debug("IP ID"+eachList.ip_id);
                        for(structIPCmd eachCmd:eachList.cmd_list){
                            log.debug("Ack:"+eachCmd.ack);
                            log.debug("Cmd Id:"+eachCmd.cmd_id);
                            log.debug("Sys Id:"+eachCmd.sys_id);
                            log.debug("Eqt Type:"+eachCmd.eqt_ctrl_type);
                            log.debug("Eqt Site Id:"+eachCmd.eqt_site_id);
                            log.debug("Ope Status:"+eachCmd.eqt_ope_status);
                            log.debug("Tagging Status:"+
                                    eachCmd.eqt_tagging_status);
                            log.debug("Cmd Status:"+eachCmd.cmd_status);
                            log.debug("Cmd Parameter List:"+
                                    eachCmd.cmd_parameter_list);
                            String getIP = IWDbQuery.insertIP(eachCmd,
                                    eachList.ir_id,eachList.ip_id,
                                    eachList.glideRelatedIPFlag,irStatus);
                            db.execQuery(getIP, DatabaseImplement.DBType.ORACLE);
                        }
                        
                        log.info("CorbaIwIpChannel: Executing IP... ");
                        CorbaOieClientApi getClient = new CorbaOieClientApi();
                        getClient.CO_Activate_IP_Thread(eachList);
                        log.info("CorbaIwIpChannel: Executing IP... Completed!");
                    }

                    log.info("CorbaOieClientApi: Saving IP... Completed!");
                    

                    
                } catch (SQLException e) {
                    log.error("CorbaOieClientApi: Saving IP... Failed!"
                            +e.getStackTrace());
                }

          }
        }).start();
        return 0;
        
    }


    public int CO_Get_Hist_EquipmentStatus(String string, long l, long l1, His_Equip_Status_SeqHolder hessh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Set_AID_Status(String string, boolean bln, boolean bln1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_AID_Status(String string, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_StartT3(String string, boolean bln) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Generate_FaxNo(String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_System_Status(String string, System_StatusHolder ssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_DEM_Status(String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Reload_OIE_Prop(String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Cmd_Log(String string, String string1, String string2) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Shutdown_OIM(String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Switch_to_PCM(String string) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Switch_IW_GIS(String string, short s) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Switch_TEM(String string, short s) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Force_User_Logout(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_CurrentZoneIwUserInfo(ZoneIwUserInfoStructSeqHolder zsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_User_Logout() {
        
        try{
            GlobalVariable.OBJ_OIE_INTERFACE.CO_User_Logout("IWA", "STERIA3");
            GlobalVariable.OBJ_OIE_INTERFACE.CO_User_Logout("iwa", "STERIA3");
            return 0;
        }catch(Exception e){
            log.error("Exception: "+e.getStackTrace());
            return -1;
        }
    }


    public int CO_User_Login(String iwStation, String iwUser) {
        try{
            byte[] zone_id = {0};
            GlobalVariable.OBJ_OIE_INTERFACE.CO_User_Login(iwStation, iwUser,zone_id, "ITPT_LTA", "i-Transport Maintenance (LTA)", (short) 0);
            return 0;
        }catch(Exception e){
            log.error("Exception: "+e.getStackTrace());
            return -1;
        }
        
    }


    public int CO_Upload_PP_Cmd_Log(HistPPCmdLogStruct[] hppclss) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Upload_Ir_Cmd_Log(HistIrCmdLogStruct[] hiclss) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Upload_Eqp_Cmd_Log(HistEqpCmdLogStruct[] heclss) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Upload_Ope_Cmd_Log(HistOpeCmdLogStruct[] hoclss) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_View_Cmd_Log(long l, long l1, String string, String string1, HistCmdLogForViewingSeqHolder h) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Put_LockList(String string, LockListStruct[] llss) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_FirePlans(short s, short s1, PrdPlanStructSeqHolder ppssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_PrdPlan_Release(String string, PrdPlanHeaderStruct pphs, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_PrdPlan_Activate(String string, PrdPlanHeaderStruct pphs, String string1, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Delete_ResponsePrdPlan(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Modify_ResponsePrdPlan(String string, ResponsePrdPlanStruct rpps) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Add_ResponsePrdPlan(String string, ResponsePrdPlanStruct rpps, IntHolder ih) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Delete_SchedulePrdPlan(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Modify_SchedulePrdPlan(String string, SchedulePrdPlanStruct spps) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Add_SchedulePrdPlan(String string, SchedulePrdPlanStruct spps, IntHolder ih) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Delete_PrdPlan(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Modify_PrdPlan(String string, PrdPlanStruct pps) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Add_PrdPlan(String string, PrdPlanStruct pps, IntHolder ih, IntHolder ih1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_ResPrdPlan(int i, ResponsePrdPlanStructSeqHolder rppssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_SchPrdPlan(int i, SchedulePrdPlanStructSeqHolder sppssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_SchPrdPlanList(SchedulePrdPlanStructSeqHolder sppssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_PrdPlan(int i, PrdPlanStructHolder ppsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_PrdPlanList(short s, short s1, short s2, short s3, PrdPlanHeaderStructSeqHolder pphssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_ViewIR(String string, int i, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetIRIDByELSID(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_HistIPList(String string, int i, IP_Struct_ListHolder ipslh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetHistJunctionIR(String string, int i, Itpt_IR_SeqHolder iirsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetHistIR(String string, int i, Itpt_IRHolder iirh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetHistIRListByPlatNum(String string, long l, long l1, Itpt_IR_SeqHolder iirsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetHistIRList(long l, long l1, Itpt_IR_SeqHolder iirsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetCurrentIRUser(String string, int i, StringHolder sh, StringHolder sh1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetCurrentIRList(Itpt_IR_SeqHolder iirsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_ReleaseIR(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetIR(String string, int i, Itpt_IRHolder iirh, BooleanHolder bh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IP_Activate(String string, int i, int i1, String string1, structIPCmd[] ipcs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IR_RemoveFromWeb(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IR_Delete(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IR_Finish(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IR_Closure(String string, Itpt_IR iir, short s) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IR_Update(String string, Itpt_IR iir, short s) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IR_Hist_Update(String string, Itpt_IR iir) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_IR_New(Itpt_IR arg1) {

        try {
            GlobalVariable.OBJ_OIE_INTERFACE.CO_IR_New("STERIA3", arg1);
//                CO_Get_IPList("STERIA3", arg1.irmain.IR_ID);
                
        } catch (Exception e) {
            log.error("Exception: "+e.getStackTrace());
        }

        return 0;
    }


    public Any getAnyAccidentIr(String ir_id) throws Exception{

            Any anyPage = ORB.init().create_any();

            String irAccTypeQuery = "SELECT * FROM IR_ACC WHERE ROWNUM <=1";

            DatabaseImplement db = new DatabaseImplement();
            
            List<HashMap<String, java.lang.Object>> getIrType = 
                    db.getList(irAccTypeQuery, DatabaseImplement.DBType.ORACLE);

            IR_Accident struct = new IR_Accident();

            for (HashMap<?, ?> getTypeData : getIrType) {
                    struct.ACC_TYPE = Byte.parseByte(String.valueOf(getTypeData.get("3")));
                    struct.ACC_TYPE_OTH = String.valueOf(getTypeData.get("4"));
                    struct.DAMAGE = String.valueOf(getTypeData.get("9"));
                    struct.DANGER_TYPE = Byte.parseByte(String.valueOf(getTypeData.get("10")));
                    struct.DANGER_TYPE_OTH = String.valueOf(getTypeData.get("11"));
                    struct.FATAL_NO = Short.parseShort(String.valueOf(getTypeData.get("6")));
                    struct.IR_ID = Integer.parseInt(ir_id);
                    struct.irtow = getArrIrTow(getIrTow(String.valueOf(getTypeData.get("1"))));
                    struct.ROAD_STATE = Byte.parseByte(String.valueOf(getTypeData.get("5")));
                    struct.SERIOUS_NO = Short.parseShort(String.valueOf(getTypeData.get("7")));
                    struct.SLIGHT_NO = Short.parseShort(String.valueOf(getTypeData.get("8")));
                    struct.START_TIME = Long.parseLong(String.valueOf(getTypeData.get("2")));
                    struct.TIME_OF_REMOVAL = (long) 25200000;
            }

            IR_AccidentHelper.insert(anyPage, struct);

            return anyPage;

    }

    public IR_Partner[] getArrIrPartner(IR_Partner arg0){
            List<IR_Partner> arrayData = new LinkedList<IR_Partner>();
            arrayData.add(arg0);

            IR_Partner[] struct =
            ((IR_Partner[])arrayData.toArray(
                            (new IR_Partner[0])));
            return struct;
    }

    public IR_Partner getIrPartner(String ir_id){
            IR_Partner struct = new IR_Partner();
            struct.ARRI_DATE = (long) 25200000;
            struct.DEPART_DATE = (long) 25200000;
            struct.IR_ID = Integer.parseInt(ir_id);
            struct.NOTIFY_DATE = (long) 25200000;
            struct.OFFICER_NAME = "Test";
            struct.TYPE = 1;
            struct.VEH_NUM = "1234";
            return struct;
    }

    public IR_Tow[] getArrIrTow(IR_Tow arg0){
            List<IR_Tow> arrayData = new LinkedList<IR_Tow>();
            arrayData.add(arg0);

            IR_Tow[] struct =
            ((IR_Tow[])arrayData.toArray(
                            (new IR_Tow[0])));
            return struct;
    }

    public IR_Tow getIrTow(String ir_id){
            IR_Tow struct = new IR_Tow();
            struct.ARRI_DATE = (long) 25200000;
            struct.CAR_PARK_NO = "1234";
            struct.DEPART_DATE = (long) 25200000;
            struct.IR_ID = Integer.parseInt(ir_id);
            struct.OFFICER_NAME = "test_officer";
            struct.TC_REPORT_NO = "test_tc_report_no";
            struct.TOWED_VEH_CAT = 1;
            struct.TOWED_VEH_NO = "test_towed_veh_no";
            struct.TOWING_COMPANY = "test_company";
            struct.TOWING_TYPE = 0;
            struct.TOWING_VEH_CAT = 1;
            struct.TOWING_VEH_NO = "test_towing_veh_no";
            return struct;
    }

    public int CO_ViewTrafficAlert(String string, String string1, String string2) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetHistTrafficAlerts(String string, long l, long l1, Traffic_Alert_SeqHolder tash) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_TrafficAlert_Ack(String string, String string1, char c) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetCurrentTrafficAlerts(Traffic_Alert_SeqHolder tash) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_GlideTechAlarmDesc(GlideTechAlarmDescStructSeqHolder gtdsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_EmasTechAlarmDesc(EmasTechAlarmDescStructSeqHolder etdsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetHistTechAlarms(String string, long l, long l1, Tech_Alarm_SeqHolder tash) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Reading_Alarm_Ack(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetCurrentReadingAlarms(Reading_Alarm_SeqHolder rash) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_TechAlarm_False(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_ReadingAlarm_Clear(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_TechAlarm_Clear(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_TechAlarm_Ack(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetCurrentTechAlarms(Tech_Alarm_SeqHolder tash) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_Command_List(String string, String string1, StringSeqHolder ssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_Action_List(String string, String string1, StringSeqHolder ssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_Lock_Duration(ShortHolder sh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_APS_Change_Limit(ShortHolder sh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_GetSiteCycleTimeStatus(String string, int i, ShortHolder sh, ShortHolder sh1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_GetSiteSignalGroupStatus(String string, int i, SiteSignalGroupStatusStructHolder ssgssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_GetSiteFlagsStatus(String string, int i, SiteFlagsStatusStructHolder sfssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_GetSitePlanStatus(String string, int i, SitePlanStatusStructHolder spssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_GetSitePhaseStatus(String string, int i, SitePhaseStatusStructHolder spssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_GetSiteAlarmStatus(String string, int i, SiteAlarmStatusStructHolder sassh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_GetSiteSummaryStatus(String string, int i, SiteSummaryStatusStructHolder ssssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_GetSiteFullStatus(String string, int i, SiteFullStatusStructHolder sfssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_ClearOffsetPlanLock(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_SetOffsetPlan(String string, int i, short s, short s1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_ClearActivePhaseSplitLock(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_SetActivePhaseSplit(String string, int i, char c, short s, short s1, short s2) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_ClearMDLock(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_SetMD(String string, int i, short s, short s1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_ClearLinkPlanLock(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_SetLinkPlan(String string, int i, short s, short s1, short s2) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_ClearSplitPlanLock(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_SetSplitPlan(String string, int i, short s, short s1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_ClearCycleTimeLock(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public short CO_GLIDE_SetCycleTime(String string, int i, short s, short s1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_AvalancheFilter(AvalanchFilterStructHolder afsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_EMAS_Avalanche_Filter(String string, String string1, AvalanchFilterStruct afs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_EMAS_Strategy_Ctrl(String string, String string1, String string2, String string3) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_EMAS_Default_Remote_Ctrl(String string, String string1, String string2, String string3) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_EMAS_Remote_Ctrl_Tagging(String string, String string1, String string2, String string3, short s, String string4) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_EMAS_Remote_Ctrl(String string, String string1, String string2, String string3, String string4) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_SitePhaseTime(int i, StringListHolder slh, LongListHolder llh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_SiteInventory(int i, StringHolder sh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_SitePlanStatus(int i, SitePlan_StatusHolder spsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_EqtTaggingStatus(String string, Equip_TaggingHolder eth) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_TaggedEqtList(EMASEqtInfoStructSeqHolder emsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_VideoMonitorList(VideoMonitorInfoStructSeqHolder vmissh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_EqtStatus(String string, AnyHolder ah, Equip_AckStatus_SeqHolder eassh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_JEyeCamList(JEyeCamInfoStructSeqHolder jcsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_SSOffsetPlans(String string, short s, SSOffsetPlanStructSeqHolder spsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_SiteOffsetPlans(short s, SiteOffsetPlanStructSeqHolder sopssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_LinkPlans(String string, short s, LinkPlanStructSeqHolder lpssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_SplitPlans(short s, SiteSplitPlanStructHolder sspsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_CyclePlans(String string, short s, CyclePlanStructSeqHolder cpssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Set_PTZLockStatus(String string, String string1, short s) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_PTZLockStatus(StringSeqHolder ssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Update_FaxTempl(String string, String string1, FaxIrItemStruct[] fiiss) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_FaxTempl(String string, FaxIrItemStructSeqHolder fiissh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UpdateList_IrLabelData(String string, IR_Label irl, Any any) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_IrLabelData(IR_Label irl, AnyHolder ah) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_FireAreaPlanMapping(FireAreaPlanMappingSeqHolder fapmsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_FireAreaList(StringListHolder slh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_NodeZone(int i, ByteHolder bh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_EqtZone(String string, ByteHolder bh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_ZoneCoverage(ZoneCoverageSeqHolder zcsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_Zone(ZoneStructSeqHolder zssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_SaDetMapping(GlideSaDetMappingStructSeqHolder gsdmsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_GlideDetLinkMapping(int i, short s, IntHolder ih) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_EmasEquipMapping(EmasEqtLinkMappingStructSeqHolder elmsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_GlideSite(GlideSiteStructSeqHolder gsssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_GlideRegion(RegionStructSeqHolder rssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_Eway(EWayConfigStructSeqHolder ewcssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Export_VMSLibrary(String string, StringSeqHolder ssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Import_VMSLibrary(String string, String[] strings) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UpdateList_TTDLibrary(String string, short s, int i, T_TTD[] t_ttds) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UpdateList_TEDLibrary(String string, short s, int i, T_TED[] t_teds) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UpdateList_TMDLibrary(String string, short s, int i, T_TMD[] t_tmds) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UpdateList_TIDLibrary(String string, short s, int i, T_TID[] t_tids) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Delete_VMSCategory(String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Rename_VMSCategory(String string, int i, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Add_VMSCategory(String string, String string1, IntHolder ih) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_TTDLibrary(short s, int i, T_TTD_SeqHolder tttdsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_TEDLibrary(short s, int i, T_TED_SeqHolder ttedsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_TMDLibrary(short s, int i, T_TMD_SeqHolder ttmdsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_TIDLibrary(short s, int i, T_TID_SeqHolder ttidsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_VmsMsgCate(VMSMsgCateStructSeqHolder v) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Delete_PicCode(String string, short s) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Modify_PicCode(String string, PicCodeStruct pcs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Add_PicCode(String string, PicCodeStruct pcs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_PicCode(PicCodeStructSeqHolder pcssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_UpdateList_RGMapping(String string, RGMappingStruct[] rgmss) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Delete_RecipientGroup(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Add_RecipientGroup(String string, RecipientGroupStruct rgs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Delete_Recipient(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Modify_Recipient(String string, RecipientStruct rs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Add_Recipient(String string, RecipientStruct rs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_RGMappings(RGMappingStructSeqHolder rgmssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_RecipientGroups(RecipientGroupStructSeqHolder rgssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_Recipients(RecipientStructSeqHolder rssh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Modify_VMSDefMsg(String string, String string1, String string2) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_VMSDefMsg_By_Eway(String string, short s, StringListHolder slh, StringListHolder slh1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_VMSDefMsg(String string, StringHolder sh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetFactor_TTDThreshold(FloatHolder fh, FloatHolder fh1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Modify_TTDThreshold(String string, String string1, TTDThresholdStruct ttdts) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Get_TTDThreshold(String string, TTDThresholdStructHolder ttdtsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_TTDThreshold(TTDThresholdStructSeqHolder tdtsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Delete_IWUserProfile(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Modify_IWUserProfile(String string, IWUserProfileConfigStruct iwupcs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Add_IWUserProfile(String string, IWUserProfileConfigStruct iwupcs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Delete_IWUser(String string, String string1) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Modify_IWUser(String string, IWUserConfigStruct iwucs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_Add_IWUser(String string, IWUserConfigStruct iwucs) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_IWUserProfile(IWUserProfileConfigStructSeqHolder iwpcsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_IWFunc(IWFuncConfigStructSeqHolder iwfcsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    public int CO_GetConfig_IWUser(IWUserConfigStructSeqHolder iwcsh) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
    public void CO_Activate_IP_Thread(final IP_Struct ipData){
        new Thread(new Runnable() {
            @Override
            public void run() {
                try{          
                    for(structIPCmd eachCmd:ipData.cmd_list){
                        GlobalVariable.OBJ_OIE_INTERFACE.CO_IP_Activate("STERIA3", 
                                ipData.ir_id, ipData.ip_id, 
                                (new Date().getTime())+"_"
                                        +ipData.ir_id+"_"+ipData.ip_id
                                        +"_"+eachCmd.cmd_id, 
                                ipData.cmd_list);
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        }).start();
    }
        
}
