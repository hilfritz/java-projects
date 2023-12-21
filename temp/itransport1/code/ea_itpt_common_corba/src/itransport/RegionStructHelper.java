package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionStruct
 * <li> <b>Repository Id</b> IDL:itransport/RegionStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RegionStruct {
  ...
};
 * </pre>
 */
public final class RegionStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RegionStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.RegionStruct _result = new itransport.RegionStruct();
    _result.SITE_ID = _input.read_long();
    _result.SS_NO = _input.read_short();
    _result.REGION_NAME = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RegionStruct _vis_value) {
    _output.write_long((int)_vis_value.SITE_ID);
    _output.write_short((short)_vis_value.SS_NO);
    _output.write_string((java.lang.String)_vis_value.REGION_NAME);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RegionStruct _vis_value) {
    any.insert_Streamable(new itransport.RegionStructHolder(_vis_value));
  }

  public static itransport.RegionStruct extract (final org.omg.CORBA.Any any) {
    itransport.RegionStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RegionStructHolder _vis_holder = new itransport.RegionStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.RegionStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("SITE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("SS_NO", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[2] = new org.omg.CORBA.StructMember("REGION_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "RegionStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RegionStruct:1.0";
  }
}
