package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMASEqtInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/EMASEqtInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EMASEqtInfoStruct {
  ...
};
 * </pre>
 */
public final class EMASEqtInfoStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EMASEqtInfoStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.EMASEqtInfoStruct _result = new itransport.EMASEqtInfoStruct();
    _result.EQT_ID = _input.read_string();
    _result.EQT_NAME = _input.read_string();
    _result.Tagging = _input.read_short();
    _result.comments = _input.read_string();
    _result.EWAY_CODE = _input.read_octet();
    _result.DIR = _input.read_octet();
    _result.KM_MARK = _input.read_float();
    _result.ZONE_ID = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EMASEqtInfoStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.EQT_ID);
    _output.write_string((java.lang.String)_vis_value.EQT_NAME);
    _output.write_short((short)_vis_value.Tagging);
    _output.write_string((java.lang.String)_vis_value.comments);
    _output.write_octet((byte)_vis_value.EWAY_CODE);
    _output.write_octet((byte)_vis_value.DIR);
    _output.write_float((float)_vis_value.KM_MARK);
    _output.write_octet((byte)_vis_value.ZONE_ID);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EMASEqtInfoStruct _vis_value) {
    any.insert_Streamable(new itransport.EMASEqtInfoStructHolder(_vis_value));
  }

  public static itransport.EMASEqtInfoStruct extract (final org.omg.CORBA.Any any) {
    itransport.EMASEqtInfoStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EMASEqtInfoStructHolder _vis_holder = new itransport.EMASEqtInfoStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.EMASEqtInfoStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[8];
          members[0] = new org.omg.CORBA.StructMember("EQT_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("EQT_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("Tagging", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("comments", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("EWAY_CODE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[5] = new org.omg.CORBA.StructMember("DIR", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[6] = new org.omg.CORBA.StructMember("KM_MARK", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[7] = new org.omg.CORBA.StructMember("ZONE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "EMASEqtInfoStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EMASEqtInfoStruct:1.0";
  }
}
