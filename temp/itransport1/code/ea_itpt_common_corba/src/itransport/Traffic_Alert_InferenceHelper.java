package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_Inference
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_Inference:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Traffic_Alert_Inference {
  ...
};
 * </pre>
 */
public final class Traffic_Alert_InferenceHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Traffic_Alert_Inference read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.Traffic_Alert_Inference _result = new itransport.Traffic_Alert_Inference();
    _result.alert_id = _input.read_string();
    _result.userId = _input.read_string();
    _result.detectDate = _input.read_longlong();
    _result.zoneId = _input.read_octet();
    _result.ackDate = _input.read_longlong();
    _result.startPoint = _input.read_long();
    _result.endPoint = _input.read_long();
    _result.eway_Flag = _input.read_boolean();
    _result.duration = _input.read_long();
    _result.roadname = _input.read_string();
    _result.segment_id = _input.read_long();
    _result.qualif = _input.read_char();
    _result.start_km_mark = _input.read_float();
    _result.end_km_mark = _input.read_float();
    _result.start_point_desc = _input.read_string();
    _result.end_point_desc = _input.read_string();
    _result.eway_dir = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Traffic_Alert_Inference _vis_value) {
    _output.write_string((java.lang.String)_vis_value.alert_id);
    _output.write_string((java.lang.String)_vis_value.userId);
    _output.write_longlong((long)_vis_value.detectDate);
    _output.write_octet((byte)_vis_value.zoneId);
    _output.write_longlong((long)_vis_value.ackDate);
    _output.write_long((int)_vis_value.startPoint);
    _output.write_long((int)_vis_value.endPoint);
    _output.write_boolean((boolean)_vis_value.eway_Flag);
    _output.write_long((int)_vis_value.duration);
    _output.write_string((java.lang.String)_vis_value.roadname);
    _output.write_long((int)_vis_value.segment_id);
    _output.write_char((char)_vis_value.qualif);
    _output.write_float((float)_vis_value.start_km_mark);
    _output.write_float((float)_vis_value.end_km_mark);
    _output.write_string((java.lang.String)_vis_value.start_point_desc);
    _output.write_string((java.lang.String)_vis_value.end_point_desc);
    _output.write_short((short)_vis_value.eway_dir);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Traffic_Alert_Inference _vis_value) {
    any.insert_Streamable(new itransport.Traffic_Alert_InferenceHolder(_vis_value));
  }

  public static itransport.Traffic_Alert_Inference extract (final org.omg.CORBA.Any any) {
    itransport.Traffic_Alert_Inference _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Traffic_Alert_InferenceHolder _vis_holder = new itransport.Traffic_Alert_InferenceHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.Traffic_Alert_InferenceHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("alert_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("userId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("detectDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("zoneId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[4] = new org.omg.CORBA.StructMember("ackDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("startPoint", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[6] = new org.omg.CORBA.StructMember("endPoint", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[7] = new org.omg.CORBA.StructMember("eway_Flag", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[8] = new org.omg.CORBA.StructMember("duration", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[9] = new org.omg.CORBA.StructMember("roadname", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("segment_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[11] = new org.omg.CORBA.StructMember("qualif", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_char), null);
          members[12] = new org.omg.CORBA.StructMember("start_km_mark", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[13] = new org.omg.CORBA.StructMember("end_km_mark", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[14] = new org.omg.CORBA.StructMember("start_point_desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[15] = new org.omg.CORBA.StructMember("end_point_desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[16] = new org.omg.CORBA.StructMember("eway_dir", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "Traffic_Alert_Inference", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Traffic_Alert_Inference:1.0";
  }
}
