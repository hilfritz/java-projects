package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::OctetList
 * <li> <b>Repository Id</b> IDL:itransport/OctetList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltoctet&gt OctetList;
 * </pre>
 */
public final class OctetListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static byte[] read (final org.omg.CORBA.portable.InputStream _input) {
    byte[] result;
    final int $length36 = _input.read_long();
    if($length36 != 0) {
    result = new byte[$length36];
    _input.read_octet_array(result, 0, $length36);
    }
    else {
    result = itransport.OctetListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final byte[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    _output.write_octet_array(_vis_value, 0, _vis_value.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final byte[] _vis_value) {
    any.type(itransport.OctetListHelper.type());
    any.insert_Streamable(new itransport.OctetListHolder(_vis_value));
  }

  public static byte[] extract (final org.omg.CORBA.Any any) {
    byte[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.OctetListHolder _vis_holder = new itransport.OctetListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.OctetListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet));
          _type = _orb().create_alias_tc(id(), "OctetList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/OctetList:1.0";
  }
  public final static byte[] EMPTY_LIST = {};
}
