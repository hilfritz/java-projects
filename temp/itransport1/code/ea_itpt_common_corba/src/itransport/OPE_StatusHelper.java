package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::OPE_Status
 * <li> <b>Repository Id</b> IDL:itransport/OPE_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct OPE_Status {
  ...
};
 * </pre>
 */
public final class OPE_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.OPE_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.OPE_Status _result = new itransport.OPE_Status();
    _result.equipID = _input.read_string();
    _result.opeValue = _input.read_string();
    _result.detectTime = _input.read_longlong();
    _result.zoneId = _input.read_octet();
    _result.unique_id = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.OPE_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipID);
    _output.write_string((java.lang.String)_vis_value.opeValue);
    _output.write_longlong((long)_vis_value.detectTime);
    _output.write_octet((byte)_vis_value.zoneId);
    _output.write_long((int)_vis_value.unique_id);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.OPE_Status _vis_value) {
    any.insert_Streamable(new itransport.OPE_StatusHolder(_vis_value));
  }

  public static itransport.OPE_Status extract (final org.omg.CORBA.Any any) {
    itransport.OPE_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.OPE_StatusHolder _vis_holder = new itransport.OPE_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.OPE_StatusHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("equipID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("opeValue", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("detectTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("zoneId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[4] = new org.omg.CORBA.StructMember("unique_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "OPE_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/OPE_Status:1.0";
  }
}
