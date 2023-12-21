package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JEyeCamInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/JEyeCamInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct JEyeCamInfoStruct {
  ...
};
 * </pre>
 */
public final class JEyeCamInfoStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.JEyeCamInfoStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.JEyeCamInfoStruct _result = new itransport.JEyeCamInfoStruct();
    _result.EQT_ID = _input.read_string();
    _result.EQT_NAME = _input.read_string();
    _result.LOC_DESC = _input.read_string();
    _result.ATC_ID = _input.read_string();
    _result.ZONE_ID = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.JEyeCamInfoStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.EQT_ID);
    _output.write_string((java.lang.String)_vis_value.EQT_NAME);
    _output.write_string((java.lang.String)_vis_value.LOC_DESC);
    _output.write_string((java.lang.String)_vis_value.ATC_ID);
    _output.write_octet((byte)_vis_value.ZONE_ID);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.JEyeCamInfoStruct _vis_value) {
    any.insert_Streamable(new itransport.JEyeCamInfoStructHolder(_vis_value));
  }

  public static itransport.JEyeCamInfoStruct extract (final org.omg.CORBA.Any any) {
    itransport.JEyeCamInfoStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.JEyeCamInfoStructHolder _vis_holder = new itransport.JEyeCamInfoStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.JEyeCamInfoStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("EQT_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("EQT_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("LOC_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("ATC_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("ZONE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "JEyeCamInfoStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/JEyeCamInfoStruct:1.0";
  }
}
