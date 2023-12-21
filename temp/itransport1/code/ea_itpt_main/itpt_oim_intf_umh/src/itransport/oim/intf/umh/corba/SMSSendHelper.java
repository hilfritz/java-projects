package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::SMSSend
 * <li> <b>Repository Id</b> IDL:UMH/SMSSend:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMSSend {
  ...
};
 * </pre>
 */
public final class SMSSendHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.oim.intf.umh.corba.SMSSend read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.oim.intf.umh.corba.SMSSend _result = new itransport.oim.intf.umh.corba.SMSSend();
    _result.Msg = _input.read_string();
    _result.PhoneNos = itransport.oim.intf.umh.corba.Seq_StringHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.oim.intf.umh.corba.SMSSend _vis_value) {
    _output.write_string(_vis_value.Msg);
    itransport.oim.intf.umh.corba.Seq_StringHelper.write(_output, _vis_value.PhoneNos);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.oim.intf.umh.corba.SMSSend _vis_value) {
    any.insert_Streamable(new itransport.oim.intf.umh.corba.SMSSendHolder(_vis_value));
  }

  public static itransport.oim.intf.umh.corba.SMSSend extract (final org.omg.CORBA.Any any) {
    itransport.oim.intf.umh.corba.SMSSend _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.oim.intf.umh.corba.SMSSendHolder _vis_holder = new itransport.oim.intf.umh.corba.SMSSendHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.oim.intf.umh.corba.SMSSendHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("Msg", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("PhoneNos", itransport.oim.intf.umh.corba.Seq_StringHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "SMSSend", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/SMSSend:1.0";
  }
}
