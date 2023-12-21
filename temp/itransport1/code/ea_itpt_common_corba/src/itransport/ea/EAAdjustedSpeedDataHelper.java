package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EAAdjustedSpeedData
 * <li> <b>Repository Id</b> IDL:itransport/ea/EAAdjustedSpeedData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EAAdjustedSpeedData {
  ...
};
 * </pre>
 */
public final class EAAdjustedSpeedDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.EAAdjustedSpeedData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ea.EAAdjustedSpeedData _result = new itransport.ea.EAAdjustedSpeedData();
    _result.equipID = _input.read_string();
    _result.linkId = _input.read_long();
    _result.measureType = _input.read_short();
    _result.adjustedSpeed = _input.read_float();
    _result.timestamp = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.EAAdjustedSpeedData _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipID);
    _output.write_long((int)_vis_value.linkId);
    _output.write_short((short)_vis_value.measureType);
    _output.write_float((float)_vis_value.adjustedSpeed);
    _output.write_longlong((long)_vis_value.timestamp);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.EAAdjustedSpeedData _vis_value) {
    any.insert_Streamable(new itransport.ea.EAAdjustedSpeedDataHolder(_vis_value));
  }

  public static itransport.ea.EAAdjustedSpeedData extract (final org.omg.CORBA.Any any) {
    itransport.ea.EAAdjustedSpeedData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.EAAdjustedSpeedDataHolder _vis_holder = new itransport.ea.EAAdjustedSpeedDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ea.EAAdjustedSpeedDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("equipID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("linkId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("measureType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("adjustedSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[4] = new org.omg.CORBA.StructMember("timestamp", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "EAAdjustedSpeedData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/EAAdjustedSpeedData:1.0";
  }
}
