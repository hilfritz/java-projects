package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_LaborCode
 * <li> <b>Repository Id</b> IDL:itransport/UMH_LaborCode:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_LaborCode {
  ...
};
 * </pre>
 */
public final class UMH_LaborCodeHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_LaborCode read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.UMH_LaborCode _result = new itransport.UMH_LaborCode();
    _result.Labor_Code = _input.read_string();
    _result.Name = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_LaborCode _vis_value) {
    _output.write_string((java.lang.String)_vis_value.Labor_Code);
    _output.write_string((java.lang.String)_vis_value.Name);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_LaborCode _vis_value) {
    any.insert_Streamable(new itransport.UMH_LaborCodeHolder(_vis_value));
  }

  public static itransport.UMH_LaborCode extract (final org.omg.CORBA.Any any) {
    itransport.UMH_LaborCode _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_LaborCodeHolder _vis_holder = new itransport.UMH_LaborCodeHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.UMH_LaborCodeHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("Labor_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "UMH_LaborCode", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_LaborCode:1.0";
  }
}
