package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_CMD
 * <li> <b>Repository Id</b> IDL:itransport/T_CMD:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_CMD {
  ...
};
 * </pre>
 */
public final class T_CMDHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_CMD read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_CMD _result = new itransport.T_CMD();
    _result.SCNID = _input.read_long();
    _result.equipmentid = _input.read_string();
    _result.AttrCode = _input.read_string();
    _result.AttrValue = _input.read_string();
    _result.Delay = _input.read_short();
    _result.Confirm = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_CMD _vis_value) {
    _output.write_long((int)_vis_value.SCNID);
    _output.write_string((java.lang.String)_vis_value.equipmentid);
    _output.write_string((java.lang.String)_vis_value.AttrCode);
    _output.write_string((java.lang.String)_vis_value.AttrValue);
    _output.write_short((short)_vis_value.Delay);
    _output.write_short((short)_vis_value.Confirm);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_CMD _vis_value) {
    any.insert_Streamable(new itransport.T_CMDHolder(_vis_value));
  }

  public static itransport.T_CMD extract (final org.omg.CORBA.Any any) {
    itransport.T_CMD _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_CMDHolder _vis_holder = new itransport.T_CMDHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_CMDHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[6];
          members[0] = new org.omg.CORBA.StructMember("SCNID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("equipmentid", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("AttrCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("AttrValue", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("Delay", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[5] = new org.omg.CORBA.StructMember("Confirm", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "T_CMD", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_CMD:1.0";
  }
}
