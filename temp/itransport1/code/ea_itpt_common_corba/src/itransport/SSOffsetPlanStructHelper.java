package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SSOffsetPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SSOffsetPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SSOffsetPlanStruct {
  ...
};
 * </pre>
 */
public final class SSOffsetPlanStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SSOffsetPlanStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SSOffsetPlanStruct _result = new itransport.SSOffsetPlanStruct();
    _result.planNo = _input.read_ushort();
    _result.lclOffset = _input.read_ushort();
    _result.hclOffset = _input.read_ushort();
    _result.interpolate = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SSOffsetPlanStruct _vis_value) {
    _output.write_ushort((short)_vis_value.planNo);
    _output.write_ushort((short)_vis_value.lclOffset);
    _output.write_ushort((short)_vis_value.hclOffset);
    _output.write_octet((byte)_vis_value.interpolate);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SSOffsetPlanStruct _vis_value) {
    any.insert_Streamable(new itransport.SSOffsetPlanStructHolder(_vis_value));
  }

  public static itransport.SSOffsetPlanStruct extract (final org.omg.CORBA.Any any) {
    itransport.SSOffsetPlanStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SSOffsetPlanStructHolder _vis_holder = new itransport.SSOffsetPlanStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SSOffsetPlanStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("planNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("lclOffset", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[2] = new org.omg.CORBA.StructMember("hclOffset", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[3] = new org.omg.CORBA.StructMember("interpolate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "SSOffsetPlanStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SSOffsetPlanStruct:1.0";
  }
}
