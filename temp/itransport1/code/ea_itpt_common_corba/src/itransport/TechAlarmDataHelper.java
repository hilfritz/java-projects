package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TechAlarmData
 * <li> <b>Repository Id</b> IDL:itransport/TechAlarmData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TechAlarmData {
  ...
};
 * </pre>
 */
public final class TechAlarmDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TechAlarmData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.TechAlarmData _result = new itransport.TechAlarmData();
    _result.alarmID = _input.read_string();
    _result.equipID = _input.read_string();
    _result.failureClass = _input.read_string();
    _result.alarmCode = _input.read_short();
    _result.detTime = _input.read_longlong();
    _result.status = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TechAlarmData _vis_value) {
    _output.write_string((java.lang.String)_vis_value.alarmID);
    _output.write_string((java.lang.String)_vis_value.equipID);
    _output.write_string((java.lang.String)_vis_value.failureClass);
    _output.write_short((short)_vis_value.alarmCode);
    _output.write_longlong((long)_vis_value.detTime);
    _output.write_short((short)_vis_value.status);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TechAlarmData _vis_value) {
    any.insert_Streamable(new itransport.TechAlarmDataHolder(_vis_value));
  }

  public static itransport.TechAlarmData extract (final org.omg.CORBA.Any any) {
    itransport.TechAlarmData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TechAlarmDataHolder _vis_holder = new itransport.TechAlarmDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.TechAlarmDataHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[6];
          members[0] = new org.omg.CORBA.StructMember("alarmID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("equipID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("failureClass", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("alarmCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("detTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "TechAlarmData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TechAlarmData:1.0";
  }
}
