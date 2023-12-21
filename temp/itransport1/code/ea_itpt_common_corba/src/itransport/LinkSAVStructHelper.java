package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LinkSAVStruct
 * <li> <b>Repository Id</b> IDL:itransport/LinkSAVStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LinkSAVStruct {
  ...
};
 * </pre>
 */
public final class LinkSAVStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LinkSAVStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.LinkSAVStruct _result = new itransport.LinkSAVStruct();
    _result.linkId = _input.read_long();
    _result.saNo = _input.read_octet();
    _result.saLevelV = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LinkSAVStruct _vis_value) {
    _output.write_long((int)_vis_value.linkId);
    _output.write_octet((byte)_vis_value.saNo);
    _output.write_long((int)_vis_value.saLevelV);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LinkSAVStruct _vis_value) {
    any.insert_Streamable(new itransport.LinkSAVStructHolder(_vis_value));
  }

  public static itransport.LinkSAVStruct extract (final org.omg.CORBA.Any any) {
    itransport.LinkSAVStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LinkSAVStructHolder _vis_holder = new itransport.LinkSAVStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.LinkSAVStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("linkId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("saNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[2] = new org.omg.CORBA.StructMember("saLevelV", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "LinkSAVStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LinkSAVStruct:1.0";
  }
}
