package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IWUserProfileConfigStruct
 * <li> <b>Repository Id</b> IDL:itransport/IWUserProfileConfigStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IWUserProfileConfigStruct {
  ...
};
 * </pre>
 */
public final class IWUserProfileConfigStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IWUserProfileConfigStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IWUserProfileConfigStruct _result = new itransport.IWUserProfileConfigStruct();
    _result.PROFILE_ID = _input.read_string();
    _result.PROFILE_DESC = _input.read_string();
    _result.TRAINING_FLAG = _input.read_short();
    _result.CONTROL_MODE = _input.read_string();
    _result.ZONE_BASED = _input.read_short();
    final int $length6 = _input.read_long();
    if($length6 != 0) {
    _result.FUNC_LIST = new itransport.IWFuncConfigStruct[$length6];
    for (int $counter7 = 0; $counter7 < $length6; $counter7++) {
    _result.FUNC_LIST[$counter7] = itransport.IWFuncConfigStructHelper.read(_input);
    }
    }
    else {
    _result.FUNC_LIST = itransport.IWFuncConfigStructSeqHelper.EMPTY_LIST;
    }
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IWUserProfileConfigStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.PROFILE_ID);
    _output.write_string((java.lang.String)_vis_value.PROFILE_DESC);
    _output.write_short((short)_vis_value.TRAINING_FLAG);
    _output.write_string((java.lang.String)_vis_value.CONTROL_MODE);
    _output.write_short((short)_vis_value.ZONE_BASED);
    if(_vis_value.FUNC_LIST == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.FUNC_LIST.length);
    for (int $counter8 = 0;  $counter8 < _vis_value.FUNC_LIST.length; $counter8++) {
    if (_vis_value.FUNC_LIST[$counter8] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IWFuncConfigStructHelper.write(_output, _vis_value.FUNC_LIST[$counter8]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IWUserProfileConfigStruct _vis_value) {
    any.insert_Streamable(new itransport.IWUserProfileConfigStructHolder(_vis_value));
  }

  public static itransport.IWUserProfileConfigStruct extract (final org.omg.CORBA.Any any) {
    itransport.IWUserProfileConfigStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IWUserProfileConfigStructHolder _vis_holder = new itransport.IWUserProfileConfigStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IWUserProfileConfigStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[6];
          members[0] = new org.omg.CORBA.StructMember("PROFILE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("PROFILE_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("TRAINING_FLAG", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("CONTROL_MODE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("ZONE_BASED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[5] = new org.omg.CORBA.StructMember("FUNC_LIST", _orb().create_sequence_tc(0, itransport.IWFuncConfigStructHelper.type()), null);
          _type = _orb().create_struct_tc(id(), "IWUserProfileConfigStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IWUserProfileConfigStruct:1.0";
  }
}
