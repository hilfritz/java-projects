package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_SignalInv
 * <li> <b>Repository Id</b> IDL:itransport/UMH_SignalInv:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_SignalInv {
  ...
};
 * </pre>
 */
public final class UMH_SignalInvHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_SignalInv read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.UMH_SignalInv _result = new itransport.UMH_SignalInv();
    _result.Traffic_Signal_ID = _input.read_string();
    _result.Temp_Road_Name = _input.read_string();
    _result.Signalization_Type = _input.read_string();
    _result.System_Type = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_SignalInv _vis_value) {
    _output.write_string((java.lang.String)_vis_value.Traffic_Signal_ID);
    _output.write_string((java.lang.String)_vis_value.Temp_Road_Name);
    _output.write_string((java.lang.String)_vis_value.Signalization_Type);
    _output.write_string((java.lang.String)_vis_value.System_Type);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_SignalInv _vis_value) {
    any.insert_Streamable(new itransport.UMH_SignalInvHolder(_vis_value));
  }

  public static itransport.UMH_SignalInv extract (final org.omg.CORBA.Any any) {
    itransport.UMH_SignalInv _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_SignalInvHolder _vis_holder = new itransport.UMH_SignalInvHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.UMH_SignalInvHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("Traffic_Signal_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Temp_Road_Name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("Signalization_Type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("System_Type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "UMH_SignalInv", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_SignalInv:1.0";
  }
}
