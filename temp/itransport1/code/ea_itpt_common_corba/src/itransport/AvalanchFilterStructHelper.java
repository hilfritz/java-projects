package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AvalanchFilterStruct
 * <li> <b>Repository Id</b> IDL:itransport/AvalanchFilterStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct AvalanchFilterStruct {
  ...
};
 * </pre>
 */
public final class AvalanchFilterStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.AvalanchFilterStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.AvalanchFilterStruct _result = new itransport.AvalanchFilterStruct();
    _result.ventilation = _input.read_short();
    _result.doorAndStaircase = _input.read_short();
    _result.aircon = _input.read_short();
    _result.lighting = _input.read_short();
    _result.drainage = _input.read_short();
    _result.power = _input.read_short();
    _result.communication = _input.read_short();
    _result.fire = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.AvalanchFilterStruct _vis_value) {
    _output.write_short((short)_vis_value.ventilation);
    _output.write_short((short)_vis_value.doorAndStaircase);
    _output.write_short((short)_vis_value.aircon);
    _output.write_short((short)_vis_value.lighting);
    _output.write_short((short)_vis_value.drainage);
    _output.write_short((short)_vis_value.power);
    _output.write_short((short)_vis_value.communication);
    _output.write_short((short)_vis_value.fire);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.AvalanchFilterStruct _vis_value) {
    any.insert_Streamable(new itransport.AvalanchFilterStructHolder(_vis_value));
  }

  public static itransport.AvalanchFilterStruct extract (final org.omg.CORBA.Any any) {
    itransport.AvalanchFilterStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.AvalanchFilterStructHolder _vis_holder = new itransport.AvalanchFilterStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.AvalanchFilterStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[8];
          members[0] = new org.omg.CORBA.StructMember("ventilation", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("doorAndStaircase", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[2] = new org.omg.CORBA.StructMember("aircon", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("lighting", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("drainage", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[5] = new org.omg.CORBA.StructMember("power", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[6] = new org.omg.CORBA.StructMember("communication", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[7] = new org.omg.CORBA.StructMember("fire", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "AvalanchFilterStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/AvalanchFilterStruct:1.0";
  }
}
