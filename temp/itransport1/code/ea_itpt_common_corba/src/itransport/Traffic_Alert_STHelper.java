package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_ST
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Traffic_Alert_ST {
  ...
};
 * </pre>
 */
public final class Traffic_Alert_STHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Traffic_Alert_ST read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.Traffic_Alert_ST _result = new itransport.Traffic_Alert_ST();
    _result.alert_id = _input.read_string();
    _result.userId = _input.read_string();
    _result.detectDate = _input.read_longlong();
    _result.zoneId = _input.read_octet();
    _result.ackDate = _input.read_longlong();
    _result.equipmentId = _input.read_string();
    _result.laneAffected = _input.read_string();
    _result.alertCode = _input.read_string();
    _result.alertDescription = _input.read_string();
    _result.incidentType = _input.read_string();
    _result.qualif = _input.read_char();
    _result.tunnelID = _input.read_string();
    _result.roadName = _input.read_string();
    _result.km_mark = _input.read_float();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Traffic_Alert_ST _vis_value) {
    _output.write_string((java.lang.String)_vis_value.alert_id);
    _output.write_string((java.lang.String)_vis_value.userId);
    _output.write_longlong((long)_vis_value.detectDate);
    _output.write_octet((byte)_vis_value.zoneId);
    _output.write_longlong((long)_vis_value.ackDate);
    _output.write_string((java.lang.String)_vis_value.equipmentId);
    _output.write_string((java.lang.String)_vis_value.laneAffected);
    _output.write_string((java.lang.String)_vis_value.alertCode);
    _output.write_string((java.lang.String)_vis_value.alertDescription);
    _output.write_string((java.lang.String)_vis_value.incidentType);
    _output.write_char((char)_vis_value.qualif);
    _output.write_string((java.lang.String)_vis_value.tunnelID);
    _output.write_string((java.lang.String)_vis_value.roadName);
    _output.write_float((float)_vis_value.km_mark);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Traffic_Alert_ST _vis_value) {
    any.insert_Streamable(new itransport.Traffic_Alert_STHolder(_vis_value));
  }

  public static itransport.Traffic_Alert_ST extract (final org.omg.CORBA.Any any) {
    itransport.Traffic_Alert_ST _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Traffic_Alert_STHolder _vis_holder = new itransport.Traffic_Alert_STHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.Traffic_Alert_STHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[14];
          members[0] = new org.omg.CORBA.StructMember("alert_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("userId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("detectDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("zoneId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[4] = new org.omg.CORBA.StructMember("ackDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("equipmentId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("laneAffected", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("alertCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("alertDescription", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("incidentType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("qualif", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_char), null);
          members[11] = new org.omg.CORBA.StructMember("tunnelID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("roadName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[13] = new org.omg.CORBA.StructMember("km_mark", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          _type = _orb().create_struct_tc(id(), "Traffic_Alert_ST", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Traffic_Alert_ST:1.0";
  }
}
