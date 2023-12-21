package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TTDThresholdStruct
 * <li> <b>Repository Id</b> IDL:itransport/TTDThresholdStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TTDThresholdStruct {
  ...
};
 * </pre>
 */
public final class TTDThresholdStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TTDThresholdStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.TTDThresholdStruct _result = new itransport.TTDThresholdStruct();
    _result.EQT_ID = _input.read_string();
    _result.LOC_DESC = _input.read_string();
    final int $length14 = _input.read_long();
    _result.TTT_LIST = new itransport.TTThresholdStruct[$length14];
    for (int $counter15 = 0; $counter15 < $length14; $counter15++) {
    _result.TTT_LIST[$counter15] = itransport.TTThresholdStructHelper.read(_input);
    }
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TTDThresholdStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.EQT_ID);
    _output.write_string((java.lang.String)_vis_value.LOC_DESC);
    if(_vis_value.TTT_LIST == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.TTT_LIST.length);
    for (int $counter16 = 0;  $counter16 < _vis_value.TTT_LIST.length; $counter16++) {
    if (_vis_value.TTT_LIST[$counter16] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.TTThresholdStructHelper.write(_output, _vis_value.TTT_LIST[$counter16]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TTDThresholdStruct _vis_value) {
    any.insert_Streamable(new itransport.TTDThresholdStructHolder(_vis_value));
  }

  public static itransport.TTDThresholdStruct extract (final org.omg.CORBA.Any any) {
    itransport.TTDThresholdStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TTDThresholdStructHolder _vis_holder = new itransport.TTDThresholdStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.TTDThresholdStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("EQT_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("LOC_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("TTT_LIST", _orb().create_sequence_tc(0, itransport.TTThresholdStructHelper.type()), null);
          _type = _orb().create_struct_tc(id(), "TTDThresholdStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TTDThresholdStruct:1.0";
  }
}
