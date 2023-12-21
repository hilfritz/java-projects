package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideSaDetMappingStruct
 * <li> <b>Repository Id</b> IDL:itransport/GlideSaDetMappingStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GlideSaDetMappingStruct {
  ...
};
 * </pre>
 */
public final class GlideSaDetMappingStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.GlideSaDetMappingStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.GlideSaDetMappingStruct _result = new itransport.GlideSaDetMappingStruct();
    _result.REGION = _input.read_string();
    _result.SITE_ID = _input.read_long();
    _result.DET_ID = _input.read_short();
    _result.SA = _input.read_short();
    _result.LINK_ID = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.GlideSaDetMappingStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.REGION);
    _output.write_long((int)_vis_value.SITE_ID);
    _output.write_short((short)_vis_value.DET_ID);
    _output.write_short((short)_vis_value.SA);
    _output.write_long((int)_vis_value.LINK_ID);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.GlideSaDetMappingStruct _vis_value) {
    any.insert_Streamable(new itransport.GlideSaDetMappingStructHolder(_vis_value));
  }

  public static itransport.GlideSaDetMappingStruct extract (final org.omg.CORBA.Any any) {
    itransport.GlideSaDetMappingStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GlideSaDetMappingStructHolder _vis_holder = new itransport.GlideSaDetMappingStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.GlideSaDetMappingStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("REGION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("SITE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("DET_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("SA", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("LINK_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "GlideSaDetMappingStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GlideSaDetMappingStruct:1.0";
  }
}
