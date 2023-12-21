package itransport.sim;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::structSIMIRIP
 * <li> <b>Repository Id</b> IDL:itransport/sim/structSIMIRIP:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structSIMIRIP {
  ...
};
 * </pre>
 */
public final class structSIMIRIPHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.sim.structSIMIRIP read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.sim.structSIMIRIP _result = new itransport.sim.structSIMIRIP();
    _result.ir_id = _input.read_long();
    _result.tem_ip = itransport.IPCmdListHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.sim.structSIMIRIP _vis_value) {
    _output.write_long((int)_vis_value.ir_id);
    itransport.IPCmdListHelper.write(_output, _vis_value.tem_ip);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.sim.structSIMIRIP _vis_value) {
    any.insert_Streamable(new itransport.sim.structSIMIRIPHolder(_vis_value));
  }

  public static itransport.sim.structSIMIRIP extract (final org.omg.CORBA.Any any) {
    itransport.sim.structSIMIRIP _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.sim.structSIMIRIPHolder _vis_holder = new itransport.sim.structSIMIRIPHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.sim.structSIMIRIPHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("ir_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("tem_ip", itransport.IPCmdListHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "structSIMIRIP", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/sim/structSIMIRIP:1.0";
  }
}
