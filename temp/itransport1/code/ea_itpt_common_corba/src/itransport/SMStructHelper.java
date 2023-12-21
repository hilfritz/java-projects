package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMStruct {
  ...
};
 * </pre>
 */
public final class SMStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SMStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SMStruct _result = new itransport.SMStruct();
    _result.regionName = _input.read_string();
    _result.header = itransport.SMHeaderStructHelper.read(_input);
    final int $length125 = _input.read_long();
    _result.salkData = new itransport.SMSALKDataStruct[$length125];
    for (int $counter126 = 0; $counter126 < $length125; $counter126++) {
    _result.salkData[$counter126] = itransport.SMSALKDataStructHelper.read(_input);
    }
    _result.plan0 = itransport.SMPlan0DataStructHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SMStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.regionName);
    if (_vis_value.header == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SMHeaderStructHelper.write(_output, _vis_value.header);
    if(_vis_value.salkData == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.salkData.length);
    for (int $counter127 = 0;  $counter127 < _vis_value.salkData.length; $counter127++) {
    if (_vis_value.salkData[$counter127] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SMSALKDataStructHelper.write(_output, _vis_value.salkData[$counter127]);
    }
    if (_vis_value.plan0 == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SMPlan0DataStructHelper.write(_output, _vis_value.plan0);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SMStruct _vis_value) {
    any.insert_Streamable(new itransport.SMStructHolder(_vis_value));
  }

  public static itransport.SMStruct extract (final org.omg.CORBA.Any any) {
    itransport.SMStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SMStructHolder _vis_holder = new itransport.SMStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SMStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("regionName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("header", itransport.SMHeaderStructHelper.type(), null);
          members[2] = new org.omg.CORBA.StructMember("salkData", _orb().create_sequence_tc(0, itransport.SMSALKDataStructHelper.type()), null);
          members[3] = new org.omg.CORBA.StructMember("plan0", itransport.SMPlan0DataStructHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "SMStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SMStruct:1.0";
  }
}
