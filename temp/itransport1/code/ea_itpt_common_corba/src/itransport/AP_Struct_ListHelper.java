package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AP_Struct_List
 * <li> <b>Repository Id</b> IDL:itransport/AP_Struct_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.AP_Struct&gt AP_Struct_List;
 * </pre>
 */
public final class AP_Struct_ListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.AP_Struct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.AP_Struct[] result;
    final int $length235 = _input.read_long();
    if($length235 != 0) {
    result = new itransport.AP_Struct[$length235];
    for (int $counter236 = 0; $counter236 < $length235; $counter236++) {
    result[$counter236] = itransport.AP_StructHelper.read(_input);
    }
    }
    else {
    result = itransport.AP_Struct_ListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.AP_Struct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter237 = 0;  $counter237 < _vis_value.length; $counter237++) {
    if (_vis_value[$counter237] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.AP_StructHelper.write(_output, _vis_value[$counter237]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.AP_Struct[] _vis_value) {
    any.type(itransport.AP_Struct_ListHelper.type());
    any.insert_Streamable(new itransport.AP_Struct_ListHolder(_vis_value));
  }

  public static itransport.AP_Struct[] extract (final org.omg.CORBA.Any any) {
    itransport.AP_Struct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.AP_Struct_ListHolder _vis_holder = new itransport.AP_Struct_ListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.AP_Struct_ListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.AP_StructHelper.type());
          _type = _orb().create_alias_tc(id(), "AP_Struct_List", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/AP_Struct_List:1.0";
  }
  public final static itransport.AP_Struct[] EMPTY_LIST = {};
}
