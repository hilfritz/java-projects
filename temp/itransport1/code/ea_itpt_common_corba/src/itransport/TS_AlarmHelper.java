package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/ts_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TS_Alarm
 * <li> <b>Repository Id</b> IDL:itransport/TS_Alarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TS_Alarm {
  ...
};
 * </pre>
 */
public final class TS_AlarmHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TS_Alarm read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.TS_Alarm _result = new itransport.TS_Alarm();
    _result.sendingDate = _input.read_longlong();
    _result.triggeringDate = _input.read_longlong();
    _result.classID = _input.read_string();
    _result.instanceID = _input.read_string();
    _result.attributeCode = _input.read_string();
    _result.attributeValue = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TS_Alarm _vis_value) {
    _output.write_longlong((long)_vis_value.sendingDate);
    _output.write_longlong((long)_vis_value.triggeringDate);
    _output.write_string((java.lang.String)_vis_value.classID);
    _output.write_string((java.lang.String)_vis_value.instanceID);
    _output.write_string((java.lang.String)_vis_value.attributeCode);
    _output.write_short((short)_vis_value.attributeValue);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TS_Alarm _vis_value) {
    any.insert_Streamable(new itransport.TS_AlarmHolder(_vis_value));
  }

  public static itransport.TS_Alarm extract (final org.omg.CORBA.Any any) {
    itransport.TS_Alarm _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TS_AlarmHolder _vis_holder = new itransport.TS_AlarmHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.TS_AlarmHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("sendingDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("triggeringDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("classID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("instanceID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("attributeCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("attributeValue", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "TS_Alarm", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TS_Alarm:1.0";
  }
}
