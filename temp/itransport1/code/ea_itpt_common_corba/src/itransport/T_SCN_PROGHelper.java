package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_SCN_PROG
 * <li> <b>Repository Id</b> IDL:itransport/T_SCN_PROG:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_SCN_PROG {
  ...
};
 * </pre>
 */
public final class T_SCN_PROGHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_SCN_PROG read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_SCN_PROG _result = new itransport.T_SCN_PROG();
    _result.PROGID = _input.read_ushort();
    _result.SCNID = _input.read_ushort();
    _result.ScheduleDT = _input.read_longlong();
    _result.FreqType = _input.read_ushort();
    _result.Freq = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_SCN_PROG _vis_value) {
    _output.write_ushort((short)_vis_value.PROGID);
    _output.write_ushort((short)_vis_value.SCNID);
    _output.write_longlong((long)_vis_value.ScheduleDT);
    _output.write_ushort((short)_vis_value.FreqType);
    _output.write_ushort((short)_vis_value.Freq);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_SCN_PROG _vis_value) {
    any.insert_Streamable(new itransport.T_SCN_PROGHolder(_vis_value));
  }

  public static itransport.T_SCN_PROG extract (final org.omg.CORBA.Any any) {
    itransport.T_SCN_PROG _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_SCN_PROGHolder _vis_holder = new itransport.T_SCN_PROGHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_SCN_PROGHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[5];
          members[0] = new org.omg.CORBA.StructMember("PROGID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("SCNID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[2] = new org.omg.CORBA.StructMember("ScheduleDT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("FreqType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[4] = new org.omg.CORBA.StructMember("Freq", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          _type = _orb().create_struct_tc(id(), "T_SCN_PROG", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_SCN_PROG:1.0";
  }
}
