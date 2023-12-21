package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_ITPT_WO
 * <li> <b>Repository Id</b> IDL:itransport/UMH_ITPT_WO:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_ITPT_WO {
  ...
};
 * </pre>
 */
public final class UMH_ITPT_WOHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_ITPT_WO read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.UMH_ITPT_WO _result = new itransport.UMH_ITPT_WO();
    _result.Work_Order_ID = _input.read_string();
    _result.Parent_Work_Order_ID = _input.read_string();
    _result.Work_Order_Hierarchy = _input.read_short();
    _result.Status = _input.read_string();
    _result.Status_Time = _input.read_longlong();
    _result.Equipment_Code = _input.read_string();
    _result.Location_Code = _input.read_string();
    _result.Reported_Failure_Class = _input.read_string();
    _result.Reported_Problem_Code = _input.read_string();
    _result.Failure_Class = _input.read_string();
    _result.Problem_Code = _input.read_string();
    _result.WO_Description = _input.read_string();
    _result.Alarm_ID = _input.read_string();
    _result.Remarks = _input.read_string();
    _result.Problem_Occurred_Time = _input.read_longlong();
    _result.Contractor_ID = _input.read_string();
    _result.Work_Order_Priority = _input.read_short();
    _result.Fault_Onsite_Indicator = _input.read_long();
    _result.Caller_Name = _input.read_string();
    _result.Caller_Contact_No = _input.read_string();
    _result.Caller_Time = _input.read_longlong();
    _result.CSO_Name = _input.read_string();
    _result.Alarm_Close_Time = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_ITPT_WO _vis_value) {
    _output.write_string((java.lang.String)_vis_value.Work_Order_ID);
    _output.write_string((java.lang.String)_vis_value.Parent_Work_Order_ID);
    _output.write_short((short)_vis_value.Work_Order_Hierarchy);
    _output.write_string((java.lang.String)_vis_value.Status);
    _output.write_longlong((long)_vis_value.Status_Time);
    _output.write_string((java.lang.String)_vis_value.Equipment_Code);
    _output.write_string((java.lang.String)_vis_value.Location_Code);
    _output.write_string((java.lang.String)_vis_value.Reported_Failure_Class);
    _output.write_string((java.lang.String)_vis_value.Reported_Problem_Code);
    _output.write_string((java.lang.String)_vis_value.Failure_Class);
    _output.write_string((java.lang.String)_vis_value.Problem_Code);
    _output.write_string((java.lang.String)_vis_value.WO_Description);
    _output.write_string((java.lang.String)_vis_value.Alarm_ID);
    _output.write_string((java.lang.String)_vis_value.Remarks);
    _output.write_longlong((long)_vis_value.Problem_Occurred_Time);
    _output.write_string((java.lang.String)_vis_value.Contractor_ID);
    _output.write_short((short)_vis_value.Work_Order_Priority);
    _output.write_long((int)_vis_value.Fault_Onsite_Indicator);
    _output.write_string((java.lang.String)_vis_value.Caller_Name);
    _output.write_string((java.lang.String)_vis_value.Caller_Contact_No);
    _output.write_longlong((long)_vis_value.Caller_Time);
    _output.write_string((java.lang.String)_vis_value.CSO_Name);
    _output.write_longlong((long)_vis_value.Alarm_Close_Time);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_ITPT_WO _vis_value) {
    any.insert_Streamable(new itransport.UMH_ITPT_WOHolder(_vis_value));
  }

  public static itransport.UMH_ITPT_WO extract (final org.omg.CORBA.Any any) {
    itransport.UMH_ITPT_WO _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_ITPT_WOHolder _vis_holder = new itransport.UMH_ITPT_WOHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.UMH_ITPT_WOHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[23];
          members[0] = new org.omg.CORBA.StructMember("Work_Order_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Parent_Work_Order_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("Work_Order_Hierarchy", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("Status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("Status_Time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("Equipment_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("Location_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("Reported_Failure_Class", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("Reported_Problem_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("Failure_Class", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("Problem_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("WO_Description", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("Alarm_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[13] = new org.omg.CORBA.StructMember("Remarks", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[14] = new org.omg.CORBA.StructMember("Problem_Occurred_Time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[15] = new org.omg.CORBA.StructMember("Contractor_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[16] = new org.omg.CORBA.StructMember("Work_Order_Priority", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[17] = new org.omg.CORBA.StructMember("Fault_Onsite_Indicator", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[18] = new org.omg.CORBA.StructMember("Caller_Name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[19] = new org.omg.CORBA.StructMember("Caller_Contact_No", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[20] = new org.omg.CORBA.StructMember("Caller_Time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[21] = new org.omg.CORBA.StructMember("CSO_Name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[22] = new org.omg.CORBA.StructMember("Alarm_Close_Time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "UMH_ITPT_WO", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_ITPT_WO:1.0";
  }
}
