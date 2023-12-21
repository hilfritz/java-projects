package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::FgVmsBitmap
 * <li> <b>Repository Id</b> IDL:itransport/FgVmsBitmap:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FgVmsBitmap {
  ...
};
 * </pre>
 */
public final class FgVmsBitmapHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.FgVmsBitmap read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.FgVmsBitmap _result = new itransport.FgVmsBitmap();
    _result.equipId = _input.read_string();
    _result.systemId = _input.read_string();
    _result.dateTime = _input.read_longlong();
    _result.roadName = _input.read_string();
    _result.image = itransport.OctetListHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.FgVmsBitmap _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipId);
    _output.write_string((java.lang.String)_vis_value.systemId);
    _output.write_longlong((long)_vis_value.dateTime);
    _output.write_string((java.lang.String)_vis_value.roadName);
    itransport.OctetListHelper.write(_output, _vis_value.image);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.FgVmsBitmap _vis_value) {
    any.insert_Streamable(new itransport.FgVmsBitmapHolder(_vis_value));
  }

  public static itransport.FgVmsBitmap extract (final org.omg.CORBA.Any any) {
    itransport.FgVmsBitmap _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.FgVmsBitmapHolder _vis_holder = new itransport.FgVmsBitmapHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.FgVmsBitmapHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("equipId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("systemId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("dateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("roadName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("image", itransport.OctetListHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "FgVmsBitmap", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/FgVmsBitmap:1.0";
  }
}
