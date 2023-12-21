package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMSALKDataStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMSALKDataStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMSALKDataStruct {
  ...
};
 * </pre>
 */
public final class SMSALKDataStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SMSALKDataStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SMSALKDataStruct _result = new itransport.SMSALKDataStruct();
    _result.siteID = _input.read_ushort();
    _result.salkNo = _input.read_ushort();
    _result.phaseTime = _input.read_octet();
    _result.voteValue = _input.read_octet();
    _result.byte1 = _input.read_octet();
    _result.byte6 = _input.read_octet();
    _result.byte7 = _input.read_octet();
    final int $length117 = _input.read_long();
    _result.laneData = new itransport.SMLaneDataStruct[$length117];
    for (int $counter118 = 0; $counter118 < $length117; $counter118++) {
    _result.laneData[$counter118] = itransport.SMLaneDataStructHelper.read(_input);
    }
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SMSALKDataStruct _vis_value) {
    _output.write_ushort((short)_vis_value.siteID);
    _output.write_ushort((short)_vis_value.salkNo);
    _output.write_octet((byte)_vis_value.phaseTime);
    _output.write_octet((byte)_vis_value.voteValue);
    _output.write_octet((byte)_vis_value.byte1);
    _output.write_octet((byte)_vis_value.byte6);
    _output.write_octet((byte)_vis_value.byte7);
    if(_vis_value.laneData == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.laneData.length);
    for (int $counter119 = 0;  $counter119 < _vis_value.laneData.length; $counter119++) {
    if (_vis_value.laneData[$counter119] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SMLaneDataStructHelper.write(_output, _vis_value.laneData[$counter119]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SMSALKDataStruct _vis_value) {
    any.insert_Streamable(new itransport.SMSALKDataStructHolder(_vis_value));
  }

  public static itransport.SMSALKDataStruct extract (final org.omg.CORBA.Any any) {
    itransport.SMSALKDataStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SMSALKDataStructHolder _vis_holder = new itransport.SMSALKDataStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SMSALKDataStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[8];
          members[0] = new org.omg.CORBA.StructMember("siteID", itransport.WordHelper.type(), null);
          members[1] = new org.omg.CORBA.StructMember("salkNo", itransport.WordHelper.type(), null);
          members[2] = new org.omg.CORBA.StructMember("phaseTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[3] = new org.omg.CORBA.StructMember("voteValue", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[4] = new org.omg.CORBA.StructMember("byte1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[5] = new org.omg.CORBA.StructMember("byte6", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[6] = new org.omg.CORBA.StructMember("byte7", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[7] = new org.omg.CORBA.StructMember("laneData", _orb().create_sequence_tc(0, itransport.SMLaneDataStructHelper.type()), null);
          _type = _orb().create_struct_tc(id(), "SMSALKDataStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SMSALKDataStruct:1.0";
  }
}
