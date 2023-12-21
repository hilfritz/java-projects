package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_je3_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Tech_Alarm_JEYE
 * <li> <b>Repository Id</b> IDL:itransport/Tech_Alarm_JEYE:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Tech_Alarm_JEYE {
  ...
};
 * </pre>
 */
public final class Tech_Alarm_JEYEHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Tech_Alarm_JEYE read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.Tech_Alarm_JEYE _result = new itransport.Tech_Alarm_JEYE();
    _result.alarm_id = _input.read_string();
    _result.userId = _input.read_string();
    _result.zoneId = _input.read_octet();
    _result.detectDate = _input.read_longlong();
    _result.ackDate = _input.read_longlong();
    _result.clearDate = _input.read_longlong();
    _result.status = _input.read_string();
    _result.equipment_code = _input.read_string();
    _result.failure_class = _input.read_string();
    _result.problem_code = _input.read_string();
    _result.eqt_attribute = _input.read_string();
    _result.desc = _input.read_string();
    _result.UMH_send_flag = _input.read_string();
    _result.report_time = _input.read_longlong();
    _result.work_order_priority = _input.read_octet();
    _result.reported_failure_class = _input.read_string();
    _result.remarks = _input.read_string();
    _result.reported_by = _input.read_string();
    _result.caller_name = _input.read_string();
    _result.caller_contact_no = _input.read_string();
    _result.caller_time = _input.read_longlong();
    _result.cso_name = _input.read_string();
    _result.dup = _input.read_boolean();
    _result.caller_Origin = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Tech_Alarm_JEYE _vis_value) {
    _output.write_string((java.lang.String)_vis_value.alarm_id);
    _output.write_string((java.lang.String)_vis_value.userId);
    _output.write_octet((byte)_vis_value.zoneId);
    _output.write_longlong((long)_vis_value.detectDate);
    _output.write_longlong((long)_vis_value.ackDate);
    _output.write_longlong((long)_vis_value.clearDate);
    _output.write_string((java.lang.String)_vis_value.status);
    _output.write_string((java.lang.String)_vis_value.equipment_code);
    _output.write_string((java.lang.String)_vis_value.failure_class);
    _output.write_string((java.lang.String)_vis_value.problem_code);
    _output.write_string((java.lang.String)_vis_value.eqt_attribute);
    _output.write_string((java.lang.String)_vis_value.desc);
    _output.write_string((java.lang.String)_vis_value.UMH_send_flag);
    _output.write_longlong((long)_vis_value.report_time);
    _output.write_octet((byte)_vis_value.work_order_priority);
    _output.write_string((java.lang.String)_vis_value.reported_failure_class);
    _output.write_string((java.lang.String)_vis_value.remarks);
    _output.write_string((java.lang.String)_vis_value.reported_by);
    _output.write_string((java.lang.String)_vis_value.caller_name);
    _output.write_string((java.lang.String)_vis_value.caller_contact_no);
    _output.write_longlong((long)_vis_value.caller_time);
    _output.write_string((java.lang.String)_vis_value.cso_name);
    _output.write_boolean((boolean)_vis_value.dup);
    _output.write_ushort((short)_vis_value.caller_Origin);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Tech_Alarm_JEYE _vis_value) {
    any.insert_Streamable(new itransport.Tech_Alarm_JEYEHolder(_vis_value));
  }

  public static itransport.Tech_Alarm_JEYE extract (final org.omg.CORBA.Any any) {
    itransport.Tech_Alarm_JEYE _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Tech_Alarm_JEYEHolder _vis_holder = new itransport.Tech_Alarm_JEYEHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.Tech_Alarm_JEYEHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[24];
          members[0] = new org.omg.CORBA.StructMember("alarm_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("userId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("zoneId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[3] = new org.omg.CORBA.StructMember("detectDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[4] = new org.omg.CORBA.StructMember("ackDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("clearDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[6] = new org.omg.CORBA.StructMember("status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("equipment_code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("failure_class", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("problem_code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("eqt_attribute", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("UMH_send_flag", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[13] = new org.omg.CORBA.StructMember("report_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[14] = new org.omg.CORBA.StructMember("work_order_priority", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[15] = new org.omg.CORBA.StructMember("reported_failure_class", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[16] = new org.omg.CORBA.StructMember("remarks", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[17] = new org.omg.CORBA.StructMember("reported_by", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[18] = new org.omg.CORBA.StructMember("caller_name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[19] = new org.omg.CORBA.StructMember("caller_contact_no", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[20] = new org.omg.CORBA.StructMember("caller_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[21] = new org.omg.CORBA.StructMember("cso_name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[22] = new org.omg.CORBA.StructMember("dup", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[23] = new org.omg.CORBA.StructMember("caller_Origin", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          _type = _orb().create_struct_tc(id(), "Tech_Alarm_JEYE", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Tech_Alarm_JEYE:1.0";
  }
}
