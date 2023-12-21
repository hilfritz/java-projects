package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ITPT_UMH_ITSAlarmOpen
 * <li> <b>Repository Id</b> IDL:itransport/ITPT_UMH_ITSAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ITPT_UMH_ITSAlarmOpen {
  ...
};
 * </pre>
 */
public final class ITPT_UMH_ITSAlarmOpenHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ITPT_UMH_ITSAlarmOpen read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ITPT_UMH_ITSAlarmOpen _result = new itransport.ITPT_UMH_ITSAlarmOpen();
    _result.Report_time = _input.read_longlong();
    _result.Alarm_Start_Time = _input.read_longlong();
    _result.Asset_Code = _input.read_string();
    _result.Reported_Failure_Class = _input.read_string();
    _result.Reported_Problem_Code = _input.read_string();
    _result.Alarm_ID = _input.read_string();
    _result.WO_Desc = _input.read_string();
    _result.Remarks = _input.read_string();
    _result.Reported_By = _input.read_string();
    _result.Origin = _input.read_short();
    _result.Caller_Name = _input.read_string();
    _result.Caller_Contact_No = _input.read_string();
    _result.Caller_Time = _input.read_longlong();
    _result.CSO_Name = _input.read_string();
    _result.Confirm_Flag = _input.read_boolean();
    _result.Work_Order_Priority = _input.read_short();
    _result.unique_id = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ITPT_UMH_ITSAlarmOpen _vis_value) {
    _output.write_longlong((long)_vis_value.Report_time);
    _output.write_longlong((long)_vis_value.Alarm_Start_Time);
    _output.write_string((java.lang.String)_vis_value.Asset_Code);
    _output.write_string((java.lang.String)_vis_value.Reported_Failure_Class);
    _output.write_string((java.lang.String)_vis_value.Reported_Problem_Code);
    _output.write_string((java.lang.String)_vis_value.Alarm_ID);
    _output.write_string((java.lang.String)_vis_value.WO_Desc);
    _output.write_string((java.lang.String)_vis_value.Remarks);
    _output.write_string((java.lang.String)_vis_value.Reported_By);
    _output.write_short((short)_vis_value.Origin);
    _output.write_string((java.lang.String)_vis_value.Caller_Name);
    _output.write_string((java.lang.String)_vis_value.Caller_Contact_No);
    _output.write_longlong((long)_vis_value.Caller_Time);
    _output.write_string((java.lang.String)_vis_value.CSO_Name);
    _output.write_boolean((boolean)_vis_value.Confirm_Flag);
    _output.write_short((short)_vis_value.Work_Order_Priority);
    _output.write_long((int)_vis_value.unique_id);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ITPT_UMH_ITSAlarmOpen _vis_value) {
    any.insert_Streamable(new itransport.ITPT_UMH_ITSAlarmOpenHolder(_vis_value));
  }

  public static itransport.ITPT_UMH_ITSAlarmOpen extract (final org.omg.CORBA.Any any) {
    itransport.ITPT_UMH_ITSAlarmOpen _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ITPT_UMH_ITSAlarmOpenHolder _vis_holder = new itransport.ITPT_UMH_ITSAlarmOpenHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ITPT_UMH_ITSAlarmOpenHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          if (_initializing) {
            return _orb().create_recursive_tc(id());
          }
          _initializing = true;
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[17];
          members[0] = new org.omg.CORBA.StructMember("Report_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("Alarm_Start_Time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("Asset_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("Reported_Failure_Class", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("Reported_Problem_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("Alarm_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("WO_Desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("Remarks", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("Reported_By", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("Origin", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[10] = new org.omg.CORBA.StructMember("Caller_Name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("Caller_Contact_No", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("Caller_Time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[13] = new org.omg.CORBA.StructMember("CSO_Name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[14] = new org.omg.CORBA.StructMember("Confirm_Flag", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[15] = new org.omg.CORBA.StructMember("Work_Order_Priority", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[16] = new org.omg.CORBA.StructMember("unique_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "ITPT_UMH_ITSAlarmOpen", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ITPT_UMH_ITSAlarmOpen:1.0";
  }
}
