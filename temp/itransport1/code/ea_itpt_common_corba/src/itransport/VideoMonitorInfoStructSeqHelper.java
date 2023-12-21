package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VideoMonitorInfoStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/VideoMonitorInfoStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.VideoMonitorInfoStruct&gt VideoMonitorInfoStructSeq;
 * </pre>
 */
public final class VideoMonitorInfoStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.VideoMonitorInfoStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.VideoMonitorInfoStruct[] result;
    final int $length186 = _input.read_long();
    if($length186 != 0) {
    result = new itransport.VideoMonitorInfoStruct[$length186];
    for (int $counter187 = 0; $counter187 < $length186; $counter187++) {
    result[$counter187] = itransport.VideoMonitorInfoStructHelper.read(_input);
    }
    }
    else {
    result = itransport.VideoMonitorInfoStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.VideoMonitorInfoStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter188 = 0;  $counter188 < _vis_value.length; $counter188++) {
    if (_vis_value[$counter188] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.VideoMonitorInfoStructHelper.write(_output, _vis_value[$counter188]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.VideoMonitorInfoStruct[] _vis_value) {
    any.type(itransport.VideoMonitorInfoStructSeqHelper.type());
    any.insert_Streamable(new itransport.VideoMonitorInfoStructSeqHolder(_vis_value));
  }

  public static itransport.VideoMonitorInfoStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.VideoMonitorInfoStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.VideoMonitorInfoStructSeqHolder _vis_holder = new itransport.VideoMonitorInfoStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.VideoMonitorInfoStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.VideoMonitorInfoStructHelper.type());
          _type = _orb().create_alias_tc(id(), "VideoMonitorInfoStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/VideoMonitorInfoStructSeq:1.0";
  }
  public final static itransport.VideoMonitorInfoStruct[] EMPTY_LIST = {};
}
