package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TestData
 * <li> <b>Repository Id</b> IDL:itransport/TestData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TestData {
  ...
};
 * </pre>
 */
public final class TestDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TestData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.TestData _result = new itransport.TestData();
    _result.name = _input.read_string();
    _result.salary = _input.read_float();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TestData _vis_value) {
    _output.write_string((java.lang.String)_vis_value.name);
    _output.write_float((float)_vis_value.salary);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TestData _vis_value) {
    any.insert_Streamable(new itransport.TestDataHolder(_vis_value));
  }

  public static itransport.TestData extract (final org.omg.CORBA.Any any) {
    itransport.TestData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TestDataHolder _vis_holder = new itransport.TestDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.TestDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("salary", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          _type = _orb().create_struct_tc(id(), "TestData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TestData:1.0";
  }
}
