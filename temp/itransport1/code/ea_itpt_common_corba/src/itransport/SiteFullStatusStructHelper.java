package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteFullStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteFullStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteFullStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteFullStatusStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteFullStatusStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteFullStatusStruct _result = new itransport.SiteFullStatusStruct();
    _result.siteId = _input.read_ushort();
    _result.siteSts = _input.read_ushort();
    _result.almFlags = _input.read_ulong();
    _result.detAlmFlags = _input.read_ulong();
    _result.phaseData = _input.read_ushort();
    _result.phaseTimes = _input.read_ushort();
    _result.phaseSts = _input.read_ushort();
    _result.planNos = _input.read_octet();
    _result.specialFacilities = _input.read_octet();
    _result.locks = _input.read_octet();
    _result.xsfFlags = _input.read_ushort();
    _result.mssFlags = _input.read_ushort();
    _result.rsfFlags = _input.read_ushort();
    _result.zFlags = _input.read_octet();
    _result.signalGroupData = _input.read_ulong();
    _result.phaseDemands = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteFullStatusStruct _vis_value) {
    _output.write_ushort((short)_vis_value.siteId);
    _output.write_ushort((short)_vis_value.siteSts);
    _output.write_ulong((int)_vis_value.almFlags);
    _output.write_ulong((int)_vis_value.detAlmFlags);
    _output.write_ushort((short)_vis_value.phaseData);
    _output.write_ushort((short)_vis_value.phaseTimes);
    _output.write_ushort((short)_vis_value.phaseSts);
    _output.write_octet((byte)_vis_value.planNos);
    _output.write_octet((byte)_vis_value.specialFacilities);
    _output.write_octet((byte)_vis_value.locks);
    _output.write_ushort((short)_vis_value.xsfFlags);
    _output.write_ushort((short)_vis_value.mssFlags);
    _output.write_ushort((short)_vis_value.rsfFlags);
    _output.write_octet((byte)_vis_value.zFlags);
    _output.write_ulong((int)_vis_value.signalGroupData);
    _output.write_octet((byte)_vis_value.phaseDemands);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteFullStatusStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteFullStatusStructHolder(_vis_value));
  }

  public static itransport.SiteFullStatusStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteFullStatusStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteFullStatusStructHolder _vis_holder = new itransport.SiteFullStatusStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteFullStatusStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[16];
          members[0] = new org.omg.CORBA.StructMember("siteId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("siteSts", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[2] = new org.omg.CORBA.StructMember("almFlags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ulong), null);
          members[3] = new org.omg.CORBA.StructMember("detAlmFlags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ulong), null);
          members[4] = new org.omg.CORBA.StructMember("phaseData", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[5] = new org.omg.CORBA.StructMember("phaseTimes", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[6] = new org.omg.CORBA.StructMember("phaseSts", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[7] = new org.omg.CORBA.StructMember("planNos", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[8] = new org.omg.CORBA.StructMember("specialFacilities", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[9] = new org.omg.CORBA.StructMember("locks", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[10] = new org.omg.CORBA.StructMember("xsfFlags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[11] = new org.omg.CORBA.StructMember("mssFlags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[12] = new org.omg.CORBA.StructMember("rsfFlags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[13] = new org.omg.CORBA.StructMember("zFlags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[14] = new org.omg.CORBA.StructMember("signalGroupData", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ulong), null);
          members[15] = new org.omg.CORBA.StructMember("phaseDemands", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "SiteFullStatusStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteFullStatusStruct:1.0";
  }
}
