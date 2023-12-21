package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPECamInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/KPECamInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct KPECamInfoStruct {
  ...
};
 * </pre>
 */
public final class KPECamInfoStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.KPECamInfoStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.KPECamInfoStruct _result = new itransport.KPECamInfoStruct();
    _result.EQT_ID = _input.read_string();
    _result.LOC_DESC = _input.read_string();
    _result.ADDRESS = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.KPECamInfoStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.EQT_ID);
    _output.write_string((java.lang.String)_vis_value.LOC_DESC);
    _output.write_string((java.lang.String)_vis_value.ADDRESS);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.KPECamInfoStruct _vis_value) {
    any.insert_Streamable(new itransport.KPECamInfoStructHolder(_vis_value));
  }

  public static itransport.KPECamInfoStruct extract (final org.omg.CORBA.Any any) {
    itransport.KPECamInfoStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.KPECamInfoStructHolder _vis_holder = new itransport.KPECamInfoStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.KPECamInfoStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("EQT_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("LOC_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("ADDRESS", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "KPECamInfoStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/KPECamInfoStruct:1.0";
  }
}
