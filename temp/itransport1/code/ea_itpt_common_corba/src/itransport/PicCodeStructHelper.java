package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PicCodeStruct
 * <li> <b>Repository Id</b> IDL:itransport/PicCodeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PicCodeStruct {
  ...
};
 * </pre>
 */
public final class PicCodeStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PicCodeStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.PicCodeStruct _result = new itransport.PicCodeStruct();
    _result.CODE_ID = _input.read_short();
    _result.DESCRIPTION = _input.read_string();
    _result.PIC_FILE_NAME = _input.read_string();
    final int $length31 = _input.read_long();
    if($length31 != 0) {
    _result.BITMAP = new byte[$length31];
    _input.read_octet_array(_result.BITMAP, 0, $length31);
    }
    else {
    _result.BITMAP = itransport.OctetListHelper.EMPTY_LIST;
    }
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PicCodeStruct _vis_value) {
    _output.write_short((short)_vis_value.CODE_ID);
    _output.write_string((java.lang.String)_vis_value.DESCRIPTION);
    _output.write_string((java.lang.String)_vis_value.PIC_FILE_NAME);
    if(_vis_value.BITMAP == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.BITMAP.length);
    _output.write_octet_array(_vis_value.BITMAP, 0, _vis_value.BITMAP.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PicCodeStruct _vis_value) {
    any.insert_Streamable(new itransport.PicCodeStructHolder(_vis_value));
  }

  public static itransport.PicCodeStruct extract (final org.omg.CORBA.Any any) {
    itransport.PicCodeStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PicCodeStructHolder _vis_holder = new itransport.PicCodeStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.PicCodeStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("CODE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("DESCRIPTION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("PIC_FILE_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("BITMAP", _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet)), null);
          _type = _orb().create_struct_tc(id(), "PicCodeStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PicCodeStruct:1.0";
  }
}
