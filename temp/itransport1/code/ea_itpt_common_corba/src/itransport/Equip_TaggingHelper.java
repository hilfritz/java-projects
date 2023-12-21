package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Equip_Tagging
 * <li> <b>Repository Id</b> IDL:itransport/Equip_Tagging:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Equip_Tagging {
  ...
};
 * </pre>
 */
public final class Equip_TaggingHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Equip_Tagging read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.Equip_Tagging _result = new itransport.Equip_Tagging();
    _result.equipID = _input.read_string();
    _result.tagging = _input.read_short();
    _result.comments = _input.read_string();
    _result.userID = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Equip_Tagging _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipID);
    _output.write_short((short)_vis_value.tagging);
    _output.write_string((java.lang.String)_vis_value.comments);
    _output.write_string((java.lang.String)_vis_value.userID);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Equip_Tagging _vis_value) {
    any.insert_Streamable(new itransport.Equip_TaggingHolder(_vis_value));
  }

  public static itransport.Equip_Tagging extract (final org.omg.CORBA.Any any) {
    itransport.Equip_Tagging _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Equip_TaggingHolder _vis_holder = new itransport.Equip_TaggingHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.Equip_TaggingHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("equipID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("tagging", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[2] = new org.omg.CORBA.StructMember("comments", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("userID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "Equip_Tagging", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Equip_Tagging:1.0";
  }
}
