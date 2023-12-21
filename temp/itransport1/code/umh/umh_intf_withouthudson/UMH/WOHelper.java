package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::WO
 * <li> <b>Repository Id</b> IDL:UMH/WO:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct WO {
  ...
};
 * </pre>
 */
public final class WOHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.WO read (final org.omg.CORBA.portable.InputStream _input) {
    final UMH.WO _result = new UMH.WO();
    _result.WOID = _input.read_string();
    _result.ParentWOID = _input.read_string();
    _result.WOHierarchy = _input.read_short();
    _result.Status = _input.read_string();
    _result.StatusTime = _input.read_longlong();
    _result.EqptCode = _input.read_string();
    _result.LocCode = _input.read_string();
    _result.RptFailureClass = _input.read_string();
    _result.RptProblemCode = _input.read_string();
    _result.FailureClass = _input.read_string();
    _result.ProblemCode = _input.read_string();
    _result.WODesc = _input.read_string();
    _result.AlarmID = _input.read_string();
    _result.Remarks = _input.read_string();
    _result.ProblemOccuredTime = _input.read_longlong();
    _result.ContractorID = _input.read_string();
    _result.WOPriority = _input.read_short();
    _result.FaultOnsiteIndicator = _input.read_long();
    _result.Caller_Name = _input.read_string();
    _result.Caller_Contact_No = _input.read_string();
    _result.Caller_Time = _input.read_longlong();
    _result.CSO_Name = _input.read_string();
    _result.Alarm_Close_Time = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.WO _vis_value) {
    _output.write_string((java.lang.String)_vis_value.WOID);
    _output.write_string((java.lang.String)_vis_value.ParentWOID);
    _output.write_short((short)_vis_value.WOHierarchy);
    _output.write_string((java.lang.String)_vis_value.Status);
    _output.write_longlong((long)_vis_value.StatusTime);
    _output.write_string((java.lang.String)_vis_value.EqptCode);
    _output.write_string((java.lang.String)_vis_value.LocCode);
    _output.write_string((java.lang.String)_vis_value.RptFailureClass);
    _output.write_string((java.lang.String)_vis_value.RptProblemCode);
    _output.write_string((java.lang.String)_vis_value.FailureClass);
    _output.write_string((java.lang.String)_vis_value.ProblemCode);
    _output.write_string((java.lang.String)_vis_value.WODesc);
    _output.write_string((java.lang.String)_vis_value.AlarmID);
    _output.write_string((java.lang.String)_vis_value.Remarks);
    _output.write_longlong((long)_vis_value.ProblemOccuredTime);
    _output.write_string((java.lang.String)_vis_value.ContractorID);
    _output.write_short((short)_vis_value.WOPriority);
    _output.write_long((int)_vis_value.FaultOnsiteIndicator);
    _output.write_string((java.lang.String)_vis_value.Caller_Name);
    _output.write_string((java.lang.String)_vis_value.Caller_Contact_No);
    _output.write_longlong((long)_vis_value.Caller_Time);
    _output.write_string((java.lang.String)_vis_value.CSO_Name);
    _output.write_longlong((long)_vis_value.Alarm_Close_Time);
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.WO _vis_value) {
    any.insert_Streamable(new UMH.WOHolder(_vis_value));
  }

  public static UMH.WO extract (final org.omg.CORBA.Any any) {
    UMH.WO _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.WOHolder _vis_holder = new UMH.WOHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = UMH.WOHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("WOID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("ParentWOID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("WOHierarchy", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("Status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("StatusTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("EqptCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("LocCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("RptFailureClass", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("RptProblemCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("FailureClass", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("ProblemCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("WODesc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("AlarmID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[13] = new org.omg.CORBA.StructMember("Remarks", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[14] = new org.omg.CORBA.StructMember("ProblemOccuredTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[15] = new org.omg.CORBA.StructMember("ContractorID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[16] = new org.omg.CORBA.StructMember("WOPriority", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[17] = new org.omg.CORBA.StructMember("FaultOnsiteIndicator", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[18] = new org.omg.CORBA.StructMember("Caller_Name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[19] = new org.omg.CORBA.StructMember("Caller_Contact_No", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[20] = new org.omg.CORBA.StructMember("Caller_Time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[21] = new org.omg.CORBA.StructMember("CSO_Name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[22] = new org.omg.CORBA.StructMember("Alarm_Close_Time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "WO", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/WO:1.0";
  }
}
