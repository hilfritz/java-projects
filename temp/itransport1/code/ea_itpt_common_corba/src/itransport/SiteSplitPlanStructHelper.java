package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSplitPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteSplitPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteSplitPlanStruct {
  ...
};
 * </pre>
 */
public final class SiteSplitPlanStructHelper { 
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteSplitPlanStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteSplitPlanStruct _result = new itransport.SiteSplitPlanStruct();
    _result.siteNo = _input.read_ushort();
    _result.dcl = _input.read_ushort();
    _result.allowLateDemands = _input.read_ushort();
    _result.lateDemandThreshold = _input.read_ushort();
    _result.planSeq = itransport.SplitPlanStructSeqHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteSplitPlanStruct _vis_value) {
    _output.write_ushort((short)_vis_value.siteNo);
    _output.write_ushort((short)_vis_value.dcl);
    _output.write_ushort((short)_vis_value.allowLateDemands);
    _output.write_ushort((short)_vis_value.lateDemandThreshold);
    itransport.SplitPlanStructSeqHelper.write(_output, _vis_value.planSeq);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteSplitPlanStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteSplitPlanStructHolder(_vis_value));
  }

  public static itransport.SiteSplitPlanStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteSplitPlanStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteSplitPlanStructHolder _vis_holder = new itransport.SiteSplitPlanStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteSplitPlanStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("siteNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("dcl", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[2] = new org.omg.CORBA.StructMember("allowLateDemands", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[3] = new org.omg.CORBA.StructMember("lateDemandThreshold", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[4] = new org.omg.CORBA.StructMember("planSeq", itransport.SplitPlanStructSeqHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "SiteSplitPlanStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteSplitPlanStruct:1.0";
  }
}
