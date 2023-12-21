package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LinkPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/LinkPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LinkPlanStruct {
  ...
};
 * </pre>
 */
public final class LinkPlanStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LinkPlanStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.LinkPlanStruct _result = new itransport.LinkPlanStruct();
    _result.PlanNo = _input.read_ushort();
    _result.lcl = _input.read_ushort();
    _result.hcl = _input.read_ushort();
    _result.siteId = _input.read_ushort();
    _result.phaseId = _input.read_char();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LinkPlanStruct _vis_value) {
    _output.write_ushort((short)_vis_value.PlanNo);
    _output.write_ushort((short)_vis_value.lcl);
    _output.write_ushort((short)_vis_value.hcl);
    _output.write_ushort((short)_vis_value.siteId);
    _output.write_char((char)_vis_value.phaseId);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LinkPlanStruct _vis_value) {
    any.insert_Streamable(new itransport.LinkPlanStructHolder(_vis_value));
  }

  public static itransport.LinkPlanStruct extract (final org.omg.CORBA.Any any) {
    itransport.LinkPlanStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LinkPlanStructHolder _vis_holder = new itransport.LinkPlanStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.LinkPlanStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("PlanNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("lcl", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[2] = new org.omg.CORBA.StructMember("hcl", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[3] = new org.omg.CORBA.StructMember("siteId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[4] = new org.omg.CORBA.StructMember("phaseId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_char), null);
          _type = _orb().create_struct_tc(id(), "LinkPlanStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LinkPlanStruct:1.0";
  }
}
