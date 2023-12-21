package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SOS_Status
 * <li> <b>Repository Id</b> IDL:itransport/SOS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SOS_Status {
  ...
};
 * </pre>
 */
public final class SOS_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SOS_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SOS_Status _result = new itransport.SOS_Status();
    _result.stat = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SOS_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.stat);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SOS_Status _vis_value) {
    any.insert_Streamable(new itransport.SOS_StatusHolder(_vis_value));
  }

  public static itransport.SOS_Status extract (final org.omg.CORBA.Any any) {
    itransport.SOS_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SOS_StatusHolder _vis_holder = new itransport.SOS_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SOS_StatusHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[1];
          members[0] = new org.omg.CORBA.StructMember("stat", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "SOS_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SOS_Status:1.0";
  }
}
