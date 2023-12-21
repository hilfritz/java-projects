package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structGlideAlarm
 * <li> <b>Repository Id</b> IDL:itransport/structGlideAlarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structGlideAlarm {
  ...
};
 * </pre>
 */
public final class structGlideAlarmHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structGlideAlarm read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structGlideAlarm _result = new itransport.structGlideAlarm();
    _result.alarm_id = _input.read_string();
    _result.node_id = _input.read_long();
    _result.start_date = _input.read_longlong();
    _result.end_date = _input.read_longlong();
    _result.status = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structGlideAlarm _vis_value) {
    _output.write_string((java.lang.String)_vis_value.alarm_id);
    _output.write_long((int)_vis_value.node_id);
    _output.write_longlong((long)_vis_value.start_date);
    _output.write_longlong((long)_vis_value.end_date);
    _output.write_long((int)_vis_value.status);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structGlideAlarm _vis_value) {
    any.insert_Streamable(new itransport.structGlideAlarmHolder(_vis_value));
  }

  public static itransport.structGlideAlarm extract (final org.omg.CORBA.Any any) {
    itransport.structGlideAlarm _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structGlideAlarmHolder _vis_holder = new itransport.structGlideAlarmHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structGlideAlarmHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[5];
          members[0] = new org.omg.CORBA.StructMember("alarm_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("node_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("start_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("end_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[4] = new org.omg.CORBA.StructMember("status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "structGlideAlarm", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structGlideAlarm:1.0";
  }
}
