package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structAIDTrafficAlert
 * <li> <b>Repository Id</b> IDL:itransport/structAIDTrafficAlert:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structAIDTrafficAlert {
  ...
};
 * </pre>
 */
public final class structAIDTrafficAlertHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structAIDTrafficAlert read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structAIDTrafficAlert _result = new itransport.structAIDTrafficAlert();
    _result.aid_segment_id = _input.read_long();
    _result.det_time = _input.read_longlong();
    _result.eway_flag = _input.read_boolean();
    _result.start_point = _input.read_long();
    _result.end_point = _input.read_long();
    _result.duration = _input.read_short();
    _result.road_name = _input.read_string();
    _result.start_km = _input.read_float();
    _result.end_km = _input.read_float();
    _result.eway_dir = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structAIDTrafficAlert _vis_value) {
    _output.write_long((int)_vis_value.aid_segment_id);
    _output.write_longlong((long)_vis_value.det_time);
    _output.write_boolean((boolean)_vis_value.eway_flag);
    _output.write_long((int)_vis_value.start_point);
    _output.write_long((int)_vis_value.end_point);
    _output.write_short((short)_vis_value.duration);
    _output.write_string((java.lang.String)_vis_value.road_name);
    _output.write_float((float)_vis_value.start_km);
    _output.write_float((float)_vis_value.end_km);
    _output.write_short((short)_vis_value.eway_dir);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structAIDTrafficAlert _vis_value) {
    any.insert_Streamable(new itransport.structAIDTrafficAlertHolder(_vis_value));
  }

  public static itransport.structAIDTrafficAlert extract (final org.omg.CORBA.Any any) {
    itransport.structAIDTrafficAlert _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structAIDTrafficAlertHolder _vis_holder = new itransport.structAIDTrafficAlertHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structAIDTrafficAlertHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[10];
          members[0] = new org.omg.CORBA.StructMember("aid_segment_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("det_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("eway_flag", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[3] = new org.omg.CORBA.StructMember("start_point", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("end_point", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[5] = new org.omg.CORBA.StructMember("duration", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[6] = new org.omg.CORBA.StructMember("road_name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("start_km", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[8] = new org.omg.CORBA.StructMember("end_km", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[9] = new org.omg.CORBA.StructMember("eway_dir", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "structAIDTrafficAlert", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structAIDTrafficAlert:1.0";
  }
}
