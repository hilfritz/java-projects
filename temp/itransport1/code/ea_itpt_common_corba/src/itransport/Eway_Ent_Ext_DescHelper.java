package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Eway_Ent_Ext_Desc
 * <li> <b>Repository Id</b> IDL:itransport/Eway_Ent_Ext_Desc:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Eway_Ent_Ext_Desc {
  ...
};
 * </pre>
 */
public final class Eway_Ent_Ext_DescHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Eway_Ent_Ext_Desc read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.Eway_Ent_Ext_Desc _result = new itransport.Eway_Ent_Ext_Desc();
    _result.obj_id = _input.read_string();
    _result.obj_desc = _input.read_string();
    _result.eway_name = _input.read_string();
    _result.dir = _input.read_short();
    _result.ref_point = _input.read_float();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Eway_Ent_Ext_Desc _vis_value) {
    _output.write_string((java.lang.String)_vis_value.obj_id);
    _output.write_string((java.lang.String)_vis_value.obj_desc);
    _output.write_string((java.lang.String)_vis_value.eway_name);
    _output.write_short((short)_vis_value.dir);
    _output.write_float((float)_vis_value.ref_point);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Eway_Ent_Ext_Desc _vis_value) {
    any.insert_Streamable(new itransport.Eway_Ent_Ext_DescHolder(_vis_value));
  }

  public static itransport.Eway_Ent_Ext_Desc extract (final org.omg.CORBA.Any any) {
    itransport.Eway_Ent_Ext_Desc _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Eway_Ent_Ext_DescHolder _vis_holder = new itransport.Eway_Ent_Ext_DescHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.Eway_Ent_Ext_DescHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("obj_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("obj_desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("eway_name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("dir", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("ref_point", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          _type = _orb().create_struct_tc(id(), "Eway_Ent_Ext_Desc", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Eway_Ent_Ext_Desc:1.0";
  }
}
