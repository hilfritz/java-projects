package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePhaseStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SitePhaseStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SitePhaseStatusStruct {
  ...
};
 * </pre>
 */
public final class SitePhaseStatusStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SitePhaseStatusStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SitePhaseStatusStruct _result = new itransport.SitePhaseStatusStruct();
    _result.siteId = _input.read_ushort();
    _result.phaseData = _input.read_ushort();
    _result.phaseTimes = _input.read_ushort();
    _result.phaseSts = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SitePhaseStatusStruct _vis_value) {
    _output.write_ushort((short)_vis_value.siteId);
    _output.write_ushort((short)_vis_value.phaseData);
    _output.write_ushort((short)_vis_value.phaseTimes);
    _output.write_ushort((short)_vis_value.phaseSts);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SitePhaseStatusStruct _vis_value) {
    any.insert_Streamable(new itransport.SitePhaseStatusStructHolder(_vis_value));
  }

  public static itransport.SitePhaseStatusStruct extract (final org.omg.CORBA.Any any) {
    itransport.SitePhaseStatusStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SitePhaseStatusStructHolder _vis_holder = new itransport.SitePhaseStatusStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SitePhaseStatusStructHelper.read(any.create_input_stream());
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
          members[1] = new org.omg.CORBA.StructMember("phaseData", itransport.WordHelper.type(), null);
          members[2] = new org.omg.CORBA.StructMember("phaseTimes", itransport.WordHelper.type(), null);
          members[3] = new org.omg.CORBA.StructMember("phaseSts", itransport.WordHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "SitePhaseStatusStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SitePhaseStatusStruct:1.0";
  }
}
