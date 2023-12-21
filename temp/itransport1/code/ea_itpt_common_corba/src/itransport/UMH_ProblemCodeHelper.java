package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_ProblemCode
 * <li> <b>Repository Id</b> IDL:itransport/UMH_ProblemCode:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_ProblemCode {
  ...
};
 * </pre>
 */
public final class UMH_ProblemCodeHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_ProblemCode read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.UMH_ProblemCode _result = new itransport.UMH_ProblemCode();
    _result.FailureClass = _input.read_string();
    _result.Problem_Code = _input.read_string();
    _result.desc = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_ProblemCode _vis_value) {
    _output.write_string((java.lang.String)_vis_value.FailureClass);
    _output.write_string((java.lang.String)_vis_value.Problem_Code);
    _output.write_string((java.lang.String)_vis_value.desc);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_ProblemCode _vis_value) {
    any.insert_Streamable(new itransport.UMH_ProblemCodeHolder(_vis_value));
  }

  public static itransport.UMH_ProblemCode extract (final org.omg.CORBA.Any any) {
    itransport.UMH_ProblemCode _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_ProblemCodeHolder _vis_holder = new itransport.UMH_ProblemCodeHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.UMH_ProblemCodeHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("FailureClass", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Problem_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "UMH_ProblemCode", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_ProblemCode:1.0";
  }
}
