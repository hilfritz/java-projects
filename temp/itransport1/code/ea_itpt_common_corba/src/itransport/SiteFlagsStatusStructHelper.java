package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteFlagsStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteFlagsStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteFlagsStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteFlagsStatusStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteFlagsStatusStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteFlagsStatusStruct _result = new itransport.SiteFlagsStatusStruct();
    _result.siteId = _input.read_ushort();
    _result.xsfFlags = _input.read_ushort();
    _result.mssFlags = _input.read_ushort();
    _result.rsfFlags = _input.read_ushort();
    _result.zFlags = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteFlagsStatusStruct _vis_value) {
    _output.write_ushort((short)_vis_value.siteId);
    _output.write_ushort((short)_vis_value.xsfFlags);
    _output.write_ushort((short)_vis_value.mssFlags);
    _output.write_ushort((short)_vis_value.rsfFlags);
    _output.write_octet((byte)_vis_value.zFlags);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteFlagsStatusStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteFlagsStatusStructHolder(_vis_value));
  }

  public static itransport.SiteFlagsStatusStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteFlagsStatusStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteFlagsStatusStructHolder _vis_holder = new itransport.SiteFlagsStatusStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteFlagsStatusStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("siteId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("xsfFlags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[2] = new org.omg.CORBA.StructMember("mssFlags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[3] = new org.omg.CORBA.StructMember("rsfFlags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[4] = new org.omg.CORBA.StructMember("zFlags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "SiteFlagsStatusStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteFlagsStatusStruct:1.0";
  }
}
