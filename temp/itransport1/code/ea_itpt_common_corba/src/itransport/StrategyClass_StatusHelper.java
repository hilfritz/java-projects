package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::StrategyClass_Status
 * <li> <b>Repository Id</b> IDL:itransport/StrategyClass_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct StrategyClass_Status {
  ...
};
 * </pre>
 */
public final class StrategyClass_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.StrategyClass_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.StrategyClass_Status _result = new itransport.StrategyClass_Status();
    _result.Activation_Flag = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.StrategyClass_Status _vis_value) {
    _output.write_short((short)_vis_value.Activation_Flag);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.StrategyClass_Status _vis_value) {
    any.insert_Streamable(new itransport.StrategyClass_StatusHolder(_vis_value));
  }

  public static itransport.StrategyClass_Status extract (final org.omg.CORBA.Any any) {
    itransport.StrategyClass_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.StrategyClass_StatusHolder _vis_holder = new itransport.StrategyClass_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.StrategyClass_StatusHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[1];
          members[0] = new org.omg.CORBA.StructMember("Activation_Flag", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "StrategyClass_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/StrategyClass_Status:1.0";
  }
}
