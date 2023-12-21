package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSignalGroupStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteSignalGroupStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteSignalGroupStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteSignalGroupStatusStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteSignalGroupStatusStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteSignalGroupStatusStruct _result = new itransport.SiteSignalGroupStatusStruct();
    _result.siteId = _input.read_ushort();
    _result.signalGroupData = _input.read_ulong();
    _result.phaseDemands = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteSignalGroupStatusStruct _vis_value) {
    _output.write_ushort((short)_vis_value.siteId);
    _output.write_ulong((int)_vis_value.signalGroupData);
    _output.write_octet((byte)_vis_value.phaseDemands);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteSignalGroupStatusStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteSignalGroupStatusStructHolder(_vis_value));
  }

  public static itransport.SiteSignalGroupStatusStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteSignalGroupStatusStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteSignalGroupStatusStructHolder _vis_holder = new itransport.SiteSignalGroupStatusStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteSignalGroupStatusStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("siteId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("signalGroupData", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ulong), null);
          members[2] = new org.omg.CORBA.StructMember("phaseDemands", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "SiteSignalGroupStatusStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteSignalGroupStatusStruct:1.0";
  }
}
