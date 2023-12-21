package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/RegionStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RegionStruct&gt RegionStructSeq;
 * </pre>
 */
public final class RegionStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RegionStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.RegionStruct[] result;
    final int $length63 = _input.read_long();
    if($length63 != 0) {
    result = new itransport.RegionStruct[$length63];
    for (int $counter64 = 0; $counter64 < $length63; $counter64++) {
    result[$counter64] = itransport.RegionStructHelper.read(_input);
    }
    }
    else {
    result = itransport.RegionStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RegionStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter65 = 0;  $counter65 < _vis_value.length; $counter65++) {
    if (_vis_value[$counter65] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.RegionStructHelper.write(_output, _vis_value[$counter65]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RegionStruct[] _vis_value) {
    any.type(itransport.RegionStructSeqHelper.type());
    any.insert_Streamable(new itransport.RegionStructSeqHolder(_vis_value));
  }

  public static itransport.RegionStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.RegionStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RegionStructSeqHolder _vis_holder = new itransport.RegionStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.RegionStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.RegionStructHelper.type());
          _type = _orb().create_alias_tc(id(), "RegionStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RegionStructSeq:1.0";
  }
  public final static itransport.RegionStruct[] EMPTY_LIST = {};
}
