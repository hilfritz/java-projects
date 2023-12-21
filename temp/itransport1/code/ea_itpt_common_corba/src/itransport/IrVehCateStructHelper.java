package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrVehCateStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrVehCateStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrVehCateStruct {
  ...
};
 * </pre>
 */
public final class IrVehCateStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrVehCateStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IrVehCateStruct _result = new itransport.IrVehCateStruct();
    _result.VEH_CATE_ID = _input.read_short();
    _result.VEH_CATE_DESC = _input.read_string();
    _result.TOW_FLAG = _input.read_short();
    _result.DISP_SEQ = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrVehCateStruct _vis_value) {
    _output.write_short((short)_vis_value.VEH_CATE_ID);
    _output.write_string((java.lang.String)_vis_value.VEH_CATE_DESC);
    _output.write_short((short)_vis_value.TOW_FLAG);
    _output.write_short((short)_vis_value.DISP_SEQ);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrVehCateStruct _vis_value) {
    any.insert_Streamable(new itransport.IrVehCateStructHolder(_vis_value));
  }

  public static itransport.IrVehCateStruct extract (final org.omg.CORBA.Any any) {
    itransport.IrVehCateStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrVehCateStructHolder _vis_holder = new itransport.IrVehCateStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IrVehCateStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("VEH_CATE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("VEH_CATE_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("TOW_FLAG", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("DISP_SEQ", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "IrVehCateStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrVehCateStruct:1.0";
  }
}
