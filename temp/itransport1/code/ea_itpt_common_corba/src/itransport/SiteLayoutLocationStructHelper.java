package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutLocationStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutLocationStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutLocationStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutLocationStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteLayoutLocationStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteLayoutLocationStruct _result = new itransport.SiteLayoutLocationStruct();
    _result.suburb = _input.read_string();
    _result.division = _input.read_string();
    _result.mapRef = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteLayoutLocationStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.suburb);
    _output.write_string((java.lang.String)_vis_value.division);
    _output.write_string((java.lang.String)_vis_value.mapRef);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteLayoutLocationStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteLayoutLocationStructHolder(_vis_value));
  }

  public static itransport.SiteLayoutLocationStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteLayoutLocationStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteLayoutLocationStructHolder _vis_holder = new itransport.SiteLayoutLocationStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteLayoutLocationStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("suburb", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("division", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("mapRef", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "SiteLayoutLocationStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteLayoutLocationStruct:1.0";
  }
}
