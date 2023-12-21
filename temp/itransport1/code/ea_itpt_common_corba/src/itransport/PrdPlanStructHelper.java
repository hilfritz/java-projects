package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PrdPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/PrdPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PrdPlanStruct {
  ...
};
 * </pre>
 */
public final class PrdPlanStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PrdPlanStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.PrdPlanStruct _result = new itransport.PrdPlanStruct();
    _result.PP_HEADER = itransport.PrdPlanHeaderStructHelper.read(_input);
    final int $length40 = _input.read_long();
    _result.PP_CMD_LIST = new itransport.PPCmdStruct[$length40];
    for (int $counter41 = 0; $counter41 < $length40; $counter41++) {
    _result.PP_CMD_LIST[$counter41] = itransport.PPCmdStructHelper.read(_input);
    }
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PrdPlanStruct _vis_value) {
    if (_vis_value.PP_HEADER == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.PrdPlanHeaderStructHelper.write(_output, _vis_value.PP_HEADER);
    if(_vis_value.PP_CMD_LIST == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.PP_CMD_LIST.length);
    for (int $counter42 = 0;  $counter42 < _vis_value.PP_CMD_LIST.length; $counter42++) {
    if (_vis_value.PP_CMD_LIST[$counter42] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.PPCmdStructHelper.write(_output, _vis_value.PP_CMD_LIST[$counter42]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PrdPlanStruct _vis_value) {
    any.insert_Streamable(new itransport.PrdPlanStructHolder(_vis_value));
  }

  public static itransport.PrdPlanStruct extract (final org.omg.CORBA.Any any) {
    itransport.PrdPlanStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PrdPlanStructHolder _vis_holder = new itransport.PrdPlanStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.PrdPlanStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[2];
          members[0] = new org.omg.CORBA.StructMember("PP_HEADER", itransport.PrdPlanHeaderStructHelper.type(), null);
          members[1] = new org.omg.CORBA.StructMember("PP_CMD_LIST", _orb().create_sequence_tc(0, itransport.PPCmdStructHelper.type()), null);
          _type = _orb().create_struct_tc(id(), "PrdPlanStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PrdPlanStruct:1.0";
  }
}
