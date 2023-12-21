package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IP_Struct_List
 * <li> <b>Repository Id</b> IDL:itransport/IP_Struct_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IP_Struct&gt IP_Struct_List;
 * </pre>
 */
public final class IP_Struct_ListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IP_Struct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IP_Struct[] result;
    final int $length227 = _input.read_long();
    if($length227 != 0) {
    result = new itransport.IP_Struct[$length227];
    for (int $counter228 = 0; $counter228 < $length227; $counter228++) {
    result[$counter228] = itransport.IP_StructHelper.read(_input);
    }
    }
    else {
    result = itransport.IP_Struct_ListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IP_Struct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter229 = 0;  $counter229 < _vis_value.length; $counter229++) {
    if (_vis_value[$counter229] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IP_StructHelper.write(_output, _vis_value[$counter229]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IP_Struct[] _vis_value) {
    any.type(itransport.IP_Struct_ListHelper.type());
    any.insert_Streamable(new itransport.IP_Struct_ListHolder(_vis_value));
  }

  public static itransport.IP_Struct[] extract (final org.omg.CORBA.Any any) {
    itransport.IP_Struct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IP_Struct_ListHolder _vis_holder = new itransport.IP_Struct_ListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IP_Struct_ListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IP_StructHelper.type());
          _type = _orb().create_alias_tc(id(), "IP_Struct_List", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IP_Struct_List:1.0";
  }
  public final static itransport.IP_Struct[] EMPTY_LIST = {};
}
