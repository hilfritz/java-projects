package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PMCS
 * <li> <b>Repository Id</b> IDL:itransport/PMCS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PMCS {
  ...
};
 * </pre>
 */
public final class PMCSHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PMCS read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.PMCS _result = new itransport.PMCS();
    _result.equipmentId = _input.read_string();
    _result.PMCSDT = _input.read_longlong();
    _result.PMCSType = _input.read_ushort();
    _result.PMCSValue = _input.read_float();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PMCS _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipmentId);
    _output.write_longlong((long)_vis_value.PMCSDT);
    _output.write_ushort((short)_vis_value.PMCSType);
    _output.write_float((float)_vis_value.PMCSValue);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PMCS _vis_value) {
    any.insert_Streamable(new itransport.PMCSHolder(_vis_value));
  }

  public static itransport.PMCS extract (final org.omg.CORBA.Any any) {
    itransport.PMCS _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PMCSHolder _vis_holder = new itransport.PMCSHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.PMCSHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("equipmentId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("PMCSDT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("PMCSType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[3] = new org.omg.CORBA.StructMember("PMCSValue", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          _type = _orb().create_struct_tc(id(), "PMCS", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PMCS:1.0";
  }
}
