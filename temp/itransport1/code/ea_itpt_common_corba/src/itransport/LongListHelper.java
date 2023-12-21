package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::LongList
 * <li> <b>Repository Id</b> IDL:itransport/LongList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltlong long&gt LongList;
 * </pre>
 */
public final class LongListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static long[] read (final org.omg.CORBA.portable.InputStream _input) {
    long[] result;
    final int $length38 = _input.read_long();
    if($length38 != 0) {
    result = new long[$length38];
    _input.read_longlong_array(result, 0, $length38);
    }
    else {
    result = itransport.LongListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final long[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    _output.write_longlong_array(_vis_value, 0, _vis_value.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final long[] _vis_value) {
    any.type(itransport.LongListHelper.type());
    any.insert_Streamable(new itransport.LongListHolder(_vis_value));
  }

  public static long[] extract (final org.omg.CORBA.Any any) {
    long[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LongListHolder _vis_holder = new itransport.LongListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.LongListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong));
          _type = _orb().create_alias_tc(id(), "LongList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LongList:1.0";
  }
  public final static long[] EMPTY_LIST = {};
}
