package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EaTechAlarmDescStruct
 * <li> <b>Repository Id</b> IDL:itransport/ea/EaTechAlarmDescStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EaTechAlarmDescStruct {
  ...
};
 * </pre>
 */
public final class EaTechAlarmDescStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.EaTechAlarmDescStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ea.EaTechAlarmDescStruct _result = new itransport.ea.EaTechAlarmDescStruct();
    _result.EQT_TYPE = _input.read_string();
    _result.ALARM_CODE = _input.read_string();
    _result.ALARM_DESC = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.EaTechAlarmDescStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.EQT_TYPE);
    _output.write_string((java.lang.String)_vis_value.ALARM_CODE);
    _output.write_string((java.lang.String)_vis_value.ALARM_DESC);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.EaTechAlarmDescStruct _vis_value) {
    any.insert_Streamable(new itransport.ea.EaTechAlarmDescStructHolder(_vis_value));
  }

  public static itransport.ea.EaTechAlarmDescStruct extract (final org.omg.CORBA.Any any) {
    itransport.ea.EaTechAlarmDescStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.EaTechAlarmDescStructHolder _vis_holder = new itransport.ea.EaTechAlarmDescStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ea.EaTechAlarmDescStructHelper.read(any.create_input_stream());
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
          _type = _orb().create_struct_tc(id(), "EaTechAlarmDescStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/EaTechAlarmDescStruct:1.0";
  }
}
