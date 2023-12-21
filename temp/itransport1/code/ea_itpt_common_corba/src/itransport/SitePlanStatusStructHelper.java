package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePlanStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SitePlanStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SitePlanStatusStruct {
  ...
};
 * </pre>
 */
public final class SitePlanStatusStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SitePlanStatusStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SitePlanStatusStruct _result = new itransport.SitePlanStatusStruct();
    _result.siteId = _input.read_ushort();
    _result.planNos = _input.read_octet();
    _result.specialFacilities = _input.read_octet();
    _result.locks = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SitePlanStatusStruct _vis_value) {
    _output.write_ushort((short)_vis_value.siteId);
    _output.write_octet((byte)_vis_value.planNos);
    _output.write_octet((byte)_vis_value.specialFacilities);
    _output.write_octet((byte)_vis_value.locks);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SitePlanStatusStruct _vis_value) {
    any.insert_Streamable(new itransport.SitePlanStatusStructHolder(_vis_value));
  }

  public static itransport.SitePlanStatusStruct extract (final org.omg.CORBA.Any any) {
    itransport.SitePlanStatusStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SitePlanStatusStructHolder _vis_holder = new itransport.SitePlanStatusStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SitePlanStatusStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("siteId", itransport.WordHelper.type(), null);
          members[1] = new org.omg.CORBA.StructMember("planNos", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[2] = new org.omg.CORBA.StructMember("specialFacilities", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[3] = new org.omg.CORBA.StructMember("locks", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "SitePlanStatusStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SitePlanStatusStruct:1.0";
  }
}
