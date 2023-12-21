package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EmasTechAlarmDescStruct
 * <li> <b>Repository Id</b> IDL:itransport/EmasTechAlarmDescStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EmasTechAlarmDescStruct {
  ...
};
 * </pre>
 */
public final class EmasTechAlarmDescStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EmasTechAlarmDescStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.EmasTechAlarmDescStruct _result = new itransport.EmasTechAlarmDescStruct();
    _result.EQT_TYPE = _input.read_string();
    _result.ALARM_CODE = _input.read_string();
    _result.ALARM_DESC = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EmasTechAlarmDescStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.EQT_TYPE);
    _output.write_string((java.lang.String)_vis_value.ALARM_CODE);
    _output.write_string((java.lang.String)_vis_value.ALARM_DESC);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EmasTechAlarmDescStruct _vis_value) {
    any.insert_Streamable(new itransport.EmasTechAlarmDescStructHolder(_vis_value));
  }

  public static itransport.EmasTechAlarmDescStruct extract (final org.omg.CORBA.Any any) {
    itransport.EmasTechAlarmDescStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EmasTechAlarmDescStructHolder _vis_holder = new itransport.EmasTechAlarmDescStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.EmasTechAlarmDescStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[3];
          members[0] = new org.omg.CORBA.StructMember("EQT_TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("ALARM_CODE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("ALARM_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "EmasTechAlarmDescStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EmasTechAlarmDescStruct:1.0";
  }
}
