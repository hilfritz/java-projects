package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteInventStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteInventStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteInventStruct {
  ...
};
 * </pre>
 */
public final class SiteInventStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteInventStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteInventStruct _result = new itransport.SiteInventStruct();
    _result.siteId = _input.read_ushort();
    _result.mapRef = _input.read_string();
    _result.lineId = _input.read_string();
    _result.controllerType = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteInventStruct _vis_value) {
    _output.write_ushort((short)_vis_value.siteId);
    _output.write_string((java.lang.String)_vis_value.mapRef);
    _output.write_string((java.lang.String)_vis_value.lineId);
    _output.write_string((java.lang.String)_vis_value.controllerType);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteInventStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteInventStructHolder(_vis_value));
  }

  public static itransport.SiteInventStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteInventStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteInventStructHolder _vis_holder = new itransport.SiteInventStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteInventStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("siteId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("mapRef", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("lineId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("controllerType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "SiteInventStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteInventStruct:1.0";
  }
}
