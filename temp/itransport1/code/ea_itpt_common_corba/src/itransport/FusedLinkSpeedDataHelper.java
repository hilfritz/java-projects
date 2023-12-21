package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FusedLinkSpeedData
 * <li> <b>Repository Id</b> IDL:itransport/FusedLinkSpeedData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FusedLinkSpeedData {
  ...
};
 * </pre>
 */
public final class FusedLinkSpeedDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.FusedLinkSpeedData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.FusedLinkSpeedData _result = new itransport.FusedLinkSpeedData();
    _result.linkID = _input.read_long();
    _result.fusedSpeed = _input.read_float();
    _result.timeStamp = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.FusedLinkSpeedData _vis_value) {
    _output.write_long((int)_vis_value.linkID);
    _output.write_float((float)_vis_value.fusedSpeed);
    _output.write_longlong((long)_vis_value.timeStamp);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.FusedLinkSpeedData _vis_value) {
    any.insert_Streamable(new itransport.FusedLinkSpeedDataHolder(_vis_value));
  }

  public static itransport.FusedLinkSpeedData extract (final org.omg.CORBA.Any any) {
    itransport.FusedLinkSpeedData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.FusedLinkSpeedDataHolder _vis_holder = new itransport.FusedLinkSpeedDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.FusedLinkSpeedDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("linkID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("fusedSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[2] = new org.omg.CORBA.StructMember("timeStamp", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "FusedLinkSpeedData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/FusedLinkSpeedData:1.0";
  }
}
