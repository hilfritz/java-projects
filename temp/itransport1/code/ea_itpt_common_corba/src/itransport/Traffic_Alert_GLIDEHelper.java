package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_GLIDE
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_GLIDE:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Traffic_Alert_GLIDE {
  ...
};
 * </pre>
 */
public final class Traffic_Alert_GLIDEHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Traffic_Alert_GLIDE read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.Traffic_Alert_GLIDE _result = new itransport.Traffic_Alert_GLIDE();
    _result.alert_id = _input.read_string();
    _result.userId = _input.read_string();
    _result.detectDate = _input.read_longlong();
    _result.zoneId = _input.read_octet();
    _result.ackDate = _input.read_longlong();
    _result.region_Name = _input.read_string();
    _result.ss_No = _input.read_short();
    _result.sa_No = _input.read_short();
    _result.site_Id = _input.read_short();
    _result.dir = _input.read_char();
    _result.duration = _input.read_short();
    _result.minutes_Flag = _input.read_string();
    _result.link_id = _input.read_long();
    _result.roadname = _input.read_string();
    _result.qualif = _input.read_char();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Traffic_Alert_GLIDE _vis_value) {
    _output.write_string((java.lang.String)_vis_value.alert_id);
    _output.write_string((java.lang.String)_vis_value.userId);
    _output.write_longlong((long)_vis_value.detectDate);
    _output.write_octet((byte)_vis_value.zoneId);
    _output.write_longlong((long)_vis_value.ackDate);
    _output.write_string((java.lang.String)_vis_value.region_Name);
    _output.write_short((short)_vis_value.ss_No);
    _output.write_short((short)_vis_value.sa_No);
    _output.write_short((short)_vis_value.site_Id);
    _output.write_char((char)_vis_value.dir);
    _output.write_short((short)_vis_value.duration);
    _output.write_string((java.lang.String)_vis_value.minutes_Flag);
    _output.write_long((int)_vis_value.link_id);
    _output.write_string((java.lang.String)_vis_value.roadname);
    _output.write_char((char)_vis_value.qualif);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Traffic_Alert_GLIDE _vis_value) {
    any.insert_Streamable(new itransport.Traffic_Alert_GLIDEHolder(_vis_value));
  }

  public static itransport.Traffic_Alert_GLIDE extract (final org.omg.CORBA.Any any) {
    itransport.Traffic_Alert_GLIDE _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Traffic_Alert_GLIDEHolder _vis_holder = new itransport.Traffic_Alert_GLIDEHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.Traffic_Alert_GLIDEHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[15];
          members[0] = new org.omg.CORBA.StructMember("alert_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("userId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("detectDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("zoneId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[4] = new org.omg.CORBA.StructMember("ackDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("region_Name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("ss_No", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[7] = new org.omg.CORBA.StructMember("sa_No", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[8] = new org.omg.CORBA.StructMember("site_Id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[9] = new org.omg.CORBA.StructMember("dir", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_char), null);
          members[10] = new org.omg.CORBA.StructMember("duration", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[11] = new org.omg.CORBA.StructMember("minutes_Flag", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("link_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[13] = new org.omg.CORBA.StructMember("roadname", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[14] = new org.omg.CORBA.StructMember("qualif", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_char), null);
          _type = _orb().create_struct_tc(id(), "Traffic_Alert_GLIDE", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Traffic_Alert_GLIDE:1.0";
  }
}
