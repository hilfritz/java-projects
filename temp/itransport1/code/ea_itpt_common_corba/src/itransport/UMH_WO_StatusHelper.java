package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_WO_Status
 * <li> <b>Repository Id</b> IDL:itransport/UMH_WO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_WO_Status {
  ...
};
 * </pre>
 */
public final class UMH_WO_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_WO_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.UMH_WO_Status _result = new itransport.UMH_WO_Status();
    _result.Status_Code = _input.read_string();
    _result.desc = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_WO_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.Status_Code);
    _output.write_string((java.lang.String)_vis_value.desc);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_WO_Status _vis_value) {
    any.insert_Streamable(new itransport.UMH_WO_StatusHolder(_vis_value));
  }

  public static itransport.UMH_WO_Status extract (final org.omg.CORBA.Any any) {
    itransport.UMH_WO_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_WO_StatusHolder _vis_holder = new itransport.UMH_WO_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.UMH_WO_StatusHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[2];
          members[0] = new org.omg.CORBA.StructMember("Status_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "UMH_WO_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_WO_Status:1.0";
  }
}
