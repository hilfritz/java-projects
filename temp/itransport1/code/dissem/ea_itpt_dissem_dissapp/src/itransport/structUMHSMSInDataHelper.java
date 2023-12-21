package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/RP147_WORKSPACE/ea_main_CR/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structUMHSMSInData
 * <li> <b>Repository Id</b> IDL:itransport/structUMHSMSInData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structUMHSMSInData {
  ...
};
 * </pre>
 */
public final class structUMHSMSInDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structUMHSMSInData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structUMHSMSInData _result = new itransport.structUMHSMSInData();
    _result.received_time = _input.read_longlong();
    _result.message = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structUMHSMSInData _vis_value) {
    _output.write_longlong((long)_vis_value.received_time);
    _output.write_string((java.lang.String)_vis_value.message);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structUMHSMSInData _vis_value) {
    any.insert_Streamable(new itransport.structUMHSMSInDataHolder(_vis_value));
  }

  public static itransport.structUMHSMSInData extract (final org.omg.CORBA.Any any) {
    itransport.structUMHSMSInData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structUMHSMSInDataHolder _vis_holder = new itransport.structUMHSMSInDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structUMHSMSInDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("received_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("message", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "structUMHSMSInData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structUMHSMSInData:1.0";
  }
}
