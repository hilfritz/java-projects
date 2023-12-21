package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ITSPicCodeStruct
 * <li> <b>Repository Id</b> IDL:itransport/ITSPicCodeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ITSPicCodeStruct {
  ...
};
 * </pre>
 */
public final class ITSPicCodeStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ITSPicCodeStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ITSPicCodeStruct _result = new itransport.ITSPicCodeStruct();
    _result.CODE_ID = _input.read_short();
    _result.DESCRIPTION = _input.read_string();
    _result.PIC_FILE_NAME = _input.read_string();
    _result.ITS_ID = _input.read_string();
    _result.PIC_TYPE = _input.read_string();
    _result.SLOT_STATUS = _input.read_short();
    final int $length285 = _input.read_long();
    if($length285 != 0) {
    _result.BITMAP = new byte[$length285];
    _input.read_octet_array(_result.BITMAP, 0, $length285);
    }
    else {
    _result.BITMAP = itransport.OctetListHelper.EMPTY_LIST;
    }
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ITSPicCodeStruct _vis_value) {
    _output.write_short((short)_vis_value.CODE_ID);
    _output.write_string((java.lang.String)_vis_value.DESCRIPTION);
    _output.write_string((java.lang.String)_vis_value.PIC_FILE_NAME);
    _output.write_string((java.lang.String)_vis_value.ITS_ID);
    _output.write_string((java.lang.String)_vis_value.PIC_TYPE);
    _output.write_short((short)_vis_value.SLOT_STATUS);
    if(_vis_value.BITMAP == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.BITMAP.length);
    _output.write_octet_array(_vis_value.BITMAP, 0, _vis_value.BITMAP.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ITSPicCodeStruct _vis_value) {
    any.insert_Streamable(new itransport.ITSPicCodeStructHolder(_vis_value));
  }

  public static itransport.ITSPicCodeStruct extract (final org.omg.CORBA.Any any) {
    itransport.ITSPicCodeStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ITSPicCodeStructHolder _vis_holder = new itransport.ITSPicCodeStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ITSPicCodeStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("CODE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("DESCRIPTION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("PIC_FILE_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("ITS_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("PIC_TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("SLOT_STATUS", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[6] = new org.omg.CORBA.StructMember("BITMAP", _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet)), null);
          _type = _orb().create_struct_tc(id(), "ITSPicCodeStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ITSPicCodeStruct:1.0";
  }
}
