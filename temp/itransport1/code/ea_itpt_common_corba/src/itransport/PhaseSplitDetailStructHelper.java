package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PhaseSplitDetailStruct
 * <li> <b>Repository Id</b> IDL:itransport/PhaseSplitDetailStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PhaseSplitDetailStruct {
  ...
};
 * </pre>
 */
public final class PhaseSplitDetailStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PhaseSplitDetailStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.PhaseSplitDetailStruct _result = new itransport.PhaseSplitDetailStruct();
    _result.phaseId = _input.read_char();
    _result.splitVal = _input.read_ushort();
    _result.features = _input.read_octet();
    _result.nextPhase = _input.read_char();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PhaseSplitDetailStruct _vis_value) {
    _output.write_char((char)_vis_value.phaseId);
    _output.write_ushort((short)_vis_value.splitVal);
    _output.write_octet((byte)_vis_value.features);
    _output.write_char((char)_vis_value.nextPhase);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PhaseSplitDetailStruct _vis_value) {
    any.insert_Streamable(new itransport.PhaseSplitDetailStructHolder(_vis_value));
  }

  public static itransport.PhaseSplitDetailStruct extract (final org.omg.CORBA.Any any) {
    itransport.PhaseSplitDetailStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PhaseSplitDetailStructHolder _vis_holder = new itransport.PhaseSplitDetailStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.PhaseSplitDetailStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("phaseId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_char), null);
          members[1] = new org.omg.CORBA.StructMember("splitVal", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[2] = new org.omg.CORBA.StructMember("features", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[3] = new org.omg.CORBA.StructMember("nextPhase", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_char), null);
          _type = _orb().create_struct_tc(id(), "PhaseSplitDetailStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PhaseSplitDetailStruct:1.0";
  }
}
