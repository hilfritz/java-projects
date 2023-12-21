package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePlan_Status
 * <li> <b>Repository Id</b> IDL:itransport/SitePlan_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SitePlan_Status {
  ...
};
 * </pre>
 */
public final class SitePlan_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SitePlan_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SitePlan_Status _result = new itransport.SitePlan_Status();
    _result.SITE_ID = _input.read_ushort();
    _result.SPLIT_PLAN_NO = _input.read_short();
    _result.OFFSET_PLAN_NO = _input.read_short();
    _result.LINK_PLAN_NO = _input.read_short();
    _result.CYCLE_TIME = _input.read_short();
    _result.CTL_MODE = _input.read_short();
    _result.SP_LOCKED = _input.read_octet();
    _result.OP_LOCKED = _input.read_octet();
    _result.SS_LOCKS = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SitePlan_Status _vis_value) {
    _output.write_ushort((short)_vis_value.SITE_ID);
    _output.write_short((short)_vis_value.SPLIT_PLAN_NO);
    _output.write_short((short)_vis_value.OFFSET_PLAN_NO);
    _output.write_short((short)_vis_value.LINK_PLAN_NO);
    _output.write_short((short)_vis_value.CYCLE_TIME);
    _output.write_short((short)_vis_value.CTL_MODE);
    _output.write_octet((byte)_vis_value.SP_LOCKED);
    _output.write_octet((byte)_vis_value.OP_LOCKED);
    _output.write_octet((byte)_vis_value.SS_LOCKS);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SitePlan_Status _vis_value) {
    any.insert_Streamable(new itransport.SitePlan_StatusHolder(_vis_value));
  }

  public static itransport.SitePlan_Status extract (final org.omg.CORBA.Any any) {
    itransport.SitePlan_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SitePlan_StatusHolder _vis_holder = new itransport.SitePlan_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SitePlan_StatusHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[9];
          members[0] = new org.omg.CORBA.StructMember("SITE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("SPLIT_PLAN_NO", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[2] = new org.omg.CORBA.StructMember("OFFSET_PLAN_NO", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("LINK_PLAN_NO", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("CYCLE_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[5] = new org.omg.CORBA.StructMember("CTL_MODE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[6] = new org.omg.CORBA.StructMember("SP_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[7] = new org.omg.CORBA.StructMember("OP_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[8] = new org.omg.CORBA.StructMember("SS_LOCKS", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "SitePlan_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SitePlan_Status:1.0";
  }
}
