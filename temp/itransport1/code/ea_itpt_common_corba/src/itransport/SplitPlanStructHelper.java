package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SplitPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SplitPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SplitPlanStruct {
  ...
};
 * </pre>
 */
public final class SplitPlanStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SplitPlanStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SplitPlanStruct _result = new itransport.SplitPlanStruct();
    _result.planNo = _input.read_ushort();
    _result.flags = _input.read_octet();
    final int $length77 = _input.read_long();
    _result.phaseSeq = new itransport.PhaseSplitDetailStruct[$length77];
    for (int $counter78 = 0; $counter78 < $length77; $counter78++) {
    _result.phaseSeq[$counter78] = itransport.PhaseSplitDetailStructHelper.read(_input);
    }
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SplitPlanStruct _vis_value) {
    _output.write_ushort((short)_vis_value.planNo);
    _output.write_octet((byte)_vis_value.flags);
    if(_vis_value.phaseSeq == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.phaseSeq.length);
    for (int $counter79 = 0;  $counter79 < _vis_value.phaseSeq.length; $counter79++) {
    if (_vis_value.phaseSeq[$counter79] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.PhaseSplitDetailStructHelper.write(_output, _vis_value.phaseSeq[$counter79]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SplitPlanStruct _vis_value) {
    any.insert_Streamable(new itransport.SplitPlanStructHolder(_vis_value));
  }

  public static itransport.SplitPlanStruct extract (final org.omg.CORBA.Any any) {
    itransport.SplitPlanStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SplitPlanStructHolder _vis_holder = new itransport.SplitPlanStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SplitPlanStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("planNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("flags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[2] = new org.omg.CORBA.StructMember("phaseSeq", _orb().create_sequence_tc(0, itransport.PhaseSplitDetailStructHelper.type()), null);
          _type = _orb().create_struct_tc(id(), "SplitPlanStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SplitPlanStruct:1.0";
  }
}
