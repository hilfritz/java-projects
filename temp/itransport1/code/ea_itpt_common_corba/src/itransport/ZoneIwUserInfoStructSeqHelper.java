package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ZoneIwUserInfoStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ZoneIwUserInfoStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ZoneIwUserInfoStruct&gt ZoneIwUserInfoStructSeq;
 * </pre>
 */
public final class ZoneIwUserInfoStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ZoneIwUserInfoStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.ZoneIwUserInfoStruct[] result;
    final int $length258 = _input.read_long();
    if($length258 != 0) {
    result = new itransport.ZoneIwUserInfoStruct[$length258];
    for (int $counter259 = 0; $counter259 < $length258; $counter259++) {
    result[$counter259] = itransport.ZoneIwUserInfoStructHelper.read(_input);
    }
    }
    else {
    result = itransport.ZoneIwUserInfoStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ZoneIwUserInfoStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter260 = 0;  $counter260 < _vis_value.length; $counter260++) {
    if (_vis_value[$counter260] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ZoneIwUserInfoStructHelper.write(_output, _vis_value[$counter260]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ZoneIwUserInfoStruct[] _vis_value) {
    any.type(itransport.ZoneIwUserInfoStructSeqHelper.type());
    any.insert_Streamable(new itransport.ZoneIwUserInfoStructSeqHolder(_vis_value));
  }

  public static itransport.ZoneIwUserInfoStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.ZoneIwUserInfoStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ZoneIwUserInfoStructSeqHolder _vis_holder = new itransport.ZoneIwUserInfoStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.ZoneIwUserInfoStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.ZoneIwUserInfoStructHelper.type());
          _type = _orb().create_alias_tc(id(), "ZoneIwUserInfoStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ZoneIwUserInfoStructSeq:1.0";
  }
  public final static itransport.ZoneIwUserInfoStruct[] EMPTY_LIST = {};
}
