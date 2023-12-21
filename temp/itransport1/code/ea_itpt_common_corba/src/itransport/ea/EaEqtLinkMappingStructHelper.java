package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EaEqtLinkMappingStruct
 * <li> <b>Repository Id</b> IDL:itransport/ea/EaEqtLinkMappingStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EaEqtLinkMappingStruct {
  ...
};
 * </pre>
 */
public final class EaEqtLinkMappingStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.EaEqtLinkMappingStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ea.EaEqtLinkMappingStruct _result = new itransport.ea.EaEqtLinkMappingStruct();
    _result.EQT_ID = _input.read_string();
    _result.LINK_ID = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.EaEqtLinkMappingStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.EQT_ID);
    _output.write_long((int)_vis_value.LINK_ID);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.EaEqtLinkMappingStruct _vis_value) {
    any.insert_Streamable(new itransport.ea.EaEqtLinkMappingStructHolder(_vis_value));
  }

  public static itransport.ea.EaEqtLinkMappingStruct extract (final org.omg.CORBA.Any any) {
    itransport.ea.EaEqtLinkMappingStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.EaEqtLinkMappingStructHolder _vis_holder = new itransport.ea.EaEqtLinkMappingStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ea.EaEqtLinkMappingStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("EQT_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("LINK_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "EaEqtLinkMappingStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/EaEqtLinkMappingStruct:1.0";
  }
}
