package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structGlideAlarmDissem
 * <li> <b>Repository Id</b> IDL:itransport/structGlideAlarmDissem:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structGlideAlarmDissem {
  ...
};
 * </pre>
 */
public final class structGlideAlarmDissemHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structGlideAlarmDissem read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structGlideAlarmDissem _result = new itransport.structGlideAlarmDissem();
    _result.alarm_id = _input.read_string();
    _result.node_id = _input.read_long();
    _result.start_date = _input.read_longlong();
    _result.end_date = _input.read_longlong();
    _result.status = _input.read_long();
    _result.x_coor = _input.read_double();
    _result.y_coor = _input.read_double();
    _result.road_name = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structGlideAlarmDissem _vis_value) {
    _output.write_string((java.lang.String)_vis_value.alarm_id);
    _output.write_long((int)_vis_value.node_id);
    _output.write_longlong((long)_vis_value.start_date);
    _output.write_longlong((long)_vis_value.end_date);
    _output.write_long((int)_vis_value.status);
    _output.write_double((double)_vis_value.x_coor);
    _output.write_double((double)_vis_value.y_coor);
    _output.write_string((java.lang.String)_vis_value.road_name);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structGlideAlarmDissem _vis_value) {
    any.insert_Streamable(new itransport.structGlideAlarmDissemHolder(_vis_value));
  }

  public static itransport.structGlideAlarmDissem extract (final org.omg.CORBA.Any any) {
    itransport.structGlideAlarmDissem _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structGlideAlarmDissemHolder _vis_holder = new itransport.structGlideAlarmDissemHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structGlideAlarmDissemHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[8];
          members[0] = new org.omg.CORBA.StructMember("alarm_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("node_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("start_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("end_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[4] = new org.omg.CORBA.StructMember("status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[5] = new org.omg.CORBA.StructMember("x_coor", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          members[6] = new org.omg.CORBA.StructMember("y_coor", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          members[7] = new org.omg.CORBA.StructMember("road_name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "structGlideAlarmDissem", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structGlideAlarmDissem:1.0";
  }
}
