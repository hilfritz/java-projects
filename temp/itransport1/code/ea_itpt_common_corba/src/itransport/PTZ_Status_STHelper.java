package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PTZ_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/PTZ_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PTZ_Status_ST {
  ...
};
 * </pre>
 */
public final class PTZ_Status_STHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PTZ_Status_ST read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.PTZ_Status_ST _result = new itransport.PTZ_Status_ST();
    _result.Locked = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PTZ_Status_ST _vis_value) {
    _output.write_short((short)_vis_value.Locked);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PTZ_Status_ST _vis_value) {
    any.insert_Streamable(new itransport.PTZ_Status_STHolder(_vis_value));
  }

  public static itransport.PTZ_Status_ST extract (final org.omg.CORBA.Any any) {
    itransport.PTZ_Status_ST _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PTZ_Status_STHolder _vis_holder = new itransport.PTZ_Status_STHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.PTZ_Status_STHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("Locked", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "PTZ_Status_ST", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PTZ_Status_ST:1.0";
  }
}
