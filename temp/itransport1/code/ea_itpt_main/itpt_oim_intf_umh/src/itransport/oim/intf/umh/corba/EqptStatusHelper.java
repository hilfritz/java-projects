package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::EqptStatus
 * <li> <b>Repository Id</b> IDL:UMH/EqptStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EqptStatus {
  ...
};
 * </pre>
 */
public final class EqptStatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.oim.intf.umh.corba.EqptStatus read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.oim.intf.umh.corba.EqptStatus _result = new itransport.oim.intf.umh.corba.EqptStatus();
    _result.DetDateTime = _input.read_longlong();
    _result.EqptCode = _input.read_string();
    _result.Status = _input.read_boolean();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.oim.intf.umh.corba.EqptStatus _vis_value) {
    _output.write_longlong(_vis_value.DetDateTime);
    _output.write_string(_vis_value.EqptCode);
    _output.write_boolean(_vis_value.Status);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.oim.intf.umh.corba.EqptStatus _vis_value) {
    any.insert_Streamable(new itransport.oim.intf.umh.corba.EqptStatusHolder(_vis_value));
  }

  public static itransport.oim.intf.umh.corba.EqptStatus extract (final org.omg.CORBA.Any any) {
    itransport.oim.intf.umh.corba.EqptStatus _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.oim.intf.umh.corba.EqptStatusHolder _vis_holder = new itransport.oim.intf.umh.corba.EqptStatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.oim.intf.umh.corba.EqptStatusHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("DetDateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("EqptCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("Status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          _type = _orb().create_struct_tc(id(), "EqptStatus", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/EqptStatus:1.0";
  }
}
