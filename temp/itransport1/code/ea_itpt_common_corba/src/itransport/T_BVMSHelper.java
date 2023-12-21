package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_BVMS
 * <li> <b>Repository Id</b> IDL:itransport/T_BVMS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_BVMS {
  ...
};
 * </pre>
 */
public final class T_BVMSHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_BVMS read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_BVMS _result = new itransport.T_BVMS();
    _result.Expway_Code = _input.read_long();
    _result.Category_Label = _input.read_long();
    _result.Inhibition = _input.read_long();
    _result.Seq_No = _input.read_long();
    _result.Page_Flag = _input.read_string();
    _result.Page_Msg = _input.read_string();
    _result.Flash_Mode = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_BVMS _vis_value) {
    _output.write_long((int)_vis_value.Expway_Code);
    _output.write_long((int)_vis_value.Category_Label);
    _output.write_long((int)_vis_value.Inhibition);
    _output.write_long((int)_vis_value.Seq_No);
    _output.write_string((java.lang.String)_vis_value.Page_Flag);
    _output.write_string((java.lang.String)_vis_value.Page_Msg);
    _output.write_string((java.lang.String)_vis_value.Flash_Mode);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_BVMS _vis_value) {
    any.insert_Streamable(new itransport.T_BVMSHolder(_vis_value));
  }

  public static itransport.T_BVMS extract (final org.omg.CORBA.Any any) {
    itransport.T_BVMS _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_BVMSHolder _vis_holder = new itransport.T_BVMSHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_BVMSHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[7];
          members[0] = new org.omg.CORBA.StructMember("Expway_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("Category_Label", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("Inhibition", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("Seq_No", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("Page_Flag", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("Page_Msg", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("Flash_Mode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "T_BVMS", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_BVMS:1.0";
  }
}
