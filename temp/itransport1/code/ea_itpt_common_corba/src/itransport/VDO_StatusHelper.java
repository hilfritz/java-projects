package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VDO_Status
 * <li> <b>Repository Id</b> IDL:itransport/VDO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VDO_Status {
  ...
};
 * </pre>
 */
public final class VDO_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.VDO_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.VDO_Status _result = new itransport.VDO_Status();
    _result.stat = _input.read_string();
    _result.Tun_Door_Open = _input.read_long();
    _result.Tagging = _input.read_short();
    _result.comments = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.VDO_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.stat);
    _output.write_long((int)_vis_value.Tun_Door_Open);
    _output.write_short((short)_vis_value.Tagging);
    _output.write_string((java.lang.String)_vis_value.comments);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.VDO_Status _vis_value) {
    any.insert_Streamable(new itransport.VDO_StatusHolder(_vis_value));
  }

  public static itransport.VDO_Status extract (final org.omg.CORBA.Any any) {
    itransport.VDO_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.VDO_StatusHolder _vis_holder = new itransport.VDO_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.VDO_StatusHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[4];
          members[0] = new org.omg.CORBA.StructMember("stat", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Tun_Door_Open", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("Tagging", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("comments", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "VDO_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/VDO_Status:1.0";
  }
}
