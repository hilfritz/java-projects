package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::GenericAlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/GenericAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GenericAlarmOpen {
  ...
};
 * </pre>
 */
public final class GenericAlarmOpenHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.oim.intf.umh.corba.GenericAlarmOpen read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.oim.intf.umh.corba.GenericAlarmOpen _result = new itransport.oim.intf.umh.corba.GenericAlarmOpen();
    _result.RptTime = _input.read_longlong();
    _result.AlarmStartTime = _input.read_longlong();
    _result.AssetCode = _input.read_string();
    _result.RptFailureClass = _input.read_string();
    _result.RptProblemCode = _input.read_string();
    _result.AlarmID = _input.read_string();
    _result.WODesc = _input.read_string();
    _result.Remarks = _input.read_string();
    _result.RptBy = _input.read_string();
    _result.Origin = _input.read_short();
    _result.CallerName = _input.read_string();
    _result.CallerContactNo = _input.read_string();
    _result.CallerTime = _input.read_longlong();
    _result.CSOName = _input.read_string();
    _result.ConfirmFlag = _input.read_boolean();
    _result.WOPriority = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.oim.intf.umh.corba.GenericAlarmOpen _vis_value) {
    _output.write_longlong(_vis_value.RptTime);
    _output.write_longlong(_vis_value.AlarmStartTime);
    _output.write_string(_vis_value.AssetCode);
    _output.write_string(_vis_value.RptFailureClass);
    _output.write_string(_vis_value.RptProblemCode);
    _output.write_string(_vis_value.AlarmID);
    _output.write_string(_vis_value.WODesc);
    _output.write_string(_vis_value.Remarks);
    _output.write_string(_vis_value.RptBy);
    _output.write_short(_vis_value.Origin);
    _output.write_string(_vis_value.CallerName);
    _output.write_string(_vis_value.CallerContactNo);
    _output.write_longlong(_vis_value.CallerTime);
    _output.write_string(_vis_value.CSOName);
    _output.write_boolean(_vis_value.ConfirmFlag);
    _output.write_short(_vis_value.WOPriority);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.oim.intf.umh.corba.GenericAlarmOpen _vis_value) {
    any.insert_Streamable(new itransport.oim.intf.umh.corba.GenericAlarmOpenHolder(_vis_value));
  }

  public static itransport.oim.intf.umh.corba.GenericAlarmOpen extract (final org.omg.CORBA.Any any) {
    itransport.oim.intf.umh.corba.GenericAlarmOpen _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.oim.intf.umh.corba.GenericAlarmOpenHolder _vis_holder = new itransport.oim.intf.umh.corba.GenericAlarmOpenHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.oim.intf.umh.corba.GenericAlarmOpenHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[16];
          members[0] = new org.omg.CORBA.StructMember("RptTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("AlarmStartTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("AssetCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("RptFailureClass", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("RptProblemCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("AlarmID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("WODesc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("Remarks", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("RptBy", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("Origin", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[10] = new org.omg.CORBA.StructMember("CallerName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("CallerContactNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("CallerTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[13] = new org.omg.CORBA.StructMember("CSOName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[14] = new org.omg.CORBA.StructMember("ConfirmFlag", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[15] = new org.omg.CORBA.StructMember("WOPriority", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "GenericAlarmOpen", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/GenericAlarmOpen:1.0";
  }
}
